package com.megaloman.studentproject.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.get
import com.megaloman.studentproject.R
import com.megaloman.studentproject.databinding.FragmentStudentDetailBinding
import com.megaloman.studentproject.viewmodel.DetailViewModel
import com.megaloman.studentproject.viewmodel.ListViewModel

class StudentDetailFragment : Fragment() {
    private lateinit var binding: FragmentStudentDetailBinding
    private lateinit var viewModel: DetailViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentStudentDetailBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        //instantiate viewmodel
        val student = StudentDetailFragmentArgs.fromBundle(requireArguments()).student
        viewModel = ViewModelProvider(this).get(DetailViewModel::class.java)
        viewModel.fetch(student) //supaya livedata ada isi data (walau hardcode)

        observeViewModel()

    }

    fun observeViewModel() {
        viewModel.studentLD.observe(viewLifecycleOwner, Observer {
            binding.txtName.setText(it.name)
            binding.txtNrp.setText(it.id)
            binding.txtBod.setText(it.bod)
            binding.txtPhone.setText(it.phone)
        })
    }
}