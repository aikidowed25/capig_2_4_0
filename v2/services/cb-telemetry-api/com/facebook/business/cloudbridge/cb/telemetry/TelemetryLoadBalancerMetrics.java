/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Ignore data class in the unit test coverage report")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0014\b\u0001\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0003\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0004H\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/TelemetryLoadBalancerMetrics;", "", "statusCodeQps", "", "", "", "(Ljava/util/Map;)V", "getStatusCodeQps", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-telemetry-api.jar-java17"})
public final class TelemetryLoadBalancerMetrics {
    @NotNull
    private final Map<String, Float> statusCodeQps;

    public TelemetryLoadBalancerMetrics(@JsonProperty(value="status_code_qps") @NotNull Map<String, Float> statusCodeQps) {
        Intrinsics.checkNotNullParameter(statusCodeQps, (String)"statusCodeQps");
        this.statusCodeQps = statusCodeQps;
    }

    @NotNull
    public final Map<String, Float> getStatusCodeQps() {
        return this.statusCodeQps;
    }

    @NotNull
    public final Map<String, Float> component1() {
        return this.statusCodeQps;
    }

    @NotNull
    public final TelemetryLoadBalancerMetrics copy(@JsonProperty(value="status_code_qps") @NotNull Map<String, Float> statusCodeQps) {
        Intrinsics.checkNotNullParameter(statusCodeQps, (String)"statusCodeQps");
        return new TelemetryLoadBalancerMetrics(statusCodeQps);
    }

    public static /* synthetic */ TelemetryLoadBalancerMetrics copy$default(TelemetryLoadBalancerMetrics telemetryLoadBalancerMetrics, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            map = telemetryLoadBalancerMetrics.statusCodeQps;
        }
        return telemetryLoadBalancerMetrics.copy(map);
    }

    @NotNull
    public String toString() {
        return "TelemetryLoadBalancerMetrics(statusCodeQps=" + this.statusCodeQps + ")";
    }

    public int hashCode() {
        return ((Object)this.statusCodeQps).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryLoadBalancerMetrics)) {
            return false;
        }
        TelemetryLoadBalancerMetrics telemetryLoadBalancerMetrics = (TelemetryLoadBalancerMetrics)other;
        return Intrinsics.areEqual(this.statusCodeQps, telemetryLoadBalancerMetrics.statusCodeQps);
    }
}

