package com.alejandro.pulse.presentation.view

import androidx.compose.runtime.Composable
import com.alejandro.pulse.presentation.viewmodel.HomeViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
expect fun CalendarView(
    viewModel: HomeViewModel = koinViewModel()
)