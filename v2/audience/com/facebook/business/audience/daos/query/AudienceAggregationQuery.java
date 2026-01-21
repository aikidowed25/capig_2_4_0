/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.daos.query;

import com.facebook.business.audience.daos.query.AudienceAggregationQuery;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0016\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u0005J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\u0006\u0010\u000f\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0005J\u001c\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0016\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J\u001c\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u001c\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u001c\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/audience/daos/query/AudienceAggregationQuery;", "", "()V", "allAudienceDataFields", "", "", "getAllAudienceDataFields", "()Ljava/util/List;", "maxByFields", "getMaxByFields", "mergeFields", "getMergeFields", "generateAudienceDataSelectClause", "generateInsertFieldList", "generateMaxBySelectClause", "generateUpdateSetClause", "generateValuesClause", "getAddNewAudienceDataToSnapshotLatestQuery", "storeId", "ruleIds", "getAudienceCountQuery", "ruleId", "getRemoveOutdatedDataKeysFromSnapshotLatestQuery", "getRemoveOutdatedRecordsFromSnapshotLatestQuery", "getUpdateLastUsedSgwEntityIdMappingsQuery", "getUpdateSgwEntityIdMappingsQuery", "getUpdateSgwLastUpdatedWithNewAudienceDataQuery", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceAggregationQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceAggregationQuery.kt\ncom/facebook/business/audience/daos/query/AudienceAggregationQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,309:1\n1557#2:310\n1628#2,3:311\n1557#2:314\n1628#2,3:315\n1557#2:318\n1628#2,3:319\n1557#2:322\n1628#2,3:323\n*S KotlinDebug\n*F\n+ 1 AudienceAggregationQuery.kt\ncom/facebook/business/audience/daos/query/AudienceAggregationQuery\n*L\n43#1:310\n43#1:311,3\n52#1:314\n52#1:315,3\n58#1:318\n58#1:319,3\n73#1:322\n73#1:323,3\n*E\n"})
public final class AudienceAggregationQuery {
    @NotNull
    public static final AudienceAggregationQuery INSTANCE = new AudienceAggregationQuery();
    @NotNull
    private static final List<String> maxByFields;
    @NotNull
    private static final List<String> allAudienceDataFields;
    @NotNull
    private static final List<String> mergeFields;

    private AudienceAggregationQuery() {
    }

    @NotNull
    public final List<String> getMaxByFields() {
        return maxByFields;
    }

    @NotNull
    public final List<String> getAllAudienceDataFields() {
        return allAudienceDataFields;
    }

    @NotNull
    public final List<String> getMergeFields() {
        return mergeFields;
    }

    /*
     * WARNING - void declaration
     */
    private final String generateMaxBySelectClause() {
        void $this$mapTo$iv$iv;
        Object[] objectArray = new String[]{"store_id", "rule_id", "data_key", "sgw_entity_id"};
        List groupingFields = CollectionsKt.listOf((Object[])objectArray);
        Iterable $this$map$iv = maxByFields;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void field;
            String string = (String)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add("        max_by(" + (String)field + ", received_time) as " + (String)field);
        }
        List maxByStatements = (List)destination$iv$iv;
        List allFields = CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)groupingFields, (Iterable)maxByStatements), (Iterable)CollectionsKt.listOf((Object)"        max(received_time) as received_time"));
        return CollectionsKt.joinToString$default((Iterable)allFields, (CharSequence)",\n", null, null, (int)0, null, null, (int)62, null);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final String generateAudienceDataSelectClause() {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = allAudienceDataFields;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void field;
            String string = (String)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add("      audience_data." + (String)field);
        }
        return CollectionsKt.joinToString$default((Iterable)((List)destination$iv$iv), (CharSequence)",\n", null, null, (int)0, null, null, (int)62, null);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final String generateUpdateSetClause() {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = CollectionsKt.plus((Collection)CollectionsKt.listOf((Object)"sgw_entity_id"), (Iterable)maxByFields);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void field;
            String string = (String)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add("    " + (String)field + " = source." + (String)field);
        }
        List updateStatements = CollectionsKt.plus((Collection)((List)destination$iv$iv), (Iterable)CollectionsKt.listOf((Object)"    last_updated = source.received_time"));
        return CollectionsKt.joinToString$default((Iterable)updateStatements, (CharSequence)",\n", null, null, (int)0, null, null, (int)62, null);
    }

    @NotNull
    public final String generateInsertFieldList() {
        return CollectionsKt.joinToString$default((Iterable)mergeFields, (CharSequence)",\n      ", null, null, (int)0, null, null, (int)62, null);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final String generateValuesClause() {
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Object object = new String[]{"source.store_id", "source.rule_id", "source.data_key", "source.sgw_entity_id"};
        Collection collection = CollectionsKt.listOf((Object[])object);
        object = maxByFields;
        Collection collection2 = collection;
        boolean $i$f$map = false;
        void var4_4 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            String string = (String)item$iv$iv;
            Collection collection3 = destination$iv$iv;
            boolean bl = false;
            collection3.add("source." + (String)it);
        }
        List valueStatements = CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)collection2, (Iterable)((List)destination$iv$iv)), (Iterable)CollectionsKt.listOf((Object)"source.received_time"));
        return CollectionsKt.joinToString$default((Iterable)valueStatements, (CharSequence)",\n      ", null, null, (int)0, null, null, (int)62, null);
    }

    @NotNull
    public final String getUpdateSgwEntityIdMappingsQuery(@NotNull String storeId, @NotNull List<String> ruleIds) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter(ruleIds, (String)"ruleIds");
        String formattedRuleIds2 = CollectionsKt.joinToString$default((Iterable)ruleIds, (CharSequence)", ", null, null, (int)0, null, (Function1)getUpdateSgwEntityIdMappingsQuery.formattedRuleIds.1.INSTANCE, (int)30, null);
        return StringsKt.trimIndent((String)("\n               merge into sgw_entity_id_mappings as target\n               using (\n                   select distinct store_id, data_key,\n                   max_by(sgw_entity_id, received_time) as sgw_entity_id,\n                   max(received_time) as received_time\n                   from audience_data\n                   where store_id = '" + storeId + "' and rule_id IN (" + formattedRuleIds2 + ")\n                       and sgw_entity_id is not null\n                   group by store_id, data_key\n               ) as source\n               on target.data_key = source.data_key and target.store_id = source.store_id\n               when not matched then\n                 INSERT (store_id, data_key, sgw_entity_id, last_used)\n                 VALUES (source.store_id, source.data_key, source.sgw_entity_id, source.received_time);\n           "));
    }

    @NotNull
    public final String getUpdateLastUsedSgwEntityIdMappingsQuery(@NotNull String storeId, @NotNull List<String> ruleIds) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter(ruleIds, (String)"ruleIds");
        String formattedRuleIds2 = CollectionsKt.joinToString$default((Iterable)ruleIds, (CharSequence)", ", null, null, (int)0, null, (Function1)getUpdateLastUsedSgwEntityIdMappingsQuery.formattedRuleIds.1.INSTANCE, (int)30, null);
        return StringsKt.trimIndent((String)("\n             merge into sgw_entity_id_mappings as target\n             using (\n                 select distinct store_id, data_key, max(received_time) as last_used from audience_data\n                 where store_id = '" + storeId + "' and rule_id IN (" + formattedRuleIds2 + ")\n                 group by store_id, data_key\n             ) as source\n             on target.data_key = source.data_key and target.store_id = source.store_id and target.last_used < source.last_used\n             when matched then\n               UPDATE SET\n               last_used = source.last_used\n           "));
    }

    @NotNull
    public final String getUpdateSgwLastUpdatedWithNewAudienceDataQuery(@NotNull String storeId, @NotNull List<String> ruleIds) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter(ruleIds, (String)"ruleIds");
        String formattedRuleIds2 = CollectionsKt.joinToString$default((Iterable)ruleIds, (CharSequence)", ", null, null, (int)0, null, (Function1)getUpdateSgwLastUpdatedWithNewAudienceDataQuery.formattedRuleIds.1.INSTANCE, (int)30, null);
        return StringsKt.trimIndent((String)("\n           merge into sgw_last_updated as target\n           using (\n               select store_id, sgw_entity_id, max(received_time) as received_time from audience_data\n               where store_id = '" + storeId + "' and rule_id IN (" + formattedRuleIds2 + ")\n                   and sgw_entity_id is not null\n               group by store_id, sgw_entity_id\n           ) as source\n           on target.sgw_entity_id = source.sgw_entity_id and target.store_id = source.store_id\n           when matched then\n           UPDATE SET last_updated = source.received_time\n           when not matched then\n             INSERT (store_id, sgw_entity_id, last_updated)\n             VALUES (source.store_id, source.sgw_entity_id, source.received_time);\n            "));
    }

    @NotNull
    public final String getAddNewAudienceDataToSnapshotLatestQuery(@NotNull String storeId, @NotNull List<String> ruleIds) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter(ruleIds, (String)"ruleIds");
        String formattedRuleIds2 = CollectionsKt.joinToString$default((Iterable)ruleIds, (CharSequence)", ", null, null, (int)0, null, (Function1)getAddNewAudienceDataToSnapshotLatestQuery.formattedRuleIds.1.INSTANCE, (int)30, null);
        return StringsKt.trimIndent((String)("\n               merge into audience_snapshot_latest as target\n               using (\n                   SELECT\n                   " + this.generateMaxBySelectClause() + "\n               from (\n                 select sgw_entity_id_mappings.sgw_entity_id,\n                 " + this.generateAudienceDataSelectClause() + "\n                 FROM\n                 audience_data left join sgw_entity_id_mappings\n                 on audience_data.data_key = sgw_entity_id_mappings.data_key AND audience_data.store_id = sgw_entity_id_mappings.store_id\n                 where audience_data.store_id = '" + storeId + "' and audience_data.rule_id IN (" + formattedRuleIds2 + ")\n\n                   )\n                   where store_id = '" + storeId + "' and rule_id IN (" + formattedRuleIds2 + ")\n                   group by store_id, rule_id, sgw_entity_id, data_key\n               ) as source\n               on (target.store_id = source.store_id AND target.rule_id = source.rule_id) AND\n               (\n                   (\n                   (target.sgw_entity_id is null and source.sgw_entity_id is null)\n                   or\n                   target.sgw_entity_id = source.sgw_entity_id\n                   )\n                   and target.data_key = source.data_key\n               )\n               when matched then\n               UPDATE SET\n           " + this.generateUpdateSetClause() + "\n               when not matched then\n                 INSERT(" + this.generateInsertFieldList() + ")\n                 VALUES(" + this.generateValuesClause() + ")\n               "));
    }

    @NotNull
    public final String getRemoveOutdatedDataKeysFromSnapshotLatestQuery(@NotNull String storeId) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        return StringsKt.trimIndent((String)("\n             merge into audience_snapshot_latest as target\n             using (\n                 select distinct data_key, sgw_entity_id, store_id from sgw_entity_id_mappings\n                 where store_id = '" + storeId + "'\n             ) as source\n             on (target.store_id = source.store_id AND target.data_key = source.data_key) AND\n             (\n                 (target.sgw_entity_id is null and source.sgw_entity_id is not null) OR\n                 (target.sgw_entity_id != source.sgw_entity_id)\n             )\n             when matched then\n               delete\n           "));
    }

    @NotNull
    public final String getRemoveOutdatedRecordsFromSnapshotLatestQuery(@NotNull String storeId) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        return StringsKt.trimIndent((String)("\n             merge into audience_snapshot_latest as target\n             using (\n                 select store_id, sgw_entity_id, last_updated from sgw_last_updated\n                 where store_id = '" + storeId + "'\n             ) as source\n             on (target.store_id = source.store_id) AND\n             (\n               target.sgw_entity_id = source.sgw_entity_id AND target.last_updated != source.last_updated\n             )\n             when matched then\n               delete\n           "));
    }

    @NotNull
    public final String getAudienceCountQuery(@NotNull String storeId, @NotNull String ruleId) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        return StringsKt.trimIndent((String)("\n           select count(*) as count from audience_snapshot\n           where store_id = '" + storeId + "' and rule_id = '" + ruleId + "'\n           "));
    }

    static {
        Object[] objectArray = new String[]{"email", "phone", "madid", "first_name", "last_name", "first_initial", "zip_code", "city", "state", "country", "birth_year", "birth_month", "birth_day", "gender", "client_session_id", "external_id", "event_name", "ds"};
        maxByFields = CollectionsKt.listOf((Object[])objectArray);
        objectArray = new String[]{"data_key", "store_id", "rule_id"};
        allAudienceDataFields = CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)CollectionsKt.listOf((Object[])objectArray), (Iterable)maxByFields), (Iterable)CollectionsKt.listOf((Object)"received_time"));
        objectArray = new String[]{"store_id", "rule_id", "data_key", "sgw_entity_id"};
        mergeFields = CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)CollectionsKt.listOf((Object[])objectArray), (Iterable)maxByFields), (Iterable)CollectionsKt.listOf((Object)"last_updated"));
    }
}

