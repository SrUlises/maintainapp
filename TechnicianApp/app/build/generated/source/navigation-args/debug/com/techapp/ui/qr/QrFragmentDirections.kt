package com.techapp.ui.qr

import android.os.Bundle
import androidx.navigation.NavDirections
import com.techapp.R
import kotlin.Int

public class QrFragmentDirections private constructor() {
  private data class ActionQrFragmentToOrdenDetalleFragment(
    public val ordenId: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_qrFragment_to_ordenDetalleFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("ordenId", this.ordenId)
        return result
      }
  }

  public companion object {
    public fun actionQrFragmentToOrdenDetalleFragment(ordenId: Int): NavDirections =
        ActionQrFragmentToOrdenDetalleFragment(ordenId)
  }
}
