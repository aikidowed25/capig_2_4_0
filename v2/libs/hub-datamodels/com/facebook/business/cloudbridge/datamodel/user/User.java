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
package com.facebook.business.cloudbridge.datamodel.user;

import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.user.UserStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0006H\u00c6\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u000bH\u00c6\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/datamodel/user/User;", "", "id", "", "email", "status", "Lcom/facebook/business/cloudbridge/datamodel/user/UserStatus;", "roles", "", "Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "temporarilyLocked", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/datamodel/user/UserStatus;Ljava/util/List;Z)V", "getEmail", "()Ljava/lang/String;", "getId", "getRoles", "()Ljava/util/List;", "getStatus", "()Lcom/facebook/business/cloudbridge/datamodel/user/UserStatus;", "getTemporarilyLocked", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
public final class User {
    @NotNull
    private final String id;
    @NotNull
    private final String email;
    @NotNull
    private final UserStatus status;
    @NotNull
    private final List<Role> roles;
    private final boolean temporarilyLocked;

    public User(@NotNull String id, @NotNull String email, @NotNull UserStatus status, @NotNull List<? extends Role> roles, boolean temporarilyLocked) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter(roles, (String)"roles");
        this.id = id;
        this.email = email;
        this.status = status;
        this.roles = roles;
        this.temporarilyLocked = temporarilyLocked;
    }

    public /* synthetic */ User(String string, String string2, UserStatus userStatus, List list, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x10) != 0) {
            bl = false;
        }
        this(string, string2, userStatus, list, bl);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final UserStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final List<Role> getRoles() {
        return this.roles;
    }

    public final boolean getTemporarilyLocked() {
        return this.temporarilyLocked;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.email;
    }

    @NotNull
    public final UserStatus component3() {
        return this.status;
    }

    @NotNull
    public final List<Role> component4() {
        return this.roles;
    }

    public final boolean component5() {
        return this.temporarilyLocked;
    }

    @NotNull
    public final User copy(@NotNull String id, @NotNull String email, @NotNull UserStatus status, @NotNull List<? extends Role> roles, boolean temporarilyLocked) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter(roles, (String)"roles");
        return new User(id, email, status, roles, temporarilyLocked);
    }

    public static /* synthetic */ User copy$default(User user, String string, String string2, UserStatus userStatus, List list, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = user.id;
        }
        if ((n & 2) != 0) {
            string2 = user.email;
        }
        if ((n & 4) != 0) {
            userStatus = user.status;
        }
        if ((n & 8) != 0) {
            list = user.roles;
        }
        if ((n & 0x10) != 0) {
            bl = user.temporarilyLocked;
        }
        return user.copy(string, string2, userStatus, list, bl);
    }

    @NotNull
    public String toString() {
        return "User(id=" + this.id + ", email=" + this.email + ", status=" + this.status + ", roles=" + this.roles + ", temporarilyLocked=" + this.temporarilyLocked + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.email.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + ((Object)this.roles).hashCode();
        result = result * 31 + Boolean.hashCode(this.temporarilyLocked);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof User)) {
            return false;
        }
        User user = (User)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)user.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)user.email)) {
            return false;
        }
        if (this.status != user.status) {
            return false;
        }
        if (!Intrinsics.areEqual(this.roles, user.roles)) {
            return false;
        }
        return this.temporarilyLocked == user.temporarilyLocked;
    }
}

