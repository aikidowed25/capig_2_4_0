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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/OnboardEntryPointType;", "", "(Ljava/lang/String;I)V", "EM", "MULTI_PIXEL_EM", "DEV_DOC", "SGW_WEBSITE", "signals.cloudbridge.v2.libs.config.host-metadata.jar-java17"})
public final class OnboardEntryPointType
extends Enum<OnboardEntryPointType> {
    public static final /* enum */ OnboardEntryPointType EM = new OnboardEntryPointType();
    public static final /* enum */ OnboardEntryPointType MULTI_PIXEL_EM = new OnboardEntryPointType();
    public static final /* enum */ OnboardEntryPointType DEV_DOC = new OnboardEntryPointType();
    public static final /* enum */ OnboardEntryPointType SGW_WEBSITE = new OnboardEntryPointType();
    private static final /* synthetic */ OnboardEntryPointType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static OnboardEntryPointType[] values() {
        return (OnboardEntryPointType[])$VALUES.clone();
    }

    public static OnboardEntryPointType valueOf(String value) {
        return Enum.valueOf(OnboardEntryPointType.class, value);
    }

    @NotNull
    public static EnumEntries<OnboardEntryPointType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = onboardEntryPointTypeArray = new OnboardEntryPointType[]{OnboardEntryPointType.EM, OnboardEntryPointType.MULTI_PIXEL_EM, OnboardEntryPointType.DEV_DOC, OnboardEntryPointType.SGW_WEBSITE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

