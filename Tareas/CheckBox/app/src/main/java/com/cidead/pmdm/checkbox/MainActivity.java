package com.cidead.pmdm.checkbox;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;


import java.util.ArrayList;
import java.util.HashSet;

public class MainActivity extends AppCompatActivity {
    TextView resultado;
    Button bComer;
    HashSet<String> frutasSel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        resultado = findViewById(R.id.resultado);

        // Frutas seleccionadas
        frutasSel=new HashSet<String>();

        // Receptor de eventos para los objetos CheckBox
        CompoundButton.OnCheckedChangeListener receptor=new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked)
                    frutasSel.add(buttonView.getText().toString());
                else
                    frutasSel.remove(buttonView.getText().toString());
            }
        };

        // Registro del receptor en los objetos CheckBox
        ArrayList<CheckBox> casillas=new ArrayList<>();
        casillas.add((CheckBox)findViewById(R.id.cb_fresa));
        casillas.add((CheckBox)findViewById(R.id.cb_manzana));
        casillas.add((CheckBox)findViewById(R.id.cb_naranja));
        casillas.add((CheckBox)findViewById(R.id.cb_pera));
        for (CheckBox c: casillas)
            c.setOnCheckedChangeListener(receptor);

        // Botón Comer
        bComer=(Button)findViewById(R.id.b_comer);
        bComer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resultado.setText("Has comido: " + TextUtils.join(", ", frutasSel));
                System.out.println(frutasSel.toString());
            }
        });
    }
}