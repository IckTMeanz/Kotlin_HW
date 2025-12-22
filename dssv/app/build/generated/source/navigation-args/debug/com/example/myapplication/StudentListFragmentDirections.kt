package com.example.myapplication

import android.os.Bundle
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import kotlin.Int

public class StudentListFragmentDirections private constructor() {
  private data class ActionStudentListFragmentToUpdateStudentFragment(
    public val position: Int = -1,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_studentListFragment_to_updateStudentFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("position", this.position)
        return result
      }
  }

  public companion object {
    public fun actionStudentListFragmentToAddStudentFragment(): NavDirections =
        ActionOnlyNavDirections(R.id.action_studentListFragment_to_addStudentFragment)

    public fun actionStudentListFragmentToUpdateStudentFragment(position: Int = -1): NavDirections =
        ActionStudentListFragmentToUpdateStudentFragment(position)
  }
}
