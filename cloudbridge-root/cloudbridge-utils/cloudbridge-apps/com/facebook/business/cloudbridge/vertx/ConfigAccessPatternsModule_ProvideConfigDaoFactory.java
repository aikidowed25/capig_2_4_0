/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.DatabaseProviders
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.infra.core.DatabaseProviders;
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
public final class ConfigAccessPatternsModule_ProvideConfigDaoFactory
implements Factory<TenantAwareConfigDao> {
    private final ConfigAccessPatternsModule module;
    private final Provider<TenantAwareConfigDao> mdbDaoProvider;
    private final Provider<TenantAwareConfigDao> accessDaoProvider;
    private final Provider<DatabaseProviders> databaseProvider;

    public ConfigAccessPatternsModule_ProvideConfigDaoFactory(ConfigAccessPatternsModule module, Provider<TenantAwareConfigDao> mdbDaoProvider, Provider<TenantAwareConfigDao> accessDaoProvider, Provider<DatabaseProviders> databaseProvider) {
        this.module = module;
        this.mdbDaoProvider = mdbDaoProvider;
        this.accessDaoProvider = accessDaoProvider;
        this.databaseProvider = databaseProvider;
    }

    public TenantAwareConfigDao get() {
        return ConfigAccessPatternsModule_ProvideConfigDaoFactory.provideConfigDao(this.module, this.mdbDaoProvider, this.accessDaoProvider, (DatabaseProviders)this.databaseProvider.get());
    }

    public static ConfigAccessPatternsModule_ProvideConfigDaoFactory create(ConfigAccessPatternsModule module, Provider<TenantAwareConfigDao> mdbDaoProvider, Provider<TenantAwareConfigDao> accessDaoProvider, Provider<DatabaseProviders> databaseProvider) {
        return new ConfigAccessPatternsModule_ProvideConfigDaoFactory(module, mdbDaoProvider, accessDaoProvider, databaseProvider);
    }

    public static TenantAwareConfigDao provideConfigDao(ConfigAccessPatternsModule instance, Provider<TenantAwareConfigDao> mdbDaoProvider, Provider<TenantAwareConfigDao> accessDaoProvider, DatabaseProviders databaseProvider) {
        return (TenantAwareConfigDao)Preconditions.checkNotNullFromProvides((Object)instance.provideConfigDao(mdbDaoProvider, accessDaoProvider, databaseProvider));
    }
}

