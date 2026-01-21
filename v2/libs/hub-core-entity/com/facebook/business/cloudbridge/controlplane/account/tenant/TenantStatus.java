/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.controlplane.account.tenant;

import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

public enum TenantStatus {
    ACTIVE(0),
    PENDING_CONFIGURATION(1),
    DEACTIVATED(2);

    public final int status;

    private TenantStatus(int value) {
        this.status = value;
    }

    @NotNull
    public static TenantStatus fromInt(int value) {
        return Arrays.stream(TenantStatus.values()).filter(s -> s.status == value).findFirst().orElseThrow();
    }

    public static boolean isValidStatus(int status) {
        return Arrays.stream(TenantStatus.values()).anyMatch(s -> s.status == status);
    }
}

