/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.dataset.health.DataSetHealthCheckAccessDaoImpl
 *  com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.dataset.health.DataSetHealthCheckAccessDaoImpl;
import com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvideDataSetHealthCheckDbDaoFactory
implements Factory<DataSetHealthCheckDbDao> {
    private final DbDaoModule module;
    private final Provider<DataSetHealthCheckAccessDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvideDataSetHealthCheckDbDaoFactory(DbDaoModule module, Provider<DataSetHealthCheckAccessDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public DataSetHealthCheckDbDao get() {
        return DbDaoModule_ProvideDataSetHealthCheckDbDaoFactory.provideDataSetHealthCheckDbDao(this.module, (DataSetHealthCheckAccessDaoImpl)this.accessDaoProvider.get());
    }

    public static DbDaoModule_ProvideDataSetHealthCheckDbDaoFactory create(DbDaoModule module, Provider<DataSetHealthCheckAccessDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvideDataSetHealthCheckDbDaoFactory(module, accessDaoProvider);
    }

    public static DataSetHealthCheckDbDao provideDataSetHealthCheckDbDao(DbDaoModule instance, DataSetHealthCheckAccessDaoImpl accessDao) {
        return (DataSetHealthCheckDbDao)Preconditions.checkNotNullFromProvides((Object)instance.provideDataSetHealthCheckDbDao(accessDao));
    }
}

