package com.awesomeapp.logincart.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.logincart.Viewmodel248_1
import com.awesomeapp.logincart.Activity248_2
import com.awesomeapp.logincart.Activity248_3
import com.awesomeapp.logincart.Fragment248_4
import com.awesomeapp.logincart.Repository248_5
import com.awesomeapp.photoidentity.Api192_6
import com.awesomeapp.playlistidentity.Api196_6
import com.awesomeapp.logidentity.Api172_6
import com.awesomeapp.logincart.Api248_6
import com.awesomeapp.logincart.Model248_8
import com.awesomeapp.logincart.Model248_9
import com.awesomeapp.logincart.Activity248_10
import com.awesomeapp.logincart.Model248_12
import com.awesomeapp.logincart.Activity248_13
import com.awesomeapp.logincart.Model248_15
import com.awesomeapp.logincart.Activity248_16
import com.awesomeapp.logincart.Model248_18
import com.awesomeapp.logincart.Activity248_19
import com.awesomeapp.logincart.Model248_21
import com.awesomeapp.logincart.Activity248_22
import com.awesomeapp.logincart.Model248_24
import com.awesomeapp.logincart.Activity248_25

@Module
@InstallIn(SingletonComponent::class)
object Module_248 {
    @Provides
    @Singleton
    fun provideRepository248_5(
        api0: Api192_6 = Api192_6(),
        api1: Api196_6 = Api196_6(),
        api2: Api172_6 = Api172_6()
    ): Repository248_5 {
        return Repository248_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi248_6(): Api248_6 {
        return Api248_6()
    }
}