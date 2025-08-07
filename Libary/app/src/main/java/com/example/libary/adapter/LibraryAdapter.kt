package com.example.libary

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.libary.model.Library

class LibraryAdapter : RecyclerView.Adapter<LibraryAdapter.LibraryViewHolder>() {

    private val libraryList = mutableListOf<Library>()

    fun setLibraryList(list: List<Library>) {
        libraryList.clear()
        libraryList.addAll(list)
        notifyDataSetChanged()
    }

    class LibraryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameText: TextView = itemView.findViewById(R.id.textLibraryName)
        val locationText: TextView = itemView.findViewById(R.id.textLibraryLocation)

        fun bind(library: Library) {
            nameText.text = library.name
            locationText.text = library.location

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LibraryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_library, parent, false)
        return LibraryViewHolder(view)
    }

    override fun onBindViewHolder(holder: LibraryViewHolder, position: Int) {
        holder.bind(libraryList[position])
    }

    override fun getItemCount(): Int = libraryList.size
}
