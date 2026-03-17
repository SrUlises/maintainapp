package com.techapp.ui.diagnosis

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Int
import kotlin.jvm.JvmStatic

public data class DiagnosticoFragmentArgs(
  public val ordenId: Int,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putInt("ordenId", this.ordenId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("ordenId", this.ordenId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): DiagnosticoFragmentArgs {
      bundle.setClassLoader(DiagnosticoFragmentArgs::class.java.classLoader)
      val __ordenId : Int
      if (bundle.containsKey("ordenId")) {
        __ordenId = bundle.getInt("ordenId")
      } else {
        throw IllegalArgumentException("Required argument \"ordenId\" is missing and does not have an android:defaultValue")
      }
      return DiagnosticoFragmentArgs(__ordenId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): DiagnosticoFragmentArgs {
      val __ordenId : Int?
      if (savedStateHandle.contains("ordenId")) {
        __ordenId = savedStateHandle["ordenId"]
        if (__ordenId == null) {
          throw IllegalArgumentException("Argument \"ordenId\" of type integer does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"ordenId\" is missing and does not have an android:defaultValue")
      }
      return DiagnosticoFragmentArgs(__ordenId)
    }
  }
}
