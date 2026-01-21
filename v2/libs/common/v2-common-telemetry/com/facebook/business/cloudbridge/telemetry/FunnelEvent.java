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

import com.facebook.business.cloudbridge.telemetry.FunnelEventError;
import com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0018\b\u0003\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u0019\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u000bH\u00c6\u0003JY\u0010\u001d\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\u0018\b\u0003\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u000bH\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR!\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/FunnelEvent;", "", "eventName", "", "sessionId", "accountId", "error", "Lcom/facebook/business/cloudbridge/telemetry/FunnelEventError;", "pipelineData", "Lcom/facebook/business/cloudbridge/telemetry/FunnelEventPipelineData;", "additionalData", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/telemetry/FunnelEventError;Lcom/facebook/business/cloudbridge/telemetry/FunnelEventPipelineData;Ljava/util/Map;)V", "getAccountId", "()Ljava/lang/String;", "getAdditionalData", "()Ljava/util/Map;", "getError", "()Lcom/facebook/business/cloudbridge/telemetry/FunnelEventError;", "getEventName", "getPipelineData", "()Lcom/facebook/business/cloudbridge/telemetry/FunnelEventPipelineData;", "getSessionId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
public final class FunnelEvent {
    @NotNull
    private final String eventName;
    @NotNull
    private final String sessionId;
    @NotNull
    private final String accountId;
    @Nullable
    private final FunnelEventError error;
    @Nullable
    private final FunnelEventPipelineData pipelineData;
    @Nullable
    private final Map<String, String> additionalData;

    public FunnelEvent(@JsonProperty(value="event_name") @NotNull String eventName, @JsonProperty(value="session_id") @NotNull String sessionId, @JsonProperty(value="account_id") @NotNull String accountId, @JsonProperty(value="error") @Nullable FunnelEventError error, @JsonProperty(value="pipeline_data") @Nullable FunnelEventPipelineData pipelineData, @JsonProperty(value="additional_data") @Nullable Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter((Object)sessionId, (String)"sessionId");
        Intrinsics.checkNotNullParameter((Object)accountId, (String)"accountId");
        this.eventName = eventName;
        this.sessionId = sessionId;
        this.accountId = accountId;
        this.error = error;
        this.pipelineData = pipelineData;
        this.additionalData = additionalData;
    }

    public /* synthetic */ FunnelEvent(String string, String string2, String string3, FunnelEventError funnelEventError, FunnelEventPipelineData funnelEventPipelineData, Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            funnelEventError = null;
        }
        if ((n & 0x10) != 0) {
            funnelEventPipelineData = null;
        }
        if ((n & 0x20) != 0) {
            map = null;
        }
        this(string, string2, string3, funnelEventError, funnelEventPipelineData, map);
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final String getAccountId() {
        return this.accountId;
    }

    @Nullable
    public final FunnelEventError getError() {
        return this.error;
    }

    @Nullable
    public final FunnelEventPipelineData getPipelineData() {
        return this.pipelineData;
    }

    @Nullable
    public final Map<String, String> getAdditionalData() {
        return this.additionalData;
    }

    @NotNull
    public final String component1() {
        return this.eventName;
    }

    @NotNull
    public final String component2() {
        return this.sessionId;
    }

    @NotNull
    public final String component3() {
        return this.accountId;
    }

    @Nullable
    public final FunnelEventError component4() {
        return this.error;
    }

    @Nullable
    public final FunnelEventPipelineData component5() {
        return this.pipelineData;
    }

    @Nullable
    public final Map<String, String> component6() {
        return this.additionalData;
    }

    @NotNull
    public final FunnelEvent copy(@JsonProperty(value="event_name") @NotNull String eventName, @JsonProperty(value="session_id") @NotNull String sessionId, @JsonProperty(value="account_id") @NotNull String accountId, @JsonProperty(value="error") @Nullable FunnelEventError error, @JsonProperty(value="pipeline_data") @Nullable FunnelEventPipelineData pipelineData, @JsonProperty(value="additional_data") @Nullable Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter((Object)sessionId, (String)"sessionId");
        Intrinsics.checkNotNullParameter((Object)accountId, (String)"accountId");
        return new FunnelEvent(eventName, sessionId, accountId, error, pipelineData, additionalData);
    }

    public static /* synthetic */ FunnelEvent copy$default(FunnelEvent funnelEvent, String string, String string2, String string3, FunnelEventError funnelEventError, FunnelEventPipelineData funnelEventPipelineData, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            string = funnelEvent.eventName;
        }
        if ((n & 2) != 0) {
            string2 = funnelEvent.sessionId;
        }
        if ((n & 4) != 0) {
            string3 = funnelEvent.accountId;
        }
        if ((n & 8) != 0) {
            funnelEventError = funnelEvent.error;
        }
        if ((n & 0x10) != 0) {
            funnelEventPipelineData = funnelEvent.pipelineData;
        }
        if ((n & 0x20) != 0) {
            map = funnelEvent.additionalData;
        }
        return funnelEvent.copy(string, string2, string3, funnelEventError, funnelEventPipelineData, map);
    }

    @NotNull
    public String toString() {
        return "FunnelEvent(eventName=" + this.eventName + ", sessionId=" + this.sessionId + ", accountId=" + this.accountId + ", error=" + this.error + ", pipelineData=" + this.pipelineData + ", additionalData=" + this.additionalData + ")";
    }

    public int hashCode() {
        int result = this.eventName.hashCode();
        result = result * 31 + this.sessionId.hashCode();
        result = result * 31 + this.accountId.hashCode();
        result = result * 31 + (this.error == null ? 0 : this.error.hashCode());
        result = result * 31 + (this.pipelineData == null ? 0 : this.pipelineData.hashCode());
        result = result * 31 + (this.additionalData == null ? 0 : ((Object)this.additionalData).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FunnelEvent)) {
            return false;
        }
        FunnelEvent funnelEvent = (FunnelEvent)other;
        if (!Intrinsics.areEqual((Object)this.eventName, (Object)funnelEvent.eventName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sessionId, (Object)funnelEvent.sessionId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.accountId, (Object)funnelEvent.accountId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.error, (Object)funnelEvent.error)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pipelineData, (Object)funnelEvent.pipelineData)) {
            return false;
        }
        return Intrinsics.areEqual(this.additionalData, funnelEvent.additionalData);
    }
}

