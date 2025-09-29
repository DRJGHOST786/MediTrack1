package com.farmmanagementsystem.data.repository

import com.farmmanagementsystem.data.model.*

class FarmRepository(private val dataSource: MockDataSource = MockDataSource()) {

    // Animal operations
    fun getAnimals(): List<Animal> = dataSource.getAnimals()
    fun addAnimal(animal: Animal) = dataSource.addAnimal(animal)

    // Batch operations
    fun getBatches(): List<Batch> = dataSource.getBatches()
    fun addBatch(batch: Batch) = dataSource.addBatch(batch)

    // Treatment Request operations
    fun getTreatmentRequests(): List<TreatmentRequest> = dataSource.getTreatmentRequests()
    fun addTreatmentRequest(request: TreatmentRequest) = dataSource.addTreatmentRequest(request)

    // Prescription operations
    fun getPrescriptions(): List<Prescription> = dataSource.getPrescriptions()
    fun addPrescription(prescription: Prescription) = dataSource.addPrescription(prescription)

    // Bill operations
    fun getBills(): List<Bill> = dataSource.getBills()
    fun addBill(bill: Bill) = dataSource.addBill(bill)

    // Product operations
    fun getProducts(): List<Product> = dataSource.getProducts()
    fun addProduct(product: Product) = dataSource.addProduct(product)
}
