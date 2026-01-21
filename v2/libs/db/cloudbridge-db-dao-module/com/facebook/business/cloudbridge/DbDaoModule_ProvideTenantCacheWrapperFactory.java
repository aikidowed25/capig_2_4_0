/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl
 *  com.facebook.business.cloudbridge.config.watch.ChangelogWatcher
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl
 *  com.facebook.business.cloudbridge.infra.core.DatabaseProviders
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
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl;
import com.facebook.business.cloudbridge.config.watch.ChangelogWatcher;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl;
import com.facebook.business.cloudbridge.infra.core.DatabaseProviders;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvideTenantCacheWrapperFactory
implements Factory<TenantDbDaoCacheWrapper> {
    private final DbDaoModule module;
    private final Provider<TenantAccessDaoCacheWrapperImpl> accessWrapperProvider;
    private final Provider<TenantDbDaoCacheWrapperImpl> mdbWrapperProvider;
    private final Provider<DatabaseProviders> databaseProvider;
    private final Provider<ChangelogWatcher> changelogWatcherProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public DbDaoModule_ProvideTenantCacheWrapperFactory(DbDaoModule module, Provider<TenantAccessDaoCacheWrapperImpl> accessWrapperProvider, Provider<TenantDbDaoCacheWrapperImpl> mdbWrapperProvider, Provider<DatabaseProviders> databaseProvider, Provider<ChangelogWatcher> changelogWatcherProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.module = module;
        this.accessWrapperProvider = accessWrapperProvider;
        this.mdbWrapperProvider = mdbWrapperProvider;
        this.databaseProvider = databaseProvider;
        this.changelogWatcherProvider = changelogWatcherProvider;
        this.scopesProvider = scopesProvider;
    }

    public TenantDbDaoCacheWrapper get() {
        return DbDaoModule_ProvideTenantCacheWrapperFactory.provideTenantCacheWrapper(this.module, this.accessWrapperProvider, this.mdbWrapperProvider, (DatabaseProviders)this.databaseProvider.get(), (ChangelogWatcher)this.changelogWatcherProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static DbDaoModule_ProvideTenantCacheWrapperFactory create(DbDaoModule module, Provider<TenantAccessDaoCacheWrapperImpl> accessWrapperProvider, Provider<TenantDbDaoCacheWrapperImpl> mdbWrapperProvider, Provider<DatabaseProviders> databaseProvider, Provider<ChangelogWatcher> changelogWatcherProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new DbDaoModule_ProvideTenantCacheWrapperFactory(module, accessWrapperProvider, mdbWrapperProvider, databaseProvider, changelogWatcherProvider, scopesProvider);
    }

    public static TenantDbDaoCacheWrapper provideTenantCacheWrapper(DbDaoModule instance, Provider<TenantAccessDaoCacheWrapperImpl> accessWrapper, Provider<TenantDbDaoCacheWrapperImpl> mdbWrapper, DatabaseProviders databaseProvider, ChangelogWatcher changelogWatcher, CloudBridgeScopes scopes) {
        return (TenantDbDaoCacheWrapper)Preconditions.checkNotNullFromProvides((Object)instance.provideTenantCacheWrapper(accessWrapper, mdbWrapper, databaseProvider, changelogWatcher, scopes));
    }
}

