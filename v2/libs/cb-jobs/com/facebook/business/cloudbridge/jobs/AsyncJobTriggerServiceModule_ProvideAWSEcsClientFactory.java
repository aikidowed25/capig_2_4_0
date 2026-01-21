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
 *  software.amazon.awssdk.services.ecs.EcsClient
 */
package com.facebook.business.cloudbridge.jobs;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerServiceModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.ecs.EcsClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AsyncJobTriggerServiceModule_ProvideAWSEcsClientFactory
implements Factory<EcsClient> {
    private final AsyncJobTriggerServiceModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AsyncJobTriggerServiceModule_ProvideAWSEcsClientFactory(AsyncJobTriggerServiceModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public EcsClient get() {
        return AsyncJobTriggerServiceModule_ProvideAWSEcsClientFactory.provideAWSEcsClient(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AsyncJobTriggerServiceModule_ProvideAWSEcsClientFactory create(AsyncJobTriggerServiceModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AsyncJobTriggerServiceModule_ProvideAWSEcsClientFactory(module, clusterMetadataProvider);
    }

    public static EcsClient provideAWSEcsClient(AsyncJobTriggerServiceModule instance, ClusterMetadata clusterMetadata) {
        return (EcsClient)Preconditions.checkNotNullFromProvides((Object)instance.provideAWSEcsClient(clusterMetadata));
    }
}

