/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.databag;

import com.facebook.business.cloudbridge.dataplane.databag.DataBag;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0003\"\u00020\u0001\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005"}, d2={"mergeDataBags", "Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;", "bags", "", "([Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;)Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;", "signals.cloudbridge.v2.libs.databag.model.jar-java17"})
@SourceDebugExtension(value={"SMAP\nmergeDataBags.kt\nKotlin\n*S Kotlin\n*F\n+ 1 mergeDataBags.kt\ncom/facebook/business/cloudbridge/dataplane/databag/MergeDataBagsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,8:1\n10009#2:9\n10431#2,5:10\n13346#2,2:18\n37#3,2:15\n1#4:17\n*S KotlinDebug\n*F\n+ 1 mergeDataBags.kt\ncom/facebook/business/cloudbridge/dataplane/databag/MergeDataBagsKt\n*L\n5#1:9\n5#1:10,5\n6#1:18,2\n5#1:15,2\n*E\n"})
public final class MergeDataBagsKt {
    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final DataBag mergeDataBags(DataBag ... bags) {
        int n;
        void $this$flatMapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)bags, (String)"bags");
        DataBag[] $this$flatMap$iv = bags;
        boolean $i$f$flatMap = false;
        DataBag[] dataBagArray = $this$flatMap$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$flatMapTo = false;
        int n2 = ((void)$this$flatMapTo$iv$iv).length;
        for (n = 0; n < n2; ++n) {
            void element$iv$iv;
            void bag = element$iv$iv = $this$flatMapTo$iv$iv[n];
            boolean bl = false;
            Iterable list$iv$iv = bag.getRawEntries();
            CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
        }
        Object $this$toTypedArray$iv = (List)destination$iv$iv;
        boolean $i$f$toTypedArray = false;
        Object thisCollection$iv = $this$toTypedArray$iv;
        Object object = thisCollection$iv.toArray(new Pair[0]);
        Map map = MapsKt.mutableMapOf((Pair[])Arrays.copyOf(object, ((Pair[])object).length));
        $this$toTypedArray$iv = object = (Map)new LinkedHashMap();
        Map map2 = map;
        boolean bl = false;
        DataBag[] $this$forEach$iv = bags;
        boolean $i$f$forEach = false;
        n = $this$forEach$iv.length;
        for (int i = 0; i < n; ++i) {
            void $this$mergeDataBags_u24lambda_u242;
            DataBag element$iv;
            DataBag bag = element$iv = $this$forEach$iv[i];
            boolean bl2 = false;
            $this$mergeDataBags_u24lambda_u242.putAll(bag.getContext());
        }
        Object object2 = object;
        Map map3 = map2;
        return new DataBag(map3, (Map<String, Object>)object2);
    }
}

