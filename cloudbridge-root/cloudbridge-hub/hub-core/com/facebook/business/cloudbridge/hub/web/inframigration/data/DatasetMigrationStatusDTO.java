/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.data;

import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\tH\u00c6\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/DatasetMigrationStatusDTO;", "", "id", "", "name", "status", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;", "message", "datasetAlreadyPresent", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;Ljava/lang/String;Z)V", "getDatasetAlreadyPresent", "()Z", "getId", "()Ljava/lang/String;", "getMessage", "getName", "getStatus", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DatasetMigrationStatusDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final EntityMigrationStatus status;
    @NotNull
    private final String message;
    private final boolean datasetAlreadyPresent;

    public DatasetMigrationStatusDTO(@NotNull String id, @NotNull String name, @NotNull EntityMigrationStatus status2, @NotNull String message, boolean datasetAlreadyPresent) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)status2, (String)"status");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.id = id;
        this.name = name;
        this.status = status2;
        this.message = message;
        this.datasetAlreadyPresent = datasetAlreadyPresent;
    }

    public /* synthetic */ DatasetMigrationStatusDTO(String string, String string2, EntityMigrationStatus entityMigrationStatus, String string3, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            string3 = "";
        }
        if ((n & 0x10) != 0) {
            bl = false;
        }
        this(string, string2, entityMigrationStatus, string3, bl);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final EntityMigrationStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final boolean getDatasetAlreadyPresent() {
        return this.datasetAlreadyPresent;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final EntityMigrationStatus component3() {
        return this.status;
    }

    @NotNull
    public final String component4() {
        return this.message;
    }

    public final boolean component5() {
        return this.datasetAlreadyPresent;
    }

    @NotNull
    public final DatasetMigrationStatusDTO copy(@NotNull String id, @NotNull String name, @NotNull EntityMigrationStatus status2, @NotNull String message, boolean datasetAlreadyPresent) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)status2, (String)"status");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new DatasetMigrationStatusDTO(id, name, status2, message, datasetAlreadyPresent);
    }

    public static /* synthetic */ DatasetMigrationStatusDTO copy$default(DatasetMigrationStatusDTO datasetMigrationStatusDTO, String string, String string2, EntityMigrationStatus entityMigrationStatus, String string3, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = datasetMigrationStatusDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = datasetMigrationStatusDTO.name;
        }
        if ((n & 4) != 0) {
            entityMigrationStatus = datasetMigrationStatusDTO.status;
        }
        if ((n & 8) != 0) {
            string3 = datasetMigrationStatusDTO.message;
        }
        if ((n & 0x10) != 0) {
            bl = datasetMigrationStatusDTO.datasetAlreadyPresent;
        }
        return datasetMigrationStatusDTO.copy(string, string2, entityMigrationStatus, string3, bl);
    }

    @NotNull
    public String toString() {
        return "DatasetMigrationStatusDTO(id=" + this.id + ", name=" + this.name + ", status=" + this.status + ", message=" + this.message + ", datasetAlreadyPresent=" + this.datasetAlreadyPresent + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.name.hashCode();
        result2 = result2 * 31 + this.status.hashCode();
        result2 = result2 * 31 + this.message.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.datasetAlreadyPresent);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatasetMigrationStatusDTO)) {
            return false;
        }
        DatasetMigrationStatusDTO datasetMigrationStatusDTO = (DatasetMigrationStatusDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)datasetMigrationStatusDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)datasetMigrationStatusDTO.name)) {
            return false;
        }
        if (this.status != datasetMigrationStatusDTO.status) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)datasetMigrationStatusDTO.message)) {
            return false;
        }
        return this.datasetAlreadyPresent == datasetMigrationStatusDTO.datasetAlreadyPresent;
    }
}

