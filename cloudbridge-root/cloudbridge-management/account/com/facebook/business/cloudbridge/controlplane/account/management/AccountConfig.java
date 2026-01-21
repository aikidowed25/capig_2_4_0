/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodel.user.UserStatus
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.management;

import com.facebook.business.cloudbridge.datamodel.user.UserStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\bH\u00c6\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountConfig;", "", "accountId", "", "username", "status", "Lcom/facebook/business/cloudbridge/datamodel/user/UserStatus;", "temporarilyLocked", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/datamodel/user/UserStatus;Z)V", "getAccountId", "()Ljava/lang/String;", "getStatus", "()Lcom/facebook/business/cloudbridge/datamodel/user/UserStatus;", "getTemporarilyLocked", "()Z", "getUsername", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class AccountConfig {
    @NotNull
    private final String accountId;
    @NotNull
    private final String username;
    @NotNull
    private final UserStatus status;
    private final boolean temporarilyLocked;

    public AccountConfig(@NotNull String accountId, @NotNull String username, @NotNull UserStatus status, boolean temporarilyLocked) {
        Intrinsics.checkNotNullParameter((Object)accountId, (String)"accountId");
        Intrinsics.checkNotNullParameter((Object)username, (String)"username");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        this.accountId = accountId;
        this.username = username;
        this.status = status;
        this.temporarilyLocked = temporarilyLocked;
    }

    public /* synthetic */ AccountConfig(String string, String string2, UserStatus userStatus, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        if ((n & 4) != 0) {
            userStatus = UserStatus.ACTIVATED;
        }
        if ((n & 8) != 0) {
            bl = false;
        }
        this(string, string2, userStatus, bl);
    }

    @NotNull
    public final String getAccountId() {
        return this.accountId;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    @NotNull
    public final UserStatus getStatus() {
        return this.status;
    }

    public final boolean getTemporarilyLocked() {
        return this.temporarilyLocked;
    }

    @NotNull
    public final String component1() {
        return this.accountId;
    }

    @NotNull
    public final String component2() {
        return this.username;
    }

    @NotNull
    public final UserStatus component3() {
        return this.status;
    }

    public final boolean component4() {
        return this.temporarilyLocked;
    }

    @NotNull
    public final AccountConfig copy(@NotNull String accountId, @NotNull String username, @NotNull UserStatus status, boolean temporarilyLocked) {
        Intrinsics.checkNotNullParameter((Object)accountId, (String)"accountId");
        Intrinsics.checkNotNullParameter((Object)username, (String)"username");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        return new AccountConfig(accountId, username, status, temporarilyLocked);
    }

    public static /* synthetic */ AccountConfig copy$default(AccountConfig accountConfig, String string, String string2, UserStatus userStatus, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = accountConfig.accountId;
        }
        if ((n & 2) != 0) {
            string2 = accountConfig.username;
        }
        if ((n & 4) != 0) {
            userStatus = accountConfig.status;
        }
        if ((n & 8) != 0) {
            bl = accountConfig.temporarilyLocked;
        }
        return accountConfig.copy(string, string2, userStatus, bl);
    }

    @NotNull
    public String toString() {
        return "AccountConfig(accountId=" + this.accountId + ", username=" + this.username + ", status=" + this.status + ", temporarilyLocked=" + this.temporarilyLocked + ")";
    }

    public int hashCode() {
        int result = this.accountId.hashCode();
        result = result * 31 + this.username.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + Boolean.hashCode(this.temporarilyLocked);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountConfig)) {
            return false;
        }
        AccountConfig accountConfig = (AccountConfig)other;
        if (!Intrinsics.areEqual((Object)this.accountId, (Object)accountConfig.accountId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.username, (Object)accountConfig.username)) {
            return false;
        }
        if (this.status != accountConfig.status) {
            return false;
        }
        return this.temporarilyLocked == accountConfig.temporarilyLocked;
    }

    public AccountConfig() {
        this(null, null, null, false, 15, null);
    }
}

