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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/audience/vos/AudienceRuleStatusVO;", "", "(Ljava/lang/String;I)V", "INIT", "ACTIVE", "PAUSE", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceRuleStatusVO
extends Enum<AudienceRuleStatusVO> {
    public static final /* enum */ AudienceRuleStatusVO INIT = new AudienceRuleStatusVO();
    public static final /* enum */ AudienceRuleStatusVO ACTIVE = new AudienceRuleStatusVO();
    public static final /* enum */ AudienceRuleStatusVO PAUSE = new AudienceRuleStatusVO();
    private static final /* synthetic */ AudienceRuleStatusVO[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static AudienceRuleStatusVO[] values() {
        return (AudienceRuleStatusVO[])$VALUES.clone();
    }

    public static AudienceRuleStatusVO valueOf(String value) {
        return Enum.valueOf(AudienceRuleStatusVO.class, value);
    }

    @NotNull
    public static EnumEntries<AudienceRuleStatusVO> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = audienceRuleStatusVOArray = new AudienceRuleStatusVO[]{AudienceRuleStatusVO.INIT, AudienceRuleStatusVO.ACTIVE, AudienceRuleStatusVO.PAUSE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

