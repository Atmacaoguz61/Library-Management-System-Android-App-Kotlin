package com.example.libary.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.libary.databinding.ItemBookBinding
import com.example.libary.model.StudentBookReport

class StudentBookReportAdapter(private val books: List<StudentBookReport>) :
    RecyclerView.Adapter<StudentBookReportAdapter.BookViewHolder>() {

    inner class BookViewHolder(val binding: ItemBookBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = books[position]
        holder.binding.textBookTitle.text = book.bookTitle
        holder.binding.textBookAuthor.text = book.bookAuthor
        holder.binding.textBookIsbn.text = "" // Tarih istemedik.
    }

    override fun getItemCount(): Int = books.size
}
