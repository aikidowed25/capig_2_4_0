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
package com.facebook.business.cloudbridge.storage.config.dataobjects.migration;

import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;", "", "status", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;", "message", "", "internalFailureMessage", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;Ljava/lang/String;Ljava/lang/String;)V", "getInternalFailureMessage", "()Ljava/lang/String;", "getMessage", "getStatus", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class EntityMigrationResult {
    @NotNull
    private final EntityMigrationStatus status;
    @NotNull
    private final String message;
    @Nullable
    private final String internalFailureMessage;

    public EntityMigrationResult(@NotNull EntityMigrationStatus status, @NotNull String message, @Nullable String internalFailureMessage) {
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.status = status;
        this.message = message;
        this.internalFailureMessage = internalFailureMessage;
    }

    public /* synthetic */ EntityMigrationResult(EntityMigrationStatus entityMigrationStatus, String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = "";
        }
        if ((n & 4) != 0) {
            string2 = null;
        }
        this(entityMigrationStatus, string, string2);
    }

    @NotNull
    public final EntityMigrationStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getInternalFailureMessage() {
        return this.internalFailureMessage;
    }

    @NotNull
    public final EntityMigrationStatus component1() {
        return this.status;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @Nullable
    public final String component3() {
        return this.internalFailureMessage;
    }

    @NotNull
    public final EntityMigrationResult copy(@NotNull EntityMigrationStatus status, @NotNull String message, @Nullable String internalFailureMessage) {
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new EntityMigrationResult(status, message, internalFailureMessage);
    }

    public static /* synthetic */ EntityMigrationResult copy$default(EntityMigrationResult entityMigrationResult, EntityMigrationStatus entityMigrationStatus, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            entityMigrationStatus = entityMigrationResult.status;
        }
        if ((n & 2) != 0) {
            string = entityMigrationResult.message;
        }
        if ((n & 4) != 0) {
            string2 = entityMigrationResult.internalFailureMessage;
        }
        return entityMigrationResult.copy(entityMigrationStatus, string, string2);
    }

    @NotNull
    public String toString() {
        return "EntityMigrationResult(status=" + this.status + ", message=" + this.message + ", internalFailureMessage=" + this.internalFailureMessage + ")";
    }

    public int hashCode() {
        int result = this.status.hashCode();
        result = result * 31 + this.message.hashCode();
        result = result * 31 + (this.internalFailureMessage == null ? 0 : this.internalFailureMessage.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityMigrationResult)) {
            return false;
        }
        EntityMigrationResult entityMigrationResult = (EntityMigrationResult)other;
        if (this.status != entityMigrationResult.status) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)entityMigrationResult.message)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.internalFailureMessage, (Object)entityMigrationResult.internalFailureMessage);
    }
}

