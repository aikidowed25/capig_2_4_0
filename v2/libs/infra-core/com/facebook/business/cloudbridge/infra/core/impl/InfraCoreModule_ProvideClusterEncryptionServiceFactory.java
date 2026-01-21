/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule;
import com.facebook.business.cloudbridge.infra.core.impl.db.AWSClusterEncryptionService;
import com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService;
import com.facebook.business.cloudbridge.infra.core.impl.db.GCPClusterEncryptionService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class InfraCoreModule_ProvideClusterEncryptionServiceFactory
implements Factory<ClusterEncryptionService> {
    private final InfraCoreModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<AWSClusterEncryptionService> awsClusterEncryptionServiceProvider;
    private final Provider<GCPClusterEncryptionService> gcpClusterEncryptionServiceProvider;

    public InfraCoreModule_ProvideClusterEncryptionServiceFactory(InfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AWSClusterEncryptionService> awsClusterEncryptionServiceProvider, Provider<GCPClusterEncryptionService> gcpClusterEncryptionServiceProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.awsClusterEncryptionServiceProvider = awsClusterEncryptionServiceProvider;
        this.gcpClusterEncryptionServiceProvider = gcpClusterEncryptionServiceProvider;
    }

    public ClusterEncryptionService get() {
        return InfraCoreModule_ProvideClusterEncryptionServiceFactory.provideClusterEncryptionService(this.module, (ClusterMetadata)this.clusterMetadataProvider.get(), this.awsClusterEncryptionServiceProvider, this.gcpClusterEncryptionServiceProvider);
    }

    public static InfraCoreModule_ProvideClusterEncryptionServiceFactory create(InfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AWSClusterEncryptionService> awsClusterEncryptionServiceProvider, Provider<GCPClusterEncryptionService> gcpClusterEncryptionServiceProvider) {
        return new InfraCoreModule_ProvideClusterEncryptionServiceFactory(module, clusterMetadataProvider, awsClusterEncryptionServiceProvider, gcpClusterEncryptionServiceProvider);
    }

    public static ClusterEncryptionService provideClusterEncryptionService(InfraCoreModule instance, ClusterMetadata clusterMetadata, Provider<AWSClusterEncryptionService> awsClusterEncryptionService, Provider<GCPClusterEncryptionService> gcpClusterEncryptionService) {
        return (ClusterEncryptionService)Preconditions.checkNotNullFromProvides((Object)instance.provideClusterEncryptionService(clusterMetadata, awsClusterEncryptionService, gcpClusterEncryptionService));
    }
}

