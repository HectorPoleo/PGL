package com.cidead.pmdm.ejercicio1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    Button btnIrSegundaActividad;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnIrSegundaActividad=(Button)findViewById(R.id.btnIrSegundaActividad);
        btnIrSegundaActividad.setOnClickListener(this);
    }

    @Override

    public void onClick(View v) {
        Intent i=new Intent(getApplicationContext(), SegundaActivity.class);
        startActivity(i);
    }
}