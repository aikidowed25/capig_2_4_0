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
 *  software.amazon.awssdk.services.lambda.LambdaAsyncClient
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
import software.amazon.awssdk.services.lambda.LambdaAsyncClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AwsInfraModule_ProvideLambdaClientFactory
implements Factory<LambdaAsyncClient> {
    private final AwsInfraModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AwsInfraModule_ProvideLambdaClientFactory(AwsInfraModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public LambdaAsyncClient get() {
        return AwsInfraModule_ProvideLambdaClientFactory.provideLambdaClient(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AwsInfraModule_ProvideLambdaClientFactory create(AwsInfraModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AwsInfraModule_ProvideLambdaClientFactory(module, clusterMetadataProvider);
    }

    public static LambdaAsyncClient provideLambdaClient(AwsInfraModule instance, ClusterMetadata clusterMetadata) {
        return (LambdaAsyncClient)Preconditions.checkNotNullFromProvides((Object)instance.provideLambdaClient(clusterMetadata));
    }
}

