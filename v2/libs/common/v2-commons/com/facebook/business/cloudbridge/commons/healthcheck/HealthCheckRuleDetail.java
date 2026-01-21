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

import com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckRuleResult;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckRuleDetail;", "", "ruleName", "", "ruleType", "healthCheckRuleResult", "Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckRuleResult;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckRuleResult;)V", "getHealthCheckRuleResult", "()Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckRuleResult;", "getRuleName", "()Ljava/lang/String;", "getRuleType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class HealthCheckRuleDetail {
    @NotNull
    private final String ruleName;
    @NotNull
    private final String ruleType;
    @NotNull
    private final HealthCheckRuleResult healthCheckRuleResult;

    public HealthCheckRuleDetail(@JsonProperty(value="rule_name") @NotNull String ruleName, @JsonProperty(value="rule_type") @NotNull String ruleType, @JsonProperty(value="health_check_rule_result") @NotNull HealthCheckRuleResult healthCheckRuleResult) {
        Intrinsics.checkNotNullParameter((Object)ruleName, (String)"ruleName");
        Intrinsics.checkNotNullParameter((Object)ruleType, (String)"ruleType");
        Intrinsics.checkNotNullParameter((Object)healthCheckRuleResult, (String)"healthCheckRuleResult");
        this.ruleName = ruleName;
        this.ruleType = ruleType;
        this.healthCheckRuleResult = healthCheckRuleResult;
    }

    @NotNull
    public final String getRuleName() {
        return this.ruleName;
    }

    @NotNull
    public final String getRuleType() {
        return this.ruleType;
    }

    @NotNull
    public final HealthCheckRuleResult getHealthCheckRuleResult() {
        return this.healthCheckRuleResult;
    }

    @NotNull
    public final String component1() {
        return this.ruleName;
    }

    @NotNull
    public final String component2() {
        return this.ruleType;
    }

    @NotNull
    public final HealthCheckRuleResult component3() {
        return this.healthCheckRuleResult;
    }

    @NotNull
    public final HealthCheckRuleDetail copy(@JsonProperty(value="rule_name") @NotNull String ruleName, @JsonProperty(value="rule_type") @NotNull String ruleType, @JsonProperty(value="health_check_rule_result") @NotNull HealthCheckRuleResult healthCheckRuleResult) {
        Intrinsics.checkNotNullParameter((Object)ruleName, (String)"ruleName");
        Intrinsics.checkNotNullParameter((Object)ruleType, (String)"ruleType");
        Intrinsics.checkNotNullParameter((Object)healthCheckRuleResult, (String)"healthCheckRuleResult");
        return new HealthCheckRuleDetail(ruleName, ruleType, healthCheckRuleResult);
    }

    public static /* synthetic */ HealthCheckRuleDetail copy$default(HealthCheckRuleDetail healthCheckRuleDetail, String string, String string2, HealthCheckRuleResult healthCheckRuleResult, int n, Object object) {
        if ((n & 1) != 0) {
            string = healthCheckRuleDetail.ruleName;
        }
        if ((n & 2) != 0) {
            string2 = healthCheckRuleDetail.ruleType;
        }
        if ((n & 4) != 0) {
            healthCheckRuleResult = healthCheckRuleDetail.healthCheckRuleResult;
        }
        return healthCheckRuleDetail.copy(string, string2, healthCheckRuleResult);
    }

    @NotNull
    public String toString() {
        return "HealthCheckRuleDetail(ruleName=" + this.ruleName + ", ruleType=" + this.ruleType + ", healthCheckRuleResult=" + this.healthCheckRuleResult + ")";
    }

    public int hashCode() {
        int result = this.ruleName.hashCode();
        result = result * 31 + this.ruleType.hashCode();
        result = result * 31 + this.healthCheckRuleResult.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthCheckRuleDetail)) {
            return false;
        }
        HealthCheckRuleDetail healthCheckRuleDetail = (HealthCheckRuleDetail)other;
        if (!Intrinsics.areEqual((Object)this.ruleName, (Object)healthCheckRuleDetail.ruleName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.ruleType, (Object)healthCheckRuleDetail.ruleType)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.healthCheckRuleResult, (Object)healthCheckRuleDetail.healthCheckRuleResult);
    }
}

