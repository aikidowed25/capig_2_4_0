/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.diagnostic;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "", "(Ljava/lang/String;I)V", "UNKNOWN", "PASS", "FAIL", "SKIP", "signals.cloudbridge.v2.services.cb-diagnostic-api.jar-java17"})
public final class DiagnosticResultStatus
extends Enum<DiagnosticResultStatus> {
    public static final /* enum */ DiagnosticResultStatus UNKNOWN = new DiagnosticResultStatus();
    public static final /* enum */ DiagnosticResultStatus PASS = new DiagnosticResultStatus();
    public static final /* enum */ DiagnosticResultStatus FAIL = new DiagnosticResultStatus();
    public static final /* enum */ DiagnosticResultStatus SKIP = new DiagnosticResultStatus();
    private static final /* synthetic */ DiagnosticResultStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static DiagnosticResultStatus[] values() {
        return (DiagnosticResultStatus[])$VALUES.clone();
    }

    public static DiagnosticResultStatus valueOf(String value) {
        return Enum.valueOf(DiagnosticResultStatus.class, value);
    }

    @NotNull
    public static EnumEntries<DiagnosticResultStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = diagnosticResultStatusArray = new DiagnosticResultStatus[]{DiagnosticResultStatus.UNKNOWN, DiagnosticResultStatus.PASS, DiagnosticResultStatus.FAIL, DiagnosticResultStatus.SKIP};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

