package com.techapp.models

import com.google.gson.annotations.SerializedName

// ─── AUTH ───────────────────────────────────────────────
data class LoginRequest(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String
)

data class LoginResponse(
    @SerializedName("message") val message: String?,
    @SerializedName("token") val token: String?,
    @SerializedName("user") val user: UserInfo?
)

data class UserInfo(
    @SerializedName("id") val id: Int,
    @SerializedName("nombre") val nombre: String?,
    @SerializedName("email") val email: String,
    @SerializedName("rol") val rol: String?
)

// ─── ÓRDENES ────────────────────────────────────────────
data class OrdenServicio(
    @SerializedName("id") val id: Int,
    @SerializedName("folio") val folio: String,
    @SerializedName("cliente") val cliente: String,
    @SerializedName("equipo") val equipo: String,
    @SerializedName("marca") val marca: String?,
    @SerializedName("modelo") val modelo: String?,
    @SerializedName("numero_serie") val numeroSerie: String?,
    @SerializedName("problema_reportado") val problemaReportado: String,
    @SerializedName("estado") val estado: String,
    @SerializedName("prioridad") val prioridad: String,
    @SerializedName("fecha_ingreso") val fechaIngreso: String,
    @SerializedName("fecha_estimada") val fechaEstimada: String?,
    @SerializedName("diagnostico") val diagnostico: String?,
    @SerializedName("observaciones") val observaciones: String?
)

data class OrdenesResponse(
    @SerializedName("success") val success: Boolean,
    @SerializedName("ordenes") val ordenes: List<OrdenServicio>?,
    @SerializedName("message") val message: String?
)

data class OrdenDetalleResponse(
    @SerializedName("success") val success: Boolean,
    @SerializedName("orden") val orden: OrdenServicio?,
    @SerializedName("historial") val historial: List<HistorialItem>?,
    @SerializedName("refacciones") val refacciones: List<RefaccionUsada>?,
    @SerializedName("message") val message: String?
)

// ─── HISTORIAL ──────────────────────────────────────────
data class HistorialItem(
    @SerializedName("id") val id: Int,
    @SerializedName("accion") val accion: String,
    @SerializedName("descripcion") val descripcion: String,
    @SerializedName("tecnico") val tecnico: String,
    @SerializedName("fecha") val fecha: String
)

// ─── DIAGNÓSTICO ────────────────────────────────────────
data class DiagnosticoRequest(
    @SerializedName("orden_id") val ordenId: Int,
    @SerializedName("diagnostico") val diagnostico: String,
    @SerializedName("estado") val estado: String = "en_diagnostico"
)

// ─── REPARACIÓN ─────────────────────────────────────────
data class ReparacionRequest(
    @SerializedName("orden_id") val ordenId: Int,
    @SerializedName("acciones") val acciones: String,
    @SerializedName("observaciones") val observaciones: String?,
    @SerializedName("estado") val estado: String = "en_reparacion"
)

// ─── REFACCIONES ────────────────────────────────────────
data class Refaccion(
    @SerializedName("id") val id: Int,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("codigo") val codigo: String,
    @SerializedName("stock") val stock: Int,
    @SerializedName("precio") val precio: Double
)

data class RefaccionesResponse(
    @SerializedName("success") val success: Boolean,
    @SerializedName("refacciones") val refacciones: List<Refaccion>?,
    @SerializedName("message") val message: String?
)

data class RefaccionUsada(
    @SerializedName("id") val id: Int,
    @SerializedName("refaccion_id") val refaccionId: Int,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("cantidad") val cantidad: Int,
    @SerializedName("precio") val precio: Double
)

data class UsarRefaccionRequest(
    @SerializedName("orden_id") val ordenId: Int,
    @SerializedName("refaccion_id") val refaccionId: Int,
    @SerializedName("cantidad") val cantidad: Int
)

// ─── FINALIZACIÓN ───────────────────────────────────────
data class FinalizarRequest(
    @SerializedName("orden_id") val ordenId: Int,
    @SerializedName("observaciones_finales") val observacionesFinales: String?,
    @SerializedName("estado") val estado: String = "finalizado"
)

// ─── RESPUESTA GENÉRICA ─────────────────────────────────
data class ApiResponse(
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String?
)
