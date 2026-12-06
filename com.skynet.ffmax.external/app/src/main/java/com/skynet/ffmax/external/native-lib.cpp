#include <jni.h>
#include <string>
#include <vector>
#include <android/log.h>
#include <unistd.h>
#include <sys/mman.h>
#include <cmath>
#include <thread>

// Offsets (Devem ser atualizados conforme a versão do jogo)
uintptr_t offset_local_player = 0x1234567; 
uintptr_t offset_entity_list = 0x7654321;
uintptr_t offset_head_pos = 0x100; 
uintptr_t offset_view_angles = 0x12C;

bool aimbot_enabled = false;
bool esp_box_enabled = false;
bool esp_line_enabled = false;
bool esp_health_enabled = false;

struct Vector3 { float x, y, z; };

template <typename T>
T read_mem(uintptr_t address, pid_t pid) {
    T buffer;
    struct iovec local = { .iov_base = &buffer, .iov_len = sizeof(T) };
    struct iovec remote = { .iov_base = (void*)address, .iov_len = sizeof(T) };
    if (process_vm_readv(pid, &local, 1, &remote, 1) == -1) return T();
    return buffer;
}

void write_mem(uintptr_t address, void* buffer, size_t size, pid_t pid) {
    struct iovec local = { .iov_base = buffer, .iov_len = size };
    struct iovec remote = { .iov_base = (void*)address, .iov_len = size };
    process_vm_writev(pid, &local, 1, &remote, 1);
}

void apply_aimbot(pid_t pid) {
    uintptr_t local_player = read_mem<uintptr_t>(offset_local_player, pid);
    uintptr_t entity_list = read_mem<uintptr_t>(offset_entity_list, pid);
    Vector3 my_pos = read_mem<Vector3>(local_player + 0x50, pid);
    
    for (int i = 0; i < 50; i++) {
        uintptr_t enemy = read_mem<uintptr_t>(entity_list + (i * 0x10), pid);
        if (enemy == 0) continue;

        Vector3 enemy_head = read_mem<Vector3>(enemy + offset_head_pos, pid);
        
        float deltaX = enemy_head.x - my_pos.x;
        float deltaY = enemy_head.y - my_pos.y;
        float deltaZ = enemy_head.z - my_pos.z;
        
        float yaw = atan2f(deltaY, deltaX) * 180.0f / 3.14159265f;
        float pitch = asinf(deltaZ / sqrtf(deltaX*deltaX + deltaY*deltaY)) * 180.0f / 3.14159265f;
        
        float angles[2] = { pitch, yaw };
        write_mem(local_player + offset_view_angles, angles, sizeof(angles), pid);
    }
}

void hack_loop() {
    pid_t pid = 0;
    FILE* pipe = popen("pidof com.dts.freefiremax", "r");
    if (pipe) { fscanf(pipe, "%d", &pid); pclose(pipe); }
    
    while (true) {
        if (pid == 0) {
            pipe = popen("pidof com.dts.freefiremax", "r");
            if (pipe) { fscanf(pipe, "%d", &pid); pclose(pipe); }
        }
        if (pid != 0 && aimbot_enabled) {
            apply_aimbot(pid);
        }
        usleep(1000);
    }
}

extern "C" {
    JNIEXPORT void JNICALL Java_com_skynet_ffmax_external_HackService_setAimbot(JNIEnv* env, jobject thiz, jboolean enable) { aimbot_enabled = enable; }
    JNIEXPORT void JNICALL Java_com_skynet_ffmax_external_HackService_setEspBox(JNIEnv* env, jobject thiz, jboolean enable) { esp_box_enabled = enable; }
    JNIEXPORT void JNICALL Java_com_skynet_ffmax_external_HackService_setEspLine(JNIEnv* env, jobject thiz, jboolean enable) { esp_line_enabled = enable; }
    JNIEXPORT void JNICALL Java_com_skynet_ffmax_external_HackService_setEspHealth(JNIEnv* env, jobject thiz, jboolean enable) { esp_health_enabled = enable; }
    JNIEXPORT void JNICALL Java_com_skynet_ffmax_external_HackService_startHackLoop(JNIEnv* env, jobject thiz) { std::thread(hack_loop).detach(); }
}
