/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.pipeline.PipelineAccessDaoImpl
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.pipeline.PipelineAccessDaoImpl;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvidePipelineDbDaoFactory
implements Factory<PipelineDbDao> {
    private final DbDaoModule module;
    private final Provider<PipelineAccessDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvidePipelineDbDaoFactory(DbDaoModule module, Provider<PipelineAccessDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public PipelineDbDao get() {
        return DbDaoModule_ProvidePipelineDbDaoFactory.providePipelineDbDao(this.module, this.accessDaoProvider);
    }

    public static DbDaoModule_ProvidePipelineDbDaoFactory create(DbDaoModule module, Provider<PipelineAccessDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvidePipelineDbDaoFactory(module, accessDaoProvider);
    }

    public static PipelineDbDao providePipelineDbDao(DbDaoModule instance, Provider<PipelineAccessDaoImpl> accessDao) {
        return (PipelineDbDao)Preconditions.checkNotNullFromProvides((Object)instance.providePipelineDbDao(accessDao));
    }
}

