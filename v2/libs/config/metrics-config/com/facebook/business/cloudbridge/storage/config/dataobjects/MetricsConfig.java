/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0003\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\u0002\u0010\u0013J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\t\u0010(\u001a\u00020\u0005H\u00c6\u0003J\t\u0010)\u001a\u00020\u0005H\u00c6\u0003J\t\u0010*\u001a\u00020\u0012H\u00c6\u0003J\t\u0010+\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0010\u0010-\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0010\u0010.\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0010\u0010/\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0010\u00100\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0010\u00101\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0010\u00102\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u00a0\u0001\u00103\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\u000f\u001a\u00020\u00052\b\b\u0003\u0010\u0010\u001a\u00020\u00052\b\b\u0003\u0010\u0011\u001a\u00020\u0012H\u00c6\u0001\u00a2\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\u00032\b\u00106\u001a\u0004\u0018\u000107H\u00d6\u0003J\b\u00108\u001a\u00020\u0012H\u0017J\t\u00109\u001a\u00020\u0005H\u00d6\u0001J\t\u0010:\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001c\u0010\u0019R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b \u0010\u0019R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b!\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b$\u0010\u0019R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b%\u0010\u0019\u00a8\u0006;"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetricsConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "logEnabled", "", "slidingWindow", "", "successRateWarning", "", "successRateCritical", "cpuUsageWarning", "cpuUsageCritical", "memoryUsageWarning", "memoryUsageCritical", "eventLatencyWarning", "eventLatencyCritical", "metricsResolution", "alertManagerPort", "alertManagerDomain", "", "(ZILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;IILjava/lang/String;)V", "getAlertManagerDomain", "()Ljava/lang/String;", "getAlertManagerPort", "()I", "getCpuUsageCritical", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCpuUsageWarning", "getEventLatencyCritical", "getEventLatencyWarning", "getLogEnabled", "()Z", "getMemoryUsageCritical", "getMemoryUsageWarning", "getMetricsResolution", "getSlidingWindow", "getSuccessRateCritical", "getSuccessRateWarning", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ZILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;IILjava/lang/String;)Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetricsConfig;", "equals", "other", "", "getKey", "hashCode", "toString", "signals.cloudbridge.v2.libs.config.metrics-config.jar-java17"})
public final class MetricsConfig
extends ConfigObject {
    private final boolean logEnabled;
    private final int slidingWindow;
    @Nullable
    private final Double successRateWarning;
    @Nullable
    private final Double successRateCritical;
    @Nullable
    private final Double cpuUsageWarning;
    @Nullable
    private final Double cpuUsageCritical;
    @Nullable
    private final Double memoryUsageWarning;
    @Nullable
    private final Double memoryUsageCritical;
    @Nullable
    private final Double eventLatencyWarning;
    @Nullable
    private final Double eventLatencyCritical;
    private final int metricsResolution;
    private final int alertManagerPort;
    @NotNull
    private final String alertManagerDomain;

    public MetricsConfig(@JsonProperty(value="LOG_ENABLED") boolean logEnabled, @JsonProperty(value="SLIDING_WINDOW_SECONDS") int slidingWindow, @JsonProperty(value="SUCCESS_RATE_WARNING") @Nullable Double successRateWarning, @JsonProperty(value="SUCCESS_RATE_CRITICAL") @Nullable Double successRateCritical, @JsonProperty(value="CPU_USAGE_WARNING") @Nullable Double cpuUsageWarning, @JsonProperty(value="CPU_USAGE_CRITICAL") @Nullable Double cpuUsageCritical, @JsonProperty(value="MEMORY_USAGE_WARNING") @Nullable Double memoryUsageWarning, @JsonProperty(value="MEMORY_USAGE_CRITICAL") @Nullable Double memoryUsageCritical, @JsonProperty(value="EVENT_LATENCY_WARNING") @Nullable Double eventLatencyWarning, @JsonProperty(value="EVENT_LATENCY_CRITICAL") @Nullable Double eventLatencyCritical, @JsonProperty(value="METRICS_RESOLUTION_SECONDS") int metricsResolution, @JsonProperty(value="ALERT_MANAGER_PORT") int alertManagerPort, @JsonProperty(value="ALERT_MANAGER_DOMAIN") @NotNull String alertManagerDomain) {
        Intrinsics.checkNotNullParameter((Object)alertManagerDomain, (String)"alertManagerDomain");
        this.logEnabled = logEnabled;
        this.slidingWindow = slidingWindow;
        this.successRateWarning = successRateWarning;
        this.successRateCritical = successRateCritical;
        this.cpuUsageWarning = cpuUsageWarning;
        this.cpuUsageCritical = cpuUsageCritical;
        this.memoryUsageWarning = memoryUsageWarning;
        this.memoryUsageCritical = memoryUsageCritical;
        this.eventLatencyWarning = eventLatencyWarning;
        this.eventLatencyCritical = eventLatencyCritical;
        this.metricsResolution = metricsResolution;
        this.alertManagerPort = alertManagerPort;
        this.alertManagerDomain = alertManagerDomain;
    }

    public /* synthetic */ MetricsConfig(boolean bl, int n, Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, int n2, int n3, String string, int n4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n4 & 1) != 0) {
            bl = false;
        }
        if ((n4 & 2) != 0) {
            n = 3600;
        }
        if ((n4 & 4) != 0) {
            d = null;
        }
        if ((n4 & 8) != 0) {
            d2 = null;
        }
        if ((n4 & 0x10) != 0) {
            d3 = null;
        }
        if ((n4 & 0x20) != 0) {
            d4 = null;
        }
        if ((n4 & 0x40) != 0) {
            d5 = null;
        }
        if ((n4 & 0x80) != 0) {
            d6 = null;
        }
        if ((n4 & 0x100) != 0) {
            d7 = null;
        }
        if ((n4 & 0x200) != 0) {
            d8 = null;
        }
        if ((n4 & 0x400) != 0) {
            n2 = 60;
        }
        if ((n4 & 0x800) != 0) {
            n3 = 9093;
        }
        if ((n4 & 0x1000) != 0) {
            string = "alertmanager-svc";
        }
        this(bl, n, d, d2, d3, d4, d5, d6, d7, d8, n2, n3, string);
    }

    public final boolean getLogEnabled() {
        return this.logEnabled;
    }

    public final int getSlidingWindow() {
        return this.slidingWindow;
    }

    @Nullable
    public final Double getSuccessRateWarning() {
        return this.successRateWarning;
    }

    @Nullable
    public final Double getSuccessRateCritical() {
        return this.successRateCritical;
    }

    @Nullable
    public final Double getCpuUsageWarning() {
        return this.cpuUsageWarning;
    }

    @Nullable
    public final Double getCpuUsageCritical() {
        return this.cpuUsageCritical;
    }

    @Nullable
    public final Double getMemoryUsageWarning() {
        return this.memoryUsageWarning;
    }

    @Nullable
    public final Double getMemoryUsageCritical() {
        return this.memoryUsageCritical;
    }

    @Nullable
    public final Double getEventLatencyWarning() {
        return this.eventLatencyWarning;
    }

    @Nullable
    public final Double getEventLatencyCritical() {
        return this.eventLatencyCritical;
    }

    public final int getMetricsResolution() {
        return this.metricsResolution;
    }

    public final int getAlertManagerPort() {
        return this.alertManagerPort;
    }

    @NotNull
    public final String getAlertManagerDomain() {
        return this.alertManagerDomain;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "METRICS_CONFIG";
    }

    public final boolean component1() {
        return this.logEnabled;
    }

    public final int component2() {
        return this.slidingWindow;
    }

    @Nullable
    public final Double component3() {
        return this.successRateWarning;
    }

    @Nullable
    public final Double component4() {
        return this.successRateCritical;
    }

    @Nullable
    public final Double component5() {
        return this.cpuUsageWarning;
    }

    @Nullable
    public final Double component6() {
        return this.cpuUsageCritical;
    }

    @Nullable
    public final Double component7() {
        return this.memoryUsageWarning;
    }

    @Nullable
    public final Double component8() {
        return this.memoryUsageCritical;
    }

    @Nullable
    public final Double component9() {
        return this.eventLatencyWarning;
    }

    @Nullable
    public final Double component10() {
        return this.eventLatencyCritical;
    }

    public final int component11() {
        return this.metricsResolution;
    }

    public final int component12() {
        return this.alertManagerPort;
    }

    @NotNull
    public final String component13() {
        return this.alertManagerDomain;
    }

    @NotNull
    public final MetricsConfig copy(@JsonProperty(value="LOG_ENABLED") boolean logEnabled, @JsonProperty(value="SLIDING_WINDOW_SECONDS") int slidingWindow, @JsonProperty(value="SUCCESS_RATE_WARNING") @Nullable Double successRateWarning, @JsonProperty(value="SUCCESS_RATE_CRITICAL") @Nullable Double successRateCritical, @JsonProperty(value="CPU_USAGE_WARNING") @Nullable Double cpuUsageWarning, @JsonProperty(value="CPU_USAGE_CRITICAL") @Nullable Double cpuUsageCritical, @JsonProperty(value="MEMORY_USAGE_WARNING") @Nullable Double memoryUsageWarning, @JsonProperty(value="MEMORY_USAGE_CRITICAL") @Nullable Double memoryUsageCritical, @JsonProperty(value="EVENT_LATENCY_WARNING") @Nullable Double eventLatencyWarning, @JsonProperty(value="EVENT_LATENCY_CRITICAL") @Nullable Double eventLatencyCritical, @JsonProperty(value="METRICS_RESOLUTION_SECONDS") int metricsResolution, @JsonProperty(value="ALERT_MANAGER_PORT") int alertManagerPort, @JsonProperty(value="ALERT_MANAGER_DOMAIN") @NotNull String alertManagerDomain) {
        Intrinsics.checkNotNullParameter((Object)alertManagerDomain, (String)"alertManagerDomain");
        return new MetricsConfig(logEnabled, slidingWindow, successRateWarning, successRateCritical, cpuUsageWarning, cpuUsageCritical, memoryUsageWarning, memoryUsageCritical, eventLatencyWarning, eventLatencyCritical, metricsResolution, alertManagerPort, alertManagerDomain);
    }

    public static /* synthetic */ MetricsConfig copy$default(MetricsConfig metricsConfig, boolean bl, int n, Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, int n2, int n3, String string, int n4, Object object) {
        if ((n4 & 1) != 0) {
            bl = metricsConfig.logEnabled;
        }
        if ((n4 & 2) != 0) {
            n = metricsConfig.slidingWindow;
        }
        if ((n4 & 4) != 0) {
            d = metricsConfig.successRateWarning;
        }
        if ((n4 & 8) != 0) {
            d2 = metricsConfig.successRateCritical;
        }
        if ((n4 & 0x10) != 0) {
            d3 = metricsConfig.cpuUsageWarning;
        }
        if ((n4 & 0x20) != 0) {
            d4 = metricsConfig.cpuUsageCritical;
        }
        if ((n4 & 0x40) != 0) {
            d5 = metricsConfig.memoryUsageWarning;
        }
        if ((n4 & 0x80) != 0) {
            d6 = metricsConfig.memoryUsageCritical;
        }
        if ((n4 & 0x100) != 0) {
            d7 = metricsConfig.eventLatencyWarning;
        }
        if ((n4 & 0x200) != 0) {
            d8 = metricsConfig.eventLatencyCritical;
        }
        if ((n4 & 0x400) != 0) {
            n2 = metricsConfig.metricsResolution;
        }
        if ((n4 & 0x800) != 0) {
            n3 = metricsConfig.alertManagerPort;
        }
        if ((n4 & 0x1000) != 0) {
            string = metricsConfig.alertManagerDomain;
        }
        return metricsConfig.copy(bl, n, d, d2, d3, d4, d5, d6, d7, d8, n2, n3, string);
    }

    @NotNull
    public String toString() {
        return "MetricsConfig(logEnabled=" + this.logEnabled + ", slidingWindow=" + this.slidingWindow + ", successRateWarning=" + this.successRateWarning + ", successRateCritical=" + this.successRateCritical + ", cpuUsageWarning=" + this.cpuUsageWarning + ", cpuUsageCritical=" + this.cpuUsageCritical + ", memoryUsageWarning=" + this.memoryUsageWarning + ", memoryUsageCritical=" + this.memoryUsageCritical + ", eventLatencyWarning=" + this.eventLatencyWarning + ", eventLatencyCritical=" + this.eventLatencyCritical + ", metricsResolution=" + this.metricsResolution + ", alertManagerPort=" + this.alertManagerPort + ", alertManagerDomain=" + this.alertManagerDomain + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.logEnabled);
        result = result * 31 + Integer.hashCode(this.slidingWindow);
        result = result * 31 + (this.successRateWarning == null ? 0 : ((Object)this.successRateWarning).hashCode());
        result = result * 31 + (this.successRateCritical == null ? 0 : ((Object)this.successRateCritical).hashCode());
        result = result * 31 + (this.cpuUsageWarning == null ? 0 : ((Object)this.cpuUsageWarning).hashCode());
        result = result * 31 + (this.cpuUsageCritical == null ? 0 : ((Object)this.cpuUsageCritical).hashCode());
        result = result * 31 + (this.memoryUsageWarning == null ? 0 : ((Object)this.memoryUsageWarning).hashCode());
        result = result * 31 + (this.memoryUsageCritical == null ? 0 : ((Object)this.memoryUsageCritical).hashCode());
        result = result * 31 + (this.eventLatencyWarning == null ? 0 : ((Object)this.eventLatencyWarning).hashCode());
        result = result * 31 + (this.eventLatencyCritical == null ? 0 : ((Object)this.eventLatencyCritical).hashCode());
        result = result * 31 + Integer.hashCode(this.metricsResolution);
        result = result * 31 + Integer.hashCode(this.alertManagerPort);
        result = result * 31 + this.alertManagerDomain.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetricsConfig)) {
            return false;
        }
        MetricsConfig metricsConfig = (MetricsConfig)((Object)other);
        if (this.logEnabled != metricsConfig.logEnabled) {
            return false;
        }
        if (this.slidingWindow != metricsConfig.slidingWindow) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.successRateWarning, (Object)metricsConfig.successRateWarning)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.successRateCritical, (Object)metricsConfig.successRateCritical)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cpuUsageWarning, (Object)metricsConfig.cpuUsageWarning)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cpuUsageCritical, (Object)metricsConfig.cpuUsageCritical)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.memoryUsageWarning, (Object)metricsConfig.memoryUsageWarning)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.memoryUsageCritical, (Object)metricsConfig.memoryUsageCritical)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventLatencyWarning, (Object)metricsConfig.eventLatencyWarning)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventLatencyCritical, (Object)metricsConfig.eventLatencyCritical)) {
            return false;
        }
        if (this.metricsResolution != metricsConfig.metricsResolution) {
            return false;
        }
        if (this.alertManagerPort != metricsConfig.alertManagerPort) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.alertManagerDomain, (Object)metricsConfig.alertManagerDomain);
    }

    public MetricsConfig() {
        this(false, 0, null, null, null, null, null, null, null, null, 0, 0, null, 8191, null);
    }
}

