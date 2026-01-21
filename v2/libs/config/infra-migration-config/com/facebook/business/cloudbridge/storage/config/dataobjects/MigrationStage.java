/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MigrationStage;", "", "(Ljava/lang/String;I)V", "canUpdateSelection", "", "CLIENT_CREDENTIALS_STORED", "INSTANCE_DATA_FETCH_COMPLETED", "INSTANCE_DATA_SELECTED_FOR_MIGRATION", "DUPLICATES_HANDLING_COMPLETED", "BACKUP", "RESTORE", "DOMAIN_MIGRATION", "MIGRATION_COMPLETE", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class MigrationStage
extends Enum<MigrationStage> {
    public static final /* enum */ MigrationStage CLIENT_CREDENTIALS_STORED = new MigrationStage();
    public static final /* enum */ MigrationStage INSTANCE_DATA_FETCH_COMPLETED = new MigrationStage();
    public static final /* enum */ MigrationStage INSTANCE_DATA_SELECTED_FOR_MIGRATION = new MigrationStage();
    public static final /* enum */ MigrationStage DUPLICATES_HANDLING_COMPLETED = new MigrationStage();
    public static final /* enum */ MigrationStage BACKUP = new MigrationStage();
    public static final /* enum */ MigrationStage RESTORE = new MigrationStage();
    public static final /* enum */ MigrationStage DOMAIN_MIGRATION = new MigrationStage();
    public static final /* enum */ MigrationStage MIGRATION_COMPLETE = new MigrationStage();
    private static final /* synthetic */ MigrationStage[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public final boolean canUpdateSelection() {
        return this != MIGRATION_COMPLETE && this != RESTORE;
    }

    public static MigrationStage[] values() {
        return (MigrationStage[])$VALUES.clone();
    }

    public static MigrationStage valueOf(String value) {
        return Enum.valueOf(MigrationStage.class, value);
    }

    @NotNull
    public static EnumEntries<MigrationStage> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = migrationStageArray = new MigrationStage[]{MigrationStage.CLIENT_CREDENTIALS_STORED, MigrationStage.INSTANCE_DATA_FETCH_COMPLETED, MigrationStage.INSTANCE_DATA_SELECTED_FOR_MIGRATION, MigrationStage.DUPLICATES_HANDLING_COMPLETED, MigrationStage.BACKUP, MigrationStage.RESTORE, MigrationStage.DOMAIN_MIGRATION, MigrationStage.MIGRATION_COMPLETE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

