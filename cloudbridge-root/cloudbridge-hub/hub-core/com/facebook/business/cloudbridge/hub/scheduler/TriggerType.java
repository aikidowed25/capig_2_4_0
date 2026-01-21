/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.scheduler;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/scheduler/TriggerType;", "", "(Ljava/lang/String;I)V", "VERTICLE", "SCHEDULER", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TriggerType
extends Enum<TriggerType> {
    public static final /* enum */ TriggerType VERTICLE = new TriggerType();
    public static final /* enum */ TriggerType SCHEDULER = new TriggerType();
    private static final /* synthetic */ TriggerType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static TriggerType[] values() {
        return (TriggerType[])$VALUES.clone();
    }

    public static TriggerType valueOf(String value) {
        return Enum.valueOf(TriggerType.class, value);
    }

    @NotNull
    public static EnumEntries<TriggerType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = triggerTypeArray = new TriggerType[]{TriggerType.VERTICLE, TriggerType.SCHEDULER};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

