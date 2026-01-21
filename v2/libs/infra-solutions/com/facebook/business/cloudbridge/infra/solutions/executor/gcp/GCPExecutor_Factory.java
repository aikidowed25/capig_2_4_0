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
package com.facebook.business.cloudbridge.infra.solutions.executor.gcp;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.executor.gcp.GCPExecutor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GCPExecutor_Factory
implements Factory<GCPExecutor> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public GCPExecutor_Factory(Provider<ClusterMetadata> clusterMetadataProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public GCPExecutor get() {
        return GCPExecutor_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static GCPExecutor_Factory create(Provider<ClusterMetadata> clusterMetadataProvider) {
        return new GCPExecutor_Factory(clusterMetadataProvider);
    }

    public static GCPExecutor newInstance(ClusterMetadata clusterMetadata) {
        return new GCPExecutor(clusterMetadata);
    }
}

