/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.daos.query;

import com.facebook.business.audience.daos.AudienceTables;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t\u00a8\u0006\n"}, d2={"Lcom/facebook/business/audience/daos/query/AudienceDataDeletionQuery;", "", "()V", "deleteDataByStoreIdQuery", "", "tableName", "storeId", "deleteOldDataQuery", "beforeTime", "", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceDataDeletionQuery {
    @NotNull
    public static final AudienceDataDeletionQuery INSTANCE = new AudienceDataDeletionQuery();

    private AudienceDataDeletionQuery() {
    }

    @NotNull
    public final String deleteOldDataQuery(@NotNull String tableName, long beforeTime) {
        String string;
        Intrinsics.checkNotNullParameter((Object)tableName, (String)"tableName");
        String string2 = tableName;
        if (Intrinsics.areEqual((Object)string2, (Object)AudienceTables.SGW_ENTITY_ID_MAPPINGS.getTable().getName())) {
            string = "last_used";
        } else if (Intrinsics.areEqual((Object)string2, (Object)AudienceTables.SGW_LAST_UPDATED.getTable().getName())) {
            string = "last_updated";
        } else if (Intrinsics.areEqual((Object)string2, (Object)AudienceTables.AUDIENCE_SNAPSHOT.getTable().getName())) {
            string = "last_updated";
        } else if (Intrinsics.areEqual((Object)string2, (Object)AudienceTables.AUDIENCE_SNAPSHOT_LATEST.getTable().getName())) {
            string = "last_updated";
        } else if (Intrinsics.areEqual((Object)string2, (Object)AudienceTables.AUDIENCE_DELTA.getTable().getName())) {
            string = "created_on";
        } else {
            throw new IllegalArgumentException("Invalid table name: " + tableName);
        }
        String timeParameter = string;
        return "DELETE FROM " + tableName + " WHERE " + timeParameter + " < " + beforeTime;
    }

    @NotNull
    public final String deleteDataByStoreIdQuery(@NotNull String tableName, @NotNull String storeId) {
        Intrinsics.checkNotNullParameter((Object)tableName, (String)"tableName");
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        return "DELETE FROM " + tableName + " WHERE store_id = '" + storeId + "'";
    }
}

