/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.customEventMapping.CustomEventMappingDaoImpl
 *  com.facebook.business.cloudbridge.dao.customEventMapping.CustomEventMappingDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.customEventMapping.CustomEventMappingDaoImpl;
import com.facebook.business.cloudbridge.dao.customEventMapping.CustomEventMappingDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvideCustomMappingDbDaoFactory
implements Factory<CustomEventMappingDbDao> {
    private final DbDaoModule module;
    private final Provider<CustomEventMappingDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvideCustomMappingDbDaoFactory(DbDaoModule module, Provider<CustomEventMappingDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public CustomEventMappingDbDao get() {
        return DbDaoModule_ProvideCustomMappingDbDaoFactory.provideCustomMappingDbDao(this.module, this.accessDaoProvider);
    }

    public static DbDaoModule_ProvideCustomMappingDbDaoFactory create(DbDaoModule module, Provider<CustomEventMappingDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvideCustomMappingDbDaoFactory(module, accessDaoProvider);
    }

    public static CustomEventMappingDbDao provideCustomMappingDbDao(DbDaoModule instance, Provider<CustomEventMappingDaoImpl> accessDao) {
        return (CustomEventMappingDbDao)Preconditions.checkNotNullFromProvides((Object)instance.provideCustomMappingDbDao(accessDao));
    }
}

