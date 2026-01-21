/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.telemetry;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/DataPipelineEventStatus;", "", "(Ljava/lang/String;I)V", "STARTED", "FINISHED", "FAILED", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
public final class DataPipelineEventStatus
extends Enum<DataPipelineEventStatus> {
    public static final /* enum */ DataPipelineEventStatus STARTED = new DataPipelineEventStatus();
    public static final /* enum */ DataPipelineEventStatus FINISHED = new DataPipelineEventStatus();
    public static final /* enum */ DataPipelineEventStatus FAILED = new DataPipelineEventStatus();
    private static final /* synthetic */ DataPipelineEventStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static DataPipelineEventStatus[] values() {
        return (DataPipelineEventStatus[])$VALUES.clone();
    }

    public static DataPipelineEventStatus valueOf(String value) {
        return Enum.valueOf(DataPipelineEventStatus.class, value);
    }

    @NotNull
    public static EnumEntries<DataPipelineEventStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = dataPipelineEventStatusArray = new DataPipelineEventStatus[]{DataPipelineEventStatus.STARTED, DataPipelineEventStatus.FINISHED, DataPipelineEventStatus.FAILED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

