/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/TenantDataRoutingEnabledStatusDTO;", "", "(Ljava/lang/String;I)V", "ENABLED", "DISABLED", "AGENCY_DOMAIN_NOT_SETUP", "CERTIFICATES_LIMIT_REACHED", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantDataRoutingEnabledStatusDTO
extends Enum<TenantDataRoutingEnabledStatusDTO> {
    public static final /* enum */ TenantDataRoutingEnabledStatusDTO ENABLED = new TenantDataRoutingEnabledStatusDTO();
    public static final /* enum */ TenantDataRoutingEnabledStatusDTO DISABLED = new TenantDataRoutingEnabledStatusDTO();
    public static final /* enum */ TenantDataRoutingEnabledStatusDTO AGENCY_DOMAIN_NOT_SETUP = new TenantDataRoutingEnabledStatusDTO();
    public static final /* enum */ TenantDataRoutingEnabledStatusDTO CERTIFICATES_LIMIT_REACHED = new TenantDataRoutingEnabledStatusDTO();
    private static final /* synthetic */ TenantDataRoutingEnabledStatusDTO[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static TenantDataRoutingEnabledStatusDTO[] values() {
        return (TenantDataRoutingEnabledStatusDTO[])$VALUES.clone();
    }

    public static TenantDataRoutingEnabledStatusDTO valueOf(String value) {
        return Enum.valueOf(TenantDataRoutingEnabledStatusDTO.class, value);
    }

    @NotNull
    public static EnumEntries<TenantDataRoutingEnabledStatusDTO> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = tenantDataRoutingEnabledStatusDTOArray = new TenantDataRoutingEnabledStatusDTO[]{TenantDataRoutingEnabledStatusDTO.ENABLED, TenantDataRoutingEnabledStatusDTO.DISABLED, TenantDataRoutingEnabledStatusDTO.AGENCY_DOMAIN_NOT_SETUP, TenantDataRoutingEnabledStatusDTO.CERTIFICATES_LIMIT_REACHED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

