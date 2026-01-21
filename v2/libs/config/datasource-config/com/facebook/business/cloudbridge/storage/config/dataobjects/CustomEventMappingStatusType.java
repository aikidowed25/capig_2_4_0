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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomEventMappingStatusType;", "", "(Ljava/lang/String;I)V", "PENDING", "PROCESSING", "FAILED", "DISABLED", "ENABLED", "signals.cloudbridge.v2.libs.config.datasource-config.jar-java17"})
public final class CustomEventMappingStatusType
extends Enum<CustomEventMappingStatusType> {
    public static final /* enum */ CustomEventMappingStatusType PENDING = new CustomEventMappingStatusType();
    public static final /* enum */ CustomEventMappingStatusType PROCESSING = new CustomEventMappingStatusType();
    public static final /* enum */ CustomEventMappingStatusType FAILED = new CustomEventMappingStatusType();
    public static final /* enum */ CustomEventMappingStatusType DISABLED = new CustomEventMappingStatusType();
    public static final /* enum */ CustomEventMappingStatusType ENABLED = new CustomEventMappingStatusType();
    private static final /* synthetic */ CustomEventMappingStatusType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static CustomEventMappingStatusType[] values() {
        return (CustomEventMappingStatusType[])$VALUES.clone();
    }

    public static CustomEventMappingStatusType valueOf(String value) {
        return Enum.valueOf(CustomEventMappingStatusType.class, value);
    }

    @NotNull
    public static EnumEntries<CustomEventMappingStatusType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = customEventMappingStatusTypeArray = new CustomEventMappingStatusType[]{CustomEventMappingStatusType.PENDING, CustomEventMappingStatusType.PROCESSING, CustomEventMappingStatusType.FAILED, CustomEventMappingStatusType.DISABLED, CustomEventMappingStatusType.ENABLED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

