package com.techapp.ui.orders

import android.os.Bundle
import androidx.navigation.NavDirections
import com.techapp.R
import kotlin.Int

public class OrdenDetalleFragmentDirections private constructor() {
  private data class ActionOrdenDetalleFragmentToDiagnosticoFragment(
    public val ordenId: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_ordenDetalleFragment_to_diagnosticoFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("ordenId", this.ordenId)
        return result
      }
  }

  private data class ActionOrdenDetalleFragmentToReparacionFragment(
    public val ordenId: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_ordenDetalleFragment_to_reparacionFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("ordenId", this.ordenId)
        return result
      }
  }

  private data class ActionOrdenDetalleFragmentToRefaccionesFragment(
    public val ordenId: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_ordenDetalleFragment_to_refaccionesFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("ordenId", this.ordenId)
        return result
      }
  }

  private data class ActionOrdenDetalleFragmentToFinalizarFragment(
    public val ordenId: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_ordenDetalleFragment_to_finalizarFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("ordenId", this.ordenId)
        return result
      }
  }

  public companion object {
    public fun actionOrdenDetalleFragmentToDiagnosticoFragment(ordenId: Int): NavDirections =
        ActionOrdenDetalleFragmentToDiagnosticoFragment(ordenId)

    public fun actionOrdenDetalleFragmentToReparacionFragment(ordenId: Int): NavDirections =
        ActionOrdenDetalleFragmentToReparacionFragment(ordenId)

    public fun actionOrdenDetalleFragmentToRefaccionesFragment(ordenId: Int): NavDirections =
        ActionOrdenDetalleFragmentToRefaccionesFragment(ordenId)

    public fun actionOrdenDetalleFragmentToFinalizarFragment(ordenId: Int): NavDirections =
        ActionOrdenDetalleFragmentToFinalizarFragment(ordenId)
  }
}
