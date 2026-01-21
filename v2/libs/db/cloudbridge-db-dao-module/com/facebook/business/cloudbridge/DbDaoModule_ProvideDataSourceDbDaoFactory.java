/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.datasource.DataSourceAccessDaoImpl
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.datasource.DataSourceAccessDaoImpl;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvideDataSourceDbDaoFactory
implements Factory<DataSourceDbDao> {
    private final DbDaoModule module;
    private final Provider<DataSourceAccessDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvideDataSourceDbDaoFactory(DbDaoModule module, Provider<DataSourceAccessDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public DataSourceDbDao get() {
        return DbDaoModule_ProvideDataSourceDbDaoFactory.provideDataSourceDbDao(this.module, this.accessDaoProvider);
    }

    public static DbDaoModule_ProvideDataSourceDbDaoFactory create(DbDaoModule module, Provider<DataSourceAccessDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvideDataSourceDbDaoFactory(module, accessDaoProvider);
    }

    public static DataSourceDbDao provideDataSourceDbDao(DbDaoModule instance, Provider<DataSourceAccessDaoImpl> accessDao) {
        return (DataSourceDbDao)Preconditions.checkNotNullFromProvides((Object)instance.provideDataSourceDbDao(accessDao));
    }
}

