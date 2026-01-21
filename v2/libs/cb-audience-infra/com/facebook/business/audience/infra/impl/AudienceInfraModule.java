/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceAggregator
 *  com.facebook.business.audience.infra.AudienceDatabase
 *  com.facebook.business.audience.infra.AudienceFetcher
 *  com.facebook.business.audience.infra.AudienceStreamManager
 *  com.facebook.business.audience.infra.AudienceTableManager
 *  com.facebook.business.audience.infra.CloudResourcesInfo
 *  com.facebook.business.cloudbridge.Firehose
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.AudienceAggregator;
import com.facebook.business.audience.infra.AudienceDatabase;
import com.facebook.business.audience.infra.AudienceFetcher;
import com.facebook.business.audience.infra.AudienceStreamManager;
import com.facebook.business.audience.infra.AudienceTableManager;
import com.facebook.business.audience.infra.CloudResourcesInfo;
import com.facebook.business.audience.infra.impl.AWSAudienceDatabase;
import com.facebook.business.audience.infra.impl.AWSCloudResourcesInfo;
import com.facebook.business.audience.infra.impl.AudienceAggregatorImpl;
import com.facebook.business.audience.infra.impl.AudienceFetcherImpl;
import com.facebook.business.audience.infra.impl.AudienceStreamManagerImpl;
import com.facebook.business.audience.infra.impl.AudienceTableManagerImpl;
import com.facebook.business.audience.infra.impl.NoopAudienceDatabase;
import com.facebook.business.audience.infra.impl.NoopCloudResourcesInfo;
import com.facebook.business.cloudbridge.Firehose;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007\u00a8\u0006!"}, d2={"Lcom/facebook/business/audience/infra/impl/AudienceInfraModule;", "", "()V", "provideAudienceAggregator", "Lcom/facebook/business/audience/infra/AudienceAggregator;", "audienceAggregatorImpl", "Lcom/facebook/business/audience/infra/impl/AudienceAggregatorImpl;", "provideAudienceFetcher", "Lcom/facebook/business/audience/infra/AudienceFetcher;", "audienceFetcherImpl", "Lcom/facebook/business/audience/infra/impl/AudienceFetcherImpl;", "provideAudienceStreamManager", "Lcom/facebook/business/audience/infra/AudienceStreamManager;", "firehose", "Lcom/facebook/business/cloudbridge/Firehose;", "provideAudienceTableManager", "Lcom/facebook/business/audience/infra/AudienceTableManager;", "audienceTableManagerImpl", "Lcom/facebook/business/audience/infra/impl/AudienceTableManagerImpl;", "providesAudienceDatabase", "Lcom/facebook/business/audience/infra/AudienceDatabase;", "awsAudienceDatabase", "Lcom/facebook/business/audience/infra/impl/AWSAudienceDatabase;", "noopAudienceDatabase", "Lcom/facebook/business/audience/infra/impl/NoopAudienceDatabase;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "providesCloudResourcesInfo", "Lcom/facebook/business/audience/infra/CloudResourcesInfo;", "awsCloudResourcesInfo", "Lcom/facebook/business/audience/infra/impl/AWSCloudResourcesInfo;", "noopCloudResourcesInfo", "Lcom/facebook/business/audience/infra/impl/NoopCloudResourcesInfo;", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
public final class AudienceInfraModule {
    @Provides
    @Singleton
    @NotNull
    public final CloudResourcesInfo providesCloudResourcesInfo(@NotNull AWSCloudResourcesInfo awsCloudResourcesInfo, @NotNull NoopCloudResourcesInfo noopCloudResourcesInfo, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)awsCloudResourcesInfo, (String)"awsCloudResourcesInfo");
        Intrinsics.checkNotNullParameter((Object)noopCloudResourcesInfo, (String)"noopCloudResourcesInfo");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        return WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()] == 1 ? (CloudResourcesInfo)awsCloudResourcesInfo : (CloudResourcesInfo)noopCloudResourcesInfo;
    }

    @Provides
    @Singleton
    @NotNull
    public final AudienceDatabase providesAudienceDatabase(@NotNull AWSAudienceDatabase awsAudienceDatabase, @NotNull NoopAudienceDatabase noopAudienceDatabase, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)awsAudienceDatabase, (String)"awsAudienceDatabase");
        Intrinsics.checkNotNullParameter((Object)noopAudienceDatabase, (String)"noopAudienceDatabase");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        return WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()] == 1 ? (AudienceDatabase)awsAudienceDatabase : (AudienceDatabase)noopAudienceDatabase;
    }

    @Provides
    @Singleton
    @NotNull
    public final AudienceStreamManager provideAudienceStreamManager(@NotNull Firehose firehose) {
        Intrinsics.checkNotNullParameter((Object)firehose, (String)"firehose");
        return new AudienceStreamManagerImpl(firehose);
    }

    @Provides
    @Singleton
    @NotNull
    public final AudienceAggregator provideAudienceAggregator(@NotNull AudienceAggregatorImpl audienceAggregatorImpl) {
        Intrinsics.checkNotNullParameter((Object)audienceAggregatorImpl, (String)"audienceAggregatorImpl");
        return audienceAggregatorImpl;
    }

    @Provides
    @Singleton
    @NotNull
    public final AudienceFetcher provideAudienceFetcher(@NotNull AudienceFetcherImpl audienceFetcherImpl) {
        Intrinsics.checkNotNullParameter((Object)audienceFetcherImpl, (String)"audienceFetcherImpl");
        return audienceFetcherImpl;
    }

    @Provides
    @Singleton
    @NotNull
    public final AudienceTableManager provideAudienceTableManager(@NotNull AudienceTableManagerImpl audienceTableManagerImpl) {
        Intrinsics.checkNotNullParameter((Object)audienceTableManagerImpl, (String)"audienceTableManagerImpl");
        return audienceTableManagerImpl;
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.AWS_EKS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

