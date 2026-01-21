/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.meta.business.cloudbridge.pipeline.observers.SDKVersionUpdateObserver
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.cloudbridge.pipeline.observers;

import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.meta.business.cloudbridge.pipeline.observers.SDKVersionUpdateObserver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SDKVersionUpdateObserver_Factory
implements Factory<SDKVersionUpdateObserver> {
    private final Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoCacheProvider;
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;

    public SDKVersionUpdateObserver_Factory(Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoCacheProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider) {
        this.dataSourceDbDaoCacheProvider = dataSourceDbDaoCacheProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
    }

    public SDKVersionUpdateObserver get() {
        return SDKVersionUpdateObserver_Factory.newInstance((DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoCacheProvider.get(), (DataSourceDbDao)this.dataSourceDbDaoProvider.get());
    }

    public static SDKVersionUpdateObserver_Factory create(Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoCacheProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider) {
        return new SDKVersionUpdateObserver_Factory(dataSourceDbDaoCacheProvider, dataSourceDbDaoProvider);
    }

    public static SDKVersionUpdateObserver newInstance(DataSourceDbDaoCacheWrapper dataSourceDbDaoCache, DataSourceDbDao dataSourceDbDao) {
        return new SDKVersionUpdateObserver(dataSourceDbDaoCache, dataSourceDbDao);
    }
}

