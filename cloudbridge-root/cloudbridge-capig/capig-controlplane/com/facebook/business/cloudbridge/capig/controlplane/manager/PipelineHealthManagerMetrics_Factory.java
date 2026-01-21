/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineHealthManagerMetrics;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PipelineHealthManagerMetrics_Factory
implements Factory<PipelineHealthManagerMetrics> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;

    public PipelineHealthManagerMetrics_Factory(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<PipelineManager> pipelineManagerProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
    }

    public PipelineHealthManagerMetrics get() {
        return PipelineHealthManagerMetrics_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get(), (PipelineManager)this.pipelineManagerProvider.get());
    }

    public static PipelineHealthManagerMetrics_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<PipelineManager> pipelineManagerProvider) {
        return new PipelineHealthManagerMetrics_Factory(metricsAggregatorProvider, pipelineManagerProvider);
    }

    public static PipelineHealthManagerMetrics newInstance(MetricsAggregator metricsAggregator, PipelineManager pipelineManager) {
        return new PipelineHealthManagerMetrics(metricsAggregator, pipelineManager);
    }
}

