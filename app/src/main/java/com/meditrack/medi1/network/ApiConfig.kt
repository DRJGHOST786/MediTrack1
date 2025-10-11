package com.meditrack.medi1.network

object ApiConfig {
    // Backend URL Configuration
    // IMPORTANT: Update the port number to match your backend server
    
    // Option 1: For Android Emulator (testing on emulator)
    //const val BASE_URL = "http://10.0.2.2:8080/api/"
    
    // Option 2: For Real Device (uncomment and add your computer's IP)
    const val BASE_URL = "http://192.168.1.19:8080/api/"
    
    // Option 3: For Production (uncomment when deploying)
    // const val BASE_URL = "https://meditrack-backend-7r3r.onrender.com/api/"
    
    const val TIMEOUT_SECONDS = 30L
    
    // API Endpoints
    object Endpoints {
        const val LOGIN = "auth/login"
        const val REGISTER = "auth/register"
        const val LOGOUT = "auth/logout"
        
        const val ANIMALS = "animals"
        const val ANIMAL_BY_ID = "animals/{id}"
        
        const val TREATMENTS = "treatments"
        const val TREATMENT_BY_ID = "treatments/{id}"
        
        const val PRESCRIPTIONS = "prescriptions"
        const val PRESCRIPTION_BY_ID = "prescriptions/{id}"
        
        const val BATCHES = "batches"
        const val BATCH_BY_ID = "batches/{id}"
        
        const val PRODUCTS = "products"
        const val PRODUCT_BY_ID = "products/{id}"
        
        const val BILLS = "bills"
        const val BILL_BY_ID = "bills/{id}"
    }
}
