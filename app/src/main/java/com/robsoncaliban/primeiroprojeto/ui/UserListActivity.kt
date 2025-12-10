package com.robsoncaliban.primeiroprojeto.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.robsoncaliban.primeiroprojeto.data.UserDbHelper
import com.robsoncaliban.primeiroprojeto.databinding.ActivityUserListBinding

class UserListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUserListBinding
    private lateinit var userDbHelper: UserDbHelper
    private var userId: Long = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        userId = intent.getLongExtra("USER_ID", -1)
        userDbHelper = UserDbHelper(this)

        val calculations = userDbHelper.getCalculationsForUser(userId)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, calculations)
        binding.listviewUsers.adapter = adapter

        binding.buttonVoltar.setOnClickListener {
            finish()
        }
    }
}
