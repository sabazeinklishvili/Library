package com.example.booklibrary.ui.list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.booklibrary.R
import com.example.booklibrary.data.repository.SortType
import com.example.booklibrary.databinding.FragmentBookListBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar

class BookListFragment : Fragment() {

    private var _binding: FragmentBookListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: BookListViewModel by viewModels()
    private lateinit var adapter: BookAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBookListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupMenu()
        observeBooks()
    }

    private fun setupRecyclerView() {
        adapter = BookAdapter(
            onItemClick = { book ->
                val action = BookListFragmentDirections
                    .actionBookListToAddEditBook(book.id)
                findNavController().navigate(action)
            },
            onDeleteClick = { book ->
                MaterialAlertDialogBuilder(requireContext())
                    .setTitle(R.string.delete_book_title)
                    .setMessage(getString(R.string.delete_book_message, book.title))
                    .setPositiveButton(R.string.delete) { _, _ ->
                        viewModel.deleteBook(book)
                        Snackbar.make(binding.root, R.string.book_deleted, Snackbar.LENGTH_SHORT).show()
                    }
                    .setNegativeButton(R.string.cancel, null)
                    .show()
            }
        )
        binding.recyclerBooks.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerBooks.adapter = adapter
    }

    private fun setupMenu() {
        requireActivity().addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.menu_main, menu)

                val searchItem = menu.findItem(R.id.action_search)
                val searchView = searchItem.actionView as SearchView
                searchView.queryHint = getString(R.string.search_hint)
                searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
                    override fun onQueryTextSubmit(query: String?): Boolean = true
                    override fun onQueryTextChange(newText: String?): Boolean {
                        viewModel.setSearchQuery(newText.orEmpty())
                        return true
                    }
                })
            }

            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                return when (menuItem.itemId) {
                    R.id.action_add -> {
                        findNavController().navigate(R.id.action_bookList_to_addEditBook)
                        true
                    }
                    R.id.action_sort_title -> {
                        viewModel.setSortType(SortType.TITLE)
                        true
                    }
                    R.id.action_sort_author -> {
                        viewModel.setSortType(SortType.AUTHOR)
                        true
                    }
                    R.id.action_sort_year -> {
                        viewModel.setSortType(SortType.YEAR)
                        true
                    }
                    R.id.action_about -> {
                        showAboutDialog()
                        true
                    }
                    else -> false
                }
            }
        }, viewLifecycleOwner, Lifecycle.State.RESUMED)
    }

    private fun observeBooks() {
        viewModel.books.observe(viewLifecycleOwner) { books ->
            adapter.submitList(books)
            binding.textEmpty.visibility = if (books.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun showAboutDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.about_title)
            .setMessage(R.string.about_message)
            .setPositiveButton(R.string.ok, null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
