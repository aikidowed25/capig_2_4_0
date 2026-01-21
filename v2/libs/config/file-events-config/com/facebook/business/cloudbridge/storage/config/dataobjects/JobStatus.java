/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobStatus;", "", "taskId", "", "status", "endTime", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getEndTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getStatus", "()Ljava/lang/String;", "getTaskId", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobStatus;", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.file-events-config.jar-java17"})
public final class JobStatus {
    @NotNull
    private final String taskId;
    @NotNull
    private final String status;
    @Nullable
    private final Long endTime;

    public JobStatus(@NotNull String taskId, @NotNull String status, @Nullable Long endTime) {
        Intrinsics.checkNotNullParameter((Object)taskId, (String)"taskId");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        this.taskId = taskId;
        this.status = status;
        this.endTime = endTime;
    }

    public /* synthetic */ JobStatus(String string, String string2, Long l, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "NotStarted";
        }
        if ((n & 4) != 0) {
            l = null;
        }
        this(string, string2, l);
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
    public final Long getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final String component1() {
        return this.taskId;
    }

    @NotNull
    public final String component2() {
        return this.status;
    }

    @Nullable
    public final Long component3() {
        return this.endTime;
    }

    @NotNull
    public final JobStatus copy(@NotNull String taskId, @NotNull String status, @Nullable Long endTime) {
        Intrinsics.checkNotNullParameter((Object)taskId, (String)"taskId");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        return new JobStatus(taskId, status, endTime);
    }

    public static /* synthetic */ JobStatus copy$default(JobStatus jobStatus, String string, String string2, Long l, int n, Object object) {
        if ((n & 1) != 0) {
            string = jobStatus.taskId;
        }
        if ((n & 2) != 0) {
            string2 = jobStatus.status;
        }
        if ((n & 4) != 0) {
            l = jobStatus.endTime;
        }
        return jobStatus.copy(string, string2, l);
    }

    @NotNull
    public String toString() {
        return "JobStatus(taskId=" + this.taskId + ", status=" + this.status + ", endTime=" + this.endTime + ")";
    }

    public int hashCode() {
        int result = this.taskId.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + (this.endTime == null ? 0 : ((Object)this.endTime).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JobStatus)) {
            return false;
        }
        JobStatus jobStatus = (JobStatus)other;
        if (!Intrinsics.areEqual((Object)this.taskId, (Object)jobStatus.taskId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)jobStatus.status)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.endTime, (Object)jobStatus.endTime);
    }

    public JobStatus() {
        this(null, null, null, 7, null);
    }
}

