/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dao.datadestination;

import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DataDestinationDbDaoCacheWrapper_Factory
implements Factory<DataDestinationDbDaoCacheWrapper> {
    private final Provider<ConfigImageCacheWrapper> configImageCacheProvider;

    public DataDestinationDbDaoCacheWrapper_Factory(Provider<ConfigImageCacheWrapper> configImageCacheProvider) {
        this.configImageCacheProvider = configImageCacheProvider;
    }

    public DataDestinationDbDaoCacheWrapper get() {
        return DataDestinationDbDaoCacheWrapper_Factory.newInstance((ConfigImageCacheWrapper)this.configImageCacheProvider.get());
    }

    public static DataDestinationDbDaoCacheWrapper_Factory create(Provider<ConfigImageCacheWrapper> configImageCacheProvider) {
        return new DataDestinationDbDaoCacheWrapper_Factory(configImageCacheProvider);
    }

    public static DataDestinationDbDaoCacheWrapper newInstance(ConfigImageCacheWrapper configImageCache) {
        return new DataDestinationDbDaoCacheWrapper(configImageCache);
    }
}

