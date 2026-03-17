package com.techapp.ui.orders

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.techapp.R
import com.techapp.databinding.FragmentOrdenesBinding
import com.techapp.utils.Resource

class OrdenesFragment : Fragment() {

    private var _binding: FragmentOrdenesBinding? = null
    private val binding get() = _binding!!
    private val viewModel: OrdenesViewModel by viewModels {
        OrdenesViewModelFactory(requireContext())
    }
    private lateinit var adapter: OrdenesAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOrdenesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecycler()
        setupSearch()
        setupSwipeRefresh()
        observeOrdenes()
        viewModel.loadOrdenes()
    }

    private fun setupRecycler() {
        adapter = OrdenesAdapter { orden ->
            val action = OrdenesFragmentDirections
                .actionOrdenesFragmentToOrdenDetalleFragment(orden.id)
            findNavController().navigate(action)
        }
        binding.rvOrdenes.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@OrdenesFragment.adapter
        }
    }

    private fun setupSearch() {
        binding.etBuscar.addTextChangedListener {
            adapter.filter(it.toString())
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.loadOrdenes()
        }
    }

    private fun observeOrdenes() {
        viewModel.ordenesState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.swipeRefresh.isRefreshing = true
                    binding.tvEmpty.visibility = View.GONE
                }
                is Resource.Success -> {
                    binding.swipeRefresh.isRefreshing = false
                    val ordenes = resource.data ?: emptyList()
                    adapter.submitList(ordenes)
                    binding.tvEmpty.visibility = if (ordenes.isEmpty()) View.VISIBLE else View.GONE
                    binding.tvContador.text = "${ordenes.size} orden(es) asignada(s)"
                }
                is Resource.Error -> {
                    binding.swipeRefresh.isRefreshing = false
                    binding.tvEmpty.visibility = View.VISIBLE
                    binding.tvEmpty.text = resource.message ?: "Error al cargar órdenes"
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
