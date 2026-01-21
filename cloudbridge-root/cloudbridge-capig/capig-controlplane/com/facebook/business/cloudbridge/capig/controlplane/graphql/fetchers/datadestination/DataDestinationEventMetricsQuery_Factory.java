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
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.DataDestinationEventMetricsQuery;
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
public final class DataDestinationEventMetricsQuery_Factory
implements Factory<DataDestinationEventMetricsQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public DataDestinationEventMetricsQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.scopesProvider = scopesProvider;
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.flagsProvider = flagsProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public DataDestinationEventMetricsQuery get() {
        return DataDestinationEventMetricsQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (MetricsAggregator)this.metricsAggregatorProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static DataDestinationEventMetricsQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new DataDestinationEventMetricsQuery_Factory(scopesProvider, metricsAggregatorProvider, flagsProvider, clusterMetadataProvider);
    }

    public static DataDestinationEventMetricsQuery newInstance(CloudBridgeScopes scopes, MetricsAggregator metricsAggregator, CloudbridgeFlags flags, ClusterMetadata clusterMetadata) {
        return new DataDestinationEventMetricsQuery(scopes, metricsAggregator, flags, clusterMetadata);
    }
}

