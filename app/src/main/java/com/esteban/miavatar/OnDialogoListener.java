package com.esteban.miavatar;

// INTERFAZ: solo DECLARA lo que los diálogos pueden avisar a MainActivity.
// MainActivity la implementa ("implements OnDialogoListener") y escribe qué hace en cada caso.
public interface OnDialogoListener {
    void onNombreAceptado(String nombre);
    void onSexoAceptado(int sexo);
    void onEspecieAceptada(int especie);
    void onProfesionAceptada(int profesion);
    void onDialogoCancelado();
}