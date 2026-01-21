/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects.migration;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;", "", "(Ljava/lang/String;I)V", "NOT_STARTED", "STARTED", "COMPLETED", "ERROR", "NOT_SELECTED", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class EntityMigrationStatus
extends Enum<EntityMigrationStatus> {
    public static final /* enum */ EntityMigrationStatus NOT_STARTED = new EntityMigrationStatus();
    public static final /* enum */ EntityMigrationStatus STARTED = new EntityMigrationStatus();
    public static final /* enum */ EntityMigrationStatus COMPLETED = new EntityMigrationStatus();
    public static final /* enum */ EntityMigrationStatus ERROR = new EntityMigrationStatus();
    public static final /* enum */ EntityMigrationStatus NOT_SELECTED = new EntityMigrationStatus();
    private static final /* synthetic */ EntityMigrationStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static EntityMigrationStatus[] values() {
        return (EntityMigrationStatus[])$VALUES.clone();
    }

    public static EntityMigrationStatus valueOf(String value) {
        return Enum.valueOf(EntityMigrationStatus.class, value);
    }

    @NotNull
    public static EnumEntries<EntityMigrationStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = entityMigrationStatusArray = new EntityMigrationStatus[]{EntityMigrationStatus.NOT_STARTED, EntityMigrationStatus.STARTED, EntityMigrationStatus.COMPLETED, EntityMigrationStatus.ERROR, EntityMigrationStatus.NOT_SELECTED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

