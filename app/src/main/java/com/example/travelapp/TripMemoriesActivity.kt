package com.example.travelapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TripMemoriesActivity : AppCompatActivity() {

    private lateinit var imgMemory: ImageView
    private lateinit var btnSelectPhoto: Button
    private lateinit var etMemory: EditText
    private lateinit var btnSaveMemory: Button
    private lateinit var listMemories: ListView

    private var selectedPhotoUri: Uri? = null

    companion object {
        private const val PICK_IMAGE_REQUEST = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_trip_memories)

        imgMemory = findViewById(R.id.imgMemory)
        btnSelectPhoto = findViewById(R.id.btnSelectPhoto)
        etMemory = findViewById(R.id.etMemory)
        btnSaveMemory = findViewById(R.id.btnSaveMemory)
        listMemories = findViewById(R.id.listMemories)

        // Load saved memories
        loadMemories()

        // Select photo
        btnSelectPhoto.setOnClickListener {

            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT)

            intent.addCategory(Intent.CATEGORY_OPENABLE)
            intent.type = "image/*"

            startActivityForResult(
                intent,
                PICK_IMAGE_REQUEST
            )
        }

        // Save memory
        btnSaveMemory.setOnClickListener {

            val memoryText =
                etMemory.text.toString().trim()

            if (memoryText.isEmpty()) {

                etMemory.error =
                    "Please write your memory"

                return@setOnClickListener
            }

            val photoUri =
                selectedPhotoUri?.toString() ?: ""

            val memory = Memory(
                title = "My Trip Memory",
                description = memoryText,
                photoUri = photoUri
            )

            CoroutineScope(Dispatchers.IO).launch {

                TripDatabase
                    .getDatabase(applicationContext)
                    .memoryDao()
                    .insertMemory(memory)

                withContext(Dispatchers.Main) {

                    Toast.makeText(
                        this@TripMemoriesActivity,
                        "Memory saved successfully!",
                        Toast.LENGTH_SHORT
                    ).show()

                    etMemory.text.clear()

                    imgMemory.setImageResource(
                        android.R.drawable.ic_menu_gallery
                    )

                    selectedPhotoUri = null

                    loadMemories()
                }
            }
        }
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(
            requestCode,
            resultCode,
            data
        )

        if (
            requestCode == PICK_IMAGE_REQUEST &&
            resultCode == RESULT_OK
        ) {

            selectedPhotoUri = data?.data

            selectedPhotoUri?.let { uri ->

                imgMemory.setImageURI(uri)

                try {
                    contentResolver.takePersistableUriPermission(
                        uri,
                        Intent.FLAG_GRANT_READ_URI_PERMISSION
                    )
                } catch (e: Exception) {
                    // Permission may not be supported on some devices.
                }
            }
        }
    }

    private fun loadMemories() {

        CoroutineScope(Dispatchers.IO).launch {

            val memories =
                TripDatabase
                    .getDatabase(applicationContext)
                    .memoryDao()
                    .getAllMemories()

            withContext(Dispatchers.Main) {

                val adapter = MemoryAdapter(
                    this@TripMemoriesActivity,
                    memories
                )

                listMemories.adapter = adapter
            }
        }
    }

    // Delete a saved memory
    fun deleteMemory(memory: Memory) {

        CoroutineScope(Dispatchers.IO).launch {

            TripDatabase
                .getDatabase(applicationContext)
                .memoryDao()
                .deleteMemory(memory)

            withContext(Dispatchers.Main) {

                Toast.makeText(
                    this@TripMemoriesActivity,
                    "Memory deleted",
                    Toast.LENGTH_SHORT
                ).show()

                loadMemories()
            }
        }
    }
}