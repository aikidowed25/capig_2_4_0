/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.backup;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/backup/BackupPrivateKeyStatusDTO;", "", "id", "", "key", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getKey", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class BackupPrivateKeyStatusDTO {
    @NotNull
    private String id;
    @NotNull
    private final String key;

    public BackupPrivateKeyStatusDTO(@NotNull String id, @NotNull String key) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        this.id = id;
        this.key = key;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final void setId(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.id = string;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.key;
    }

    @NotNull
    public final BackupPrivateKeyStatusDTO copy(@NotNull String id, @NotNull String key) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        return new BackupPrivateKeyStatusDTO(id, key);
    }

    public static /* synthetic */ BackupPrivateKeyStatusDTO copy$default(BackupPrivateKeyStatusDTO backupPrivateKeyStatusDTO, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = backupPrivateKeyStatusDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = backupPrivateKeyStatusDTO.key;
        }
        return backupPrivateKeyStatusDTO.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "BackupPrivateKeyStatusDTO(id=" + this.id + ", key=" + this.key + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.key.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupPrivateKeyStatusDTO)) {
            return false;
        }
        BackupPrivateKeyStatusDTO backupPrivateKeyStatusDTO = (BackupPrivateKeyStatusDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)backupPrivateKeyStatusDTO.id)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.key, (Object)backupPrivateKeyStatusDTO.key);
    }
}

