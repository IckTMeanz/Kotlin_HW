package com.example.myapplication

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections

public class UpdateStudentFragmentDirections private constructor() {
  public companion object {
    public fun actionUpdateStudentFragmentToStudentListFragment(): NavDirections =
        ActionOnlyNavDirections(R.id.action_updateStudentFragment_to_studentListFragment)
  }
}
