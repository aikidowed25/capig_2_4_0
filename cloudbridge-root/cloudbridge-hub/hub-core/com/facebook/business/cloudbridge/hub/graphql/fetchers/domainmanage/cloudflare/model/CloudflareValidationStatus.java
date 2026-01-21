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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareValidationStatus;", "", "(Ljava/lang/String;I)V", "SUCCESS", "WEBSITE_NOT_ACTIVE", "TOKEN_NOT_VALID", "ENCRYPTION_MODE_NOT_FULL", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareValidationStatus
extends Enum<CloudflareValidationStatus> {
    public static final /* enum */ CloudflareValidationStatus SUCCESS = new CloudflareValidationStatus();
    public static final /* enum */ CloudflareValidationStatus WEBSITE_NOT_ACTIVE = new CloudflareValidationStatus();
    public static final /* enum */ CloudflareValidationStatus TOKEN_NOT_VALID = new CloudflareValidationStatus();
    public static final /* enum */ CloudflareValidationStatus ENCRYPTION_MODE_NOT_FULL = new CloudflareValidationStatus();
    private static final /* synthetic */ CloudflareValidationStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static CloudflareValidationStatus[] values() {
        return (CloudflareValidationStatus[])$VALUES.clone();
    }

    public static CloudflareValidationStatus valueOf(String value) {
        return Enum.valueOf(CloudflareValidationStatus.class, value);
    }

    @NotNull
    public static EnumEntries<CloudflareValidationStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = cloudflareValidationStatusArray = new CloudflareValidationStatus[]{CloudflareValidationStatus.SUCCESS, CloudflareValidationStatus.WEBSITE_NOT_ACTIVE, CloudflareValidationStatus.TOKEN_NOT_VALID, CloudflareValidationStatus.ENCRYPTION_MODE_NOT_FULL};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

