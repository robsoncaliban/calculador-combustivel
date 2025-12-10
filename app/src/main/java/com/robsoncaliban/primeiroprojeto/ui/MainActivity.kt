package com.robsoncaliban.primeiroprojeto.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.robsoncaliban.primeiroprojeto.business.CalculadorBusiness
import com.robsoncaliban.primeiroprojeto.R
import com.robsoncaliban.primeiroprojeto.data.UserDbHelper
import com.robsoncaliban.primeiroprojeto.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityMainBinding
    private val calculadorBusiness = CalculadorBusiness()
    private lateinit var userDbHelper: UserDbHelper
    private var userId: Long = -1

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

        userId = intent.getLongExtra("USER_ID", -1)
        userDbHelper = UserDbHelper(this)

        binding.buttonCalcularIda.setOnClickListener(this)
        binding.buttonCalcularIdaVolta.setOnClickListener(this)
        binding.buttonListarUsuarios.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.button_listar_usuarios -> {
                val intent = Intent(this, UserListActivity::class.java)
                intent.putExtra("USER_ID", userId)
                startActivity(intent)
            }
            R.id.button_calcular_ida, R.id.button_calcular_ida_volta -> {
                val distanciaStr = binding.edittextDintancia.text.toString()
                val consumoStr = binding.edittextConsumo.text.toString()
                val valorGasolinaStr = binding.edittextValorGasolina.text.toString()

                if (!calculadorBusiness.validarValores(distanciaStr, consumoStr, valorGasolinaStr)) {
                    Toast.makeText(this, R.string.informe_os_dados_error, Toast.LENGTH_SHORT).show()
                    return
                }

                val distancia = distanciaStr.toDouble()
                val consumo = consumoStr.toDouble()
                val valorGasolina = valorGasolinaStr.toDouble()
                val multiplicador = if (v.id == R.id.button_calcular_ida) 1 else 2
                calcularEExibirResultado(distancia, consumo, valorGasolina, multiplicador)
            }
        }
    }

    private fun calcularEExibirResultado(
        distancia: Double,
        consumo: Double,
        valorGasolina: Double,
        multiplicador: Int
    ) {
        val litros = calculadorBusiness.calcularLitros(distancia, consumo) * multiplicador
        val custo = calculadorBusiness.calcularCusto(litros, valorGasolina)

        userDbHelper.insertCalculation(userId, distancia, consumo, valorGasolina, litros, custo)

        binding.textviewQuantidadeGasolina.text = String.format("%.2f L", litros)
        binding.textviewCustoTotal.text = String.format("R$ %.2f", custo)
    }
}
