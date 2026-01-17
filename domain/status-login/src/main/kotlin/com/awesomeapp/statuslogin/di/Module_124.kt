package com.awesomeapp.statuslogin.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.statuslogin.Viewmodel124_1
import com.awesomeapp.statuslogin.Activity124_2
import com.awesomeapp.statuslogin.Activity124_3
import com.awesomeapp.statuslogin.Fragment124_4
import com.awesomeapp.statuslogin.Repository124_5
import com.awesomeapp.notificationcontact.Api68_6
import com.awesomeapp.weathercontact.Api88_6
import com.awesomeapp.metriccontact.Api76_6
import com.awesomeapp.alarmcontact.Api80_6
import com.awesomeapp.analyticscontact.Api72_6
import com.awesomeapp.postcontact.Api60_6
import com.awesomeapp.usercontact.Api56_6
import com.awesomeapp.statuslogin.Api124_6
import com.awesomeapp.statuslogin.Model124_7
import com.awesomeapp.statuslogin.Activity124_8

@Module
@InstallIn(SingletonComponent::class)
object Module_124 {
    @Provides
    @Singleton
    fun provideRepository124_5(
        api0: Api68_6 = Api68_6(),
        api1: Api88_6 = Api88_6(),
        api2: Api76_6 = Api76_6(),
        api3: Api80_6 = Api80_6(),
        api4: Api72_6 = Api72_6(),
        api5: Api60_6 = Api60_6(),
        api6: Api56_6 = Api56_6()
    ): Repository124_5 {
        return Repository124_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6)
    }

    @Provides
    @Singleton
    fun provideApi124_6(): Api124_6 {
        return Api124_6()
    }
}