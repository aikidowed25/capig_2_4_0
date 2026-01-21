/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl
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
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl;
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
public final class DbDaoModule_ProvideTenantDbDaoFactory
implements Factory<TenantDbDao> {
    private final DbDaoModule module;
    private final Provider<TenantAccessDaoImpl> accessDaoProvider;
    private final Provider<TenantDbDaoImpl> mdbDaoProvider;
    private final Provider<DatabaseProviders> databaseProvider;

    public DbDaoModule_ProvideTenantDbDaoFactory(DbDaoModule module, Provider<TenantAccessDaoImpl> accessDaoProvider, Provider<TenantDbDaoImpl> mdbDaoProvider, Provider<DatabaseProviders> databaseProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
        this.mdbDaoProvider = mdbDaoProvider;
        this.databaseProvider = databaseProvider;
    }

    public TenantDbDao get() {
        return DbDaoModule_ProvideTenantDbDaoFactory.provideTenantDbDao(this.module, this.accessDaoProvider, this.mdbDaoProvider, (DatabaseProviders)this.databaseProvider.get());
    }

    public static DbDaoModule_ProvideTenantDbDaoFactory create(DbDaoModule module, Provider<TenantAccessDaoImpl> accessDaoProvider, Provider<TenantDbDaoImpl> mdbDaoProvider, Provider<DatabaseProviders> databaseProvider) {
        return new DbDaoModule_ProvideTenantDbDaoFactory(module, accessDaoProvider, mdbDaoProvider, databaseProvider);
    }

    public static TenantDbDao provideTenantDbDao(DbDaoModule instance, Provider<TenantAccessDaoImpl> accessDao, Provider<TenantDbDaoImpl> mdbDao, DatabaseProviders databaseProvider) {
        return (TenantDbDao)Preconditions.checkNotNullFromProvides((Object)instance.provideTenantDbDao(accessDao, mdbDao, databaseProvider));
    }
}

