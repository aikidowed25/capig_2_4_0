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
package com.facebook.business.cloudbridge.cb.telemetry;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J>\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/TelemetryPodMetrics;", "", "podStatus", "", "containerRestartCount", "", "podAge", "", "podReadiness", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;)V", "getContainerRestartCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPodAge", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPodReadiness", "()Ljava/lang/String;", "getPodStatus", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;)Lcom/facebook/business/cloudbridge/cb/telemetry/TelemetryPodMetrics;", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.services.cb-telemetry-api.jar-java17"})
public final class TelemetryPodMetrics {
    @Nullable
    private final String podStatus;
    @Nullable
    private final Integer containerRestartCount;
    @Nullable
    private final Long podAge;
    @Nullable
    private final String podReadiness;

    public TelemetryPodMetrics(@JsonProperty(value="status") @Nullable String podStatus, @JsonProperty(value="restart_count") @Nullable Integer containerRestartCount, @JsonProperty(value="age_seconds") @Nullable Long podAge, @JsonProperty(value="readiness") @Nullable String podReadiness) {
        this.podStatus = podStatus;
        this.containerRestartCount = containerRestartCount;
        this.podAge = podAge;
        this.podReadiness = podReadiness;
    }

    @Nullable
    public final String getPodStatus() {
        return this.podStatus;
    }

    @Nullable
    public final Integer getContainerRestartCount() {
        return this.containerRestartCount;
    }

    @Nullable
    public final Long getPodAge() {
        return this.podAge;
    }

    @Nullable
    public final String getPodReadiness() {
        return this.podReadiness;
    }

    @Nullable
    public final String component1() {
        return this.podStatus;
    }

    @Nullable
    public final Integer component2() {
        return this.containerRestartCount;
    }

    @Nullable
    public final Long component3() {
        return this.podAge;
    }

    @Nullable
    public final String component4() {
        return this.podReadiness;
    }

    @NotNull
    public final TelemetryPodMetrics copy(@JsonProperty(value="status") @Nullable String podStatus, @JsonProperty(value="restart_count") @Nullable Integer containerRestartCount, @JsonProperty(value="age_seconds") @Nullable Long podAge, @JsonProperty(value="readiness") @Nullable String podReadiness) {
        return new TelemetryPodMetrics(podStatus, containerRestartCount, podAge, podReadiness);
    }

    public static /* synthetic */ TelemetryPodMetrics copy$default(TelemetryPodMetrics telemetryPodMetrics, String string, Integer n, Long l, String string2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = telemetryPodMetrics.podStatus;
        }
        if ((n2 & 2) != 0) {
            n = telemetryPodMetrics.containerRestartCount;
        }
        if ((n2 & 4) != 0) {
            l = telemetryPodMetrics.podAge;
        }
        if ((n2 & 8) != 0) {
            string2 = telemetryPodMetrics.podReadiness;
        }
        return telemetryPodMetrics.copy(string, n, l, string2);
    }

    @NotNull
    public String toString() {
        return "TelemetryPodMetrics(podStatus=" + this.podStatus + ", containerRestartCount=" + this.containerRestartCount + ", podAge=" + this.podAge + ", podReadiness=" + this.podReadiness + ")";
    }

    public int hashCode() {
        int result = this.podStatus == null ? 0 : this.podStatus.hashCode();
        result = result * 31 + (this.containerRestartCount == null ? 0 : ((Object)this.containerRestartCount).hashCode());
        result = result * 31 + (this.podAge == null ? 0 : ((Object)this.podAge).hashCode());
        result = result * 31 + (this.podReadiness == null ? 0 : this.podReadiness.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryPodMetrics)) {
            return false;
        }
        TelemetryPodMetrics telemetryPodMetrics = (TelemetryPodMetrics)other;
        if (!Intrinsics.areEqual((Object)this.podStatus, (Object)telemetryPodMetrics.podStatus)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.containerRestartCount, (Object)telemetryPodMetrics.containerRestartCount)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.podAge, (Object)telemetryPodMetrics.podAge)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.podReadiness, (Object)telemetryPodMetrics.podReadiness);
    }
}

