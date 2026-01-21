/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.backup.encryption;

import com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData;
import java.io.InputStream;
import java.security.Key;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u00a6@\u00a2\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u00a6@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u0012H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0013\u001a\u00020\u0014H\u00a6@\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionService;", "", "createEncryptionSecret", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decryptBackup", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;", "inputStream", "Ljava/io/InputStream;", "keyEncoded", "", "(Ljava/io/InputStream;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decryptBackupToByteArray", "encryptBackup", "", "backupData", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEncryptionKey", "Ljava/security/Key;", "isEncryptionSecretAvailable", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface BackupEncryptionService {
    @Nullable
    public Object encryptBackup(@NotNull BackupData var1, @NotNull Continuation<? super String> var2);

    @Nullable
    public Object decryptBackup(@NotNull InputStream var1, @NotNull byte[] var2, @NotNull Continuation<? super BackupData> var3);

    @Nullable
    public Object isEncryptionSecretAvailable(@NotNull Continuation<? super Boolean> var1);

    @Nullable
    public Object createEncryptionSecret(@NotNull Continuation<? super Unit> var1);

    @Nullable
    public Object getEncryptionKey(@NotNull Continuation<? super Key> var1);

    @Nullable
    public Object decryptBackupToByteArray(@NotNull InputStream var1, @NotNull byte[] var2, @NotNull Continuation<? super byte[]> var3);
}

