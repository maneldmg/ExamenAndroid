package com.maneldam.examenandroid.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.maneldam.examenandroid.R
import com.maneldam.examenandroid.databinding.FragmentIncidenciesBinding
import com.maneldam.examenandroid.models.IncidenciesEntity
import com.maneldam.examenandroid.viewmodels.IncidenciesViewModel

class IncidenciesFragment : Fragment() {

    private var _binding: FragmentIncidenciesBinding? = null
    private val binding get() = _binding!!
    private val incidenciesViewModel: IncidenciesViewModel by activityViewModels()



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentIncidenciesBinding.inflate(inflater,container,false)
        return binding.root


    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val nom = binding.IncidenciaNom.text
        val incidencia = binding.IncidenciaDesc.text
        val nivellGrav = binding.IncidenciaGravetat.text



        binding.AfegirButton.setOnClickListener {



            val incidencia = IncidenciesEntity(
                0,
                nomAlumn = nom.toString(),
                incident = incidencia.toString(),
                gravityLevel = nivellGrav.toString()
            )
            incidenciesViewModel.addIncidencies(incidencia)

        }


    }

}