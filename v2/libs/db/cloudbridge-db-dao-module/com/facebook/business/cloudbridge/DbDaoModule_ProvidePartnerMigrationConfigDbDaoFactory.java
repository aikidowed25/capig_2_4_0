/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.inframigration.PartnerMigrationConfigDbDaoImpl
 *  com.facebook.business.cloudbridge.dao.inframigration.PartnerMigrationConfigDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.inframigration.PartnerMigrationConfigDbDaoImpl;
import com.facebook.business.cloudbridge.dao.inframigration.PartnerMigrationConfigDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvidePartnerMigrationConfigDbDaoFactory
implements Factory<PartnerMigrationConfigDbDao> {
    private final DbDaoModule module;
    private final Provider<PartnerMigrationConfigDbDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvidePartnerMigrationConfigDbDaoFactory(DbDaoModule module, Provider<PartnerMigrationConfigDbDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public PartnerMigrationConfigDbDao get() {
        return DbDaoModule_ProvidePartnerMigrationConfigDbDaoFactory.providePartnerMigrationConfigDbDao(this.module, this.accessDaoProvider);
    }

    public static DbDaoModule_ProvidePartnerMigrationConfigDbDaoFactory create(DbDaoModule module, Provider<PartnerMigrationConfigDbDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvidePartnerMigrationConfigDbDaoFactory(module, accessDaoProvider);
    }

    public static PartnerMigrationConfigDbDao providePartnerMigrationConfigDbDao(DbDaoModule instance, Provider<PartnerMigrationConfigDbDaoImpl> accessDao) {
        return (PartnerMigrationConfigDbDao)Preconditions.checkNotNullFromProvides((Object)instance.providePartnerMigrationConfigDbDao(accessDao));
    }
}

