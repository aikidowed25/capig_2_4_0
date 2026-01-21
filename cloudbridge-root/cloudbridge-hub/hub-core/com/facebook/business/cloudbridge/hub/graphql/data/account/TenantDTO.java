/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import com.facebook.business.cloudbridge.hub.graphql.data.account.RoleDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantUsageDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.UserDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u00a2\u0006\u0002\u0010\u0013J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\bH\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\u0006H\u00c6\u0003J\t\u0010'\u001a\u00020\bH\u00c6\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u00c6\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nH\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\t\u0010+\u001a\u00020\bH\u00c6\u0003J\t\u0010,\u001a\u00020\bH\u00c6\u0003J\u007f\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\bH\u00c6\u0001J\u0013\u0010.\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00100\u001a\u00020\u0006H\u00d6\u0001J\t\u00101\u001a\u00020\u0003H\u00d6\u0001R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0012\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015\u00a8\u00062"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantDTO;", "", "id", "", "name", "status", "", "canPartnerManage", "", "users", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;", "availableRoles", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/RoleDTO;", "tenantUsage", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantUsageDTO;", "canEditTenantSettingsInUI", "canViewTenantInUI", "canEditTenantUsersInUI", "(Ljava/lang/String;Ljava/lang/String;IZLjava/util/List;Ljava/util/List;Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantUsageDTO;ZZZ)V", "getAvailableRoles", "()Ljava/util/List;", "getCanEditTenantSettingsInUI", "()Z", "getCanEditTenantUsersInUI", "getCanPartnerManage", "getCanViewTenantInUI", "getId", "()Ljava/lang/String;", "getName", "getStatus", "()I", "getTenantUsage", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantUsageDTO;", "getUsers", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    private final int status;
    private final boolean canPartnerManage;
    @Nullable
    private final List<UserDTO> users;
    @Nullable
    private final List<RoleDTO> availableRoles;
    @Nullable
    private final TenantUsageDTO tenantUsage;
    private final boolean canEditTenantSettingsInUI;
    private final boolean canViewTenantInUI;
    private final boolean canEditTenantUsersInUI;

    public TenantDTO(@NotNull String id, @NotNull String name, int status2, boolean canPartnerManage, @Nullable List<UserDTO> users, @Nullable List<RoleDTO> availableRoles, @Nullable TenantUsageDTO tenantUsage, boolean canEditTenantSettingsInUI, boolean canViewTenantInUI, boolean canEditTenantUsersInUI) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this.id = id;
        this.name = name;
        this.status = status2;
        this.canPartnerManage = canPartnerManage;
        this.users = users;
        this.availableRoles = availableRoles;
        this.tenantUsage = tenantUsage;
        this.canEditTenantSettingsInUI = canEditTenantSettingsInUI;
        this.canViewTenantInUI = canViewTenantInUI;
        this.canEditTenantUsersInUI = canEditTenantUsersInUI;
    }

    public /* synthetic */ TenantDTO(String string, String string2, int n, boolean bl, List list, List list2, TenantUsageDTO tenantUsageDTO, boolean bl2, boolean bl3, boolean bl4, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 0x10) != 0) {
            list = null;
        }
        if ((n2 & 0x20) != 0) {
            list2 = null;
        }
        if ((n2 & 0x40) != 0) {
            tenantUsageDTO = null;
        }
        if ((n2 & 0x80) != 0) {
            bl2 = false;
        }
        if ((n2 & 0x100) != 0) {
            bl3 = false;
        }
        if ((n2 & 0x200) != 0) {
            bl4 = false;
        }
        this(string, string2, n, bl, list, list2, tenantUsageDTO, bl2, bl3, bl4);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getStatus() {
        return this.status;
    }

    public final boolean getCanPartnerManage() {
        return this.canPartnerManage;
    }

    @Nullable
    public final List<UserDTO> getUsers() {
        return this.users;
    }

    @Nullable
    public final List<RoleDTO> getAvailableRoles() {
        return this.availableRoles;
    }

    @Nullable
    public final TenantUsageDTO getTenantUsage() {
        return this.tenantUsage;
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

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.status;
    }

    public final boolean component4() {
        return this.canPartnerManage;
    }

    @Nullable
    public final List<UserDTO> component5() {
        return this.users;
    }

    @Nullable
    public final List<RoleDTO> component6() {
        return this.availableRoles;
    }

    @Nullable
    public final TenantUsageDTO component7() {
        return this.tenantUsage;
    }

    public final boolean component8() {
        return this.canEditTenantSettingsInUI;
    }

    public final boolean component9() {
        return this.canViewTenantInUI;
    }

    public final boolean component10() {
        return this.canEditTenantUsersInUI;
    }

    @NotNull
    public final TenantDTO copy(@NotNull String id, @NotNull String name, int status2, boolean canPartnerManage, @Nullable List<UserDTO> users, @Nullable List<RoleDTO> availableRoles, @Nullable TenantUsageDTO tenantUsage, boolean canEditTenantSettingsInUI, boolean canViewTenantInUI, boolean canEditTenantUsersInUI) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return new TenantDTO(id, name, status2, canPartnerManage, users, availableRoles, tenantUsage, canEditTenantSettingsInUI, canViewTenantInUI, canEditTenantUsersInUI);
    }

    public static /* synthetic */ TenantDTO copy$default(TenantDTO tenantDTO, String string, String string2, int n, boolean bl, List list, List list2, TenantUsageDTO tenantUsageDTO, boolean bl2, boolean bl3, boolean bl4, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = tenantDTO.id;
        }
        if ((n2 & 2) != 0) {
            string2 = tenantDTO.name;
        }
        if ((n2 & 4) != 0) {
            n = tenantDTO.status;
        }
        if ((n2 & 8) != 0) {
            bl = tenantDTO.canPartnerManage;
        }
        if ((n2 & 0x10) != 0) {
            list = tenantDTO.users;
        }
        if ((n2 & 0x20) != 0) {
            list2 = tenantDTO.availableRoles;
        }
        if ((n2 & 0x40) != 0) {
            tenantUsageDTO = tenantDTO.tenantUsage;
        }
        if ((n2 & 0x80) != 0) {
            bl2 = tenantDTO.canEditTenantSettingsInUI;
        }
        if ((n2 & 0x100) != 0) {
            bl3 = tenantDTO.canViewTenantInUI;
        }
        if ((n2 & 0x200) != 0) {
            bl4 = tenantDTO.canEditTenantUsersInUI;
        }
        return tenantDTO.copy(string, string2, n, bl, list, list2, tenantUsageDTO, bl2, bl3, bl4);
    }

    @NotNull
    public String toString() {
        return "TenantDTO(id=" + this.id + ", name=" + this.name + ", status=" + this.status + ", canPartnerManage=" + this.canPartnerManage + ", users=" + this.users + ", availableRoles=" + this.availableRoles + ", tenantUsage=" + this.tenantUsage + ", canEditTenantSettingsInUI=" + this.canEditTenantSettingsInUI + ", canViewTenantInUI=" + this.canViewTenantInUI + ", canEditTenantUsersInUI=" + this.canEditTenantUsersInUI + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.name.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.status);
        result2 = result2 * 31 + Boolean.hashCode(this.canPartnerManage);
        result2 = result2 * 31 + (this.users == null ? 0 : ((Object)this.users).hashCode());
        result2 = result2 * 31 + (this.availableRoles == null ? 0 : ((Object)this.availableRoles).hashCode());
        result2 = result2 * 31 + (this.tenantUsage == null ? 0 : this.tenantUsage.hashCode());
        result2 = result2 * 31 + Boolean.hashCode(this.canEditTenantSettingsInUI);
        result2 = result2 * 31 + Boolean.hashCode(this.canViewTenantInUI);
        result2 = result2 * 31 + Boolean.hashCode(this.canEditTenantUsersInUI);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantDTO)) {
            return false;
        }
        TenantDTO tenantDTO = (TenantDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)tenantDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)tenantDTO.name)) {
            return false;
        }
        if (this.status != tenantDTO.status) {
            return false;
        }
        if (this.canPartnerManage != tenantDTO.canPartnerManage) {
            return false;
        }
        if (!Intrinsics.areEqual(this.users, tenantDTO.users)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.availableRoles, tenantDTO.availableRoles)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantUsage, (Object)tenantDTO.tenantUsage)) {
            return false;
        }
        if (this.canEditTenantSettingsInUI != tenantDTO.canEditTenantSettingsInUI) {
            return false;
        }
        if (this.canViewTenantInUI != tenantDTO.canViewTenantInUI) {
            return false;
        }
        return this.canEditTenantUsersInUI == tenantDTO.canEditTenantUsersInUI;
    }
}

