package com.awesomeapp.gallerylogin.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.gallerylogin.Viewmodel144_1
import com.awesomeapp.gallerylogin.Activity144_2
import com.awesomeapp.gallerylogin.Activity144_3
import com.awesomeapp.gallerylogin.Fragment144_4
import com.awesomeapp.gallerylogin.Repository144_5
import com.awesomeapp.mediacontact.Api96_6
import com.awesomeapp.synccontact.Api64_6
import com.awesomeapp.postcontact.Api60_6
import com.awesomeapp.analyticscontact.Api72_6
import com.awesomeapp.alarmcontact.Api80_6
import com.awesomeapp.notecontact.Api84_6
import com.awesomeapp.weathercontact.Api88_6
import com.awesomeapp.logincontact.Api52_6
import com.awesomeapp.usercontact.Api56_6
import com.awesomeapp.gallerylogin.Api144_6
import com.awesomeapp.gallerylogin.Usecase144_7
import com.awesomeapp.gallerylogin.Model144_8
import com.awesomeapp.gallerylogin.Activity144_9

@Module
@InstallIn(SingletonComponent::class)
object Module_144 {
    @Provides
    @Singleton
    fun provideRepository144_5(
        api0: Api96_6 = Api96_6(),
        api1: Api64_6 = Api64_6(),
        api2: Api60_6 = Api60_6(),
        api3: Api72_6 = Api72_6(),
        api4: Api80_6 = Api80_6(),
        api5: Api84_6 = Api84_6(),
        api6: Api88_6 = Api88_6(),
        api7: Api52_6 = Api52_6(),
        api8: Api56_6 = Api56_6()
    ): Repository144_5 {
        return Repository144_5(api0, 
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
    fun provideApi144_6(): Api144_6 {
        return Api144_6()
    }
}