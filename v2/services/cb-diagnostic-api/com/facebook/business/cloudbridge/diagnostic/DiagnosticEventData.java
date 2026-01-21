/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.diagnostic;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0006H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticEventData;", "", "eventName", "", "code", "count", "", "epochSeconds", "(Ljava/lang/String;Ljava/lang/String;JJ)V", "getCode", "()Ljava/lang/String;", "getCount", "()J", "getEpochSeconds", "getEventName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-diagnostic-api.jar-java17"})
public final class DiagnosticEventData {
    @NotNull
    private final String eventName;
    @NotNull
    private final String code;
    private final long count;
    private final long epochSeconds;

    public DiagnosticEventData(@NotNull String eventName, @NotNull String code, long count, long epochSeconds) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        this.eventName = eventName;
        this.code = code;
        this.count = count;
        this.epochSeconds = epochSeconds;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    public final long getCount() {
        return this.count;
    }

    public final long getEpochSeconds() {
        return this.epochSeconds;
    }

    @NotNull
    public final String component1() {
        return this.eventName;
    }

    @NotNull
    public final String component2() {
        return this.code;
    }

    public final long component3() {
        return this.count;
    }

    public final long component4() {
        return this.epochSeconds;
    }

    @NotNull
    public final DiagnosticEventData copy(@NotNull String eventName, @NotNull String code, long count, long epochSeconds) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter((Object)code, (String)"code");
        return new DiagnosticEventData(eventName, code, count, epochSeconds);
    }

    public static /* synthetic */ DiagnosticEventData copy$default(DiagnosticEventData diagnosticEventData, String string, String string2, long l, long l2, int n, Object object) {
        if ((n & 1) != 0) {
            string = diagnosticEventData.eventName;
        }
        if ((n & 2) != 0) {
            string2 = diagnosticEventData.code;
        }
        if ((n & 4) != 0) {
            l = diagnosticEventData.count;
        }
        if ((n & 8) != 0) {
            l2 = diagnosticEventData.epochSeconds;
        }
        return diagnosticEventData.copy(string, string2, l, l2);
    }

    @NotNull
    public String toString() {
        return "DiagnosticEventData(eventName=" + this.eventName + ", code=" + this.code + ", count=" + this.count + ", epochSeconds=" + this.epochSeconds + ")";
    }

    public int hashCode() {
        int result = this.eventName.hashCode();
        result = result * 31 + this.code.hashCode();
        result = result * 31 + Long.hashCode(this.count);
        result = result * 31 + Long.hashCode(this.epochSeconds);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiagnosticEventData)) {
            return false;
        }
        DiagnosticEventData diagnosticEventData = (DiagnosticEventData)other;
        if (!Intrinsics.areEqual((Object)this.eventName, (Object)diagnosticEventData.eventName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.code, (Object)diagnosticEventData.code)) {
            return false;
        }
        if (this.count != diagnosticEventData.count) {
            return false;
        }
        return this.epochSeconds == diagnosticEventData.epochSeconds;
    }
}

