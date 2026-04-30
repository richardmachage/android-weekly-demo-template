package dev.forsythe.aimindspace.core.data.di

import dev.forsythe.aimindspace.core.data.repo.example_repo.ExampleRepo
import dev.forsythe.aimindspace.core.data.repo.example_repo.ExampleRepoImpl
import org.koin.dsl.module

val repoModule = module {
    single<ExampleRepo> { ExampleRepoImpl() }
}