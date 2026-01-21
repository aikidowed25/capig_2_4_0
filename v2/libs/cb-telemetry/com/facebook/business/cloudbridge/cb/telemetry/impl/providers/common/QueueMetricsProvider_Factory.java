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
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.QueueMetricsProvider;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class QueueMetricsProvider_Factory
implements Factory<QueueMetricsProvider> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public QueueMetricsProvider_Factory(Provider<ClusterMetadata> clusterMetadataProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public QueueMetricsProvider get() {
        return QueueMetricsProvider_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static QueueMetricsProvider_Factory create(Provider<ClusterMetadata> clusterMetadataProvider) {
        return new QueueMetricsProvider_Factory(clusterMetadataProvider);
    }

    public static QueueMetricsProvider newInstance(ClusterMetadata clusterMetadata) {
        return new QueueMetricsProvider(clusterMetadata);
    }
}

