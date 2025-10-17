package com.example.mylistview;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView lista;
    private TextView textoInfo; // cambiado el id para que coincida con el XML adaptado

    // Guardamos el último RadioButton para poder desmarcarlo
    private RadioButton radioButton_pulsado = null;

    private ArrayList<Encapsulador> datos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vincula los elementos del layout XML con el código
        lista = findViewById(R.id.lista);
        textoInfo = findViewById(R.id.textoInfo);

        // Carga los datos que se mostrarán en la lista
        cargarDatos();

        // Configura el adaptador personalizado usando la clase abstracta Adaptador
        lista.setAdapter(new Adaptador(this, R.layout.entrada, datos) {
            @Override
            public void onEntrada(Object entrada, View view) {
                // Conversión del objeto genérico a tipo Encapsulador
                Encapsulador e = (Encapsulador) entrada;

                // Referencias a los elementos del layout "entrada.xml"
                TextView textoSuperior = view.findViewById(R.id.texto_titulo);
                TextView textoInferior = view.findViewById(R.id.texto_datos);
                ImageView imagen = view.findViewById(R.id.imagen);
                RadioButton miRadio = view.findViewById(R.id.boton);

                // Asignación de los valores del objeto Encapsulador
                textoSuperior.setText(e.get_textoTitulo());
                textoInferior.setText(e.get_textoContenido());
                imagen.setImageResource(e.get_idimagen());

                miRadio.setChecked(miRadio == radioButton_pulsado);

                // Listener que gestiona la selección de un RadioButton
                miRadio.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        // Desmarca el anterior si existe
                        if (radioButton_pulsado != null && radioButton_pulsado != miRadio) {
                            radioButton_pulsado.setChecked(false);
                        }
                        // Guarda el nuevo RadioButton seleccionado
                        radioButton_pulsado = miRadio;
                        // Muestra el título del elemento seleccionado en el texto inferior
                        textoInfo.setText("Seleccionado: " + e.get_textoTitulo());
                    }
                });
            }
        });
    }

    //Carga manualmente una lista de productos con imagen, título y descripción.
    private void cargarDatos() {
        datos.add(new Encapsulador(R.drawable.sweatpants_realtree_black, "SWEATPANTS REALTREE BLACK", "Cold Culture", false));
        datos.add(new Encapsulador(R.drawable.garden_burgundy_t_shirt, "GARDEN BURGUNDY T-SHIRT", "Scuffer", false));
        datos.add(new Encapsulador(R.drawable.new_chester_blue_shirt, "NEW CHESTER BLUE SHIRT", "Scuffers", false));
        datos.add(new Encapsulador(R.drawable.distress_curved_hoodie_pink, "DISTRESS CURVES HOODIE PINK", "Cold Culture", false));
        datos.add(new Encapsulador(R.drawable.chast_cordury_off_sand_cbb, "CHAST CORDURY OFF SAND CBB", "Eme Studios", false));
        datos.add(new Encapsulador(R.drawable.desire_healther_grey_full_zip, "DESIRE HEALTHER GREY FULL ZIP", "Eme Studios", false));
    }
}
