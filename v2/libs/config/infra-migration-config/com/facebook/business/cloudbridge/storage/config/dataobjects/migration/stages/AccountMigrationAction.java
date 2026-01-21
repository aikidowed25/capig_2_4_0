/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/AccountMigrationAction;", "", "(Ljava/lang/String;I)V", "NEW_ACCOUNT", "MERGE_ACCOUNT", "DUPLICATED_TO_NEW_ACCOUNT", "Companion", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class AccountMigrationAction
extends Enum<AccountMigrationAction> {
    @NotNull
    public static final Companion Companion;
    public static final /* enum */ AccountMigrationAction NEW_ACCOUNT;
    public static final /* enum */ AccountMigrationAction MERGE_ACCOUNT;
    public static final /* enum */ AccountMigrationAction DUPLICATED_TO_NEW_ACCOUNT;
    private static final /* synthetic */ AccountMigrationAction[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static AccountMigrationAction[] values() {
        return (AccountMigrationAction[])$VALUES.clone();
    }

    public static AccountMigrationAction valueOf(String value) {
        return Enum.valueOf(AccountMigrationAction.class, value);
    }

    @NotNull
    public static EnumEntries<AccountMigrationAction> getEntries() {
        return $ENTRIES;
    }

    static {
        NEW_ACCOUNT = new AccountMigrationAction();
        MERGE_ACCOUNT = new AccountMigrationAction();
        DUPLICATED_TO_NEW_ACCOUNT = new AccountMigrationAction();
        $VALUES = accountMigrationActionArray = new AccountMigrationAction[]{AccountMigrationAction.NEW_ACCOUNT, AccountMigrationAction.MERGE_ACCOUNT, AccountMigrationAction.DUPLICATED_TO_NEW_ACCOUNT};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/AccountMigrationAction$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/AccountMigrationAction;", "name", "", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nAccountMigrationAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountMigrationAction.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/AccountMigrationAction$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,12:1\n1#2:13\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final AccountMigrationAction from(@NotNull String name) {
            AccountMigrationAction accountMigrationAction;
            block1: {
                Intrinsics.checkNotNullParameter((Object)name, (String)"name");
                AccountMigrationAction[] accountMigrationActionArray = AccountMigrationAction.values();
                int n = accountMigrationActionArray.length;
                for (int i = 0; i < n; ++i) {
                    AccountMigrationAction accountMigrationAction2;
                    AccountMigrationAction it = accountMigrationAction2 = accountMigrationActionArray[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.name(), (Object)name)) continue;
                    accountMigrationAction = accountMigrationAction2;
                    break block1;
                }
                accountMigrationAction = null;
            }
            return accountMigrationAction;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

