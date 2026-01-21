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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleCreationSourceType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "SYSTEM_SUGGESTION", "LOW_CONFIDENCE_SUGGESTION", "USER_CONFIG", "IWL_SUGGESTION", "IWL_CONFIG", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class EventRuleCreationSourceType
extends Enum<EventRuleCreationSourceType> {
    @NotNull
    private final String type;
    public static final /* enum */ EventRuleCreationSourceType SYSTEM_SUGGESTION = new EventRuleCreationSourceType("SYSTEM_SUGGESTION");
    public static final /* enum */ EventRuleCreationSourceType LOW_CONFIDENCE_SUGGESTION = new EventRuleCreationSourceType("LOW_CONFIDENCE_SUGGESTION");
    public static final /* enum */ EventRuleCreationSourceType USER_CONFIG = new EventRuleCreationSourceType("USER_CONFIG");
    public static final /* enum */ EventRuleCreationSourceType IWL_SUGGESTION = new EventRuleCreationSourceType("IWL_SUGGESTION");
    public static final /* enum */ EventRuleCreationSourceType IWL_CONFIG = new EventRuleCreationSourceType("IWL_CONFIG");
    private static final /* synthetic */ EventRuleCreationSourceType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private EventRuleCreationSourceType(String type) {
        this.type = type;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public static EventRuleCreationSourceType[] values() {
        return (EventRuleCreationSourceType[])$VALUES.clone();
    }

    public static EventRuleCreationSourceType valueOf(String value) {
        return Enum.valueOf(EventRuleCreationSourceType.class, value);
    }

    @NotNull
    public static EnumEntries<EventRuleCreationSourceType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = eventRuleCreationSourceTypeArray = new EventRuleCreationSourceType[]{EventRuleCreationSourceType.SYSTEM_SUGGESTION, EventRuleCreationSourceType.LOW_CONFIDENCE_SUGGESTION, EventRuleCreationSourceType.USER_CONFIG, EventRuleCreationSourceType.IWL_SUGGESTION, EventRuleCreationSourceType.IWL_CONFIG};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

