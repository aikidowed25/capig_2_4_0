/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.metrics;

import com.facebook.business.cloudbridge.hub.web.metrics.CloudbridgeMetricsTelemetryTransformer;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeMetricsTelemetryTransformer_Factory
implements Factory<CloudbridgeMetricsTelemetryTransformer> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public CloudbridgeMetricsTelemetryTransformer_Factory(Provider<ClusterMetadata> clusterMetadataProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CloudbridgeMetricsTelemetryTransformer get() {
        return CloudbridgeMetricsTelemetryTransformer_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static CloudbridgeMetricsTelemetryTransformer_Factory create(Provider<ClusterMetadata> clusterMetadataProvider) {
        return new CloudbridgeMetricsTelemetryTransformer_Factory(clusterMetadataProvider);
    }

    public static CloudbridgeMetricsTelemetryTransformer newInstance(ClusterMetadata clusterMetadata) {
        return new CloudbridgeMetricsTelemetryTransformer(clusterMetadata);
    }
}

