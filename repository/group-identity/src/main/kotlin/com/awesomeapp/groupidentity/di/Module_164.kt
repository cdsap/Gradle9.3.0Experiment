package com.awesomeapp.groupidentity.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.groupidentity.Viewmodel164_1
import com.awesomeapp.groupidentity.Activity164_2
import com.awesomeapp.groupidentity.Activity164_3
import com.awesomeapp.groupidentity.Fragment164_4
import com.awesomeapp.groupidentity.Repository164_5
import com.awesomeapp.networklogin.Api112_6
import com.awesomeapp.documentlogin.Api132_6
import com.awesomeapp.sessionlogin.Api120_6
import com.awesomeapp.commentlogin.Api108_6
import com.awesomeapp.articlelogin.Api140_6
import com.awesomeapp.pushidentity.Api148_6
import com.awesomeapp.cartlogin.Api104_6
import com.awesomeapp.gallerylogin.Api144_6
import com.awesomeapp.messagelogin.Api116_6
import com.awesomeapp.groupidentity.Api164_6
import com.awesomeapp.groupidentity.Model164_8
import com.awesomeapp.groupidentity.Model164_9
import com.awesomeapp.groupidentity.Activity164_10
import com.awesomeapp.groupidentity.Model164_12
import com.awesomeapp.groupidentity.Activity164_13
import com.awesomeapp.groupidentity.Model164_15
import com.awesomeapp.groupidentity.Activity164_16

@Module
@InstallIn(SingletonComponent::class)
object Module_164 {
    @Provides
    @Singleton
    fun provideRepository164_5(
        api0: Api112_6 = Api112_6(),
        api1: Api132_6 = Api132_6(),
        api2: Api120_6 = Api120_6(),
        api3: Api108_6 = Api108_6(),
        api4: Api140_6 = Api140_6(),
        api5: Api148_6 = Api148_6(),
        api6: Api104_6 = Api104_6(),
        api7: Api144_6 = Api144_6(),
        api8: Api116_6 = Api116_6()
    ): Repository164_5 {
        return Repository164_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6, 
        api7, 
        api8)
    }

    @Provides
    @Singleton
    fun provideApi164_6(): Api164_6 {
        return Api164_6()
    }
}