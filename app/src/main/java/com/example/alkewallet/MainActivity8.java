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

public class MainActivity8 extends AppCompatActivity {

    private Button btnEnviarDinero;
    private ImageButton btnVolver;
    private EditText textEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main8);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnEnviarDinero = findViewById(R.id.btnEnviarDinero);
        btnVolver = findViewById(R.id.btnVolver);
        textEnviar = findViewById(R.id.textEnviar);

        btnEnviarDinero.setOnClickListener(v -> {
            try {
                String input = textEnviar.getText().toString();
                if (input.isEmpty()) {
                    Toast.makeText(this, "Debe ingresar un valor a transferir", Toast.LENGTH_SHORT).show();
                    return;
                }

                int enviar = Integer.parseInt(input);

                if (enviar > 0) {
                    Intent intent = new Intent(MainActivity8.this, MainActivity5.class);
                    startActivity(intent);
                    Toast.makeText(this, "Transferencia realizada correctamente", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "El valor debe ser mayor a cero", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Ingrese un número válido", Toast.LENGTH_SHORT).show();
            }
        });

        btnVolver.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity8.this, MainActivity5.class);
            startActivity(intent);
        });
    }
}