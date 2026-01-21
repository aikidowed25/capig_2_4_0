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

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.ClusterInsightProvider;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ClusterInsightProvider_Factory
implements Factory<ClusterInsightProvider> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public ClusterInsightProvider_Factory(Provider<ClusterMetadata> clusterMetadataProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public ClusterInsightProvider get() {
        return ClusterInsightProvider_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static ClusterInsightProvider_Factory create(Provider<ClusterMetadata> clusterMetadataProvider) {
        return new ClusterInsightProvider_Factory(clusterMetadataProvider);
    }

    public static ClusterInsightProvider newInstance(ClusterMetadata clusterMetadata) {
        return new ClusterInsightProvider(clusterMetadata);
    }
}

