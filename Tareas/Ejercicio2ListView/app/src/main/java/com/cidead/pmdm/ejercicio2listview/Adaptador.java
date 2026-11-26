package com.cidead.pmdm.ejercicio2listview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class Adaptador extends BaseAdapter {
    private Context miContexto;
    private ArrayList <ModeloPersona> miArrayList;

    public Adaptador(Context miContexto, ArrayList<ModeloPersona> miArrayList){
        this.miContexto=miContexto;
        this.miArrayList=miArrayList;
    }

    @Override

    public int getCount() {
        return miArrayList.size();
    }

    @Override

    public Object getItem(int i) {
        return miArrayList.get(i);
    }

    @Override

    public long getItemId(int i) {
        return miArrayList.get(i).getCodigo();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater layoutInflater=LayoutInflater.from(miContexto);
        convertView = layoutInflater.inflate(R.layout.item, null);
        TextView nombre=(TextView)convertView.findViewById(R.id.tvNombre);
        TextView descripcion=(TextView)convertView.findViewById(R.id.tvDescripcion);
        ImageView foto=(ImageView)convertView.findViewById(R.id.imgFoto);
        nombre.setText(miArrayList.get(position).getNombre());
        descripcion.setText((miArrayList.get(position).getDescripcion()));
        foto.setImageResource(miArrayList.get(position).getFoto());
        return convertView;
    }
}