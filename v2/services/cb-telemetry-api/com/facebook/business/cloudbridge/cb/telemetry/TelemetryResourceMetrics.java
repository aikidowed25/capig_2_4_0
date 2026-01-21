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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0006H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/TelemetryResourceMetrics;", "", "cpu", "", "memory", "cpuPercentage", "", "memoryPercentage", "(Ljava/lang/String;Ljava/lang/String;DD)V", "getCpu", "()Ljava/lang/String;", "getCpuPercentage", "()D", "getMemory", "getMemoryPercentage", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-telemetry-api.jar-java17"})
public final class TelemetryResourceMetrics {
    @NotNull
    private final String cpu;
    @NotNull
    private final String memory;
    private final double cpuPercentage;
    private final double memoryPercentage;

    public TelemetryResourceMetrics(@JsonProperty(value="cpu") @NotNull String cpu, @JsonProperty(value="memory") @NotNull String memory, @JsonProperty(value="cpu_percentage") double cpuPercentage, @JsonProperty(value="memory_percentage") double memoryPercentage) {
        Intrinsics.checkNotNullParameter((Object)cpu, (String)"cpu");
        Intrinsics.checkNotNullParameter((Object)memory, (String)"memory");
        this.cpu = cpu;
        this.memory = memory;
        this.cpuPercentage = cpuPercentage;
        this.memoryPercentage = memoryPercentage;
    }

    @NotNull
    public final String getCpu() {
        return this.cpu;
    }

    @NotNull
    public final String getMemory() {
        return this.memory;
    }

    public final double getCpuPercentage() {
        return this.cpuPercentage;
    }

    public final double getMemoryPercentage() {
        return this.memoryPercentage;
    }

    @NotNull
    public final String component1() {
        return this.cpu;
    }

    @NotNull
    public final String component2() {
        return this.memory;
    }

    public final double component3() {
        return this.cpuPercentage;
    }

    public final double component4() {
        return this.memoryPercentage;
    }

    @NotNull
    public final TelemetryResourceMetrics copy(@JsonProperty(value="cpu") @NotNull String cpu, @JsonProperty(value="memory") @NotNull String memory, @JsonProperty(value="cpu_percentage") double cpuPercentage, @JsonProperty(value="memory_percentage") double memoryPercentage) {
        Intrinsics.checkNotNullParameter((Object)cpu, (String)"cpu");
        Intrinsics.checkNotNullParameter((Object)memory, (String)"memory");
        return new TelemetryResourceMetrics(cpu, memory, cpuPercentage, memoryPercentage);
    }

    public static /* synthetic */ TelemetryResourceMetrics copy$default(TelemetryResourceMetrics telemetryResourceMetrics, String string, String string2, double d, double d2, int n, Object object) {
        if ((n & 1) != 0) {
            string = telemetryResourceMetrics.cpu;
        }
        if ((n & 2) != 0) {
            string2 = telemetryResourceMetrics.memory;
        }
        if ((n & 4) != 0) {
            d = telemetryResourceMetrics.cpuPercentage;
        }
        if ((n & 8) != 0) {
            d2 = telemetryResourceMetrics.memoryPercentage;
        }
        return telemetryResourceMetrics.copy(string, string2, d, d2);
    }

    @NotNull
    public String toString() {
        return "TelemetryResourceMetrics(cpu=" + this.cpu + ", memory=" + this.memory + ", cpuPercentage=" + this.cpuPercentage + ", memoryPercentage=" + this.memoryPercentage + ")";
    }

    public int hashCode() {
        int result = this.cpu.hashCode();
        result = result * 31 + this.memory.hashCode();
        result = result * 31 + Double.hashCode(this.cpuPercentage);
        result = result * 31 + Double.hashCode(this.memoryPercentage);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryResourceMetrics)) {
            return false;
        }
        TelemetryResourceMetrics telemetryResourceMetrics = (TelemetryResourceMetrics)other;
        if (!Intrinsics.areEqual((Object)this.cpu, (Object)telemetryResourceMetrics.cpu)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.memory, (Object)telemetryResourceMetrics.memory)) {
            return false;
        }
        if (Double.compare(this.cpuPercentage, telemetryResourceMetrics.cpuPercentage) != 0) {
            return false;
        }
        return Double.compare(this.memoryPercentage, telemetryResourceMetrics.memoryPercentage) == 0;
    }
}

