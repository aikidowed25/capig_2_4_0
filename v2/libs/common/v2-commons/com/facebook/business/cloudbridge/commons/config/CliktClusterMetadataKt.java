/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.BuildType
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.StartupMetadata
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.config;

import com.facebook.business.cloudbridge.infra.core.BuildType;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.StartupMetadata;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a2\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\u0006\"\u0004\b\u0000\u0010\u0007\"\u0004\b\u0001\u0010\b*\u0010\u0012\u0004\u0012\u0002H\u0007\u0012\u0006\u0012\u0004\u0018\u0001H\b0\u0006H\u0002\u001a \u0010\t\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\n\u001a\u00020\u0001H\u0002\u001a.\u0010\u000b\u001a\u00020\f*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"CLUSTER_KEY_ID_DEFAULT", "", "CLUSTER_NAME_DEFAULT", "MAIN_STACK_NAME_DEFAULT", "PROJECT_ID_DEFAULT", "filterNotNullValues", "", "K", "V", "getRequired", "key", "toClusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "startupMetadata", "Lcom/facebook/business/cloudbridge/infra/core/StartupMetadata;", "appVersion", "topDiff", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCliktClusterMetadata.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CliktClusterMetadata.kt\ncom/facebook/business/cloudbridge/commons/config/CliktClusterMetadataKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n136#2,9:121\n216#2:130\n217#2:133\n145#2:134\n1#3:131\n1#3:132\n*S KotlinDebug\n*F\n+ 1 CliktClusterMetadata.kt\ncom/facebook/business/cloudbridge/commons/config/CliktClusterMetadataKt\n*L\n89#1:121,9\n89#1:130\n89#1:133\n89#1:134\n89#1:132\n*E\n"})
public final class CliktClusterMetadataKt {
    @NotNull
    public static final String CLUSTER_NAME_DEFAULT = "UNKNOWN";
    @NotNull
    public static final String PROJECT_ID_DEFAULT = "";
    @NotNull
    public static final String MAIN_STACK_NAME_DEFAULT = "";
    @NotNull
    public static final String CLUSTER_KEY_ID_DEFAULT = "";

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

    private static final String getRequired(Map<String, String> $this$getRequired, String key) {
        String string = $this$getRequired.get(key);
        if (string == null) {
            boolean bl = false;
            String string2 = "missing required env key " + key;
            throw new IllegalArgumentException(string2.toString());
        }
        return string;
    }

    @NotNull
    public static final ClusterMetadata toClusterMetadata(@NotNull Map<String, String> $this$toClusterMetadata, @NotNull StartupMetadata startupMetadata, @NotNull String appVersion, @NotNull String topDiff) {
        Intrinsics.checkNotNullParameter($this$toClusterMetadata, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)startupMetadata, (String)"startupMetadata");
        Intrinsics.checkNotNullParameter((Object)appVersion, (String)"appVersion");
        Intrinsics.checkNotNullParameter((Object)topDiff, (String)"topDiff");
        return new ClusterMetadata(startupMetadata.getInstanceId(), startupMetadata.getClusterType(), startupMetadata.getClusterRegion(), CliktClusterMetadataKt.getRequired($this$toClusterMetadata, "INSTANCE_TYPE"), $this$toClusterMetadata.getOrDefault("PROJECT_ID", ""), startupMetadata.getClusterName(), BuildType.Companion.fromString($this$toClusterMetadata.getOrDefault("BUILD_TYPE", CLUSTER_NAME_DEFAULT)), appVersion, $this$toClusterMetadata.getOrDefault("MAIN_STACK_NAME", ""), $this$toClusterMetadata.getOrDefault("CLUSTER_KEY_ID", ""), StringsKt.substringAfterLast$default((String)startupMetadata.getInstanceId(), (String)"-", null, (int)2, null), topDiff, Boolean.parseBoolean($this$toClusterMetadata.getOrDefault("LITE_METRICS_COLLECTION", "false")), Boolean.parseBoolean($this$toClusterMetadata.getOrDefault("IS_QUEUE_CONSUMER", "false")), Boolean.parseBoolean($this$toClusterMetadata.getOrDefault("IS_QUEUE_ENABLED", "false")), Boolean.parseBoolean($this$toClusterMetadata.getOrDefault("PIXEL_AGNOSTIC_ENABLED", "false")));
    }

    public static final /* synthetic */ Map access$filterNotNullValues(Map $receiver) {
        return CliktClusterMetadataKt.filterNotNullValues($receiver);
    }
}

