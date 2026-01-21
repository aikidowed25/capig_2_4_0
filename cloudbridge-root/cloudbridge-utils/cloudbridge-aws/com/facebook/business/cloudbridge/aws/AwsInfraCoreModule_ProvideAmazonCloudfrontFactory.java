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
 *  software.amazon.awssdk.services.cloudfront.CloudFrontClient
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
import software.amazon.awssdk.services.cloudfront.CloudFrontClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AwsInfraCoreModule_ProvideAmazonCloudfrontFactory
implements Factory<CloudFrontClient> {
    private final AwsInfraCoreModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AwsInfraCoreModule_ProvideAmazonCloudfrontFactory(AwsInfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CloudFrontClient get() {
        return AwsInfraCoreModule_ProvideAmazonCloudfrontFactory.provideAmazonCloudfront(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AwsInfraCoreModule_ProvideAmazonCloudfrontFactory create(AwsInfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AwsInfraCoreModule_ProvideAmazonCloudfrontFactory(module, clusterMetadataProvider);
    }

    public static CloudFrontClient provideAmazonCloudfront(AwsInfraCoreModule instance, ClusterMetadata clusterMetadata) {
        return (CloudFrontClient)Preconditions.checkNotNullFromProvides((Object)instance.provideAmazonCloudfront(clusterMetadata));
    }
}

