/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.inframigration.DatasetMigrationConfigDbDaoImpl
 *  com.facebook.business.cloudbridge.dao.inframigration.DatasetMigrationConfigDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.inframigration.DatasetMigrationConfigDbDaoImpl;
import com.facebook.business.cloudbridge.dao.inframigration.DatasetMigrationConfigDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvideDatasetMigrationConfigDbDaoFactory
implements Factory<DatasetMigrationConfigDbDao> {
    private final DbDaoModule module;
    private final Provider<DatasetMigrationConfigDbDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvideDatasetMigrationConfigDbDaoFactory(DbDaoModule module, Provider<DatasetMigrationConfigDbDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public DatasetMigrationConfigDbDao get() {
        return DbDaoModule_ProvideDatasetMigrationConfigDbDaoFactory.provideDatasetMigrationConfigDbDao(this.module, this.accessDaoProvider);
    }

    public static DbDaoModule_ProvideDatasetMigrationConfigDbDaoFactory create(DbDaoModule module, Provider<DatasetMigrationConfigDbDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvideDatasetMigrationConfigDbDaoFactory(module, accessDaoProvider);
    }

    public static DatasetMigrationConfigDbDao provideDatasetMigrationConfigDbDao(DbDaoModule instance, Provider<DatasetMigrationConfigDbDaoImpl> accessDao) {
        return (DatasetMigrationConfigDbDao)Preconditions.checkNotNullFromProvides((Object)instance.provideDatasetMigrationConfigDbDao(accessDao));
    }
}

