package com.example.digikala.di

import SessionManager
import android.app.Application
import com.example.digikala.data.dataSource.local.AppDatabase
import com.example.digikala.data.dataSource.local.ShoppingCard.ProfileDataSourceImp
import com.example.digikala.data.dataSource.local.ShoppingCard.ShoppingCardDataSourceImp
import com.example.digikala.data.dataSource.remote.CategoriesDataSourceImp
import com.example.digikala.data.dataSource.remote.HomePageDataSourceImp
import com.example.digikala.data.dataSource.remote.ProductDataSourceImp
import com.example.digikala.data.dataSource.remote.SearchDataSourceImp
import com.example.digikala.data.repository.CategoriesRepositoryImp
import com.example.digikala.data.repository.HomeRepository
import com.example.digikala.data.repository.HomeRepositoryImp
import com.example.digikala.data.repository.ProductRepositoryImp
import com.example.digikala.data.repository.ProfileRepositoryImp
import com.example.digikala.data.repository.SearchRepositoryImp
import com.example.digikala.data.repository.ShoppingCardRepositoryImp
import com.example.digikala.data.network.StoreApiProvider
import com.example.digikala.ui.viewModel.CategoriesViewModel
import com.example.digikala.ui.viewModel.HomeViewModel
import com.example.digikala.ui.viewModel.ProductViewModel
import com.example.digikala.ui.viewModel.ProfileViewModel
import com.example.digikala.ui.viewModel.SearchViewModel
import com.example.digikala.ui.viewModel.ShoppingCardViewModel
import com.example.digikala.ui.viewModel.MainViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

class MyApp: Application() {

    override fun onCreate() {
        super.onCreate()

        val myModule = module {
            singleOf(StoreApiProvider::getApiService)

            singleOf(AppDatabase::getDatabase)
            singleOf(AppDatabase::appDao)

            //main
            viewModelOf(::MainViewModel)

            //home page
            factoryOf(::HomePageDataSourceImp)
            factory<HomeRepository> { HomeRepositoryImp(get()) }
            viewModel { HomeViewModel(homeRepository = get()) }

            //product page
            factoryOf(::ProductDataSourceImp)
            factoryOf(::ProductRepositoryImp)
            viewModelOf(::ProductViewModel)

            //categories page
            factoryOf(::CategoriesDataSourceImp)
            factoryOf(::CategoriesRepositoryImp)
            viewModelOf(::CategoriesViewModel)

            //search page
            factoryOf(::SearchDataSourceImp)
            factoryOf(::SearchRepositoryImp)
            viewModelOf(::SearchViewModel)

            //shopping card page
            factoryOf(::ShoppingCardDataSourceImp)
            factoryOf(::ShoppingCardRepositoryImp)
            viewModelOf(::ShoppingCardViewModel)

            singleOf(::SessionManager)

            //profile page
            factoryOf(::ProfileDataSourceImp)
            factoryOf(::ProfileRepositoryImp)
            viewModelOf(::ProfileViewModel)

        }

        startKoin {
            androidLogger()
            androidContext(this@MyApp)
            modules(listOf(myModule))
        }
    }
}