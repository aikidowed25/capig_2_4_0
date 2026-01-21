/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator$DefaultImpls
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSummary
 *  com.github.benmanes.caffeine.cache.LoadingCache
 *  com.meta.business.cloudbridge.util.CacheUtilsKt
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineComponentType;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineHealthManagerMetrics;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.utils.PipelineHealthConstants;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSummary;
import com.github.benmanes.caffeine.cache.LoadingCache;
import com.meta.business.cloudbridge.util.CacheUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u000e\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0012J \u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000bJ&\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0086@\u00a2\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0086@\u00a2\u0006\u0002\u0010 J\u0018\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000RN\u0010\u0007\u001aB\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t\u0012\f\u0012\n \n*\u0004\u0018\u00010\u000b0\u000b \n* \u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t\u0012\f\u0012\n \n*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000RN\u0010\f\u001aB\u0012\f\u0012\n \n*\u0004\u0018\u00010\r0\r\u0012\f\u0012\n \n*\u0004\u0018\u00010\u000b0\u000b \n* \u0012\f\u0012\n \n*\u0004\u0018\u00010\r0\r\u0012\f\u0012\n \n*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineHealthManagerMetrics;", "", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;)V", "pipelineMetricsCache", "Lcom/github/benmanes/caffeine/cache/LoadingCache;", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineHealthManagerMetrics$PipelineCacheKey;", "kotlin.jvm.PlatformType", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$MetricsData;", "tenantMetricsCache", "", "getMetricsData", "pipelines", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;", "(Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetricsForPixel", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSummary;", "pixelId", "type", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineComponentType;", "metrics", "getPipelineMetrics", "tenantId", "pipelineId", "shouldRefreshCache", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantMetrics", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "groupPipelineMetrics", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineMetrics;", "pipeline", "PipelineCacheKey", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPipelineHealthManagerMetrics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineHealthManagerMetrics.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineHealthManagerMetrics\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,163:1\n1557#2:164\n1628#2,3:165\n1611#2,9:168\n1863#2:177\n1864#2:180\n1620#2:181\n1557#2:182\n1628#2,3:183\n1611#2,9:186\n1863#2:195\n1864#2:197\n1620#2:198\n1368#2:199\n1454#2,2:200\n1557#2:202\n1628#2,3:203\n1456#2,3:206\n1368#2:209\n1454#2,2:210\n1557#2:212\n1628#2,3:213\n1456#2,3:216\n1246#2,4:221\n1#3:178\n1#3:179\n1#3:196\n462#4:219\n412#4:220\n*S KotlinDebug\n*F\n+ 1 PipelineHealthManagerMetrics.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineHealthManagerMetrics\n*L\n87#1:164\n87#1:165,3\n89#1:168,9\n89#1:177\n89#1:180\n89#1:181\n95#1:182\n95#1:183,3\n97#1:186,9\n97#1:195\n97#1:197\n97#1:198\n142#1:199\n142#1:200,2\n142#1:202\n142#1:203,3\n142#1:206,3\n143#1:209\n143#1:210,2\n143#1:212\n143#1:213,3\n143#1:216,3\n153#1:221,4\n89#1:179\n97#1:196\n153#1:219\n153#1:220\n*E\n"})
public final class PipelineHealthManagerMetrics {
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final PipelineManager pipelineManager;
    private final LoadingCache<PipelineCacheKey, PipelineHealthConstants.MetricsData> pipelineMetricsCache;
    private final LoadingCache<String, PipelineHealthConstants.MetricsData> tenantMetricsCache;

    @Inject
    public PipelineHealthManagerMetrics(@NotNull MetricsAggregator metricsAggregator, @NotNull PipelineManager pipelineManager) {
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        this.metricsAggregator = metricsAggregator;
        this.pipelineManager = pipelineManager;
        this.pipelineMetricsCache = CacheUtilsKt.defaultCache-QTBD994((long)PipelineHealthConstants.INSTANCE.getMETRICS_CACHE_REFRESH_TTL-UwyO8pc(), (long)PipelineHealthConstants.INSTANCE.getMETRICS_CACHE_EXPIRE_TTL-UwyO8pc()).build(arg_0 -> PipelineHealthManagerMetrics.pipelineMetricsCache$lambda$0((Function1)new Function1<PipelineCacheKey, PipelineHealthConstants.MetricsData>(this){
            final /* synthetic */ PipelineHealthManagerMetrics this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final PipelineHealthConstants.MetricsData invoke(PipelineCacheKey cacheKey) {
                return (PipelineHealthConstants.MetricsData)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super PipelineHealthConstants.MetricsData>, Object>(this.this$0, cacheKey, null){
                    int label;
                    final /* synthetic */ PipelineHealthManagerMetrics this$0;
                    final /* synthetic */ PipelineCacheKey $cacheKey;
                    {
                        this.this$0 = $receiver;
                        this.$cacheKey = $cacheKey;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                this.label = 1;
                                v0 = PipelineManager.getPipeline$default(PipelineHealthManagerMetrics.access$getPipelineManager$p(this.this$0), this.$cacheKey.getTenantId(), this.$cacheKey.getPipelineId(), null, null, null, false, (Continuation)this, 60, null);
                                if (v0 == var3_2) {
                                    return var3_2;
                                }
                                ** GOTO lbl13
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl13:
                                // 2 sources

                                pipeline = (PipelineDTO)v0;
                                this.label = 2;
                                v1 = PipelineHealthManagerMetrics.access$getMetricsData(this.this$0, CollectionsKt.listOf((Object)pipeline), (Continuation)this);
                                if (v1 == var3_2) {
                                    return var3_2;
                                }
                                ** GOTO lbl22
                            }
                            case 2: {
                                ResultKt.throwOnFailure((Object)$result);
                                v1 = $result;
lbl22:
                                // 2 sources

                                return v1;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super PipelineHealthConstants.MetricsData> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)1, null);
            }
        }, arg_0));
        this.tenantMetricsCache = CacheUtilsKt.defaultCache-QTBD994((long)PipelineHealthConstants.INSTANCE.getMETRICS_CACHE_REFRESH_TTL-UwyO8pc(), (long)PipelineHealthConstants.INSTANCE.getMETRICS_CACHE_EXPIRE_TTL-UwyO8pc()).build(arg_0 -> PipelineHealthManagerMetrics.tenantMetricsCache$lambda$1((Function1)new Function1<String, PipelineHealthConstants.MetricsData>(this){
            final /* synthetic */ PipelineHealthManagerMetrics this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final PipelineHealthConstants.MetricsData invoke(String tenantId) {
                return (PipelineHealthConstants.MetricsData)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super PipelineHealthConstants.MetricsData>, Object>(this.this$0, tenantId, null){
                    int label;
                    final /* synthetic */ PipelineHealthManagerMetrics this$0;
                    final /* synthetic */ String $tenantId;
                    {
                        this.this$0 = $receiver;
                        this.$tenantId = $tenantId;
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
                                v0 = PipelineHealthManagerMetrics.access$getPipelineManager$p(this.this$0);
                                var3_3 = this.$tenantId;
                                Intrinsics.checkNotNull((Object)var3_3);
                                this.label = 1;
                                v1 = v0.getPipelines(var3_3, (Continuation<? super List<PipelineDTO>>)((Continuation)this));
                                if (v1 == var4_2) {
                                    return var4_2;
                                }
                                ** GOTO lbl16
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
                                v1 = $result;
lbl16:
                                // 2 sources

                                pipelines = (List)v1;
                                this.label = 2;
                                v2 = PipelineHealthManagerMetrics.access$getMetricsData(this.this$0, pipelines, (Continuation)this);
                                if (v2 == var4_2) {
                                    return var4_2;
                                }
                                ** GOTO lbl25
                            }
                            case 2: {
                                ResultKt.throwOnFailure((Object)$result);
                                v2 = $result;
lbl25:
                                // 2 sources

                                return v2;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super PipelineHealthConstants.MetricsData> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)1, null);
            }
        }, arg_0));
    }

    @Nullable
    public final Object getTenantMetrics(@NotNull String tenantId, boolean shouldRefreshCache, @NotNull Continuation<? super PipelineHealthConstants.MetricsData> $completion) {
        if (shouldRefreshCache) {
            this.tenantMetricsCache.invalidate((Object)tenantId);
        }
        Object object = this.tenantMetricsCache.get((Object)tenantId);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return object;
    }

    @Nullable
    public final Object getPipelineMetrics(@NotNull String tenantId, @NotNull String pipelineId, boolean shouldRefreshCache, @NotNull Continuation<? super PipelineHealthConstants.MetricsData> $completion) {
        PipelineCacheKey key = new PipelineCacheKey(tenantId, pipelineId);
        if (shouldRefreshCache) {
            this.pipelineMetricsCache.invalidate((Object)key);
        }
        Object object = this.pipelineMetricsCache.get((Object)key);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return object;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public final PipelineHealthConstants.PipelineMetrics groupPipelineMetrics(@NotNull PipelineDTO pipeline, @NotNull PipelineHealthConstants.MetricsData metrics2) {
        long l;
        long l2;
        long l3;
        void $this$mapNotNullTo$iv$iv;
        void $this$mapTo$iv$iv;
        Object element$iv$iv$iv;
        void $this$mapNotNullTo$iv$iv2;
        Collection collection;
        void $this$mapTo$iv$iv2;
        Intrinsics.checkNotNullParameter((Object)pipeline, (String)"pipeline");
        Intrinsics.checkNotNullParameter((Object)metrics2, (String)"metrics");
        Iterable $this$map$iv = pipeline.getDataSources();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Iterable destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv2) {
            void it;
            DataSourceDTO dataSourceDTO = (DataSourceDTO)item$iv$iv;
            collection = destination$iv$iv;
            boolean bl = false;
            collection.add(it.getId());
        }
        List sourceIds = (List)destination$iv$iv;
        Iterable $this$mapNotNull$iv = sourceIds;
        boolean $i$f$mapNotNull = false;
        destination$iv$iv = $this$mapNotNull$iv;
        Iterable<Pair> destination$iv$iv2 = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv2;
        boolean $i$f$forEach = false;
        Iterator bl = $this$forEach$iv$iv$iv.iterator();
        while (bl.hasNext()) {
            Pair pair;
            Object element$iv$iv = element$iv$iv$iv = bl.next();
            boolean bl2 = false;
            String id = (String)element$iv$iv;
            boolean bl3 = false;
            if (this.getMetricsForPixel(id, PipelineComponentType.DATA_SOURCE, metrics2) != null) {
                EventMetricsSummary it;
                boolean bl4 = false;
                pair = TuplesKt.to((Object)id, (Object)it);
            } else {
                pair = null;
            }
            if (pair == null) continue;
            Pair it$iv$iv = pair;
            boolean bl5 = false;
            destination$iv$iv2.add(it$iv$iv);
        }
        Map sourcesMetrics = MapsKt.toMap((Iterable)((List)destination$iv$iv2));
        Iterable $this$map$iv2 = pipeline.getDataDestinations();
        boolean $i$f$map2 = false;
        destination$iv$iv2 = $this$map$iv2;
        Iterable destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
        boolean $i$f$mapTo2 = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            element$iv$iv$iv = (DataDestinationDTO)item$iv$iv;
            collection = destination$iv$iv3;
            boolean bl6 = false;
            collection.add(it.getId());
        }
        List destinationIds = (List)destination$iv$iv3;
        Iterable $this$mapNotNull$iv2 = destinationIds;
        boolean $i$f$mapNotNull2 = false;
        destination$iv$iv3 = $this$mapNotNull$iv2;
        Collection destination$iv$iv4 = new ArrayList();
        boolean $i$f$mapNotNullTo2 = false;
        void $this$forEach$iv$iv$iv2 = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach22 = false;
        Iterator bl6 = $this$forEach$iv$iv$iv2.iterator();
        while (bl6.hasNext()) {
            Pair pair;
            Object element$iv$iv$iv2;
            Object element$iv$iv = element$iv$iv$iv2 = bl6.next();
            boolean bl7 = false;
            String id = (String)element$iv$iv;
            boolean bl8 = false;
            if (this.getMetricsForPixel(id, PipelineComponentType.DATA_DESTINATION, metrics2) != null) {
                EventMetricsSummary it;
                boolean bl9 = false;
                pair = TuplesKt.to((Object)id, (Object)it);
            } else {
                pair = null;
            }
            if (pair == null) continue;
            Pair it$iv$iv = pair;
            boolean bl10 = false;
            destination$iv$iv4.add(it$iv$iv);
        }
        Map destinationsMetrics = MapsKt.toMap((Iterable)((List)destination$iv$iv4));
        if (sourcesMetrics.isEmpty() && !((Collection)sourceIds).isEmpty() || destinationsMetrics.isEmpty() && !((Collection)destinationIds).isEmpty()) {
            return null;
        }
        Iterable iterable2 = sourcesMetrics.values();
        long l4 = 0L;
        for (Object t : iterable2) {
            void it;
            EventMetricsSummary $i$f$forEach22 = (EventMetricsSummary)t;
            l3 = l4;
            boolean bl11 = false;
            l2 = it.getEventsReceived();
            l4 = l3 + l2;
        }
        iterable2 = destinationsMetrics.values();
        l3 = l4;
        l4 = 0L;
        for (Object t : iterable2) {
            EventMetricsSummary it = (EventMetricsSummary)t;
            l2 = l4;
            boolean bl12 = false;
            l = it.getEventsSent();
            l4 = l2 + l;
        }
        l2 = l4;
        iterable2 = destinationsMetrics.values();
        l4 = 0L;
        for (Object t : iterable2) {
            EventMetricsSummary it = (EventMetricsSummary)t;
            l = l4;
            boolean bl13 = false;
            long l5 = it.getEventsError();
            l4 = l + l5;
        }
        long l6 = l = l4;
        long l7 = l2;
        long l8 = l3;
        EventMetricsSummary aggregateMetrics = new EventMetricsSummary(l8, l7, l6);
        return new PipelineHealthConstants.PipelineMetrics(aggregateMetrics, sourcesMetrics, destinationsMetrics);
    }

    @Nullable
    public final EventMetricsSummary getMetricsForPixel(@NotNull String pixelId, @NotNull PipelineComponentType type, @NotNull PipelineHealthConstants.MetricsData metrics2) {
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        Intrinsics.checkNotNullParameter((Object)metrics2, (String)"metrics");
        return switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1 -> {
                EventMetricsSummary v0 = metrics2.getData().get(pixelId);
                if (v0 != null) {
                    EventMetricsSummary it = v0;
                    boolean $i$a$-let-PipelineHealthManagerMetrics$getMetricsForPixel$1 = false;
                    yield new EventMetricsSummary(it.getEventsReceived(), 0L, 0L);
                }
                yield null;
            }
            case 2 -> {
                EventMetricsSummary v2 = metrics2.getData().get(pixelId);
                if (v2 != null) {
                    EventMetricsSummary it = v2;
                    boolean $i$a$-let-PipelineHealthManagerMetrics$getMetricsForPixel$2 = false;
                    yield new EventMetricsSummary(0L, it.getEventsSent(), it.getEventsError());
                }
                yield null;
            }
            default -> null;
        };
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    private final Object getMetricsData(Collection<PipelineDTO> var1_1, Continuation<? super PipelineHealthConstants.MetricsData> $completion) {
        if (!($completion instanceof getMetricsData.1)) ** GOTO lbl-1000
        var28_3 = $completion;
        if ((var28_3.label & -2147483648) != 0) {
            var28_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ PipelineHealthManagerMetrics this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineHealthManagerMetrics.access$getMetricsData(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var30_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$flatMap$iv = (Iterable)pipelines;
                $i$f$flatMap = false;
                var6_9 = $this$flatMap$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>();
                $i$f$flatMapTo = false;
                for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
                    it = (PipelineDTO)element$iv$iv;
                    $i$a$-flatMap-PipelineHealthManagerMetrics$getMetricsData$sourceIds$1 = false;
                    $this$map$iv = it.getDataSources();
                    $i$f$map = false;
                    var15_28 = $this$map$iv;
                    destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (Object item$iv$iv : $this$mapTo$iv$iv) {
                        var20_40 = (DataSourceDTO)item$iv$iv;
                        var21_41 = destination$iv$iv /* !! */ ;
                        $i$a$-map-PipelineHealthManagerMetrics$getMetricsData$sourceIds$1$1 = false;
                        var21_41.add(source.getId());
                    }
                    list$iv$iv = (List)destination$iv$iv /* !! */ ;
                    CollectionsKt.addAll((Collection)destination$iv$iv /* !! */ , (Iterable)list$iv$iv);
                }
                sourceIds = CollectionsKt.toSet((Iterable)((List)destination$iv$iv /* !! */ ));
                $this$flatMap$iv = (Iterable)pipelines;
                $i$f$flatMap = false;
                destination$iv$iv /* !! */  = $this$flatMap$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$flatMapTo = false;
                for (E element$iv$iv : $this$flatMapTo$iv$iv) {
                    it = (PipelineDTO)element$iv$iv;
                    $i$a$-flatMap-PipelineHealthManagerMetrics$getMetricsData$destinationIds$1 = false;
                    $this$map$iv = it.getDataDestinations();
                    $i$f$map = false;
                    destination$iv$iv /* !! */  = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (E item$iv$iv : $this$mapTo$iv$iv) {
                        var21_41 = (DataDestinationDTO)item$iv$iv;
                        $i$a$-map-PipelineHealthManagerMetrics$getMetricsData$sourceIds$1$1 = destination$iv$iv;
                        $i$a$-map-PipelineHealthManagerMetrics$getMetricsData$destinationIds$1$1 = false;
                        $i$a$-map-PipelineHealthManagerMetrics$getMetricsData$sourceIds$1$1.add(dest.getId());
                    }
                    list$iv$iv = (List)destination$iv$iv;
                    CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                }
                destinationIds = CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
                pixelIds = SetsKt.plus((Set)sourceIds, (Iterable)destinationIds);
                $this$flatMapTo$iv$iv = new String[]{"received", "sent", "publish_failed"};
                categories = SetsKt.setOf((Object[])$this$flatMapTo$iv$iv);
                $continuation.label = 1;
                v0 = MetricsAggregator.DefaultImpls.fetchCountsByPixelsAndCategories$default((MetricsAggregator)this.metricsAggregator, (Set)pixelIds, (Set)categories, (int)PipelineHealthConstants.INSTANCE.getTIME_WINDOW(), (long)0L, (Continuation)$continuation, (int)8, null);
                if (v0 == var30_5) {
                    return var30_5;
                }
                ** GOTO lbl73
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl73:
                // 2 sources

                $this$mapValues$iv = metrics = (Map)v0;
                $i$f$mapValues = false;
                element$iv$iv = $this$mapValues$iv;
                destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                $i$f$mapValuesTo = false;
                $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                $i$f$associateByTo = false;
                for (T element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                    destination$iv$iv = (Map.Entry)element$iv$iv$iv;
                    var18_37 = destination$iv$iv;
                    $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv = false;
                    var20_40 = (Map.Entry)element$iv$iv$iv;
                    var25_49 = it$iv$iv.getKey();
                    var24_48 = var18_37;
                    $i$a$-mapValues-PipelineHealthManagerMetrics$getMetricsData$2 = false;
                    counters = (Map)var20_40.getValue();
                    v1 = (EventCounter)counters.get("received");
                    v2 = (EventCounter)counters.get("sent");
                    v3 = (EventCounter)counters.get("publish_failed");
                    var26_50 = new EventMetricsSummary(v1 != null ? v1.getCount() : 0L, v2 != null ? v2.getCount() : 0L, v3 != null ? v3.getCount() : 0L);
                    var24_48.put(var25_49, var26_50);
                }
                var29_51 = destination$iv$iv;
                return new PipelineHealthConstants.MetricsData(var29_51);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final PipelineHealthConstants.MetricsData pipelineMetricsCache$lambda$0(Function1 $tmp0, Object p0) {
        return (PipelineHealthConstants.MetricsData)$tmp0.invoke(p0);
    }

    private static final PipelineHealthConstants.MetricsData tenantMetricsCache$lambda$1(Function1 $tmp0, Object p0) {
        return (PipelineHealthConstants.MetricsData)$tmp0.invoke(p0);
    }

    public static final /* synthetic */ Object access$getMetricsData(PipelineHealthManagerMetrics $this, Collection pipelines, Continuation $completion) {
        return $this.getMetricsData(pipelines, (Continuation<? super PipelineHealthConstants.MetricsData>)$completion);
    }

    public static final /* synthetic */ PipelineManager access$getPipelineManager$p(PipelineHealthManagerMetrics $this) {
        return $this.pipelineManager;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineHealthManagerMetrics$PipelineCacheKey;", "", "tenantId", "", "pipelineId", "(Ljava/lang/String;Ljava/lang/String;)V", "getPipelineId", "()Ljava/lang/String;", "getTenantId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    private static final class PipelineCacheKey {
        @NotNull
        private final String tenantId;
        @NotNull
        private final String pipelineId;

        public PipelineCacheKey(@NotNull String tenantId, @NotNull String pipelineId) {
            Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
            Intrinsics.checkNotNullParameter((Object)pipelineId, (String)"pipelineId");
            this.tenantId = tenantId;
            this.pipelineId = pipelineId;
        }

        @NotNull
        public final String getTenantId() {
            return this.tenantId;
        }

        @NotNull
        public final String getPipelineId() {
            return this.pipelineId;
        }

        @NotNull
        public final String component1() {
            return this.tenantId;
        }

        @NotNull
        public final String component2() {
            return this.pipelineId;
        }

        @NotNull
        public final PipelineCacheKey copy(@NotNull String tenantId, @NotNull String pipelineId) {
            Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
            Intrinsics.checkNotNullParameter((Object)pipelineId, (String)"pipelineId");
            return new PipelineCacheKey(tenantId, pipelineId);
        }

        public static /* synthetic */ PipelineCacheKey copy$default(PipelineCacheKey pipelineCacheKey, String string, String string2, int n, Object object) {
            if ((n & 1) != 0) {
                string = pipelineCacheKey.tenantId;
            }
            if ((n & 2) != 0) {
                string2 = pipelineCacheKey.pipelineId;
            }
            return pipelineCacheKey.copy(string, string2);
        }

        @NotNull
        public String toString() {
            return "PipelineCacheKey(tenantId=" + this.tenantId + ", pipelineId=" + this.pipelineId + ")";
        }

        public int hashCode() {
            int result = this.tenantId.hashCode();
            result = result * 31 + this.pipelineId.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PipelineCacheKey)) {
                return false;
            }
            PipelineCacheKey pipelineCacheKey = (PipelineCacheKey)other;
            if (!Intrinsics.areEqual((Object)this.tenantId, (Object)pipelineCacheKey.tenantId)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.pipelineId, (Object)pipelineCacheKey.pipelineId);
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[PipelineComponentType.values().length];
            try {
                nArray[PipelineComponentType.DATA_SOURCE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[PipelineComponentType.DATA_DESTINATION.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

