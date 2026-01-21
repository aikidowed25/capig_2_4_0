/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.core.CoreAccessPatterns
 *  com.facebook.business.cloudbridge.config.watch.ChangelogWatcher
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.access.core.CoreAccessPatterns;
import com.facebook.business.cloudbridge.config.watch.ChangelogWatcher;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class ConfigAccessPatternsModule_ProvideAccessDbConfigDaoFactory
implements Factory<TenantAwareConfigDao> {
    private final ConfigAccessPatternsModule module;
    private final Provider<CoreAccessPatterns> coreAccessPatternsProvider;
    private final Provider<ChangelogWatcher> changelogWatcherProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public ConfigAccessPatternsModule_ProvideAccessDbConfigDaoFactory(ConfigAccessPatternsModule module, Provider<CoreAccessPatterns> coreAccessPatternsProvider, Provider<ChangelogWatcher> changelogWatcherProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.module = module;
        this.coreAccessPatternsProvider = coreAccessPatternsProvider;
        this.changelogWatcherProvider = changelogWatcherProvider;
        this.scopesProvider = scopesProvider;
    }

    public TenantAwareConfigDao get() {
        return ConfigAccessPatternsModule_ProvideAccessDbConfigDaoFactory.provideAccessDbConfigDao(this.module, (CoreAccessPatterns)this.coreAccessPatternsProvider.get(), (ChangelogWatcher)this.changelogWatcherProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static ConfigAccessPatternsModule_ProvideAccessDbConfigDaoFactory create(ConfigAccessPatternsModule module, Provider<CoreAccessPatterns> coreAccessPatternsProvider, Provider<ChangelogWatcher> changelogWatcherProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new ConfigAccessPatternsModule_ProvideAccessDbConfigDaoFactory(module, coreAccessPatternsProvider, changelogWatcherProvider, scopesProvider);
    }

    public static TenantAwareConfigDao provideAccessDbConfigDao(ConfigAccessPatternsModule instance, CoreAccessPatterns coreAccessPatterns, ChangelogWatcher changelogWatcher, CloudBridgeScopes scopes) {
        return (TenantAwareConfigDao)Preconditions.checkNotNullFromProvides((Object)instance.provideAccessDbConfigDao(coreAccessPatterns, changelogWatcher, scopes));
    }
}

