package com.example.juegodecolores

import android.app.AlertDialog
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import android.widget.Button
import androidx.navigation.fragment.findNavController

class WelcomeFragment : Fragment(R.layout.fragment_welcome) {

    lateinit var rulesButton: Button
    lateinit var startButton: Button

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rulesButton = view.findViewById<Button>(R.id.rulesButton)
        startButton = view.findViewById<Button>(R.id.startButton)

        setupClickListeners()
        showRulesDialog()
    }

    private fun setupClickListeners() {
        rulesButton.setOnClickListener {
            showRulesDialog()
        }

        startButton.setOnClickListener {
            findNavController().navigate(R.id.action_welcomeFragment_to_gameFragment)
        }
    }

    private fun showRulesDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle(getString(R.string.rules_title))
            .setMessage(getString(R.string.rules_message))
            .setPositiveButton(getString(R.string.ok_button)) { dialog, _ ->
                dialog.dismiss()
            }
            .setCancelable(false)
            .show()
    }

}