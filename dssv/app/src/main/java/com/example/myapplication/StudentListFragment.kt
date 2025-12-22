package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class StudentListFragment : Fragment() {
    private lateinit var rv: RecyclerView
    private lateinit var adapter: StudentAdapter
    private val viewModel: StudentViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ) = inflater.inflate(R.layout.fragment_student_list, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setHasMenu(true)

        rv = view.findViewById(R.id.rvStudents)
        rv.layoutManager = LinearLayoutManager(requireContext())

        adapter = StudentAdapter(mutableListOf()) { student, pos ->
            val action = StudentListFragmentDirections.actionStudentListFragmentToUpdateStudentFragment(pos)
            findNavController().navigate(action)
        }

        rv.adapter = adapter

        viewModel.studentList.observe(viewLifecycleOwner) { list ->
            adapter.updateList(list)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.menu_main, menu)
        super.onCreateOptionsMenu(menu, inflater)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_add -> {
                findNavController().navigate(
                    StudentListFragmentDirections.actionStudentListFragmentToAddStudentFragment()
                )
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
