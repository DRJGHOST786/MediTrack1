package com.farmmanagementsystem.data.repository

import com.farmmanagementsystem.data.model.*

class MockDataSource {
    private val animals = mutableListOf<Animal>(
        Animal("1", "Bessie", "Holstein", 3, "Healthy"),
        Animal("2", "Molly", "Jersey", 2, "Under Observation")
    )

    private val batches = mutableListOf<Batch>(
        Batch("1", "Batch 2023-01", "2023-01-15", 50)
    )

    private val treatmentRequests = mutableListOf<TreatmentRequest>(
        TreatmentRequest("1", "1", "2023-10-01", "Pending", "Routine checkup")
    )

    private val prescriptions = mutableListOf<Prescription>(
        Prescription("1", "1", "2023-10-02", "Antibiotic", "10mg daily")
    )

    private val bills = mutableListOf<Bill>(
        Bill("1", "2023-10-01", 150.0, "Veterinary Service", "Pending")
    )

    private val products = mutableListOf<Product>(
        Product("1", "Milk", "Dairy", 3.5, 100)
    )

    // Functions to retrieve data
    fun getAnimals(): List<Animal> = animals
    fun getBatches(): List<Batch> = batches
    fun getTreatmentRequests(): List<TreatmentRequest> = treatmentRequests
    fun getPrescriptions(): List<Prescription> = prescriptions
    fun getBills(): List<Bill> = bills
    fun getProducts(): List<Product> = products

    // Functions to add data
    fun addAnimal(animal: Animal) = animals.add(animal)
    fun addBatch(batch: Batch) = batches.add(batch)
    fun addTreatmentRequest(request: TreatmentRequest) = treatmentRequests.add(request)
    fun addPrescription(prescription: Prescription) = prescriptions.add(prescription)
    fun addBill(bill: Bill) = bills.add(bill)
    fun addProduct(product: Product) = products.add(product)
}
