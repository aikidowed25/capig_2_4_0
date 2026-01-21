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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "DOMAIN_CONTROL", "DERIVE_EVENT", "UNKNOWN", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class EventRuleType
extends Enum<EventRuleType> {
    @NotNull
    private final String type;
    public static final /* enum */ EventRuleType DOMAIN_CONTROL = new EventRuleType("DOMAIN_CONTROL");
    public static final /* enum */ EventRuleType DERIVE_EVENT = new EventRuleType("DERIVE_EVENT");
    public static final /* enum */ EventRuleType UNKNOWN = new EventRuleType("UNKNOWN");
    private static final /* synthetic */ EventRuleType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private EventRuleType(String type) {
        this.type = type;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public static EventRuleType[] values() {
        return (EventRuleType[])$VALUES.clone();
    }

    public static EventRuleType valueOf(String value) {
        return Enum.valueOf(EventRuleType.class, value);
    }

    @NotNull
    public static EnumEntries<EventRuleType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = eventRuleTypeArray = new EventRuleType[]{EventRuleType.DOMAIN_CONTROL, EventRuleType.DERIVE_EVENT, EventRuleType.UNKNOWN};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

