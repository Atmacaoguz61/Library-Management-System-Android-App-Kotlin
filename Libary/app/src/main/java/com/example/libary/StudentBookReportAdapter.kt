/*package com.example.libary.adapter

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
        holder.binding.textViewTitle.text = book.bookTitle
        holder.binding.textViewAuthor.text = book.bookAuthor
        holder.binding.textViewIsbn.text = "Tarih: ${book.borrowDate}"
    }

    override fun getItemCount() = books.size
}
*/