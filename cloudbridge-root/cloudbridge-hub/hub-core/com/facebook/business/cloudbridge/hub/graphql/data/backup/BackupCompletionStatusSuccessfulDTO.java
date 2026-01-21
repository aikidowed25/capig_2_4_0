/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.backup;

import com.facebook.business.cloudbridge.hub.graphql.data.backup.BackupCompletionStatusDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/backup/BackupCompletionStatusSuccessfulDTO;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/backup/BackupCompletionStatusDTO;", "encryptedBackupData", "", "(Ljava/lang/String;)V", "getEncryptedBackupData", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class BackupCompletionStatusSuccessfulDTO
extends BackupCompletionStatusDTO {
    @NotNull
    private final String encryptedBackupData;

    public BackupCompletionStatusSuccessfulDTO(@NotNull String encryptedBackupData) {
        Intrinsics.checkNotNullParameter((Object)encryptedBackupData, (String)"encryptedBackupData");
        super(null);
        this.encryptedBackupData = encryptedBackupData;
    }

    public /* synthetic */ BackupCompletionStatusSuccessfulDTO(String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        this(string);
    }

    @NotNull
    public final String getEncryptedBackupData() {
        return this.encryptedBackupData;
    }

    @NotNull
    public final String component1() {
        return this.encryptedBackupData;
    }

    @NotNull
    public final BackupCompletionStatusSuccessfulDTO copy(@NotNull String encryptedBackupData) {
        Intrinsics.checkNotNullParameter((Object)encryptedBackupData, (String)"encryptedBackupData");
        return new BackupCompletionStatusSuccessfulDTO(encryptedBackupData);
    }

    public static /* synthetic */ BackupCompletionStatusSuccessfulDTO copy$default(BackupCompletionStatusSuccessfulDTO backupCompletionStatusSuccessfulDTO, String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = backupCompletionStatusSuccessfulDTO.encryptedBackupData;
        }
        return backupCompletionStatusSuccessfulDTO.copy(string);
    }

    @NotNull
    public String toString() {
        return "BackupCompletionStatusSuccessfulDTO(encryptedBackupData=" + this.encryptedBackupData + ")";
    }

    public int hashCode() {
        return this.encryptedBackupData.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupCompletionStatusSuccessfulDTO)) {
            return false;
        }
        BackupCompletionStatusSuccessfulDTO backupCompletionStatusSuccessfulDTO = (BackupCompletionStatusSuccessfulDTO)other;
        return Intrinsics.areEqual((Object)this.encryptedBackupData, (Object)backupCompletionStatusSuccessfulDTO.encryptedBackupData);
    }

    public BackupCompletionStatusSuccessfulDTO() {
        this(null, 1, null);
    }
}

