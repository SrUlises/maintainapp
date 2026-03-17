package com.techapp.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.techapp.R
import com.techapp.databinding.FragmentDashboardBinding
import com.techapp.ui.orders.OrdenesAdapter
import com.techapp.utils.Resource

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: DashboardViewModel by viewModels {
        DashboardViewModelFactory(requireContext())
    }
    
    private lateinit var agendaAdapter: OrdenesAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()
        
        viewModel.loadDashboardData()
    }

    private fun setupRecyclerView() {
        agendaAdapter = OrdenesAdapter { orden ->
            val action = DashboardFragmentDirections.actionDashboardToOrdenDetalle(orden.id)
            findNavController().navigate(action)
        }
        binding.rvAgenda.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = agendaAdapter
        }
    }

    private fun observeViewModel() {
        viewModel.tecnicoNombre.observe(viewLifecycleOwner) { nombre ->
            binding.tvWelcome.text = "¡Hola, ${nombre ?: "Técnico"}! Técnico 🛠️"
        }

        viewModel.dashboardState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    // Opcional: mostrar un shimmer o progress
                }
                is Resource.Success -> {
                    val data = resource.data
                    if (data != null) {
                        binding.countPendientes.text = data.pendientes.toString()
                        binding.countProceso.text = data.enProceso.toString()
                        binding.countFinalizadas.text = data.finalizadas.toString()
                        
                        agendaAdapter.submitList(data.agenda)
                    }
                }
                is Resource.Error -> {
                    // Opcional: Mostrar error con Snackbar
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
