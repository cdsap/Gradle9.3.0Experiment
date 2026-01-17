package com.awesomeapp.fileidentity.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.fileidentity.Viewmodel180_1
import com.awesomeapp.fileidentity.Activity180_2
import com.awesomeapp.fileidentity.Activity180_3
import com.awesomeapp.fileidentity.Fragment180_4
import com.awesomeapp.fileidentity.Repository180_5
import com.awesomeapp.commentlogin.Api108_6
import com.awesomeapp.eventlogin.Api128_6
import com.awesomeapp.articlelogin.Api140_6
import com.awesomeapp.documentlogin.Api132_6
import com.awesomeapp.messagelogin.Api116_6
import com.awesomeapp.statuslogin.Api124_6
import com.awesomeapp.cartlogin.Api104_6
import com.awesomeapp.maplogin.Api136_6
import com.awesomeapp.gallerylogin.Api144_6
import com.awesomeapp.pushidentity.Api148_6
import com.awesomeapp.fileidentity.Api180_6
import com.awesomeapp.fileidentity.Service180_7
import com.awesomeapp.fileidentity.Worker180_8
import com.awesomeapp.fileidentity.Usecase180_9
import com.awesomeapp.fileidentity.Model180_11
import com.awesomeapp.fileidentity.Model180_12
import com.awesomeapp.fileidentity.Activity180_13

@Module
@InstallIn(SingletonComponent::class)
object Module_180 {
    @Provides
    @Singleton
    fun provideRepository180_5(
        api0: Api108_6 = Api108_6(),
        api1: Api128_6 = Api128_6(),
        api2: Api140_6 = Api140_6(),
        api3: Api132_6 = Api132_6(),
        api4: Api116_6 = Api116_6(),
        api5: Api124_6 = Api124_6(),
        api6: Api104_6 = Api104_6(),
        api7: Api136_6 = Api136_6(),
        api8: Api144_6 = Api144_6(),
        api9: Api148_6 = Api148_6()
    ): Repository180_5 {
        return Repository180_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6, 
        api7, 
        api8, 
        api9)
    }

    @Provides
    @Singleton
    fun provideApi180_6(): Api180_6 {
        return Api180_6()
    }
}