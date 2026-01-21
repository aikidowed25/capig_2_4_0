/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.controlplane.account;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AccountRole;", "", "role", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getRole", "()Ljava/lang/String;", "ADMIN", "USER", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class AccountRole
extends Enum<AccountRole> {
    @NotNull
    private final String role;
    public static final /* enum */ AccountRole ADMIN = new AccountRole("ADMIN");
    public static final /* enum */ AccountRole USER = new AccountRole("USER");
    private static final /* synthetic */ AccountRole[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private AccountRole(String role) {
        this.role = role;
    }

    @NotNull
    public final String getRole() {
        return this.role;
    }

    public static AccountRole[] values() {
        return (AccountRole[])$VALUES.clone();
    }

    public static AccountRole valueOf(String value) {
        return Enum.valueOf(AccountRole.class, value);
    }

    @NotNull
    public static EnumEntries<AccountRole> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = accountRoleArray = new AccountRole[]{AccountRole.ADMIN, AccountRole.USER};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

