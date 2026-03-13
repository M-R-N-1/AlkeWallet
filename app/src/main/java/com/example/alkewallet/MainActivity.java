package com.example.alkewallet;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ocultar la barra de acción (opcional)
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Tiempo de espera (en milisegundos)
        int TIEMPO_ESPERA = 3000; // 3 segundos

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Iniciar la actividad principal
                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                startActivity(intent);

                // Finalizar esta actividad
                finish();
            }
        }, TIEMPO_ESPERA);
    }
}