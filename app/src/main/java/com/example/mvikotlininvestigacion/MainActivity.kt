package com.example.mvikotlininvestigacion

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.activity.viewModels
import com.example.mvikotlininvestigacion.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private val viewModel: CounterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtCount = findViewById<TextView>(R.id.txtCount)
        val btnInc = findViewById<Button>(R.id.btnInc)
        val btnDec = findViewById<Button>(R.id.btnDec)

        lifecycleScope.launchWhenStarted {
            viewModel.state.collect { state ->
                txtCount.text = state.count.toString()
            }
        }

        btnInc.setOnClickListener {
            viewModel.handleIntent(CounterIntent.Increment)
        }

        btnDec.setOnClickListener {
            viewModel.handleIntent(CounterIntent.Decrement)
        }
    }
}
