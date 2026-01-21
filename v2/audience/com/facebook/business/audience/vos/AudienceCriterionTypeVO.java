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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/audience/vos/AudienceCriterionTypeVO;", "", "(Ljava/lang/String;I)V", "EVENT_NAME", "DATA_SOURCE", "PURCHASE_VALUE", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceCriterionTypeVO
extends Enum<AudienceCriterionTypeVO> {
    public static final /* enum */ AudienceCriterionTypeVO EVENT_NAME = new AudienceCriterionTypeVO();
    public static final /* enum */ AudienceCriterionTypeVO DATA_SOURCE = new AudienceCriterionTypeVO();
    public static final /* enum */ AudienceCriterionTypeVO PURCHASE_VALUE = new AudienceCriterionTypeVO();
    private static final /* synthetic */ AudienceCriterionTypeVO[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static AudienceCriterionTypeVO[] values() {
        return (AudienceCriterionTypeVO[])$VALUES.clone();
    }

    public static AudienceCriterionTypeVO valueOf(String value) {
        return Enum.valueOf(AudienceCriterionTypeVO.class, value);
    }

    @NotNull
    public static EnumEntries<AudienceCriterionTypeVO> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = audienceCriterionTypeVOArray = new AudienceCriterionTypeVO[]{AudienceCriterionTypeVO.EVENT_NAME, AudienceCriterionTypeVO.DATA_SOURCE, AudienceCriterionTypeVO.PURCHASE_VALUE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

