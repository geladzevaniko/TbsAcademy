package com.example.projecttemplate.data.di

import com.example.projecttemplate.data.remote.auth.network.AuthService
import com.example.projecttemplate.data.remote.auth.network.HttpClient
import com.example.projecttemplate.data.remote.users.network.UsersService
import com.example.projecttemplate.data.repository.AuthRepository
import com.example.projecttemplate.data.repository.UsersRepository
import com.example.projecttemplate.presentation.view_model.LoggedViewModel
import com.example.projecttemplate.presentation.view_model.LoginViewModel
import com.example.projecttemplate.presentation.view_model.RegisterViewModel
import com.example.projecttemplate.presentation.view_model.UsersViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single <UsersService>{ HttpClient.usersApi }
    single<AuthService> { HttpClient.authApi }

    single { AuthRepository(get ()) }
    single { UsersRepository(get()) }

    viewModel { LoginViewModel(get()) }
    viewModel { RegisterViewModel(get()) }
    viewModel { LoggedViewModel(get()) }
    viewModel { UsersViewModel(get()) }
}