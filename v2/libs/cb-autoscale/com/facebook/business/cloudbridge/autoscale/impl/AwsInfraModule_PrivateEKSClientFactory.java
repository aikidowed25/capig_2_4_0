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
 *  software.amazon.awssdk.services.eks.EksClient
 */
package com.facebook.business.cloudbridge.autoscale.impl;

import com.facebook.business.cloudbridge.autoscale.impl.AwsInfraModule;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.eks.EksClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AwsInfraModule_PrivateEKSClientFactory
implements Factory<EksClient> {
    private final AwsInfraModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AwsInfraModule_PrivateEKSClientFactory(AwsInfraModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public EksClient get() {
        return AwsInfraModule_PrivateEKSClientFactory.privateEKSClient(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AwsInfraModule_PrivateEKSClientFactory create(AwsInfraModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AwsInfraModule_PrivateEKSClientFactory(module, clusterMetadataProvider);
    }

    public static EksClient privateEKSClient(AwsInfraModule instance, ClusterMetadata clusterMetadata) {
        return (EksClient)Preconditions.checkNotNullFromProvides((Object)instance.privateEKSClient(clusterMetadata));
    }
}

