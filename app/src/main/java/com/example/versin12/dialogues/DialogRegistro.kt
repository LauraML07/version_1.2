package com.example.versin12.dialogues

import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import com.example.versin12.R
import com.example.versin12.databinding.DialogRegistroBinding

class DialogRegistro(
    val onRegistroOk: (String, String, String) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val viewDialog = requireActivity().layoutInflater.inflate(R.layout.dialog_registro, null)
        val binding = DialogRegistroBinding.bind(viewDialog)

        builder.setView(viewDialog)
            .setPositiveButton("Registrar") { dialog, _ ->
                val nombre = binding.etRegNombre.text.toString().trim()
                val usuario = binding.etRegUsuario.text.toString().trim()
                val password = binding.etRegPassword.text.toString().trim()

                if (nombre.isEmpty() || usuario.isEmpty() || password.isEmpty()) {
                    Toast.makeText(requireContext(), "Rellena todos los campos", Toast.LENGTH_SHORT).show()
                    dialog.cancel()
                } else {
                    onRegistroOk(nombre, usuario, password)
                }
            }
            .setNegativeButton("Cancelar") { dialog, _ ->
                dialog.cancel()
            }

        return builder.create()
    }
}