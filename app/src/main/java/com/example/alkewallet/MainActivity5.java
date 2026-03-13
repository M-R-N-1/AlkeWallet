package com.example.alkewallet;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity5 extends AppCompatActivity {

    private Button btnEnviarDinero;
    private Button btnIngresarDinero;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main5);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnEnviarDinero = findViewById(R.id.btnEnviarDinero);

        btnIngresarDinero = findViewById(R.id.btnIngresarDinero);

        btnEnviarDinero.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity5.this, MainActivity8.class);
            startActivity(intent);
        });

        btnIngresarDinero.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity5.this, MainActivity7.class);
            startActivity(intent);
        });
    }
}