/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineTotalMetricsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelineTotalMetricsQuery_Factory
implements Factory<PipelineTotalMetricsQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;

    public PipelineTotalMetricsQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<PipelineManager> pipelineManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
    }

    public PipelineTotalMetricsQuery get() {
        return PipelineTotalMetricsQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (MetricsAggregator)this.metricsAggregatorProvider.get(), (PipelineManager)this.pipelineManagerProvider.get());
    }

    public static PipelineTotalMetricsQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<PipelineManager> pipelineManagerProvider) {
        return new PipelineTotalMetricsQuery_Factory(scopesProvider, metricsAggregatorProvider, pipelineManagerProvider);
    }

    public static PipelineTotalMetricsQuery newInstance(CloudBridgeScopes scopes, MetricsAggregator metricsAggregator, PipelineManager pipelineManager) {
        return new PipelineTotalMetricsQuery(scopes, metricsAggregator, pipelineManager);
    }
}

