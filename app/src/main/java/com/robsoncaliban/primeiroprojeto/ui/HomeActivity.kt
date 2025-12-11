package com.robsoncaliban.primeiroprojeto.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.robsoncaliban.primeiroprojeto.R
import com.robsoncaliban.primeiroprojeto.data.UserPreferences
import com.robsoncaliban.primeiroprojeto.databinding.ActivityHomeBinding
import kotlinx.coroutines.launch

class HomeActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var prefs: UserPreferences


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = UserPreferences(this)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.buttonEntrar.setOnClickListener(this)
        lifecycleScope.launch {
            prefs.userName.collect { nome ->
                if (nome.isNotEmpty()) {
                    binding.edittextNome.setText(nome)
                }
            }
        }
    }

    override fun onClick(v: View?) {
        val nome = binding.edittextNome.text.toString()
        lifecycleScope.launch {
            prefs.saveUserName(nome)
            Toast.makeText(this@HomeActivity, "Nome salvo!", Toast.LENGTH_SHORT).show()
        }
        val intent: Intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }
}