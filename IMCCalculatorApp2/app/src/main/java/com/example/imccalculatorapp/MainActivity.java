package com.example.imccalculatorapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText edtPeso = findViewById(R.id.edtPeso);
        EditText edtAltura = findViewById(R.id.edtAltura);
        Button btnCalcular = findViewById(R.id.btnCalcular);
        Button btnAbrirCalculadora = findViewById(R.id.btnAbrirCalculadora);
        Button btnSair = findViewById(R.id.btnSair);
        TextView txtResultado = findViewById(R.id.txtResultado);

        btnCalcular.setOnClickListener(v -> {
            double peso = Double.parseDouble(edtPeso.getText().toString());
            double altura = Double.parseDouble(edtAltura.getText().toString());
            double imc = peso / (altura * altura);
            txtResultado.setText("IMC: " + String.format("%.2f", imc));
        });

        btnAbrirCalculadora.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CalculadoraActivity.class);
            startActivity(intent);
        });

        btnSair.setOnClickListener(v -> finish());
    }
}