/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.capig.data.portability.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/capig/data/portability/util/AhpSchemaMigrationStatus;", "", "(Ljava/lang/String;I)V", "STARTED", "COMPLETED", "SKIPPED", "ERROR", "IN_PROGRESS", "NOT_COMPLETED", "signals.cloudbridge.v2.libs.capig-data-portability.jar-java17"})
public final class AhpSchemaMigrationStatus
extends Enum<AhpSchemaMigrationStatus> {
    public static final /* enum */ AhpSchemaMigrationStatus STARTED = new AhpSchemaMigrationStatus();
    public static final /* enum */ AhpSchemaMigrationStatus COMPLETED = new AhpSchemaMigrationStatus();
    public static final /* enum */ AhpSchemaMigrationStatus SKIPPED = new AhpSchemaMigrationStatus();
    public static final /* enum */ AhpSchemaMigrationStatus ERROR = new AhpSchemaMigrationStatus();
    public static final /* enum */ AhpSchemaMigrationStatus IN_PROGRESS = new AhpSchemaMigrationStatus();
    public static final /* enum */ AhpSchemaMigrationStatus NOT_COMPLETED = new AhpSchemaMigrationStatus();
    private static final /* synthetic */ AhpSchemaMigrationStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static AhpSchemaMigrationStatus[] values() {
        return (AhpSchemaMigrationStatus[])$VALUES.clone();
    }

    public static AhpSchemaMigrationStatus valueOf(String value) {
        return Enum.valueOf(AhpSchemaMigrationStatus.class, value);
    }

    @NotNull
    public static EnumEntries<AhpSchemaMigrationStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = ahpSchemaMigrationStatusArray = new AhpSchemaMigrationStatus[]{AhpSchemaMigrationStatus.STARTED, AhpSchemaMigrationStatus.COMPLETED, AhpSchemaMigrationStatus.SKIPPED, AhpSchemaMigrationStatus.ERROR, AhpSchemaMigrationStatus.IN_PROGRESS, AhpSchemaMigrationStatus.NOT_COMPLETED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

