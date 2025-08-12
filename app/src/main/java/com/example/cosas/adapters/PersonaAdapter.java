package com.example.cosas.adapters;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.cosas.clases.Persona;

import java.util.List;

public class PersonaAdapter extends ArrayAdapter<Persona> {

    private Context context;

    private List<Persona> listaUsuarios;


    public PersonaAdapter(@NonNull Context context, List<Persona> listaUsuarios)
    {
        super(context,0,listaUsuarios);
        this.context=context;
        this.listaUsuarios=listaUsuarios;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return super.getView(position, convertView, parent);
    }
}
