/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.automaticbackup.BackupStorageProvider
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.backup.storage;

import com.facebook.business.cloudbridge.commons.automaticbackup.BackupStorageProvider;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/storage/CloudbridgeBackupStorageProvider;", "", "getBackupStorageProvider", "Lcom/facebook/business/cloudbridge/commons/automaticbackup/BackupStorageProvider;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalStorageProvider", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface CloudbridgeBackupStorageProvider {
    @Nullable
    public Object getBackupStorageProvider(@NotNull Continuation<? super BackupStorageProvider> var1);

    @Nullable
    public Object getLocalStorageProvider(@NotNull Continuation<? super BackupStorageProvider> var1);
}

