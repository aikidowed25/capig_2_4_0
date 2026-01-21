/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.inframigration.UserMigrationConfigDbDaoImpl
 *  com.facebook.business.cloudbridge.dao.inframigration.UserMigrationConfigDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.inframigration.UserMigrationConfigDbDaoImpl;
import com.facebook.business.cloudbridge.dao.inframigration.UserMigrationConfigDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvideUserMigrationConfigDbDaoFactory
implements Factory<UserMigrationConfigDbDao> {
    private final DbDaoModule module;
    private final Provider<UserMigrationConfigDbDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvideUserMigrationConfigDbDaoFactory(DbDaoModule module, Provider<UserMigrationConfigDbDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public UserMigrationConfigDbDao get() {
        return DbDaoModule_ProvideUserMigrationConfigDbDaoFactory.provideUserMigrationConfigDbDao(this.module, this.accessDaoProvider);
    }

    public static DbDaoModule_ProvideUserMigrationConfigDbDaoFactory create(DbDaoModule module, Provider<UserMigrationConfigDbDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvideUserMigrationConfigDbDaoFactory(module, accessDaoProvider);
    }

    public static UserMigrationConfigDbDao provideUserMigrationConfigDbDao(DbDaoModule instance, Provider<UserMigrationConfigDbDaoImpl> accessDao) {
        return (UserMigrationConfigDbDao)Preconditions.checkNotNullFromProvides((Object)instance.provideUserMigrationConfigDbDao(accessDao));
    }
}

