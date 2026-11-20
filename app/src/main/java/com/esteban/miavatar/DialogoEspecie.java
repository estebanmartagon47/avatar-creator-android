package com.esteban.miavatar;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

// Diálogo 3: elegir la ESPECIE (Elfo, Enano, Hobbit o Humano)
public class DialogoEspecie extends DialogFragment {

    // ATRIBUTO: el objeto al que avisamos de lo que pasa en el diálogo (será MainActivity)
    private OnDialogoListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            listener = (OnDialogoListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context + " debe implementar OnDialogoListener");
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(requireActivity());
        builder.setTitle(R.string.dialogo_especie_titulo)
                // Lista de opciones con círculos (solo se puede marcar una).
                // Las opciones salen del array de strings.xml y el 0 = la primera marcada al abrir.
                .setSingleChoiceItems(R.array.especies, 0, null)
                .setPositiveButton(R.string.aceptar, (dialog, id) -> {
                    // Posición de la opción marcada (0 = la primera)
                    int especie = ((AlertDialog) dialog).getListView().getCheckedItemPosition();
                    listener.onEspecieAceptada(especie);
                })
                .setNegativeButton(R.string.cancelar, (dialog, id) ->
                        listener.onDialogoCancelado());
        return builder.create();
    }
}