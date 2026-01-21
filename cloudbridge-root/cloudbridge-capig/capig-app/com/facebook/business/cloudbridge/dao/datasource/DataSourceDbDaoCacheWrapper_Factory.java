/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dao.datasource;

import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DataSourceDbDaoCacheWrapper_Factory
implements Factory<DataSourceDbDaoCacheWrapper> {
    private final Provider<ConfigImageCacheWrapper> configImageCacheProvider;

    public DataSourceDbDaoCacheWrapper_Factory(Provider<ConfigImageCacheWrapper> configImageCacheProvider) {
        this.configImageCacheProvider = configImageCacheProvider;
    }

    public DataSourceDbDaoCacheWrapper get() {
        return DataSourceDbDaoCacheWrapper_Factory.newInstance((ConfigImageCacheWrapper)this.configImageCacheProvider.get());
    }

    public static DataSourceDbDaoCacheWrapper_Factory create(Provider<ConfigImageCacheWrapper> configImageCacheProvider) {
        return new DataSourceDbDaoCacheWrapper_Factory(configImageCacheProvider);
    }

    public static DataSourceDbDaoCacheWrapper newInstance(ConfigImageCacheWrapper configImageCache) {
        return new DataSourceDbDaoCacheWrapper(configImageCache);
    }
}

