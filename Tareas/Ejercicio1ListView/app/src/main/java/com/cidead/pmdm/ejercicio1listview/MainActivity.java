package com.cidead.pmdm.ejercicio1listview;


import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private String[] nombres = {"Pedro", "Ana", "Rosa", "Mario", "Pepe", "Juanmi", "María Luisa", "Chispi"};
    private String[] telefonos = { "658231234", "623123400", "912334489", "918732312", "657762598", "663120043", "658237832", "923421256"};
    private ListView lv1;
    private int posicion;

    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        lv1 =(ListView)findViewById(R.id.lv1);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,android.R.layout.simple_list_item_1, nombres);
        lv1.setAdapter(adapter);
        lv1.setOnItemClickListener(new AdapterView.OnItemClickListener() {

            @Override

            public void onItemClick(AdapterView adapterView, View view, int i, long l) {
                posicion=i;
                Toast.makeText(MainActivity.this, "El telefono de " + nombres[i] + " es " + telefonos[i], Toast.LENGTH_LONG).show();
            }
        });
    }
}