/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.consumer.vos;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/audience/consumer/vos/AudienceConsumerTypeVO;", "", "(Ljava/lang/String;I)V", "CUSTOM", "META", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceConsumerTypeVO
extends Enum<AudienceConsumerTypeVO> {
    public static final /* enum */ AudienceConsumerTypeVO CUSTOM = new AudienceConsumerTypeVO();
    public static final /* enum */ AudienceConsumerTypeVO META = new AudienceConsumerTypeVO();
    private static final /* synthetic */ AudienceConsumerTypeVO[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static AudienceConsumerTypeVO[] values() {
        return (AudienceConsumerTypeVO[])$VALUES.clone();
    }

    public static AudienceConsumerTypeVO valueOf(String value) {
        return Enum.valueOf(AudienceConsumerTypeVO.class, value);
    }

    @NotNull
    public static EnumEntries<AudienceConsumerTypeVO> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = audienceConsumerTypeVOArray = new AudienceConsumerTypeVO[]{AudienceConsumerTypeVO.CUSTOM, AudienceConsumerTypeVO.META};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

