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
 *  software.amazon.awssdk.services.apprunner.AppRunnerAsyncClient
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
import software.amazon.awssdk.services.apprunner.AppRunnerAsyncClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AwsInfraModule_ProvideAppRunnerClientFactory
implements Factory<AppRunnerAsyncClient> {
    private final AwsInfraModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AwsInfraModule_ProvideAppRunnerClientFactory(AwsInfraModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public AppRunnerAsyncClient get() {
        return AwsInfraModule_ProvideAppRunnerClientFactory.provideAppRunnerClient(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AwsInfraModule_ProvideAppRunnerClientFactory create(AwsInfraModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AwsInfraModule_ProvideAppRunnerClientFactory(module, clusterMetadataProvider);
    }

    public static AppRunnerAsyncClient provideAppRunnerClient(AwsInfraModule instance, ClusterMetadata clusterMetadata) {
        return (AppRunnerAsyncClient)Preconditions.checkNotNullFromProvides((Object)instance.provideAppRunnerClient(clusterMetadata));
    }
}

