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
package com.facebook.business.cloudbridge.commons.activeTelemetry;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BG\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t\u0012\b\b\u0001\u0010\n\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0004H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0004H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0004H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0004H\u00c6\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u00c6\u0003J\u000e\u0010\u001b\u001a\u00028\u0000H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJV\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00042\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00042\u000e\b\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\b\b\u0003\u0010\n\u001a\u00028\u0000H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020\u0004H\u00d6\u0001R\u0013\u0010\n\u001a\u00028\u0000\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/commons/activeTelemetry/TelemetryMessage;", "T", "", "system", "", "systemVersion", "timestamp", "payloadVersion", "pixels", "", "payload", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Object;)V", "getPayload", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getPayloadVersion", "()Ljava/lang/String;", "getPixels", "()Ljava/util/List;", "getSystem", "getSystemVersion", "getTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Object;)Lcom/facebook/business/cloudbridge/commons/activeTelemetry/TelemetryMessage;", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
public final class TelemetryMessage<T> {
    @NotNull
    private final String system;
    @NotNull
    private final String systemVersion;
    @NotNull
    private final String timestamp;
    @NotNull
    private final String payloadVersion;
    @NotNull
    private final List<String> pixels;
    private final T payload;

    public TelemetryMessage(@JsonProperty(value="system") @NotNull String system, @JsonProperty(value="system_version") @NotNull String systemVersion, @JsonProperty(value="timestamp") @NotNull String timestamp, @JsonProperty(value="payload_version") @NotNull String payloadVersion, @JsonProperty(value="pixels") @NotNull List<String> pixels, @JsonProperty(value="payload") T payload) {
        Intrinsics.checkNotNullParameter((Object)system, (String)"system");
        Intrinsics.checkNotNullParameter((Object)systemVersion, (String)"systemVersion");
        Intrinsics.checkNotNullParameter((Object)timestamp, (String)"timestamp");
        Intrinsics.checkNotNullParameter((Object)payloadVersion, (String)"payloadVersion");
        Intrinsics.checkNotNullParameter(pixels, (String)"pixels");
        this.system = system;
        this.systemVersion = systemVersion;
        this.timestamp = timestamp;
        this.payloadVersion = payloadVersion;
        this.pixels = pixels;
        this.payload = payload;
    }

    @NotNull
    public final String getSystem() {
        return this.system;
    }

    @NotNull
    public final String getSystemVersion() {
        return this.systemVersion;
    }

    @NotNull
    public final String getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final String getPayloadVersion() {
        return this.payloadVersion;
    }

    @NotNull
    public final List<String> getPixels() {
        return this.pixels;
    }

    public final T getPayload() {
        return this.payload;
    }

    @NotNull
    public final String component1() {
        return this.system;
    }

    @NotNull
    public final String component2() {
        return this.systemVersion;
    }

    @NotNull
    public final String component3() {
        return this.timestamp;
    }

    @NotNull
    public final String component4() {
        return this.payloadVersion;
    }

    @NotNull
    public final List<String> component5() {
        return this.pixels;
    }

    public final T component6() {
        return this.payload;
    }

    @NotNull
    public final TelemetryMessage<T> copy(@JsonProperty(value="system") @NotNull String system, @JsonProperty(value="system_version") @NotNull String systemVersion, @JsonProperty(value="timestamp") @NotNull String timestamp, @JsonProperty(value="payload_version") @NotNull String payloadVersion, @JsonProperty(value="pixels") @NotNull List<String> pixels, @JsonProperty(value="payload") T payload) {
        Intrinsics.checkNotNullParameter((Object)system, (String)"system");
        Intrinsics.checkNotNullParameter((Object)systemVersion, (String)"systemVersion");
        Intrinsics.checkNotNullParameter((Object)timestamp, (String)"timestamp");
        Intrinsics.checkNotNullParameter((Object)payloadVersion, (String)"payloadVersion");
        Intrinsics.checkNotNullParameter(pixels, (String)"pixels");
        return new TelemetryMessage<T>(system, systemVersion, timestamp, payloadVersion, pixels, payload);
    }

    public static /* synthetic */ TelemetryMessage copy$default(TelemetryMessage telemetryMessage, String string, String string2, String string3, String string4, List list, Object object, int n, Object object2) {
        if ((n & 1) != 0) {
            string = telemetryMessage.system;
        }
        if ((n & 2) != 0) {
            string2 = telemetryMessage.systemVersion;
        }
        if ((n & 4) != 0) {
            string3 = telemetryMessage.timestamp;
        }
        if ((n & 8) != 0) {
            string4 = telemetryMessage.payloadVersion;
        }
        if ((n & 0x10) != 0) {
            list = telemetryMessage.pixels;
        }
        if ((n & 0x20) != 0) {
            object = telemetryMessage.payload;
        }
        return telemetryMessage.copy(string, string2, string3, string4, list, object);
    }

    @NotNull
    public String toString() {
        return "TelemetryMessage(system=" + this.system + ", systemVersion=" + this.systemVersion + ", timestamp=" + this.timestamp + ", payloadVersion=" + this.payloadVersion + ", pixels=" + this.pixels + ", payload=" + this.payload + ")";
    }

    public int hashCode() {
        int result = this.system.hashCode();
        result = result * 31 + this.systemVersion.hashCode();
        result = result * 31 + this.timestamp.hashCode();
        result = result * 31 + this.payloadVersion.hashCode();
        result = result * 31 + ((Object)this.pixels).hashCode();
        result = result * 31 + (this.payload == null ? 0 : this.payload.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryMessage)) {
            return false;
        }
        TelemetryMessage telemetryMessage = (TelemetryMessage)other;
        if (!Intrinsics.areEqual((Object)this.system, (Object)telemetryMessage.system)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.systemVersion, (Object)telemetryMessage.systemVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.timestamp, (Object)telemetryMessage.timestamp)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.payloadVersion, (Object)telemetryMessage.payloadVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.pixels, telemetryMessage.pixels)) {
            return false;
        }
        return Intrinsics.areEqual(this.payload, telemetryMessage.payload);
    }
}

