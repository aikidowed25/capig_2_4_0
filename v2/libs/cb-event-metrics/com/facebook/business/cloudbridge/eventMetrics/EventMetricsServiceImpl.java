/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.impl.utils.EventNameUtils
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.metrics.MetricsDbDao
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsService
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainMetricsConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventNameCounterMetricsConfig
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.AwaitKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Deferred
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.eventMetrics;

import com.facebook.business.cloudbridge.cb.telemetry.impl.utils.EventNameUtils;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.metrics.MetricsDbDao;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsService;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceImpl;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainMetricsConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventNameCounterMetricsConfig;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0014\u0018\u0000 82\u00020\u0001:\u00018B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010J\"\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u0002J(\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u0015H\u0002J4\u0010\u001a\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001c0\u0015\u0012\u0004\u0012\u00020\u001d0\u001b2\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001c0\u0015H\u0002J\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u0002J.\u0010 \u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0!0\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u0002J:\u0010\"\u001a \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0!0\u001b2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u0015H\u0002J0\u0010$\u001a\u00020%2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u0015H\u0096@\u00a2\u0006\u0002\u0010&J\u000e\u0010'\u001a\u00020%H\u0096@\u00a2\u0006\u0002\u0010(J&\u0010)\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010+J\u001c\u0010,\u001a\u00020%2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u0096@\u00a2\u0006\u0002\u0010-J\"\u0010.\u001a\u00020%2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00190\u0015H\u0096@\u00a2\u0006\u0002\u0010/J\u000e\u00100\u001a\u00020%H\u0096@\u00a2\u0006\u0002\u0010(J\u001e\u00101\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u00103J*\u00104\u001a\u00020%2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000f0!2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000f0!H\u0082@\u00a2\u0006\u0002\u00107R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00069"}, d2={"Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsServiceImpl;", "Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsService;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "metricsDbDao", "Lcom/facebook/business/cloudbridge/dao/metrics/MetricsDbDao;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "infraTelemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "(Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Lcom/facebook/business/cloudbridge/dao/metrics/MetricsDbDao;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;)V", "getEventCounterForDataId", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventNameCounterMetricsConfig;", "dataId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEventDomainForTenantId", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainMetricsConfig;", "tenantId", "listToDomainMetricsConfig", "", "domainList", "mapToEventMetricsCounterMetricsConfig", "eventMetricsCounterMap", "", "processCountersForCategory", "Lkotlin/Pair;", "", "", "processDomainsForCategory", "domains", "processDomainsWithLimit", "", "processEventCountersWithLimit", "eventCounters", "saveAllEventMetrics", "", "(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveEventDomainMetrics", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveEventDomainMetricsForDataId", "domainMetrics", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainMetricsConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveEventDomainMetricsFromList", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveEventMetricsCounterMetricsFromMap", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveEventNameCounterMetrics", "saveEventNameCounterMetricsForDataId", "eventNameCounterMetrics", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventNameCounterMetricsConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendHighVolumeMetricsTelemetry", "dataIdsWithManyDomains", "dataIdsWithManyEventNames", "(Ljava/util/Set;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-event-metrics.jar-java17"})
@SourceDebugExtension(value={"SMAP\nEventMetricsServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventMetricsServiceImpl.kt\ncom/facebook/business/cloudbridge/eventMetrics/EventMetricsServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,473:1\n1863#2,2:474\n1368#2:476\n1454#2,5:477\n1062#2:492\n1863#2,2:495\n216#3,2:482\n216#3:484\n216#3,2:485\n216#3,2:487\n217#3:489\n216#3,2:490\n216#3:494\n217#3:497\n1#4:493\n*S KotlinDebug\n*F\n+ 1 EventMetricsServiceImpl.kt\ncom/facebook/business/cloudbridge/eventMetrics/EventMetricsServiceImpl\n*L\n87#1:474,2\n121#1:476\n121#1:477,5\n359#1:492\n396#1:495,2\n203#1:482,2\n299#1:484\n303#1:485,2\n310#1:487,2\n299#1:489\n341#1:490,2\n388#1:494\n388#1:497\n*E\n"})
public final class EventMetricsServiceImpl
implements EventMetricsService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Counters counters;
    @NotNull
    private final MetricsDbDao metricsDbDao;
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    private final InfraTelemetryPublisher infraTelemetryPublisher;
    private static final int MAX_CUSTOM_EVENT_NAMES_LIMIT = 20;
    private static final int MAX_DOMAINS_LIMIT = 20;

    @Inject
    public EventMetricsServiceImpl(@NotNull Counters counters, @NotNull MetricsDbDao metricsDbDao, @NotNull DataSourceDbDao dataSourceDbDao, @NotNull InfraTelemetryPublisher infraTelemetryPublisher) {
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)metricsDbDao, (String)"metricsDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)infraTelemetryPublisher, (String)"infraTelemetryPublisher");
        this.counters = counters;
        this.metricsDbDao = metricsDbDao;
        this.dataSourceDbDao = dataSourceDbDao;
        this.infraTelemetryPublisher = infraTelemetryPublisher;
    }

    @Nullable
    public Object saveEventDomainMetricsFromList(@NotNull List<String> domainList, @NotNull Continuation<? super Unit> $completion) {
        Object object = CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, domainList, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ EventMetricsServiceImpl this$0;
            final /* synthetic */ List<String> $domainList;
            {
                this.this$0 = $receiver;
                this.$domainList = $domainList;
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
                        void $this$mapTo$iv$iv;
                        Map domainMap;
                        ResultKt.throwOnFailure((Object)object);
                        CoroutineScope $this$coroutineScope = (CoroutineScope)this.L$0;
                        Map $this$map$iv = domainMap = EventMetricsServiceImpl.access$listToDomainMetricsConfig(this.this$0, this.$domainList);
                        EventMetricsServiceImpl eventMetricsServiceImpl = this.this$0;
                        boolean $i$f$map = false;
                        Map map = $this$map$iv;
                        Collection destination$iv$iv = new ArrayList<E>($this$map$iv.size());
                        boolean $i$f$mapTo = false;
                        Iterator<Map.Entry<K, V>> iterator = $this$mapTo$iv$iv.entrySet().iterator();
                        while (iterator.hasNext()) {
                            void it;
                            Map.Entry<K, V> item$iv$iv;
                            Map.Entry<K, V> entry = item$iv$iv = iterator.next();
                            Collection collection = destination$iv$iv;
                            boolean bl = false;
                            collection.add(BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(eventMetricsServiceImpl, (Map.Entry<String, DomainMetricsConfig>)it, null){
                                int label;
                                final /* synthetic */ EventMetricsServiceImpl this$0;
                                final /* synthetic */ Map.Entry<String, DomainMetricsConfig> $it;
                                {
                                    this.this$0 = $receiver;
                                    this.$it = $it;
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
                                            v0 = EventMetricsServiceImpl.access$getDataSourceDbDao$p(this.this$0).getTenantId(this.$it.getKey(), (Continuation)this);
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

                                            if ((v1 = (String)v0) == null) {
                                                v1 = "";
                                            }
                                            tenantId = v1;
                                            this.label = 2;
                                            v2 = this.this$0.saveEventDomainMetricsForDataId(this.$it.getKey(), tenantId, this.$it.getValue(), (Continuation<? super Unit>)((Continuation)this));
                                            if (v2 == var3_2) {
                                                return var3_2;
                                            }
                                            ** GOTO lbl24
                                        }
                                        case 2: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            v2 = $result;
lbl24:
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
                            }), (int)3, null));
                        }
                        this.label = 1;
                        Object object3 = AwaitKt.awaitAll((Collection)((List)destination$iv$iv), (Continuation)((Continuation)this));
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
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public Object saveEventDomainMetrics(@NotNull Continuation<? super Unit> $completion) {
        Object object = CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ EventMetricsServiceImpl this$0;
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
                        void $this$mapTo$iv$iv;
                        Map domainMap;
                        ResultKt.throwOnFailure((Object)object);
                        CoroutineScope $this$coroutineScope = (CoroutineScope)this.L$0;
                        Map $this$map$iv = domainMap = EventMetricsServiceImpl.access$listToDomainMetricsConfig(this.this$0, CollectionsKt.toList((Iterable)EventMetricsServiceImpl.access$getCounters$p(this.this$0).getPixelCategoryDomains()));
                        EventMetricsServiceImpl eventMetricsServiceImpl = this.this$0;
                        boolean $i$f$map = false;
                        Map map = $this$map$iv;
                        Collection destination$iv$iv = new ArrayList<E>($this$map$iv.size());
                        boolean $i$f$mapTo = false;
                        Iterator<Map.Entry<K, V>> iterator = $this$mapTo$iv$iv.entrySet().iterator();
                        while (iterator.hasNext()) {
                            void it;
                            Map.Entry<K, V> item$iv$iv;
                            Map.Entry<K, V> entry = item$iv$iv = iterator.next();
                            Collection collection = destination$iv$iv;
                            boolean bl = false;
                            collection.add(BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(eventMetricsServiceImpl, (Map.Entry<String, DomainMetricsConfig>)it, null){
                                int label;
                                final /* synthetic */ EventMetricsServiceImpl this$0;
                                final /* synthetic */ Map.Entry<String, DomainMetricsConfig> $it;
                                {
                                    this.this$0 = $receiver;
                                    this.$it = $it;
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
                                            v0 = EventMetricsServiceImpl.access$getDataSourceDbDao$p(this.this$0).getTenantId(this.$it.getKey(), (Continuation)this);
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

                                            if ((v1 = (String)v0) == null) {
                                                v1 = "";
                                            }
                                            tenantId = v1;
                                            this.label = 2;
                                            v2 = this.this$0.saveEventDomainMetricsForDataId(this.$it.getKey(), tenantId, this.$it.getValue(), (Continuation<? super Unit>)((Continuation)this));
                                            if (v2 == var3_2) {
                                                return var3_2;
                                            }
                                            ** GOTO lbl24
                                        }
                                        case 2: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            v2 = $result;
lbl24:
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
                            }), (int)3, null));
                        }
                        this.label = 1;
                        Object object3 = AwaitKt.awaitAll((Collection)((List)destination$iv$iv), (Continuation)((Continuation)this));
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
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Map<String, DomainMetricsConfig> listToDomainMetricsConfig(List<String> domainList) {
        Map result = new LinkedHashMap();
        Iterable $this$forEach$iv = domainList;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            String domainString = (String)element$iv;
            boolean bl = false;
            String[] stringArray = new String[]{"."};
            List list = StringsKt.split$default((CharSequence)domainString, (String[])stringArray, (boolean)false, (int)3, (int)2, null);
            String dataId = (String)list.get(0);
            String category = (String)list.get(1);
            String domain = (String)list.get(2);
            if (!Intrinsics.areEqual((Object)category, (Object)"received")) continue;
            result.merge(dataId, new DomainMetricsConfig(CollectionsKt.listOf((Object)domain)), (arg_0, arg_1) -> EventMetricsServiceImpl.listToDomainMetricsConfig$lambda$1$lambda$0((Function2)new Function2<DomainMetricsConfig, DomainMetricsConfig, DomainMetricsConfig>(domain){
                final /* synthetic */ String $domain;
                {
                    this.$domain = $domain;
                    super(2);
                }

                public final DomainMetricsConfig invoke(DomainMetricsConfig existing, DomainMetricsConfig domainMetricsConfig) {
                    Intrinsics.checkNotNullParameter((Object)existing, (String)"existing");
                    Intrinsics.checkNotNullParameter((Object)domainMetricsConfig, (String)"<anonymous parameter 1>");
                    return new DomainMetricsConfig(CollectionsKt.plus((Collection)existing.getDomainNames(), (Object)this.$domain));
                }
            }, arg_0, arg_1));
        }
        return result;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object saveEventDomainMetricsForDataId(@NotNull String var1_1, @NotNull String var2_2, @NotNull DomainMetricsConfig var3_3, @NotNull Continuation<? super Unit> $completion) {
        block12: {
            if (!($completion instanceof saveEventDomainMetricsForDataId.1)) ** GOTO lbl-1000
            var17_5 = $completion;
            if ((var17_5.label & -2147483648) != 0) {
                var17_5.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    /* synthetic */ Object result;
                    final /* synthetic */ EventMetricsServiceImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.saveEventDomainMetricsForDataId(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var18_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.L$1 = dataId;
                    $continuation.L$2 = tenantId;
                    $continuation.L$3 = domainMetrics;
                    $continuation.label = 1;
                    v0 = this.metricsDbDao.getDomainMetricsForTenant(tenantId, (Continuation)$continuation);
                    if (v0 == var18_7) {
                        return var18_7;
                    }
                    ** GOTO lbl28
                }
                case 1: {
                    domainMetrics = (DomainMetricsConfig)$continuation.L$3;
                    tenantId = (String)$continuation.L$2;
                    dataId = (String)$continuation.L$1;
                    this = (EventMetricsServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl28:
                    // 2 sources

                    if (!(existDomainMetrics = (List)v0).isEmpty()) break;
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.label = 2;
                    v1 = this.metricsDbDao.updateDomainMetrics(dataId, tenantId, domainMetrics, (Continuation)$continuation);
                    if (v1 == var18_7) {
                        return var18_7;
                    }
                    ** GOTO lbl41
                }
                case 2: {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl41:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
            $this$flatMap$iv = existDomainMetrics;
            $i$f$flatMap = false;
            var9_11 = $this$flatMap$iv;
            destination$iv$iv = new ArrayList<E>();
            $i$f$flatMapTo = false;
            for (T element$iv$iv : $this$flatMapTo$iv$iv) {
                it = (DomainMetricsConfig)element$iv$iv;
                $i$a$-flatMap-EventMetricsServiceImpl$saveEventDomainMetricsForDataId$existDomains$1 = false;
                list$iv$iv = it.getDomainNames();
                CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
            }
            existDomains = CollectionsKt.distinct((Iterable)((List)destination$iv$iv));
            domains = CollectionsKt.distinct((Iterable)CollectionsKt.plus((Collection)domainMetrics.getDomainNames(), (Iterable)existDomains));
            if (Intrinsics.areEqual((Object)domains, (Object)existDomains)) break block12;
            $continuation.L$0 = null;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.label = 3;
            v2 = this.metricsDbDao.updateDomainMetrics(dataId, tenantId, new DomainMetricsConfig(domains), (Continuation)$continuation);
            if (v2 == var18_7) {
                return var18_7;
            }
            ** GOTO lbl69
            {
                case 3: {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl69:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getEventDomainForTenantId(@NotNull String tenantId, @NotNull Continuation<? super List<DomainMetricsConfig>> $completion) {
        return this.metricsDbDao.getDomainMetricsForTenant(tenantId, $completion);
    }

    @Nullable
    public Object saveEventNameCounterMetrics(@NotNull Continuation<? super Unit> $completion) {
        Object object = CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ EventMetricsServiceImpl this$0;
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
                        void $this$mapTo$iv$iv;
                        Map eventNameCounterMap;
                        ResultKt.throwOnFailure((Object)object);
                        CoroutineScope $this$coroutineScope = (CoroutineScope)this.L$0;
                        Map $this$map$iv = eventNameCounterMap = EventMetricsServiceImpl.access$mapToEventMetricsCounterMetricsConfig(this.this$0, EventMetricsServiceImpl.access$getCounters$p(this.this$0).getPixelCategoryEventNameCounter());
                        EventMetricsServiceImpl eventMetricsServiceImpl = this.this$0;
                        boolean $i$f$map = false;
                        Map map = $this$map$iv;
                        Collection destination$iv$iv = new ArrayList<E>($this$map$iv.size());
                        boolean $i$f$mapTo = false;
                        Iterator<Map.Entry<K, V>> iterator = $this$mapTo$iv$iv.entrySet().iterator();
                        while (iterator.hasNext()) {
                            void it;
                            Map.Entry<K, V> item$iv$iv;
                            Map.Entry<K, V> entry = item$iv$iv = iterator.next();
                            Collection collection = destination$iv$iv;
                            boolean bl = false;
                            collection.add(BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(eventMetricsServiceImpl, (Map.Entry<String, EventNameCounterMetricsConfig>)it, null){
                                int label;
                                final /* synthetic */ EventMetricsServiceImpl this$0;
                                final /* synthetic */ Map.Entry<String, EventNameCounterMetricsConfig> $it;
                                {
                                    this.this$0 = $receiver;
                                    this.$it = $it;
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
                                            Object object3 = this.this$0.saveEventNameCounterMetricsForDataId(this.$it.getKey(), this.$it.getValue(), (Continuation<? super Unit>)((Continuation)this));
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
                            }), (int)3, null));
                        }
                        this.label = 1;
                        Object object3 = AwaitKt.awaitAll((Collection)((List)destination$iv$iv), (Continuation)((Continuation)this));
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
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public Object saveEventNameCounterMetricsForDataId(@NotNull String dataId, @NotNull EventNameCounterMetricsConfig eventNameCounterMetrics, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.metricsDbDao.insertEventNameCounterMetrics(dataId, Instant.now().getEpochSecond(), eventNameCounterMetrics, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public Object saveEventMetricsCounterMetricsFromMap(@NotNull Map<String, Integer> eventMetricsCounterMap, @NotNull Continuation<? super Unit> $completion) {
        Object object = CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, eventMetricsCounterMap, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ EventMetricsServiceImpl this$0;
            final /* synthetic */ Map<String, Integer> $eventMetricsCounterMap;
            {
                this.this$0 = $receiver;
                this.$eventMetricsCounterMap = $eventMetricsCounterMap;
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
                        void $this$mapTo$iv$iv;
                        Map eventMetricsCounterConfigMap;
                        ResultKt.throwOnFailure((Object)object);
                        CoroutineScope $this$coroutineScope = (CoroutineScope)this.L$0;
                        Map $this$map$iv = eventMetricsCounterConfigMap = EventMetricsServiceImpl.access$mapToEventMetricsCounterMetricsConfig(this.this$0, this.$eventMetricsCounterMap);
                        EventMetricsServiceImpl eventMetricsServiceImpl = this.this$0;
                        boolean $i$f$map = false;
                        Map map = $this$map$iv;
                        Collection destination$iv$iv = new ArrayList<E>($this$map$iv.size());
                        boolean $i$f$mapTo = false;
                        Iterator<Map.Entry<K, V>> iterator = $this$mapTo$iv$iv.entrySet().iterator();
                        while (iterator.hasNext()) {
                            void it;
                            Map.Entry<K, V> item$iv$iv;
                            Map.Entry<K, V> entry = item$iv$iv = iterator.next();
                            Collection collection = destination$iv$iv;
                            boolean bl = false;
                            collection.add(BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(eventMetricsServiceImpl, (Map.Entry<String, EventNameCounterMetricsConfig>)it, null){
                                int label;
                                final /* synthetic */ EventMetricsServiceImpl this$0;
                                final /* synthetic */ Map.Entry<String, EventNameCounterMetricsConfig> $it;
                                {
                                    this.this$0 = $receiver;
                                    this.$it = $it;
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
                                            Object object3 = this.this$0.saveEventNameCounterMetricsForDataId(this.$it.getKey(), this.$it.getValue(), (Continuation<? super Unit>)((Continuation)this));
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
                            }), (int)3, null));
                        }
                        this.label = 1;
                        Object object3 = AwaitKt.awaitAll((Collection)((List)destination$iv$iv), (Continuation)((Continuation)this));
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
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Map<String, EventNameCounterMetricsConfig> mapToEventMetricsCounterMetricsConfig(Map<String, Integer> eventMetricsCounterMap) {
        Map result = new LinkedHashMap();
        Map<String, Integer> $this$forEach$iv = eventMetricsCounterMap;
        boolean $i$f$forEach = false;
        Iterator<Map.Entry<String, Integer>> iterator = $this$forEach$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            Map map;
            Map map2;
            Map.Entry<String, Integer> element$iv;
            Map.Entry<String, Integer> entry = element$iv = iterator.next();
            boolean bl = false;
            String key = entry.getKey();
            int value = ((Number)entry.getValue()).intValue();
            String[] stringArray = new String[]{"."};
            List list = StringsKt.split$default((CharSequence)key, (String[])stringArray, (boolean)false, (int)3, (int)2, null);
            String dataId = (String)list.get(0);
            String category = (String)list.get(1);
            String eventName = (String)list.get(2);
            long count = value;
            String string = category;
            if (Intrinsics.areEqual((Object)string, (Object)"sent")) {
                map2 = MapsKt.mapOf((Pair)TuplesKt.to((Object)eventName, (Object)count));
                map = MapsKt.emptyMap();
                result.merge(dataId, new EventNameCounterMetricsConfig(map, map2), (arg_0, arg_1) -> EventMetricsServiceImpl.mapToEventMetricsCounterMetricsConfig$lambda$5$lambda$3((Function2)new Function2<EventNameCounterMetricsConfig, EventNameCounterMetricsConfig, EventNameCounterMetricsConfig>(eventName, count){
                    final /* synthetic */ String $eventName;
                    final /* synthetic */ long $count;
                    {
                        this.$eventName = $eventName;
                        this.$count = $count;
                        super(2);
                    }

                    public final EventNameCounterMetricsConfig invoke(EventNameCounterMetricsConfig existing, EventNameCounterMetricsConfig eventNameCounterMetricsConfig) {
                        Intrinsics.checkNotNullParameter((Object)existing, (String)"existing");
                        Intrinsics.checkNotNullParameter((Object)eventNameCounterMetricsConfig, (String)"<anonymous parameter 1>");
                        Map map = MapsKt.toMutableMap((Map)existing.getSentEventNameCounter());
                        String string = this.$eventName;
                        long l = this.$count;
                        Map $this$invoke_u24lambda_u240 = map;
                        boolean bl = false;
                        $this$invoke_u24lambda_u240.put(string, l);
                        Map updatedSentCounter = map;
                        map = existing.getReceivedEventNameCounter();
                        return new EventNameCounterMetricsConfig(map, updatedSentCounter);
                    }
                }, arg_0, arg_1));
                continue;
            }
            if (!Intrinsics.areEqual((Object)string, (Object)"received")) continue;
            map2 = MapsKt.emptyMap();
            map = MapsKt.mapOf((Pair)TuplesKt.to((Object)eventName, (Object)count));
            result.merge(dataId, new EventNameCounterMetricsConfig(map, map2), (arg_0, arg_1) -> EventMetricsServiceImpl.mapToEventMetricsCounterMetricsConfig$lambda$5$lambda$4((Function2)new Function2<EventNameCounterMetricsConfig, EventNameCounterMetricsConfig, EventNameCounterMetricsConfig>(eventName, count){
                final /* synthetic */ String $eventName;
                final /* synthetic */ long $count;
                {
                    this.$eventName = $eventName;
                    this.$count = $count;
                    super(2);
                }

                public final EventNameCounterMetricsConfig invoke(EventNameCounterMetricsConfig existing, EventNameCounterMetricsConfig eventNameCounterMetricsConfig) {
                    Intrinsics.checkNotNullParameter((Object)existing, (String)"existing");
                    Intrinsics.checkNotNullParameter((Object)eventNameCounterMetricsConfig, (String)"<anonymous parameter 1>");
                    Map map = MapsKt.toMutableMap((Map)existing.getReceivedEventNameCounter());
                    String string = this.$eventName;
                    long l = this.$count;
                    Map $this$invoke_u24lambda_u240 = map;
                    boolean bl = false;
                    $this$invoke_u24lambda_u240.put(string, l);
                    Map updatedReceivedCounter = map;
                    map = existing.getSentEventNameCounter();
                    return new EventNameCounterMetricsConfig(updatedReceivedCounter, map);
                }
            }, arg_0, arg_1));
        }
        return result;
    }

    @Nullable
    public Object saveAllEventMetrics(@NotNull List<String> domains, @NotNull Map<String, Integer> eventCounters, @NotNull Continuation<? super Unit> $completion) {
        Object object = CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, eventCounters, domains, null){
            Object L$1;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ EventMetricsServiceImpl this$0;
            final /* synthetic */ Map<String, Integer> $eventCounters;
            final /* synthetic */ List<String> $domains;
            {
                this.this$0 = $receiver;
                this.$eventCounters = $eventCounters;
                this.$domains = $domains;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var12_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        var3_4 = EventMetricsServiceImpl.access$processEventCountersWithLimit(this.this$0, this.$eventCounters);
                        processedEventCounters = (Map)var3_4.component1();
                        dataIdsExceedingEventNameLimit = (Set)var3_4.component2();
                        var6_7 = EventMetricsServiceImpl.access$processDomainsWithLimit(this.this$0, this.$domains);
                        processedDomains = (List)var6_7.component1();
                        dataIdsExceedingDomainLimit = (Set)var6_7.component2();
                        domainsDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (List<String>)processedDomains, null){
                            int label;
                            final /* synthetic */ EventMetricsServiceImpl this$0;
                            final /* synthetic */ List<String> $processedDomains;
                            {
                                this.this$0 = $receiver;
                                this.$processedDomains = $processedDomains;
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
                                        Object object3 = this.this$0.saveEventDomainMetricsFromList(this.$processedDomains, (Continuation<? super Unit>)((Continuation)this));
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
                        eventCountersDeferred = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Map<String, Integer>)processedEventCounters, null){
                            int label;
                            final /* synthetic */ EventMetricsServiceImpl this$0;
                            final /* synthetic */ Map<String, Integer> $processedEventCounters;
                            {
                                this.this$0 = $receiver;
                                this.$processedEventCounters = $processedEventCounters;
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
                                        Object object3 = this.this$0.saveEventMetricsCounterMetricsFromMap(this.$processedEventCounters, (Continuation<? super Unit>)((Continuation)this));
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
                        var11_12 = new Deferred[]{domainsDeferred, eventCountersDeferred};
                        this.L$0 = dataIdsExceedingEventNameLimit;
                        this.L$1 = dataIdsExceedingDomainLimit;
                        this.label = 1;
                        v0 = AwaitKt.awaitAll((Collection)CollectionsKt.listOf((Object[])var11_12), (Continuation)((Continuation)this));
                        if (v0 == var12_2) {
                            return var12_2;
                        }
                        ** GOTO lbl27
                    }
                    case 1: {
                        dataIdsExceedingDomainLimit = (Set)this.L$1;
                        dataIdsExceedingEventNameLimit = (Set)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl27:
                        // 2 sources

                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        v1 = EventMetricsServiceImpl.access$sendHighVolumeMetricsTelemetry(this.this$0, dataIdsExceedingDomainLimit, dataIdsExceedingEventNameLimit, (Continuation)this);
                        if (v1 == var12_2) {
                            return var12_2;
                        }
                        ** GOTO lbl37
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl37:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Pair<Map<String, Integer>, Set<String>> processEventCountersWithLimit(Map<String, Integer> eventCounters) {
        Map<String, EventNameCounterMetricsConfig> eventMetricsCounterConfigMap = this.mapToEventMetricsCounterMetricsConfig(eventCounters);
        Map processedCounters = new LinkedHashMap();
        Set dataIdsExceedingEventNameLimit = new LinkedHashSet();
        Map<String, EventNameCounterMetricsConfig> $this$forEach$iv = eventMetricsCounterConfigMap;
        boolean $i$f$forEach = false;
        Iterator<Map.Entry<String, EventNameCounterMetricsConfig>> iterator = $this$forEach$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, EventNameCounterMetricsConfig> element$iv;
            Map.Entry<String, EventNameCounterMetricsConfig> entry = element$iv = iterator.next();
            boolean bl = false;
            String dataId = entry.getKey();
            EventNameCounterMetricsConfig config = entry.getValue();
            Pair<Map<String, Long>, Boolean> pair = this.processCountersForCategory(config.getSentEventNameCounter());
            Map processedSentCounters = (Map)pair.component1();
            boolean sentHasManyEvents = (Boolean)pair.component2();
            Map $this$forEach$iv2 = processedSentCounters;
            boolean $i$f$forEach2 = false;
            Iterator iterator2 = $this$forEach$iv2.entrySet().iterator();
            while (iterator2.hasNext()) {
                Map.Entry element$iv2;
                Map.Entry entry2 = element$iv2 = iterator2.next();
                boolean bl2 = false;
                String eventName = (String)entry2.getKey();
                long count = ((Number)entry2.getValue()).longValue();
                processedCounters.put(dataId + ".sent." + eventName, (int)count);
            }
            Pair<Map<String, Long>, Boolean> pair2 = this.processCountersForCategory(config.getReceivedEventNameCounter());
            Map processedReceivedCounters = (Map)pair2.component1();
            boolean receivedHasManyEvents = (Boolean)pair2.component2();
            Map $this$forEach$iv3 = processedReceivedCounters;
            boolean $i$f$forEach3 = false;
            Iterator iterator3 = $this$forEach$iv3.entrySet().iterator();
            while (iterator3.hasNext()) {
                Map.Entry element$iv3;
                Map.Entry entry3 = element$iv3 = iterator3.next();
                boolean bl3 = false;
                String eventName = (String)entry3.getKey();
                long count = ((Number)entry3.getValue()).longValue();
                processedCounters.put(dataId + ".received." + eventName, (int)count);
            }
            if (!sentHasManyEvents && !receivedHasManyEvents) continue;
            dataIdsExceedingEventNameLimit.add(dataId);
        }
        return new Pair((Object)processedCounters, (Object)dataIdsExceedingEventNameLimit);
    }

    /*
     * WARNING - void declaration
     */
    private final Pair<Map<String, Long>, Boolean> processCountersForCategory(Map<String, Long> counters) {
        boolean hasManyCustomEvents;
        Long l;
        Map standardEvents = new LinkedHashMap();
        Map customEvents = new LinkedHashMap();
        Map<String, Long> $this$forEach$iv = counters;
        boolean $i$f$forEach = false;
        Iterator<Map.Entry<String, Long>> iterator = $this$forEach$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Long> element$iv;
            Map.Entry<String, Long> entry = element$iv = iterator.next();
            boolean bl = false;
            String eventName = entry.getKey();
            long count = ((Number)entry.getValue()).longValue();
            if (EventNameUtils.INSTANCE.getSTANDARD_EVENTS().contains(eventName)) {
                l = count;
                standardEvents.put(eventName, l);
                continue;
            }
            l = count;
            customEvents.put(eventName, l);
        }
        Map result = MapsKt.toMutableMap((Map)standardEvents);
        boolean bl = hasManyCustomEvents = customEvents.size() > 20;
        if (customEvents.size() <= 20) {
            result.putAll(customEvents);
        } else {
            Iterable $this$sortedByDescending$iv = MapsKt.toList((Map)customEvents);
            boolean $i$f$sortedByDescending = false;
            List sortedCustomEvents = CollectionsKt.sortedWith((Iterable)$this$sortedByDescending$iv, (Comparator)new Comparator(){

                public final int compare(T a, T b) {
                    Pair it = (Pair)b;
                    boolean bl = false;
                    Comparable comparable = (Long)it.getSecond();
                    it = (Pair)a;
                    Comparable comparable2 = comparable;
                    bl = false;
                    return ComparisonsKt.compareValues((Comparable)comparable2, (Comparable)((Long)it.getSecond()));
                }
            });
            Map topCustomEvents = MapsKt.toMap((Iterable)CollectionsKt.take((Iterable)sortedCustomEvents, (int)20));
            List remainingCustomEvents = CollectionsKt.drop((Iterable)sortedCustomEvents, (int)20);
            result.putAll(topCustomEvents);
            Iterable iterable = remainingCustomEvents;
            long l2 = 0L;
            for (Object t : iterable) {
                void it;
                Pair pair = (Pair)t;
                long l3 = l2;
                boolean bl2 = false;
                long l4 = ((Number)it.getSecond()).longValue();
                l2 = l3 + l4;
            }
            long othersCount = l2;
            if (othersCount > 0L) {
                l = othersCount;
                result.put("Others", l);
            }
        }
        return new Pair((Object)result, (Object)hasManyCustomEvents);
    }

    private final Pair<List<String>, Set<String>> processDomainsWithLimit(List<String> domains) {
        Map<String, DomainMetricsConfig> domainMap = this.listToDomainMetricsConfig(domains);
        List processedDomains = new ArrayList();
        Set dataIdsExceedingDomainLimit = new LinkedHashSet();
        Map<String, DomainMetricsConfig> $this$forEach$iv = domainMap;
        boolean $i$f$forEach = false;
        Iterator<Map.Entry<String, DomainMetricsConfig>> iterator = $this$forEach$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, DomainMetricsConfig> element$iv;
            Map.Entry<String, DomainMetricsConfig> entry = element$iv = iterator.next();
            boolean bl = false;
            String dataId = entry.getKey();
            DomainMetricsConfig config = entry.getValue();
            if (config.getDomainNames().size() > 20) {
                dataIdsExceedingDomainLimit.add(dataId);
            }
            List<String> processedDomainNames = this.processDomainsForCategory(config.getDomainNames());
            Iterable $this$forEach$iv2 = processedDomainNames;
            boolean $i$f$forEach2 = false;
            for (Object element$iv2 : $this$forEach$iv2) {
                String domainName = (String)element$iv2;
                boolean bl2 = false;
                processedDomains.add(dataId + ".received." + domainName);
            }
        }
        return new Pair((Object)processedDomains, (Object)dataIdsExceedingDomainLimit);
    }

    private final List<String> processDomainsForCategory(List<String> domains) {
        if (domains.size() <= 20) {
            return domains;
        }
        return CollectionsKt.take((Iterable)domains, (int)20);
    }

    /*
     * Unable to fully structure code
     */
    private final Object sendHighVolumeMetricsTelemetry(Set<String> var1_1, Set<String> var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof sendHighVolumeMetricsTelemetry.1)) ** GOTO lbl-1000
        var10_4 = $completion;
        if ((var10_4.label & -2147483648) != 0) {
            var10_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ EventMetricsServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return EventMetricsServiceImpl.access$sendHighVolumeMetricsTelemetry(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                sessionId = String.valueOf(System.currentTimeMillis());
                if (!(((Collection)dataIdsWithManyDomains).isEmpty() == false)) ** GOTO lbl43
                domainsEvent = new InfraEvent(sessionId, "HIGH_VOLUME_DOMAINS_DETECTED", "warning", "Data IDs with >20 domains: " + CollectionsKt.joinToString$default((Iterable)((Iterable)dataIdsWithManyDomains), (CharSequence)", ", null, null, (int)0, null, null, (int)62, null));
                var6_9 = this;
                $this$sendHighVolumeMetricsTelemetry_u24lambda_u2414 = var6_9;
                $i$a$-runCatching-EventMetricsServiceImpl$sendHighVolumeMetricsTelemetry$2 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = dataIdsWithManyEventNames;
                $continuation.L$2 = sessionId;
                $continuation.label = 1;
                v0 = $this$sendHighVolumeMetricsTelemetry_u24lambda_u2414.infraTelemetryPublisher.log(domainsEvent, (Continuation)$continuation);
                ** if (v0 != var11_6) goto lbl28
lbl27:
                // 1 sources

                return var11_6;
lbl28:
                // 1 sources

                ** GOTO lbl38
            }
            case 1: {
                $i$a$-runCatching-EventMetricsServiceImpl$sendHighVolumeMetricsTelemetry$2 = false;
                sessionId = (String)$continuation.L$2;
                dataIdsWithManyEventNames = (Set)$continuation.L$1;
                this = (EventMetricsServiceImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl38:
                    // 2 sources

                    $this$sendHighVolumeMetricsTelemetry_u24lambda_u2414 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable $i$a$-runCatching-EventMetricsServiceImpl$sendHighVolumeMetricsTelemetry$2) {
                    $this$sendHighVolumeMetricsTelemetry_u24lambda_u2414 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-EventMetricsServiceImpl$sendHighVolumeMetricsTelemetry$2));
                }
lbl43:
                // 3 sources

                if (!(((Collection)dataIdsWithManyEventNames).isEmpty() == false)) ** GOTO lbl70
                eventNamesEvent = new InfraEvent(sessionId, "HIGH_VOLUME_EVENT_NAMES_DETECTED", "warning", "Data IDs with >20 event names: " + CollectionsKt.joinToString$default((Iterable)dataIdsWithManyEventNames, (CharSequence)", ", null, null, (int)0, null, null, (int)62, null));
                var6_9 = this;
                $this$sendHighVolumeMetricsTelemetry_u24lambda_u2415 = var6_9;
                $i$a$-runCatching-EventMetricsServiceImpl$sendHighVolumeMetricsTelemetry$3 = false;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = $this$sendHighVolumeMetricsTelemetry_u24lambda_u2415.infraTelemetryPublisher.log(eventNamesEvent, (Continuation)$continuation);
                ** if (v1 != var11_6) goto lbl58
lbl57:
                // 1 sources

                return var11_6;
lbl58:
                // 1 sources

                ** GOTO lbl65
            }
            case 2: {
                $i$a$-runCatching-EventMetricsServiceImpl$sendHighVolumeMetricsTelemetry$3 = false;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl65:
                    // 2 sources

                    var7_10 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var8_13) {
                    var7_10 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var8_13));
                }
lbl70:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getEventCounterForDataId(@NotNull String dataId, @NotNull Continuation<? super List<EventNameCounterMetricsConfig>> $completion) {
        return this.metricsDbDao.getEventNameCounter(dataId, $completion);
    }

    private static final DomainMetricsConfig listToDomainMetricsConfig$lambda$1$lambda$0(Function2 $tmp0, Object p0, Object p1) {
        return (DomainMetricsConfig)$tmp0.invoke(p0, p1);
    }

    private static final EventNameCounterMetricsConfig mapToEventMetricsCounterMetricsConfig$lambda$5$lambda$3(Function2 $tmp0, Object p0, Object p1) {
        return (EventNameCounterMetricsConfig)$tmp0.invoke(p0, p1);
    }

    private static final EventNameCounterMetricsConfig mapToEventMetricsCounterMetricsConfig$lambda$5$lambda$4(Function2 $tmp0, Object p0, Object p1) {
        return (EventNameCounterMetricsConfig)$tmp0.invoke(p0, p1);
    }

    public static final /* synthetic */ Map access$listToDomainMetricsConfig(EventMetricsServiceImpl $this, List domainList) {
        return $this.listToDomainMetricsConfig(domainList);
    }

    public static final /* synthetic */ DataSourceDbDao access$getDataSourceDbDao$p(EventMetricsServiceImpl $this) {
        return $this.dataSourceDbDao;
    }

    public static final /* synthetic */ Counters access$getCounters$p(EventMetricsServiceImpl $this) {
        return $this.counters;
    }

    public static final /* synthetic */ Map access$mapToEventMetricsCounterMetricsConfig(EventMetricsServiceImpl $this, Map eventMetricsCounterMap) {
        return $this.mapToEventMetricsCounterMetricsConfig(eventMetricsCounterMap);
    }

    public static final /* synthetic */ Pair access$processEventCountersWithLimit(EventMetricsServiceImpl $this, Map eventCounters) {
        return $this.processEventCountersWithLimit(eventCounters);
    }

    public static final /* synthetic */ Pair access$processDomainsWithLimit(EventMetricsServiceImpl $this, List domains) {
        return $this.processDomainsWithLimit(domains);
    }

    public static final /* synthetic */ Object access$sendHighVolumeMetricsTelemetry(EventMetricsServiceImpl $this, Set dataIdsWithManyDomains, Set dataIdsWithManyEventNames, Continuation $completion) {
        return $this.sendHighVolumeMetricsTelemetry(dataIdsWithManyDomains, dataIdsWithManyEventNames, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsServiceImpl$Companion;", "", "()V", "MAX_CUSTOM_EVENT_NAMES_LIMIT", "", "MAX_DOMAINS_LIMIT", "signals.cloudbridge.v2.libs.cb-event-metrics.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

