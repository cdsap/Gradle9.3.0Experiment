package com.awesomeapp.settingcheckout.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.settingcheckout.Viewmodel216_1
import com.awesomeapp.settingcheckout.Activity216_2
import com.awesomeapp.settingcheckout.Activity216_3
import com.awesomeapp.settingcheckout.Fragment216_4
import com.awesomeapp.settingcheckout.Repository216_5
import com.awesomeapp.playlistidentity.Api196_6
import com.awesomeapp.newsidentity.Api188_6
import com.awesomeapp.settingcheckout.Api216_6
import com.awesomeapp.settingcheckout.Usecase216_7
import com.awesomeapp.settingcheckout.Model216_9
import com.awesomeapp.settingcheckout.Model216_10
import com.awesomeapp.settingcheckout.Activity216_11
import com.awesomeapp.settingcheckout.Model216_13
import com.awesomeapp.settingcheckout.Activity216_14

@Module
@InstallIn(SingletonComponent::class)
object Module_216 {
    @Provides
    @Singleton
    fun provideRepository216_5(
        api0: Api196_6 = Api196_6(),
        api1: Api188_6 = Api188_6()
    ): Repository216_5 {
        return Repository216_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi216_6(): Api216_6 {
        return Api216_6()
    }
}