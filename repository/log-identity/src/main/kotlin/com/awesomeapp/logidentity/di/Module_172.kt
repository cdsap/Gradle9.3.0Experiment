package com.awesomeapp.logidentity.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.logidentity.Viewmodel172_1
import com.awesomeapp.logidentity.Activity172_2
import com.awesomeapp.logidentity.Activity172_3
import com.awesomeapp.logidentity.Fragment172_4
import com.awesomeapp.logidentity.Repository172_5
import com.awesomeapp.pushidentity.Api148_6
import com.awesomeapp.eventlogin.Api128_6
import com.awesomeapp.documentlogin.Api132_6
import com.awesomeapp.cartlogin.Api104_6
import com.awesomeapp.maplogin.Api136_6
import com.awesomeapp.articlelogin.Api140_6
import com.awesomeapp.commentlogin.Api108_6
import com.awesomeapp.messagelogin.Api116_6
import com.awesomeapp.networklogin.Api112_6
import com.awesomeapp.sessionlogin.Api120_6
import com.awesomeapp.gallerylogin.Api144_6
import com.awesomeapp.logidentity.Api172_6
import com.awesomeapp.logidentity.Model172_8
import com.awesomeapp.logidentity.Model172_9
import com.awesomeapp.logidentity.Activity172_10
import com.awesomeapp.logidentity.Model172_12

@Module
@InstallIn(SingletonComponent::class)
object Module_172 {
    @Provides
    @Singleton
    fun provideRepository172_5(
        api0: Api148_6 = Api148_6(),
        api1: Api128_6 = Api128_6(),
        api2: Api132_6 = Api132_6(),
        api3: Api104_6 = Api104_6(),
        api4: Api136_6 = Api136_6(),
        api5: Api140_6 = Api140_6(),
        api6: Api108_6 = Api108_6(),
        api7: Api116_6 = Api116_6(),
        api8: Api112_6 = Api112_6(),
        api9: Api120_6 = Api120_6(),
        api10: Api144_6 = Api144_6()
    ): Repository172_5 {
        return Repository172_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6, 
        api7, 
        api8, 
        api9, 
        api10)
    }

    @Provides
    @Singleton
    fun provideApi172_6(): Api172_6 {
        return Api172_6()
    }
}