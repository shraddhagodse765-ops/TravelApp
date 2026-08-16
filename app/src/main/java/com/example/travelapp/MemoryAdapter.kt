package com.example.travelapp

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView

class MemoryAdapter(
    private val activity: TripMemoriesActivity,
    private val memories: List<Memory>
) : ArrayAdapter<Memory>(
    activity,
    R.layout.item_memory,
    memories
) {

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {

        val view = convertView ?: LayoutInflater.from(activity)
            .inflate(R.layout.item_memory, parent, false)

        val imageView =
            view.findViewById<ImageView>(R.id.imgSavedMemory)

        val textView =
            view.findViewById<TextView>(R.id.tvSavedMemory)

        val deleteButton =
            view.findViewById<Button>(R.id.btnDeleteMemory)

        val memory = memories[position]

        textView.text =
            "${memory.title}\n\n${memory.description}"

        if (memory.photoUri.isNotEmpty()) {

            try {
                imageView.setImageURI(
                    Uri.parse(memory.photoUri)
                )
            } catch (e: Exception) {

                imageView.setImageResource(
                    android.R.drawable.ic_menu_gallery
                )
            }

        } else {

            imageView.setImageResource(
                android.R.drawable.ic_menu_gallery
            )
        }

        deleteButton.setOnClickListener {
            activity.deleteMemory(memory)
        }

        return view
    }
}