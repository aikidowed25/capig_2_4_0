/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.CloudMetadataFetcher
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.collections.ArraysKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.CloudMetadataFetcher;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.core.impl.NoopMetadataFetcher;
import com.facebook.business.cloudbridge.infra.core.impl.aws.AWSMetadataFetcher;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/CloudInfraCoreModule;", "", "()V", "provideMetadataFetcher", "Lcom/facebook/business/cloudbridge/infra/core/CloudMetadataFetcher;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class CloudInfraCoreModule {
    @Provides
    @Singleton
    @NotNull
    public final CloudMetadataFetcher provideMetadataFetcher(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object[] objectArray = new ClusterType[]{ClusterType.AWS_EC2, ClusterType.AWS_EKS};
        return ArraysKt.contains((Object[])objectArray, (Object)clusterMetadata.getClusterType()) ? (CloudMetadataFetcher)new AWSMetadataFetcher() : (CloudMetadataFetcher)new NoopMetadataFetcher();
    }
}

