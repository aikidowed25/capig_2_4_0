/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.regions.Region
 *  software.amazon.awssdk.services.apprunner.AppRunnerAsyncClient
 *  software.amazon.awssdk.services.apprunner.AppRunnerAsyncClientBuilder
 *  software.amazon.awssdk.services.autoscaling.AutoScalingClient
 *  software.amazon.awssdk.services.autoscaling.AutoScalingClientBuilder
 *  software.amazon.awssdk.services.eks.EksClient
 *  software.amazon.awssdk.services.eks.EksClientBuilder
 *  software.amazon.awssdk.services.lambda.LambdaAsyncClient
 *  software.amazon.awssdk.services.lambda.LambdaAsyncClientBuilder
 */
package com.facebook.business.cloudbridge.autoscale.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.apprunner.AppRunnerAsyncClient;
import software.amazon.awssdk.services.apprunner.AppRunnerAsyncClientBuilder;
import software.amazon.awssdk.services.autoscaling.AutoScalingClient;
import software.amazon.awssdk.services.autoscaling.AutoScalingClientBuilder;
import software.amazon.awssdk.services.eks.EksClient;
import software.amazon.awssdk.services.eks.EksClientBuilder;
import software.amazon.awssdk.services.lambda.LambdaAsyncClient;
import software.amazon.awssdk.services.lambda.LambdaAsyncClientBuilder;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/AwsInfraModule;", "", "()V", "privateEKSClient", "Lsoftware/amazon/awssdk/services/eks/EksClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "provideAppRunnerClient", "Lsoftware/amazon/awssdk/services/apprunner/AppRunnerAsyncClient;", "provideAutoScalingClient", "Lsoftware/amazon/awssdk/services/autoscaling/AutoScalingClient;", "provideLambdaClient", "Lsoftware/amazon/awssdk/services/lambda/LambdaAsyncClient;", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
public final class AwsInfraModule {
    @Provides
    @Singleton
    @NotNull
    public final EksClient privateEKSClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((EksClientBuilder)EksClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (EksClient)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final AutoScalingClient provideAutoScalingClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((AutoScalingClientBuilder)AutoScalingClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (AutoScalingClient)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final AppRunnerAsyncClient provideAppRunnerClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((AppRunnerAsyncClientBuilder)AppRunnerAsyncClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (AppRunnerAsyncClient)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final LambdaAsyncClient provideLambdaClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((LambdaAsyncClientBuilder)LambdaAsyncClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (LambdaAsyncClient)object;
    }
}

