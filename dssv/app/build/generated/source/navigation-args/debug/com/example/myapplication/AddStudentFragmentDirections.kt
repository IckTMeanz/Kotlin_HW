package com.example.myapplication

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections

public class AddStudentFragmentDirections private constructor() {
  public companion object {
    public fun actionAddStudentFragmentToStudentListFragment(): NavDirections =
        ActionOnlyNavDirections(R.id.action_addStudentFragment_to_studentListFragment)
  }
}
