/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventFilterConnectionDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventFilterDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventFilterStateDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.EventFiltersQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ \u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rH\u0002J\u0019\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J&\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0002\u0010\u0017JH\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u000e2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rH\u0086@\u00a2\u0006\u0002\u0010\u001cR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventFiltersQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventFilterConnectionDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;)V", "fetcher", "findBlockedEventTypes", "", "", "pipelineConfigs", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getBlockedEventTypes", "tenantId", "dataSourceId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEventFilterConnectionDTO", "dataSourceIds", "recentEventNames", "tenantPipelines", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nEventFiltersQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventFiltersQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventFiltersQuery\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,133:1\n1#2:134\n1368#3:135\n1454#3,5:136\n1368#3:141\n1454#3,2:142\n1557#3:144\n1628#3,3:145\n1456#3,3:148\n1498#3:151\n1528#3,3:152\n1531#3,3:162\n1863#3:165\n1863#3,2:166\n1864#3:168\n1863#3,2:171\n1557#3:173\n1628#3,3:174\n1863#3,2:177\n381#4,7:155\n216#5,2:169\n*S KotlinDebug\n*F\n+ 1 EventFiltersQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventFiltersQuery\n*L\n50#1:135\n50#1:136,5\n76#1:141\n76#1:142,2\n76#1:144\n76#1:145,3\n76#1:148,3\n77#1:151\n77#1:152,3\n77#1:162,3\n78#1:165\n86#1:166,2\n78#1:168\n106#1:171,2\n112#1:173\n112#1:174,3\n119#1:177,2\n77#1:155,7\n92#1:169,2\n*E\n"})
public final class EventFiltersQuery
implements DataFetcher<CompletionStage<EventFilterConnectionDTO>> {
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    private final DataFetcher<CompletionStage<EventFilterConnectionDTO>> fetcher;

    @Inject
    public EventFiltersQuery(@NotNull CloudBridgeScopes scopes, @NotNull PipelineDbDao pipelineDbDao, @NotNull DataSourceDbDao dataSourceDbDao) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        this.pipelineDbDao = pipelineDbDao;
        this.dataSourceDbDao = dataSourceDbDao;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super EventFilterConnectionDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ EventFiltersQuery this$0;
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
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        List pixelIds = (List)env.getArgument("pixelIds");
                        List recentEventNames = (List)env.getArgument("recentEventNames");
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object3 = EventFiltersQuery.getEventFilterConnectionDTO$default(this.this$0, tenantId, pixelIds, recentEventNames, null, (Continuation)this, 8, null);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super EventFilterConnectionDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object getBlockedEventTypes(String var1_1, String var2_2, Continuation<? super List<String>> $completion) {
        if (!($completion instanceof getBlockedEventTypes.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ EventFiltersQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return EventFiltersQuery.access$getBlockedEventTypes(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.pipelineDbDao.getPipelineIdsForDataSource(tenantId, (String)dataSourceId, (Continuation)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (EventFiltersQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                existingPipeline = (String)CollectionsKt.first((List)((List)v0));
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.pipelineDbDao.getById(tenantId, existingPipeline, (Continuation)$continuation);
                if (v1 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl36
            }
            case 2: {
                this = (EventFiltersQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
                // 2 sources

                v2 = existingPipelineConfig = (PipelineConfig)v1;
                if (v2 != null) {
                    it = v2;
                    $i$a$-let-EventFiltersQuery$getBlockedEventTypes$2 = false;
                    v3 = this.findBlockedEventTypes(CollectionsKt.listOf((Object)it));
                } else {
                    v3 = null;
                }
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final List<String> findBlockedEventTypes(List<PipelineConfig> pipelineConfigs2) {
        EventFilterProcessorConfig blockedEventConfig;
        Map customConfigs;
        ProcessorConfig eventFilterProcessorConfig;
        ProcessorConfig processorConfig;
        if (pipelineConfigs2 != null) {
            Object v0;
            block4: {
                void $this$flatMapTo$iv$iv;
                void $this$flatMap$iv;
                Iterable iterable = pipelineConfigs2;
                boolean $i$f$flatMap = false;
                Iterator iterator = $this$flatMap$iv;
                Collection destination$iv$iv = new ArrayList();
                boolean $i$f$flatMapTo = false;
                for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
                    PipelineConfig it = (PipelineConfig)element$iv$iv;
                    boolean bl = false;
                    Iterable list$iv$iv = it.getProcessorConfig();
                    CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                }
                Iterable iterable2 = (List)destination$iv$iv;
                for (Object t : iterable2) {
                    ProcessorConfig it = (ProcessorConfig)t;
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.getName(), (Object)"P-PipelineServiceEventFilterProcessor")) continue;
                    v0 = t;
                    break block4;
                }
                v0 = null;
            }
            processorConfig = v0;
        } else {
            processorConfig = null;
        }
        ProcessorConfig processorConfig2 = eventFilterProcessorConfig = processorConfig;
        Map map = customConfigs = processorConfig2 != null ? processorConfig2.getCustomConfigs() : null;
        EventFilterProcessorConfig eventFilterProcessorConfig2 = blockedEventConfig = map != null ? (EventFilterProcessorConfig)ConversionKt.readConfig((Map)map, (String)EventFilterProcessorConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(EventFilterProcessorConfig.class)) : null;
        return eventFilterProcessorConfig2 != null ? eventFilterProcessorConfig2.getBlockedEventTypes() : null;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object getEventFilterConnectionDTO(@NotNull String var1_1, @Nullable List<String> var2_2, @Nullable List<String> var3_3, @Nullable List<PipelineConfig> var4_4, @NotNull Continuation<? super EventFilterConnectionDTO> $completion) {
        if (!($completion instanceof getEventFilterConnectionDTO.1)) ** GOTO lbl-1000
        var32_6 = $completion;
        if ((var32_6.label & -2147483648) != 0) {
            var32_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                /* synthetic */ Object result;
                final /* synthetic */ EventFiltersQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getEventFilterConnectionDTO(null, null, null, null, (Continuation<? super EventFilterConnectionDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var33_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                eventFilters = new ArrayList<E>();
                var7_10 = dataSourceIds;
                if (!(var7_10 == null || var7_10.isEmpty() != false)) break;
                eventNameToCount = new LinkedHashMap<K, V>();
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceIds;
                $continuation.L$3 = recentEventNames;
                $continuation.L$4 = tenantPipelines;
                $continuation.L$5 = eventFilters;
                $continuation.L$6 = eventNameToCount;
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                if (v0 == var33_8) {
                    return var33_8;
                }
                ** GOTO lbl38
            }
            case 1: {
                eventNameToCount = (Map)$continuation.L$6;
                eventFilters = (List)$continuation.L$5;
                tenantPipelines = (List)$continuation.L$4;
                recentEventNames = (List)$continuation.L$3;
                dataSourceIds = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (EventFiltersQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl38:
                // 2 sources

                dataSourceConfigs = (List)v0;
                v1 = tenantPipelines;
                if (v1 != null) ** GOTO lbl63
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceIds;
                $continuation.L$2 = recentEventNames;
                $continuation.L$3 = eventFilters;
                $continuation.L$4 = eventNameToCount;
                $continuation.L$5 = dataSourceConfigs;
                $continuation.L$6 = null;
                $continuation.label = 2;
                v2 = this.pipelineDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                if (v2 == var33_8) {
                    return var33_8;
                }
                ** GOTO lbl62
            }
            case 2: {
                dataSourceConfigs = (List)$continuation.L$5;
                eventNameToCount = (Map)$continuation.L$4;
                eventFilters = (List)$continuation.L$3;
                recentEventNames = (List)$continuation.L$2;
                dataSourceIds = (List)$continuation.L$1;
                this = (EventFiltersQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl62:
                // 2 sources

                v1 = (List)v2;
lbl63:
                // 2 sources

                pipelineConfigs = v1;
                $this$flatMap$iv = pipelineConfigs;
                $i$f$flatMap = false;
                var13_19 = $this$flatMap$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$flatMapTo = false;
                for (T element$iv$iv : $this$flatMapTo$iv$iv) {
                    pipeline = (PipelineConfig)element$iv$iv;
                    $i$a$-flatMap-EventFiltersQuery$getEventFilterConnectionDTO$dataSourceToPipelines$1 = false;
                    $this$map$iv = pipeline.getSourceConfig();
                    $i$f$map = false;
                    var22_44 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        var27_55 = (SourceConfig)item$iv$iv;
                        var28_56 = destination$iv$iv;
                        $i$a$-map-EventFiltersQuery$getEventFilterConnectionDTO$dataSourceToPipelines$1$1 = false;
                        var28_56.add(TuplesKt.to((Object)source.getId(), (Object)pipeline));
                    }
                    list$iv$iv = (List)destination$iv$iv;
                    CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                }
                $this$groupBy$iv = (List)destination$iv$iv;
                $i$f$groupBy = false;
                $this$flatMapTo$iv$iv = $this$groupBy$iv;
                destination$iv$iv = new LinkedHashMap<K, V>();
                $i$f$groupByTo = false;
                var16_27 = $this$groupByTo$iv$iv.iterator();
                while (var16_27.hasNext()) {
                    element$iv$iv = var16_27.next();
                    it = (Pair)element$iv$iv;
                    $i$a$-groupBy-EventFiltersQuery$getEventFilterConnectionDTO$dataSourceToPipelines$2 = false;
                    key$iv$iv = (String)it.getFirst();
                    $this$getOrPut$iv$iv$iv = destination$iv$iv;
                    $i$f$getOrPut = false;
                    value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
                    if (value$iv$iv$iv == null) {
                        $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$2$iv$iv = false;
                        answer$iv$iv$iv = new ArrayList<E>();
                        $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                        v3 /* !! */  = answer$iv$iv$iv;
                    } else {
                        v3 /* !! */  = value$iv$iv$iv;
                    }
                    list$iv$iv = (List)v3 /* !! */ ;
                    $i$a$-groupBy-EventFiltersQuery$getEventFilterConnectionDTO$dataSourceToPipelines$2 = (Pair)element$iv$iv;
                    var30_58 = list$iv$iv;
                    $i$a$-groupBy-EventFiltersQuery$getEventFilterConnectionDTO$dataSourceToPipelines$3 = false;
                    var30_58.add((PipelineConfig)it.getSecond());
                }
                dataSourceToPipelines = destination$iv$iv;
                $this$forEach$iv = dataSourceConfigs;
                $i$f$forEach = false;
                $this$groupByTo$iv$iv = $this$forEach$iv.iterator();
                while ($this$groupByTo$iv$iv.hasNext()) {
                    element$iv = $this$groupByTo$iv$iv.next();
                    dataSourceConfig = (DataSourceConfig)element$iv;
                    $i$a$-forEach-EventFiltersQuery$getEventFilterConnectionDTO$2 = false;
                    relatedPipelineConfigs = (List)dataSourceToPipelines.get(dataSourceConfig.getId());
                    v4 = blockedEventTypes = this.findBlockedEventTypes(relatedPipelineConfigs);
                    if (v4 == null) continue;
                    $this$forEach$iv = v4;
                    $i$f$forEach = false;
                    for (T element$iv : $this$forEach$iv) {
                        eventName = (String)element$iv;
                        $i$a$-forEach-EventFiltersQuery$getEventFilterConnectionDTO$2$1 = false;
                        eventNameToCount.putIfAbsent(eventName, Boxing.boxInt((int)0));
                        v5 = eventNameToCount.get(eventName);
                        Intrinsics.checkNotNull(v5);
                        eventNameToCount.put(eventName, Boxing.boxInt((int)(((Number)v5).intValue() + 1)));
                    }
                }
                if (((Collection)dataSourceConfigs).isEmpty() == false) {
                    $this$forEach$iv = eventNameToCount;
                    $i$f$forEach = false;
                    $this$groupByTo$iv$iv = $this$forEach$iv.entrySet().iterator();
                    while ($this$groupByTo$iv$iv.hasNext()) {
                        dataSourceConfig = element$iv = (Map.Entry)$this$groupByTo$iv$iv.next();
                        $i$a$-forEach-EventFiltersQuery$getEventFilterConnectionDTO$3 = false;
                        key = (String)dataSourceConfig.getKey();
                        value = ((Number)dataSourceConfig.getValue()).intValue();
                        if (value == dataSourceConfigs.size()) {
                            eventFilters.add(new EventFilterDTO(key, null, EventFilterStateDTO.DROP));
                            continue;
                        }
                        eventFilters.add(new EventFilterDTO(key, null, EventFilterStateDTO.MIXED));
                    }
                }
                ** GOTO lbl188
            }
        }
        dataSourceId = (String)dataSourceIds.get(0);
        $continuation.L$0 = dataSourceIds;
        $continuation.L$1 = recentEventNames;
        $continuation.L$2 = eventFilters;
        $continuation.label = 3;
        v6 = this.getBlockedEventTypes(tenantId, dataSourceId, (Continuation<? super List<String>>)$continuation);
        if (v6 == var33_8) {
            return var33_8;
        }
        ** GOTO lbl177
        {
            case 3: {
                eventFilters = (List)$continuation.L$2;
                recentEventNames = (List)$continuation.L$1;
                dataSourceIds = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl177:
                // 2 sources

                v7 = (List)v6;
                if (v7 != null) {
                    $this$forEach$iv = v7;
                    $i$f$forEach = false;
                    for (T element$iv : $this$forEach$iv) {
                        eventName = (String)element$iv;
                        $i$a$-forEach-EventFiltersQuery$getEventFilterConnectionDTO$4 = false;
                        eventFilters.add(new EventFilterDTO(eventName, (String)dataSourceIds.get(0), EventFilterStateDTO.DROP));
                    }
                }
lbl188:
                // 4 sources

                $this$map$iv = eventFilters;
                $i$f$map = false;
                $i$f$forEach = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (E item$iv$iv : $this$mapTo$iv$iv) {
                    dataSourceConfig = (EventFilterDTO)item$iv$iv;
                    var30_58 = destination$iv$iv;
                    $i$a$-map-EventFiltersQuery$getEventFilterConnectionDTO$existingEventNames$1 = false;
                    var30_58.add(eventFilter.getEventName());
                }
                existingEventNames = (List)destination$iv$iv;
                $i$f$map = dataSourceIds;
                dataSourceIdsValue = ($i$f$map == null || $i$f$map.isEmpty() != false) != false ? null : (String)dataSourceIds.get(0);
                v8 = recentEventNames;
                if (v8 != null) {
                    $this$forEach$iv = v8;
                    $i$f$forEach = false;
                    for (T element$iv : $this$forEach$iv) {
                        recentEvent = (String)element$iv;
                        $i$a$-forEach-EventFiltersQuery$getEventFilterConnectionDTO$5 = false;
                        if (existingEventNames.contains(recentEvent)) continue;
                        eventFilters.add(new EventFilterDTO(recentEvent, dataSourceIdsValue, EventFilterStateDTO.PUBLISH));
                    }
                }
                return new EventFilterConnectionDTO(eventFilters);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getEventFilterConnectionDTO$default(EventFiltersQuery eventFiltersQuery, String string, List list, List list2, List list3, Continuation continuation, int n, Object object) {
        if ((n & 8) != 0) {
            list3 = null;
        }
        return eventFiltersQuery.getEventFilterConnectionDTO(string, list, list2, list3, (Continuation<? super EventFilterConnectionDTO>)continuation);
    }

    @NotNull
    public CompletionStage<EventFilterConnectionDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$getBlockedEventTypes(EventFiltersQuery $this, String tenantId, String dataSourceId, Continuation $completion) {
        return $this.getBlockedEventTypes(tenantId, dataSourceId, (Continuation<? super List<String>>)$completion);
    }
}

