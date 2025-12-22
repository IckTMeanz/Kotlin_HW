package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.myapplication.databinding.FragmentAddStudentBinding

class AddStudentFragment : Fragment() {
    private lateinit var binding: FragmentAddStudentBinding
    private lateinit var formViewModel: StudentFormViewModel
    private val viewModel: StudentViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAddStudentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        formViewModel = StudentFormViewModel()
        binding.viewModel = formViewModel

        binding.btnAdd.setOnClickListener {
            val student = formViewModel.getStudent()
            if (student.mssv.isNotBlank() && student.name.isNotBlank()) {
                viewModel.addStudent(student)
                findNavController().navigate(
                    AddStudentFragmentDirections.actionAddStudentFragmentToStudentListFragment()
                )
            }
        }
    }
}
