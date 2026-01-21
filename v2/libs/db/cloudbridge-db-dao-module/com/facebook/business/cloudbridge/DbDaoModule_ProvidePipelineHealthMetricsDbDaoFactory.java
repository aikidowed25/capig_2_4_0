/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.pipelinehealth.PipelineHealthMetricsDaoImpl
 *  com.facebook.business.cloudbridge.dao.pipelinehealth.PipelineHealthMetricsDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.pipelinehealth.PipelineHealthMetricsDaoImpl;
import com.facebook.business.cloudbridge.dao.pipelinehealth.PipelineHealthMetricsDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvidePipelineHealthMetricsDbDaoFactory
implements Factory<PipelineHealthMetricsDbDao> {
    private final DbDaoModule module;
    private final Provider<PipelineHealthMetricsDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvidePipelineHealthMetricsDbDaoFactory(DbDaoModule module, Provider<PipelineHealthMetricsDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public PipelineHealthMetricsDbDao get() {
        return DbDaoModule_ProvidePipelineHealthMetricsDbDaoFactory.providePipelineHealthMetricsDbDao(this.module, this.accessDaoProvider);
    }

    public static DbDaoModule_ProvidePipelineHealthMetricsDbDaoFactory create(DbDaoModule module, Provider<PipelineHealthMetricsDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvidePipelineHealthMetricsDbDaoFactory(module, accessDaoProvider);
    }

    public static PipelineHealthMetricsDbDao providePipelineHealthMetricsDbDao(DbDaoModule instance, Provider<PipelineHealthMetricsDaoImpl> accessDao) {
        return (PipelineHealthMetricsDbDao)Preconditions.checkNotNullFromProvides((Object)instance.providePipelineHealthMetricsDbDao(accessDao));
    }
}

