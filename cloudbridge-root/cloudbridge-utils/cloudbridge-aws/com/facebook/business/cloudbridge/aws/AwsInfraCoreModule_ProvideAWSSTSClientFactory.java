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
 *  software.amazon.awssdk.services.sts.StsClient
 */
package com.facebook.business.cloudbridge.aws;

import com.facebook.business.cloudbridge.aws.AwsInfraCoreModule;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.sts.StsClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AwsInfraCoreModule_ProvideAWSSTSClientFactory
implements Factory<StsClient> {
    private final AwsInfraCoreModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AwsInfraCoreModule_ProvideAWSSTSClientFactory(AwsInfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public StsClient get() {
        return AwsInfraCoreModule_ProvideAWSSTSClientFactory.provideAWSSTSClient(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AwsInfraCoreModule_ProvideAWSSTSClientFactory create(AwsInfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AwsInfraCoreModule_ProvideAWSSTSClientFactory(module, clusterMetadataProvider);
    }

    public static StsClient provideAWSSTSClient(AwsInfraCoreModule instance, ClusterMetadata clusterMetadata) {
        return (StsClient)Preconditions.checkNotNullFromProvides((Object)instance.provideAWSSTSClient(clusterMetadata));
    }
}

