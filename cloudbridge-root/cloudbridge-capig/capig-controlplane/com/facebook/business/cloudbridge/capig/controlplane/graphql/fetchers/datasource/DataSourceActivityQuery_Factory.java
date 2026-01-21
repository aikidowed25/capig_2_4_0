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
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datasource;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datasource.DataSourceActivityQuery;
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
public final class DataSourceActivityQuery_Factory
implements Factory<DataSourceActivityQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public DataSourceActivityQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.scopesProvider = scopesProvider;
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.flagsProvider = flagsProvider;
    }

    public DataSourceActivityQuery get() {
        return DataSourceActivityQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (MetricsAggregator)this.metricsAggregatorProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static DataSourceActivityQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new DataSourceActivityQuery_Factory(scopesProvider, metricsAggregatorProvider, flagsProvider);
    }

    public static DataSourceActivityQuery newInstance(CloudBridgeScopes scopes, MetricsAggregator metricsAggregator, CloudbridgeFlags flags) {
        return new DataSourceActivityQuery(scopes, metricsAggregator, flags);
    }
}

