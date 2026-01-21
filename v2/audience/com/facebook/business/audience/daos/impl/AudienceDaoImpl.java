/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceAggregator
 *  com.facebook.business.audience.infra.AudienceDatabase
 *  com.facebook.business.audience.infra.AudienceFetcher
 *  com.facebook.business.audience.infra.AudienceTableManager
 *  com.facebook.business.audience.infra.utils.TimestampUtilsKt
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordData
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordData$Action
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.daos.impl;

import com.facebook.business.audience.daos.AudienceTables;
import com.facebook.business.audience.daos.impl.AudienceDaoImpl;
import com.facebook.business.audience.daos.impl.AudienceDaoImplKt;
import com.facebook.business.audience.daos.impl.AudienceRecordIterator;
import com.facebook.business.audience.daos.interfaces.AudienceDao;
import com.facebook.business.audience.daos.interfaces.AudienceRuleDao;
import com.facebook.business.audience.daos.query.AudienceAggregationQuery;
import com.facebook.business.audience.daos.query.AudienceDataDeletionQuery;
import com.facebook.business.audience.daos.query.AudienceDeltaQuery;
import com.facebook.business.audience.daos.query.AudienceFetchingQuery;
import com.facebook.business.audience.dos.AudienceRecordDO;
import com.facebook.business.audience.dos.AudienceRuleDO;
import com.facebook.business.audience.dos.PaginatedAudienceDO;
import com.facebook.business.audience.infra.AudienceAggregator;
import com.facebook.business.audience.infra.AudienceDatabase;
import com.facebook.business.audience.infra.AudienceFetcher;
import com.facebook.business.audience.infra.AudienceTableManager;
import com.facebook.business.audience.infra.utils.TimestampUtilsKt;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceRecordData;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 12\u00020\u0001:\u00011BG\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010\u001dJ*\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u00162\u0006\u0010$\u001a\u00020%H\u0016J\"\u0010&\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0016H\u0016J\u000e\u0010'\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010(J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010 \u001a\u00020\u0016H\u0016J \u0010,\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00162\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020%H\u0016J\u000e\u0010/\u001a\u00020\u001aH\u0096@\u00a2\u0006\u0002\u0010(J \u00100\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00162\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020%H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00062"}, d2={"Lcom/facebook/business/audience/daos/impl/AudienceDaoImpl;", "Lcom/facebook/business/audience/daos/interfaces/AudienceDao;", "audienceRecordAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AudienceRecordAccessPatterns;", "audienceFetcher", "Lcom/facebook/business/audience/infra/AudienceFetcher;", "audienceAggregator", "Lcom/facebook/business/audience/infra/AudienceAggregator;", "audienceTableManager", "Lcom/facebook/business/audience/infra/AudienceTableManager;", "audienceRuleDao", "Lcom/facebook/business/audience/daos/interfaces/AudienceRuleDao;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "audienceDatabase", "Lcom/facebook/business/audience/infra/AudienceDatabase;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/config/access/AudienceRecordAccessPatterns;Lcom/facebook/business/audience/infra/AudienceFetcher;Lcom/facebook/business/audience/infra/AudienceAggregator;Lcom/facebook/business/audience/infra/AudienceTableManager;Lcom/facebook/business/audience/daos/interfaces/AudienceRuleDao;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/audience/infra/AudienceDatabase;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "aggregateAudienceData", "", "tenantId", "", "storeId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eraseOldRecords", "", "beforeTime", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchAudienceChanges", "Lcom/facebook/business/audience/dos/PaginatedAudienceDO;", "ruleId", "pageSize", "", "pageToken", "startTimestamp", "Ljava/time/Instant;", "fetchCurrentAudienceSnapshot", "isAudienceDAOReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "iterateCurrentAudienceSnapshot", "", "Lcom/facebook/business/audience/dos/AudienceRecordDO;", "newRecordToRuleId", "record", "timestamp", "optimizeAudienceStorage", "removeRecordFromRuleId", "Companion", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceDaoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceDaoImpl.kt\ncom/facebook/business/audience/daos/impl/AudienceDaoImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,318:1\n1611#2,9:319\n1863#2:328\n1864#2:330\n1620#2:331\n1557#2:332\n1628#2,3:333\n1#3:329\n*S KotlinDebug\n*F\n+ 1 AudienceDaoImpl.kt\ncom/facebook/business/audience/daos/impl/AudienceDaoImpl\n*L\n83#1:319,9\n83#1:328\n83#1:330\n83#1:331\n198#1:332\n198#1:333,3\n83#1:329\n*E\n"})
public final class AudienceDaoImpl
implements AudienceDao {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AudienceRecordAccessPatterns audienceRecordAccessPatterns;
    @NotNull
    private final AudienceFetcher audienceFetcher;
    @NotNull
    private final AudienceAggregator audienceAggregator;
    @NotNull
    private final AudienceTableManager audienceTableManager;
    @NotNull
    private final AudienceRuleDao audienceRuleDao;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final AudienceDatabase audienceDatabase;
    @NotNull
    private final CloudBridgeScopes scopes;
    public static final long DEFAULT_RETENTION_PERIOD_MICROSECONDS = 2592000000000L;

    @Inject
    public AudienceDaoImpl(@NotNull AudienceRecordAccessPatterns audienceRecordAccessPatterns, @NotNull AudienceFetcher audienceFetcher, @NotNull AudienceAggregator audienceAggregator, @NotNull AudienceTableManager audienceTableManager, @NotNull AudienceRuleDao audienceRuleDao, @NotNull ClusterMetadata clusterMetadata, @NotNull AudienceDatabase audienceDatabase, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)audienceRecordAccessPatterns, (String)"audienceRecordAccessPatterns");
        Intrinsics.checkNotNullParameter((Object)audienceFetcher, (String)"audienceFetcher");
        Intrinsics.checkNotNullParameter((Object)audienceAggregator, (String)"audienceAggregator");
        Intrinsics.checkNotNullParameter((Object)audienceTableManager, (String)"audienceTableManager");
        Intrinsics.checkNotNullParameter((Object)audienceRuleDao, (String)"audienceRuleDao");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)audienceDatabase, (String)"audienceDatabase");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.audienceRecordAccessPatterns = audienceRecordAccessPatterns;
        this.audienceFetcher = audienceFetcher;
        this.audienceAggregator = audienceAggregator;
        this.audienceTableManager = audienceTableManager;
        this.audienceRuleDao = audienceRuleDao;
        this.clusterMetadata = clusterMetadata;
        this.audienceDatabase = audienceDatabase;
        this.scopes = scopes;
    }

    @Override
    @NotNull
    public PaginatedAudienceDO fetchAudienceChanges(@NotNull String ruleId, int pageSize, @Nullable String pageToken, @NotNull Instant startTimestamp) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)startTimestamp, (String)"startTimestamp");
        AudienceDaoImplKt.access$getLogger$p().info((Function0)new Function0<Object>(ruleId, pageSize, startTimestamp, pageToken){
            final /* synthetic */ String $ruleId;
            final /* synthetic */ int $pageSize;
            final /* synthetic */ Instant $startTimestamp;
            final /* synthetic */ String $pageToken;
            {
                this.$ruleId = $ruleId;
                this.$pageSize = $pageSize;
                this.$startTimestamp = $startTimestamp;
                this.$pageToken = $pageToken;
                super(0);
            }

            public final Object invoke() {
                String string = this.$pageToken;
                if (string == null) {
                    string = "null";
                }
                return "Fetching audience changes for ruleId=" + this.$ruleId + ", pageSize=" + this.$pageSize + ", startTimestamp=" + this.$startTimestamp + ", pageToken=" + string;
            }
        });
        Ref.ObjectRef audienceResultPair = new Ref.ObjectRef();
        Instant endTimestamp = Instant.now();
        BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Ref.ObjectRef<Pair<Iterator<AudienceRecordData>, String>>)audienceResultPair, this, ruleId, pageToken, pageSize, startTimestamp, endTimestamp, null){
            Object L$0;
            int label;
            final /* synthetic */ Ref.ObjectRef<Pair<Iterator<AudienceRecordData>, String>> $audienceResultPair;
            final /* synthetic */ AudienceDaoImpl this$0;
            final /* synthetic */ String $ruleId;
            final /* synthetic */ String $pageToken;
            final /* synthetic */ int $pageSize;
            final /* synthetic */ Instant $startTimestamp;
            final /* synthetic */ Instant $endTimestamp;
            {
                this.$audienceResultPair = $audienceResultPair;
                this.this$0 = $receiver;
                this.$ruleId = $ruleId;
                this.$pageToken = $pageToken;
                this.$pageSize = $pageSize;
                this.$startTimestamp = $startTimestamp;
                this.$endTimestamp = $endTimestamp;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        var3_3 = this.$audienceResultPair;
                        v0 = AudienceDaoImpl.access$getAudienceFetcher$p(this.this$0);
                        var2_4 = this.$endTimestamp;
                        Intrinsics.checkNotNull((Object)var2_4);
                        this.L$0 = var3_3;
                        this.label = 1;
                        v1 = v0.loadAudienceChangesRecords(this.$ruleId, this.$pageToken, this.$pageSize, AudienceFetchingQuery.INSTANCE.getAudienceRecordDeltaQuery(this.$ruleId, this.$startTimestamp, var2_4), (Continuation)this);
                        if (v1 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl19
                    }
                    case 1: {
                        var3_3 = (Ref.ObjectRef<Pair<Iterator<AudienceRecordData>, String>>)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl19:
                        // 2 sources

                        var3_3.element = v1;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null);
        return AudienceDaoImplKt.access$toPaginatedAudienceDO((Pair)audienceResultPair.element);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @Nullable
    public Object aggregateAudienceData(@NotNull String tenantId, @NotNull String storeId, @NotNull Continuation<? super Boolean> $completion) {
        void $this$mapNotNullTo$iv$iv;
        AudienceDaoImplKt.access$getLogger$p().info((Function0)new Function0<Object>(tenantId, storeId){
            final /* synthetic */ String $tenantId;
            final /* synthetic */ String $storeId;
            {
                this.$tenantId = $tenantId;
                this.$storeId = $storeId;
                super(0);
            }

            public final Object invoke() {
                return "Starting audience aggregation for tenant: " + this.$tenantId + ", store: " + this.$storeId;
            }
        });
        List<AudienceRuleDO> rules = this.audienceRuleDao.findAllByStoreId(storeId);
        Iterable $this$mapNotNull$iv = rules;
        boolean $i$f$mapNotNull = false;
        Iterable iterable = $this$mapNotNull$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv$iv$iv.iterator();
        while (iterator.hasNext()) {
            String it$iv$iv;
            Object element$iv$iv$iv;
            Object element$iv$iv = element$iv$iv$iv = iterator.next();
            boolean bl = false;
            AudienceRuleDO it = (AudienceRuleDO)element$iv$iv;
            boolean bl2 = false;
            if (it.getId() == null) continue;
            boolean bl3 = false;
            destination$iv$iv.add(it$iv$iv);
        }
        List ruleIds = (List)destination$iv$iv;
        if (ruleIds.isEmpty()) {
            AudienceDaoImplKt.access$getLogger$p().warn((Function0)new Function0<Object>(storeId){
                final /* synthetic */ String $storeId;
                {
                    this.$storeId = $storeId;
                    super(0);
                }

                public final Object invoke() {
                    return "No rules found for store: " + this.$storeId;
                }
            });
            return Boxing.boxBoolean((boolean)false);
        }
        AudienceDaoImplKt.access$getLogger$p().debug((Function0)new Function0<Object>((List<String>)ruleIds, storeId){
            final /* synthetic */ List<String> $ruleIds;
            final /* synthetic */ String $storeId;
            {
                this.$ruleIds = $ruleIds;
                this.$storeId = $storeId;
                super(0);
            }

            public final Object invoke() {
                return "Found " + this.$ruleIds.size() + " rules for store: " + this.$storeId;
            }
        });
        String string = this.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
        BuildersKt.launch$default((CoroutineScope)this.scopes.newScope(string), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(storeId, (List<String>)ruleIds, this, null){
            int label;
            final /* synthetic */ String $storeId;
            final /* synthetic */ List<String> $ruleIds;
            final /* synthetic */ AudienceDaoImpl this$0;
            {
                this.$storeId = $storeId;
                this.$ruleIds = $ruleIds;
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        this.label = 1;
                        Object object3 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$storeId, this.$ruleIds, this.this$0, null){
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;
                            final /* synthetic */ String $storeId;
                            final /* synthetic */ List<String> $ruleIds;
                            final /* synthetic */ AudienceDaoImpl this$0;
                            {
                                this.$storeId = $storeId;
                                this.$ruleIds = $ruleIds;
                                this.this$0 = $receiver;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object var1_1) {
                                var15_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        var3_3 = new String[]{AudienceAggregationQuery.INSTANCE.getUpdateSgwEntityIdMappingsQuery(this.$storeId, this.$ruleIds), AudienceAggregationQuery.INSTANCE.getUpdateLastUsedSgwEntityIdMappingsQuery(this.$storeId, this.$ruleIds), AudienceAggregationQuery.INSTANCE.getUpdateSgwLastUpdatedWithNewAudienceDataQuery(this.$storeId, this.$ruleIds), AudienceAggregationQuery.INSTANCE.getAddNewAudienceDataToSnapshotLatestQuery(this.$storeId, this.$ruleIds), AudienceAggregationQuery.INSTANCE.getRemoveOutdatedDataKeysFromSnapshotLatestQuery(this.$storeId), AudienceAggregationQuery.INSTANCE.getRemoveOutdatedRecordsFromSnapshotLatestQuery(this.$storeId), AudienceDeltaQuery.INSTANCE.getDeltaAddChangeQuery(this.$storeId), AudienceDeltaQuery.INSTANCE.getDeltaRemoveChangeQuery(this.$storeId), AudienceDeltaQuery.INSTANCE.getClearAudienceSnapshotQuery(this.$storeId), AudienceDeltaQuery.INSTANCE.getSyncSnapshotWithLatestQuery(this.$storeId)};
                                        aggregationQueries = CollectionsKt.mutableListOf((Object[])var3_3);
                                        this.label = 1;
                                        v0 = AudienceDaoImpl.access$getAudienceAggregator$p(this.this$0).startAggregation(this.$storeId, this.$ruleIds, aggregationQueries, (Continuation)this);
                                        if (v0 == var15_2) {
                                            return var15_2;
                                        }
                                        ** GOTO lbl15
                                    }
                                    case 1: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        v0 = $result;
lbl15:
                                        // 2 sources

                                        result = (Boolean)v0;
                                        AudienceDaoImplKt.access$getLogger$p().info((Function0)new Function0<Object>(this.$storeId, result != false){
                                            final /* synthetic */ String $storeId;
                                            final /* synthetic */ boolean $result;
                                            {
                                                this.$storeId = $storeId;
                                                this.$result = $result;
                                                super(0);
                                            }

                                            public final Object invoke() {
                                                return "Audience aggregation for " + this.$storeId + " result: " + this.$result;
                                            }
                                        });
                                        var4_6 = this.$ruleIds;
                                        var5_7 = this.$storeId;
                                        var6_8 = this.this$0;
                                        $i$f$forEach = false;
                                        var8_10 = $this$forEach$iv.iterator();
lbl22:
                                        // 2 sources

                                        while (var8_10.hasNext()) {
                                            element$iv = var8_10.next();
                                            ruleId = (String)element$iv;
                                            $i$a$-forEach-AudienceDaoImpl$aggregateAudienceData$5$1$2 = false;
                                            audienceCountQuery = AudienceAggregationQuery.INSTANCE.getAudienceCountQuery(var5_7, ruleId);
                                            this.L$0 = var5_7;
                                            this.L$1 = var6_8;
                                            this.L$2 = var8_10;
                                            this.L$3 = ruleId;
                                            this.label = 2;
                                            v1 = AudienceDaoImpl.access$getAudienceAggregator$p(var6_8).getAggregateAudienceCount(var5_7, ruleId, audienceCountQuery, (Continuation)this);
                                            if (v1 == var15_2) {
                                                return var15_2;
                                            }
                                            ** GOTO lbl46
                                        }
                                        break;
                                    }
                                    case 2: {
                                        $i$f$forEach = false;
                                        $i$a$-forEach-AudienceDaoImpl$aggregateAudienceData$5$1$2 = false;
                                        ruleId = (String)this.L$3;
                                        var8_10 = (Iterator<T>)this.L$2;
                                        var6_8 = (AudienceDaoImpl)this.L$1;
                                        var5_7 = (String)this.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v1 = $result;
lbl46:
                                        // 2 sources

                                        audienceCount = ((Number)v1).longValue();
                                        AudienceDaoImplKt.access$getLogger$p().info((Function0)new Function0<Object>(ruleId, audienceCount){
                                            final /* synthetic */ String $ruleId;
                                            final /* synthetic */ long $audienceCount;
                                            {
                                                this.$ruleId = $ruleId;
                                                this.$audienceCount = $audienceCount;
                                                super(0);
                                            }

                                            public final Object invoke() {
                                                return "Audience count for rule " + this.$ruleId + ": " + this.$audienceCount;
                                            }
                                        });
                                        AudienceDaoImpl.access$getAudienceRuleDao$p(var6_8).setNumRecords(ruleId, audienceCount);
                                        ** GOTO lbl22
                                    }
                                }
                                return Unit.INSTANCE;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this));
                        if (object3 != object2) return Unit.INSTANCE;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        return Boxing.boxBoolean((boolean)true);
    }

    @Override
    @NotNull
    public Iterator<AudienceRecordDO> iterateCurrentAudienceSnapshot(@NotNull String ruleId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Instant instant = Instant.EPOCH;
        Intrinsics.checkNotNullExpressionValue((Object)instant, (String)"EPOCH");
        Instant instant2 = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)instant2, (String)"now(...)");
        Iterator allRecordChangeIterator = this.audienceRecordAccessPatterns.loadChangeRecords(ruleId, instant, instant2, null);
        AudienceRecordIterator deduplicatedRecordChanges = new AudienceRecordIterator(allRecordChangeIterator);
        return SequencesKt.map((Sequence)SequencesKt.asSequence((Iterator)deduplicatedRecordChanges), (Function1)iterateCurrentAudienceSnapshot.1.INSTANCE).iterator();
    }

    @Override
    @NotNull
    public PaginatedAudienceDO fetchCurrentAudienceSnapshot(@NotNull String ruleId, int pageSize, @Nullable String pageToken) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        AudienceDaoImplKt.access$getLogger$p().info((Function0)new Function0<Object>(ruleId, pageSize, pageToken){
            final /* synthetic */ String $ruleId;
            final /* synthetic */ int $pageSize;
            final /* synthetic */ String $pageToken;
            {
                this.$ruleId = $ruleId;
                this.$pageSize = $pageSize;
                this.$pageToken = $pageToken;
                super(0);
            }

            public final Object invoke() {
                String string = this.$pageToken;
                if (string == null) {
                    string = "null";
                }
                return "Fetching current audience snapshot for ruleId=" + this.$ruleId + ", pageSize=" + this.$pageSize + ", pageToken=" + string;
            }
        });
        Ref.ObjectRef audienceResultPair = new Ref.ObjectRef();
        Instant startTimestamp = Instant.EPOCH;
        Instant endTimestamp = Instant.now();
        BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Ref.ObjectRef<Pair<Iterator<AudienceRecordData>, String>>)audienceResultPair, this, ruleId, pageToken, pageSize, startTimestamp, endTimestamp, null){
            Object L$0;
            int label;
            final /* synthetic */ Ref.ObjectRef<Pair<Iterator<AudienceRecordData>, String>> $audienceResultPair;
            final /* synthetic */ AudienceDaoImpl this$0;
            final /* synthetic */ String $ruleId;
            final /* synthetic */ String $pageToken;
            final /* synthetic */ int $pageSize;
            final /* synthetic */ Instant $startTimestamp;
            final /* synthetic */ Instant $endTimestamp;
            {
                this.$audienceResultPair = $audienceResultPair;
                this.this$0 = $receiver;
                this.$ruleId = $ruleId;
                this.$pageToken = $pageToken;
                this.$pageSize = $pageSize;
                this.$startTimestamp = $startTimestamp;
                this.$endTimestamp = $endTimestamp;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        var3_3 = this.$audienceResultPair;
                        v0 = AudienceDaoImpl.access$getAudienceFetcher$p(this.this$0);
                        var2_4 = this.$startTimestamp;
                        Intrinsics.checkNotNull((Object)var2_4);
                        v1 = var2_4;
                        var2_4 = this.$endTimestamp;
                        Intrinsics.checkNotNull((Object)var2_4);
                        this.L$0 = var3_3;
                        this.label = 1;
                        v2 = v0.loadAudienceRecords(this.$ruleId, this.$pageToken, this.$pageSize, AudienceFetchingQuery.INSTANCE.getAllAudienceRecordQuery(this.$ruleId, v1, var2_4), (Continuation)this);
                        if (v2 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl22
                    }
                    case 1: {
                        var3_3 = (Ref.ObjectRef<Pair<Iterator<AudienceRecordData>, String>>)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl22:
                        // 2 sources

                        var3_3.element = v2;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null);
        return AudienceDaoImplKt.access$toPaginatedAudienceDO((Pair)audienceResultPair.element);
    }

    @Override
    public void removeRecordFromRuleId(@NotNull String ruleId, @NotNull AudienceRecordDO record, @NotNull Instant timestamp) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)record, (String)"record");
        Intrinsics.checkNotNullParameter((Object)timestamp, (String)"timestamp");
        AudienceRecordData entry = AudienceDaoImplKt.toData(record, AudienceRecordData.Action.REMOVE, record.getDataKey(), ruleId, timestamp);
        this.audienceRecordAccessPatterns.saveRecord(entry);
    }

    @Override
    public void newRecordToRuleId(@NotNull String ruleId, @NotNull AudienceRecordDO record, @NotNull Instant timestamp) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)record, (String)"record");
        Intrinsics.checkNotNullParameter((Object)timestamp, (String)"timestamp");
        AudienceRecordData entry = AudienceDaoImplKt.toData(record, AudienceRecordData.Action.ADD, record.getDataKey(), ruleId, timestamp);
        this.audienceRecordAccessPatterns.saveRecord(entry);
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public final Object eraseOldRecords(long beforeTime, @NotNull Continuation<? super Unit> $completion) {
        void $this$mapTo$iv$iv;
        AudienceDaoImplKt.access$getLogger$p().info((Function0)new Function0<Object>(beforeTime){
            final /* synthetic */ long $beforeTime;
            {
                this.$beforeTime = $beforeTime;
                super(0);
            }

            public final Object invoke() {
                return "Erasing old records before time: " + this.$beforeTime;
            }
        });
        Iterable $this$map$iv = (Iterable)AudienceTables.getEntries();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            AudienceTables audienceTables = (AudienceTables)((Object)item$iv$iv);
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(AudienceDataDeletionQuery.INSTANCE.deleteOldDataQuery(it.getTable().getName(), beforeTime));
        }
        List queries = (List)destination$iv$iv;
        Object object = this.audienceAggregator.eraseOldData(queries, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object optimizeAudienceStorage(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof optimizeAudienceStorage.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AudienceDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.optimizeAudienceStorage((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                AudienceDaoImplKt.access$getLogger$p().info((Function0)optimizeAudienceStorage.2.INSTANCE);
                if (this.clusterMetadata.getClusterType() != ClusterType.AWS_EKS) {
                    AudienceDaoImplKt.access$getLogger$p().info((Function0)new Function0<Object>(this){
                        final /* synthetic */ AudienceDaoImpl this$0;
                        {
                            this.this$0 = $receiver;
                            super(0);
                        }

                        public final Object invoke() {
                            return "custom audience is not available on " + AudienceDaoImpl.access$getClusterMetadata$p(this.this$0).getClusterType() + " ";
                        }
                    });
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.isAudienceDAOReady((Continuation<? super Boolean>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl26
            }
            case 1: {
                this = (AudienceDaoImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    AudienceDaoImplKt.access$getLogger$p().info((Function0)optimizeAudienceStorage.4.INSTANCE);
                    return Unit.INSTANCE;
                }
                v1 = this.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getSimpleName(...)");
                BuildersKt.launch$default((CoroutineScope)this.scopes.newScope(v1), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
                    int label;
                    final /* synthetic */ AudienceDaoImpl this$0;
                    {
                        this.this$0 = $receiver;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object object) {
                        Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)object);
                                this.label = 1;
                                Object object3 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null){
                                    int label;
                                    final /* synthetic */ AudienceDaoImpl this$0;
                                    {
                                        this.this$0 = $receiver;
                                        super(2, $completion);
                                    }

                                    /*
                                     * Unable to fully structure code
                                     */
                                    public final Object invokeSuspend(Object var1_1) {
                                        var13_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure((Object)var1_1);
                                                v0 = Instant.now();
                                                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"now(...)");
                                                this.label = 1;
                                                v1 = this.this$0.eraseOldRecords(TimestampUtilsKt.getMicroseconds((Instant)v0) - 2592000000000L, (Continuation<? super Unit>)((Continuation)this));
                                                if (v1 == var13_2) {
                                                    return var13_2;
                                                }
                                                ** GOTO lbl15
                                            }
                                            case 1: {
                                                ResultKt.throwOnFailure((Object)$result);
                                                v1 = $result;
lbl15:
                                                // 2 sources

                                                $this$map$iv = (Iterable)AudienceTables.getEntries();
                                                $i$f$map = false;
                                                var5_5 = $this$map$iv;
                                                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                                $i$f$mapTo = false;
                                                for (T item$iv$iv : $this$mapTo$iv$iv) {
                                                    var10_10 = (AudienceTables)item$iv$iv;
                                                    var12_12 = destination$iv$iv;
                                                    $i$a$-map-AudienceDaoImpl$optimizeAudienceStorage$5$1$audienceTables$1 = false;
                                                    var12_12.add(it.getTable());
                                                }
                                                audienceTables = (List)destination$iv$iv;
                                                this.label = 2;
                                                v2 = AudienceDaoImpl.access$getAudienceTableManager$p(this.this$0).optimizeAudienceTables(audienceTables, (Continuation)this);
                                                if (v2 == var13_2) {
                                                    return var13_2;
                                                }
                                                ** GOTO lbl36
                                            }
                                            case 2: {
                                                ResultKt.throwOnFailure((Object)$result);
                                                v2 = $result;
lbl36:
                                                // 2 sources

                                                return Unit.INSTANCE;
                                            }
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                    }
                                }), (Continuation)((Continuation)this));
                                if (object3 != object2) return Unit.INSTANCE;
                                return object2;
                            }
                            case 1: {
                                void $result;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object3 = $result;
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)3, null);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object isAudienceDAOReady(@NotNull Continuation<? super Boolean> $completion) {
        return this.audienceDatabase.hasDatabase($completion);
    }

    public static final /* synthetic */ AudienceFetcher access$getAudienceFetcher$p(AudienceDaoImpl $this) {
        return $this.audienceFetcher;
    }

    public static final /* synthetic */ AudienceAggregator access$getAudienceAggregator$p(AudienceDaoImpl $this) {
        return $this.audienceAggregator;
    }

    public static final /* synthetic */ AudienceRuleDao access$getAudienceRuleDao$p(AudienceDaoImpl $this) {
        return $this.audienceRuleDao;
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(AudienceDaoImpl $this) {
        return $this.clusterMetadata;
    }

    public static final /* synthetic */ AudienceTableManager access$getAudienceTableManager$p(AudienceDaoImpl $this) {
        return $this.audienceTableManager;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/audience/daos/impl/AudienceDaoImpl$Companion;", "", "()V", "DEFAULT_RETENTION_PERIOD_MICROSECONDS", "", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

