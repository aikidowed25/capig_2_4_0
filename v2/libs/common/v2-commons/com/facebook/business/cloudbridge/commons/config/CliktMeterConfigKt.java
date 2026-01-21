/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  com.facebook.business.cloudbridge.infra.core.StartupMetadata
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.apache.commons.lang3.RandomStringUtils
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.commons.config;

import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.core.MeterConfig;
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
import org.apache.commons.lang3.RandomStringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a2\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005*\u0010\u0012\u0004\u0012\u0002H\u0004\u0012\u0006\u0012\u0004\u0018\u0001H\u00050\u0003H\u0002\u001a(\u0010\u0006\u001a\u00020\u0007*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"PROM_PORT_DEFAULT", "", "filterNotNullValues", "", "K", "V", "toMeterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/MeterConfig;", "startupMetadata", "Lcom/facebook/business/cloudbridge/infra/core/StartupMetadata;", "serviceName", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCliktMeterConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CliktMeterConfig.kt\ncom/facebook/business/cloudbridge/commons/config/CliktMeterConfigKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n136#2,9:97\n216#2:106\n217#2:109\n145#2:110\n1#3:107\n1#3:108\n*S KotlinDebug\n*F\n+ 1 CliktMeterConfig.kt\ncom/facebook/business/cloudbridge/commons/config/CliktMeterConfigKt\n*L\n68#1:97,9\n68#1:106\n68#1:109\n68#1:110\n68#1:108\n*E\n"})
public final class CliktMeterConfigKt {
    @NotNull
    public static final String PROM_PORT_DEFAULT = "9090";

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
    public static final MeterConfig toMeterMetadata(@NotNull Map<String, String> $this$toMeterMetadata, @NotNull StartupMetadata startupMetadata, @Nullable String serviceName) {
        Intrinsics.checkNotNullParameter($this$toMeterMetadata, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)startupMetadata, (String)"startupMetadata");
        String string = $this$toMeterMetadata.get("PROM_HOST");
        int n = Integer.parseInt($this$toMeterMetadata.getOrDefault("PROM_PORT", PROM_PORT_DEFAULT));
        boolean bl = ((CharSequence)$this$toMeterMetadata.getOrDefault("PROM_HOST", "")).length() > 0 || startupMetadata.getClusterType() == ClusterType.GCP_GKE;
        String string2 = "metrics_table_" + startupMetadata.getInstanceId();
        String string3 = "metrics_db_" + startupMetadata.getInstanceId();
        String string4 = $this$toMeterMetadata.getOrDefault("TIMESTREAM_REGION", startupMetadata.getClusterRegion());
        boolean bl2 = Boolean.parseBoolean($this$toMeterMetadata.getOrDefault("TIMESTREAM_ENABLED", "false"));
        boolean bl3 = Boolean.parseBoolean($this$toMeterMetadata.getOrDefault("AMP_ENABLED", "false")) || startupMetadata.getClusterType() == ClusterType.AWS_APPRUNNER;
        String string5 = $this$toMeterMetadata.getOrDefault("AMP_QUERY_ENDPOINT", "");
        String string6 = $this$toMeterMetadata.getOrDefault("OTLP_METRICS_BUCKET_NAME", "");
        String string7 = $this$toMeterMetadata.getOrDefault("METRICS_INGRESTER_LAMBDA_ARN", "");
        String string8 = startupMetadata.getClusterType() == ClusterType.AWS_APPRUNNER ? (serviceName == null ? RandomStringUtils.secureStrong().nextAlphanumeric(8) : serviceName + "-" + RandomStringUtils.secureStrong().nextAlphanumeric(8)) : "";
        return new MeterConfig(string, n, bl, string2, string3, string4, bl2, bl3, string5, string7, string6, string8);
    }

    public static final /* synthetic */ Map access$filterNotNullValues(Map $receiver) {
        return CliktMeterConfigKt.filterNotNullValues($receiver);
    }
}

