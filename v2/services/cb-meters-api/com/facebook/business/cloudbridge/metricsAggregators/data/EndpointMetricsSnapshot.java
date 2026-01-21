/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.codegen.annotations.DataObject
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.data;

import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import io.vertx.codegen.annotations.DataObject;
import io.vertx.core.json.JsonObject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DataObject
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0010\u0006J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u00030\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0004H\u0016R&\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/EndpointMetricsSnapshot;", "", "endpointHitMap", "", "", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "(Ljava/util/Map;)V", "getEndpointHitMap", "()Ljava/util/Map;", "setEndpointHitMap", "component1", "copy", "equals", "", "other", "getHubEndpointMetric", "", "hashCode", "", "toJson", "Lio/vertx/core/json/JsonObject;", "toString", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
@SourceDebugExtension(value={"SMAP\nEndpointMetricsSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EndpointMetricsSnapshot.kt\ncom/facebook/business/cloudbridge/metricsAggregators/data/EndpointMetricsSnapshot\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,47:1\n535#2:48\n520#2,6:49\n216#3,2:55\n*S KotlinDebug\n*F\n+ 1 EndpointMetricsSnapshot.kt\ncom/facebook/business/cloudbridge/metricsAggregators/data/EndpointMetricsSnapshot\n*L\n23#1:48\n23#1:49,6\n24#1:55,2\n*E\n"})
public final class EndpointMetricsSnapshot {
    @NotNull
    private Map<String, EventCounter> endpointHitMap;

    public EndpointMetricsSnapshot(@NotNull Map<String, EventCounter> endpointHitMap) {
        Intrinsics.checkNotNullParameter(endpointHitMap, (String)"endpointHitMap");
        this.endpointHitMap = endpointHitMap;
    }

    @NotNull
    public final Map<String, EventCounter> getEndpointHitMap() {
        return this.endpointHitMap;
    }

    public final void setEndpointHitMap(@NotNull Map<String, EventCounter> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.endpointHitMap = map;
    }

    @NotNull
    public final JsonObject toJson() {
        JsonObject jsonObject = JsonObject.mapFrom((Object)this);
        Intrinsics.checkNotNullExpressionValue((Object)jsonObject, (String)"mapFrom(...)");
        return jsonObject;
    }

    @NotNull
    public String toString() {
        String string = this.toJson().encode();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"encode(...)");
        return string;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Map<String, Map<String, Long>> getHubEndpointMetric() {
        void $this$filterTo$iv$iv;
        Map hubEndpointMetricMap = new LinkedHashMap();
        Map<String, EventCounter> $this$filter$iv = this.endpointHitMap;
        boolean $i$f$filter = false;
        Object object = $this$filter$iv;
        Map destination$iv$iv = new LinkedHashMap();
        boolean $i$f$filterTo = false;
        Iterator iterator = $this$filterTo$iv$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry element$iv$iv;
            Map.Entry it = element$iv$iv = iterator.next();
            boolean bl = false;
            if (!StringsKt.startsWith$default((String)((String)it.getKey()), (String)"hub_", (boolean)false, (int)2, null)) continue;
            destination$iv$iv.put(element$iv$iv.getKey(), element$iv$iv.getValue());
        }
        Map $this$forEach$iv = destination$iv$iv;
        boolean $i$f$forEach = false;
        object = $this$forEach$iv.entrySet().iterator();
        while (object.hasNext()) {
            Map.Entry element$iv;
            Map.Entry it = element$iv = (Map.Entry)object.next();
            boolean bl = false;
            String endpointMetricMapKey = StringsKt.removeSuffix((String)StringsKt.removeSuffix((String)((String)it.getKey()), (CharSequence)"_error"), (CharSequence)"_total");
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"_error", (Object)0L), TuplesKt.to((Object)"_total", (Object)0L)};
            Map endpointMetric = MapsKt.toMutableMap((Map)hubEndpointMetricMap.getOrDefault(endpointMetricMapKey, MapsKt.mapOf((Pair[])pairArray)));
            if (StringsKt.endsWith$default((String)((String)it.getKey()), (String)"_error", (boolean)false, (int)2, null)) {
                endpointMetric.put("_error", ((EventCounter)it.getValue()).getCount());
            } else if (StringsKt.endsWith$default((String)((String)it.getKey()), (String)"_total", (boolean)false, (int)2, null)) {
                endpointMetric.put("_total", ((EventCounter)it.getValue()).getCount());
            }
            hubEndpointMetricMap.put(endpointMetricMapKey, endpointMetric);
        }
        return hubEndpointMetricMap;
    }

    @NotNull
    public final Map<String, EventCounter> component1() {
        return this.endpointHitMap;
    }

    @NotNull
    public final EndpointMetricsSnapshot copy(@NotNull Map<String, EventCounter> endpointHitMap) {
        Intrinsics.checkNotNullParameter(endpointHitMap, (String)"endpointHitMap");
        return new EndpointMetricsSnapshot(endpointHitMap);
    }

    public static /* synthetic */ EndpointMetricsSnapshot copy$default(EndpointMetricsSnapshot endpointMetricsSnapshot, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            map = endpointMetricsSnapshot.endpointHitMap;
        }
        return endpointMetricsSnapshot.copy(map);
    }

    public int hashCode() {
        return ((Object)this.endpointHitMap).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EndpointMetricsSnapshot)) {
            return false;
        }
        EndpointMetricsSnapshot endpointMetricsSnapshot = (EndpointMetricsSnapshot)other;
        return Intrinsics.areEqual(this.endpointHitMap, endpointMetricsSnapshot.endpointHitMap);
    }
}

