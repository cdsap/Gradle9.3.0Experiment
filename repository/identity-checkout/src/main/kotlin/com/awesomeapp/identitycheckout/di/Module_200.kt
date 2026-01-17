package com.awesomeapp.identitycheckout.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.identitycheckout.Viewmodel200_1
import com.awesomeapp.identitycheckout.Activity200_2
import com.awesomeapp.identitycheckout.Activity200_3
import com.awesomeapp.identitycheckout.Fragment200_4
import com.awesomeapp.identitycheckout.Repository200_5
import com.awesomeapp.sessionlogin.Api120_6
import com.awesomeapp.documentlogin.Api132_6
import com.awesomeapp.networklogin.Api112_6
import com.awesomeapp.commentlogin.Api108_6
import com.awesomeapp.articlelogin.Api140_6
import com.awesomeapp.gallerylogin.Api144_6
import com.awesomeapp.statuslogin.Api124_6
import com.awesomeapp.identitycheckout.Api200_6

@Module
@InstallIn(SingletonComponent::class)
object Module_200 {
    @Provides
    @Singleton
    fun provideRepository200_5(
        api0: Api120_6 = Api120_6(),
        api1: Api132_6 = Api132_6(),
        api2: Api112_6 = Api112_6(),
        api3: Api108_6 = Api108_6(),
        api4: Api140_6 = Api140_6(),
        api5: Api144_6 = Api144_6(),
        api6: Api124_6 = Api124_6()
    ): Repository200_5 {
        return Repository200_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6)
    }

    @Provides
    @Singleton
    fun provideApi200_6(): Api200_6 {
        return Api200_6()
    }
}