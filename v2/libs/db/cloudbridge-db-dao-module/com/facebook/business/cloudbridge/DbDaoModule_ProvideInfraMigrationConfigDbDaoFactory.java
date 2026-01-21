/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.inframigration.InfraMigrationConfigDbDaoImpl
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.inframigration.InfraMigrationConfigDbDaoImpl;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvideInfraMigrationConfigDbDaoFactory
implements Factory<InfraMigrationConfigDbDao> {
    private final DbDaoModule module;
    private final Provider<InfraMigrationConfigDbDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvideInfraMigrationConfigDbDaoFactory(DbDaoModule module, Provider<InfraMigrationConfigDbDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public InfraMigrationConfigDbDao get() {
        return DbDaoModule_ProvideInfraMigrationConfigDbDaoFactory.provideInfraMigrationConfigDbDao(this.module, this.accessDaoProvider);
    }

    public static DbDaoModule_ProvideInfraMigrationConfigDbDaoFactory create(DbDaoModule module, Provider<InfraMigrationConfigDbDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvideInfraMigrationConfigDbDaoFactory(module, accessDaoProvider);
    }

    public static InfraMigrationConfigDbDao provideInfraMigrationConfigDbDao(DbDaoModule instance, Provider<InfraMigrationConfigDbDaoImpl> accessDao) {
        return (InfraMigrationConfigDbDao)Preconditions.checkNotNullFromProvides((Object)instance.provideInfraMigrationConfigDbDao(accessDao));
    }
}

