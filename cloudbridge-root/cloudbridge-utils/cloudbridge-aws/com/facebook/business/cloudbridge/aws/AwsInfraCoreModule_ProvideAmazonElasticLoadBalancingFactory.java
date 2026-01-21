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
 *  software.amazon.awssdk.services.elasticloadbalancingv2.ElasticLoadBalancingV2Client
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
import software.amazon.awssdk.services.elasticloadbalancingv2.ElasticLoadBalancingV2Client;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AwsInfraCoreModule_ProvideAmazonElasticLoadBalancingFactory
implements Factory<ElasticLoadBalancingV2Client> {
    private final AwsInfraCoreModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AwsInfraCoreModule_ProvideAmazonElasticLoadBalancingFactory(AwsInfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public ElasticLoadBalancingV2Client get() {
        return AwsInfraCoreModule_ProvideAmazonElasticLoadBalancingFactory.provideAmazonElasticLoadBalancing(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AwsInfraCoreModule_ProvideAmazonElasticLoadBalancingFactory create(AwsInfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AwsInfraCoreModule_ProvideAmazonElasticLoadBalancingFactory(module, clusterMetadataProvider);
    }

    public static ElasticLoadBalancingV2Client provideAmazonElasticLoadBalancing(AwsInfraCoreModule instance, ClusterMetadata clusterMetadata) {
        return (ElasticLoadBalancingV2Client)Preconditions.checkNotNullFromProvides((Object)instance.provideAmazonElasticLoadBalancing(clusterMetadata));
    }
}

