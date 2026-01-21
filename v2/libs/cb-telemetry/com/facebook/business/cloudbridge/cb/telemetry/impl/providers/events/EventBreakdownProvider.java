/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryEventBreakdownSnapshot
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.CapigTrafficSummaryPerEvent;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.EventBreakdownProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.utils.EventNameUtils;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryEventBreakdownSnapshot;
import io.vertx.core.json.JsonObject;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventBreakdownProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;)V", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nEventBreakdownProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventBreakdownProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventBreakdownProvider\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,63:1\n126#2:64\n153#2,3:65\n126#2:82\n153#2,2:83\n155#2:86\n1485#3:68\n1510#3,3:69\n1513#3,3:79\n381#4,7:72\n1#5:85\n37#6,2:87\n*S KotlinDebug\n*F\n+ 1 EventBreakdownProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventBreakdownProvider\n*L\n40#1:64\n40#1:65,3\n48#1:82\n48#1:83,2\n48#1:86\n47#1:68\n47#1:69,3\n47#1:79,3\n47#1:72,7\n55#1:87,2\n*E\n"})
public final class EventBreakdownProvider
implements MetricsProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final MetricsAggregator metricsAggregator;
    public static final int FETCH_LAST_MINS = 15;

    @Inject
    public EventBreakdownProvider(@NotNull MetricsAggregator metricsAggregator) {
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        this.metricsAggregator = metricsAggregator;
    }

    @NotNull
    public String getName() {
        return "Event_Breakdown_Provider";
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof getMetrics.1)) ** GOTO lbl-1000
        var36_2 = $completion;
        if ((var36_2.label & -2147483648) != 0) {
            var36_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ EventBreakdownProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMetrics((Continuation<? super JsonObject>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var42_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                queryTimestamp = Instant.now().getEpochSecond();
                var5_6 = new String[]{"received", "sent"};
                $continuation.label = 1;
                v0 = this.metricsAggregator.fetchTelemetryEventBreakdownSnapshot(CollectionsKt.listOf((Object[])var5_6), CollectionsKt.emptyList(), 15, queryTimestamp, (Continuation)$continuation);
                if (v0 == var42_4) {
                    return var42_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                metric = (TelemetryEventBreakdownSnapshot)v0;
                $this$map$iv = metric.getEventsReceivedBreakdown();
                $i$f$map = false;
                var8_10 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>($this$map$iv.size());
                $i$f$mapTo = false;
                var11_13 = $this$mapTo$iv$iv.entrySet().iterator();
                while (var11_13.hasNext()) {
                    var13_16 = item$iv$iv = var11_13.next();
                    var34_14 = destination$iv$iv;
                    $i$a$-map-EventBreakdownProvider$getMetrics$trafficSummariesPerEvent$1 = false;
                    v1 = (EventCounter)metric.getEventsSentBreakdown().get(it.getKey());
                    var34_14.add(new CapigTrafficSummaryPerEvent(EventNameUtils.INSTANCE.standardizeEventName((String)it.getKey()), ((EventCounter)it.getValue()).getCount(), v1 != null ? v1.getCount() : 0L));
                }
                $this$groupBy$iv = (List)destination$iv$iv;
                $i$f$groupBy = false;
                $this$mapTo$iv$iv = $this$groupBy$iv;
                destination$iv$iv = new LinkedHashMap<K, V>();
                $i$f$groupByTo = false;
                var11_13 = $this$groupByTo$iv$iv.iterator();
                while (var11_13.hasNext()) {
                    element$iv$iv = var11_13.next();
                    it = (CapigTrafficSummaryPerEvent)element$iv$iv;
                    $i$a$-groupBy-EventBreakdownProvider$getMetrics$trafficSummariesPerEvent$2 = false;
                    key$iv$iv = it.getEventName();
                    $this$getOrPut$iv$iv$iv = destination$iv$iv;
                    $i$f$getOrPut = false;
                    value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
                    if (value$iv$iv$iv == null) {
                        $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv = false;
                        answer$iv$iv$iv = new ArrayList<E>();
                        $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                        v2 /* !! */  = answer$iv$iv$iv;
                    } else {
                        v2 /* !! */  = value$iv$iv$iv;
                    }
                    list$iv$iv = (List)v2 /* !! */ ;
                    list$iv$iv.add(element$iv$iv);
                }
                $this$map$iv = destination$iv$iv;
                $i$f$map = false;
                $this$groupByTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>($this$map$iv.size());
                $i$f$mapTo = false;
                var11_13 = $this$mapTo$iv$iv.entrySet().iterator();
                while (var11_13.hasNext()) {
                    var13_16 = item$iv$iv = var11_13.next();
                    var34_14 = destination$iv$iv;
                    $i$a$-map-EventBreakdownProvider$getMetrics$trafficSummariesPerEvent$3 = false;
                    list = (List)var13_16.getValue();
                    var16_19 = list;
                    var17_21 = ((CapigTrafficSummaryPerEvent)CollectionsKt.first((List)list)).getEventName();
                    var20_25 = 0L;
                    for (T var23_27 : var16_19) {
                        it = (CapigTrafficSummaryPerEvent)var23_27;
                        var25_29 = var20_25;
                        $i$a$-sumOfLong-EventBreakdownProvider$getMetrics$trafficSummariesPerEvent$3$1 = false;
                        var28_31 = it.getReceivedCount();
                        var20_25 = var25_29 + var28_31;
                    }
                    var25_29 = var20_25;
                    var16_19 = list;
                    var20_25 = 0L;
                    for (T var23_27 : var16_19) {
                        it = (CapigTrafficSummaryPerEvent)var23_27;
                        var30_32 = var20_25;
                        $i$a$-sumOfLong-EventBreakdownProvider$getMetrics$trafficSummariesPerEvent$3$2 = false;
                        var32_33 = it.getEventsSent();
                        var20_25 = var30_32 + var32_33;
                    }
                    var37_34 = var30_32 = var20_25;
                    var39_35 = var25_29;
                    var41_36 = var17_21;
                    var34_14.add(new CapigTrafficSummaryPerEvent(var41_36, var39_35, var37_34));
                }
                $this$toTypedArray$iv = (List)destination$iv$iv;
                $i$f$toTypedArray = false;
                thisCollection$iv = $this$toTypedArray$iv;
                trafficSummariesPerEvent = thisCollection$iv.toArray(new CapigTrafficSummaryPerEvent[0]);
                return new JsonObject(MapsKt.mapOf((Pair)TuplesKt.to((Object)"traffic_summaries_per_event", (Object)trafficSummariesPerEvent)));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventBreakdownProvider$Companion;", "", "()V", "FETCH_LAST_MINS", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

