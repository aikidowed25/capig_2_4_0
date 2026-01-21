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
package com.facebook.business.cloudbridge.commons.healthcheck;

import com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckRuleDetail;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckTelemetryPayload;", "", "healthCheckResult", "", "Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckRuleDetail;", "(Ljava/util/List;)V", "getHealthCheckResult", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class HealthCheckTelemetryPayload {
    @NotNull
    private final List<HealthCheckRuleDetail> healthCheckResult;

    public HealthCheckTelemetryPayload(@JsonProperty(value="health_check_result") @NotNull List<HealthCheckRuleDetail> healthCheckResult) {
        Intrinsics.checkNotNullParameter(healthCheckResult, (String)"healthCheckResult");
        this.healthCheckResult = healthCheckResult;
    }

    @NotNull
    public final List<HealthCheckRuleDetail> getHealthCheckResult() {
        return this.healthCheckResult;
    }

    @NotNull
    public final List<HealthCheckRuleDetail> component1() {
        return this.healthCheckResult;
    }

    @NotNull
    public final HealthCheckTelemetryPayload copy(@JsonProperty(value="health_check_result") @NotNull List<HealthCheckRuleDetail> healthCheckResult) {
        Intrinsics.checkNotNullParameter(healthCheckResult, (String)"healthCheckResult");
        return new HealthCheckTelemetryPayload(healthCheckResult);
    }

    public static /* synthetic */ HealthCheckTelemetryPayload copy$default(HealthCheckTelemetryPayload healthCheckTelemetryPayload, List list, int n, Object object) {
        if ((n & 1) != 0) {
            list = healthCheckTelemetryPayload.healthCheckResult;
        }
        return healthCheckTelemetryPayload.copy(list);
    }

    @NotNull
    public String toString() {
        return "HealthCheckTelemetryPayload(healthCheckResult=" + this.healthCheckResult + ")";
    }

    public int hashCode() {
        return ((Object)this.healthCheckResult).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthCheckTelemetryPayload)) {
            return false;
        }
        HealthCheckTelemetryPayload healthCheckTelemetryPayload = (HealthCheckTelemetryPayload)other;
        return Intrinsics.areEqual(this.healthCheckResult, healthCheckTelemetryPayload.healthCheckResult);
    }
}

