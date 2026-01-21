/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.datadestination.DataDestinationDbDaoImpl
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.datadestination.DataDestinationDbDaoImpl;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvideDataDestinationDbDaoFactory
implements Factory<DataDestinationDbDao> {
    private final DbDaoModule module;
    private final Provider<DataDestinationDbDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvideDataDestinationDbDaoFactory(DbDaoModule module, Provider<DataDestinationDbDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public DataDestinationDbDao get() {
        return DbDaoModule_ProvideDataDestinationDbDaoFactory.provideDataDestinationDbDao(this.module, this.accessDaoProvider);
    }

    public static DbDaoModule_ProvideDataDestinationDbDaoFactory create(DbDaoModule module, Provider<DataDestinationDbDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvideDataDestinationDbDaoFactory(module, accessDaoProvider);
    }

    public static DataDestinationDbDao provideDataDestinationDbDao(DbDaoModule instance, Provider<DataDestinationDbDaoImpl> accessDao) {
        return (DataDestinationDbDao)Preconditions.checkNotNullFromProvides((Object)instance.provideDataDestinationDbDao(accessDao));
    }
}

