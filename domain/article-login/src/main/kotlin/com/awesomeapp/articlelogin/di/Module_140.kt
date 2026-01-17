package com.awesomeapp.articlelogin.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.articlelogin.Viewmodel140_1
import com.awesomeapp.articlelogin.Activity140_2
import com.awesomeapp.articlelogin.Activity140_3
import com.awesomeapp.articlelogin.Fragment140_4
import com.awesomeapp.articlelogin.Repository140_5
import com.awesomeapp.metriccontact.Api76_6
import com.awesomeapp.synccontact.Api64_6
import com.awesomeapp.notificationcontact.Api68_6
import com.awesomeapp.contactlogin.Api100_6
import com.awesomeapp.mediacontact.Api96_6
import com.awesomeapp.analyticscontact.Api72_6
import com.awesomeapp.usercontact.Api56_6
import com.awesomeapp.articlelogin.Api140_6
import com.awesomeapp.articlelogin.Service140_7
import com.awesomeapp.articlelogin.Worker140_8
import com.awesomeapp.articlelogin.Model140_10

@Module
@InstallIn(SingletonComponent::class)
object Module_140 {
    @Provides
    @Singleton
    fun provideRepository140_5(
        api0: Api76_6 = Api76_6(),
        api1: Api64_6 = Api64_6(),
        api2: Api68_6 = Api68_6(),
        api3: Api100_6 = Api100_6(),
        api4: Api96_6 = Api96_6(),
        api5: Api72_6 = Api72_6(),
        api6: Api56_6 = Api56_6()
    ): Repository140_5 {
        return Repository140_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6)
    }

    @Provides
    @Singleton
    fun provideApi140_6(): Api140_6 {
        return Api140_6()
    }
}