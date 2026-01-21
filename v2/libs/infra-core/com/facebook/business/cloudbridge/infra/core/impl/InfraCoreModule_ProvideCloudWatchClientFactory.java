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
 *  software.amazon.awssdk.services.cloudwatch.CloudWatchClient
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.cloudwatch.CloudWatchClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class InfraCoreModule_ProvideCloudWatchClientFactory
implements Factory<CloudWatchClient> {
    private final InfraCoreModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public InfraCoreModule_ProvideCloudWatchClientFactory(InfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CloudWatchClient get() {
        return InfraCoreModule_ProvideCloudWatchClientFactory.provideCloudWatchClient(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static InfraCoreModule_ProvideCloudWatchClientFactory create(InfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new InfraCoreModule_ProvideCloudWatchClientFactory(module, clusterMetadataProvider);
    }

    public static CloudWatchClient provideCloudWatchClient(InfraCoreModule instance, ClusterMetadata clusterMetadata) {
        return (CloudWatchClient)Preconditions.checkNotNullFromProvides((Object)instance.provideCloudWatchClient(clusterMetadata));
    }
}

