/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.logview;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/commons/logview/LogviewLoggerResult;", "", "(Ljava/lang/String;I)V", "FAIL", "PASS", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
public final class LogviewLoggerResult
extends Enum<LogviewLoggerResult> {
    public static final /* enum */ LogviewLoggerResult FAIL = new LogviewLoggerResult();
    public static final /* enum */ LogviewLoggerResult PASS = new LogviewLoggerResult();
    private static final /* synthetic */ LogviewLoggerResult[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static LogviewLoggerResult[] values() {
        return (LogviewLoggerResult[])$VALUES.clone();
    }

    public static LogviewLoggerResult valueOf(String value) {
        return Enum.valueOf(LogviewLoggerResult.class, value);
    }

    @NotNull
    public static EnumEntries<LogviewLoggerResult> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = logviewLoggerResultArray = new LogviewLoggerResult[]{LogviewLoggerResult.FAIL, LogviewLoggerResult.PASS};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

