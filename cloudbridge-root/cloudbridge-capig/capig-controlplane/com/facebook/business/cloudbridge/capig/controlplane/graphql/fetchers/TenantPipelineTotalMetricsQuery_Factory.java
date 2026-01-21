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

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.TenantPipelineTotalMetricsQuery;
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
public final class TenantPipelineTotalMetricsQuery_Factory
implements Factory<TenantPipelineTotalMetricsQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;

    public TenantPipelineTotalMetricsQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<PipelineManager> pipelineManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
    }

    public TenantPipelineTotalMetricsQuery get() {
        return TenantPipelineTotalMetricsQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (MetricsAggregator)this.metricsAggregatorProvider.get(), (PipelineManager)this.pipelineManagerProvider.get());
    }

    public static TenantPipelineTotalMetricsQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<PipelineManager> pipelineManagerProvider) {
        return new TenantPipelineTotalMetricsQuery_Factory(scopesProvider, metricsAggregatorProvider, pipelineManagerProvider);
    }

    public static TenantPipelineTotalMetricsQuery newInstance(CloudBridgeScopes scopes, MetricsAggregator metricsAggregator, PipelineManager pipelineManager) {
        return new TenantPipelineTotalMetricsQuery(scopes, metricsAggregator, pipelineManager);
    }
}

