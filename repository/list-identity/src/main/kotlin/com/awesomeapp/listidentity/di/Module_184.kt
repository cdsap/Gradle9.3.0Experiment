package com.awesomeapp.listidentity.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.listidentity.Viewmodel184_1
import com.awesomeapp.listidentity.Activity184_2
import com.awesomeapp.listidentity.Activity184_3
import com.awesomeapp.listidentity.Fragment184_4
import com.awesomeapp.listidentity.Repository184_5
import com.awesomeapp.messagelogin.Api116_6
import com.awesomeapp.statuslogin.Api124_6
import com.awesomeapp.commentlogin.Api108_6
import com.awesomeapp.documentlogin.Api132_6
import com.awesomeapp.maplogin.Api136_6
import com.awesomeapp.networklogin.Api112_6
import com.awesomeapp.sessionlogin.Api120_6
import com.awesomeapp.listidentity.Api184_6
import com.awesomeapp.listidentity.Model184_8
import com.awesomeapp.listidentity.Model184_9
import com.awesomeapp.listidentity.Activity184_10
import com.awesomeapp.listidentity.Model184_12
import com.awesomeapp.listidentity.Activity184_13
import com.awesomeapp.listidentity.Model184_15
import com.awesomeapp.listidentity.Activity184_16

@Module
@InstallIn(SingletonComponent::class)
object Module_184 {
    @Provides
    @Singleton
    fun provideRepository184_5(
        api0: Api116_6 = Api116_6(),
        api1: Api124_6 = Api124_6(),
        api2: Api108_6 = Api108_6(),
        api3: Api132_6 = Api132_6(),
        api4: Api136_6 = Api136_6(),
        api5: Api112_6 = Api112_6(),
        api6: Api120_6 = Api120_6()
    ): Repository184_5 {
        return Repository184_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6)
    }

    @Provides
    @Singleton
    fun provideApi184_6(): Api184_6 {
        return Api184_6()
    }
}