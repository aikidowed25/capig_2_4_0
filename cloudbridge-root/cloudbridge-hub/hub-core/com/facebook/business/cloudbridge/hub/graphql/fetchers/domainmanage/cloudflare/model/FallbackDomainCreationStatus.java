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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/FallbackDomainCreationStatus;", "", "(Ljava/lang/String;I)V", "SUCCESS", "FALLBACK_DOMAIN_NOT_CREATED", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class FallbackDomainCreationStatus
extends Enum<FallbackDomainCreationStatus> {
    public static final /* enum */ FallbackDomainCreationStatus SUCCESS = new FallbackDomainCreationStatus();
    public static final /* enum */ FallbackDomainCreationStatus FALLBACK_DOMAIN_NOT_CREATED = new FallbackDomainCreationStatus();
    private static final /* synthetic */ FallbackDomainCreationStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static FallbackDomainCreationStatus[] values() {
        return (FallbackDomainCreationStatus[])$VALUES.clone();
    }

    public static FallbackDomainCreationStatus valueOf(String value) {
        return Enum.valueOf(FallbackDomainCreationStatus.class, value);
    }

    @NotNull
    public static EnumEntries<FallbackDomainCreationStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = fallbackDomainCreationStatusArray = new FallbackDomainCreationStatus[]{FallbackDomainCreationStatus.SUCCESS, FallbackDomainCreationStatus.FALLBACK_DOMAIN_NOT_CREATED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

