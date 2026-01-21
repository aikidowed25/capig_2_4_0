/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.DataDestinationActivityQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataDestinationActivityQuery_Factory
implements Factory<DataDestinationActivityQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public DataDestinationActivityQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.scopesProvider = scopesProvider;
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.flagsProvider = flagsProvider;
    }

    public DataDestinationActivityQuery get() {
        return DataDestinationActivityQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (MetricsAggregator)this.metricsAggregatorProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static DataDestinationActivityQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new DataDestinationActivityQuery_Factory(scopesProvider, metricsAggregatorProvider, flagsProvider);
    }

    public static DataDestinationActivityQuery newInstance(CloudBridgeScopes scopes, MetricsAggregator metricsAggregator, CloudbridgeFlags flags) {
        return new DataDestinationActivityQuery(scopes, metricsAggregator, flags);
    }
}

