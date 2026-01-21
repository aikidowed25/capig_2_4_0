/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.inframigration.TenantMigrationConfigDbDaoImpl
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.inframigration.TenantMigrationConfigDbDaoImpl;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvideTenantMigrationConfigDbDaoFactory
implements Factory<TenantMigrationConfigDbDao> {
    private final DbDaoModule module;
    private final Provider<TenantMigrationConfigDbDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvideTenantMigrationConfigDbDaoFactory(DbDaoModule module, Provider<TenantMigrationConfigDbDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public TenantMigrationConfigDbDao get() {
        return DbDaoModule_ProvideTenantMigrationConfigDbDaoFactory.provideTenantMigrationConfigDbDao(this.module, this.accessDaoProvider);
    }

    public static DbDaoModule_ProvideTenantMigrationConfigDbDaoFactory create(DbDaoModule module, Provider<TenantMigrationConfigDbDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvideTenantMigrationConfigDbDaoFactory(module, accessDaoProvider);
    }

    public static TenantMigrationConfigDbDao provideTenantMigrationConfigDbDao(DbDaoModule instance, Provider<TenantMigrationConfigDbDaoImpl> accessDao) {
        return (TenantMigrationConfigDbDao)Preconditions.checkNotNullFromProvides((Object)instance.provideTenantMigrationConfigDbDao(accessDao));
    }
}

