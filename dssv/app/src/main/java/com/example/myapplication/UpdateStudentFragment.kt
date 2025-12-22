package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.myapplication.databinding.FragmentUpdateStudentBinding

class UpdateStudentFragment : Fragment() {
    private lateinit var binding: FragmentUpdateStudentBinding
    private lateinit var formViewModel: StudentFormViewModel
    private val viewModel: StudentViewModel by activityViewModels()
    private val args: UpdateStudentFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentUpdateStudentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        formViewModel = StudentFormViewModel()
        binding.viewModel = formViewModel

        val position = args.position
        val student = viewModel.getStudentAt(position)

        if (student != null) {
            formViewModel.setStudent(student)
        }

        binding.btnUpdate.setOnClickListener {
            val updatedStudent = formViewModel.getStudent()
            if (updatedStudent.mssv.isNotBlank() && updatedStudent.name.isNotBlank()) {
                viewModel.updateStudent(position, updatedStudent)
                findNavController().navigate(
                    UpdateStudentFragmentDirections.actionUpdateStudentFragmentToStudentListFragment()
                )
            }
        }
    }
}
