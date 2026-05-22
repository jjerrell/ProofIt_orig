package dev.jjerrell.proofit.di

import dev.jjerrell.proofit.data.getDatabaseBuilder
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformSharedModule: Module = module {
    factory {
        getDatabaseBuilder(androidContext())
    }
}
