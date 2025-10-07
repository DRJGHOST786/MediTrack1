package com.meditrack.medi1.repository

import com.meditrack.medi1.models.*
import com.meditrack.medi1.network.*
import retrofit2.Response

class MediTrackRepository {
    
    private val apiService: ApiService = RetrofitClient.createService()
    
    // ==================== Authentication ====================
    suspend fun login(email: String, password: String): Result<AuthResponse> {
        return try {
            val response = apiService.login(LoginRequest(email, password))
            handleAuthResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun register(
        name: String,
        email: String,
        phone: String,
        password: String,
        role: String
    ): Result<AuthResponse> {
        return try {
            val response = apiService.register(
                RegisterRequest(name, email, phone, password, role)
            )
            handleAuthResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun logout(): Result<Unit> {
        return try {
            val response = apiService.logout()
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Logout failed: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ==================== Animals ====================
    suspend fun getAnimals(): Result<List<Animal>> {
        return try {
            val response = apiService.getAnimals()
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getAnimalById(id: String): Result<Animal> {
        return try {
            val response = apiService.getAnimalById(id)
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun createAnimal(animal: Animal): Result<Animal> {
        return try {
            val response = apiService.createAnimal(animal)
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun updateAnimal(id: String, animal: Animal): Result<Animal> {
        return try {
            val response = apiService.updateAnimal(id, animal)
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun deleteAnimal(id: String): Result<Unit> {
        return try {
            val response = apiService.deleteAnimal(id)
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ==================== Treatment Requests ====================
    suspend fun getTreatmentRequests(): Result<List<TreatmentRequest>> {
        return try {
            val response = apiService.getTreatmentRequests()
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun createTreatmentRequest(request: TreatmentRequest): Result<TreatmentRequest> {
        return try {
            val response = apiService.createTreatmentRequest(request)
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ==================== Prescriptions ====================
    suspend fun getPrescriptions(): Result<List<Prescription>> {
        return try {
            val response = apiService.getPrescriptions()
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun createPrescription(prescription: Prescription): Result<Prescription> {
        return try {
            val response = apiService.createPrescription(prescription)
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ==================== Batches ====================
    suspend fun getBatches(): Result<List<Batch>> {
        return try {
            val response = apiService.getBatches()
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun createBatch(batch: Batch): Result<Batch> {
        return try {
            val response = apiService.createBatch(batch)
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ==================== Products ====================
    suspend fun getProducts(): Result<List<Product>> {
        return try {
            val response = apiService.getProducts()
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun createProduct(product: Product): Result<Product> {
        return try {
            val response = apiService.createProduct(product)
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ==================== Bills ====================
    suspend fun getBills(): Result<List<Bill>> {
        return try {
            val response = apiService.getBills()
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getBillById(billId: String): Result<Bill> {
        return try {
            val response = apiService.getBillById(billId)
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getFarmerBills(farmerId: String): Result<List<Bill>> {
        return try {
            val response = apiService.getFarmerBills(farmerId)
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun createBill(bill: Bill): Result<Bill> {
        return try {
            val response = apiService.createBill(bill)
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ==================== Treatment History ====================
    suspend fun getTreatmentHistory(): Result<List<Treatment>> {
        return try {
            // For now, return an empty list or mock data
            // This should be replaced with actual API call when backend is ready
            Result.success(emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ==================== Helper Methods ====================
    private fun handleAuthResponse(response: Response<AuthResponse>): Result<AuthResponse> {
        return if (response.isSuccessful) {
            val body = response.body()
            if (body != null) {
                Result.success(body)
            } else {
                Result.failure(Exception("Empty response from server"))
            }
        } else {
            // Try to parse error message from response
            val errorMsg = try {
                response.errorBody()?.string() ?: "HTTP ${response.code()}: ${response.message()}"
            } catch (e: Exception) {
                "HTTP ${response.code()}: ${response.message()}"
            }
            Result.failure(Exception(errorMsg))
        }
    }
    
    private fun <T> handleResponse(response: Response<ApiResponse<T>>): Result<T> {
        return if (response.isSuccessful) {
            val body = response.body()
            if (body != null && body.success && body.data != null) {
                Result.success(body.data)
            } else {
                Result.failure(Exception(body?.message ?: body?.error ?: "Unknown error"))
            }
        } else {
            Result.failure(Exception("HTTP ${response.code()}: ${response.message()}"))
        }
    }
}
