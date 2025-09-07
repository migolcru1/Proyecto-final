package com.example.definitivo;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultActivity extends AppCompatActivity {

    TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);

        // Ajuste de insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Referencia al TextView donde se mostrará el resultado
        tvResultado = findViewById(R.id.textView2);

        // Recibir los datos enviados desde MainActivity
        String nombre = getIntent().getStringExtra("nombre");
        double nota1 = getIntent().getDoubleExtra("nota1", 0);
        double nota2 = getIntent().getDoubleExtra("nota2", 0);
        double nota3 = getIntent().getDoubleExtra("nota3", 0);

        // Calcular promedio y determinar estado
        double promedio = (nota1 + nota2 + nota3) / 3;
        String estado = promedio >= 4.0 ? "APROBADO" : "REPROBADO";

        // Mostrar resultado en el TextView
        tvResultado.setText("Alumno: " + nombre +
                "\nPromedio: " + promedio +
                "\nEstado: " + estado);
    }
}