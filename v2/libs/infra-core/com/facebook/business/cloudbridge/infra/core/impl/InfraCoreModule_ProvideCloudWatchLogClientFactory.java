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
 *  software.amazon.awssdk.services.cloudwatchlogs.CloudWatchLogsClient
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
import software.amazon.awssdk.services.cloudwatchlogs.CloudWatchLogsClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class InfraCoreModule_ProvideCloudWatchLogClientFactory
implements Factory<CloudWatchLogsClient> {
    private final InfraCoreModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public InfraCoreModule_ProvideCloudWatchLogClientFactory(InfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CloudWatchLogsClient get() {
        return InfraCoreModule_ProvideCloudWatchLogClientFactory.provideCloudWatchLogClient(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static InfraCoreModule_ProvideCloudWatchLogClientFactory create(InfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new InfraCoreModule_ProvideCloudWatchLogClientFactory(module, clusterMetadataProvider);
    }

    public static CloudWatchLogsClient provideCloudWatchLogClient(InfraCoreModule instance, ClusterMetadata clusterMetadata) {
        return (CloudWatchLogsClient)Preconditions.checkNotNullFromProvides((Object)instance.provideCloudWatchLogClient(clusterMetadata));
    }
}

