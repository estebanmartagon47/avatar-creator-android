package com.esteban.miavatar;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import java.util.Random;

// ÚNICA Activity de la app. Implementa la interfaz OnDialogoListener:
// así los diálogos pueden avisarle de lo que ha elegido el usuario.
public class MainActivity extends AppCompatActivity implements OnDialogoListener {

    // CONSTANTES: claves para guardar los datos al girar la pantalla
    private static final String ESTADO_NOMBRE = "estado_nombre";
    private static final String ESTADO_SEXO = "estado_sexo";
    private static final String ESTADO_ESPECIE = "estado_especie";

    // CONSTANTES: etiquetas (tags) para identificar los fragmentos y los diálogos
    private static final String TAG_BIENVENIDA = "bienvenida";
    private static final String TAG_AVATAR = "avatar";
    private static final String TAG_DIALOGO = "dialogo";

    // ATRIBUTOS: los datos que se van recogiendo con los diálogos
    private String nombre;
    private int sexo;
    private int especie;

    // Objeto que genera números al azar para los poderes
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Botón Reiniciar: su listener llama a empezar()
        Button btnReiniciar = findViewById(R.id.btnReiniciar);
        btnReiniciar.setOnClickListener(v -> empezar());

        if (savedInstanceState == null) {
            // Primera vez que se abre la app: bienvenida y primer diálogo
            empezar();
        } else {
            // La Activity se ha vuelto a crear (por ejemplo, al girar la pantalla).
            // Android recupera por sí mismo los fragmentos y el diálogo abierto;
            // nosotros recuperamos los datos que ya se habían elegido.
            nombre = savedInstanceState.getString(ESTADO_NOMBRE);
            sexo = savedInstanceState.getInt(ESTADO_SEXO);
            especie = savedInstanceState.getInt(ESTADO_ESPECIE);
        }
    }

    // Se ejecuta antes de que la Activity se destruya al girar: guardamos los datos en el Bundle
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(ESTADO_NOMBRE, nombre);
        outState.putInt(ESTADO_SEXO, sexo);
        outState.putInt(ESTADO_ESPECIE, especie);
    }

    // VOLVER AL PRINCIPIO: borra los datos, muestra la bienvenida y abre el primer diálogo
    private void empezar() {
        nombre = null;
        sexo = 0;
        especie = 0;
        mostrarFragmento(new BienvenidaFragment(), TAG_BIENVENIDA);
        mostrarDialogo(new DialogoNombre());
    }

    // Pone un fragmento en el hueco "contenedor" de activity_main.xml.
    // El FragmentManager empieza una transacción, REEMPLAZA el contenido y la confirma (commit).
    private void mostrarFragmento(Fragment fragmento, String tag) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.contenedor, fragmento, tag)
                .commit();
    }

    // Abre un diálogo MODAL: setCancelable(false) impide cerrarlo tocando fuera o con Atrás
    private void mostrarDialogo(DialogFragment dialogo) {
        dialogo.setCancelable(false);
        dialogo.show(getSupportFragmentManager(), TAG_DIALOGO);
    }

    // ---------- Lo que exige la interfaz OnDialogoListener: lo llaman los diálogos ----------

    @Override
    public void onNombreAceptado(String nombre) {
        if (nombre.isEmpty()) {
            // Nombre vacío: mensaje de error y volvemos a pedirlo
            Toast.makeText(this, R.string.error_nombre, Toast.LENGTH_SHORT).show();
            mostrarDialogo(new DialogoNombre());
            return;
        }
        this.nombre = nombre;   // this.nombre = el atributo; nombre = el parámetro recibido
        mostrarDialogo(new DialogoSexo());
    }

    @Override
    public void onSexoAceptado(int sexo) {
        this.sexo = sexo;
        mostrarDialogo(new DialogoEspecie());
    }

    @Override
    public void onEspecieAceptada(int especie) {
        this.especie = especie;
        mostrarDialogo(new DialogoProfesion());
    }

    @Override
    public void onProfesionAceptada(int profesion) {
        // Último diálogo: ya están los cuatro datos, así que mostramos el avatar
        mostrarAvatar(profesion);
    }

    @Override
    public void onDialogoCancelado() {
        // Nos quedamos en la bienvenida. Con el botón Reiniciar se vuelve a empezar.
        Toast.makeText(this, R.string.creacion_cancelada, Toast.LENGTH_SHORT).show();
    }

    // Sortea los poderes, guarda los datos en un Bundle y muestra AvatarFragment
    private void mostrarAvatar(int profesion) {
        Bundle datos = new Bundle();
        datos.putString(AvatarFragment.CLAVE_NOMBRE, nombre);
        datos.putInt(AvatarFragment.CLAVE_SEXO, sexo);
        datos.putInt(AvatarFragment.CLAVE_ESPECIE, especie);
        datos.putInt(AvatarFragment.CLAVE_PROFESION, profesion);
        datos.putInt(AvatarFragment.CLAVE_VIDA, sortear(R.integer.max_vida));
        datos.putInt(AvatarFragment.CLAVE_MAGIA, sortear(R.integer.max_magia));
        datos.putInt(AvatarFragment.CLAVE_FUERZA, sortear(R.integer.max_fuerza));
        datos.putInt(AvatarFragment.CLAVE_VELOCIDAD, sortear(R.integer.max_velocidad));

        AvatarFragment avatar = new AvatarFragment();
        avatar.setArguments(datos);   // le pasamos el Bundle al fragmento
        mostrarFragmento(avatar, TAG_AVATAR);
    }

    // Devuelve un número al azar entre 0 y el máximo (incluido).
    // nextInt(n) da un número de 0 a n-1, por eso le sumamos 1 al máximo.
    private int sortear(int idMaximo) {
        int maximo = getResources().getInteger(idMaximo);
        return random.nextInt(maximo + 1);
    }
}