package com.techapp.api;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\f\u001a\u00020\rH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0010\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0014J*\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0011J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00032\b\b\u0001\u0010\u0007\u001a\u00020\u001aH\u00a7@\u00a2\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0014J(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u001eH\u00a7@\u00a2\u0006\u0002\u0010\u001fJ(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020!H\u00a7@\u00a2\u0006\u0002\u0010\"J(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020$H\u00a7@\u00a2\u0006\u0002\u0010%\u00a8\u0006&"}, d2 = {"Lcom/techapp/api/ApiService;", "", "finalizarServicio", "Lretrofit2/Response;", "Lcom/techapp/models/ApiResponse;", "token", "", "request", "Lcom/techapp/models/FinalizarRequest;", "(Ljava/lang/String;Lcom/techapp/models/FinalizarRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrdenDetalle", "Lcom/techapp/models/OrdenDetalleResponse;", "id", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrdenPorQR", "serie", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrdenes", "Lcom/techapp/models/OrdenesResponse;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRefacciones", "Lcom/techapp/models/RefaccionesResponse;", "buscar", "login", "Lcom/techapp/models/LoginResponse;", "Lcom/techapp/models/LoginRequest;", "(Lcom/techapp/models/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "registrarDiagnostico", "Lcom/techapp/models/DiagnosticoRequest;", "(Ljava/lang/String;Lcom/techapp/models/DiagnosticoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registrarReparacion", "Lcom/techapp/models/ReparacionRequest;", "(Ljava/lang/String;Lcom/techapp/models/ReparacionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "usarRefaccion", "Lcom/techapp/models/UsarRefaccionRequest;", "(Ljava/lang/String;Lcom/techapp/models/UsarRefaccionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface ApiService {
    
    @retrofit2.http.POST(value = "api/tecnico/login")
    @retrofit2.http.Headers(value = {"Accept: application/json"})
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object login(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.techapp.models.LoginRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.techapp.models.LoginResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/tecnico/logout")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object logout(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.techapp.models.ApiResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/tecnico/ordenes")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getOrdenes(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.techapp.models.OrdenesResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/tecnico/ordenes/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getOrdenDetalle(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.techapp.models.OrdenDetalleResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/tecnico/ordenes/qr/{serie}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getOrdenPorQR(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Path(value = "serie")
    @org.jetbrains.annotations.NotNull()
    java.lang.String serie, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.techapp.models.OrdenDetalleResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/tecnico/diagnostico")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object registrarDiagnostico(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.techapp.models.DiagnosticoRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.techapp.models.ApiResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/tecnico/reparacion")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object registrarReparacion(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.techapp.models.ReparacionRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.techapp.models.ApiResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/tecnico/refacciones")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRefacciones(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Query(value = "buscar")
    @org.jetbrains.annotations.Nullable()
    java.lang.String buscar, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.techapp.models.RefaccionesResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/tecnico/refacciones/usar")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object usarRefaccion(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.techapp.models.UsarRefaccionRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.techapp.models.ApiResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/tecnico/finalizar")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object finalizarServicio(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.techapp.models.FinalizarRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.techapp.models.ApiResponse>> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}