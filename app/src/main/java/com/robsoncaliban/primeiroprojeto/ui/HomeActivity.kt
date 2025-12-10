package com.robsoncaliban.primeiroprojeto.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.robsoncaliban.primeiroprojeto.R
import com.robsoncaliban.primeiroprojeto.data.UserDbHelper
import com.robsoncaliban.primeiroprojeto.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var userDbHelper: UserDbHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        userDbHelper = UserDbHelper(this)
        binding.buttonEntrar.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        val userName = binding.edittextNomeUsuarioHome.text.toString()
        if (userName.isNotEmpty()) {
            val userId = userDbHelper.insertUser(userName)
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("USER_ID", userId)
            startActivity(intent)
        } else {
            Toast.makeText(this, "Por favor, insira seu nome", Toast.LENGTH_SHORT).show()
        }
    }
}