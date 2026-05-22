package dev.jjerrell.proofit.di

import dev.jjerrell.proofit.db.getDatabaseBuilder
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformSharedModule: Module = module {
    factory {
        getDatabaseBuilder()
    }
}
