/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.backup;

import com.facebook.business.cloudbridge.hub.web.backup.RestoreResult;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/CloudbridgeBackupService;", "", "performBackup", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreBackup", "Lcom/facebook/business/cloudbridge/hub/web/backup/RestoreResult;", "backupData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface CloudbridgeBackupService {
    @Nullable
    public Object performBackup(@NotNull Continuation<? super String> var1);

    @Nullable
    public Object restoreBackup(@NotNull BackupData var1, @NotNull Continuation<? super RestoreResult> var2);
}

