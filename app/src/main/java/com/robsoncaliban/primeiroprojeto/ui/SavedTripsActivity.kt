package com.robsoncaliban.primeiroprojeto.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import com.robsoncaliban.primeiroprojeto.R
import com.robsoncaliban.primeiroprojeto.adapter.TripAdapter
import com.robsoncaliban.primeiroprojeto.data.AppDatabase
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class SavedTripsActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var recyclerView: RecyclerView
    private lateinit var tripAdapter: TripAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_saved_trips)

        db = AppDatabase.getInstance(this)
        recyclerView = findViewById(R.id.recyclerview_trips)
        tripAdapter = TripAdapter(emptyList())
        recyclerView.adapter = tripAdapter

        lifecycleScope.launch {
            db.viagemDao().getAll().collect { trips ->
                tripAdapter.updateTrips(trips)
            }
        }
    }
}
