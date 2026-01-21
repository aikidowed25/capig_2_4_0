/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/OfflineTaskStatus;", "", "(Ljava/lang/String;I)V", "NotStarted", "Running", "Failed", "Succeeded", "signals.cloudbridge.v2.pipeline.sources.file-event-source.jar-java17"})
public final class OfflineTaskStatus
extends Enum<OfflineTaskStatus> {
    public static final /* enum */ OfflineTaskStatus NotStarted = new OfflineTaskStatus();
    public static final /* enum */ OfflineTaskStatus Running = new OfflineTaskStatus();
    public static final /* enum */ OfflineTaskStatus Failed = new OfflineTaskStatus();
    public static final /* enum */ OfflineTaskStatus Succeeded = new OfflineTaskStatus();
    private static final /* synthetic */ OfflineTaskStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static OfflineTaskStatus[] values() {
        return (OfflineTaskStatus[])$VALUES.clone();
    }

    public static OfflineTaskStatus valueOf(String value) {
        return Enum.valueOf(OfflineTaskStatus.class, value);
    }

    @NotNull
    public static EnumEntries<OfflineTaskStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = offlineTaskStatusArray = new OfflineTaskStatus[]{OfflineTaskStatus.NotStarted, OfflineTaskStatus.Running, OfflineTaskStatus.Failed, OfflineTaskStatus.Succeeded};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

