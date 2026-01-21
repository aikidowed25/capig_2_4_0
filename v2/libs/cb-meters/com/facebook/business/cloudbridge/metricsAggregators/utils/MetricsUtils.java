/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse
 *  com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse$Data$Result
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.utils;

import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002 !B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J,\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nJJ\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u00060\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fJ6\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0013J\u0014\u0010\u0016\u001a\u00020\u00172\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nJ$\u0010\u0018\u001a\u00020\f2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J.\u0010\u001d\u001a\u00020\b2\u001e\u0010\u001e\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00062\u0006\u0010\u001f\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/utils/MetricsUtils;", "", "counter", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "(Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;)V", "fetchBreakDownDataByCategory", "", "", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "pixelIDs", "", "fetchDataCountsPerPixelPerCategory", "", "categories", "timeWindowMins", "", "queryTimestamp", "fetchEventCount", "data", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;", "", "timestamps", "fetchEventMetricsPlaceholder", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSnapshot;", "fetchEventMetricsTimestamp", "filteringFunction", "Lkotlin/Function1;", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse$Data$Result;", "", "getEventCounterFromBreakDownForKey", "breakdownByCategory", "key", "PixelDomainNameDatum", "RawEventData", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
@SourceDebugExtension(value={"SMAP\nMetricsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetricsUtils.kt\ncom/facebook/business/cloudbridge/metricsAggregators/utils/MetricsUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,211:1\n1557#2:212\n1628#2,3:213\n774#2:217\n865#2,2:218\n1485#2:220\n1510#2,3:221\n1513#2,3:231\n1246#2,2:236\n1485#2:238\n1510#2,3:239\n1513#2,3:249\n1246#2,4:254\n1249#2:258\n1557#2:259\n1628#2,3:260\n774#2:263\n865#2,2:264\n1485#2:266\n1510#2,3:267\n1513#2,3:277\n1246#2,2:282\n1485#2:284\n1510#2,3:285\n1513#2,3:295\n1246#2,4:300\n1249#2:304\n1557#2:305\n1628#2,3:306\n774#2:309\n865#2,2:310\n1485#2:312\n1510#2,3:313\n1513#2,3:323\n1246#2,2:328\n1485#2:330\n1510#2,3:331\n1513#2,3:341\n1246#2,4:346\n1249#2:350\n1279#2,2:351\n1293#2,4:353\n1#3:216\n381#4,7:224\n462#4:234\n412#4:235\n381#4,7:242\n462#4:252\n412#4:253\n381#4,7:270\n462#4:280\n412#4:281\n381#4,7:288\n462#4:298\n412#4:299\n381#4,7:316\n462#4:326\n412#4:327\n381#4,7:334\n462#4:344\n412#4:345\n*S KotlinDebug\n*F\n+ 1 MetricsUtils.kt\ncom/facebook/business/cloudbridge/metricsAggregators/utils/MetricsUtils\n*L\n30#1:212\n30#1:213,3\n34#1:217\n34#1:218,2\n38#1:220\n38#1:221,3\n38#1:231,3\n39#1:236,2\n41#1:238\n41#1:239,3\n41#1:249,3\n42#1:254,4\n39#1:258\n111#1:259\n111#1:260,3\n115#1:263\n115#1:264,2\n117#1:266\n117#1:267,3\n117#1:277,3\n118#1:282,2\n120#1:284\n120#1:285,3\n120#1:295,3\n121#1:300,4\n118#1:304\n180#1:305\n180#1:306,3\n185#1:309\n185#1:310,2\n194#1:312\n194#1:313,3\n194#1:323,3\n195#1:328,2\n197#1:330\n197#1:331,3\n197#1:341,3\n198#1:346,4\n195#1:350\n208#1:351,2\n208#1:353,4\n38#1:224,7\n39#1:234\n39#1:235\n41#1:242,7\n42#1:252\n42#1:253\n117#1:270,7\n118#1:280\n118#1:281\n120#1:288,7\n121#1:298\n121#1:299\n194#1:316,7\n195#1:326\n195#1:327\n197#1:334,7\n198#1:344\n198#1:345\n*E\n"})
public final class MetricsUtils {
    @NotNull
    private final Counters counter;

    public MetricsUtils(@NotNull Counters counter) {
        Intrinsics.checkNotNullParameter((Object)counter, (String)"counter");
        this.counter = counter;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final EventMetricsSnapshot fetchEventMetricsPlaceholder(@NotNull List<String> pixelIDs) {
        Map map;
        Map map2;
        Map map3;
        Map map4;
        Object object;
        List allCAPICounters;
        Object element$iv$iv$iv2;
        Object object2;
        Object object3;
        Map.Entry entry;
        void $this$mapValuesTo$iv$iv;
        void $this$mapValues$iv;
        Object key$iv$iv;
        void $this$groupByTo$iv$iv;
        Object[] $this$groupBy$iv;
        Object it;
        void $this$filterTo$iv$iv;
        Object[] objectArray;
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Intrinsics.checkNotNullParameter(pixelIDs, (String)"pixelIDs");
        Map<String, Map<String, EventCounter>> breakdownByCategory = this.fetchBreakDownDataByCategory(pixelIDs);
        Iterable iterable = this.counter.getPixelCategoryDomains();
        boolean $i$f$map = false;
        void var6_6 = $this$map$iv;
        Object[] destination$iv$iv = (Object[])new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it2;
            String string = (String)item$iv$iv;
            objectArray = destination$iv$iv;
            boolean bl = false;
            String[] stringArray = new String[]{"."};
            List list = StringsKt.split$default((CharSequence)((CharSequence)it2), (String[])stringArray, (boolean)false, (int)0, (int)6, null);
            String itemPixelID = (String)list.get(0);
            String category = (String)list.get(1);
            String domainName = (String)list.get(2);
            objectArray.add(new PixelDomainNameDatum(category, itemPixelID, this.counter.decode(domainName)));
        }
        Iterable data1 = (List)destination$iv$iv;
        boolean bl = false;
        Iterable $this$filter$iv = data1;
        boolean $i$f$filter = false;
        Iterable iterable2 = $this$filter$iv;
        Collection destination$iv$iv2 = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            it = (PixelDomainNameDatum)element$iv$iv;
            boolean bl2 = false;
            if (!pixelIDs.contains(((PixelDomainNameDatum)it).getPixelID())) continue;
            destination$iv$iv2.add(element$iv$iv);
        }
        List dataPixelDomain = (List)destination$iv$iv2;
        data1 = dataPixelDomain;
        boolean $i$f$groupBy = false;
        $this$filter$iv = $this$groupBy$iv;
        Object[] destination$iv$iv3 = (Object[])new LinkedHashMap();
        boolean $i$f$groupByTo = false;
        for (Object element$iv$iv : $this$groupByTo$iv$iv) {
            Object object4;
            PixelDomainNameDatum it3 = (PixelDomainNameDatum)element$iv$iv;
            boolean bl3 = false;
            key$iv$iv = it3.getCategory();
            Object[] $this$getOrPut$iv$iv$iv = destination$iv$iv3;
            boolean $i$f$getOrPut = false;
            Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
            if (value$iv$iv$iv == null) {
                boolean bl4 = false;
                List answer$iv$iv$iv = new ArrayList();
                $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                object4 = answer$iv$iv$iv;
            } else {
                object4 = value$iv$iv$iv;
            }
            List list$iv$iv = (List)object4;
            list$iv$iv.add(element$iv$iv);
        }
        $this$groupBy$iv = destination$iv$iv3;
        boolean $i$f$mapValues = false;
        $this$groupByTo$iv$iv = $this$mapValues$iv;
        destination$iv$iv3 = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
        boolean $i$f$mapValuesTo22 = false;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        boolean $i$f$associateByTo22 = false;
        for (Object element$iv$iv$iv2 : $this$associateByTo$iv$iv$iv) {
            void $this$mapValuesTo$iv$iv2;
            void $this$mapValues$iv2;
            Object key$iv$iv2;
            void $this$groupByTo$iv$iv2;
            Map $this$groupBy$iv2;
            void it$iv$iv;
            key$iv$iv = (Map.Entry)element$iv$iv$iv2;
            Object[] $this$getOrPut$iv$iv$iv = destination$iv$iv3;
            boolean bl5 = false;
            entry = (Map.Entry)element$iv$iv$iv2;
            Object k = it$iv$iv.getKey();
            objectArray = $this$getOrPut$iv$iv$iv;
            boolean bl6 = false;
            String category = (String)entry.getKey();
            List items = (List)entry.getValue();
            Iterable iterable3 = items;
            boolean $i$f$groupBy2 = false;
            void var23_57 = $this$groupBy$iv2;
            Map destination$iv$iv4 = new LinkedHashMap();
            boolean $i$f$groupByTo2 = false;
            for (Object element$iv$iv : $this$groupByTo$iv$iv2) {
                Object object5;
                PixelDomainNameDatum it4 = (PixelDomainNameDatum)element$iv$iv;
                boolean bl7 = false;
                key$iv$iv2 = it4.getDomainName();
                Map $this$getOrPut$iv$iv$iv2 = destination$iv$iv4;
                boolean $i$f$getOrPut = false;
                Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv2.get(key$iv$iv2);
                if (value$iv$iv$iv == null) {
                    boolean bl8 = false;
                    List answer$iv$iv$iv = new ArrayList();
                    $this$getOrPut$iv$iv$iv2.put(key$iv$iv2, answer$iv$iv$iv);
                    object5 = answer$iv$iv$iv;
                } else {
                    object5 = value$iv$iv$iv;
                }
                List list$iv$iv = (List)object5;
                list$iv$iv.add(element$iv$iv);
            }
            $this$groupBy$iv2 = destination$iv$iv4;
            boolean $i$f$mapValues2 = false;
            $this$groupByTo$iv$iv2 = $this$mapValues$iv2;
            destination$iv$iv4 = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv2.size()));
            boolean $i$f$mapValuesTo = false;
            Iterable $this$associateByTo$iv$iv$iv2 = $this$mapValuesTo$iv$iv2.entrySet();
            boolean $i$f$associateByTo = false;
            for (Object element$iv$iv$iv3 : $this$associateByTo$iv$iv$iv2) {
                void it$iv$iv2;
                key$iv$iv2 = (Map.Entry)element$iv$iv$iv3;
                Map map5 = destination$iv$iv4;
                $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv = false;
                Map.Entry entry2 = (Map.Entry)element$iv$iv$iv3;
                Object k2 = it$iv$iv2.getKey();
                Map map6 = map5;
                boolean bl9 = false;
                String domainName = (String)entry2.getKey();
                List itemsPerDomain = (List)entry2.getValue();
                Iterable iterable4 = itemsPerDomain;
                long l = 0L;
                for (Object t : iterable4) {
                    void it5;
                    PixelDomainNameDatum pixelDomainNameDatum = (PixelDomainNameDatum)t;
                    long l2 = l;
                    boolean bl10 = false;
                    long l3 = this.counter.getPixelDomainCount(category, it5.getPixelID(), domainName);
                    l = l2 + l3;
                }
                Long l4 = l;
                map6.put(k2, l4);
            }
            Map map7 = destination$iv$iv4;
            objectArray.put(k, map7);
        }
        Object[] breakdownPixelDomainByCategory = destination$iv$iv3;
        EventCounter eventsReceived = this.getEventCounterFromBreakDownForKey(breakdownByCategory, "received");
        EventCounter eventsSent = this.getEventCounterFromBreakDownForKey(breakdownByCategory, "sent");
        destination$iv$iv3 = new Collection[3];
        Map<String, EventCounter> map8 = breakdownByCategory.get("capi_response_error");
        if (map8 == null || (map8 = map8.values()) == null) {
            map8 = destination$iv$iv3[0] = (Collection)CollectionsKt.emptyList();
        }
        if ((object3 = breakdownByCategory.get("http_error")) == null || (object3 = object3.values()) == null) {
            object3 = destination$iv$iv3[1] = (Collection)CollectionsKt.emptyList();
        }
        if ((object2 = breakdownByCategory.get("capi_publish_success")) == null || (object2 = object2.values()) == null) {
            object2 = destination$iv$iv3[2] = (Collection)CollectionsKt.emptyList();
        }
        if (!(element$iv$iv$iv2 = ((Iterable)(allCAPICounters = CollectionsKt.flatten((Iterable)CollectionsKt.listOf((Object[])destination$iv$iv3)))).iterator()).hasNext()) {
            object = null;
        } else {
            it = (EventCounter)element$iv$iv$iv2.next();
            boolean bl11 = false;
            it = it.getTimestamp();
            while (element$iv$iv$iv2.hasNext()) {
                EventCounter it6 = (EventCounter)element$iv$iv$iv2.next();
                $i$a$-maxOfOrNull-MetricsUtils$fetchEventMetricsPlaceholder$capiPublishAttempts$1 = false;
                Comparable comparable = Long.valueOf(it6.getTimestamp());
                if (it.compareTo(comparable) >= 0) continue;
                it = comparable;
            }
            object = it;
        }
        Long l = (Long)object;
        long $i$f$mapValuesTo22 = l != null ? l : 0L;
        element$iv$iv$iv2 = allCAPICounters;
        long it7 = 0L;
        Iterator iterator = element$iv$iv$iv2.iterator();
        while (iterator.hasNext()) {
            void it8;
            entry = iterator.next();
            EventCounter bl6 = (EventCounter)entry;
            long l5 = it7;
            boolean bl12 = false;
            long l6 = it8.getCount();
            it7 = l5 + l6;
        }
        long $i$f$associateByTo22 = it7;
        EventCounter capiPublishAttempts = new EventCounter($i$f$associateByTo22, $i$f$mapValuesTo22);
        EventCounter capiPublishSuccess = this.getEventCounterFromBreakDownForKey(breakdownByCategory, "capi_publish_success");
        EventCounter capiPublishError = this.getEventCounterFromBreakDownForKey(breakdownByCategory, "capi_response_error");
        EventCounter kinesisPublishSuccess = this.getEventCounterFromBreakDownForKey(breakdownByCategory, "kinesis_publish_success");
        EventCounter kinesisPublishError = this.getEventCounterFromBreakDownForKey(breakdownByCategory, "kinesis_response_error");
        EventCounter httpPublishSuccess = this.getEventCounterFromBreakDownForKey(breakdownByCategory, "http_publish_success");
        EventCounter httpPublishError = this.getEventCounterFromBreakDownForKey(breakdownByCategory, "http_response_error");
        Map map9 = breakdownByCategory.get("received");
        if (map9 == null) {
            map9 = MapsKt.emptyMap();
        }
        if ((map4 = breakdownByCategory.get("sent")) == null) {
            map4 = MapsKt.emptyMap();
        }
        if ((map3 = breakdownByCategory.get("capi_response_error")) == null) {
            map3 = MapsKt.emptyMap();
        }
        if ((map2 = (Map)breakdownPixelDomainByCategory.get("received")) == null) {
            map2 = MapsKt.emptyMap();
        }
        if ((map = (Map)breakdownPixelDomainByCategory.get("sent")) == null) {
            map = MapsKt.emptyMap();
        }
        return new EventMetricsSnapshot(eventsReceived, map9, eventsSent, map4, capiPublishAttempts, capiPublishSuccess, capiPublishError, kinesisPublishSuccess, kinesisPublishError, httpPublishSuccess, httpPublishError, map3, map2, map);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Map<String, Map<String, EventCounter>> fetchBreakDownDataByCategory(@NotNull List<String> pixelIDs) {
        void $this$mapValuesTo$iv$iv;
        Object key$iv$iv;
        Object $this$groupByTo$iv$iv;
        Iterator $this$filterTo$iv$iv;
        Object object;
        Object object2;
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter(pixelIDs, (String)"pixelIDs");
        Iterable $this$map$iv = this.counter.getLastFiredTimes().entrySet();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Object destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            Map.Entry entry = (Map.Entry)item$iv$iv;
            object2 = destination$iv$iv;
            boolean bl = false;
            String[] stringArray = new String[]{"."};
            object = StringsKt.split$default((CharSequence)((CharSequence)it.getKey()), (String[])stringArray, (boolean)false, (int)0, (int)6, null);
            String itemPixelID = (String)object.get(0);
            String category = (String)object.get(1);
            String eventName = (String)object.get(2);
            object2.add(new RawEventData(category, itemPixelID, this.counter.decode(eventName), ((AtomicLong)it.getValue()).longValue()));
        }
        List data = (List)destination$iv$iv;
        boolean $i$a$-let-MetricsUtils$fetchBreakDownDataByCategory$data$32 = false;
        Iterable $this$filter$iv = data;
        boolean $i$f$filter = false;
        Iterable iterable2 = $this$filter$iv;
        Collection destination$iv$iv2 = new ArrayList();
        boolean $i$f$filterTo = false;
        Iterator bl = $this$filterTo$iv$iv.iterator();
        while (bl.hasNext()) {
            Object element$iv$iv = bl.next();
            RawEventData it = (RawEventData)element$iv$iv;
            boolean bl2 = false;
            if (!pixelIDs.contains(it.getPixelID())) continue;
            destination$iv$iv2.add(element$iv$iv);
        }
        List data2 = (List)destination$iv$iv2;
        Iterable $this$groupBy$iv = data2;
        boolean $i$f$groupBy = false;
        Iterable $i$a$-let-MetricsUtils$fetchBreakDownDataByCategory$data$32 = $this$groupBy$iv;
        destination$iv$iv = new LinkedHashMap();
        boolean $i$f$groupByTo = false;
        $this$filterTo$iv$iv = $this$groupByTo$iv$iv.iterator();
        while ($this$filterTo$iv$iv.hasNext()) {
            Object object3;
            Object element$iv$iv = $this$filterTo$iv$iv.next();
            RawEventData it = (RawEventData)element$iv$iv;
            boolean bl3 = false;
            key$iv$iv = it.getCategory();
            Object $this$getOrPut$iv$iv$iv = destination$iv$iv;
            boolean $i$f$getOrPut = false;
            Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
            if (value$iv$iv$iv == null) {
                boolean bl4 = false;
                List answer$iv$iv$iv = new ArrayList();
                $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                object3 = answer$iv$iv$iv;
            } else {
                object3 = value$iv$iv$iv;
            }
            List list$iv$iv = (List)object3;
            list$iv$iv.add(element$iv$iv);
        }
        Object $this$mapValues$iv = destination$iv$iv;
        boolean $i$f$mapValues = false;
        $this$groupByTo$iv$iv = $this$mapValues$iv;
        destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
        boolean $i$f$mapValuesTo = false;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            void $this$mapValuesTo$iv$iv2;
            void $this$mapValues$iv2;
            Object key$iv$iv2;
            void $this$groupByTo$iv$iv2;
            Map $this$groupBy$iv2;
            void it$iv$iv;
            key$iv$iv = (Map.Entry)element$iv$iv$iv;
            object = destination$iv$iv;
            boolean bl5 = false;
            Map.Entry entry = (Map.Entry)element$iv$iv$iv;
            Object k = it$iv$iv.getKey();
            object2 = object;
            boolean bl6 = false;
            String category = (String)entry.getKey();
            List items = (List)entry.getValue();
            Iterable iterable3 = items;
            boolean $i$f$groupBy2 = false;
            void var21_38 = $this$groupBy$iv2;
            Map destination$iv$iv3 = new LinkedHashMap();
            boolean $i$f$groupByTo2 = false;
            for (Object element$iv$iv : $this$groupByTo$iv$iv2) {
                Object object4;
                RawEventData it = (RawEventData)element$iv$iv;
                boolean bl7 = false;
                key$iv$iv2 = it.getEventName();
                Map $this$getOrPut$iv$iv$iv = destination$iv$iv3;
                boolean $i$f$getOrPut = false;
                Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv2);
                if (value$iv$iv$iv == null) {
                    boolean bl8 = false;
                    List answer$iv$iv$iv = new ArrayList();
                    $this$getOrPut$iv$iv$iv.put(key$iv$iv2, answer$iv$iv$iv);
                    object4 = answer$iv$iv$iv;
                } else {
                    object4 = value$iv$iv$iv;
                }
                List list$iv$iv = (List)object4;
                list$iv$iv.add(element$iv$iv);
            }
            $this$groupBy$iv2 = destination$iv$iv3;
            boolean $i$f$mapValues2 = false;
            $this$groupByTo$iv$iv2 = $this$mapValues$iv2;
            destination$iv$iv3 = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv2.size()));
            boolean $i$f$mapValuesTo2 = false;
            Iterable $this$associateByTo$iv$iv$iv2 = $this$mapValuesTo$iv$iv2.entrySet();
            boolean $i$f$associateByTo2 = false;
            for (Object element$iv$iv$iv2 : $this$associateByTo$iv$iv$iv2) {
                long l;
                long l2;
                void it$iv$iv2;
                key$iv$iv2 = (Map.Entry)element$iv$iv$iv2;
                Map map = destination$iv$iv3;
                $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv = false;
                Map.Entry entry2 = (Map.Entry)element$iv$iv$iv2;
                Object k2 = it$iv$iv2.getKey();
                Map map2 = map;
                boolean bl9 = false;
                String eventName = (String)entry2.getKey();
                List itemsPerEvent = (List)entry2.getValue();
                Iterable iterable4 = itemsPerEvent;
                long l3 = 0L;
                for (Object t : iterable4) {
                    void it;
                    RawEventData rawEventData = (RawEventData)t;
                    l2 = l3;
                    boolean bl10 = false;
                    l = this.counter.getPixelEventCount(category, it.getPixelID(), eventName);
                    l3 = l2 + l;
                }
                iterable4 = itemsPerEvent;
                l2 = l3;
                Iterator iterator = iterable4.iterator();
                if (!iterator.hasNext()) {
                    throw new NoSuchElementException();
                }
                RawEventData it = (RawEventData)iterator.next();
                boolean bl11 = false;
                long l4 = it.getValue();
                while (iterator.hasNext()) {
                    RawEventData it2 = (RawEventData)iterator.next();
                    $i$a$-maxOf-MetricsUtils$fetchBreakDownDataByCategory$2$2$2 = false;
                    long l5 = it2.getValue();
                    if (l4 >= l5) continue;
                    l4 = l5;
                }
                long l6 = l = l4;
                long l7 = l2;
                EventCounter eventCounter = new EventCounter(l7, l6);
                map2.put(k2, eventCounter);
            }
            Map map = destination$iv$iv3;
            object2.put(k, map);
        }
        return destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final EventCounter getEventCounterFromBreakDownForKey(@NotNull Map<String, ? extends Map<String, EventCounter>> breakdownByCategory, @NotNull String key) {
        long l;
        Object object;
        long l2;
        Intrinsics.checkNotNullParameter(breakdownByCategory, (String)"breakdownByCategory");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Map<String, EventCounter> map = breakdownByCategory.get(key);
        if (map != null && (map = map.values()) != null) {
            Iterator iterator = ((Iterable)((Object)map)).iterator();
            if (!iterator.hasNext()) {
                throw new NoSuchElementException();
            }
            EventCounter it = (EventCounter)iterator.next();
            boolean bl = false;
            long l3 = it.getTimestamp();
            while (iterator.hasNext()) {
                EventCounter it2 = (EventCounter)iterator.next();
                $i$a$-maxOf-MetricsUtils$getEventCounterFromBreakDownForKey$1 = false;
                long l4 = it2.getTimestamp();
                if (l3 >= l4) continue;
                l3 = l4;
            }
            v1 = l3;
        } else {
            v1 = l2 = 0L;
        }
        if ((object = breakdownByCategory.get(key)) != null && (object = object.values()) != null) {
            Iterable iterable = (Iterable)object;
            long l5 = 0L;
            for (Object t : iterable) {
                void it;
                EventCounter eventCounter = (EventCounter)t;
                long l6 = l5;
                boolean bl = false;
                long l7 = it.getCount();
                l5 = l6 + l7;
            }
            l = l5;
        } else {
            l = 0L;
        }
        long l8 = l;
        return new EventCounter(l8, l2);
    }

    @NotNull
    public final EventCounter fetchEventCount(@NotNull RangeVectorResponse data, @NotNull Set<String> categories, @NotNull Set<String> pixelIDs, @Nullable RangeVectorResponse timestamps) {
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        Intrinsics.checkNotNullParameter(categories, (String)"categories");
        Intrinsics.checkNotNullParameter(pixelIDs, (String)"pixelIDs");
        Function1 filteringFunction2 = (Function1)new Function1<RangeVectorResponse.Data.Result, Boolean>(categories, pixelIDs){
            final /* synthetic */ Set<String> $categories;
            final /* synthetic */ Set<String> $pixelIDs;
            {
                this.$categories = $categories;
                this.$pixelIDs = $pixelIDs;
                super(1);
            }

            public final Boolean invoke(RangeVectorResponse.Data.Result result2) {
                Intrinsics.checkNotNullParameter((Object)result2, (String)"result");
                return CollectionsKt.contains((Iterable)this.$categories, (Object)result2.getMetric().getCategory()) && CollectionsKt.contains((Iterable)this.$pixelIDs, (Object)result2.getMetric().getPixel());
            }
        };
        long count = data.filterAndSum(filteringFunction2);
        if (timestamps == null) {
            return new EventCounter(count, 0L, 2, null);
        }
        long eventTimestamp = this.fetchEventMetricsTimestamp((Function1<? super RangeVectorResponse.Data.Result, Boolean>)filteringFunction2, timestamps);
        return new EventCounter(count, eventTimestamp);
    }

    public static /* synthetic */ EventCounter fetchEventCount$default(MetricsUtils metricsUtils, RangeVectorResponse rangeVectorResponse, Set set, Set set2, RangeVectorResponse rangeVectorResponse2, int n, Object object) {
        if ((n & 8) != 0) {
            rangeVectorResponse2 = null;
        }
        return metricsUtils.fetchEventCount(rangeVectorResponse, set, set2, rangeVectorResponse2);
    }

    private final long fetchEventMetricsTimestamp(Function1<? super RangeVectorResponse.Data.Result, Boolean> filteringFunction2, RangeVectorResponse data) {
        return data.filterAndMax(filteringFunction2);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Map<String, Map<String, Long>> fetchDataCountsPerPixelPerCategory(@NotNull List<String> pixelIDs, @NotNull List<String> categories, int timeWindowMins, long queryTimestamp) {
        Map map;
        Object object;
        void $this$mapValuesTo$iv$iv;
        void $this$mapValues$iv;
        Object list$iv$iv;
        Object key$iv$iv;
        void $this$groupByTo$iv$iv;
        Map $this$groupBy$iv;
        void $this$filterTo$iv$iv;
        Object object2;
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Intrinsics.checkNotNullParameter(pixelIDs, (String)"pixelIDs");
        Intrinsics.checkNotNullParameter(categories, (String)"categories");
        int timeWindowMillis = timeWindowMins * 60 * 1000;
        Iterable iterable = this.counter.getLastFiredTimes().entrySet();
        boolean $i$f$map = false;
        void var10_9 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            Map.Entry entry = (Map.Entry)item$iv$iv;
            object2 = destination$iv$iv;
            boolean bl = false;
            String[] stringArray = new String[]{"."};
            List list = StringsKt.split$default((CharSequence)((CharSequence)it.getKey()), (String[])stringArray, (boolean)false, (int)0, (int)6, null);
            String itemPixelID = (String)list.get(0);
            String category = (String)list.get(1);
            String eventName = (String)list.get(2);
            object2.add(new RawEventData(category, itemPixelID, this.counter.decode(eventName), ((AtomicLong)it.getValue()).longValue()));
        }
        Iterable data = (List)destination$iv$iv;
        boolean bl = false;
        Iterable $this$filter$iv = data;
        boolean $i$f$filter = false;
        Iterable iterable2 = $this$filter$iv;
        Collection destination$iv$iv2 = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            RawEventData it = (RawEventData)element$iv$iv;
            boolean bl2 = false;
            if (!(pixelIDs.contains(it.getPixelID()) && categories.contains(it.getCategory()) && it.getValue() >= queryTimestamp - (long)timeWindowMillis && it.getValue() <= queryTimestamp)) continue;
            destination$iv$iv2.add(element$iv$iv);
        }
        List data2 = (List)destination$iv$iv2;
        data = data2;
        boolean $i$f$groupBy = false;
        $this$filter$iv = $this$groupBy$iv;
        Map destination$iv$iv3 = new LinkedHashMap();
        boolean $i$f$groupByTo = false;
        for (Object element$iv$iv : $this$groupByTo$iv$iv) {
            Object object3;
            RawEventData it = (RawEventData)element$iv$iv;
            boolean bl3 = false;
            key$iv$iv = it.getPixelID();
            Map $this$getOrPut$iv$iv$iv = destination$iv$iv3;
            boolean $i$f$getOrPut = false;
            Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
            if (value$iv$iv$iv == null) {
                boolean bl4 = false;
                List answer$iv$iv$iv = new ArrayList();
                $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                object3 = answer$iv$iv$iv;
            } else {
                object3 = value$iv$iv$iv;
            }
            list$iv$iv = (List)object3;
            list$iv$iv.add(element$iv$iv);
        }
        $this$groupBy$iv = destination$iv$iv3;
        boolean $i$f$mapValues = false;
        $this$groupByTo$iv$iv = $this$mapValues$iv;
        destination$iv$iv3 = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
        boolean $i$f$mapValuesTo = false;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            void $this$mapValuesTo$iv$iv2;
            void $this$mapValues$iv2;
            Object key$iv$iv2;
            void $this$groupByTo$iv$iv2;
            Map $this$groupBy$iv2;
            void it$iv$iv;
            key$iv$iv = (Map.Entry)element$iv$iv$iv;
            Map map2 = destination$iv$iv3;
            boolean bl5 = false;
            Map.Entry entry = (Map.Entry)element$iv$iv$iv;
            object = it$iv$iv.getKey();
            object2 = map2;
            boolean bl6 = false;
            List items = (List)entry.getValue();
            Iterable iterable3 = items;
            boolean $i$f$groupBy2 = false;
            void var26_46 = $this$groupBy$iv2;
            Map destination$iv$iv4 = new LinkedHashMap();
            boolean $i$f$groupByTo2 = false;
            for (Object element$iv$iv : $this$groupByTo$iv$iv2) {
                Object object4;
                RawEventData it = (RawEventData)element$iv$iv;
                boolean bl7 = false;
                key$iv$iv2 = it.getCategory();
                Map $this$getOrPut$iv$iv$iv = destination$iv$iv4;
                boolean $i$f$getOrPut = false;
                Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv2);
                if (value$iv$iv$iv == null) {
                    boolean bl8 = false;
                    List answer$iv$iv$iv = new ArrayList();
                    $this$getOrPut$iv$iv$iv.put(key$iv$iv2, answer$iv$iv$iv);
                    object4 = answer$iv$iv$iv;
                } else {
                    object4 = value$iv$iv$iv;
                }
                List list$iv$iv2 = (List)object4;
                list$iv$iv2.add(element$iv$iv);
            }
            $this$groupBy$iv2 = destination$iv$iv4;
            boolean $i$f$mapValues2 = false;
            $this$groupByTo$iv$iv2 = $this$mapValues$iv2;
            destination$iv$iv4 = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv2.size()));
            boolean $i$f$mapValuesTo2 = false;
            Iterable $this$associateByTo$iv$iv$iv2 = $this$mapValuesTo$iv$iv2.entrySet();
            boolean $i$f$associateByTo2 = false;
            for (Object element$iv$iv$iv2 : $this$associateByTo$iv$iv$iv2) {
                void it$iv$iv2;
                key$iv$iv2 = (Map.Entry)element$iv$iv$iv2;
                Map map3 = destination$iv$iv4;
                $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv = false;
                Map.Entry entry2 = (Map.Entry)element$iv$iv$iv2;
                Object k = it$iv$iv2.getKey();
                Map map4 = map3;
                boolean bl9 = false;
                List itemsPerCategory = (List)entry2.getValue();
                Iterable iterable4 = itemsPerCategory;
                long l = 0L;
                for (Object t : iterable4) {
                    void it;
                    RawEventData rawEventData = (RawEventData)t;
                    long l2 = l;
                    boolean bl10 = false;
                    long l3 = this.counter.getPixelEventCount(it.getCategory(), it.getPixelID(), it.getEventName());
                    l = l2 + l3;
                }
                Long l4 = l;
                map4.put(k, l4);
            }
            map = destination$iv$iv4;
            object2.put(object, map);
        }
        Map groupedData = destination$iv$iv3;
        Iterable $this$associateWith$iv = pixelIDs;
        boolean $i$f$associateWith = false;
        LinkedHashMap result$iv = new LinkedHashMap(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
        Iterable $this$associateWithTo$iv$iv = $this$associateWith$iv;
        boolean $i$f$associateWithTo = false;
        for (Object element$iv$iv : $this$associateWithTo$iv$iv) {
            void pixelID;
            list$iv$iv = (String)element$iv$iv;
            object = element$iv$iv;
            object2 = result$iv;
            boolean bl11 = false;
            Map map5 = (Map)groupedData.get(pixelID);
            if (map5 == null) {
                map5 = MapsKt.emptyMap();
            }
            map = map5;
            object2.put(object, map);
        }
        return result$iv;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/utils/MetricsUtils$PixelDomainNameDatum;", "", "category", "", "pixelID", "domainName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getDomainName", "getPixelID", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
    private static final class PixelDomainNameDatum {
        @NotNull
        private final String category;
        @NotNull
        private final String pixelID;
        @NotNull
        private final String domainName;

        public PixelDomainNameDatum(@NotNull String category, @NotNull String pixelID, @NotNull String domainName) {
            Intrinsics.checkNotNullParameter((Object)category, (String)"category");
            Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
            Intrinsics.checkNotNullParameter((Object)domainName, (String)"domainName");
            this.category = category;
            this.pixelID = pixelID;
            this.domainName = domainName;
        }

        @NotNull
        public final String getCategory() {
            return this.category;
        }

        @NotNull
        public final String getPixelID() {
            return this.pixelID;
        }

        @NotNull
        public final String getDomainName() {
            return this.domainName;
        }

        @NotNull
        public final String component1() {
            return this.category;
        }

        @NotNull
        public final String component2() {
            return this.pixelID;
        }

        @NotNull
        public final String component3() {
            return this.domainName;
        }

        @NotNull
        public final PixelDomainNameDatum copy(@NotNull String category, @NotNull String pixelID, @NotNull String domainName) {
            Intrinsics.checkNotNullParameter((Object)category, (String)"category");
            Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
            Intrinsics.checkNotNullParameter((Object)domainName, (String)"domainName");
            return new PixelDomainNameDatum(category, pixelID, domainName);
        }

        public static /* synthetic */ PixelDomainNameDatum copy$default(PixelDomainNameDatum pixelDomainNameDatum, String string, String string2, String string3, int n, Object object) {
            if ((n & 1) != 0) {
                string = pixelDomainNameDatum.category;
            }
            if ((n & 2) != 0) {
                string2 = pixelDomainNameDatum.pixelID;
            }
            if ((n & 4) != 0) {
                string3 = pixelDomainNameDatum.domainName;
            }
            return pixelDomainNameDatum.copy(string, string2, string3);
        }

        @NotNull
        public String toString() {
            return "PixelDomainNameDatum(category=" + this.category + ", pixelID=" + this.pixelID + ", domainName=" + this.domainName + ")";
        }

        public int hashCode() {
            int result2 = this.category.hashCode();
            result2 = result2 * 31 + this.pixelID.hashCode();
            result2 = result2 * 31 + this.domainName.hashCode();
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PixelDomainNameDatum)) {
                return false;
            }
            PixelDomainNameDatum pixelDomainNameDatum = (PixelDomainNameDatum)other;
            if (!Intrinsics.areEqual((Object)this.category, (Object)pixelDomainNameDatum.category)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.pixelID, (Object)pixelDomainNameDatum.pixelID)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.domainName, (Object)pixelDomainNameDatum.domainName);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/utils/MetricsUtils$RawEventData;", "", "category", "", "pixelID", "eventName", "value", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getCategory", "()Ljava/lang/String;", "getEventName", "getPixelID", "getValue", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
    public static final class RawEventData {
        @NotNull
        private final String category;
        @NotNull
        private final String pixelID;
        @NotNull
        private final String eventName;
        private final long value;

        public RawEventData(@NotNull String category, @NotNull String pixelID, @NotNull String eventName, long value) {
            Intrinsics.checkNotNullParameter((Object)category, (String)"category");
            Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
            Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
            this.category = category;
            this.pixelID = pixelID;
            this.eventName = eventName;
            this.value = value;
        }

        @NotNull
        public final String getCategory() {
            return this.category;
        }

        @NotNull
        public final String getPixelID() {
            return this.pixelID;
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        public final long getValue() {
            return this.value;
        }

        @NotNull
        public final String component1() {
            return this.category;
        }

        @NotNull
        public final String component2() {
            return this.pixelID;
        }

        @NotNull
        public final String component3() {
            return this.eventName;
        }

        public final long component4() {
            return this.value;
        }

        @NotNull
        public final RawEventData copy(@NotNull String category, @NotNull String pixelID, @NotNull String eventName, long value) {
            Intrinsics.checkNotNullParameter((Object)category, (String)"category");
            Intrinsics.checkNotNullParameter((Object)pixelID, (String)"pixelID");
            Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
            return new RawEventData(category, pixelID, eventName, value);
        }

        public static /* synthetic */ RawEventData copy$default(RawEventData rawEventData, String string, String string2, String string3, long l, int n, Object object) {
            if ((n & 1) != 0) {
                string = rawEventData.category;
            }
            if ((n & 2) != 0) {
                string2 = rawEventData.pixelID;
            }
            if ((n & 4) != 0) {
                string3 = rawEventData.eventName;
            }
            if ((n & 8) != 0) {
                l = rawEventData.value;
            }
            return rawEventData.copy(string, string2, string3, l);
        }

        @NotNull
        public String toString() {
            return "RawEventData(category=" + this.category + ", pixelID=" + this.pixelID + ", eventName=" + this.eventName + ", value=" + this.value + ")";
        }

        public int hashCode() {
            int result2 = this.category.hashCode();
            result2 = result2 * 31 + this.pixelID.hashCode();
            result2 = result2 * 31 + this.eventName.hashCode();
            result2 = result2 * 31 + Long.hashCode(this.value);
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RawEventData)) {
                return false;
            }
            RawEventData rawEventData = (RawEventData)other;
            if (!Intrinsics.areEqual((Object)this.category, (Object)rawEventData.category)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.pixelID, (Object)rawEventData.pixelID)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.eventName, (Object)rawEventData.eventName)) {
                return false;
            }
            return this.value == rawEventData.value;
        }
    }
}

