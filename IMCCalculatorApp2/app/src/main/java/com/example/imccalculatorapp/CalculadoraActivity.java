package com.example.imccalculatorapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CalculadoraActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculadora);

        EditText edtNum1 = findViewById(R.id.edtNum1);
        EditText edtNum2 = findViewById(R.id.edtNum2);
        Button btnSomar = findViewById(R.id.btnSomar);
        Button btnSubtrair = findViewById(R.id.btnSubtrair);
        Button btnMultiplicar = findViewById(R.id.btnMultiplicar);
        Button btnDividir = findViewById(R.id.btnDividir);
        Button btnVoltar = findViewById(R.id.btnVoltar);
        TextView txtResultado = findViewById(R.id.txtResultado);

        btnSomar.setOnClickListener(v -> {
            double num1 = Double.parseDouble(edtNum1.getText().toString());
            double num2 = Double.parseDouble(edtNum2.getText().toString());
            double resultado = num1 + num2;
            txtResultado.setText("Resultado: " + resultado);
        });

        btnSubtrair.setOnClickListener(v -> {
            double num1 = Double.parseDouble(edtNum1.getText().toString());
            double num2 = Double.parseDouble(edtNum2.getText().toString());
            double resultado = num1 - num2;
            txtResultado.setText("Resultado: " + resultado);
        });

        btnMultiplicar.setOnClickListener(v -> {
            double num1 = Double.parseDouble(edtNum1.getText().toString());
            double num2 = Double.parseDouble(edtNum2.getText().toString());
            double resultado = num1 * num2;
            txtResultado.setText("Resultado: " + resultado);
        });

        btnDividir.setOnClickListener(v -> {
            double num1 = Double.parseDouble(edtNum1.getText().toString());
            double num2 = Double.parseDouble(edtNum2.getText().toString());
            if (num2 != 0) {
                double resultado = num1 / num2;
                txtResultado.setText("Resultado: " + resultado);
            } else {
                txtResultado.setText("Erro: Divisão por zero");
            }
        });

        btnVoltar.setOnClickListener(v -> {
            Intent intent = new Intent(CalculadoraActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
