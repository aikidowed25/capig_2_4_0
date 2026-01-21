/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.pltv.daos.query;

import com.facebook.business.pltv.daos.PltvTables;
import com.facebook.business.pltv.vos.PltvAmount;
import com.facebook.business.pltv.vos.PltvEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0004\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/pltv/daos/query/PltvQuery;", "", "()V", "insertPltvAmount", "", "pltvAmount", "Lcom/facebook/business/pltv/vos/PltvAmount;", "insertPltvEvent", "pltvEvent", "Lcom/facebook/business/pltv/vos/PltvEvent;", "joinValuesToEvents", "signals.cloudbridge.v2.pltv.jar-java17"})
public final class PltvQuery {
    @NotNull
    public static final PltvQuery INSTANCE = new PltvQuery();

    private PltvQuery() {
    }

    @NotNull
    public final String insertPltvEvent(@NotNull PltvEvent pltvEvent) {
        Intrinsics.checkNotNullParameter((Object)pltvEvent, (String)"pltvEvent");
        return StringsKt.trimIndent((String)("\n           INSERT INTO " + PltvTables.PLTV_EVENT.getTable().getName() + " (\n               event_time,\n               event_id,\n               order_id,\n               event_name,\n               external_id,\n               event_json,\n\n               source_id,\n               data_source_type,\n               tenant_id,\n               request_id\n           ) VALUES (\n               " + pltvEvent.getEventTime() + ",\n               '" + pltvEvent.getEventId() + "',\n               '" + pltvEvent.getOrderId() + "',\n               '" + pltvEvent.getEventName() + "',\n               '" + pltvEvent.getExternalId() + "',\n               '" + pltvEvent.getEventJson() + "',\n\n               '" + pltvEvent.getSourceId() + "',\n               '" + pltvEvent.getDataSourceType() + "',\n               '" + pltvEvent.getTenantId() + "',\n               '" + pltvEvent.getRequestId() + "'\n           )\n           "));
    }

    @NotNull
    public final String insertPltvAmount(@NotNull PltvAmount pltvAmount) {
        Intrinsics.checkNotNullParameter((Object)pltvAmount, (String)"pltvAmount");
        return StringsKt.trimIndent((String)("\n           INSERT INTO " + PltvTables.PLTV_AMOUNT.getTable().getName() + " (\n               calc_time,\n               external_id,\n               event_name,\n               amount,\n               currency\n           ) VALUES (\n               " + pltvAmount.getCalcTime() + ",\n               '" + pltvAmount.getExternalId() + "',\n               '" + pltvAmount.getEventName() + "',\n               " + pltvAmount.getAmount() + ",\n               '" + pltvAmount.getCurrency() + "'\n           )\n           "));
    }

    @NotNull
    public final String joinValuesToEvents() {
        return StringsKt.trimIndent((String)("\n           SELECT\n               event.event_time as event_time,\n               event.event_id as event_id,\n               event.order_id as event_order_id,\n               event.external_id as event_external_id,\n               event.event_json as event_json,\n               event.event_name as event_name,\n\n               event.source_id as event_source_id,\n               event.data_source_type as event_data_source_type,\n               event.tenant_id as event_tenant_id,\n               event.request_id as event_request_id,\n\n               amount.calc_time as pltv_time,\n               amount.external_id as pltv_external_id,\n               amount.event_name as pltv_event_name,\n               amount.amount as pltv_amount,\n               amount.currency as pltv_currency\n           FROM " + PltvTables.PLTV_AMOUNT.getTable().getName() + " amount\n           INNER JOIN " + PltvTables.PLTV_EVENT.getTable().getName() + " event ON\n               event.external_id = amount.external_id\n           "));
    }
}

