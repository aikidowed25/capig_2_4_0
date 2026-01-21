/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/DomainManagementStatus;", "", "(Ljava/lang/String;I)V", "NOT_STARTED", "TOKEN_STORED", "DOMAIN_STORED", "SETUP_COMPLETE", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DomainManagementStatus
extends Enum<DomainManagementStatus> {
    public static final /* enum */ DomainManagementStatus NOT_STARTED = new DomainManagementStatus();
    public static final /* enum */ DomainManagementStatus TOKEN_STORED = new DomainManagementStatus();
    public static final /* enum */ DomainManagementStatus DOMAIN_STORED = new DomainManagementStatus();
    public static final /* enum */ DomainManagementStatus SETUP_COMPLETE = new DomainManagementStatus();
    private static final /* synthetic */ DomainManagementStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static DomainManagementStatus[] values() {
        return (DomainManagementStatus[])$VALUES.clone();
    }

    public static DomainManagementStatus valueOf(String value) {
        return Enum.valueOf(DomainManagementStatus.class, value);
    }

    @NotNull
    public static EnumEntries<DomainManagementStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = domainManagementStatusArray = new DomainManagementStatus[]{DomainManagementStatus.NOT_STARTED, DomainManagementStatus.TOKEN_STORED, DomainManagementStatus.DOMAIN_STORED, DomainManagementStatus.SETUP_COMPLETE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

