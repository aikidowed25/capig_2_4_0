/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AHSDKConfigHelper
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk;

import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AHSDKConfigHelper;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AhSdkService_Factory
implements Factory<AhSdkService> {
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;
    private final Provider<AHSDKConfigHelper> ahSdkConfigHelperProvider;

    public AhSdkService_Factory(Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<AHSDKConfigHelper> ahSdkConfigHelperProvider) {
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.ahSdkConfigHelperProvider = ahSdkConfigHelperProvider;
    }

    public AhSdkService get() {
        return AhSdkService_Factory.newInstance((DataSourceDbDao)this.dataSourceDbDaoProvider.get(), (AHSDKConfigHelper)this.ahSdkConfigHelperProvider.get());
    }

    public static AhSdkService_Factory create(Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<AHSDKConfigHelper> ahSdkConfigHelperProvider) {
        return new AhSdkService_Factory(dataSourceDbDaoProvider, ahSdkConfigHelperProvider);
    }

    public static AhSdkService newInstance(DataSourceDbDao dataSourceDbDao, AHSDKConfigHelper ahSdkConfigHelper) {
        return new AhSdkService(dataSourceDbDao, ahSdkConfigHelper);
    }
}

