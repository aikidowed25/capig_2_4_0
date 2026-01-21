/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.dataset.usage.DataSetUsageAccessDaoImpl
 *  com.facebook.business.cloudbridge.dao.dataset.DataSetUsageDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.dataset.usage.DataSetUsageAccessDaoImpl;
import com.facebook.business.cloudbridge.dao.dataset.DataSetUsageDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvideDataSetUsageDbDaoFactory
implements Factory<DataSetUsageDbDao> {
    private final DbDaoModule module;
    private final Provider<DataSetUsageAccessDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvideDataSetUsageDbDaoFactory(DbDaoModule module, Provider<DataSetUsageAccessDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public DataSetUsageDbDao get() {
        return DbDaoModule_ProvideDataSetUsageDbDaoFactory.provideDataSetUsageDbDao(this.module, (DataSetUsageAccessDaoImpl)this.accessDaoProvider.get());
    }

    public static DbDaoModule_ProvideDataSetUsageDbDaoFactory create(DbDaoModule module, Provider<DataSetUsageAccessDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvideDataSetUsageDbDaoFactory(module, accessDaoProvider);
    }

    public static DataSetUsageDbDao provideDataSetUsageDbDao(DbDaoModule instance, DataSetUsageAccessDaoImpl accessDao) {
        return (DataSetUsageDbDao)Preconditions.checkNotNullFromProvides((Object)instance.provideDataSetUsageDbDao(accessDao));
    }
}

