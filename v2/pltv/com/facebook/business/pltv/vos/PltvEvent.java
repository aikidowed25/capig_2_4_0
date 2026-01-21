/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.pltv.vos;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u007f\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010)\u001a\u00020*H\u00d6\u0001J\t\u0010+\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010\u00a8\u0006,"}, d2={"Lcom/facebook/business/pltv/vos/PltvEvent;", "", "eventTime", "", "eventId", "", "orderId", "eventName", "externalId", "sourceId", "dataSourceType", "tenantId", "requestId", "eventJson", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDataSourceType", "()Ljava/lang/String;", "getEventId", "getEventJson", "getEventName", "getEventTime", "()J", "getExternalId", "getOrderId", "getRequestId", "getSourceId", "getTenantId", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pltv.jar-java17"})
public final class PltvEvent {
    private final long eventTime;
    @Nullable
    private final String eventId;
    @Nullable
    private final String orderId;
    @Nullable
    private final String eventName;
    @Nullable
    private final String externalId;
    @Nullable
    private final String sourceId;
    @Nullable
    private final String dataSourceType;
    @Nullable
    private final String tenantId;
    @Nullable
    private final String requestId;
    @Nullable
    private final String eventJson;

    public PltvEvent(long eventTime, @Nullable String eventId, @Nullable String orderId, @Nullable String eventName, @Nullable String externalId, @Nullable String sourceId, @Nullable String dataSourceType, @Nullable String tenantId, @Nullable String requestId, @Nullable String eventJson) {
        this.eventTime = eventTime;
        this.eventId = eventId;
        this.orderId = orderId;
        this.eventName = eventName;
        this.externalId = externalId;
        this.sourceId = sourceId;
        this.dataSourceType = dataSourceType;
        this.tenantId = tenantId;
        this.requestId = requestId;
        this.eventJson = eventJson;
    }

    public final long getEventTime() {
        return this.eventTime;
    }

    @Nullable
    public final String getEventId() {
        return this.eventId;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    public final String getExternalId() {
        return this.externalId;
    }

    @Nullable
    public final String getSourceId() {
        return this.sourceId;
    }

    @Nullable
    public final String getDataSourceType() {
        return this.dataSourceType;
    }

    @Nullable
    public final String getTenantId() {
        return this.tenantId;
    }

    @Nullable
    public final String getRequestId() {
        return this.requestId;
    }

    @Nullable
    public final String getEventJson() {
        return this.eventJson;
    }

    public final long component1() {
        return this.eventTime;
    }

    @Nullable
    public final String component2() {
        return this.eventId;
    }

    @Nullable
    public final String component3() {
        return this.orderId;
    }

    @Nullable
    public final String component4() {
        return this.eventName;
    }

    @Nullable
    public final String component5() {
        return this.externalId;
    }

    @Nullable
    public final String component6() {
        return this.sourceId;
    }

    @Nullable
    public final String component7() {
        return this.dataSourceType;
    }

    @Nullable
    public final String component8() {
        return this.tenantId;
    }

    @Nullable
    public final String component9() {
        return this.requestId;
    }

    @Nullable
    public final String component10() {
        return this.eventJson;
    }

    @NotNull
    public final PltvEvent copy(long eventTime, @Nullable String eventId, @Nullable String orderId, @Nullable String eventName, @Nullable String externalId, @Nullable String sourceId, @Nullable String dataSourceType, @Nullable String tenantId, @Nullable String requestId, @Nullable String eventJson) {
        return new PltvEvent(eventTime, eventId, orderId, eventName, externalId, sourceId, dataSourceType, tenantId, requestId, eventJson);
    }

    public static /* synthetic */ PltvEvent copy$default(PltvEvent pltvEvent, long l, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, int n, Object object) {
        if ((n & 1) != 0) {
            l = pltvEvent.eventTime;
        }
        if ((n & 2) != 0) {
            string = pltvEvent.eventId;
        }
        if ((n & 4) != 0) {
            string2 = pltvEvent.orderId;
        }
        if ((n & 8) != 0) {
            string3 = pltvEvent.eventName;
        }
        if ((n & 0x10) != 0) {
            string4 = pltvEvent.externalId;
        }
        if ((n & 0x20) != 0) {
            string5 = pltvEvent.sourceId;
        }
        if ((n & 0x40) != 0) {
            string6 = pltvEvent.dataSourceType;
        }
        if ((n & 0x80) != 0) {
            string7 = pltvEvent.tenantId;
        }
        if ((n & 0x100) != 0) {
            string8 = pltvEvent.requestId;
        }
        if ((n & 0x200) != 0) {
            string9 = pltvEvent.eventJson;
        }
        return pltvEvent.copy(l, string, string2, string3, string4, string5, string6, string7, string8, string9);
    }

    @NotNull
    public String toString() {
        return "PltvEvent(eventTime=" + this.eventTime + ", eventId=" + this.eventId + ", orderId=" + this.orderId + ", eventName=" + this.eventName + ", externalId=" + this.externalId + ", sourceId=" + this.sourceId + ", dataSourceType=" + this.dataSourceType + ", tenantId=" + this.tenantId + ", requestId=" + this.requestId + ", eventJson=" + this.eventJson + ")";
    }

    public int hashCode() {
        int result = Long.hashCode(this.eventTime);
        result = result * 31 + (this.eventId == null ? 0 : this.eventId.hashCode());
        result = result * 31 + (this.orderId == null ? 0 : this.orderId.hashCode());
        result = result * 31 + (this.eventName == null ? 0 : this.eventName.hashCode());
        result = result * 31 + (this.externalId == null ? 0 : this.externalId.hashCode());
        result = result * 31 + (this.sourceId == null ? 0 : this.sourceId.hashCode());
        result = result * 31 + (this.dataSourceType == null ? 0 : this.dataSourceType.hashCode());
        result = result * 31 + (this.tenantId == null ? 0 : this.tenantId.hashCode());
        result = result * 31 + (this.requestId == null ? 0 : this.requestId.hashCode());
        result = result * 31 + (this.eventJson == null ? 0 : this.eventJson.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PltvEvent)) {
            return false;
        }
        PltvEvent pltvEvent = (PltvEvent)other;
        if (this.eventTime != pltvEvent.eventTime) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventId, (Object)pltvEvent.eventId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.orderId, (Object)pltvEvent.orderId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventName, (Object)pltvEvent.eventName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.externalId, (Object)pltvEvent.externalId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sourceId, (Object)pltvEvent.sourceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.dataSourceType, (Object)pltvEvent.dataSourceType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)pltvEvent.tenantId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.requestId, (Object)pltvEvent.requestId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.eventJson, (Object)pltvEvent.eventJson);
    }
}

