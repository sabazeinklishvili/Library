package com.example.booklibrary.ui.add

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.booklibrary.databinding.FragmentAddEditBookBinding
import com.google.android.material.snackbar.Snackbar

class AddEditBookFragment : Fragment() {

    private var _binding: FragmentAddEditBookBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AddEditBookViewModel by viewModels()
    private val args: AddEditBookFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddEditBookBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.loadBook(args.bookId)

        viewModel.loadedBook.observe(viewLifecycleOwner) { book ->
            book?.let {
                binding.editTitle.setText(it.title)
                binding.editAuthor.setText(it.author)
                binding.editGenre.setText(it.genre)
                binding.editYear.setText(it.year.toString())
                binding.checkboxRead.isChecked = it.isRead
                binding.ratingBar.rating = it.rating.toFloat()
            }
        }

        viewModel.saveResult.observe(viewLifecycleOwner) { result ->
            when (result) {
                is AddEditBookViewModel.SaveResult.Success -> findNavController().navigateUp()
                is AddEditBookViewModel.SaveResult.Error -> {
                    Snackbar.make(binding.root, result.message, Snackbar.LENGTH_SHORT).show()
                }
            }
        }

        binding.buttonSave.setOnClickListener { saveBook() }
        binding.buttonCancel.setOnClickListener { findNavController().navigateUp() }
    }

    private fun saveBook() {
        val year = binding.editYear.text.toString().toIntOrNull() ?: 0
        viewModel.saveBook(
            bookId = args.bookId,
            title = binding.editTitle.text.toString(),
            author = binding.editAuthor.text.toString(),
            genre = binding.editGenre.text.toString(),
            year = year,
            isRead = binding.checkboxRead.isChecked,
            rating = binding.ratingBar.rating.toInt()
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
