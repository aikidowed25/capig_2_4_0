/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import com.facebook.business.cloudbridge.hub.graphql.data.account.RoleDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0006H\u00c6\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\rH\u00c6\u0003J\t\u0010 \u001a\u00020\rH\u00c6\u0003J]\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u00c6\u0001J\u0013\u0010\"\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020\u0006H\u00d6\u0001J\t\u0010%\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u000e\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016\u00a8\u0006&"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;", "", "id", "", "email", "status", "", "roles", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/RoleDTO;", "tenants", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantDTO;", "isSelf", "", "canBeDeleted", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/List;ZZ)V", "getCanBeDeleted", "()Z", "getEmail", "()Ljava/lang/String;", "getId", "getRoles", "()Ljava/util/List;", "getStatus", "()I", "getTenants", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class UserDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String email;
    private final int status;
    @NotNull
    private final List<RoleDTO> roles;
    @Nullable
    private final List<TenantDTO> tenants;
    private final boolean isSelf;
    private final boolean canBeDeleted;

    public UserDTO(@NotNull String id, @NotNull String email, int status2, @NotNull List<RoleDTO> roles, @Nullable List<TenantDTO> tenants, boolean isSelf, boolean canBeDeleted) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter(roles, (String)"roles");
        this.id = id;
        this.email = email;
        this.status = status2;
        this.roles = roles;
        this.tenants = tenants;
        this.isSelf = isSelf;
        this.canBeDeleted = canBeDeleted;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final List<RoleDTO> getRoles() {
        return this.roles;
    }

    @Nullable
    public final List<TenantDTO> getTenants() {
        return this.tenants;
    }

    public final boolean isSelf() {
        return this.isSelf;
    }

    public final boolean getCanBeDeleted() {
        return this.canBeDeleted;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.email;
    }

    public final int component3() {
        return this.status;
    }

    @NotNull
    public final List<RoleDTO> component4() {
        return this.roles;
    }

    @Nullable
    public final List<TenantDTO> component5() {
        return this.tenants;
    }

    public final boolean component6() {
        return this.isSelf;
    }

    public final boolean component7() {
        return this.canBeDeleted;
    }

    @NotNull
    public final UserDTO copy(@NotNull String id, @NotNull String email, int status2, @NotNull List<RoleDTO> roles, @Nullable List<TenantDTO> tenants, boolean isSelf, boolean canBeDeleted) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter(roles, (String)"roles");
        return new UserDTO(id, email, status2, roles, tenants, isSelf, canBeDeleted);
    }

    public static /* synthetic */ UserDTO copy$default(UserDTO userDTO, String string, String string2, int n, List list, List list2, boolean bl, boolean bl2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = userDTO.id;
        }
        if ((n2 & 2) != 0) {
            string2 = userDTO.email;
        }
        if ((n2 & 4) != 0) {
            n = userDTO.status;
        }
        if ((n2 & 8) != 0) {
            list = userDTO.roles;
        }
        if ((n2 & 0x10) != 0) {
            list2 = userDTO.tenants;
        }
        if ((n2 & 0x20) != 0) {
            bl = userDTO.isSelf;
        }
        if ((n2 & 0x40) != 0) {
            bl2 = userDTO.canBeDeleted;
        }
        return userDTO.copy(string, string2, n, list, list2, bl, bl2);
    }

    @NotNull
    public String toString() {
        return "UserDTO(id=" + this.id + ", email=" + this.email + ", status=" + this.status + ", roles=" + this.roles + ", tenants=" + this.tenants + ", isSelf=" + this.isSelf + ", canBeDeleted=" + this.canBeDeleted + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.email.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.status);
        result2 = result2 * 31 + ((Object)this.roles).hashCode();
        result2 = result2 * 31 + (this.tenants == null ? 0 : ((Object)this.tenants).hashCode());
        result2 = result2 * 31 + Boolean.hashCode(this.isSelf);
        result2 = result2 * 31 + Boolean.hashCode(this.canBeDeleted);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDTO)) {
            return false;
        }
        UserDTO userDTO = (UserDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)userDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)userDTO.email)) {
            return false;
        }
        if (this.status != userDTO.status) {
            return false;
        }
        if (!Intrinsics.areEqual(this.roles, userDTO.roles)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.tenants, userDTO.tenants)) {
            return false;
        }
        if (this.isSelf != userDTO.isSelf) {
            return false;
        }
        return this.canBeDeleted == userDTO.canBeDeleted;
    }
}

