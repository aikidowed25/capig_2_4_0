/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.service.eventbridge.data.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\n\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\u001a0\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00030\u0001\u00a8\u0006\u0004"}, d2={"filterNotNullValues", "", "K", "V", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCloudbridgeMapFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudbridgeMapFilter.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/util/CloudbridgeMapFilterKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,5:1\n136#2,9:6\n216#2:15\n217#2:18\n145#2:19\n1#3:16\n1#3:17\n*S KotlinDebug\n*F\n+ 1 CloudbridgeMapFilter.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/util/CloudbridgeMapFilterKt\n*L\n4#1:6,9\n4#1:15\n4#1:18\n4#1:19\n4#1:17\n*E\n"})
public final class CloudbridgeMapFilterKt {
    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final <K, V> Map<K, V> filterNotNullValues(@NotNull Map<K, ? extends V> $this$filterNotNullValues) {
        void $this$mapNotNullTo$iv$iv;
        Intrinsics.checkNotNullParameter($this$filterNotNullValues, (String)"<this>");
        Map<K, ? extends V> $this$mapNotNull$iv = $this$filterNotNullValues;
        boolean $i$f$mapNotNull = false;
        Map<K, ? extends V> map = $this$mapNotNull$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv$iv$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            Pair pair;
            Map.Entry element$iv$iv$iv;
            Map.Entry element$iv$iv = element$iv$iv$iv = iterator.next();
            boolean bl = false;
            Map.Entry entry = element$iv$iv;
            boolean bl2 = false;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                Object it;
                boolean bl3 = false;
                pair = TuplesKt.to(key, it);
            } else {
                pair = null;
            }
            if (pair == null) continue;
            Pair it$iv$iv = pair;
            boolean bl4 = false;
            destination$iv$iv.add(it$iv$iv);
        }
        return MapsKt.toMap((Iterable)((List)destination$iv$iv));
    }
}

