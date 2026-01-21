/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.activeTelemetry;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/activeTelemetry/SystemIdentifierType;", "", "(Ljava/lang/String;I)V", "BUSINESSID", "PARTNER_NAME", "PARTNER_BUSINESSID", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class SystemIdentifierType
extends Enum<SystemIdentifierType> {
    public static final /* enum */ SystemIdentifierType BUSINESSID = new SystemIdentifierType();
    public static final /* enum */ SystemIdentifierType PARTNER_NAME = new SystemIdentifierType();
    public static final /* enum */ SystemIdentifierType PARTNER_BUSINESSID = new SystemIdentifierType();
    private static final /* synthetic */ SystemIdentifierType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static SystemIdentifierType[] values() {
        return (SystemIdentifierType[])$VALUES.clone();
    }

    public static SystemIdentifierType valueOf(String value) {
        return Enum.valueOf(SystemIdentifierType.class, value);
    }

    @NotNull
    public static EnumEntries<SystemIdentifierType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = systemIdentifierTypeArray = new SystemIdentifierType[]{SystemIdentifierType.BUSINESSID, SystemIdentifierType.PARTNER_NAME, SystemIdentifierType.PARTNER_BUSINESSID};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

