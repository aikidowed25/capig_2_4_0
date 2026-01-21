/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageServiceFactory
 *  dagger.Module
 *  dagger.Provides
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.storage.CloudStorageServiceFactoryImpl;
import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageServiceFactory;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/CloudStorageModule;", "", "()V", "provideCloudStorageFactory", "Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageServiceFactory;", "clusterData", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class CloudStorageModule {
    @Provides
    @NotNull
    public final CloudStorageServiceFactory provideCloudStorageFactory(@NotNull ClusterMetadata clusterData) {
        Intrinsics.checkNotNullParameter((Object)clusterData, (String)"clusterData");
        return new CloudStorageServiceFactoryImpl(clusterData);
    }
}

