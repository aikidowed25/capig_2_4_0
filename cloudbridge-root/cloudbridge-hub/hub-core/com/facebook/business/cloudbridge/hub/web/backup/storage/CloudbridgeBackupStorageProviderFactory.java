/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.GCPStorageService
 *  com.facebook.business.cloudbridge.S3Service
 *  com.facebook.business.cloudbridge.commons.automaticbackup.BackupStorageProvider
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.backup.storage;

import com.facebook.business.cloudbridge.GCPStorageService;
import com.facebook.business.cloudbridge.S3Service;
import com.facebook.business.cloudbridge.commons.automaticbackup.BackupStorageProvider;
import com.facebook.business.cloudbridge.hub.web.backup.storage.CloudbridgeBackupStorageProvider;
import com.facebook.business.cloudbridge.hub.web.backup.storage.local.FileBackupStorageService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u0004\u0018\u00010\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/storage/CloudbridgeBackupStorageProviderFactory;", "Lcom/facebook/business/cloudbridge/hub/web/backup/storage/CloudbridgeBackupStorageProvider;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "storageBucketName", "", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Ljava/lang/String;)V", "fileAutomaticBackupStorageProvider", "Lcom/facebook/business/cloudbridge/hub/web/backup/storage/local/FileBackupStorageService;", "getBackupStorageProvider", "Lcom/facebook/business/cloudbridge/commons/automaticbackup/BackupStorageProvider;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalStorageProvider", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudbridgeBackupStorageProviderFactory
implements CloudbridgeBackupStorageProvider {
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final String storageBucketName;
    @NotNull
    private final FileBackupStorageService fileAutomaticBackupStorageProvider;

    @Inject
    public CloudbridgeBackupStorageProviderFactory(@NotNull ClusterMetadata clusterMetadata, @Named(value="storage bucket name") @NotNull String storageBucketName) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)storageBucketName, (String)"storageBucketName");
        this.clusterMetadata = clusterMetadata;
        this.storageBucketName = storageBucketName;
        this.fileAutomaticBackupStorageProvider = new FileBackupStorageService();
    }

    @Override
    @Nullable
    public Object getBackupStorageProvider(@NotNull Continuation<? super BackupStorageProvider> $completion) {
        return switch (WhenMappings.$EnumSwitchMapping$0[this.clusterMetadata.getClusterType().ordinal()]) {
            case 1, 2, 3 -> (BackupStorageProvider)new S3Service(this.storageBucketName, this.clusterMetadata.getClusterType());
            case 4, 5 -> (BackupStorageProvider)new GCPStorageService(this.storageBucketName, null, 2, null);
            default -> null;
        };
    }

    @Override
    @Nullable
    public Object getLocalStorageProvider(@NotNull Continuation<? super BackupStorageProvider> $completion) {
        return this.fileAutomaticBackupStorageProvider;
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.AWS_EC2.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_EKS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_APPRUNNER.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.GCP_VM.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.GCP_GKE.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

