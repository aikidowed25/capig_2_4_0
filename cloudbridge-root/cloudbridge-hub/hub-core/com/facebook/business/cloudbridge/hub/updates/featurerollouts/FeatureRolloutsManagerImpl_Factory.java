/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.updates.featurerollouts;

import com.facebook.business.cloudbridge.hub.updates.featurerollouts.FeatureConfigDownloader;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.FeatureRolloutsManagerImpl;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class FeatureRolloutsManagerImpl_Factory
implements Factory<FeatureRolloutsManagerImpl> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<FeatureConfigDownloader> configDownloaderProvider;

    public FeatureRolloutsManagerImpl_Factory(Provider<ConfigDao> configDaoProvider, Provider<FeatureConfigDownloader> configDownloaderProvider) {
        this.configDaoProvider = configDaoProvider;
        this.configDownloaderProvider = configDownloaderProvider;
    }

    public FeatureRolloutsManagerImpl get() {
        return FeatureRolloutsManagerImpl_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (FeatureConfigDownloader)this.configDownloaderProvider.get());
    }

    public static FeatureRolloutsManagerImpl_Factory create(Provider<ConfigDao> configDaoProvider, Provider<FeatureConfigDownloader> configDownloaderProvider) {
        return new FeatureRolloutsManagerImpl_Factory(configDaoProvider, configDownloaderProvider);
    }

    public static FeatureRolloutsManagerImpl newInstance(ConfigDao configDao, FeatureConfigDownloader configDownloader) {
        return new FeatureRolloutsManagerImpl(configDao, configDownloader);
    }
}

