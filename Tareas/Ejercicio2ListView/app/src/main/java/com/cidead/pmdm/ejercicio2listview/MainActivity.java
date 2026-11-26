package com.cidead.pmdm.ejercicio2listview;


import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ListView lv;
    private Adaptador adaptador;

    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ArrayList <ModeloPersona> personas = new ArrayList<ModeloPersona>();

        ModeloPersona m1=new ModeloPersona();
        m1.setNombre("Pepe");
        m1.setDescripcion("Tranquilo y con ganas de vivir");
        m1.setCodigo(1);
        m1.setFoto(R.drawable.foto1);
        ModeloPersona m2=new ModeloPersona();
        m2.setNombre("Rosa");
        m2.setDescripcion("Ambiciosa y sin complejos");
        m2.setCodigo(2);
        m2.setFoto(R.drawable.foto2);
        ModeloPersona m3=new ModeloPersona();
        m3.setNombre("Chiky");
        m3.setDescripcion("Capaz de todo por amor");
        m3.setCodigo(3);
        m3.setFoto(R.drawable.foto3);
        ModeloPersona m4=new ModeloPersona();
        m4.setNombre("Piluca");
        m4.setDescripcion("Herida pero dispuesta a perdonar");
        m4.setCodigo(4);
        m4.setFoto(R.drawable.foto4);

        personas.add(m1);
        personas.add(m2);
        personas.add(m3);
        personas.add(m4);
        adaptador=new Adaptador(this, personas);

        lv = (ListView)findViewById(R.id.lv);
        lv.setAdapter(adaptador);

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {

            @Override

            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                try{
                    ModeloPersona persona=(ModeloPersona)adaptador.getItem(i);
                    Log.e("persona", persona.getCodigo()+"-"+persona.getNombre());
                    Toast.makeText(getBaseContext(), "El código es: "+persona.getCodigo(), Toast.LENGTH_LONG).show();
                } catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
    }
}