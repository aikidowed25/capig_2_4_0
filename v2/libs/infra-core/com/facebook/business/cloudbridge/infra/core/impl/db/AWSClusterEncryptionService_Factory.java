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
import com.facebook.business.cloudbridge.infra.core.impl.db.AWSClusterEncryptionService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AWSClusterEncryptionService_Factory
implements Factory<AWSClusterEncryptionService> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AWSClusterEncryptionService_Factory(Provider<ClusterMetadata> clusterMetadataProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public AWSClusterEncryptionService get() {
        return AWSClusterEncryptionService_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AWSClusterEncryptionService_Factory create(Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AWSClusterEncryptionService_Factory(clusterMetadataProvider);
    }

    public static AWSClusterEncryptionService newInstance(ClusterMetadata clusterMetadata) {
        return new AWSClusterEncryptionService(clusterMetadata);
    }
}

