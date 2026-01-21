/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl
 *  com.facebook.business.cloudbridge.config.watch.ChangelogWatcher
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl;
import com.facebook.business.cloudbridge.config.watch.ChangelogWatcher;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvideConfigImageDaoFactory
implements Factory<ConfigImageDao> {
    private final DbDaoModule module;
    private final Provider<ConfigImageDaoImpl> providerProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ChangelogWatcher> changelogWatcherProvider;

    public DbDaoModule_ProvideConfigImageDaoFactory(DbDaoModule module, Provider<ConfigImageDaoImpl> providerProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<ChangelogWatcher> changelogWatcherProvider) {
        this.module = module;
        this.providerProvider = providerProvider;
        this.scopesProvider = scopesProvider;
        this.changelogWatcherProvider = changelogWatcherProvider;
    }

    public ConfigImageDao get() {
        return DbDaoModule_ProvideConfigImageDaoFactory.provideConfigImageDao(this.module, this.providerProvider, (CloudBridgeScopes)this.scopesProvider.get(), (ChangelogWatcher)this.changelogWatcherProvider.get());
    }

    public static DbDaoModule_ProvideConfigImageDaoFactory create(DbDaoModule module, Provider<ConfigImageDaoImpl> providerProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<ChangelogWatcher> changelogWatcherProvider) {
        return new DbDaoModule_ProvideConfigImageDaoFactory(module, providerProvider, scopesProvider, changelogWatcherProvider);
    }

    public static ConfigImageDao provideConfigImageDao(DbDaoModule instance, Provider<ConfigImageDaoImpl> provider, CloudBridgeScopes scopes, ChangelogWatcher changelogWatcher) {
        return (ConfigImageDao)Preconditions.checkNotNullFromProvides((Object)instance.provideConfigImageDao(provider, scopes, changelogWatcher));
    }
}

