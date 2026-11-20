package com.esteban.miavatar;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.progressindicator.LinearProgressIndicator;

// Fragmento del AVATAR: recibe los datos en un Bundle y muestra el personaje y sus poderes
public class AvatarFragment extends Fragment {

    // CONSTANTES con las CLAVES del Bundle. Son public para que MainActivity
    // use exactamente las mismas al guardar los datos (así no hay errores de escritura).
    public static final String CLAVE_NOMBRE = "nombre";
    public static final String CLAVE_SEXO = "sexo";
    public static final String CLAVE_ESPECIE = "especie";
    public static final String CLAVE_PROFESION = "profesion";
    public static final String CLAVE_VIDA = "vida";
    public static final String CLAVE_MAGIA = "magia";
    public static final String CLAVE_FUERZA = "fuerza";
    public static final String CLAVE_VELOCIDAD = "velocidad";

    // ARRAY DE DOS DIMENSIONES con las 8 imágenes del personaje: [especie][sexo].
    // Mismo orden que los arrays de strings.xml. Ejemplo: [2][1] = hobbit mujer.
    private static final int[][] IMAGENES_BASE = {
            {R.drawable.base_elfo_hombre, R.drawable.base_elfo_mujer},       // 0 Elfo
            {R.drawable.base_enano_hombre, R.drawable.base_enano_mujer},     // 1 Enano
            {R.drawable.base_hobbit_hombre, R.drawable.base_hobbit_mujer},   // 2 Hobbit
            {R.drawable.base_humano_hombre, R.drawable.base_humano_mujer}    // 3 Humano
    };

    // ARRAY con las 5 imágenes de la profesión, en el mismo orden que "profesiones"
    private static final int[] IMAGENES_PROFESION = {
            R.drawable.capa_arquero,    // 0
            R.drawable.capa_guerrero,   // 1
            R.drawable.capa_mago,       // 2
            R.drawable.capa_herrero,    // 3
            R.drawable.capa_minero      // 4
    };

    // Constructor vacío: Android lo necesita para volver a crear el fragmento
    public AvatarFragment() {
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_avatar, container, false);
    }

    // Se ejecuta cuando la vista ya está creada: aquí rellenamos los controles.
    // CUIDADO: no confundir con onCreateView.
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Recogemos el Bundle que nos pasó MainActivity con setArguments
        Bundle datos = getArguments();
        if (datos == null) {
            return;
        }
        String nombre = datos.getString(CLAVE_NOMBRE);
        int sexo = datos.getInt(CLAVE_SEXO);
        int especie = datos.getInt(CLAVE_ESPECIE);
        int profesion = datos.getInt(CLAVE_PROFESION);

        // Nombre y "Mujer · Elfo · Arquero" (los textos salen de los arrays de strings.xml)
        TextView tvNombre = view.findViewById(R.id.tvNombre);
        TextView tvDatos = view.findViewById(R.id.tvDatos);
        tvNombre.setText(nombre);
        tvDatos.setText(getString(R.string.avatar_datos,
                getResources().getStringArray(R.array.sexos)[sexo],
                getResources().getStringArray(R.array.especies)[especie],
                getResources().getStringArray(R.array.profesiones)[profesion]));

        // El avatar: la imagen de abajo según especie y sexo, y encima la de la profesión
        ImageView ivBase = view.findViewById(R.id.ivBase);
        ImageView ivProfesion = view.findViewById(R.id.ivProfesion);
        ivBase.setImageResource(IMAGENES_BASE[especie][sexo]);
        ivProfesion.setImageResource(IMAGENES_PROFESION[profesion]);

        // Los cuatro poderes: barra y texto "valor / máximo"
        mostrarPoder(view, R.id.barraVida, R.id.tvVida, datos.getInt(CLAVE_VIDA), R.integer.max_vida);
        mostrarPoder(view, R.id.barraMagia, R.id.tvMagia, datos.getInt(CLAVE_MAGIA), R.integer.max_magia);
        mostrarPoder(view, R.id.barraFuerza, R.id.tvFuerza, datos.getInt(CLAVE_FUERZA), R.integer.max_fuerza);
        mostrarPoder(view, R.id.barraVelocidad, R.id.tvVelocidad, datos.getInt(CLAVE_VELOCIDAD), R.integer.max_velocidad);
    }

    // Pone el valor de UN poder en su barra y en su texto (por ejemplo, "73 / 100").
    // Recibe como parámetros los id de la barra y del texto, el valor y el id del máximo.
    private void mostrarPoder(View vista, int idBarra, int idTexto, int valor, int idMaximo) {
        LinearProgressIndicator barra = vista.findViewById(idBarra);
        TextView texto = vista.findViewById(idTexto);
        barra.setProgress(valor);
        texto.setText(getString(R.string.valor_poder, valor, getResources().getInteger(idMaximo)));
    }
}