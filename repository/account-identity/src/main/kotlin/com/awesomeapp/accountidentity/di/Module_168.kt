package com.awesomeapp.accountidentity.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.accountidentity.Viewmodel168_1
import com.awesomeapp.accountidentity.Activity168_2
import com.awesomeapp.accountidentity.Activity168_3
import com.awesomeapp.accountidentity.Fragment168_4
import com.awesomeapp.accountidentity.Repository168_5
import com.awesomeapp.statuslogin.Api124_6
import com.awesomeapp.articlelogin.Api140_6
import com.awesomeapp.pushidentity.Api148_6
import com.awesomeapp.accountidentity.Api168_6
import com.awesomeapp.accountidentity.Usecase168_7
import com.awesomeapp.accountidentity.Model168_9
import com.awesomeapp.accountidentity.Model168_10
import com.awesomeapp.accountidentity.Activity168_11
import com.awesomeapp.accountidentity.Model168_13
import com.awesomeapp.accountidentity.Activity168_14
import com.awesomeapp.accountidentity.Model168_16
import com.awesomeapp.accountidentity.Activity168_17
import com.awesomeapp.accountidentity.Model168_19
import com.awesomeapp.accountidentity.Activity168_20

@Module
@InstallIn(SingletonComponent::class)
object Module_168 {
    @Provides
    @Singleton
    fun provideRepository168_5(
        api0: Api124_6 = Api124_6(),
        api1: Api140_6 = Api140_6(),
        api2: Api148_6 = Api148_6()
    ): Repository168_5 {
        return Repository168_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi168_6(): Api168_6 {
        return Api168_6()
    }
}