/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.regions.Region
 *  software.amazon.awssdk.services.ecs.EcsClient
 *  software.amazon.awssdk.services.ecs.EcsClientBuilder
 */
package com.facebook.business.cloudbridge.jobs;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import com.facebook.business.cloudbridge.jobs.EcsAsyncJobTriggerServiceImpl;
import com.facebook.business.cloudbridge.jobs.K8sAsyncJobTriggerServiceImpl;
import com.facebook.business.cloudbridge.jobs.NoopAsyncJobTriggerServiceImpl;
import dagger.Module;
import dagger.Provides;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.ecs.EcsClient;
import software.amazon.awssdk.services.ecs.EcsClientBuilder;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J:\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\nH\u0007\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/jobs/AsyncJobTriggerServiceModule;", "", "()V", "provideAWSEcsClient", "Lsoftware/amazon/awssdk/services/ecs/EcsClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "provideAsyncJobTriggerService", "Lcom/facebook/business/cloudbridge/jobs/AsyncJobTriggerService;", "ecsAsyncJobTriggerServiceImpl", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/jobs/EcsAsyncJobTriggerServiceImpl;", "k8sAsyncJobTriggerServiceImpl", "Lcom/facebook/business/cloudbridge/jobs/K8sAsyncJobTriggerServiceImpl;", "noopAsyncJobTriggerServiceImpl", "Lcom/facebook/business/cloudbridge/jobs/NoopAsyncJobTriggerServiceImpl;", "signals.cloudbridge.v2.libs.cb-jobs.jar-java17"})
public final class AsyncJobTriggerServiceModule {
    @Provides
    @Singleton
    @NotNull
    public final AsyncJobTriggerService provideAsyncJobTriggerService(@NotNull ClusterMetadata clusterMetadata, @NotNull Provider<EcsAsyncJobTriggerServiceImpl> ecsAsyncJobTriggerServiceImpl, @NotNull Provider<K8sAsyncJobTriggerServiceImpl> k8sAsyncJobTriggerServiceImpl, @NotNull Provider<NoopAsyncJobTriggerServiceImpl> noopAsyncJobTriggerServiceImpl) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter(ecsAsyncJobTriggerServiceImpl, (String)"ecsAsyncJobTriggerServiceImpl");
        Intrinsics.checkNotNullParameter(k8sAsyncJobTriggerServiceImpl, (String)"k8sAsyncJobTriggerServiceImpl");
        Intrinsics.checkNotNullParameter(noopAsyncJobTriggerServiceImpl, (String)"noopAsyncJobTriggerServiceImpl");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 1 -> {
                Object v0 = ecsAsyncJobTriggerServiceImpl.get();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                yield (AsyncJobTriggerService)v0;
            }
            case 2 -> {
                Object v2 = k8sAsyncJobTriggerServiceImpl.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (AsyncJobTriggerService)v2;
            }
            case 3 -> {
                Object v3 = k8sAsyncJobTriggerServiceImpl.get();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                yield (AsyncJobTriggerService)v3;
            }
            case 4 -> {
                Object v4 = k8sAsyncJobTriggerServiceImpl.get();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"get(...)");
                yield (AsyncJobTriggerService)v4;
            }
            case 5 -> {
                Object v5 = k8sAsyncJobTriggerServiceImpl.get();
                Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"get(...)");
                yield (AsyncJobTriggerService)v5;
            }
            default -> {
                Object v6 = noopAsyncJobTriggerServiceImpl.get();
                Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"get(...)");
                yield (AsyncJobTriggerService)v6;
            }
        };
    }

    @Singleton
    @Provides
    @NotNull
    public final EcsClient provideAWSEcsClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((EcsClientBuilder)EcsClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (EcsClient)object;
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.AWS_APPRUNNER.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_EC2.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_EKS.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.GCP_GKE.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.SKAFFOLD.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

