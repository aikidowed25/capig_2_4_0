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
package com.facebook.business.cloudbridge.infra.core.impl.db;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.db.GCPClusterEncryptionService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GCPClusterEncryptionService_Factory
implements Factory<GCPClusterEncryptionService> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public GCPClusterEncryptionService_Factory(Provider<ClusterMetadata> clusterMetadataProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public GCPClusterEncryptionService get() {
        return GCPClusterEncryptionService_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static GCPClusterEncryptionService_Factory create(Provider<ClusterMetadata> clusterMetadataProvider) {
        return new GCPClusterEncryptionService_Factory(clusterMetadataProvider);
    }

    public static GCPClusterEncryptionService newInstance(ClusterMetadata clusterMetadata) {
        return new GCPClusterEncryptionService(clusterMetadata);
    }
}

