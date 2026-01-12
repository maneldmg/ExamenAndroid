package com.maneldam.examenandroid.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.maneldam.examenandroid.R
import com.maneldam.examenandroid.databinding.FragmentLlistatBinding
import com.maneldam.examenandroid.ui.adapters.IncidenciesAdapter
import com.maneldam.examenandroid.viewmodels.LlistatViewModel

class LlistatFragment : Fragment() {

    private var _binding: FragmentLlistatBinding? = null

    private val binding get() = _binding!!


    private val llistatViewModel: LlistatViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentLlistatBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = IncidenciesAdapter(emptyList())

        binding.recyclerview.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerview.adapter = adapter

        llistatViewModel.incidencies.observe(viewLifecycleOwner){llista->
            adapter.updateData(llista)
        }
    }

}