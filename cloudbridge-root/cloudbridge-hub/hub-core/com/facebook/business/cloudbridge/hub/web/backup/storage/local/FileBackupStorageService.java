/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.automaticbackup.BackupStorageProvider
 *  kotlin.Metadata
 *  kotlin._Assertions
 *  kotlin.io.FilesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.web.backup.storage.local;

import com.facebook.business.cloudbridge.commons.automaticbackup.BackupStorageProvider;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin._Assertions;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/storage/local/FileBackupStorageService;", "Lcom/facebook/business/cloudbridge/commons/automaticbackup/BackupStorageProvider;", "()V", "getObjectData", "Ljava/io/InputStream;", "key", "", "getObjectModifiedTime", "Ljava/time/LocalDateTime;", "objectExist", "", "save", "", "data", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nFileBackupStorageService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileBackupStorageService.kt\ncom/facebook/business/cloudbridge/hub/web/backup/storage/local/FileBackupStorageService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
public final class FileBackupStorageService
implements BackupStorageProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final String BACKUP_DIRECTORY_NAME = "/tmp/capig-backup";

    public void save(@NotNull String key, @NotNull String data2) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Intrinsics.checkNotNullParameter((Object)data2, (String)"data");
        new File(BACKUP_DIRECTORY_NAME).mkdir();
        boolean bl = new File(BACKUP_DIRECTORY_NAME).exists();
        if (_Assertions.ENABLED && !bl) {
            boolean bl2 = false;
            String string = "failed to access backup directory";
            throw new AssertionError((Object)string);
        }
        File file = new File(BACKUP_DIRECTORY_NAME, key);
        FilesKt.writeText$default((File)file, (String)data2, null, (int)2, null);
    }

    @NotNull
    public LocalDateTime getObjectModifiedTime(@NotNull String key) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        File file = new File(BACKUP_DIRECTORY_NAME, key);
        long date = file.lastModified();
        LocalDateTime localDateTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(date), ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"ofInstant(...)");
        return localDateTime;
    }

    public boolean objectExist(@NotNull String key) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        File file = new File(BACKUP_DIRECTORY_NAME, key);
        return file.exists();
    }

    @NotNull
    public InputStream getObjectData(@NotNull String key) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        return new FileInputStream(new File(BACKUP_DIRECTORY_NAME, key));
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/storage/local/FileBackupStorageService$Companion;", "", "()V", "BACKUP_DIRECTORY_NAME", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

