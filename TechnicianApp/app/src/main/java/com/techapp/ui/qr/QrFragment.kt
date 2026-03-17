package com.techapp.ui.qr

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.journeyapps.barcodescanner.BarcodeCallback
import com.journeyapps.barcodescanner.BarcodeResult
import com.techapp.databinding.FragmentQrBinding
import com.techapp.utils.Resource

class QrFragment : Fragment() {

    private var _binding: FragmentQrBinding? = null
    private val binding get() = _binding!!
    private val viewModel: QrViewModel by viewModels {
        QrViewModelFactory(requireContext())
    }

    private var isProcessing = false

    private val cameraPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) startScanner() else showError("Se requiere permiso de cámara")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentQrBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        checkCameraPermission()
        observeQrResult()

        binding.btnManual.setOnClickListener {
            val serie = binding.etSerieManual.text.toString().trim()
            if (serie.isNotEmpty()) {
                buscarPorSerie(serie)
            } else {
                showError("Ingresa el número de serie")
            }
        }
    }

    private fun checkCameraPermission() {
        when {
            ContextCompat.checkSelfPermission(
                requireContext(), Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED -> startScanner()
            else -> cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    private fun startScanner() {
        binding.barcodeView.decodeContinuous(object : BarcodeCallback {
            override fun barcodeResult(result: BarcodeResult?) {
                result?.text?.let { text ->
                    if (!isProcessing) {
                        isProcessing = true
                        binding.barcodeView.pause()
                        buscarPorSerie(text)
                    }
                }
            }
        })
    }

    private fun buscarPorSerie(serie: String) {
        viewModel.buscarPorQR(serie)
    }

    private fun observeQrResult() {
        viewModel.qrState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressQr.visibility = View.VISIBLE
                is Resource.Success -> {
                    binding.progressQr.visibility = View.GONE
                    val ordenId = resource.data?.orden?.id ?: return@observe
                    val action = QrFragmentDirections
                        .actionQrFragmentToOrdenDetalleFragment(ordenId)
                    findNavController().navigate(action)
                }
                is Resource.Error -> {
                    binding.progressQr.visibility = View.GONE
                    isProcessing = false
                    binding.barcodeView.resume()
                    showError(resource.message ?: "Equipo no encontrado")
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if (ContextCompat.checkSelfPermission(
                requireContext(), Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            binding.barcodeView.resume()
            isProcessing = false
        }
    }

    override fun onPause() {
        super.onPause()
        binding.barcodeView.pause()
    }

    private fun showError(msg: String) {
        Snackbar.make(binding.root, msg, Snackbar.LENGTH_LONG).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
