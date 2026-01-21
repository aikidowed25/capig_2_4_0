/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.versioning;

import com.facebook.business.cloudbridge.versioning.ApiVersions;
import com.facebook.business.cloudbridge.versioning.providers.SDKApiVersionProviders;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/versioning/VersionToChangeMap;", "", "sdkApiVersionProvider", "Lcom/facebook/business/cloudbridge/versioning/providers/SDKApiVersionProviders;", "(Lcom/facebook/business/cloudbridge/versioning/providers/SDKApiVersionProviders;)V", "changeToVersionMap", "", "", "Lcom/facebook/business/cloudbridge/versioning/ApiVersions;", "getVersionForChange", "changeName", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nVersionToChangeMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VersionToChangeMap.kt\ncom/facebook/business/cloudbridge/versioning/VersionToChangeMap\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,26:1\n216#2:27\n217#2:30\n1863#3,2:28\n*S KotlinDebug\n*F\n+ 1 VersionToChangeMap.kt\ncom/facebook/business/cloudbridge/versioning/VersionToChangeMap\n*L\n13#1:27\n13#1:30\n14#1:28,2\n*E\n"})
public final class VersionToChangeMap {
    @NotNull
    private final SDKApiVersionProviders sdkApiVersionProvider;

    @Inject
    public VersionToChangeMap(@NotNull SDKApiVersionProviders sdkApiVersionProvider) {
        Intrinsics.checkNotNullParameter((Object)sdkApiVersionProvider, (String)"sdkApiVersionProvider");
        this.sdkApiVersionProvider = sdkApiVersionProvider;
    }

    private final Map<String, ApiVersions> changeToVersionMap() {
        Map reverseMap = new LinkedHashMap();
        Map<ApiVersions, Map<String, String>> $this$forEach$iv = this.sdkApiVersionProvider.getVersionToChangeMap();
        boolean $i$f$forEach = false;
        Iterator<Map.Entry<ApiVersions, Map<String, String>>> iterator = $this$forEach$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<ApiVersions, Map<String, String>> element$iv;
            Map.Entry<ApiVersions, Map<String, String>> entry = element$iv = iterator.next();
            boolean bl = false;
            ApiVersions version = entry.getKey();
            Map<String, String> changeMap = entry.getValue();
            Iterable $this$forEach$iv2 = changeMap.keySet();
            boolean $i$f$forEach2 = false;
            for (Object element$iv2 : $this$forEach$iv2) {
                String changeName = (String)element$iv2;
                boolean bl2 = false;
                reverseMap.put(changeName, version);
            }
        }
        return reverseMap;
    }

    @Nullable
    public final ApiVersions getVersionForChange(@NotNull String changeName) {
        Intrinsics.checkNotNullParameter((Object)changeName, (String)"changeName");
        Map<String, ApiVersions> reverseMap = this.changeToVersionMap();
        return reverseMap.get(changeName);
    }
}

