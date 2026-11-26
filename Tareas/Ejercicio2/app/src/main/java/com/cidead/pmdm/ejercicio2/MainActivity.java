package com.cidead.pmdm.ejercicio2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText etURL;
    Button btnIr;

    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etURL=(EditText)findViewById(R.id.etURL);
        btnIr=(Button)findViewById(R.id.btnIr);
        btnIr.setOnClickListener(new View.OnClickListener() {

            @Override

            public void onClick(View v) {
                Intent i=new Intent(getApplicationContext(), SegundoActivity.class);
                i.putExtra("direccion", etURL.getText().toString());
                startActivity(i);
            }
        });

    }

}