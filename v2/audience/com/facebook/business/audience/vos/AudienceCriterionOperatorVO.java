/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.vos;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/audience/vos/AudienceCriterionOperatorVO;", "", "(Ljava/lang/String;I)V", "EQUALS", "GREATER_THAN", "LESS_THAN", "IN", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceCriterionOperatorVO
extends Enum<AudienceCriterionOperatorVO> {
    public static final /* enum */ AudienceCriterionOperatorVO EQUALS = new AudienceCriterionOperatorVO();
    public static final /* enum */ AudienceCriterionOperatorVO GREATER_THAN = new AudienceCriterionOperatorVO();
    public static final /* enum */ AudienceCriterionOperatorVO LESS_THAN = new AudienceCriterionOperatorVO();
    public static final /* enum */ AudienceCriterionOperatorVO IN = new AudienceCriterionOperatorVO();
    private static final /* synthetic */ AudienceCriterionOperatorVO[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static AudienceCriterionOperatorVO[] values() {
        return (AudienceCriterionOperatorVO[])$VALUES.clone();
    }

    public static AudienceCriterionOperatorVO valueOf(String value) {
        return Enum.valueOf(AudienceCriterionOperatorVO.class, value);
    }

    @NotNull
    public static EnumEntries<AudienceCriterionOperatorVO> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = audienceCriterionOperatorVOArray = new AudienceCriterionOperatorVO[]{AudienceCriterionOperatorVO.EQUALS, AudienceCriterionOperatorVO.GREATER_THAN, AudienceCriterionOperatorVO.LESS_THAN, AudienceCriterionOperatorVO.IN};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

