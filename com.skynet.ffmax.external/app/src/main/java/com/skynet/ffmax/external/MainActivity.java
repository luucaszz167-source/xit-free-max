package com.skynet.ffmax.external;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private CheckBox cbAimbot, cbEspBox, cbEspLine, cbEspHealth;
    private Button btnStartGame;
    private HackService hackService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Layout Principal
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(60, 60, 60, 60);
        layout.setBackgroundColor(0xFF121212); // Fundo Escuro

        TextView title = new TextView(this);
        title.setText("SKYNET FF MAX EXTERNAL");
        title.setTextColor(0xFF00FF00); // Verde Neon
        title.setTextSize(24);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        // Botão de Início
        btnStartGame = new Button(this);
        btnStartGame.setText("ABRIR PAINEL E JOGO");
        layout.addView(btnStartGame);

        // Opções do Hack
        cbAimbot = new CheckBox(this);
        cbAimbot.setText("Aimbot HS 100% (Gruda)");
        cbAimbot.setTextColor(0xFFFFFFFF);
        layout.addView(cbAimbot);

        cbEspBox = new CheckBox(this);
        cbEspBox.setText("ESP Box (Caixa)");
        cbEspBox.setTextColor(0xFFFFFFFF);
        layout.addView(cbEspBox);

        cbEspLine = new CheckBox(this);
        cbEspLine.setText("ESP Line (Linha)");
        cbEspLine.setTextColor(0xFFFFFFFF);
        layout.addView(cbEspLine);

        cbEspHealth = new CheckBox(this);
        cbEspHealth.setText("ESP Health (Vida)");
        cbEspHealth.setTextColor(0xFFFFFFFF);
        layout.addView(cbEspHealth);

        setContentView(layout);

        // Lógica do Botão
        btnStartGame.setOnClickListener(v -> {
            Intent serviceIntent = new Intent(this, HackService.class);
            startService(serviceIntent);
            
            Intent launchIntent = getPackageManager().getLaunchIntentForPackage("com.dts.freefiremax");
            if (launchIntent != null) {
                startActivity(launchIntent);
                Toast.makeText(this, "Iniciando Free Fire Max...", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Free Fire Max não encontrado!", Toast.LENGTH_SHORT).show();
            }
        });

        // Atualização em tempo real para o serviço
        cbAimbot.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateHackSetting("aimbot", isChecked);
        });
        cbEspBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateHackSetting("espbox", isChecked);
        });
        cbEspLine.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateHackSetting("espline", isChecked);
        });
        cbEspHealth.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateHackSetting("esphealth", isChecked);
        });
    }

    private void updateHackSetting(String feature, boolean enabled) {
        Intent intent = new Intent(this, HackService.class);
        intent.putExtra("feature", feature);
        intent.putExtra("enabled", enabled);
        startService(intent);
    }
  }
