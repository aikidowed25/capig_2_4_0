/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.activeTelemetry;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/activeTelemetry/EndpointMetric;", "", "totalHit", "", "errorHit", "(JJ)V", "getErrorHit", "()J", "setErrorHit", "(J)V", "getTotalHit", "setTotalHit", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class EndpointMetric {
    private long totalHit;
    private long errorHit;

    public EndpointMetric(@JsonProperty(value="total_hit") long totalHit, @JsonProperty(value="error_hit") long errorHit) {
        this.totalHit = totalHit;
        this.errorHit = errorHit;
    }

    public final long getTotalHit() {
        return this.totalHit;
    }

    public final void setTotalHit(long l) {
        this.totalHit = l;
    }

    public final long getErrorHit() {
        return this.errorHit;
    }

    public final void setErrorHit(long l) {
        this.errorHit = l;
    }

    public final long component1() {
        return this.totalHit;
    }

    public final long component2() {
        return this.errorHit;
    }

    @NotNull
    public final EndpointMetric copy(@JsonProperty(value="total_hit") long totalHit, @JsonProperty(value="error_hit") long errorHit) {
        return new EndpointMetric(totalHit, errorHit);
    }

    public static /* synthetic */ EndpointMetric copy$default(EndpointMetric endpointMetric, long l, long l2, int n, Object object) {
        if ((n & 1) != 0) {
            l = endpointMetric.totalHit;
        }
        if ((n & 2) != 0) {
            l2 = endpointMetric.errorHit;
        }
        return endpointMetric.copy(l, l2);
    }

    @NotNull
    public String toString() {
        return "EndpointMetric(totalHit=" + this.totalHit + ", errorHit=" + this.errorHit + ")";
    }

    public int hashCode() {
        int result2 = Long.hashCode(this.totalHit);
        result2 = result2 * 31 + Long.hashCode(this.errorHit);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EndpointMetric)) {
            return false;
        }
        EndpointMetric endpointMetric = (EndpointMetric)other;
        if (this.totalHit != endpointMetric.totalHit) {
            return false;
        }
        return this.errorHit == endpointMetric.errorHit;
    }
}

