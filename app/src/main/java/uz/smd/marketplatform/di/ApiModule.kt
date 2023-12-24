package uz.smd.marketplatform.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import uz.smd.marketplatform.data.service.ApiService
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ApiModule {
    @Provides
    @Singleton
    fun getPostApi(retrofit: Retrofit): ApiService = retrofit.create(ApiService::class.java)

}