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
 *  software.amazon.awssdk.services.autoscaling.AutoScalingClient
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
import software.amazon.awssdk.services.autoscaling.AutoScalingClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AwsInfraModule_ProvideAutoScalingClientFactory
implements Factory<AutoScalingClient> {
    private final AwsInfraModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AwsInfraModule_ProvideAutoScalingClientFactory(AwsInfraModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public AutoScalingClient get() {
        return AwsInfraModule_ProvideAutoScalingClientFactory.provideAutoScalingClient(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AwsInfraModule_ProvideAutoScalingClientFactory create(AwsInfraModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AwsInfraModule_ProvideAutoScalingClientFactory(module, clusterMetadataProvider);
    }

    public static AutoScalingClient provideAutoScalingClient(AwsInfraModule instance, ClusterMetadata clusterMetadata) {
        return (AutoScalingClient)Preconditions.checkNotNullFromProvides((Object)instance.provideAutoScalingClient(clusterMetadata));
    }
}

