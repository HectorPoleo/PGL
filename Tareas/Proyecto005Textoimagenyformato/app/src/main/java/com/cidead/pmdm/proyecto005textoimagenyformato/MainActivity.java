package com.cidead.pmdm.proyecto005textoimagenyformato;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView tvSaludo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvSaludo=(TextView)findViewById(R.id.tv_saludo);
    }

    public void saludar(View view) {
        tvSaludo.setVisibility(View.VISIBLE);
    }
}