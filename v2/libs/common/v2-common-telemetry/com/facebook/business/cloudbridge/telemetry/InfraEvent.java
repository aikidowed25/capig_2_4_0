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
package com.facebook.business.cloudbridge.telemetry;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/InfraEvent;", "", "session", "", "event", "status", "message", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEvent", "()Ljava/lang/String;", "getMessage", "getSession", "getStatus", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
public final class InfraEvent {
    @NotNull
    private final String session;
    @NotNull
    private final String event;
    @NotNull
    private final String status;
    @NotNull
    private final String message;

    public InfraEvent(@JsonProperty(value="session") @NotNull String session, @JsonProperty(value="event") @NotNull String event, @JsonProperty(value="status") @NotNull String status, @JsonProperty(value="message") @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)session, (String)"session");
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.session = session;
        this.event = event;
        this.status = status;
        this.message = message;
    }

    @NotNull
    public final String getSession() {
        return this.session;
    }

    @NotNull
    public final String getEvent() {
        return this.event;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String component1() {
        return this.session;
    }

    @NotNull
    public final String component2() {
        return this.event;
    }

    @NotNull
    public final String component3() {
        return this.status;
    }

    @NotNull
    public final String component4() {
        return this.message;
    }

    @NotNull
    public final InfraEvent copy(@JsonProperty(value="session") @NotNull String session, @JsonProperty(value="event") @NotNull String event, @JsonProperty(value="status") @NotNull String status, @JsonProperty(value="message") @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)session, (String)"session");
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new InfraEvent(session, event, status, message);
    }

    public static /* synthetic */ InfraEvent copy$default(InfraEvent infraEvent, String string, String string2, String string3, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            string = infraEvent.session;
        }
        if ((n & 2) != 0) {
            string2 = infraEvent.event;
        }
        if ((n & 4) != 0) {
            string3 = infraEvent.status;
        }
        if ((n & 8) != 0) {
            string4 = infraEvent.message;
        }
        return infraEvent.copy(string, string2, string3, string4);
    }

    @NotNull
    public String toString() {
        return "InfraEvent(session=" + this.session + ", event=" + this.event + ", status=" + this.status + ", message=" + this.message + ")";
    }

    public int hashCode() {
        int result = this.session.hashCode();
        result = result * 31 + this.event.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + this.message.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InfraEvent)) {
            return false;
        }
        InfraEvent infraEvent = (InfraEvent)other;
        if (!Intrinsics.areEqual((Object)this.session, (Object)infraEvent.session)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.event, (Object)infraEvent.event)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)infraEvent.status)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.message, (Object)infraEvent.message);
    }
}

