package com.esteban.miavatar;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

// Fragmento de BIENVENIDA: solo muestra su layout, no tiene lógica
public class BienvenidaFragment extends Fragment {

    // Constructor vacío: Android lo necesita para volver a crear el fragmento (por ejemplo, al girar)
    public BienvenidaFragment() {
    }

    // Devuelve la vista del fragmento: "infla" el layout fragment_bienvenida.xml.
    // false = no la añadas tú al contenedor, ya lo hace el FragmentManager.
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_bienvenida, container, false);
    }
}