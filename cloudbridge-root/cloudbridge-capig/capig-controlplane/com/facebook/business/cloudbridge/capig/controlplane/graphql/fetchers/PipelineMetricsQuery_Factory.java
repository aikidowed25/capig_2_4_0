/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineMetricsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelineMetricsQuery_Factory
implements Factory<PipelineMetricsQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public PipelineMetricsQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.scopesProvider = scopesProvider;
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.flagsProvider = flagsProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public PipelineMetricsQuery get() {
        return PipelineMetricsQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (MetricsAggregator)this.metricsAggregatorProvider.get(), (PipelineManager)this.pipelineManagerProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static PipelineMetricsQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new PipelineMetricsQuery_Factory(scopesProvider, metricsAggregatorProvider, pipelineManagerProvider, flagsProvider, clusterMetadataProvider);
    }

    public static PipelineMetricsQuery newInstance(CloudBridgeScopes scopes, MetricsAggregator metricsAggregator, PipelineManager pipelineManager, CloudbridgeFlags flags, ClusterMetadata clusterMetadata) {
        return new PipelineMetricsQuery(scopes, metricsAggregator, pipelineManager, flags, clusterMetadata);
    }
}

