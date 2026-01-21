/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/LcsServiceResourceTelemetryMetrics;", "", "metricsId", "", "metricsName", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getMetricsId", "()Ljava/lang/String;", "getMetricsName", "CPU", "MEMORY", "ACTIVE_INSTANCE", "NUM_REQUEST", "HTTP_SUCCESS", "HTTP_CLIENT_ERROR", "HTTP_SERVER_ERROR", "LATENCY", "CONCURRENCY", "signals.cloudbridge.v2.services.cb-telemetry-api.jar-java17"})
public final class LcsServiceResourceTelemetryMetrics
extends Enum<LcsServiceResourceTelemetryMetrics> {
    @NotNull
    private final String metricsId;
    @NotNull
    private final String metricsName;
    public static final /* enum */ LcsServiceResourceTelemetryMetrics CPU = new LcsServiceResourceTelemetryMetrics("cpu", "CPUUtilization");
    public static final /* enum */ LcsServiceResourceTelemetryMetrics MEMORY = new LcsServiceResourceTelemetryMetrics("memory", "MemoryUtilization");
    public static final /* enum */ LcsServiceResourceTelemetryMetrics ACTIVE_INSTANCE = new LcsServiceResourceTelemetryMetrics("activeInstance", "ActiveInstances");
    public static final /* enum */ LcsServiceResourceTelemetryMetrics NUM_REQUEST = new LcsServiceResourceTelemetryMetrics("numRequest", "Requests");
    public static final /* enum */ LcsServiceResourceTelemetryMetrics HTTP_SUCCESS = new LcsServiceResourceTelemetryMetrics("httpSuccess", "2xxStatusResponses");
    public static final /* enum */ LcsServiceResourceTelemetryMetrics HTTP_CLIENT_ERROR = new LcsServiceResourceTelemetryMetrics("httpClientError", "4xxStatusResponses");
    public static final /* enum */ LcsServiceResourceTelemetryMetrics HTTP_SERVER_ERROR = new LcsServiceResourceTelemetryMetrics("httpServerError", "5xxStatusResponses");
    public static final /* enum */ LcsServiceResourceTelemetryMetrics LATENCY = new LcsServiceResourceTelemetryMetrics("latency", "RequestLatency");
    public static final /* enum */ LcsServiceResourceTelemetryMetrics CONCURRENCY = new LcsServiceResourceTelemetryMetrics("concurrency", "Concurrency");
    private static final /* synthetic */ LcsServiceResourceTelemetryMetrics[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private LcsServiceResourceTelemetryMetrics(String metricsId, String metricsName) {
        this.metricsId = metricsId;
        this.metricsName = metricsName;
    }

    @NotNull
    public final String getMetricsId() {
        return this.metricsId;
    }

    @NotNull
    public final String getMetricsName() {
        return this.metricsName;
    }

    public static LcsServiceResourceTelemetryMetrics[] values() {
        return (LcsServiceResourceTelemetryMetrics[])$VALUES.clone();
    }

    public static LcsServiceResourceTelemetryMetrics valueOf(String value) {
        return Enum.valueOf(LcsServiceResourceTelemetryMetrics.class, value);
    }

    @NotNull
    public static EnumEntries<LcsServiceResourceTelemetryMetrics> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = lcsServiceResourceTelemetryMetricsArray = new LcsServiceResourceTelemetryMetrics[]{LcsServiceResourceTelemetryMetrics.CPU, LcsServiceResourceTelemetryMetrics.MEMORY, LcsServiceResourceTelemetryMetrics.ACTIVE_INSTANCE, LcsServiceResourceTelemetryMetrics.NUM_REQUEST, LcsServiceResourceTelemetryMetrics.HTTP_SUCCESS, LcsServiceResourceTelemetryMetrics.HTTP_CLIENT_ERROR, LcsServiceResourceTelemetryMetrics.HTTP_SERVER_ERROR, LcsServiceResourceTelemetryMetrics.LATENCY, LcsServiceResourceTelemetryMetrics.CONCURRENCY};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

