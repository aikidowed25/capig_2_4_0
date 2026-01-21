/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.pipelinehealth.PipelineHealthMetricsDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.pipeline.health;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.pipelinehealth.PipelineHealthMetricsDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.pipeline.health.PipelineHealthMetricsService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.time.Clock;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelineHealthMetricsService_Factory
implements Factory<PipelineHealthMetricsService> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<Clock> clockProvider;
    private final Provider<AHPConfigFeatures> featuresProvider;
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<PipelineHealthMetricsDbDao> pipelineHealthMetricsDbDaoProvider;

    public PipelineHealthMetricsService_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<Clock> clockProvider, Provider<AHPConfigFeatures> featuresProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<PipelineHealthMetricsDbDao> pipelineHealthMetricsDbDaoProvider) {
        this.scopesProvider = scopesProvider;
        this.clockProvider = clockProvider;
        this.featuresProvider = featuresProvider;
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.pipelineHealthMetricsDbDaoProvider = pipelineHealthMetricsDbDaoProvider;
    }

    public PipelineHealthMetricsService get() {
        return PipelineHealthMetricsService_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (Clock)this.clockProvider.get(), (AHPConfigFeatures)this.featuresProvider.get(), (MetricsAggregator)this.metricsAggregatorProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (PipelineDbDao)this.pipelineDbDaoProvider.get(), (PipelineHealthMetricsDbDao)this.pipelineHealthMetricsDbDaoProvider.get());
    }

    public static PipelineHealthMetricsService_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<Clock> clockProvider, Provider<AHPConfigFeatures> featuresProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<PipelineHealthMetricsDbDao> pipelineHealthMetricsDbDaoProvider) {
        return new PipelineHealthMetricsService_Factory(scopesProvider, clockProvider, featuresProvider, metricsAggregatorProvider, tenantDbDaoProvider, pipelineDbDaoProvider, pipelineHealthMetricsDbDaoProvider);
    }

    public static PipelineHealthMetricsService newInstance(CloudBridgeScopes scopes, Clock clock, AHPConfigFeatures features, MetricsAggregator metricsAggregator, TenantDbDao tenantDbDao, PipelineDbDao pipelineDbDao, PipelineHealthMetricsDbDao pipelineHealthMetricsDbDao) {
        return new PipelineHealthMetricsService(scopes, clock, features, metricsAggregator, tenantDbDao, pipelineDbDao, pipelineHealthMetricsDbDao);
    }
}

