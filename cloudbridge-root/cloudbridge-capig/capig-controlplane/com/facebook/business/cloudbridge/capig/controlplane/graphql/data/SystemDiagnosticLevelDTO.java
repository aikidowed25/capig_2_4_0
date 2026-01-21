/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/SystemDiagnosticLevelDTO;", "", "(Ljava/lang/String;I)V", "NONE", "GOOD", "WARNING", "CRITICAL", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class SystemDiagnosticLevelDTO
extends Enum<SystemDiagnosticLevelDTO> {
    public static final /* enum */ SystemDiagnosticLevelDTO NONE = new SystemDiagnosticLevelDTO();
    public static final /* enum */ SystemDiagnosticLevelDTO GOOD = new SystemDiagnosticLevelDTO();
    public static final /* enum */ SystemDiagnosticLevelDTO WARNING = new SystemDiagnosticLevelDTO();
    public static final /* enum */ SystemDiagnosticLevelDTO CRITICAL = new SystemDiagnosticLevelDTO();
    private static final /* synthetic */ SystemDiagnosticLevelDTO[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static SystemDiagnosticLevelDTO[] values() {
        return (SystemDiagnosticLevelDTO[])$VALUES.clone();
    }

    public static SystemDiagnosticLevelDTO valueOf(String value) {
        return Enum.valueOf(SystemDiagnosticLevelDTO.class, value);
    }

    @NotNull
    public static EnumEntries<SystemDiagnosticLevelDTO> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = systemDiagnosticLevelDTOArray = new SystemDiagnosticLevelDTO[]{SystemDiagnosticLevelDTO.NONE, SystemDiagnosticLevelDTO.GOOD, SystemDiagnosticLevelDTO.WARNING, SystemDiagnosticLevelDTO.CRITICAL};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

