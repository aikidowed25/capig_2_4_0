/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.databind.PropertyNamingStrategies$UpperSnakeCaseStrategy
 *  com.fasterxml.jackson.databind.annotation.JsonNaming
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonNaming(value=PropertyNamingStrategies.UpperSnakeCaseStrategy.class)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\fJD\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u00d6\u0003J\b\u0010\u001e\u001a\u00020\u0005H\u0017J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\u0005H\u00d6\u0001R\u0015\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/FileEventTaskState;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "runOnce", "", "taskId", "", "status", "startTime", "", "endTime", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "getEndTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRunOnce", "()Z", "getStartTime", "getStatus", "()Ljava/lang/String;", "getTaskId", "component1", "component2", "component3", "component4", "component5", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)Lcom/facebook/business/cloudbridge/storage/config/dataobjects/FileEventTaskState;", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.file-events-config.jar-java17"})
public final class FileEventTaskState
extends ConfigObject {
    private final boolean runOnce;
    @NotNull
    private final String taskId;
    @NotNull
    private final String status;
    @Nullable
    private final Long startTime;
    @Nullable
    private final Long endTime;

    public FileEventTaskState(boolean runOnce, @NotNull String taskId, @NotNull String status, @Nullable Long startTime, @Nullable Long endTime) {
        Intrinsics.checkNotNullParameter((Object)taskId, (String)"taskId");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        this.runOnce = runOnce;
        this.taskId = taskId;
        this.status = status;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public /* synthetic */ FileEventTaskState(boolean bl, String string, String string2, Long l, Long l2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            string = "";
        }
        if ((n & 4) != 0) {
            string2 = "NotStarted";
        }
        if ((n & 8) != 0) {
            l = null;
        }
        if ((n & 0x10) != 0) {
            l2 = null;
        }
        this(bl, string, string2, l, l2);
    }

    public final boolean getRunOnce() {
        return this.runOnce;
    }

    @NotNull
    public final String getTaskId() {
        return this.taskId;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final Long getStartTime() {
        return this.startTime;
    }

    @Nullable
    public final Long getEndTime() {
        return this.endTime;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "FILE_EVENT_TASK_STATE";
    }

    public final boolean component1() {
        return this.runOnce;
    }

    @NotNull
    public final String component2() {
        return this.taskId;
    }

    @NotNull
    public final String component3() {
        return this.status;
    }

    @Nullable
    public final Long component4() {
        return this.startTime;
    }

    @Nullable
    public final Long component5() {
        return this.endTime;
    }

    @NotNull
    public final FileEventTaskState copy(boolean runOnce, @NotNull String taskId, @NotNull String status, @Nullable Long startTime, @Nullable Long endTime) {
        Intrinsics.checkNotNullParameter((Object)taskId, (String)"taskId");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        return new FileEventTaskState(runOnce, taskId, status, startTime, endTime);
    }

    public static /* synthetic */ FileEventTaskState copy$default(FileEventTaskState fileEventTaskState, boolean bl, String string, String string2, Long l, Long l2, int n, Object object) {
        if ((n & 1) != 0) {
            bl = fileEventTaskState.runOnce;
        }
        if ((n & 2) != 0) {
            string = fileEventTaskState.taskId;
        }
        if ((n & 4) != 0) {
            string2 = fileEventTaskState.status;
        }
        if ((n & 8) != 0) {
            l = fileEventTaskState.startTime;
        }
        if ((n & 0x10) != 0) {
            l2 = fileEventTaskState.endTime;
        }
        return fileEventTaskState.copy(bl, string, string2, l, l2);
    }

    @NotNull
    public String toString() {
        return "FileEventTaskState(runOnce=" + this.runOnce + ", taskId=" + this.taskId + ", status=" + this.status + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.runOnce);
        result = result * 31 + this.taskId.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + (this.startTime == null ? 0 : ((Object)this.startTime).hashCode());
        result = result * 31 + (this.endTime == null ? 0 : ((Object)this.endTime).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileEventTaskState)) {
            return false;
        }
        FileEventTaskState fileEventTaskState = (FileEventTaskState)((Object)other);
        if (this.runOnce != fileEventTaskState.runOnce) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.taskId, (Object)fileEventTaskState.taskId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)fileEventTaskState.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.startTime, (Object)fileEventTaskState.startTime)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.endTime, (Object)fileEventTaskState.endTime);
    }

    public FileEventTaskState() {
        this(false, null, null, null, null, 31, null);
    }
}

