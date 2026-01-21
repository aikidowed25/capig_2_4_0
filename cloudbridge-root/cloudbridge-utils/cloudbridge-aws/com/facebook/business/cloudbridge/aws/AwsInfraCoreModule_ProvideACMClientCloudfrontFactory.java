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
 *  software.amazon.awssdk.services.acm.AcmClient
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
import software.amazon.awssdk.services.acm.AcmClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class AwsInfraCoreModule_ProvideACMClientCloudfrontFactory
implements Factory<AcmClient> {
    private final AwsInfraCoreModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<AcmClient> acmClientProvider;

    public AwsInfraCoreModule_ProvideACMClientCloudfrontFactory(AwsInfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AcmClient> acmClientProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.acmClientProvider = acmClientProvider;
    }

    public AcmClient get() {
        return AwsInfraCoreModule_ProvideACMClientCloudfrontFactory.provideACMClientCloudfront(this.module, (ClusterMetadata)this.clusterMetadataProvider.get(), (AcmClient)this.acmClientProvider.get());
    }

    public static AwsInfraCoreModule_ProvideACMClientCloudfrontFactory create(AwsInfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AcmClient> acmClientProvider) {
        return new AwsInfraCoreModule_ProvideACMClientCloudfrontFactory(module, clusterMetadataProvider, acmClientProvider);
    }

    public static AcmClient provideACMClientCloudfront(AwsInfraCoreModule instance, ClusterMetadata clusterMetadata, AcmClient acmClient) {
        return (AcmClient)Preconditions.checkNotNullFromProvides((Object)instance.provideACMClientCloudfront(clusterMetadata, acmClient));
    }
}

