package com.techapp.ui.orders

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.*
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.techapp.api.RetrofitClient
import com.techapp.databinding.ItemHistorialBinding
import com.techapp.models.HistorialItem
import com.techapp.models.OrdenDetalleResponse
import com.techapp.utils.Resource
import com.techapp.utils.SessionManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class OrdenDetalleViewModel(private val context: Context) : ViewModel() {

    private val sessionManager = SessionManager(context)
    private val api = RetrofitClient.apiService

    private val _detalleState = MutableLiveData<Resource<OrdenDetalleResponse>>()
    val detalleState: LiveData<Resource<OrdenDetalleResponse>> = _detalleState

    fun loadDetalle(ordenId: Int) {
        viewModelScope.launch {
            _detalleState.value = Resource.Loading()
            try {
                val token = sessionManager.token.first() ?: return@launch
                val response = api.getOrdenDetalle("Bearer $token", ordenId)
                if (response.isSuccessful && response.body()?.success == true) {
                    _detalleState.value = Resource.Success(response.body()!!)
                } else {
                    _detalleState.value = Resource.Error("Error al cargar detalle")
                }
            } catch (e: Exception) {
                _detalleState.value = Resource.Error("Sin conexión: ${e.localizedMessage}")
            }
        }
    }
}

class OrdenDetalleViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        OrdenDetalleViewModel(context) as T
}

// ── Historial Adapter ────────────────────────────────────────────────────────
class HistorialAdapter : ListAdapter<HistorialItem, HistorialAdapter.VH>(Diff()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(
        ItemHistorialBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    inner class VH(private val b: ItemHistorialBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: HistorialItem) {
            b.tvAccion.text = item.accion
            b.tvDescripcion.text = item.descripcion
            b.tvTecnicoHist.text = item.tecnico
            b.tvFechaHist.text = item.fecha
        }
    }

    class Diff : DiffUtil.ItemCallback<HistorialItem>() {
        override fun areItemsTheSame(a: HistorialItem, b: HistorialItem) = a.id == b.id
        override fun areContentsTheSame(a: HistorialItem, b: HistorialItem) = a == b
    }
}
