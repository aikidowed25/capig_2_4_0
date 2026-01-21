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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/audience/consumer/vos/AudienceOperationType;", "", "(Ljava/lang/String;I)V", "ADD_AUDIENCE", "REMOVE_AUDIENCE", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceOperationType
extends Enum<AudienceOperationType> {
    public static final /* enum */ AudienceOperationType ADD_AUDIENCE = new AudienceOperationType();
    public static final /* enum */ AudienceOperationType REMOVE_AUDIENCE = new AudienceOperationType();
    private static final /* synthetic */ AudienceOperationType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static AudienceOperationType[] values() {
        return (AudienceOperationType[])$VALUES.clone();
    }

    public static AudienceOperationType valueOf(String value) {
        return Enum.valueOf(AudienceOperationType.class, value);
    }

    @NotNull
    public static EnumEntries<AudienceOperationType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = audienceOperationTypeArray = new AudienceOperationType[]{AudienceOperationType.ADD_AUDIENCE, AudienceOperationType.REMOVE_AUDIENCE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

