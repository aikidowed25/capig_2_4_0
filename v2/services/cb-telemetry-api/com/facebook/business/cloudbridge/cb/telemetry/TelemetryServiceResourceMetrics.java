/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\u0081\u0001\u0010)\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\u00032\b\b\u0003\u0010\u000b\u001a\u00020\u00032\b\b\u0003\u0010\f\u001a\u00020\u00032\b\b\u0003\u0010\r\u001a\u00020\u00032\b\b\u0003\u0010\u000e\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020.H\u00d6\u0001J\t\u0010/\u001a\u000200H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u00020\u00038\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011\u00a8\u00061"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/TelemetryServiceResourceMetrics;", "", "maxCpu", "", "maxMemory", "maxActiveInstances", "avgCpu", "avgMemory", "avgActiveInstances", "requestCount", "httpSuccessCount", "httpClientErrorCount", "httpServerErrorCount", "pNinetyLatencyCount", "concurrency", "(DDDDDDDDDDDD)V", "getAvgActiveInstances", "()D", "getAvgCpu", "getAvgMemory", "getConcurrency", "getHttpClientErrorCount", "getHttpServerErrorCount", "getHttpSuccessCount", "getMaxActiveInstances", "getMaxCpu", "getMaxMemory", "getPNinetyLatencyCount", "getRequestCount", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.services.cb-telemetry-api.jar-java17"})
public final class TelemetryServiceResourceMetrics {
    private final double maxCpu;
    private final double maxMemory;
    private final double maxActiveInstances;
    private final double avgCpu;
    private final double avgMemory;
    private final double avgActiveInstances;
    private final double requestCount;
    private final double httpSuccessCount;
    private final double httpClientErrorCount;
    private final double httpServerErrorCount;
    private final double pNinetyLatencyCount;
    private final double concurrency;

    public TelemetryServiceResourceMetrics(@JsonProperty(value="max_cpu_percent") double maxCpu, @JsonProperty(value="max_memory_percent") double maxMemory, @JsonProperty(value="max_active_instances_count") double maxActiveInstances, @JsonProperty(value="avg_cpu_percent") double avgCpu, @JsonProperty(value="avg_memory_percent") double avgMemory, @JsonProperty(value="avg_active_instances") double avgActiveInstances, @JsonProperty(value="request_count") double requestCount, @JsonProperty(value="http_success_count") double httpSuccessCount, @JsonProperty(value="http_client_error_count") double httpClientErrorCount, @JsonProperty(value="http_server_error_count") double httpServerErrorCount, @JsonProperty(value="pninety_latency_ms") double pNinetyLatencyCount, @JsonProperty(value="concurrency") double concurrency) {
        this.maxCpu = maxCpu;
        this.maxMemory = maxMemory;
        this.maxActiveInstances = maxActiveInstances;
        this.avgCpu = avgCpu;
        this.avgMemory = avgMemory;
        this.avgActiveInstances = avgActiveInstances;
        this.requestCount = requestCount;
        this.httpSuccessCount = httpSuccessCount;
        this.httpClientErrorCount = httpClientErrorCount;
        this.httpServerErrorCount = httpServerErrorCount;
        this.pNinetyLatencyCount = pNinetyLatencyCount;
        this.concurrency = concurrency;
    }

    public final double getMaxCpu() {
        return this.maxCpu;
    }

    public final double getMaxMemory() {
        return this.maxMemory;
    }

    public final double getMaxActiveInstances() {
        return this.maxActiveInstances;
    }

    public final double getAvgCpu() {
        return this.avgCpu;
    }

    public final double getAvgMemory() {
        return this.avgMemory;
    }

    public final double getAvgActiveInstances() {
        return this.avgActiveInstances;
    }

    public final double getRequestCount() {
        return this.requestCount;
    }

    public final double getHttpSuccessCount() {
        return this.httpSuccessCount;
    }

    public final double getHttpClientErrorCount() {
        return this.httpClientErrorCount;
    }

    public final double getHttpServerErrorCount() {
        return this.httpServerErrorCount;
    }

    @JsonProperty(value="pninety_latency_ms")
    public final double getPNinetyLatencyCount() {
        return this.pNinetyLatencyCount;
    }

    public final double getConcurrency() {
        return this.concurrency;
    }

    public final double component1() {
        return this.maxCpu;
    }

    public final double component2() {
        return this.maxMemory;
    }

    public final double component3() {
        return this.maxActiveInstances;
    }

    public final double component4() {
        return this.avgCpu;
    }

    public final double component5() {
        return this.avgMemory;
    }

    public final double component6() {
        return this.avgActiveInstances;
    }

    public final double component7() {
        return this.requestCount;
    }

    public final double component8() {
        return this.httpSuccessCount;
    }

    public final double component9() {
        return this.httpClientErrorCount;
    }

    public final double component10() {
        return this.httpServerErrorCount;
    }

    public final double component11() {
        return this.pNinetyLatencyCount;
    }

    public final double component12() {
        return this.concurrency;
    }

    @NotNull
    public final TelemetryServiceResourceMetrics copy(@JsonProperty(value="max_cpu_percent") double maxCpu, @JsonProperty(value="max_memory_percent") double maxMemory, @JsonProperty(value="max_active_instances_count") double maxActiveInstances, @JsonProperty(value="avg_cpu_percent") double avgCpu, @JsonProperty(value="avg_memory_percent") double avgMemory, @JsonProperty(value="avg_active_instances") double avgActiveInstances, @JsonProperty(value="request_count") double requestCount, @JsonProperty(value="http_success_count") double httpSuccessCount, @JsonProperty(value="http_client_error_count") double httpClientErrorCount, @JsonProperty(value="http_server_error_count") double httpServerErrorCount, @JsonProperty(value="pninety_latency_ms") double pNinetyLatencyCount, @JsonProperty(value="concurrency") double concurrency) {
        return new TelemetryServiceResourceMetrics(maxCpu, maxMemory, maxActiveInstances, avgCpu, avgMemory, avgActiveInstances, requestCount, httpSuccessCount, httpClientErrorCount, httpServerErrorCount, pNinetyLatencyCount, concurrency);
    }

    public static /* synthetic */ TelemetryServiceResourceMetrics copy$default(TelemetryServiceResourceMetrics telemetryServiceResourceMetrics, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, int n, Object object) {
        if ((n & 1) != 0) {
            d = telemetryServiceResourceMetrics.maxCpu;
        }
        if ((n & 2) != 0) {
            d2 = telemetryServiceResourceMetrics.maxMemory;
        }
        if ((n & 4) != 0) {
            d3 = telemetryServiceResourceMetrics.maxActiveInstances;
        }
        if ((n & 8) != 0) {
            d4 = telemetryServiceResourceMetrics.avgCpu;
        }
        if ((n & 0x10) != 0) {
            d5 = telemetryServiceResourceMetrics.avgMemory;
        }
        if ((n & 0x20) != 0) {
            d6 = telemetryServiceResourceMetrics.avgActiveInstances;
        }
        if ((n & 0x40) != 0) {
            d7 = telemetryServiceResourceMetrics.requestCount;
        }
        if ((n & 0x80) != 0) {
            d8 = telemetryServiceResourceMetrics.httpSuccessCount;
        }
        if ((n & 0x100) != 0) {
            d9 = telemetryServiceResourceMetrics.httpClientErrorCount;
        }
        if ((n & 0x200) != 0) {
            d10 = telemetryServiceResourceMetrics.httpServerErrorCount;
        }
        if ((n & 0x400) != 0) {
            d11 = telemetryServiceResourceMetrics.pNinetyLatencyCount;
        }
        if ((n & 0x800) != 0) {
            d12 = telemetryServiceResourceMetrics.concurrency;
        }
        return telemetryServiceResourceMetrics.copy(d, d2, d3, d4, d5, d6, d7, d8, d9, d10, d11, d12);
    }

    @NotNull
    public String toString() {
        return "TelemetryServiceResourceMetrics(maxCpu=" + this.maxCpu + ", maxMemory=" + this.maxMemory + ", maxActiveInstances=" + this.maxActiveInstances + ", avgCpu=" + this.avgCpu + ", avgMemory=" + this.avgMemory + ", avgActiveInstances=" + this.avgActiveInstances + ", requestCount=" + this.requestCount + ", httpSuccessCount=" + this.httpSuccessCount + ", httpClientErrorCount=" + this.httpClientErrorCount + ", httpServerErrorCount=" + this.httpServerErrorCount + ", pNinetyLatencyCount=" + this.pNinetyLatencyCount + ", concurrency=" + this.concurrency + ")";
    }

    public int hashCode() {
        int result = Double.hashCode(this.maxCpu);
        result = result * 31 + Double.hashCode(this.maxMemory);
        result = result * 31 + Double.hashCode(this.maxActiveInstances);
        result = result * 31 + Double.hashCode(this.avgCpu);
        result = result * 31 + Double.hashCode(this.avgMemory);
        result = result * 31 + Double.hashCode(this.avgActiveInstances);
        result = result * 31 + Double.hashCode(this.requestCount);
        result = result * 31 + Double.hashCode(this.httpSuccessCount);
        result = result * 31 + Double.hashCode(this.httpClientErrorCount);
        result = result * 31 + Double.hashCode(this.httpServerErrorCount);
        result = result * 31 + Double.hashCode(this.pNinetyLatencyCount);
        result = result * 31 + Double.hashCode(this.concurrency);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryServiceResourceMetrics)) {
            return false;
        }
        TelemetryServiceResourceMetrics telemetryServiceResourceMetrics = (TelemetryServiceResourceMetrics)other;
        if (Double.compare(this.maxCpu, telemetryServiceResourceMetrics.maxCpu) != 0) {
            return false;
        }
        if (Double.compare(this.maxMemory, telemetryServiceResourceMetrics.maxMemory) != 0) {
            return false;
        }
        if (Double.compare(this.maxActiveInstances, telemetryServiceResourceMetrics.maxActiveInstances) != 0) {
            return false;
        }
        if (Double.compare(this.avgCpu, telemetryServiceResourceMetrics.avgCpu) != 0) {
            return false;
        }
        if (Double.compare(this.avgMemory, telemetryServiceResourceMetrics.avgMemory) != 0) {
            return false;
        }
        if (Double.compare(this.avgActiveInstances, telemetryServiceResourceMetrics.avgActiveInstances) != 0) {
            return false;
        }
        if (Double.compare(this.requestCount, telemetryServiceResourceMetrics.requestCount) != 0) {
            return false;
        }
        if (Double.compare(this.httpSuccessCount, telemetryServiceResourceMetrics.httpSuccessCount) != 0) {
            return false;
        }
        if (Double.compare(this.httpClientErrorCount, telemetryServiceResourceMetrics.httpClientErrorCount) != 0) {
            return false;
        }
        if (Double.compare(this.httpServerErrorCount, telemetryServiceResourceMetrics.httpServerErrorCount) != 0) {
            return false;
        }
        if (Double.compare(this.pNinetyLatencyCount, telemetryServiceResourceMetrics.pNinetyLatencyCount) != 0) {
            return false;
        }
        return Double.compare(this.concurrency, telemetryServiceResourceMetrics.concurrency) == 0;
    }
}

