package com.techapp.ui.orders

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.techapp.R
import com.techapp.databinding.FragmentOrdenDetalleBinding
import com.techapp.utils.Resource

class OrdenDetalleFragment : Fragment() {

    private var _binding: FragmentOrdenDetalleBinding? = null
    private val binding get() = _binding!!
    private val args: OrdenDetalleFragmentArgs by navArgs()
    private val viewModel: OrdenDetalleViewModel by viewModels {
        OrdenDetalleViewModelFactory(requireContext())
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOrdenDetalleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.loadDetalle(args.ordenId)
        setupButtons()
        observeDetalle()
        observeActions()
    }

    private fun setupButtons() {
        binding.btnDiagnostico.setOnClickListener {
            val action = OrdenDetalleFragmentDirections
                .actionOrdenDetalleFragmentToDiagnosticoFragment(args.ordenId)
            findNavController().navigate(action)
        }

        binding.btnReparacion.setOnClickListener {
            val action = OrdenDetalleFragmentDirections
                .actionOrdenDetalleFragmentToReparacionFragment(args.ordenId)
            findNavController().navigate(action)
        }

        binding.btnRefacciones.setOnClickListener {
            val action = OrdenDetalleFragmentDirections
                .actionOrdenDetalleFragmentToRefaccionesFragment(args.ordenId)
            findNavController().navigate(action)
        }

        binding.btnFinalizar.setOnClickListener {
            showConfirmFinalizarDialog()
        }
    }

    private fun showConfirmFinalizarDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Finalizar servicio")
            .setMessage("¿Confirmas que la reparación está completa?")
            .setPositiveButton("Sí, finalizar") { _, _ ->
                val action = OrdenDetalleFragmentDirections
                    .actionOrdenDetalleFragmentToFinalizarFragment(args.ordenId)
                findNavController().navigate(action)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun observeDetalle() {
        viewModel.detalleState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressDetalle.visibility = View.VISIBLE
                is Resource.Success -> {
                    binding.progressDetalle.visibility = View.GONE
                    resource.data?.orden?.let { orden ->
                        binding.apply {
                            tvFolioDetalle.text = "Folio: ${orden.folio}"
                            tvClienteDetalle.text = orden.cliente
                            tvEquipoDetalle.text = "${orden.equipo} ${orden.marca} ${orden.modelo}"
                            tvSerieDetalle.text = "Serie: ${orden.numeroSerie ?: "N/A"}"
                            tvProblemaDetalle.text = orden.problemaReportado
                            tvEstadoDetalle.text = orden.estado.replace("_", " ").uppercase()
                            tvDiagnosticoDetalle.text =
                                orden.diagnostico ?: "Sin diagnóstico registrado"
                            tvFechaDetalle.text = "Ingreso: ${orden.fechaIngreso}"

                            // Mostrar/ocultar botones según estado
                            val estado = orden.estado.lowercase()
                            btnDiagnostico.isEnabled = estado == "pendiente"
                            btnReparacion.isEnabled = estado == "en_diagnostico" || estado == "en_reparacion"
                            btnRefacciones.isEnabled = estado == "en_reparacion"
                            btnFinalizar.isEnabled = estado == "en_reparacion"
                        }
                    }

                    // Historial
                    val historial = resource.data?.historial ?: emptyList()
                    val adapter = HistorialAdapter()
                    binding.rvHistorial.adapter = adapter
                    adapter.submitList(historial)
                }
                is Resource.Error -> {
                    binding.progressDetalle.visibility = View.GONE
                }
            }
        }
    }

    private fun observeActions() {
        // Refresh al volver de otros fragments
        findNavController().currentBackStackEntry?.savedStateHandle
            ?.getLiveData<Boolean>("refresh")
            ?.observe(viewLifecycleOwner) { refresh ->
                if (refresh == true) viewModel.loadDetalle(args.ordenId)
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
