package com.example.simplecrudktor

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.simplecrudktor.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val api = StudentApi()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAdd.setOnClickListener { addStudent() }
        binding.btnSearch.setOnClickListener { searchStudent() }
        binding.btnUpdate.setOnClickListener { updateStudent() }
        binding.btnDelete.setOnClickListener { deleteStudent() }
    }

    private fun isEmptyFields(): Boolean {
        return binding.etName.text.toString().trim().isEmpty() ||
                binding.etCourse.text.toString().trim().isEmpty() ||
                binding.etEmail.text.toString().trim().isEmpty()
    }

    private fun addStudent() {
        if (isEmptyFields()) {
            Toast.makeText(this, "Please complete all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val student = Student(
            name = binding.etName.text.toString().trim(),
            course = binding.etCourse.text.toString().trim(),
            email = binding.etEmail.text.toString().trim()
        )

        lifecycleScope.launch {
            try {
                val res = api.addStudent(student)
                Toast.makeText(this@MainActivity, res.message, Toast.LENGTH_SHORT).show()
                binding.tvResult.text = res.message
                clearFields()
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun searchStudent() {
        val query = binding.etName.text.toString().trim()

        if (query.isEmpty()) {
            Toast.makeText(this, "Enter name to search", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            try {
                val list = api.searchStudent(query)

                if (list.isEmpty()) {
                    Toast.makeText(this@MainActivity, "No record found", Toast.LENGTH_SHORT).show()
                    binding.tvResult.text = "No record found"
                } else {
                    val s = list[0]
                    binding.etId.setText(s.id.toString())
                    binding.etName.setText(s.name)
                    binding.etCourse.setText(s.course)
                    binding.etEmail.setText(s.email)

                    binding.tvResult.text =
                        "Found:\nID: ${s.id}\nName: ${s.name}\nCourse: ${s.course}\nEmail: ${s.email}"
                }
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun updateStudent() {
        val idText = binding.etId.text.toString().trim()

        if (idText.isEmpty()) {
            Toast.makeText(this, "Enter ID first", Toast.LENGTH_SHORT).show()
            return
        }

        if (isEmptyFields()) {
            Toast.makeText(this, "Please complete all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val student = Student(
            id = idText.toInt(),
            name = binding.etName.text.toString().trim(),
            course = binding.etCourse.text.toString().trim(),
            email = binding.etEmail.text.toString().trim()
        )

        lifecycleScope.launch {
            try {
                val res = api.updateStudent(idText.toInt(), student)
                Toast.makeText(this@MainActivity, res.message, Toast.LENGTH_SHORT).show()
                binding.tvResult.text = res.message
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun deleteStudent() {
        val idText = binding.etId.text.toString().trim()

        if (idText.isEmpty()) {
            Toast.makeText(this, "Enter ID first", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            try {
                val res = api.deleteStudent(idText.toInt())
                Toast.makeText(this@MainActivity, res.message, Toast.LENGTH_SHORT).show()
                binding.tvResult.text = res.message
                clearFields()
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
    private fun inputNew() {
        binding.etId.setText("")
        binding.etName.setText("")
        binding.etCourse.setText("")
        binding.etEmail.setText("")
        binding.tvResult.text = ""
        binding.etName.requestFocus()

        Toast.makeText(this, "Ready for new input", Toast.LENGTH_SHORT).show()
    }

    private fun clearFields() {
        binding.etId.text.clear()
        binding.etName.text.clear()
        binding.etCourse.text.clear()
        binding.etEmail.text.clear()
        binding.btnNew.setOnClickListener { inputNew() }
    }
}