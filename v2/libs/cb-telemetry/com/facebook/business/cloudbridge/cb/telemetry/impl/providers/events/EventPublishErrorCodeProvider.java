/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryPublishErrorCodeSnapshot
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
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.EventPublishErrorCodeProvider;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryPublishErrorCodeSnapshot;
import io.vertx.core.json.JsonObject;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventPublishErrorCodeProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;)V", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nEventPublishErrorCodeProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventPublishErrorCodeProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventPublishErrorCodeProvider\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n462#2:47\n412#2:48\n535#2:51\n520#2,6:52\n535#2:59\n520#2,6:60\n1246#3,2:49\n1249#3:58\n*S KotlinDebug\n*F\n+ 1 EventPublishErrorCodeProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventPublishErrorCodeProvider\n*L\n37#1:47\n37#1:48\n37#1:51\n37#1:52,6\n38#1:59\n38#1:60,6\n37#1:49,2\n37#1:58\n*E\n"})
public final class EventPublishErrorCodeProvider
implements MetricsProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final MetricsAggregator metricsAggregator;
    public static final int FETCH_LAST_MINS = 15;

    @Inject
    public EventPublishErrorCodeProvider(@NotNull MetricsAggregator metricsAggregator) {
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        this.metricsAggregator = metricsAggregator;
    }

    @NotNull
    public String getName() {
        return "Event_PUBLISH_ERROR_CODE_Provider";
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof getMetrics.1)) ** GOTO lbl-1000
        var34_2 = $completion;
        if ((var34_2.label & -2147483648) != 0) {
            var34_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ EventPublishErrorCodeProvider this$0;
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
        var35_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                queryTimestamp = Instant.now().getEpochSecond();
                $continuation.label = 1;
                v0 = this.metricsAggregator.fetchTelemetryPublishErrorCodeSnapshot(CollectionsKt.listOf((Object)"capi_response_error"), 15, queryTimestamp, (Continuation)$continuation);
                if (v0 == var35_4) {
                    return var35_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl21:
                // 2 sources

                metric = (TelemetryPublishErrorCodeSnapshot)v0;
                $this$mapValues$iv = metric.getPixelsWithPublishErrorCode();
                $i$f$mapValues = false;
                var8_9 = $this$mapValues$iv;
                destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                $i$f$mapValuesTo = false;
                $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                $i$f$associateByTo = false;
                for (T element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                    var15_18 = (Map.Entry)element$iv$iv$iv;
                    var16_19 = destination$iv$iv;
                    $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv = false;
                    var18_21 = (Map.Entry)element$iv$iv$iv;
                    var31_34 = it$iv$iv.getKey();
                    var30_33 = var16_19;
                    $i$a$-mapValues-EventPublishErrorCodeProvider$getMetrics$filteredMetrics$1 = false;
                    $this$filter$iv = errors = (Map)var18_21.getValue();
                    $i$f$filter = false;
                    var23_26 = $this$filter$iv;
                    destination$iv$iv = new LinkedHashMap<K, V>();
                    $i$f$filterTo = false;
                    var26_29 = $this$filterTo$iv$iv.entrySet().iterator();
                    while (var26_29.hasNext()) {
                        it = element$iv$iv = var26_29.next();
                        $i$a$-filter-EventPublishErrorCodeProvider$getMetrics$filteredMetrics$1$1 = false;
                        if (!(((Number)it.getValue()).longValue() > 0L)) continue;
                        destination$iv$iv.put(element$iv$iv.getKey(), element$iv$iv.getValue());
                    }
                    var32_35 = destination$iv$iv;
                    var30_33.put(var31_34, var32_35);
                }
                $this$filter$iv = destination$iv$iv;
                $i$f$filter = false;
                $this$mapValuesTo$iv$iv = $this$filter$iv;
                destination$iv$iv = new LinkedHashMap<K, V>();
                $i$f$filterTo = false;
                var11_12 = $this$filterTo$iv$iv.entrySet().iterator();
                while (var11_12.hasNext()) {
                    entry = element$iv$iv = var11_12.next();
                    $i$a$-filter-EventPublishErrorCodeProvider$getMetrics$filteredMetrics$2 = false;
                    v1 = !((Map)entry.getValue()).isEmpty();
                    if (!v1) continue;
                    destination$iv$iv.put(element$iv$iv.getKey(), element$iv$iv.getValue());
                }
                filteredMetrics = destination$iv$iv;
                return new JsonObject(MapsKt.mapOf((Pair)TuplesKt.to((Object)"publish_error_codes_per_pixel", (Object)filteredMetrics)));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/EventPublishErrorCodeProvider$Companion;", "", "()V", "FETCH_LAST_MINS", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

