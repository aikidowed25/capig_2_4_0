/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.controlplane.account.client;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/client/CbRole;", "", "roleName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getRoleName", "()Ljava/lang/String;", "AGENCY_ADMIN", "META_HEADLESS_CLIENT", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class CbRole
extends Enum<CbRole> {
    @NotNull
    private final String roleName;
    public static final /* enum */ CbRole AGENCY_ADMIN = new CbRole("agency-admin");
    public static final /* enum */ CbRole META_HEADLESS_CLIENT = new CbRole("meta-headless-client");
    private static final /* synthetic */ CbRole[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private CbRole(String roleName) {
        this.roleName = roleName;
    }

    @NotNull
    public final String getRoleName() {
        return this.roleName;
    }

    public static CbRole[] values() {
        return (CbRole[])$VALUES.clone();
    }

    public static CbRole valueOf(String value) {
        return Enum.valueOf(CbRole.class, value);
    }

    @NotNull
    public static EnumEntries<CbRole> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = cbRoleArray = new CbRole[]{CbRole.AGENCY_ADMIN, CbRole.META_HEADLESS_CLIENT};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

