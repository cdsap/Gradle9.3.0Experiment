package com.awesomeapp.todocheckout.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.todocheckout.Viewmodel232_1
import com.awesomeapp.todocheckout.Activity232_2
import com.awesomeapp.todocheckout.Activity232_3
import com.awesomeapp.todocheckout.Fragment232_4
import com.awesomeapp.todocheckout.Repository232_5
import com.awesomeapp.identitycheckout.Api200_6
import com.awesomeapp.playlistidentity.Api196_6
import com.awesomeapp.checkoutidentity.Api152_6
import com.awesomeapp.todocheckout.Api232_6
import com.awesomeapp.todocheckout.Model232_8
import com.awesomeapp.todocheckout.Model232_9
import com.awesomeapp.todocheckout.Activity232_10
import com.awesomeapp.todocheckout.Model232_12
import com.awesomeapp.todocheckout.Activity232_13
import com.awesomeapp.todocheckout.Model232_15
import com.awesomeapp.todocheckout.Activity232_16

@Module
@InstallIn(SingletonComponent::class)
object Module_232 {
    @Provides
    @Singleton
    fun provideRepository232_5(
        api0: Api200_6 = Api200_6(),
        api1: Api196_6 = Api196_6(),
        api2: Api152_6 = Api152_6()
    ): Repository232_5 {
        return Repository232_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi232_6(): Api232_6 {
        return Api232_6()
    }
}