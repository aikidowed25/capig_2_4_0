/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.AhpEventSourceAndDestinationCountProvider;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AhpEventSourceAndDestinationCountProvider_Factory
implements Factory<AhpEventSourceAndDestinationCountProvider> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;

    public AhpEventSourceAndDestinationCountProvider_Factory(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
    }

    public AhpEventSourceAndDestinationCountProvider get() {
        return AhpEventSourceAndDestinationCountProvider_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (PipelineDbDaoCacheWrapper)this.pipelineDbDaoProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get());
    }

    public static AhpEventSourceAndDestinationCountProvider_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        return new AhpEventSourceAndDestinationCountProvider_Factory(metricsAggregatorProvider, tenantDbDaoProvider, pipelineDbDaoProvider, ahpConfigFeaturesProvider);
    }

    public static AhpEventSourceAndDestinationCountProvider newInstance(MetricsAggregator metricsAggregator, TenantDbDao tenantDbDao, PipelineDbDaoCacheWrapper pipelineDbDao, AHPConfigFeatures ahpConfigFeatures) {
        return new AhpEventSourceAndDestinationCountProvider(metricsAggregator, tenantDbDao, pipelineDbDao, ahpConfigFeatures);
    }
}

