package com.skynet.ffmax.external;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(0xFF121212);
        TextView title = new TextView(this);
        title.setText("SKYNET FF MAX EXTERNAL");
        title.setTextColor(0xFF00FF00);
        title.setTextSize(24);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);
        Button btnStart = new Button(this);
        btnStart.setText("ABRIR PAINEL E JOGO");
        layout.addView(btnStart);
        CheckBox cbAimbot = new CheckBox(this);
        cbAimbot.setText("Aimbot HS 100%");
        cbAimbot.setTextColor(0xFFFFFFFF);
        layout.addView(cbAimbot);
        CheckBox cbEsp = new CheckBox(this);
        cbEsp.setText("ESP Box/Line/Health");
        cbEsp.setTextColor(0xFFFFFFFF);
        layout.addView(cbEsp);
        setContentView(layout);
        btnStart.setOnClickListener(v -> {
            startService(new Intent(this, HackService.class));
            Intent launch = getPackageManager().getLaunchIntentForPackage("com.dts.freefiremax");
            if (launch != null) startActivity(launch);
        });
        cbAimbot.setOnCheckedChangeListener((b, checked) -> updateSetting("aimbot", checked));
        cbEsp.setOnCheckedChangeListener((b, checked) -> updateSetting("esp", checked));
    }
    private void updateSetting(String feature, boolean enabled) {
        Intent intent = new Intent(this, HackService.class);
        intent.putExtra("feature", feature);
        intent.putExtra("enabled", enabled);
        startService(intent);
    }
}

