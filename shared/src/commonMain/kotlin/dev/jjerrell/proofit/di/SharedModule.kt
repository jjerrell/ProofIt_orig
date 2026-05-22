package dev.jjerrell.proofit.di

import dev.jjerrell.proofit.data.getRoomDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

val sharedModule: Module = module {
    includes(platformSharedModule)
    single {
        getRoomDatabase(builder = get())
    }
}

internal expect val platformSharedModule: Module
