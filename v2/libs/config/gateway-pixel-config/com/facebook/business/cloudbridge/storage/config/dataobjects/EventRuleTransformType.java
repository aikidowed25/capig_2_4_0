/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleTransformType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "NOOP", "DERIVE_EVENT", "DROP_EVENT", "CLICK_TO_CONTACT", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class EventRuleTransformType
extends Enum<EventRuleTransformType> {
    private final int value;
    public static final /* enum */ EventRuleTransformType NOOP = new EventRuleTransformType(0);
    public static final /* enum */ EventRuleTransformType DERIVE_EVENT = new EventRuleTransformType(1);
    public static final /* enum */ EventRuleTransformType DROP_EVENT = new EventRuleTransformType(2);
    public static final /* enum */ EventRuleTransformType CLICK_TO_CONTACT = new EventRuleTransformType(3);
    private static final /* synthetic */ EventRuleTransformType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private EventRuleTransformType(int value) {
        this.value = value;
    }

    public final int getValue() {
        return this.value;
    }

    public static EventRuleTransformType[] values() {
        return (EventRuleTransformType[])$VALUES.clone();
    }

    public static EventRuleTransformType valueOf(String value) {
        return Enum.valueOf(EventRuleTransformType.class, value);
    }

    @NotNull
    public static EnumEntries<EventRuleTransformType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = eventRuleTransformTypeArray = new EventRuleTransformType[]{EventRuleTransformType.NOOP, EventRuleTransformType.DERIVE_EVENT, EventRuleTransformType.DROP_EVENT, EventRuleTransformType.CLICK_TO_CONTACT};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

