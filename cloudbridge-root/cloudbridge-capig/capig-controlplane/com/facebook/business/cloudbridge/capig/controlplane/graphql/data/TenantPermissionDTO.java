/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/TenantPermissionDTO;", "", "canEditTenantSettingsInUI", "", "canViewTenantInUI", "canEditTenantUsersInUI", "(ZZZ)V", "getCanEditTenantSettingsInUI", "()Z", "getCanEditTenantUsersInUI", "getCanViewTenantInUI", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class TenantPermissionDTO {
    private final boolean canEditTenantSettingsInUI;
    private final boolean canViewTenantInUI;
    private final boolean canEditTenantUsersInUI;

    public TenantPermissionDTO(boolean canEditTenantSettingsInUI, boolean canViewTenantInUI, boolean canEditTenantUsersInUI) {
        this.canEditTenantSettingsInUI = canEditTenantSettingsInUI;
        this.canViewTenantInUI = canViewTenantInUI;
        this.canEditTenantUsersInUI = canEditTenantUsersInUI;
    }

    public /* synthetic */ TenantPermissionDTO(boolean bl, boolean bl2, boolean bl3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            bl2 = false;
        }
        if ((n & 4) != 0) {
            bl3 = false;
        }
        this(bl, bl2, bl3);
    }

    public final boolean getCanEditTenantSettingsInUI() {
        return this.canEditTenantSettingsInUI;
    }

    public final boolean getCanViewTenantInUI() {
        return this.canViewTenantInUI;
    }

    public final boolean getCanEditTenantUsersInUI() {
        return this.canEditTenantUsersInUI;
    }

    public final boolean component1() {
        return this.canEditTenantSettingsInUI;
    }

    public final boolean component2() {
        return this.canViewTenantInUI;
    }

    public final boolean component3() {
        return this.canEditTenantUsersInUI;
    }

    @NotNull
    public final TenantPermissionDTO copy(boolean canEditTenantSettingsInUI, boolean canViewTenantInUI, boolean canEditTenantUsersInUI) {
        return new TenantPermissionDTO(canEditTenantSettingsInUI, canViewTenantInUI, canEditTenantUsersInUI);
    }

    public static /* synthetic */ TenantPermissionDTO copy$default(TenantPermissionDTO tenantPermissionDTO, boolean bl, boolean bl2, boolean bl3, int n, Object object) {
        if ((n & 1) != 0) {
            bl = tenantPermissionDTO.canEditTenantSettingsInUI;
        }
        if ((n & 2) != 0) {
            bl2 = tenantPermissionDTO.canViewTenantInUI;
        }
        if ((n & 4) != 0) {
            bl3 = tenantPermissionDTO.canEditTenantUsersInUI;
        }
        return tenantPermissionDTO.copy(bl, bl2, bl3);
    }

    @NotNull
    public String toString() {
        return "TenantPermissionDTO(canEditTenantSettingsInUI=" + this.canEditTenantSettingsInUI + ", canViewTenantInUI=" + this.canViewTenantInUI + ", canEditTenantUsersInUI=" + this.canEditTenantUsersInUI + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.canEditTenantSettingsInUI);
        result = result * 31 + Boolean.hashCode(this.canViewTenantInUI);
        result = result * 31 + Boolean.hashCode(this.canEditTenantUsersInUI);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantPermissionDTO)) {
            return false;
        }
        TenantPermissionDTO tenantPermissionDTO = (TenantPermissionDTO)other;
        if (this.canEditTenantSettingsInUI != tenantPermissionDTO.canEditTenantSettingsInUI) {
            return false;
        }
        if (this.canViewTenantInUI != tenantPermissionDTO.canViewTenantInUI) {
            return false;
        }
        return this.canEditTenantUsersInUI == tenantPermissionDTO.canEditTenantUsersInUI;
    }

    public TenantPermissionDTO() {
        this(false, false, false, 7, null);
    }
}

