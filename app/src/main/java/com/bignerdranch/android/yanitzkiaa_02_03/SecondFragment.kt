package com.bignerdranch.android.yanitzkiaa_02_03

import androidx.fragment.app.Fragment
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import kotlin.math.pow

class SecondFragment : Fragment(R.layout.second_fragment) {

    private val units = arrayOf("Байт", "Килобайт", "Мегабайт", "Гигабайт")
    private val handler = Handler(Looper.getMainLooper())
    private var timerRunnable: Runnable? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etInput = view.findViewById<EditText>(R.id.etInput)
        val spinnerFrom = view.findViewById<Spinner>(R.id.spinnerFrom)
        val spinnerTo = view.findViewById<Spinner>(R.id.spinnerTo)
        val tvResult = view.findViewById<TextView>(R.id.tvResult)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculate)

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, units)
        spinnerFrom.adapter = adapter
        spinnerTo.adapter = adapter

        btnCalculate.setOnClickListener{
            val inputText = etInput.text.toString()
            val inputValue = inputText.toDoubleOrNull()

            if(inputValue == null){
                Toast.makeText(requireContext(), "Введите коректное число", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val fromIndex = spinnerFrom.selectedItemPosition
            val toIndex = spinnerTo.selectedItemPosition

            val bytes = inputValue * 1024.0.pow(fromIndex)
            val result = bytes / 1024.0.pow(toIndex)

            val formattedResult = String.format("%.4f", result).trimEnd('0').trimEnd('.')

            tvResult.text = formattedResult
            btnCalculate.isEnabled = false

            timerRunnable = Runnable {
                if (isAdded && view != null) {
                    val thirdFragment = ThirdFragment.newInstance(
                        inputVal = inputText,
                        unitFrom = units[fromIndex],
                        unitTo = units[toIndex],
                        resultVal = formattedResult
                    )
                    parentFragmentManager.beginTransaction()
                        .replace(R.id.fragmentСontainer, thirdFragment)
                        .addToBackStack(null)
                        .commitAllowingStateLoss()
                }
            }
            handler.postDelayed(timerRunnable!!, 2000)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        timerRunnable?.let { handler.removeCallbacks(it) }
    }
}