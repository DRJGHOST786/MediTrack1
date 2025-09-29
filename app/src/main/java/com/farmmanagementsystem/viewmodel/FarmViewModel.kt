package com.farmmanagementsystem.viewmodel

import androidx.lifecycle.ViewModel
import com.farmmanagementsystem.data.model.*
import com.farmmanagementsystem.data.repository.FarmRepository

class FarmViewModel(private val repository: FarmRepository = FarmRepository()) : ViewModel() {

    // Animal operations
    fun getAnimals(): List<Animal> = repository.getAnimals()
    fun addAnimal(animal: Animal) = repository.addAnimal(animal)

    // Batch operations
    fun getBatches(): List<Batch> = repository.getBatches()
    fun addBatch(batch: Batch) = repository.addBatch(batch)

    // Treatment Request operations
    fun getTreatmentRequests(): List<TreatmentRequest> = repository.getTreatmentRequests()
    fun addTreatmentRequest(request: TreatmentRequest) = repository.addTreatmentRequest(request)

    // Prescription operations
    fun getPrescriptions(): List<Prescription> = repository.getPrescriptions()
    fun addPrescription(prescription: Prescription) = repository.addPrescription(prescription)

    // Bill operations
    fun getBills(): List<Bill> = repository.getBills()
    fun addBill(bill: Bill) = repository.addBill(bill)

    // Product operations
    fun getProducts(): List<Product> = repository.getProducts()
    fun addProduct(product: Product) = repository.addProduct(product)
}
