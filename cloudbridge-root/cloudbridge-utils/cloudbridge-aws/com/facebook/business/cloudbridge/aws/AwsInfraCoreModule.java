/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Named
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.regions.Region
 *  software.amazon.awssdk.services.acm.AcmClient
 *  software.amazon.awssdk.services.acm.AcmClientBuilder
 *  software.amazon.awssdk.services.apprunner.AppRunnerClient
 *  software.amazon.awssdk.services.apprunner.AppRunnerClientBuilder
 *  software.amazon.awssdk.services.cloudfront.CloudFrontClient
 *  software.amazon.awssdk.services.cloudfront.CloudFrontClientBuilder
 *  software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient
 *  software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClientBuilder
 *  software.amazon.awssdk.services.elasticloadbalancingv2.ElasticLoadBalancingV2Client
 *  software.amazon.awssdk.services.elasticloadbalancingv2.ElasticLoadBalancingV2ClientBuilder
 *  software.amazon.awssdk.services.sts.StsClient
 *  software.amazon.awssdk.services.sts.StsClientBuilder
 */
package com.facebook.business.cloudbridge.aws;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.acm.AcmClient;
import software.amazon.awssdk.services.acm.AcmClientBuilder;
import software.amazon.awssdk.services.apprunner.AppRunnerClient;
import software.amazon.awssdk.services.apprunner.AppRunnerClientBuilder;
import software.amazon.awssdk.services.cloudfront.CloudFrontClient;
import software.amazon.awssdk.services.cloudfront.CloudFrontClientBuilder;
import software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient;
import software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClientBuilder;
import software.amazon.awssdk.services.elasticloadbalancingv2.ElasticLoadBalancingV2Client;
import software.amazon.awssdk.services.elasticloadbalancingv2.ElasticLoadBalancingV2ClientBuilder;
import software.amazon.awssdk.services.sts.StsClient;
import software.amazon.awssdk.services.sts.StsClientBuilder;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/aws/AwsInfraCoreModule;", "", "()V", "provideACMClient", "Lsoftware/amazon/awssdk/services/acm/AcmClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "provideACMClientCloudfront", "acmClient", "provideAWSAppRunner", "Lsoftware/amazon/awssdk/services/apprunner/AppRunnerClient;", "provideAWSCognitoClient", "Lsoftware/amazon/awssdk/services/cognitoidentityprovider/CognitoIdentityProviderClient;", "provideAWSSTSClient", "Lsoftware/amazon/awssdk/services/sts/StsClient;", "provideAmazonCloudfront", "Lsoftware/amazon/awssdk/services/cloudfront/CloudFrontClient;", "provideAmazonElasticLoadBalancing", "Lsoftware/amazon/awssdk/services/elasticloadbalancingv2/ElasticLoadBalancingV2Client;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-aws.jar-java17"})
public final class AwsInfraCoreModule {
    @Provides
    @Singleton
    @NotNull
    public final AcmClient provideACMClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((AcmClientBuilder)AcmClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (AcmClient)object;
    }

    @Provides
    @Named(value="cloudfront")
    @Singleton
    @NotNull
    public final AcmClient provideACMClientCloudfront(@NotNull ClusterMetadata clusterMetadata, @NotNull AcmClient acmClient) {
        AcmClient acmClient2;
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)acmClient, (String)"acmClient");
        if (Intrinsics.areEqual((Object)clusterMetadata.getClusterRegion(), (Object)"us-east-1")) {
            acmClient2 = acmClient;
        } else {
            Object object = ((AcmClientBuilder)AcmClient.builder().region(Region.US_EAST_1)).build();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
            acmClient2 = (AcmClient)object;
        }
        return acmClient2;
    }

    @Provides
    @Singleton
    @NotNull
    public final AppRunnerClient provideAWSAppRunner(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((AppRunnerClientBuilder)AppRunnerClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (AppRunnerClient)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final CloudFrontClient provideAmazonCloudfront(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((CloudFrontClientBuilder)CloudFrontClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (CloudFrontClient)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final ElasticLoadBalancingV2Client provideAmazonElasticLoadBalancing(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((ElasticLoadBalancingV2ClientBuilder)ElasticLoadBalancingV2Client.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (ElasticLoadBalancingV2Client)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final StsClient provideAWSSTSClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((StsClientBuilder)StsClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (StsClient)object;
    }

    @Singleton
    @Provides
    @NotNull
    public final CognitoIdentityProviderClient provideAWSCognitoClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((CognitoIdentityProviderClientBuilder)CognitoIdentityProviderClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (CognitoIdentityProviderClient)object;
    }
}

