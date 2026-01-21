/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.backup;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/RestoreResult;", "", "migrationId", "", "(Ljava/lang/String;)V", "getMigrationId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class RestoreResult {
    @NotNull
    private final String migrationId;

    public RestoreResult(@JsonProperty(value="migration_id") @NotNull String migrationId) {
        Intrinsics.checkNotNullParameter((Object)migrationId, (String)"migrationId");
        this.migrationId = migrationId;
    }

    @NotNull
    public final String getMigrationId() {
        return this.migrationId;
    }

    @NotNull
    public final String component1() {
        return this.migrationId;
    }

    @NotNull
    public final RestoreResult copy(@JsonProperty(value="migration_id") @NotNull String migrationId) {
        Intrinsics.checkNotNullParameter((Object)migrationId, (String)"migrationId");
        return new RestoreResult(migrationId);
    }

    public static /* synthetic */ RestoreResult copy$default(RestoreResult restoreResult, String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = restoreResult.migrationId;
        }
        return restoreResult.copy(string);
    }

    @NotNull
    public String toString() {
        return "RestoreResult(migrationId=" + this.migrationId + ")";
    }

    public int hashCode() {
        return this.migrationId.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestoreResult)) {
            return false;
        }
        RestoreResult restoreResult = (RestoreResult)other;
        return Intrinsics.areEqual((Object)this.migrationId, (Object)restoreResult.migrationId);
    }
}

