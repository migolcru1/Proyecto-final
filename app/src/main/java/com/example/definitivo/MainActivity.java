package com.example.definitivo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etNombre, etNota1, etNota2, etNota3;
    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        // Ajuste de insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar campos
        etNombre = findViewById(R.id.nombre);
        etNota1 = findViewById(R.id.nota1);
        etNota2 = findViewById(R.id.etNota2);
        etNota3 = findViewById(R.id.etNota3);
        button = findViewById(R.id.button);

        // Acción del botón
        button.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString();

            // Convertir notas a double (si el campo está vacío, usar 0)
            double nota1 = etNota1.getText().toString().isEmpty() ? 0 : Double.parseDouble(etNota1.getText().toString());
            double nota2 = etNota2.getText().toString().isEmpty() ? 0 : Double.parseDouble(etNota2.getText().toString());
            double nota3 = etNota3.getText().toString().isEmpty() ? 0 : Double.parseDouble(etNota3.getText().toString());

            // Crear Intent y enviar datos a ResultActivity
            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("nombre", nombre);
            intent.putExtra("nota1", nota1);
            intent.putExtra("nota2", nota2);
            intent.putExtra("nota3", nota3);
            startActivity(intent);
        });
    }
}
