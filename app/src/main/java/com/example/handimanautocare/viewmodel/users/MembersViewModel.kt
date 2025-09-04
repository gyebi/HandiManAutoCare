package com.example.handimanautocare.viewmodel.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.handimanautocare.domain.entities.UserProfile
import com.example.handimanautocare.domain.usecase.EnsureProfileDocUseCase
import com.example.handimanautocare.domain.usecase.GetCurrentUserProfileFlowUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MembersViewModel @Inject constructor(
    ensureProfile: EnsureProfileDocUseCase,
    getCurrentUser: GetCurrentUserProfileFlowUseCase
) : ViewModel() {

    val profile: StateFlow<UserProfile?> = getCurrentUser()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    init {
        viewModelScope.launch {
            ensureProfile()  // Makes sure the Firestore doc exists after login
        }
    }
}
