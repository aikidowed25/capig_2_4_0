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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/DiagnosticChannel;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DIAGNOSTICS", "MESSAGE_CENTER", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DiagnosticChannel
extends Enum<DiagnosticChannel> {
    @NotNull
    private final String value;
    public static final /* enum */ DiagnosticChannel DIAGNOSTICS = new DiagnosticChannel("diagnostics");
    public static final /* enum */ DiagnosticChannel MESSAGE_CENTER = new DiagnosticChannel("message center");
    private static final /* synthetic */ DiagnosticChannel[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private DiagnosticChannel(String value) {
        this.value = value;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public static DiagnosticChannel[] values() {
        return (DiagnosticChannel[])$VALUES.clone();
    }

    public static DiagnosticChannel valueOf(String value) {
        return Enum.valueOf(DiagnosticChannel.class, value);
    }

    @NotNull
    public static EnumEntries<DiagnosticChannel> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = diagnosticChannelArray = new DiagnosticChannel[]{DiagnosticChannel.DIAGNOSTICS, DiagnosticChannel.MESSAGE_CENTER};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

