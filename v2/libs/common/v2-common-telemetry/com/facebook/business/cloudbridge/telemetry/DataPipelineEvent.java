/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.telemetry;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0003\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/DataPipelineEvent;", "", "timestamp", "", "eventName", "status", "tenantId", "dataPipelineId", "dataPipelineType", "message", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDataPipelineId", "()Ljava/lang/String;", "getDataPipelineType", "getEventName", "getMessage", "getStatus", "getTenantId", "getTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
public final class DataPipelineEvent {
    @NotNull
    private final String timestamp;
    @NotNull
    private final String eventName;
    @NotNull
    private final String status;
    @NotNull
    private final String tenantId;
    @NotNull
    private final String dataPipelineId;
    @NotNull
    private final String dataPipelineType;
    @NotNull
    private final String message;

    public DataPipelineEvent(@JsonProperty(value="timestamp") @NotNull String timestamp, @JsonProperty(value="event_name") @NotNull String eventName, @JsonProperty(value="status") @NotNull String status, @JsonProperty(value="tenant_id") @NotNull String tenantId, @JsonProperty(value="pipeline_id") @NotNull String dataPipelineId, @JsonProperty(value="pipeline_type") @NotNull String dataPipelineType, @JsonProperty(value="message") @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)timestamp, (String)"timestamp");
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)dataPipelineId, (String)"dataPipelineId");
        Intrinsics.checkNotNullParameter((Object)dataPipelineType, (String)"dataPipelineType");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.timestamp = timestamp;
        this.eventName = eventName;
        this.status = status;
        this.tenantId = tenantId;
        this.dataPipelineId = dataPipelineId;
        this.dataPipelineType = dataPipelineType;
        this.message = message;
    }

    public /* synthetic */ DataPipelineEvent(String string, String string2, String string3, String string4, String string5, String string6, String string7, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x40) != 0) {
            string7 = "";
        }
        this(string, string2, string3, string4, string5, string6, string7);
    }

    @NotNull
    public final String getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
    }

    @NotNull
    public final String getDataPipelineId() {
        return this.dataPipelineId;
    }

    @NotNull
    public final String getDataPipelineType() {
        return this.dataPipelineType;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String component1() {
        return this.timestamp;
    }

    @NotNull
    public final String component2() {
        return this.eventName;
    }

    @NotNull
    public final String component3() {
        return this.status;
    }

    @NotNull
    public final String component4() {
        return this.tenantId;
    }

    @NotNull
    public final String component5() {
        return this.dataPipelineId;
    }

    @NotNull
    public final String component6() {
        return this.dataPipelineType;
    }

    @NotNull
    public final String component7() {
        return this.message;
    }

    @NotNull
    public final DataPipelineEvent copy(@JsonProperty(value="timestamp") @NotNull String timestamp, @JsonProperty(value="event_name") @NotNull String eventName, @JsonProperty(value="status") @NotNull String status, @JsonProperty(value="tenant_id") @NotNull String tenantId, @JsonProperty(value="pipeline_id") @NotNull String dataPipelineId, @JsonProperty(value="pipeline_type") @NotNull String dataPipelineType, @JsonProperty(value="message") @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)timestamp, (String)"timestamp");
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)dataPipelineId, (String)"dataPipelineId");
        Intrinsics.checkNotNullParameter((Object)dataPipelineType, (String)"dataPipelineType");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new DataPipelineEvent(timestamp, eventName, status, tenantId, dataPipelineId, dataPipelineType, message);
    }

    public static /* synthetic */ DataPipelineEvent copy$default(DataPipelineEvent dataPipelineEvent, String string, String string2, String string3, String string4, String string5, String string6, String string7, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataPipelineEvent.timestamp;
        }
        if ((n & 2) != 0) {
            string2 = dataPipelineEvent.eventName;
        }
        if ((n & 4) != 0) {
            string3 = dataPipelineEvent.status;
        }
        if ((n & 8) != 0) {
            string4 = dataPipelineEvent.tenantId;
        }
        if ((n & 0x10) != 0) {
            string5 = dataPipelineEvent.dataPipelineId;
        }
        if ((n & 0x20) != 0) {
            string6 = dataPipelineEvent.dataPipelineType;
        }
        if ((n & 0x40) != 0) {
            string7 = dataPipelineEvent.message;
        }
        return dataPipelineEvent.copy(string, string2, string3, string4, string5, string6, string7);
    }

    @NotNull
    public String toString() {
        return "DataPipelineEvent(timestamp=" + this.timestamp + ", eventName=" + this.eventName + ", status=" + this.status + ", tenantId=" + this.tenantId + ", dataPipelineId=" + this.dataPipelineId + ", dataPipelineType=" + this.dataPipelineType + ", message=" + this.message + ")";
    }

    public int hashCode() {
        int result = this.timestamp.hashCode();
        result = result * 31 + this.eventName.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + this.tenantId.hashCode();
        result = result * 31 + this.dataPipelineId.hashCode();
        result = result * 31 + this.dataPipelineType.hashCode();
        result = result * 31 + this.message.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataPipelineEvent)) {
            return false;
        }
        DataPipelineEvent dataPipelineEvent = (DataPipelineEvent)other;
        if (!Intrinsics.areEqual((Object)this.timestamp, (Object)dataPipelineEvent.timestamp)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventName, (Object)dataPipelineEvent.eventName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)dataPipelineEvent.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)dataPipelineEvent.tenantId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.dataPipelineId, (Object)dataPipelineEvent.dataPipelineId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.dataPipelineType, (Object)dataPipelineEvent.dataPipelineType)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.message, (Object)dataPipelineEvent.message);
    }
}

