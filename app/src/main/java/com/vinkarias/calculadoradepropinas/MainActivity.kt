package com.vinkarias.calculadoradepropinas

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

import java.text.NumberFormat // Para formatear el dinero
import java.util.Locale // Para el formato de moneda chilena

class MainActivity : AppCompatActivity() {

    // Declaración de variables para los componentes de la UI (como declarar TEdits, TLabels en Delphi)
    private lateinit var etMontoTotal: EditText
    private lateinit var rgPorcentajePropina: RadioGroup
    private lateinit var tvMontoPropina: TextView
    private lateinit var tvTotalFinal: TextView
    private lateinit var btnLimpiar: Button


    // Variables para almacenar los valores actuales
    private var montoCuenta: Double = 0.0
    private var porcentajePropina: Double = 10.0 // Por defecto 10%

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Establece el layout XML para esta actividad

        // Inicialización de los componentes de la UI (como crear instancias de TEdits o acceder a ellos)
        etMontoTotal = findViewById(R.id.etMontoTotal) //
        rgPorcentajePropina = findViewById(R.id.rgPorcentajePropina) //
        tvMontoPropina = findViewById(R.id.tvMontoPropina) //
        tvTotalFinal = findViewById(R.id.tvTotalFinal) //
        btnLimpiar = findViewById(R.id.btnLimpiar) //

        // Configurar Listeners (como tus eventos OnChange, OnClick)

        // Listener para el campo de monto total
        etMontoTotal.addTextChangedListener(object : TextWatcher { // Un TextWatcher es como un OnChange para EditText
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                montoCuenta = s.toString().toDoubleOrNull() ?: 0.0 // Convierte texto a Double, si es nulo, 0.0
                calcularYActualizarResultados()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Listener para el RadioGroup de porcentaje de propina
        rgPorcentajePropina.setOnCheckedChangeListener { _, checkedId -> // Como un OnChange para RadioGroup
            porcentajePropina = when (checkedId) {
                R.id.rb10PorCiento -> 10.0
                R.id.rb15PorCiento -> 15.0
                R.id.rb20PorCiento -> 20.0
                else -> 0.0 // Valor por defecto si no se selecciona ninguno (o si hay un error)
            }
            calcularYActualizarResultados()
        }

        // Listener para el botón Limpiar
        btnLimpiar.setOnClickListener { // Como un OnClick para Button
            etMontoTotal.setText("") // Limpia el campo de texto
            rgPorcentajePropina.check(R.id.rb10PorCiento) // Vuelve a seleccionar 10%
            montoCuenta = 0.0 // Resetea el monto
            calcularYActualizarResultados() // Actualiza los resultados (mostrará $0.00)
        }

        // Realizar el cálculo inicial
        calcularYActualizarResultados()
    }

    // Función para calcular y actualizar los TextViews
    private fun calcularYActualizarResultados() {
        val propinaCalculada = CalculadoraUtils.calcularPropina(montoCuenta, porcentajePropina) // Llama a tu utilidad
        val totalFinal = CalculadoraUtils.calcularTotalFinal(montoCuenta, propinaCalculada) // Llama a tu utilidad

        // Formatear y mostrar los resultados (usando la función de formato chileno)
        tvMontoPropina.text = "Propina: ${formatearDinero(propinaCalculada)}"
        tvTotalFinal.text = "Total a pagar: ${formatearDinero(totalFinal)}"
    }

    // Función para formatear dinero en moneda chilena (reutilizada del proyecto anterior)
    private fun formatearDinero(cantidad: Double): String {
        val formato = NumberFormat.getCurrencyInstance(Locale("es", "CL"))
        return formato.format(cantidad)
    }
}