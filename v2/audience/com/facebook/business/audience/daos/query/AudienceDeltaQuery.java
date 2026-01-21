/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.daos.query;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/audience/daos/query/AudienceDeltaQuery;", "", "()V", "audienceDataFields", "", "", "getAudienceDataFields", "()Ljava/util/List;", "deltaFields", "identificationFields", "generateDeltaInsertFieldList", "generateDeltaSelectFieldList", "changeType", "getClearAudienceSnapshotQuery", "storeId", "getDeltaAddChangeQuery", "getDeltaRemoveChangeQuery", "getSyncSnapshotWithLatestQuery", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceDeltaQuery {
    @NotNull
    public static final AudienceDeltaQuery INSTANCE = new AudienceDeltaQuery();
    @NotNull
    private static final List<String> audienceDataFields;
    @NotNull
    private static final List<String> identificationFields;
    @NotNull
    private static final List<String> deltaFields;

    private AudienceDeltaQuery() {
    }

    @NotNull
    public final List<String> getAudienceDataFields() {
        return audienceDataFields;
    }

    @NotNull
    public final String generateDeltaInsertFieldList() {
        return CollectionsKt.joinToString$default((Iterable)deltaFields, (CharSequence)",\n            ", null, null, (int)0, null, null, (int)62, null);
    }

    @NotNull
    public final String generateDeltaSelectFieldList(@NotNull String changeType) {
        Intrinsics.checkNotNullParameter((Object)changeType, (String)"changeType");
        Object[] objectArray = new String[]{"last_updated", "'" + changeType + "' AS change"};
        List selectFields = CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)identificationFields, (Iterable)audienceDataFields), (Iterable)CollectionsKt.listOf((Object[])objectArray));
        return CollectionsKt.joinToString$default((Iterable)selectFields, (CharSequence)",\n            ", null, null, (int)0, null, null, (int)62, null);
    }

    @NotNull
    public final String getDeltaAddChangeQuery(@NotNull String storeId) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        return StringsKt.trimIndent((String)("\n                 INSERT INTO audience_delta (\n                      " + this.generateDeltaInsertFieldList() + ")\n                SELECT " + this.generateDeltaSelectFieldList("ADD") + "\n                FROM (\n                  SELECT *\n                  FROM audience_snapshot_latest\n                  where store_id = '" + storeId + "'\n                  EXCEPT\n                  SELECT *\n                  FROM audience_snapshot\n                  where store_id = '" + storeId + "'\n                );\n           "));
    }

    @NotNull
    public final String getDeltaRemoveChangeQuery(@NotNull String storeId) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        return StringsKt.trimIndent((String)("\n                INSERT INTO audience_delta (\n                      " + this.generateDeltaInsertFieldList() + ")\n                SELECT " + this.generateDeltaSelectFieldList("DELETE") + "\n                FROM (\n                  SELECT *\n                  FROM audience_snapshot\n                  where store_id = '" + storeId + "'\n                  EXCEPT\n                  SELECT *\n                  FROM audience_snapshot_latest\n                  where store_id = '" + storeId + "'\n                );\n           "));
    }

    @NotNull
    public final String getClearAudienceSnapshotQuery(@NotNull String storeId) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        return StringsKt.trimIndent((String)("\n           DELETE FROM audience_snapshot\n           where store_id = '" + storeId + "'\n           "));
    }

    @NotNull
    public final String getSyncSnapshotWithLatestQuery(@NotNull String storeId) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        return StringsKt.trimIndent((String)("\n           INSERT INTO audience_snapshot\n           SELECT *\n           FROM audience_snapshot_latest\n           where store_id = '" + storeId + "'\n           "));
    }

    static {
        Object[] objectArray = new String[]{"email", "phone", "madid", "first_name", "last_name", "first_initial", "zip_code", "city", "state", "country", "birth_year", "birth_month", "birth_day", "gender", "client_session_id", "external_id", "event_name", "ds"};
        audienceDataFields = CollectionsKt.listOf((Object[])objectArray);
        objectArray = new String[]{"store_id", "rule_id", "sgw_entity_id", "data_key"};
        identificationFields = CollectionsKt.listOf((Object[])objectArray);
        objectArray = new String[]{"created_on", "action"};
        deltaFields = CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)identificationFields, (Iterable)audienceDataFields), (Iterable)CollectionsKt.listOf((Object[])objectArray));
    }
}

