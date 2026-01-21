/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.automaticbackup.BackupStorageProvider
 *  com.google.cloud.Service
 *  com.google.cloud.storage.Blob$BlobSourceOption
 *  com.google.cloud.storage.BlobId
 *  com.google.cloud.storage.BlobInfo
 *  com.google.cloud.storage.Storage
 *  com.google.cloud.storage.Storage$BlobTargetOption
 *  com.google.cloud.storage.StorageOptions
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.GCPStorageService;
import com.facebook.business.cloudbridge.commons.automaticbackup.BackupStorageProvider;
import com.google.cloud.Service;
import com.google.cloud.storage.Blob;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0016R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/GCPStorageService;", "Lcom/facebook/business/cloudbridge/commons/automaticbackup/BackupStorageProvider;", "storageBucketName", "", "storageClient", "Lcom/google/cloud/storage/Storage;", "(Ljava/lang/String;Lcom/google/cloud/storage/Storage;)V", "gcpBucketName", "logger", "Lmu/KLogger;", "doesGCPBucketExist", "", "getObjectData", "Ljava/io/InputStream;", "key", "getObjectModifiedTime", "Ljava/time/LocalDateTime;", "getStorageClient", "objectExist", "save", "", "data", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-gcp.jar-java17"})
public final class GCPStorageService
implements BackupStorageProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private final Storage storageClient;
    @NotNull
    private final String gcpBucketName;
    @NotNull
    private final KLogger logger;
    @NotNull
    private static final Charset CHARSET = Charsets.UTF_8;

    public GCPStorageService(@NotNull String storageBucketName, @Nullable Storage storageClient) {
        Intrinsics.checkNotNullParameter((Object)storageBucketName, (String)"storageBucketName");
        this.storageClient = storageClient;
        this.gcpBucketName = storageBucketName;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    public /* synthetic */ GCPStorageService(String string, Storage storage, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            storage = null;
        }
        this(string, storage);
    }

    public void save(@NotNull String key, @NotNull String data) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        if (this.doesGCPBucketExist()) {
            Storage storage = this.storageClient;
            if (storage == null) {
                storage = this.getStorageClient();
            }
            Storage storageClient = storage;
            BlobInfo blobInfo = BlobInfo.newBuilder((String)this.gcpBucketName, (String)key).setContentType("text/plain").build();
            Intrinsics.checkNotNullExpressionValue((Object)blobInfo, (String)"build(...)");
            BlobInfo objectUpdate = blobInfo;
            byte[] byArray = data.getBytes(CHARSET);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            byte[] content = byArray;
            storageClient.create(objectUpdate, content, new Storage.BlobTargetOption[0]);
        }
    }

    @NotNull
    public LocalDateTime getObjectModifiedTime(@NotNull String key) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Storage storage = this.storageClient;
        if (storage == null) {
            storage = this.getStorageClient();
        }
        Storage storageClient = storage;
        BlobId blobId = BlobId.of((String)this.gcpBucketName, (String)key);
        Intrinsics.checkNotNullExpressionValue((Object)blobId, (String)"of(...)");
        BlobId objectId = blobId;
        LocalDateTime localDateTime = storageClient.get(objectId).asBlobInfo().getUpdateTimeOffsetDateTime().toLocalDateTime();
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"toLocalDateTime(...)");
        return localDateTime;
    }

    public boolean objectExist(@NotNull String key) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        if (this.doesGCPBucketExist()) {
            Storage storageClient;
            BlobId blobId = BlobId.of((String)this.gcpBucketName, (String)key);
            Intrinsics.checkNotNullExpressionValue((Object)blobId, (String)"of(...)");
            BlobId objectId = blobId;
            Storage storage = this.storageClient;
            if (storage == null) {
                storage = this.getStorageClient();
            }
            if ((storageClient = storage).get(objectId) != null) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public InputStream getObjectData(@NotNull String key) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Storage storage = this.storageClient;
        if (storage == null) {
            storage = this.getStorageClient();
        }
        Storage storageClient = storage;
        BlobId blobId = BlobId.of((String)this.gcpBucketName, (String)key);
        Intrinsics.checkNotNullExpressionValue((Object)blobId, (String)"of(...)");
        BlobId obJectId = blobId;
        ByteArrayInputStream dataStream = new ByteArrayInputStream(storageClient.get(obJectId).getContent(new Blob.BlobSourceOption[0]));
        return dataStream;
    }

    private final Storage getStorageClient() {
        Service service = StorageOptions.getDefaultInstance().getService();
        Intrinsics.checkNotNullExpressionValue((Object)service, (String)"getService(...)");
        return (Storage)service;
    }

    private final boolean doesGCPBucketExist() {
        return !Intrinsics.areEqual((Object)this.gcpBucketName, (Object)"capig-storage-bucket");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/GCPStorageService$Companion;", "", "()V", "CHARSET", "Ljava/nio/charset/Charset;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-gcp.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

