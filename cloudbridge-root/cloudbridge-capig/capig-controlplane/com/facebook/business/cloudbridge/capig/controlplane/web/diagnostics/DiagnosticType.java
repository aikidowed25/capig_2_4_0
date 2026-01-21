/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/DiagnosticType;", "", "label", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "EVENT", "SYSTEM", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DiagnosticType
extends Enum<DiagnosticType> {
    @NotNull
    private final String label;
    public static final /* enum */ DiagnosticType EVENT = new DiagnosticType("EVENT");
    public static final /* enum */ DiagnosticType SYSTEM = new DiagnosticType("SYSTEM");
    private static final /* synthetic */ DiagnosticType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private DiagnosticType(String label) {
        this.label = label;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public static DiagnosticType[] values() {
        return (DiagnosticType[])$VALUES.clone();
    }

    public static DiagnosticType valueOf(String value) {
        return Enum.valueOf(DiagnosticType.class, value);
    }

    @NotNull
    public static EnumEntries<DiagnosticType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = diagnosticTypeArray = new DiagnosticType[]{DiagnosticType.EVENT, DiagnosticType.SYSTEM};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

