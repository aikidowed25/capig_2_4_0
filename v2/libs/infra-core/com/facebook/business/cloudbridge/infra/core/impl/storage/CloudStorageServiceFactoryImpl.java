/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService$CloudStorageProvider
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageServiceFactory
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl.storage;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.awss3.AmazonS3Service;
import com.facebook.business.cloudbridge.infra.core.impl.gcs.GoogleCloudStorageService;
import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService;
import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageServiceFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J*\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/storage/CloudStorageServiceFactoryImpl;", "Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageServiceFactory;", "clusterData", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "createCloudStorageService", "Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService;", "provider", "Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService$CloudStorageProvider;", "bucketName", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "credentials", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class CloudStorageServiceFactoryImpl
implements CloudStorageServiceFactory {
    @NotNull
    private final ClusterMetadata clusterData;

    public CloudStorageServiceFactoryImpl(@NotNull ClusterMetadata clusterData) {
        Intrinsics.checkNotNullParameter((Object)clusterData, (String)"clusterData");
        this.clusterData = clusterData;
    }

    @NotNull
    public CloudStorageService createCloudStorageService(@NotNull CloudStorageService.CloudStorageProvider provider, @NotNull String bucketName, @NotNull CloudBridgeScopes scopes, @Nullable String credentials) {
        Intrinsics.checkNotNullParameter((Object)provider, (String)"provider");
        Intrinsics.checkNotNullParameter((Object)bucketName, (String)"bucketName");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        return switch (WhenMappings.$EnumSwitchMapping$0[provider.ordinal()]) {
            case 1 -> new GoogleCloudStorageService(bucketName, scopes, credentials, null, 8, null);
            case 2 -> CloudStorageServiceFactoryImpl.createCloudStorageService$getServiceForCentralized(this, bucketName, scopes);
            default -> new AmazonS3Service(bucketName, scopes, credentials, null, 8, null);
        };
    }

    private static final CloudStorageService createCloudStorageService$getServiceForCentralized(CloudStorageServiceFactoryImpl this$0, String $bucketName, CloudBridgeScopes $scopes) {
        return this$0.clusterData.getClusterType().isAws() ? (CloudStorageService)new AmazonS3Service($bucketName, $scopes, null, null, 8, null) : (CloudStorageService)new GoogleCloudStorageService($bucketName, $scopes, null, null, 8, null);
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[CloudStorageService.CloudStorageProvider.values().length];
            try {
                nArray[CloudStorageService.CloudStorageProvider.GCS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[CloudStorageService.CloudStorageProvider.CENTRAILIZED.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

