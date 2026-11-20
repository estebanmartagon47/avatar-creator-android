package com.esteban.miavatar;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

// Diálogo 1: pide el NOMBRE con un cuadro de texto (layout propio dialogo_nombre.xml)
public class DialogoNombre extends DialogFragment {

    // ATRIBUTO: el objeto al que avisamos de lo que pasa en el diálogo (será MainActivity)
    private OnDialogoListener listener;

    // Se ejecuta cuando el diálogo se une a la Activity. "context" es esa Activity:
    // la convertimos (cast) a OnDialogoListener para poder avisarle.
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            listener = (OnDialogoListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context + " debe implementar OnDialogoListener");
        }
    }

    // Construye el diálogo y lo devuelve
    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        // "Inflamos" el layout propio: convertimos el XML en un objeto View
        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View vista = inflater.inflate(R.layout.dialogo_nombre, null);
        EditText etNombre = vista.findViewById(R.id.etNombre);

        MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(requireActivity());
        builder.setTitle(R.string.dialogo_nombre_titulo)
                .setView(vista)    // ponemos nuestro layout dentro del diálogo
                // Aceptar: avisamos a MainActivity pasándole el texto escrito, sin espacios a los lados
                .setPositiveButton(R.string.aceptar, (dialog, id) ->
                        listener.onNombreAceptado(etNombre.getText().toString().trim()))
                // Cancelar: avisamos a MainActivity de que se ha cancelado
                .setNegativeButton(R.string.cancelar, (dialog, id) ->
                        listener.onDialogoCancelado());
        return builder.create();   // crea el objeto diálogo y lo devuelve
    }
}