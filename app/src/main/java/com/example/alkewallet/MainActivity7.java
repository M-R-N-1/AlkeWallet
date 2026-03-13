package com.example.alkewallet;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity7 extends AppCompatActivity {

    private Button btnIngresarDinero;
    private ImageButton btnVolver;
    private EditText textDepositar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main7);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnIngresarDinero = findViewById(R.id.btnIngresarDinero);
        btnVolver = findViewById(R.id.btnVolver);
        textDepositar = findViewById(R.id.textDepositar);

        btnIngresarDinero.setOnClickListener(v -> {
            try {
                String input = textDepositar.getText().toString();
                if (input.isEmpty()) {
                    Toast.makeText(this, "Debe ingresar un valor a depositar", Toast.LENGTH_SHORT).show();
                    return;
                }

                int depositar = Integer.parseInt(input);

                if (depositar > 0) {
                    Intent intent = new Intent(MainActivity7.this, MainActivity5.class);
                    startActivity(intent);
                    Toast.makeText(this, "Depósito realizado correctamente", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "El valor debe ser mayor a cero", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Ingrese un número válido", Toast.LENGTH_SHORT).show();
            }
        });

        btnVolver.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity7.this, MainActivity5.class);
            startActivity(intent);
        });
    }
}