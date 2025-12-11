package com.robsoncaliban.primeiroprojeto.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.robsoncaliban.primeiroprojeto.R
import com.robsoncaliban.primeiroprojeto.business.CalculadorBusiness
import com.robsoncaliban.primeiroprojeto.data.AppDatabase
import com.robsoncaliban.primeiroprojeto.data.UserPreferences
import com.robsoncaliban.primeiroprojeto.data.Viagem
import com.robsoncaliban.primeiroprojeto.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityMainBinding
    private val calculadorBusiness = CalculadorBusiness()
    private lateinit var db: AppDatabase
    private lateinit var prefs: UserPreferences

    private var ultimoLitros: Double? = null
    private var ultimoCusto: Double? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getInstance(this)
        prefs = UserPreferences(this)

        lifecycleScope.launch {
            prefs.userName.collect { nome ->
                if (nome.isNotEmpty()) {
                    binding.textviewUserName.text = "Olá, $nome"
                }
            }
        }

        binding.buttonSalvar.setOnClickListener { showSaveTripDialog() }
        binding.buttonCalcularIda.setOnClickListener(this)
        binding.buttonCalcularIdaVolta.setOnClickListener(this)
        binding.buttonViagensSalvas.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        when (v?.id) {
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
            R.id.button_viagens_salvas -> {
                val intent = Intent(this, SavedTripsActivity::class.java)
                startActivity(intent)
            }
        }
    }

    private fun calcularEExibirResultado(
        distancia: Double,
        consumo: Double,
        valorGasolina: Double,
        multiplicador: Int
    ) {
        ultimoLitros = calculadorBusiness.calcularLitros(distancia, consumo) * multiplicador
        ultimoCusto = calculadorBusiness.calcularCusto(ultimoLitros!!, valorGasolina)

        binding.textviewQuantidadeGasolina.text = String.format("%.2f L", ultimoLitros)
        binding.textviewCustoTotal.text = String.format("R$ %.2f", ultimoCusto)
    }

    private fun showSaveTripDialog() {
        if (ultimoCusto == null || ultimoLitros == null) {
            Toast.makeText(this, "Calcule a viagem primeiro!", Toast.LENGTH_SHORT).show()
            return
        }

        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_save_trip, null)
        val tripNameEditText = dialogView.findViewById<EditText>(R.id.edittext_trip_name)

        AlertDialog.Builder(this)
            .setTitle("Salvar Viagem")
            .setView(dialogView)
            .setPositiveButton("Salvar") { _, _ ->
                val nomeViagem = tripNameEditText.text.toString()
                if (nomeViagem.isNotEmpty()) {
                    salvarViagem(nomeViagem)
                } else {
                    Toast.makeText(this, "Digite um nome para a viagem", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun salvarViagem(nomeViagem: String) {
        val distancia = binding.edittextDintancia.text.toString().toDouble()
        val consumo = binding.edittextConsumo.text.toString().toDouble()
        val valorGasolina = binding.edittextValorGasolina.text.toString().toDouble()

        val viagem = Viagem(
            nome = nomeViagem,
            distancia = distancia,
            consumo = consumo,
            valorGasolina = valorGasolina,
            litros = ultimoLitros!!,
            custo = ultimoCusto!!
        )

        lifecycleScope.launch {
            db.viagemDao().salvar(viagem)
            Toast.makeText(this@MainActivity, "Viagem '$nomeViagem' salva!", Toast.LENGTH_SHORT).show()
        }
    }
}