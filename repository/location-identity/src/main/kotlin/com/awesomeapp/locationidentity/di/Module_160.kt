package com.awesomeapp.locationidentity.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.locationidentity.Viewmodel160_1
import com.awesomeapp.locationidentity.Activity160_2
import com.awesomeapp.locationidentity.Activity160_3
import com.awesomeapp.locationidentity.Fragment160_4
import com.awesomeapp.locationidentity.Repository160_5
import com.awesomeapp.statuslogin.Api124_6
import com.awesomeapp.cartlogin.Api104_6
import com.awesomeapp.gallerylogin.Api144_6
import com.awesomeapp.maplogin.Api136_6
import com.awesomeapp.messagelogin.Api116_6
import com.awesomeapp.documentlogin.Api132_6
import com.awesomeapp.networklogin.Api112_6
import com.awesomeapp.pushidentity.Api148_6
import com.awesomeapp.locationidentity.Api160_6
import com.awesomeapp.locationidentity.Service160_7
import com.awesomeapp.locationidentity.Worker160_8
import com.awesomeapp.locationidentity.Model160_10
import com.awesomeapp.locationidentity.Model160_11
import com.awesomeapp.locationidentity.Activity160_12
import com.awesomeapp.locationidentity.Model160_14
import com.awesomeapp.locationidentity.Activity160_15
import com.awesomeapp.locationidentity.Model160_17
import com.awesomeapp.locationidentity.Activity160_18
import com.awesomeapp.locationidentity.Model160_20
import com.awesomeapp.locationidentity.Activity160_21

@Module
@InstallIn(SingletonComponent::class)
object Module_160 {
    @Provides
    @Singleton
    fun provideRepository160_5(
        api0: Api124_6 = Api124_6(),
        api1: Api104_6 = Api104_6(),
        api2: Api144_6 = Api144_6(),
        api3: Api136_6 = Api136_6(),
        api4: Api116_6 = Api116_6(),
        api5: Api132_6 = Api132_6(),
        api6: Api112_6 = Api112_6(),
        api7: Api148_6 = Api148_6()
    ): Repository160_5 {
        return Repository160_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6, 
        api7)
    }

    @Provides
    @Singleton
    fun provideApi160_6(): Api160_6 {
        return Api160_6()
    }
}