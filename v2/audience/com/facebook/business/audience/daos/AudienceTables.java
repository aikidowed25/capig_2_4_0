/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.db.Column
 *  com.facebook.business.audience.infra.db.PartitionKey
 *  com.facebook.business.audience.infra.db.SqlDataType
 *  com.facebook.business.audience.infra.db.Table
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.daos;

import com.facebook.business.audience.infra.db.Column;
import com.facebook.business.audience.infra.db.PartitionKey;
import com.facebook.business.audience.infra.db.SqlDataType;
import com.facebook.business.audience.infra.db.Table;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/audience/daos/AudienceTables;", "", "table", "Lcom/facebook/business/audience/infra/db/Table;", "(Ljava/lang/String;ILcom/facebook/business/audience/infra/db/Table;)V", "getTable", "()Lcom/facebook/business/audience/infra/db/Table;", "getColumnNames", "", "", "getPartitioningClause", "getTableName", "SGW_ENTITY_ID_MAPPINGS", "SGW_LAST_UPDATED", "AUDIENCE_SNAPSHOT", "AUDIENCE_SNAPSHOT_LATEST", "AUDIENCE_DELTA", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceTables
extends Enum<AudienceTables> {
    @NotNull
    private final Table table;
    public static final /* enum */ AudienceTables SGW_ENTITY_ID_MAPPINGS;
    public static final /* enum */ AudienceTables SGW_LAST_UPDATED;
    public static final /* enum */ AudienceTables AUDIENCE_SNAPSHOT;
    public static final /* enum */ AudienceTables AUDIENCE_SNAPSHOT_LATEST;
    public static final /* enum */ AudienceTables AUDIENCE_DELTA;
    private static final /* synthetic */ AudienceTables[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private AudienceTables(Table table) {
        this.table = table;
    }

    @NotNull
    public final Table getTable() {
        return this.table;
    }

    @NotNull
    public final String getTableName() {
        return this.table.getName();
    }

    @NotNull
    public final List<String> getColumnNames() {
        return this.table.getColumnNames();
    }

    @NotNull
    public final String getPartitioningClause() {
        return this.table.getPartitioningClause();
    }

    public static AudienceTables[] values() {
        return (AudienceTables[])$VALUES.clone();
    }

    public static AudienceTables valueOf(String value) {
        return Enum.valueOf(AudienceTables.class, value);
    }

    @NotNull
    public static EnumEntries<AudienceTables> getEntries() {
        return $ENTRIES;
    }

    static {
        Object[] objectArray = new Column[]{new Column("store_id", SqlDataType.STRING, false, 4, null), new Column("data_key", SqlDataType.STRING, false, 4, null), new Column("sgw_entity_id", SqlDataType.STRING, false, 4, null), new Column("last_used", SqlDataType.BIGINT, false, 4, null)};
        List list = CollectionsKt.listOf((Object[])objectArray);
        objectArray = new PartitionKey[]{new PartitionKey("store_id", null, 2, null), new PartitionKey("data_key", Integer.valueOf(100))};
        SGW_ENTITY_ID_MAPPINGS = new AudienceTables(new Table("sgw_entity_id_mappings", list, CollectionsKt.listOf((Object[])objectArray), 0, 8, null));
        objectArray = new Column[]{new Column("store_id", SqlDataType.STRING, false, 4, null), new Column("sgw_entity_id", SqlDataType.STRING, false, 4, null), new Column("last_updated", SqlDataType.BIGINT, false, 4, null)};
        List list2 = CollectionsKt.listOf((Object[])objectArray);
        objectArray = new PartitionKey[]{new PartitionKey("store_id", null, 2, null), new PartitionKey("sgw_entity_id", Integer.valueOf(100))};
        SGW_LAST_UPDATED = new AudienceTables(new Table("sgw_last_updated", list2, CollectionsKt.listOf((Object[])objectArray), 0, 8, null));
        objectArray = new Column[]{new Column("store_id", SqlDataType.STRING, false, 4, null), new Column("rule_id", SqlDataType.STRING, false, 4, null), new Column("sgw_entity_id", SqlDataType.STRING, false, 4, null), new Column("data_key", SqlDataType.STRING, false, 4, null), new Column("email", SqlDataType.STRING, false, 4, null), new Column("phone", SqlDataType.STRING, false, 4, null), new Column("madid", SqlDataType.STRING, false, 4, null), new Column("first_name", SqlDataType.STRING, false, 4, null), new Column("last_name", SqlDataType.STRING, false, 4, null), new Column("first_initial", SqlDataType.STRING, false, 4, null), new Column("zip_code", SqlDataType.STRING, false, 4, null), new Column("city", SqlDataType.STRING, false, 4, null), new Column("state", SqlDataType.STRING, false, 4, null), new Column("country", SqlDataType.STRING, false, 4, null), new Column("birth_year", SqlDataType.INT, false, 4, null), new Column("birth_month", SqlDataType.INT, false, 4, null), new Column("birth_day", SqlDataType.INT, false, 4, null), new Column("gender", SqlDataType.STRING, false, 4, null), new Column("client_session_id", SqlDataType.STRING, false, 4, null), new Column("external_id", SqlDataType.STRING, false, 4, null), new Column("event_name", SqlDataType.STRING, false, 4, null), new Column("ds", SqlDataType.STRING, false, 4, null), new Column("last_updated", SqlDataType.BIGINT, false, 4, null)};
        AUDIENCE_SNAPSHOT = new AudienceTables(new Table("audience_snapshot", CollectionsKt.listOf((Object[])objectArray), CollectionsKt.listOf((Object)new PartitionKey("rule_id", null, 2, null)), 0, 8, null));
        objectArray = new Column[]{new Column("store_id", SqlDataType.STRING, false, 4, null), new Column("rule_id", SqlDataType.STRING, false, 4, null), new Column("sgw_entity_id", SqlDataType.STRING, false, 4, null), new Column("data_key", SqlDataType.STRING, false, 4, null), new Column("email", SqlDataType.STRING, false, 4, null), new Column("phone", SqlDataType.STRING, false, 4, null), new Column("madid", SqlDataType.STRING, false, 4, null), new Column("first_name", SqlDataType.STRING, false, 4, null), new Column("last_name", SqlDataType.STRING, false, 4, null), new Column("first_initial", SqlDataType.STRING, false, 4, null), new Column("zip_code", SqlDataType.STRING, false, 4, null), new Column("city", SqlDataType.STRING, false, 4, null), new Column("state", SqlDataType.STRING, false, 4, null), new Column("country", SqlDataType.STRING, false, 4, null), new Column("birth_year", SqlDataType.INT, false, 4, null), new Column("birth_month", SqlDataType.INT, false, 4, null), new Column("birth_day", SqlDataType.INT, false, 4, null), new Column("gender", SqlDataType.STRING, false, 4, null), new Column("client_session_id", SqlDataType.STRING, false, 4, null), new Column("external_id", SqlDataType.STRING, false, 4, null), new Column("event_name", SqlDataType.STRING, false, 4, null), new Column("ds", SqlDataType.STRING, false, 4, null), new Column("last_updated", SqlDataType.BIGINT, false, 4, null)};
        AUDIENCE_SNAPSHOT_LATEST = new AudienceTables(new Table("audience_snapshot_latest", CollectionsKt.listOf((Object[])objectArray), CollectionsKt.listOf((Object)new PartitionKey("rule_id", null, 2, null)), 0, 8, null));
        objectArray = new Column[]{new Column("store_id", SqlDataType.STRING, false, 4, null), new Column("rule_id", SqlDataType.STRING, false, 4, null), new Column("sgw_entity_id", SqlDataType.STRING, false, 4, null), new Column("data_key", SqlDataType.STRING, false, 4, null), new Column("email", SqlDataType.STRING, false, 4, null), new Column("phone", SqlDataType.STRING, false, 4, null), new Column("madid", SqlDataType.STRING, false, 4, null), new Column("first_name", SqlDataType.STRING, false, 4, null), new Column("last_name", SqlDataType.STRING, false, 4, null), new Column("first_initial", SqlDataType.STRING, false, 4, null), new Column("zip_code", SqlDataType.STRING, false, 4, null), new Column("city", SqlDataType.STRING, false, 4, null), new Column("state", SqlDataType.STRING, false, 4, null), new Column("country", SqlDataType.STRING, false, 4, null), new Column("birth_year", SqlDataType.INT, false, 4, null), new Column("birth_month", SqlDataType.INT, false, 4, null), new Column("birth_day", SqlDataType.INT, false, 4, null), new Column("gender", SqlDataType.STRING, false, 4, null), new Column("client_session_id", SqlDataType.STRING, false, 4, null), new Column("external_id", SqlDataType.STRING, false, 4, null), new Column("event_name", SqlDataType.STRING, false, 4, null), new Column("ds", SqlDataType.STRING, false, 4, null), new Column("created_on", SqlDataType.BIGINT, false, 4, null), new Column("action", SqlDataType.STRING, false, 4, null)};
        List list3 = CollectionsKt.listOf((Object[])objectArray);
        objectArray = new PartitionKey[]{new PartitionKey("rule_id", null, 2, null), new PartitionKey("action", Integer.valueOf(100))};
        AUDIENCE_DELTA = new AudienceTables(new Table("audience_delta", list3, CollectionsKt.listOf((Object[])objectArray), 0, 8, null));
        $VALUES = audienceTablesArray = new AudienceTables[]{AudienceTables.SGW_ENTITY_ID_MAPPINGS, AudienceTables.SGW_LAST_UPDATED, AudienceTables.AUDIENCE_SNAPSHOT, AudienceTables.AUDIENCE_SNAPSHOT_LATEST, AudienceTables.AUDIENCE_DELTA};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

