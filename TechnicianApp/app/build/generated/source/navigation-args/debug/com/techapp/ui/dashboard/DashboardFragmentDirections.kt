package com.techapp.ui.dashboard

import android.os.Bundle
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.techapp.R
import kotlin.Int

public class DashboardFragmentDirections private constructor() {
  private data class ActionDashboardToOrdenDetalle(
    public val ordenId: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_dashboard_to_orden_detalle

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("ordenId", this.ordenId)
        return result
      }
  }

  public companion object {
    public fun actionDashboardToOrdenDetalle(ordenId: Int): NavDirections =
        ActionDashboardToOrdenDetalle(ordenId)

    public fun actionDashboardToQr(): NavDirections =
        ActionOnlyNavDirections(R.id.action_dashboard_to_qr)

    public fun actionDashboardToOrdenes(): NavDirections =
        ActionOnlyNavDirections(R.id.action_dashboard_to_ordenes)
  }
}
