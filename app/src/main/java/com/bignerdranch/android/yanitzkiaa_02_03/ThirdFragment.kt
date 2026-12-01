package com.bignerdranch.android.yanitzkiaa_02_03

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment


class ThirdFragment : Fragment(R.layout.third_fragment) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val inputVal = arguments?.getString(ARG_INPUT) ?: ""
        val unitFrom = arguments?.getString(ARG_FROM) ?: ""
        val unitTo = arguments?.getString(ARG_TO) ?: ""
        val resultVal = arguments?.getString(ARG_RESULT) ?: ""

        view.findViewById<TextView>(R.id.tvThirdInput).text = inputVal
        view.findViewById<TextView>(R.id.tvThirdUnitFrom).text = unitFrom
        view.findViewById<TextView>(R.id.tvThirdUnitTo).text = unitTo
        view.findViewById<TextView>(R.id.tvThirdResult).text = "$resultVal $unitTo"

        view.findViewById<Button>(R.id.btnBack).setOnClickListener{
            parentFragmentManager.popBackStack()
        }
    }
    companion object{
        private val ARG_INPUT = "arg_input"
        private val ARG_FROM = "arg_from"
        private val ARG_TO = "arg_to"
        private val ARG_RESULT = "arg_result"

        fun newInstance(inputVal: String, unitFrom: String, unitTo: String, resultVal: String) : ThirdFragment{
            return ThirdFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_INPUT, inputVal)
                    putString(ARG_FROM, unitFrom)
                    putString(ARG_TO, unitTo)
                    putString(ARG_RESULT, resultVal)
                }
            }
        }
    }
}