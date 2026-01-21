/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.gcp;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.gcp.GCPCloudBuildMetricsProvider;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GCPCloudBuildMetricsProvider_Factory
implements Factory<GCPCloudBuildMetricsProvider> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public GCPCloudBuildMetricsProvider_Factory(Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.scopesProvider = scopesProvider;
    }

    public GCPCloudBuildMetricsProvider get() {
        return GCPCloudBuildMetricsProvider_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static GCPCloudBuildMetricsProvider_Factory create(Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new GCPCloudBuildMetricsProvider_Factory(clusterMetadataProvider, scopesProvider);
    }

    public static GCPCloudBuildMetricsProvider newInstance(ClusterMetadata clusterMetadata, CloudBridgeScopes scopes) {
        return new GCPCloudBuildMetricsProvider(clusterMetadata, scopes);
    }
}

