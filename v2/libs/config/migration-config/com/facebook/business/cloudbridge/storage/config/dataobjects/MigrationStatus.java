/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0003J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MigrationStatus;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "done", "", "configEntryCount", "", "(ZI)V", "getConfigEntryCount", "()I", "getDone", "()Z", "component1", "component2", "copy", "equals", "other", "", "getKey", "", "hashCode", "toString", "signals.cloudbridge.v2.libs.config.migration-config.jar-java17"})
public final class MigrationStatus
extends ConfigObject {
    private final boolean done;
    private final int configEntryCount;

    public MigrationStatus(@JsonProperty(value="DONE") boolean done, @JsonProperty(value="CONFIG_ENTRY_COUNT") int configEntryCount) {
        this.done = done;
        this.configEntryCount = configEntryCount;
    }

    public /* synthetic */ MigrationStatus(boolean bl, int n, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            bl = false;
        }
        if ((n2 & 2) != 0) {
            n = 0;
        }
        this(bl, n);
    }

    public final boolean getDone() {
        return this.done;
    }

    public final int getConfigEntryCount() {
        return this.configEntryCount;
    }

    @NotNull
    public String getKey() {
        return "MIGRATION_STATUS";
    }

    public final boolean component1() {
        return this.done;
    }

    public final int component2() {
        return this.configEntryCount;
    }

    @NotNull
    public final MigrationStatus copy(@JsonProperty(value="DONE") boolean done, @JsonProperty(value="CONFIG_ENTRY_COUNT") int configEntryCount) {
        return new MigrationStatus(done, configEntryCount);
    }

    public static /* synthetic */ MigrationStatus copy$default(MigrationStatus migrationStatus, boolean bl, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            bl = migrationStatus.done;
        }
        if ((n2 & 2) != 0) {
            n = migrationStatus.configEntryCount;
        }
        return migrationStatus.copy(bl, n);
    }

    @NotNull
    public String toString() {
        return "MigrationStatus(done=" + this.done + ", configEntryCount=" + this.configEntryCount + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.done);
        result = result * 31 + Integer.hashCode(this.configEntryCount);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MigrationStatus)) {
            return false;
        }
        MigrationStatus migrationStatus = (MigrationStatus)((Object)other);
        if (this.done != migrationStatus.done) {
            return false;
        }
        return this.configEntryCount == migrationStatus.configEntryCount;
    }

    public MigrationStatus() {
        this(false, 0, 3, null);
    }
}

