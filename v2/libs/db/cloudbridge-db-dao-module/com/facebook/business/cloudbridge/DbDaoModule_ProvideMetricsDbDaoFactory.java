/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.metrics.MetricsDaoImpl
 *  com.facebook.business.cloudbridge.dao.metrics.MetricsDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.metrics.MetricsDaoImpl;
import com.facebook.business.cloudbridge.dao.metrics.MetricsDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvideMetricsDbDaoFactory
implements Factory<MetricsDbDao> {
    private final DbDaoModule module;
    private final Provider<MetricsDaoImpl> metricsDbDaoProvider;

    public DbDaoModule_ProvideMetricsDbDaoFactory(DbDaoModule module, Provider<MetricsDaoImpl> metricsDbDaoProvider) {
        this.module = module;
        this.metricsDbDaoProvider = metricsDbDaoProvider;
    }

    public MetricsDbDao get() {
        return DbDaoModule_ProvideMetricsDbDaoFactory.provideMetricsDbDao(this.module, this.metricsDbDaoProvider);
    }

    public static DbDaoModule_ProvideMetricsDbDaoFactory create(DbDaoModule module, Provider<MetricsDaoImpl> metricsDbDaoProvider) {
        return new DbDaoModule_ProvideMetricsDbDaoFactory(module, metricsDbDaoProvider);
    }

    public static MetricsDbDao provideMetricsDbDao(DbDaoModule instance, Provider<MetricsDaoImpl> metricsDbDao) {
        return (MetricsDbDao)Preconditions.checkNotNullFromProvides((Object)instance.provideMetricsDbDao(metricsDbDao));
    }
}

