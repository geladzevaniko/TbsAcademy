package com.example.projecttemplate.data.di

import com.example.projecttemplate.data.remote.auth.network.HttpClient
import com.example.projecttemplate.data.remote.auth.network.RegisterService
import com.example.projecttemplate.data.remote.users.network.UsersService
//import com.example.projecttemplate.data.repository.AuthRepository
import com.example.projecttemplate.data.repository.LoginRepository
import com.example.projecttemplate.data.repository.RegisterRepository
import com.example.projecttemplate.data.repository.SessionRepository
import com.example.projecttemplate.data.repository.UsersRepository
import com.example.projecttemplate.presentation.screen.logged_user.LoggedViewModel
import com.example.projecttemplate.presentation.screen.login.LoginViewModel
import com.example.projecttemplate.presentation.screen.register.RegisterViewModel
import com.example.projecttemplate.presentation.screen.home.UsersViewModel
import com.example.projecttemplate.presentation.screen.splash.SplashViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single <UsersService>{ HttpClient.usersApi }
    single <RegisterService>{ HttpClient.registerApi }

//    single { AuthRepository(get ()) }
    single { LoginRepository(get ()) }
    single { UsersRepository(get()) }
    single { RegisterRepository(get()) }
    single { SessionRepository(get()) }

    viewModel { LoginViewModel(get()) }
    viewModel { RegisterViewModel(get()) }
    viewModel { LoggedViewModel(get()) }
    viewModel { UsersViewModel(get()) }
    viewModel { SplashViewModel(get()) }
}