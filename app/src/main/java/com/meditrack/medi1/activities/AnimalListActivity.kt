package com.meditrack.medi1.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.meditrack.medi1.databinding.ActivityAnimalListBinding
import com.meditrack.medi1.models.Animal
import kotlinx.coroutines.launch

class AnimalListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAnimalListBinding
    private lateinit var animals: MutableList<Animal>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAnimalListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize empty list
        animals = mutableListOf()

        // Load animals from backend
        loadAnimalsFromBackend()
    }

    private fun loadAnimalsFromBackend() {
        val repository = com.meditrack.medi1.repository.MediTrackRepository()
        
        lifecycleScope.launch {
            try {
                val result = repository.getAnimals()
                result.fold(
                    onSuccess = { animalsList ->
                        animals.clear()
                        animals.addAll(animalsList)
                        displayAnimals()
                    },
                    onFailure = { exception ->
                        Toast.makeText(this@AnimalListActivity,
                            "Failed to load animals: ${exception.message}",
                            Toast.LENGTH_LONG).show()
                        finish()
                    }
                )
            } catch (e: Exception) {
                Toast.makeText(this@AnimalListActivity,
                    "Error: ${e.message}",
                    Toast.LENGTH_LONG).show()
                finish()
            }
        }
    }

    private fun displayAnimals() {
        val animalsList = buildString {
            append("🐄 Animal List\n\n")
            animals.forEachIndexed { index, animal ->
                append("${index + 1}. ${animal.name}\n")
                append("   Species: ${animal.species}\n")
                append("   Age: ${animal.age} years\n")
                append("   Weight: ${animal.weight} kg\n")
                append("   Health: ${animal.healthStatus}\n")
                append("   Location: ${animal.location}\n")
                append("   Owner: ${animal.owner}\n\n")
            }
        }

        // For now, show in a toast or text view
        // In production, use RecyclerView
        Toast.makeText(this, animalsList, Toast.LENGTH_LONG).show()
        finish()
    }
}
