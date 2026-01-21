/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.datamodel.role;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;", "", "action", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getChildActions", "", "ADMIN", "MANAGE", "VIEW", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
public final class RoleAction
extends Enum<RoleAction> {
    @NotNull
    private final String action;
    public static final /* enum */ RoleAction ADMIN = new RoleAction("admin");
    public static final /* enum */ RoleAction MANAGE = new RoleAction("manage");
    public static final /* enum */ RoleAction VIEW = new RoleAction("view");
    private static final /* synthetic */ RoleAction[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private RoleAction(String action) {
        this.action = action;
    }

    @NotNull
    public final String getAction() {
        return this.action;
    }

    @NotNull
    public final List<RoleAction> getChildActions() {
        return switch (WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1 -> {
                RoleAction[] var1_1 = new RoleAction[]{MANAGE, VIEW};
                yield CollectionsKt.listOf((Object[])var1_1);
            }
            case 2 -> CollectionsKt.listOf((Object)((Object)VIEW));
            case 3 -> CollectionsKt.emptyList();
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    public static RoleAction[] values() {
        return (RoleAction[])$VALUES.clone();
    }

    public static RoleAction valueOf(String value) {
        return Enum.valueOf(RoleAction.class, value);
    }

    @NotNull
    public static EnumEntries<RoleAction> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = roleActionArray = new RoleAction[]{RoleAction.ADMIN, RoleAction.MANAGE, RoleAction.VIEW};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[RoleAction.values().length];
            try {
                nArray[RoleAction.ADMIN.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[RoleAction.MANAGE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[RoleAction.VIEW.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

