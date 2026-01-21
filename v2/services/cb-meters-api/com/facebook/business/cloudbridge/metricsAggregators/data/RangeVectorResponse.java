/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.Grouping
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.math.MathKt
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.data;

import com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.Grouping;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002$%B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u001a\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u0014J\u001a\u0010\u0016\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u0014J@\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u00182\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u00142\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001aJ@\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u00182\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u00142\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001aJ2\u0010\u001c\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u00180\u00182\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u0014J\u0012\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0018J\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0018J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006&"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;", "", "response", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse$Data;", "status", "", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse$Data;Ljava/lang/String;)V", "getResponse", "()Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse$Data;", "getStatus", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "filterAndMax", "", "filteringFunction", "Lkotlin/Function1;", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse$Data$Result;", "filterAndSum", "filterByGroupByCategoryAggregateBy", "", "aggregationFunction", "Lkotlin/Function2;", "filterByGroupByEventAggregateBy", "filterByGroupByPixelAggregateBy", "getEventName", "eventName", "getMetricMap", "getPathMetricMap", "hashCode", "", "toString", "Companion", "Data", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
@SourceDebugExtension(value={"SMAP\nRangeVectorResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RangeVectorResponse.kt\ncom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,169:1\n774#2:170\n865#2,2:171\n1544#2:173\n774#2:181\n865#2,2:182\n1544#2:184\n774#2:192\n865#2,2:193\n1544#2:195\n774#2:203\n865#2,2:204\n774#2:207\n865#2,2:208\n1485#2:210\n1510#2,3:211\n1513#2,3:221\n1246#2,4:226\n1485#2:230\n1510#2,3:231\n1513#2,3:241\n1246#2,4:246\n53#3:174\n80#3,6:175\n53#3:185\n80#3,6:186\n53#3:196\n80#3,6:197\n1#4:206\n381#5,7:214\n462#5:224\n412#5:225\n381#5,7:234\n462#5:244\n412#5:245\n*S KotlinDebug\n*F\n+ 1 RangeVectorResponse.kt\ncom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse\n*L\n60#1:170\n60#1:171,2\n61#1:173\n82#1:181\n82#1:182,2\n83#1:184\n103#1:192\n103#1:193,2\n104#1:195\n142#1:203\n142#1:204,2\n146#1:207\n146#1:208,2\n154#1:210\n154#1:211,3\n154#1:221,3\n155#1:226,4\n163#1:230\n163#1:231,3\n163#1:241,3\n164#1:246,4\n62#1:174\n62#1:175,6\n84#1:185\n84#1:186,6\n105#1:196\n105#1:197,6\n154#1:214,7\n155#1:224\n155#1:225\n163#1:234,7\n164#1:244\n164#1:245\n*E\n"})
public final class RangeVectorResponse {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Data response;
    @NotNull
    private final String status;

    public RangeVectorResponse(@JsonProperty(value="data") @NotNull Data response, @JsonProperty(value="status") @NotNull String status) {
        Intrinsics.checkNotNullParameter((Object)response, (String)"response");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        this.response = response;
        this.status = status;
    }

    @NotNull
    public final Data getResponse() {
        return this.response;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Map<String, Long> filterByGroupByEventAggregateBy(@NotNull Function1<? super Data.Result, Boolean> filteringFunction, @NotNull Function2<? super Long, ? super Long, Long> aggregationFunction) {
        void $this$aggregateTo$iv$iv;
        Grouping $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(filteringFunction, (String)"filteringFunction");
        Intrinsics.checkNotNullParameter(aggregationFunction, (String)"aggregationFunction");
        Iterable $this$filter$iv = this.response.getResult();
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Object destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (!((Boolean)filteringFunction.invoke(element$iv$iv)).booleanValue()) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$groupingBy$iv = (List)destination$iv$iv;
        boolean $i$f$groupingBy = false;
        Grouping $this$aggregate$iv = (Grouping)new Grouping<Data.Result, String>($this$groupingBy$iv, this){
            final /* synthetic */ Iterable $this_groupingBy;
            final /* synthetic */ RangeVectorResponse this$0;
            {
                this.$this_groupingBy = $receiver;
                this.this$0 = rangeVectorResponse;
            }

            public Iterator<Data.Result> sourceIterator() {
                return this.$this_groupingBy.iterator();
            }

            /*
             * Ignored method signature, as it can't be verified against descriptor
             */
            public Object keyOf(Object element) {
                Data.Result it = (Data.Result)element;
                boolean bl = false;
                return RangeVectorResponse.access$getEventName(this.this$0, it.getMetric().getEvent());
            }
        };
        boolean $i$f$aggregate = false;
        $this$filterTo$iv$iv = $this$aggregate$iv;
        destination$iv$iv = new LinkedHashMap();
        boolean $i$f$aggregateTo = false;
        Iterator iterator = $this$aggregateTo$iv$iv.sourceIterator();
        while (iterator.hasNext()) {
            Long l;
            void key;
            void element;
            void first;
            Object e$iv$iv = iterator.next();
            Object key$iv$iv = $this$aggregateTo$iv$iv.keyOf(e$iv$iv);
            Object accumulator$iv$iv = destination$iv$iv.get(key$iv$iv);
            boolean bl = accumulator$iv$iv == null && !destination$iv$iv.containsKey(key$iv$iv);
            Data.Result result = (Data.Result)e$iv$iv;
            Long l2 = (Long)accumulator$iv$iv;
            String string = (String)key$iv$iv;
            Object object = key$iv$iv;
            Object object2 = destination$iv$iv;
            boolean bl2 = false;
            if (first != false) {
                l = Intrinsics.areEqual((Object)element.getMetric().getEvent(), (Object)key) ? MathKt.roundToLong((double)Double.parseDouble(element.getValue().get(1))) : 0L;
            } else if (Intrinsics.areEqual((Object)element.getMetric().getEvent(), (Object)key)) {
                void v1 = accumulator;
                Intrinsics.checkNotNull((Object)v1);
                l = (Long)aggregationFunction.invoke((Object)v1, (Object)MathKt.roundToLong((double)Double.parseDouble(element.getValue().get(1))));
            } else {
                l = accumulator;
            }
            Intrinsics.checkNotNull((Object)l);
            Long l3 = (long)l;
            object2.put(object, l3);
        }
        return destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Map<String, Long> filterByGroupByCategoryAggregateBy(@NotNull Function1<? super Data.Result, Boolean> filteringFunction, @NotNull Function2<? super Long, ? super Long, Long> aggregationFunction) {
        void $this$aggregateTo$iv$iv;
        Grouping $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(filteringFunction, (String)"filteringFunction");
        Intrinsics.checkNotNullParameter(aggregationFunction, (String)"aggregationFunction");
        Iterable $this$filter$iv = this.response.getResult();
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Object destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (!((Boolean)filteringFunction.invoke(element$iv$iv)).booleanValue()) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$groupingBy$iv = (List)destination$iv$iv;
        boolean $i$f$groupingBy = false;
        Grouping $this$aggregate$iv = (Grouping)new Grouping<Data.Result, String>($this$groupingBy$iv){
            final /* synthetic */ Iterable $this_groupingBy;
            {
                this.$this_groupingBy = $receiver;
            }

            public Iterator<Data.Result> sourceIterator() {
                return this.$this_groupingBy.iterator();
            }

            /*
             * Ignored method signature, as it can't be verified against descriptor
             */
            public Object keyOf(Object element) {
                Data.Result it = (Data.Result)element;
                boolean bl = false;
                String string = it.getMetric().getCategory();
                if (string == null) {
                    string = "__MISSING_CATEGORY__";
                }
                return string;
            }
        };
        boolean $i$f$aggregate = false;
        $this$filterTo$iv$iv = $this$aggregate$iv;
        destination$iv$iv = new LinkedHashMap();
        boolean $i$f$aggregateTo = false;
        Iterator iterator = $this$aggregateTo$iv$iv.sourceIterator();
        while (iterator.hasNext()) {
            Long l;
            void key;
            void element;
            void first;
            Object e$iv$iv = iterator.next();
            Object key$iv$iv = $this$aggregateTo$iv$iv.keyOf(e$iv$iv);
            Object accumulator$iv$iv = destination$iv$iv.get(key$iv$iv);
            boolean bl = accumulator$iv$iv == null && !destination$iv$iv.containsKey(key$iv$iv);
            Data.Result result = (Data.Result)e$iv$iv;
            Long l2 = (Long)accumulator$iv$iv;
            String string = (String)key$iv$iv;
            Object object = key$iv$iv;
            Object object2 = destination$iv$iv;
            boolean bl2 = false;
            if (first != false) {
                l = Intrinsics.areEqual((Object)element.getMetric().getCategory(), (Object)key) ? MathKt.roundToLong((double)Double.parseDouble(element.getValue().get(1))) : 0L;
            } else if (Intrinsics.areEqual((Object)element.getMetric().getCategory(), (Object)key)) {
                void v1 = accumulator;
                Intrinsics.checkNotNull((Object)v1);
                l = (Long)aggregationFunction.invoke((Object)v1, (Object)MathKt.roundToLong((double)Double.parseDouble(element.getValue().get(1))));
            } else {
                l = accumulator;
            }
            Intrinsics.checkNotNull((Object)l);
            Long l3 = (long)l;
            object2.put(object, l3);
        }
        return destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Map<String, Map<String, Long>> filterByGroupByPixelAggregateBy(@NotNull Function1<? super Data.Result, Boolean> filteringFunction) {
        void $this$aggregateTo$iv$iv;
        Grouping $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(filteringFunction, (String)"filteringFunction");
        Iterable $this$filter$iv = this.response.getResult();
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Object destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (!((Boolean)filteringFunction.invoke(element$iv$iv)).booleanValue()) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$groupingBy$iv = (List)destination$iv$iv;
        boolean $i$f$groupingBy = false;
        Grouping $this$aggregate$iv = (Grouping)new Grouping<Data.Result, String>($this$groupingBy$iv){
            final /* synthetic */ Iterable $this_groupingBy;
            {
                this.$this_groupingBy = $receiver;
            }

            public Iterator<Data.Result> sourceIterator() {
                return this.$this_groupingBy.iterator();
            }

            /*
             * Ignored method signature, as it can't be verified against descriptor
             */
            public Object keyOf(Object element) {
                Data.Result it = (Data.Result)element;
                boolean bl = false;
                String string = it.getMetric().getPixel();
                if (string == null) {
                    string = "__MISSING_DATA_SOURCE_ID__";
                }
                return string;
            }
        };
        boolean $i$f$aggregate = false;
        $this$filterTo$iv$iv = $this$aggregate$iv;
        destination$iv$iv = new LinkedHashMap();
        boolean $i$f$aggregateTo = false;
        Iterator iterator = $this$aggregateTo$iv$iv.sourceIterator();
        while (iterator.hasNext()) {
            Map map;
            void key;
            void element;
            void first;
            Object e$iv$iv = iterator.next();
            Object key$iv$iv = $this$aggregateTo$iv$iv.keyOf(e$iv$iv);
            Object accumulator$iv$iv = destination$iv$iv.get(key$iv$iv);
            boolean bl = accumulator$iv$iv == null && !destination$iv$iv.containsKey(key$iv$iv);
            Data.Result result = (Data.Result)e$iv$iv;
            Map map2 = (Map)accumulator$iv$iv;
            String string = (String)key$iv$iv;
            Object object = key$iv$iv;
            Object object2 = destination$iv$iv;
            boolean bl2 = false;
            if (first != false) {
                if (Intrinsics.areEqual((Object)element.getMetric().getPixel(), (Object)key)) {
                    eventName = this.getEventName(element.getMetric().getEvent());
                    Pair[] pairArray = new Pair[]{TuplesKt.to((Object)eventName, (Object)MathKt.roundToLong((double)Double.parseDouble(element.getValue().get(1))))};
                    map = MapsKt.mutableMapOf((Pair[])pairArray);
                } else {
                    map = new LinkedHashMap();
                }
            } else if (Intrinsics.areEqual((Object)element.getMetric().getPixel(), (Object)key)) {
                eventName = this.getEventName(element.getMetric().getEvent());
                void v1 = accumulator;
                Intrinsics.checkNotNull((Object)v1);
                Long existValue = (Long)v1.get(eventName);
                if (existValue != null) {
                    accumulator.put(eventName, existValue + MathKt.roundToLong((double)Double.parseDouble(element.getValue().get(1))));
                    map = accumulator;
                } else {
                    accumulator.put(eventName, MathKt.roundToLong((double)Double.parseDouble(element.getValue().get(1))));
                    map = accumulator;
                }
            } else {
                void v2 = accumulator;
                map = v2;
                Intrinsics.checkNotNull((Object)v2);
            }
            Map map3 = map;
            object2.put(object, map3);
        }
        return destination$iv$iv;
    }

    private final String getEventName(String eventName) {
        CharSequence charSequence = eventName;
        return charSequence == null || StringsKt.isBlank((CharSequence)charSequence) ? "__MISSING_EVENT_NAME__" : eventName;
    }

    /*
     * WARNING - void declaration
     */
    public final long filterAndSum(@NotNull Function1<? super Data.Result, Boolean> filteringFunction) {
        void $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(filteringFunction, (String)"filteringFunction");
        Iterable $this$filter$iv = this.response.getResult();
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (!((Boolean)filteringFunction.invoke(element$iv$iv)).booleanValue()) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable iterable2 = (List)destination$iv$iv;
        long l = 0L;
        for (Object t : iterable2) {
            void it;
            Data.Result result = (Data.Result)t;
            long l2 = l;
            boolean bl = false;
            long l3 = MathKt.roundToLong((double)Double.parseDouble(it.getValue().get(1)));
            l = l2 + l3;
        }
        return l;
    }

    /*
     * WARNING - void declaration
     */
    public final long filterAndMax(@NotNull Function1<? super Data.Result, Boolean> filteringFunction) {
        Object object;
        void $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(filteringFunction, (String)"filteringFunction");
        Iterable $this$filter$iv = this.response.getResult();
        boolean $i$f$filter = false;
        Object object2 = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (!((Boolean)filteringFunction.invoke(element$iv$iv)).booleanValue()) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterator iterator = ((Iterable)((List)destination$iv$iv)).iterator();
        if (!iterator.hasNext()) {
            object = null;
        } else {
            Data.Result it = (Data.Result)iterator.next();
            boolean bl = false;
            object2 = MathKt.roundToLong((double)Double.parseDouble(it.getValue().get(1)));
            while (iterator.hasNext()) {
                Data.Result it2 = (Data.Result)iterator.next();
                $i$a$-maxOfOrNull-RangeVectorResponse$filterAndMax$1 = false;
                Comparable comparable = Long.valueOf(MathKt.roundToLong((double)Double.parseDouble(it2.getValue().get(1))));
                if (object2.compareTo(comparable) >= 0) continue;
                object2 = comparable;
            }
            object = object2;
        }
        Long l = (Long)object;
        return l != null ? l : 0L;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Map<String, Long> getMetricMap() {
        if (Intrinsics.areEqual((Object)this.status, (Object)"success") && !((Collection)this.response.getResult()).isEmpty()) {
            void $this$mapValuesTo$iv$iv;
            Object key$iv$iv;
            Map $this$groupByTo$iv$iv;
            Iterable $this$groupBy$iv = this.response.getResult();
            boolean $i$f$groupBy = false;
            Iterable iterable = $this$groupBy$iv;
            Map destination$iv$iv = new LinkedHashMap();
            boolean $i$f$groupByTo = false;
            Iterator iterator = $this$groupByTo$iv$iv.iterator();
            while (iterator.hasNext()) {
                Object object;
                Object element$iv$iv = iterator.next();
                Data.Result it = (Data.Result)element$iv$iv;
                boolean bl = false;
                String string = it.getMetric().getTarget();
                if (string == null) {
                    string = "";
                }
                key$iv$iv = string;
                Map $this$getOrPut$iv$iv$iv = destination$iv$iv;
                boolean $i$f$getOrPut = false;
                Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
                if (value$iv$iv$iv == null) {
                    boolean bl2 = false;
                    List answer$iv$iv$iv = new ArrayList();
                    $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                    object = answer$iv$iv$iv;
                } else {
                    object = value$iv$iv$iv;
                }
                List list$iv$iv = (List)object;
                list$iv$iv.add(element$iv$iv);
            }
            Map $this$mapValues$iv = destination$iv$iv;
            boolean $i$f$mapValues = false;
            $this$groupByTo$iv$iv = $this$mapValues$iv;
            destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
            boolean $i$f$mapValuesTo = false;
            Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
            boolean $i$f$associateByTo = false;
            for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                void it$iv$iv;
                key$iv$iv = (Map.Entry)element$iv$iv$iv;
                Map map = destination$iv$iv;
                boolean bl = false;
                Map.Entry entry = (Map.Entry)element$iv$iv$iv;
                Object k = it$iv$iv.getKey();
                Map map2 = map;
                boolean bl3 = false;
                List v = (List)entry.getValue();
                Iterable iterable2 = v;
                long l = 0L;
                for (Object t : iterable2) {
                    void it;
                    Data.Result result = (Data.Result)t;
                    long l2 = l;
                    boolean bl4 = false;
                    long l3 = MathKt.roundToLong((double)Double.parseDouble(it.getValue().get(1)));
                    l = l2 + l3;
                }
                Long l4 = l;
                map2.put(k, l4);
            }
            return destination$iv$iv;
        }
        return MapsKt.emptyMap();
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Map<String, Long> getPathMetricMap() {
        if (Intrinsics.areEqual((Object)this.status, (Object)"success") && !((Collection)this.response.getResult()).isEmpty()) {
            void $this$mapValuesTo$iv$iv;
            Object key$iv$iv;
            Map $this$groupByTo$iv$iv;
            Iterable $this$groupBy$iv = this.response.getResult();
            boolean $i$f$groupBy = false;
            Iterable iterable = $this$groupBy$iv;
            Map destination$iv$iv = new LinkedHashMap();
            boolean $i$f$groupByTo = false;
            Iterator iterator = $this$groupByTo$iv$iv.iterator();
            while (iterator.hasNext()) {
                Object object;
                String string;
                Object element$iv$iv = iterator.next();
                Data.Result it = (Data.Result)element$iv$iv;
                boolean bl = false;
                String string2 = it.getMetric().getSupported();
                if (string2 == null) {
                    string2 = "";
                }
                if ((string = it.getMetric().getPath()) == null) {
                    string = "";
                }
                key$iv$iv = string2 + "-" + string;
                Map $this$getOrPut$iv$iv$iv = destination$iv$iv;
                boolean $i$f$getOrPut = false;
                Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
                if (value$iv$iv$iv == null) {
                    boolean bl2 = false;
                    List answer$iv$iv$iv = new ArrayList();
                    $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                    object = answer$iv$iv$iv;
                } else {
                    object = value$iv$iv$iv;
                }
                List list$iv$iv = (List)object;
                list$iv$iv.add(element$iv$iv);
            }
            Map $this$mapValues$iv = destination$iv$iv;
            boolean $i$f$mapValues = false;
            $this$groupByTo$iv$iv = $this$mapValues$iv;
            destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
            boolean $i$f$mapValuesTo = false;
            Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
            boolean $i$f$associateByTo = false;
            for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                void it$iv$iv;
                key$iv$iv = (Map.Entry)element$iv$iv$iv;
                Map map = destination$iv$iv;
                boolean bl = false;
                Map.Entry entry = (Map.Entry)element$iv$iv$iv;
                Object k = it$iv$iv.getKey();
                Map map2 = map;
                boolean bl3 = false;
                List v = (List)entry.getValue();
                Iterable iterable2 = v;
                long l = 0L;
                for (Object t : iterable2) {
                    void it;
                    Data.Result result = (Data.Result)t;
                    long l2 = l;
                    boolean bl4 = false;
                    long l3 = MathKt.roundToLong((double)Double.parseDouble(it.getValue().get(1)));
                    l = l2 + l3;
                }
                Long l4 = l;
                map2.put(k, l4);
            }
            return destination$iv$iv;
        }
        return MapsKt.emptyMap();
    }

    @NotNull
    public final Data component1() {
        return this.response;
    }

    @NotNull
    public final String component2() {
        return this.status;
    }

    @NotNull
    public final RangeVectorResponse copy(@JsonProperty(value="data") @NotNull Data response, @JsonProperty(value="status") @NotNull String status) {
        Intrinsics.checkNotNullParameter((Object)response, (String)"response");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        return new RangeVectorResponse(response, status);
    }

    public static /* synthetic */ RangeVectorResponse copy$default(RangeVectorResponse rangeVectorResponse, Data data, String string, int n, Object object) {
        if ((n & 1) != 0) {
            data = rangeVectorResponse.response;
        }
        if ((n & 2) != 0) {
            string = rangeVectorResponse.status;
        }
        return rangeVectorResponse.copy(data, string);
    }

    @NotNull
    public String toString() {
        return "RangeVectorResponse(response=" + this.response + ", status=" + this.status + ")";
    }

    public int hashCode() {
        int result = this.response.hashCode();
        result = result * 31 + this.status.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RangeVectorResponse)) {
            return false;
        }
        RangeVectorResponse rangeVectorResponse = (RangeVectorResponse)other;
        if (!Intrinsics.areEqual((Object)this.response, (Object)rangeVectorResponse.response)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.status, (Object)rangeVectorResponse.status);
    }

    public static final /* synthetic */ String access$getEventName(RangeVectorResponse $this, String eventName) {
        return $this.getEventName(eventName);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004J\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse$Companion;", "", "()V", "max", "Lkotlin/Function2;", "", "summing", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Function2<Long, Long, Long> summing() {
            return summing.1.INSTANCE;
        }

        @NotNull
        public final Function2<Long, Long, Long> max() {
            return max.1.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001f\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0006H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0006H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse$Data;", "", "result", "", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse$Data$Result;", "resultType", "", "(Ljava/util/List;Ljava/lang/String;)V", "getResult", "()Ljava/util/List;", "getResultType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Result", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
    public static final class Data {
        @NotNull
        private final List<Result> result;
        @NotNull
        private final String resultType;

        public Data(@JsonProperty(value="result") @NotNull List<Result> result, @JsonProperty(value="resultType") @NotNull String resultType) {
            Intrinsics.checkNotNullParameter(result, (String)"result");
            Intrinsics.checkNotNullParameter((Object)resultType, (String)"resultType");
            this.result = result;
            this.resultType = resultType;
        }

        @NotNull
        public final List<Result> getResult() {
            return this.result;
        }

        @NotNull
        public final String getResultType() {
            return this.resultType;
        }

        @NotNull
        public final List<Result> component1() {
            return this.result;
        }

        @NotNull
        public final String component2() {
            return this.resultType;
        }

        @NotNull
        public final Data copy(@JsonProperty(value="result") @NotNull List<Result> result, @JsonProperty(value="resultType") @NotNull String resultType) {
            Intrinsics.checkNotNullParameter(result, (String)"result");
            Intrinsics.checkNotNullParameter((Object)resultType, (String)"resultType");
            return new Data(result, resultType);
        }

        public static /* synthetic */ Data copy$default(Data data, List list, String string, int n, Object object) {
            if ((n & 1) != 0) {
                list = data.result;
            }
            if ((n & 2) != 0) {
                string = data.resultType;
            }
            return data.copy(list, string);
        }

        @NotNull
        public String toString() {
            return "Data(result=" + this.result + ", resultType=" + this.resultType + ")";
        }

        public int hashCode() {
            int result = ((Object)this.result).hashCode();
            result = result * 31 + this.resultType.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data)other;
            if (!Intrinsics.areEqual(this.result, data.result)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.resultType, (Object)data.resultType);
        }

        @JsonIgnoreProperties(ignoreUnknown=true)
        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse$Data$Result;", "", "metric", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse$Data$Result$Metric;", "value", "", "", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse$Data$Result$Metric;Ljava/util/List;)V", "getMetric", "()Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse$Data$Result$Metric;", "getValue", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Metric", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
        public static final class Result {
            @NotNull
            private final Metric metric;
            @NotNull
            private final List<String> value;

            public Result(@JsonProperty(value="metric") @NotNull Metric metric, @JsonProperty(value="value") @NotNull List<String> value) {
                Intrinsics.checkNotNullParameter((Object)metric, (String)"metric");
                Intrinsics.checkNotNullParameter(value, (String)"value");
                this.metric = metric;
                this.value = value;
            }

            @NotNull
            public final Metric getMetric() {
                return this.metric;
            }

            @NotNull
            public final List<String> getValue() {
                return this.value;
            }

            @NotNull
            public final Metric component1() {
                return this.metric;
            }

            @NotNull
            public final List<String> component2() {
                return this.value;
            }

            @NotNull
            public final Result copy(@JsonProperty(value="metric") @NotNull Metric metric, @JsonProperty(value="value") @NotNull List<String> value) {
                Intrinsics.checkNotNullParameter((Object)metric, (String)"metric");
                Intrinsics.checkNotNullParameter(value, (String)"value");
                return new Result(metric, value);
            }

            public static /* synthetic */ Result copy$default(Result result, Metric metric, List list, int n, Object object) {
                if ((n & 1) != 0) {
                    metric = result.metric;
                }
                if ((n & 2) != 0) {
                    list = result.value;
                }
                return result.copy(metric, list);
            }

            @NotNull
            public String toString() {
                return "Result(metric=" + this.metric + ", value=" + this.value + ")";
            }

            public int hashCode() {
                int result = this.metric.hashCode();
                result = result * 31 + ((Object)this.value).hashCode();
                return result;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Result)) {
                    return false;
                }
                Result result = (Result)other;
                if (!Intrinsics.areEqual((Object)this.metric, (Object)result.metric)) {
                    return false;
                }
                return Intrinsics.areEqual(this.value, result.value);
            }

            @JsonIgnoreProperties(ignoreUnknown=true)
            @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b6\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00d1\u0001\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0014J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00d5\u0001\u00108\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010<\u001a\u00020=H\u00d6\u0001J\t\u0010>\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016\u00a8\u0006?"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse$Data$Result$Metric;", "", "instance", "", "job", "container", "endpoint", "namespace", "pod", "service", "target", "path", "supported", "name", "pixel", "category", "event", "cbMetricsName", "meterName", "context", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getCbMetricsName", "getContainer", "getContext", "getEndpoint", "getEvent", "getInstance", "getJob", "getMeterName", "getName", "getNamespace", "getPath", "getPixel", "getPod", "getService", "getSupported", "getTarget", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
            public static final class Metric {
                @Nullable
                private final String instance;
                @Nullable
                private final String job;
                @Nullable
                private final String container;
                @Nullable
                private final String endpoint;
                @Nullable
                private final String namespace;
                @Nullable
                private final String pod;
                @Nullable
                private final String service;
                @Nullable
                private final String target;
                @Nullable
                private final String path;
                @Nullable
                private final String supported;
                @Nullable
                private final String name;
                @Nullable
                private final String pixel;
                @Nullable
                private final String category;
                @Nullable
                private final String event;
                @Nullable
                private final String cbMetricsName;
                @Nullable
                private final String meterName;
                @Nullable
                private final String context;

                public Metric(@JsonProperty(value="instance") @Nullable String instance, @JsonProperty(value="job") @Nullable String job, @JsonProperty(value="container") @Nullable String container, @JsonProperty(value="endpoint") @Nullable String endpoint, @JsonProperty(value="namespace") @Nullable String namespace, @JsonProperty(value="pod") @Nullable String pod, @JsonProperty(value="service") @Nullable String service, @JsonProperty(value="target") @Nullable String target, @JsonProperty(value="path") @Nullable String path, @JsonProperty(value="supported") @Nullable String supported, @JsonProperty(value="__name__") @Nullable String name, @JsonProperty(value="pixel") @Nullable String pixel, @JsonProperty(value="category") @Nullable String category, @JsonProperty(value="event") @Nullable String event, @JsonProperty(value="name") @Nullable String cbMetricsName, @JsonProperty(value="meter_name") @Nullable String meterName, @JsonProperty(value="context") @Nullable String context) {
                    this.instance = instance;
                    this.job = job;
                    this.container = container;
                    this.endpoint = endpoint;
                    this.namespace = namespace;
                    this.pod = pod;
                    this.service = service;
                    this.target = target;
                    this.path = path;
                    this.supported = supported;
                    this.name = name;
                    this.pixel = pixel;
                    this.category = category;
                    this.event = event;
                    this.cbMetricsName = cbMetricsName;
                    this.meterName = meterName;
                    this.context = context;
                }

                @Nullable
                public final String getInstance() {
                    return this.instance;
                }

                @Nullable
                public final String getJob() {
                    return this.job;
                }

                @Nullable
                public final String getContainer() {
                    return this.container;
                }

                @Nullable
                public final String getEndpoint() {
                    return this.endpoint;
                }

                @Nullable
                public final String getNamespace() {
                    return this.namespace;
                }

                @Nullable
                public final String getPod() {
                    return this.pod;
                }

                @Nullable
                public final String getService() {
                    return this.service;
                }

                @Nullable
                public final String getTarget() {
                    return this.target;
                }

                @Nullable
                public final String getPath() {
                    return this.path;
                }

                @Nullable
                public final String getSupported() {
                    return this.supported;
                }

                @Nullable
                public final String getName() {
                    return this.name;
                }

                @Nullable
                public final String getPixel() {
                    return this.pixel;
                }

                @Nullable
                public final String getCategory() {
                    return this.category;
                }

                @Nullable
                public final String getEvent() {
                    return this.event;
                }

                @Nullable
                public final String getCbMetricsName() {
                    return this.cbMetricsName;
                }

                @Nullable
                public final String getMeterName() {
                    return this.meterName;
                }

                @Nullable
                public final String getContext() {
                    return this.context;
                }

                @Nullable
                public final String component1() {
                    return this.instance;
                }

                @Nullable
                public final String component2() {
                    return this.job;
                }

                @Nullable
                public final String component3() {
                    return this.container;
                }

                @Nullable
                public final String component4() {
                    return this.endpoint;
                }

                @Nullable
                public final String component5() {
                    return this.namespace;
                }

                @Nullable
                public final String component6() {
                    return this.pod;
                }

                @Nullable
                public final String component7() {
                    return this.service;
                }

                @Nullable
                public final String component8() {
                    return this.target;
                }

                @Nullable
                public final String component9() {
                    return this.path;
                }

                @Nullable
                public final String component10() {
                    return this.supported;
                }

                @Nullable
                public final String component11() {
                    return this.name;
                }

                @Nullable
                public final String component12() {
                    return this.pixel;
                }

                @Nullable
                public final String component13() {
                    return this.category;
                }

                @Nullable
                public final String component14() {
                    return this.event;
                }

                @Nullable
                public final String component15() {
                    return this.cbMetricsName;
                }

                @Nullable
                public final String component16() {
                    return this.meterName;
                }

                @Nullable
                public final String component17() {
                    return this.context;
                }

                @NotNull
                public final Metric copy(@JsonProperty(value="instance") @Nullable String instance, @JsonProperty(value="job") @Nullable String job, @JsonProperty(value="container") @Nullable String container, @JsonProperty(value="endpoint") @Nullable String endpoint, @JsonProperty(value="namespace") @Nullable String namespace, @JsonProperty(value="pod") @Nullable String pod, @JsonProperty(value="service") @Nullable String service, @JsonProperty(value="target") @Nullable String target, @JsonProperty(value="path") @Nullable String path, @JsonProperty(value="supported") @Nullable String supported, @JsonProperty(value="__name__") @Nullable String name, @JsonProperty(value="pixel") @Nullable String pixel, @JsonProperty(value="category") @Nullable String category, @JsonProperty(value="event") @Nullable String event, @JsonProperty(value="name") @Nullable String cbMetricsName, @JsonProperty(value="meter_name") @Nullable String meterName, @JsonProperty(value="context") @Nullable String context) {
                    return new Metric(instance, job, container, endpoint, namespace, pod, service, target, path, supported, name, pixel, category, event, cbMetricsName, meterName, context);
                }

                public static /* synthetic */ Metric copy$default(Metric metric, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, String string16, String string17, int n, Object object) {
                    if ((n & 1) != 0) {
                        string = metric.instance;
                    }
                    if ((n & 2) != 0) {
                        string2 = metric.job;
                    }
                    if ((n & 4) != 0) {
                        string3 = metric.container;
                    }
                    if ((n & 8) != 0) {
                        string4 = metric.endpoint;
                    }
                    if ((n & 0x10) != 0) {
                        string5 = metric.namespace;
                    }
                    if ((n & 0x20) != 0) {
                        string6 = metric.pod;
                    }
                    if ((n & 0x40) != 0) {
                        string7 = metric.service;
                    }
                    if ((n & 0x80) != 0) {
                        string8 = metric.target;
                    }
                    if ((n & 0x100) != 0) {
                        string9 = metric.path;
                    }
                    if ((n & 0x200) != 0) {
                        string10 = metric.supported;
                    }
                    if ((n & 0x400) != 0) {
                        string11 = metric.name;
                    }
                    if ((n & 0x800) != 0) {
                        string12 = metric.pixel;
                    }
                    if ((n & 0x1000) != 0) {
                        string13 = metric.category;
                    }
                    if ((n & 0x2000) != 0) {
                        string14 = metric.event;
                    }
                    if ((n & 0x4000) != 0) {
                        string15 = metric.cbMetricsName;
                    }
                    if ((n & 0x8000) != 0) {
                        string16 = metric.meterName;
                    }
                    if ((n & 0x10000) != 0) {
                        string17 = metric.context;
                    }
                    return metric.copy(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17);
                }

                @NotNull
                public String toString() {
                    return "Metric(instance=" + this.instance + ", job=" + this.job + ", container=" + this.container + ", endpoint=" + this.endpoint + ", namespace=" + this.namespace + ", pod=" + this.pod + ", service=" + this.service + ", target=" + this.target + ", path=" + this.path + ", supported=" + this.supported + ", name=" + this.name + ", pixel=" + this.pixel + ", category=" + this.category + ", event=" + this.event + ", cbMetricsName=" + this.cbMetricsName + ", meterName=" + this.meterName + ", context=" + this.context + ")";
                }

                public int hashCode() {
                    int result = this.instance == null ? 0 : this.instance.hashCode();
                    result = result * 31 + (this.job == null ? 0 : this.job.hashCode());
                    result = result * 31 + (this.container == null ? 0 : this.container.hashCode());
                    result = result * 31 + (this.endpoint == null ? 0 : this.endpoint.hashCode());
                    result = result * 31 + (this.namespace == null ? 0 : this.namespace.hashCode());
                    result = result * 31 + (this.pod == null ? 0 : this.pod.hashCode());
                    result = result * 31 + (this.service == null ? 0 : this.service.hashCode());
                    result = result * 31 + (this.target == null ? 0 : this.target.hashCode());
                    result = result * 31 + (this.path == null ? 0 : this.path.hashCode());
                    result = result * 31 + (this.supported == null ? 0 : this.supported.hashCode());
                    result = result * 31 + (this.name == null ? 0 : this.name.hashCode());
                    result = result * 31 + (this.pixel == null ? 0 : this.pixel.hashCode());
                    result = result * 31 + (this.category == null ? 0 : this.category.hashCode());
                    result = result * 31 + (this.event == null ? 0 : this.event.hashCode());
                    result = result * 31 + (this.cbMetricsName == null ? 0 : this.cbMetricsName.hashCode());
                    result = result * 31 + (this.meterName == null ? 0 : this.meterName.hashCode());
                    result = result * 31 + (this.context == null ? 0 : this.context.hashCode());
                    return result;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Metric)) {
                        return false;
                    }
                    Metric metric = (Metric)other;
                    if (!Intrinsics.areEqual((Object)this.instance, (Object)metric.instance)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.job, (Object)metric.job)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.container, (Object)metric.container)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.endpoint, (Object)metric.endpoint)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.namespace, (Object)metric.namespace)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.pod, (Object)metric.pod)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.service, (Object)metric.service)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.target, (Object)metric.target)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.path, (Object)metric.path)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.supported, (Object)metric.supported)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.name, (Object)metric.name)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.pixel, (Object)metric.pixel)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.category, (Object)metric.category)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.event, (Object)metric.event)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.cbMetricsName, (Object)metric.cbMetricsName)) {
                        return false;
                    }
                    if (!Intrinsics.areEqual((Object)this.meterName, (Object)metric.meterName)) {
                        return false;
                    }
                    return Intrinsics.areEqual((Object)this.context, (Object)metric.context);
                }
            }
        }
    }
}

