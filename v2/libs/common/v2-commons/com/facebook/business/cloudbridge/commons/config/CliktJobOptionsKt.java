/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.JobMetadata
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.config;

import com.facebook.business.cloudbridge.infra.core.JobMetadata;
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

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a2\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00030\u0001H\u0002\u001a\u0016\u0010\u0004\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0001\u00a8\u0006\u0007"}, d2={"filterNotNullValues", "", "K", "V", "toJobMetadata", "Lcom/facebook/business/cloudbridge/infra/core/JobMetadata;", "", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCliktJobOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CliktJobOptions.kt\ncom/facebook/business/cloudbridge/commons/config/CliktJobOptionsKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n136#2,9:64\n216#2:73\n217#2:76\n145#2:77\n1#3:74\n1#3:75\n*S KotlinDebug\n*F\n+ 1 CliktJobOptions.kt\ncom/facebook/business/cloudbridge/commons/config/CliktJobOptionsKt\n*L\n55#1:64,9\n55#1:73\n55#1:76\n55#1:77\n55#1:75\n*E\n"})
public final class CliktJobOptionsKt {
    /*
     * WARNING - void declaration
     */
    private static final <K, V> Map<K, V> filterNotNullValues(Map<K, ? extends V> $this$filterNotNullValues) {
        void $this$mapNotNullTo$iv$iv;
        Map<K, ? extends V> $this$mapNotNull$iv = $this$filterNotNullValues;
        boolean $i$f$mapNotNull = false;
        Map<K, ? extends V> map2 = $this$mapNotNull$iv;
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

    @NotNull
    public static final JobMetadata toJobMetadata(@NotNull Map<String, String> $this$toJobMetadata) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter($this$toJobMetadata, (String)"<this>");
        String string3 = $this$toJobMetadata.get("ECS_CLUSTER_ARN");
        if (string3 == null) {
            string3 = "UNINITIALIZED";
        }
        if ((string2 = $this$toJobMetadata.get("SECURITY_GROUP_ID")) == null) {
            string2 = "UNINITIALIZED";
        }
        if ((string = $this$toJobMetadata.get("SUBNET_ID")) == null) {
            string = "UNINITIALIZED";
        }
        return new JobMetadata(string3, string2, string);
    }

    public static final /* synthetic */ Map access$filterNotNullValues(Map $receiver) {
        return CliktJobOptionsKt.filterNotNullValues($receiver);
    }
}

