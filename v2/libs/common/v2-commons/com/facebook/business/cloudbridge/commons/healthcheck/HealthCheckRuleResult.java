/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.healthcheck;

import com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckRuleResultEnum;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckRuleResult;", "", "ruleResult", "Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckRuleResultEnum;", "objectIds", "", "", "(Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckRuleResultEnum;Ljava/util/List;)V", "getObjectIds", "()Ljava/util/List;", "getRuleResult", "()Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckRuleResultEnum;", "setRuleResult", "(Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckRuleResultEnum;)V", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class HealthCheckRuleResult {
    @NotNull
    private HealthCheckRuleResultEnum ruleResult;
    @NotNull
    private final List<String> objectIds;

    public HealthCheckRuleResult(@JsonProperty(value="rule_result") @NotNull HealthCheckRuleResultEnum ruleResult, @JsonProperty(value="failed_object_id") @NotNull List<String> objectIds) {
        Intrinsics.checkNotNullParameter((Object)((Object)ruleResult), (String)"ruleResult");
        Intrinsics.checkNotNullParameter(objectIds, (String)"objectIds");
        this.ruleResult = ruleResult;
        this.objectIds = objectIds;
    }

    @NotNull
    public final HealthCheckRuleResultEnum getRuleResult() {
        return this.ruleResult;
    }

    public final void setRuleResult(@NotNull HealthCheckRuleResultEnum healthCheckRuleResultEnum) {
        Intrinsics.checkNotNullParameter((Object)((Object)healthCheckRuleResultEnum), (String)"<set-?>");
        this.ruleResult = healthCheckRuleResultEnum;
    }

    @NotNull
    public final List<String> getObjectIds() {
        return this.objectIds;
    }
}

