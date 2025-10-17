package com.example.mylistview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import java.util.ArrayList;

public abstract class Adaptador extends BaseAdapter {

    private final ArrayList<?> entradas;
    private final int R_layout_IdView;
    private final Context context;

    public Adaptador(Context context, int R_layout_IdView, ArrayList<?> entradas) {
        this.context = context;
        this.entradas = entradas;
        this.R_layout_IdView = R_layout_IdView;
    }

    @Override
    public int getCount() {
        // Devuelve cuántos elementos hay en la lista
        return entradas.size();
    }

    @Override
    public Object getItem(int position) {
        // Devuelve el objeto en la posición indicada
        return entradas.get(position);
    }

    @Override
    public long getItemId(int position) {
        // Devuelve el ID del elemento (en este caso, la posición)
        return position;
    }



     //Método abstracto que debe implementar cada Activity o Fragment que use este adaptador.
     //Se encarga de asociar los datos del objeto con los elementos visuales del layout.
    public abstract void onEntrada(Object entrada, View view);

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Si no existe una vista reutilizable, se infla una nueva desde el XML
        View v = (convertView == null)
                ? LayoutInflater.from(context).inflate(R_layout_IdView, parent, false)
                : convertView;

        // Llamada al método personalizado que vincula los datos con la vista.
        onEntrada(getItem(position), v);
        return v;
    }
}
