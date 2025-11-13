package com.example.projecttemplate.data.di

import com.example.projecttemplate.data.repository.AuthRepository
import com.example.projecttemplate.presentation.view_model.LoggedViewModel
import com.example.projecttemplate.presentation.view_model.LoginViewModel
import com.example.projecttemplate.presentation.view_model.RegisterViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { AuthRepository(get ()) }

    viewModel { LoginViewModel(get()) }
    viewModel { RegisterViewModel(get()) }
    viewModel { LoggedViewModel(get()) }
}