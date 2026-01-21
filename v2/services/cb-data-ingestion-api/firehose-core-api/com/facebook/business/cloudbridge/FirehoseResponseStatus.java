/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/FirehoseResponseStatus;", "", "(Ljava/lang/String;I)V", "SUCCESS", "FAILED", "signals.cloudbridge.v2.services.cb-data-ingestion-api.firehose-core-api.jar-java17"})
public final class FirehoseResponseStatus
extends Enum<FirehoseResponseStatus> {
    public static final /* enum */ FirehoseResponseStatus SUCCESS = new FirehoseResponseStatus();
    public static final /* enum */ FirehoseResponseStatus FAILED = new FirehoseResponseStatus();
    private static final /* synthetic */ FirehoseResponseStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static FirehoseResponseStatus[] values() {
        return (FirehoseResponseStatus[])$VALUES.clone();
    }

    public static FirehoseResponseStatus valueOf(String value) {
        return Enum.valueOf(FirehoseResponseStatus.class, value);
    }

    @NotNull
    public static EnumEntries<FirehoseResponseStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = firehoseResponseStatusArray = new FirehoseResponseStatus[]{FirehoseResponseStatus.SUCCESS, FirehoseResponseStatus.FAILED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

