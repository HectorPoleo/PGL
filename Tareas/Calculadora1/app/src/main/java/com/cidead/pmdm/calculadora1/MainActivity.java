package com.cidead.pmdm.calculadora1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText primerNumero;
    EditText segundoNumero;
    TextView resultado;
    Button btnsumar;
    Button btnrestar;
    Button btnDividir;
    Button btnMultiplicar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        primerNumero = findViewById(R.id.PrimerNumero);
        segundoNumero = findViewById(R.id.SegundoNumero);
        resultado = findViewById(R.id.Resultado);
        btnsumar = findViewById(R.id.calcular);
        btnrestar = findViewById(R.id.restar);
        btnMultiplicar = findViewById(R.id.multiplicar);
        btnDividir = findViewById(R.id.dividir);

        btnsumar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sumar();
            }
        });
        btnrestar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                restar();
            }
        });
        btnMultiplicar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                multiplicar();
            }
        });
        btnDividir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dividir();
            }
        });
    }


    public void sumar(){
        String textoA = primerNumero.getText().toString().trim();
        String textoB = segundoNumero.getText().toString().trim();
        if(textoA.isEmpty() || textoB.isEmpty()){
            Toast.makeText(this, "Introduce dos numeros",Toast.LENGTH_SHORT).show();
        }

        try{
            int a = Integer.parseInt(textoA);
            int b = Integer.parseInt(textoB);
            int suma = a+b;
            resultado.setText(String.valueOf(suma));
        }catch (NumberFormatException e){
            Toast.makeText(this, "Numero no valido, debe ser un entero", Toast.LENGTH_SHORT).show();
        }
    }

    public void dividir(){
        String textoA = primerNumero.getText().toString().trim();
        String textoB = segundoNumero.getText().toString().trim();
        if(textoA.isEmpty() || textoB.isEmpty()){
            Toast.makeText(this, "Introduce dos numeros",Toast.LENGTH_SHORT).show();
        }

        try{
            int a = Integer.parseInt(textoA);
            int b = Integer.parseInt(textoB);

            int suma = a/b;
            resultado.setText(String.valueOf(suma));
        }catch (NumberFormatException e){
            Toast.makeText(this, "Numero no valido, debe ser un entero", Toast.LENGTH_SHORT).show();
        }catch (ArithmeticException e){
            Toast.makeText(this, "∞", Toast.LENGTH_SHORT).show();
        }
    }

    public void multiplicar(){
        String textoA = primerNumero.getText().toString().trim();
        String textoB = segundoNumero.getText().toString().trim();
        if(textoA.isEmpty() || textoB.isEmpty()){
            Toast.makeText(this, "Introduce dos numeros",Toast.LENGTH_SHORT).show();
        }

        try{
            int a = Integer.parseInt(textoA);
            int b = Integer.parseInt(textoB);
            int suma = (a*b);
            resultado.setText(String.valueOf(suma));
        }catch (NumberFormatException e){
            Toast.makeText(this, "Numero no valido, debe ser un entero", Toast.LENGTH_SHORT).show();
        }
    }

    public void restar(){
        String textoA = primerNumero.getText().toString().trim();
        String textoB = segundoNumero.getText().toString().trim();
        if(textoA.isEmpty() || textoB.isEmpty()){
            Toast.makeText(this, "Introduce dos numeros",Toast.LENGTH_SHORT).show();
        }

        try{
            int a = Integer.parseInt(textoA);
            int b = Integer.parseInt(textoB);
            int suma = a-b;
            resultado.setText(String.valueOf(suma));
        }catch (NumberFormatException e){
            Toast.makeText(this, "Numero no valido, debe ser un entero", Toast.LENGTH_SHORT).show();
        }
    }

}