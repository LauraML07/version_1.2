package com.example.versin12

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.versin12.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    companion object {
        const val EXTRA_NOMBRE_USUARIO = "extra_nombre_usuario"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.main)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initEvent()
    }

    private fun initEvent() {
        binding.btnLogin.setOnClickListener {
            iniciarLogin()
        }
    }

    private fun iniciarLogin() {
        val userInput = binding.etUsuario.text.toString().trim()
        val passInput = binding.etPassword.text.toString().trim()

        if (estaLogeado(userInput, passInput)) {
            val intent = Intent(this, MainActivity::class.java).apply {
                putExtra(EXTRA_NOMBRE_USUARIO, userInput)
            }
            startActivity(intent)
            finish()
        } else {
            showMSG("Introduce un usuario y una contraseña de al menos 4 caracteres")
        }
    }

    private fun estaLogeado(usuario: String, password: String): Boolean {
        return usuario.isNotEmpty() && password.length >= 4
    }

    private fun showMSG(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}