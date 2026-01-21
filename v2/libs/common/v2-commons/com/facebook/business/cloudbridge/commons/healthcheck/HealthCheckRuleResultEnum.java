/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.healthcheck;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckRuleResultEnum;", "", "(Ljava/lang/String;I)V", "FAIL", "PASS", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class HealthCheckRuleResultEnum
extends Enum<HealthCheckRuleResultEnum> {
    public static final /* enum */ HealthCheckRuleResultEnum FAIL = new HealthCheckRuleResultEnum();
    public static final /* enum */ HealthCheckRuleResultEnum PASS = new HealthCheckRuleResultEnum();
    private static final /* synthetic */ HealthCheckRuleResultEnum[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static HealthCheckRuleResultEnum[] values() {
        return (HealthCheckRuleResultEnum[])$VALUES.clone();
    }

    public static HealthCheckRuleResultEnum valueOf(String value) {
        return Enum.valueOf(HealthCheckRuleResultEnum.class, value);
    }

    @NotNull
    public static EnumEntries<HealthCheckRuleResultEnum> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = healthCheckRuleResultEnumArray = new HealthCheckRuleResultEnum[]{HealthCheckRuleResultEnum.FAIL, HealthCheckRuleResultEnum.PASS};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

