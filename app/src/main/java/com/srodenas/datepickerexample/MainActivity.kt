package com.srodenas.datepickerexample

import android.icu.util.Calendar
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.datepicker.MaterialDatePicker
import com.srodenas.datepickerexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        proveButtonPicker()
    }

    /*
    MaterialDatePicker es el widget moderno que se utiliza hora en Android.

    1.- MaterialDatePicker es una clase estática, que incorpora una clase interna también estática Builder
    2.- Builder contiene un método dataPicker() que prepara una instancia personalizada para construir el selector de fechas.
    Devuelve un objeto de tipo MaterialDatePicker.Builder<Long>
    3.- Ponemos el titulo y con build() construimos el objeto de tipo MaterialDatePicker<Long>,
    porque long es lo que utilizamos para la fecha en milisegundos.
    4.- Llamamos al Dialogo que nos mostrará el widget con botón de Aceptar y Cancelar.
    5.- Implementamos la lógica (lambda) en  addOnPositiveButtonClickListener, para recoger el evento del Aceptar y la fecha en formato long.
    6.- Con el objeto Calendar, lo que hacemos es ayudarnos para convertir ese long devuelto a día, mes y año.


____________________________________________________________________________________________________

   Para entender lo que sucede después con el método addOnPositiveButtonClickListener, te lo explico con un botón de tipo Button que si lo conoces.

   Atento.....
      "Recuerda que un listener de un botón, necesita un objeto que implemente de una interfaz cuyo método esté sobreescrito por aquella lógica que queramos ponerle, en este caso
       el método es onClick()"


    * Sin lambdas y a sangre.

            class MiClickListener : View.OnClickListener {
                override fun onClick (v: View?) { //Codigo que debemos sobreescribir. Lo que quiero que haga al hacer click el botón}
            }
           .........
           boton.setOnClickListener( MiClickListener())

           //Imagina el coñazo de tener que crear tantas clases como MiClickListener, para cada uno de los eventos de todos los botones.


    * Con clases Anómimas. Recuerda, que setOnClickListener, necesita un objeto que implemente de View.OnClickListener. En este caso, no crearemos ninguna clase explícita. Antes de que
    veas el código, recuerda que en una clase anónima, no necesitamos crear la clase explicitamente como antes y sólo instanciar de una clase sin nombre que implemente el código en el
    único método que marca su interfaz.

          boton.setOnClickListener(

              object : View.OnClickListener {
                override fun onClick (v:View?) { //Código que debemos sobreescribir. Lo que quiero que haga}
              }

          )

    * Con lambdas (Mucho más sencillo y se puede hacer, porque la interfaz sólo tiene un único método que sobreescribir)

          boton.setOnclickListener{  vista -> //codigo que debe ejecutar cuando se produzca el evento click asociado a este listener. Renombramos it con vista de tipo View }



Si lo has entendido, ahora toca con el datePicker que es exactamente lo mismo que antes. El código que define el método addOnPositive..., es justamente la lógica que queremos
cuando el usuario haya pulsado sobre el botón aceptar que hay dentro del DialogoFragment o Ventana que se abra, para que me entiendas. Si te das cuenta, el único parámetro es fecha y
te lo devuelve en un long. Por eso, hacemos una conversión de ese long a un Calendar (objeto que nos da la configuración de fecha actual del sistema),
 que posteriormente nos ayudará a sacar el día, mes y año a partir de un long que ha devuelto el widget. Es decir  seleccionamos fecha --> long -->Calendar --> día, mes, año




         datePicker.addOnPositiveButtonClickListener( necesitamos un objeto que implemente de la interfaz y sobreescriba el único método llamado onPositiveButtonClick(fecha: Long)

     */

    private fun proveButtonPicker() {
        binding.button.setOnClickListener{
            val datePicker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Rafa, selecciona una fecha")
                .build()

            datePicker.show(supportFragmentManager, "DATE_PICKER")
            datePicker.addOnPositiveButtonClickListener {
                    fecha->
                val calendar = Calendar.getInstance()
                calendar.timeInMillis = fecha

                val dia = calendar.get(Calendar.DAY_OF_MONTH)
                val mes = calendar.get(Calendar.MONTH) + 1
                val anio = calendar.get(Calendar.YEAR)

                Toast.makeText(this, "La fecha seleccionada es $dia/$mes/$anio", Toast.LENGTH_LONG).show()
                binding.txtFecha.setText("$dia/$mes/$anio")
            }


        }



    }
}