package com.meditrack.medi1.network

import com.meditrack.medi1.models.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    
    // ==================== Authentication ====================
    @POST(ApiConfig.Endpoints.LOGIN)
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>
    
    @POST(ApiConfig.Endpoints.REGISTER)
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>
    
    @POST(ApiConfig.Endpoints.LOGOUT)
    suspend fun logout(): Response<Unit>
    
    // ==================== Animals ====================
    @GET(ApiConfig.Endpoints.ANIMALS)
    suspend fun getAnimals(): Response<ApiResponse<List<Animal>>>
    
    @GET(ApiConfig.Endpoints.ANIMAL_BY_ID)
    suspend fun getAnimalById(@Path("id") id: String): Response<ApiResponse<Animal>>
    
    @POST(ApiConfig.Endpoints.ANIMALS)
    suspend fun createAnimal(@Body animal: Animal): Response<ApiResponse<Animal>>
    
    @PUT(ApiConfig.Endpoints.ANIMAL_BY_ID)
    suspend fun updateAnimal(
        @Path("id") id: String,
        @Body animal: Animal
    ): Response<ApiResponse<Animal>>
    
    @DELETE(ApiConfig.Endpoints.ANIMAL_BY_ID)
    suspend fun deleteAnimal(@Path("id") id: String): Response<ApiResponse<Unit>>
    
    // ==================== Treatment Requests ====================
    @GET(ApiConfig.Endpoints.TREATMENTS)
    suspend fun getTreatmentRequests(): Response<ApiResponse<List<TreatmentRequest>>>
    
    @GET(ApiConfig.Endpoints.TREATMENT_BY_ID)
    suspend fun getTreatmentById(@Path("id") id: String): Response<ApiResponse<TreatmentRequest>>
    
    @POST(ApiConfig.Endpoints.TREATMENTS)
    suspend fun createTreatmentRequest(@Body request: TreatmentRequest): Response<ApiResponse<TreatmentRequest>>
    
    @PUT(ApiConfig.Endpoints.TREATMENT_BY_ID)
    suspend fun updateTreatmentRequest(
        @Path("id") id: String,
        @Body request: TreatmentRequest
    ): Response<ApiResponse<TreatmentRequest>>
    
    @DELETE(ApiConfig.Endpoints.TREATMENT_BY_ID)
    suspend fun deleteTreatmentRequest(@Path("id") id: String): Response<ApiResponse<Unit>>
    
    // ==================== Prescriptions ====================
    @GET(ApiConfig.Endpoints.PRESCRIPTIONS)
    suspend fun getPrescriptions(): Response<ApiResponse<List<Prescription>>>
    
    @GET(ApiConfig.Endpoints.PRESCRIPTION_BY_ID)
    suspend fun getPrescriptionById(@Path("id") id: String): Response<ApiResponse<Prescription>>
    
    @POST(ApiConfig.Endpoints.PRESCRIPTIONS)
    suspend fun createPrescription(@Body prescription: Prescription): Response<ApiResponse<Prescription>>
    
    @PUT(ApiConfig.Endpoints.PRESCRIPTION_BY_ID)
    suspend fun updatePrescription(
        @Path("id") id: String,
        @Body prescription: Prescription
    ): Response<ApiResponse<Prescription>>
    
    @DELETE(ApiConfig.Endpoints.PRESCRIPTION_BY_ID)
    suspend fun deletePrescription(@Path("id") id: String): Response<ApiResponse<Unit>>
    
    // ==================== Batches ====================
    @GET(ApiConfig.Endpoints.BATCHES)
    suspend fun getBatches(): Response<ApiResponse<List<Batch>>>
    
    @GET(ApiConfig.Endpoints.BATCH_BY_ID)
    suspend fun getBatchById(@Path("id") id: String): Response<ApiResponse<Batch>>
    
    @POST(ApiConfig.Endpoints.BATCHES)
    suspend fun createBatch(@Body batch: Batch): Response<ApiResponse<Batch>>
    
    @PUT(ApiConfig.Endpoints.BATCH_BY_ID)
    suspend fun updateBatch(
        @Path("id") id: String,
        @Body batch: Batch
    ): Response<ApiResponse<Batch>>
    
    @DELETE(ApiConfig.Endpoints.BATCH_BY_ID)
    suspend fun deleteBatch(@Path("id") id: String): Response<ApiResponse<Unit>>
    
    // ==================== Products ====================
    @GET(ApiConfig.Endpoints.PRODUCTS)
    suspend fun getProducts(): Response<ApiResponse<List<Product>>>
    
    @GET(ApiConfig.Endpoints.PRODUCT_BY_ID)
    suspend fun getProductById(@Path("id") id: String): Response<ApiResponse<Product>>
    
    @POST(ApiConfig.Endpoints.PRODUCTS)
    suspend fun createProduct(@Body product: Product): Response<ApiResponse<Product>>
    
    @PUT(ApiConfig.Endpoints.PRODUCT_BY_ID)
    suspend fun updateProduct(
        @Path("id") id: String,
        @Body product: Product
    ): Response<ApiResponse<Product>>
    
    @DELETE(ApiConfig.Endpoints.PRODUCT_BY_ID)
    suspend fun deleteProduct(@Path("id") id: String): Response<ApiResponse<Unit>>
    
    // ==================== Bills ====================
    @GET(ApiConfig.Endpoints.BILLS)
    suspend fun getBills(): Response<ApiResponse<List<Bill>>>
    
    @GET(ApiConfig.Endpoints.BILL_BY_ID)
    suspend fun getBillById(@Path("id") id: String): Response<ApiResponse<Bill>>
    
    @GET("${ApiConfig.Endpoints.BILLS}/farmer/{farmerId}")
    suspend fun getFarmerBills(@Path("farmerId") farmerId: String): Response<ApiResponse<List<Bill>>>
    
    @POST(ApiConfig.Endpoints.BILLS)
    suspend fun createBill(@Body bill: Bill): Response<ApiResponse<Bill>>
    
    @PUT(ApiConfig.Endpoints.BILL_BY_ID)
    suspend fun updateBill(
        @Path("id") id: String,
        @Body bill: Bill
    ): Response<ApiResponse<Bill>>
    
    @DELETE(ApiConfig.Endpoints.BILL_BY_ID)
    suspend fun deleteBill(@Path("id") id: String): Response<ApiResponse<Unit>>
}
