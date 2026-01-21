/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.db.Column
 *  com.facebook.business.audience.infra.db.SqlDataType
 *  com.facebook.business.audience.infra.db.Table
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.pltv.daos;

import com.facebook.business.audience.infra.db.Column;
import com.facebook.business.audience.infra.db.SqlDataType;
import com.facebook.business.audience.infra.db.Table;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/pltv/daos/PltvTables;", "", "table", "Lcom/facebook/business/audience/infra/db/Table;", "(Ljava/lang/String;ILcom/facebook/business/audience/infra/db/Table;)V", "getTable", "()Lcom/facebook/business/audience/infra/db/Table;", "PLTV_EVENT", "PLTV_AMOUNT", "signals.cloudbridge.v2.pltv.jar-java17"})
public final class PltvTables
extends Enum<PltvTables> {
    @NotNull
    private final Table table;
    public static final /* enum */ PltvTables PLTV_EVENT;
    public static final /* enum */ PltvTables PLTV_AMOUNT;
    private static final /* synthetic */ PltvTables[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private PltvTables(Table table) {
        this.table = table;
    }

    @NotNull
    public final Table getTable() {
        return this.table;
    }

    public static PltvTables[] values() {
        return (PltvTables[])$VALUES.clone();
    }

    public static PltvTables valueOf(String value) {
        return Enum.valueOf(PltvTables.class, value);
    }

    @NotNull
    public static EnumEntries<PltvTables> getEntries() {
        return $ENTRIES;
    }

    static {
        Object[] objectArray = new Column[]{new Column("event_time", SqlDataType.BIGINT, false, 4, null), new Column("event_id", SqlDataType.STRING, false, 4, null), new Column("order_id", SqlDataType.STRING, false, 4, null), new Column("event_name", SqlDataType.STRING, false, 4, null), new Column("external_id", SqlDataType.STRING, false, 4, null), new Column("event_json", SqlDataType.STRING, false, 4, null), new Column("source_id", SqlDataType.STRING, false, 4, null), new Column("data_source_type", SqlDataType.STRING, false, 4, null), new Column("tenant_id", SqlDataType.STRING, false, 4, null), new Column("is_system_event", SqlDataType.STRING, false, 4, null), new Column("request_id", SqlDataType.STRING, false, 4, null), new Column("request_context_json", SqlDataType.STRING, false, 4, null), new Column("processing_time_json", SqlDataType.STRING, false, 4, null)};
        PLTV_EVENT = new PltvTables(new Table("pltv_event", CollectionsKt.listOf((Object[])objectArray), null, 0, 12, null));
        objectArray = new Column[]{new Column("calc_time", SqlDataType.BIGINT, false, 4, null), new Column("external_id", SqlDataType.STRING, false, 4, null), new Column("event_name", SqlDataType.STRING, false, 4, null), new Column("amount", SqlDataType.FLOAT, false, 4, null), new Column("currency", SqlDataType.STRING, false, 4, null)};
        PLTV_AMOUNT = new PltvTables(new Table("pltv_amount", CollectionsKt.listOf((Object[])objectArray), null, 0, 12, null));
        $VALUES = pltvTablesArray = new PltvTables[]{PltvTables.PLTV_EVENT, PltvTables.PLTV_AMOUNT};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

