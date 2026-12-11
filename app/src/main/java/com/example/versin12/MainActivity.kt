package com.example.versin12

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.versin12.databinding.ActivityMainBinding
import com.example.versin12.fragment.CafeteriasFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.main)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        showData()
        initEvent()
    }

    private fun showData() {
        val nombre = intent.getStringExtra(LoginActivity.EXTRA_NOMBRE_USUARIO) ?: ""
        binding.tvSaludoUsuario.text = if (nombre.isNotEmpty()) {
            "CafeRuta · $nombre"
        } else {
            "CafeRuta"
        }
    }

    private fun initEvent() {
        binding.btnCerrarSesion.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    fun filtrarCafeterias(categoria: String) {
        val fragment = supportFragmentManager.findFragmentById(R.id.fragment_container_vertical)
        if (fragment is CafeteriasFragment) {
            fragment.filtrarCategoria(categoria)
        }
    }
}