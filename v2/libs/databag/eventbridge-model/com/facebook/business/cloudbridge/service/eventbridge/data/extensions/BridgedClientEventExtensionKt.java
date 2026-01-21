/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.MultiMap
 *  kotlin.Metadata
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.service.eventbridge.data.extensions;

import com.facebook.business.cloudbridge.service.eventbridge.data.BridgedClientEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.extensions.BridgedClientEventExtensionKt;
import io.vertx.core.MultiMap;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"from", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/BridgedClientEvent;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/BridgedClientEvent$Companion;", "pixelId", "", "queryParams", "Lio/vertx/core/MultiMap;", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
@SourceDebugExtension(value={"SMAP\nBridgedClientEventExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BridgedClientEventExtension.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/extensions/BridgedClientEventExtensionKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,37:1\n774#2:38\n865#2,2:39\n1187#2,2:41\n1261#2,4:43\n774#2:47\n865#2,2:48\n1485#2:50\n1510#2,3:51\n1513#2,3:61\n1246#2,4:66\n381#3,7:54\n462#3:64\n412#3:65\n*S KotlinDebug\n*F\n+ 1 BridgedClientEventExtension.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/extensions/BridgedClientEventExtensionKt\n*L\n12#1:38\n12#1:39,2\n15#1:41,2\n15#1:43,4\n22#1:47\n22#1:48,2\n23#1:50\n23#1:51,3\n23#1:61,3\n26#1:66,4\n23#1:54,7\n26#1:64\n26#1:65\n*E\n"})
public final class BridgedClientEventExtensionKt {
    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final BridgedClientEvent from(@NotNull BridgedClientEvent.Companion $this$from, @NotNull String pixelId, @NotNull MultiMap queryParams) {
        void $this$mapValuesTo$iv$iv;
        void $this$mapValues$iv;
        Object value$iv$iv$iv;
        Object key$iv$iv;
        void $this$groupByTo$iv$iv;
        Object $this$groupBy$iv;
        void $this$filterTo$iv$iv;
        void $this$associateTo$iv$iv;
        Iterable $this$associate$iv;
        String k;
        void $this$filterTo$iv$iv2;
        Intrinsics.checkNotNullParameter((Object)$this$from, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)queryParams, (String)"queryParams");
        BridgedClientEvent.PixelParameters pixelParams = new BridgedClientEvent.PixelParameters(pixelId);
        pixelParams.setEvent(queryParams.get("ev"));
        String string = queryParams.get("fbp");
        if (string == null) {
            string = queryParams.get("fb.fbp");
        }
        pixelParams.setDomainScopedBrowserIdCookie(string);
        String string2 = queryParams.get("fbc");
        if (string2 == null) {
            string2 = queryParams.get("fb.fbc");
        }
        pixelParams.setClickIdCookie(string2);
        Iterable $this$filter$iv = (Iterable)queryParams;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Object destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv2) {
            Map.Entry entry = (Map.Entry)element$iv$iv;
            boolean bl = false;
            Intrinsics.checkNotNull((Object)entry);
            k = (String)entry.getKey();
            Intrinsics.checkNotNull((Object)k);
            if (!StringsKt.startsWith$default((String)k, (String)"cd[", (boolean)false, (int)2, null)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List customData = (List)destination$iv$iv;
        $this$filter$iv = customData;
        BridgedClientEvent.PixelParameters pixelParameters = pixelParams;
        boolean $i$f$associate = false;
        int capacity$iv22 = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
        destination$iv$iv = $this$associate$iv;
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv22);
        boolean $i$f$associateTo = false;
        for (Object element$iv$iv2 : $this$associateTo$iv$iv) {
            Map bl = destination$iv$iv2;
            Map.Entry entry = (Map.Entry)element$iv$iv2;
            boolean bl2 = false;
            Object k2 = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(k2, (String)"<get-key>(...)");
            entry = TuplesKt.to((Object)StringsKt.removeSuffix((String)StringsKt.removeSuffix((String)StringsKt.removePrefix((String)((String)k2), (CharSequence)"cd["), (CharSequence)"[]"), (CharSequence)"]"), entry.getValue());
            bl.put(entry.getFirst(), entry.getSecond());
        }
        pixelParameters.setCustomData(MapsKt.toMutableMap((Map)destination$iv$iv2));
        $this$associate$iv = (Iterable)queryParams;
        pixelParameters = pixelParams;
        $i$f$filter = false;
        Iterable capacity$iv22 = $this$filter$iv;
        destination$iv$iv = new ArrayList();
        $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Object element$iv$iv2;
            element$iv$iv2 = (Map.Entry)element$iv$iv;
            boolean bl = false;
            Intrinsics.checkNotNull(element$iv$iv2);
            k = (String)element$iv$iv2.getKey();
            Intrinsics.checkNotNull((Object)k);
            if (!StringsKt.startsWith$default((String)k, (String)"ud[", (boolean)false, (int)2, null)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filter$iv = (List)destination$iv$iv;
        boolean $i$f$groupBy = false;
        $this$filterTo$iv$iv = $this$groupBy$iv;
        destination$iv$iv = new LinkedHashMap();
        boolean $i$f$groupByTo = false;
        for (Object element$iv$iv : $this$groupByTo$iv$iv) {
            Object object;
            Map.Entry multiMapEntry = (Map.Entry)element$iv$iv;
            boolean bl = false;
            Object k3 = multiMapEntry.getKey();
            Intrinsics.checkNotNullExpressionValue(k3, (String)"<get-key>(...)");
            key$iv$iv = StringsKt.removeSuffix((String)StringsKt.removeSuffix((String)StringsKt.removePrefix((String)((String)k3), (CharSequence)"ud["), (CharSequence)"[]"), (CharSequence)"]");
            Object $this$getOrPut$iv$iv$iv = destination$iv$iv;
            boolean $i$f$getOrPut = false;
            value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
            if (value$iv$iv$iv == null) {
                boolean bl3 = false;
                List answer$iv$iv$iv = new ArrayList();
                $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                object = answer$iv$iv$iv;
            } else {
                object = value$iv$iv$iv;
            }
            List list$iv$iv = (List)object;
            list$iv$iv.add(element$iv$iv);
        }
        $this$groupBy$iv = destination$iv$iv;
        boolean $i$f$mapValues = false;
        $this$groupByTo$iv$iv = $this$mapValues$iv;
        destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
        boolean $i$f$mapValuesTo = false;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            void entry;
            void it$iv$iv;
            key$iv$iv = (Map.Entry)element$iv$iv$iv;
            Object object = destination$iv$iv;
            boolean bl = false;
            value$iv$iv$iv = (Map.Entry)element$iv$iv$iv;
            Object k4 = it$iv$iv.getKey();
            Object object2 = object;
            boolean bl4 = false;
            String string3 = CollectionsKt.joinToString$default((Iterable)((Iterable)entry.getValue()), (CharSequence)",", null, null, (int)0, null, (Function1)from.4.1.INSTANCE, (int)30, null);
            object2.put(k4, string3);
        }
        pixelParameters.setUserData(MapsKt.toMutableMap((Map)destination$iv$iv));
        return new BridgedClientEvent(pixelParams);
    }
}

