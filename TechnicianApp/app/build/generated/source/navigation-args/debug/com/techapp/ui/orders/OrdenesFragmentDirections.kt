package com.techapp.ui.orders

import android.os.Bundle
import androidx.navigation.NavDirections
import com.techapp.R
import kotlin.Int

public class OrdenesFragmentDirections private constructor() {
  private data class ActionOrdenesFragmentToOrdenDetalleFragment(
    public val ordenId: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_ordenesFragment_to_ordenDetalleFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("ordenId", this.ordenId)
        return result
      }
  }

  public companion object {
    public fun actionOrdenesFragmentToOrdenDetalleFragment(ordenId: Int): NavDirections =
        ActionOrdenesFragmentToOrdenDetalleFragment(ordenId)
  }
}
