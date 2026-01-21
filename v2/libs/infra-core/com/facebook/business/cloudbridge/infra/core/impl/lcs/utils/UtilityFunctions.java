/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.core.impl.lcs.utils;

import io.vertx.core.json.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u001a\u0010\b\u001a\u00020\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/lcs/utils/UtilityFunctions;", "", "()V", "convertJsonToStringMap", "", "", "jsonObject", "Lio/vertx/core/json/JsonObject;", "convertStringMapToJson", "map", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nUtilityFunctions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UtilityFunctions.kt\ncom/facebook/business/cloudbridge/infra/core/impl/lcs/utils/UtilityFunctions\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,14:1\n462#2:15\n412#2:16\n1246#3,4:17\n*S KotlinDebug\n*F\n+ 1 UtilityFunctions.kt\ncom/facebook/business/cloudbridge/infra/core/impl/lcs/utils/UtilityFunctions\n*L\n7#1:15\n7#1:16\n7#1:17,4\n*E\n"})
public final class UtilityFunctions {
    @NotNull
    public static final UtilityFunctions INSTANCE = new UtilityFunctions();

    private UtilityFunctions() {
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Map<String, String> convertJsonToStringMap(@NotNull JsonObject jsonObject) {
        void $this$mapValuesTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)jsonObject, (String)"jsonObject");
        Map map = jsonObject.getMap();
        Intrinsics.checkNotNullExpressionValue((Object)map, (String)"getMap(...)");
        Map $this$mapValues$iv = map;
        boolean $i$f$mapValues = false;
        Map map2 = $this$mapValues$iv;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
        boolean $i$f$mapValuesTo = false;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            void it;
            void it$iv$iv;
            Map.Entry entry = (Map.Entry)element$iv$iv$iv;
            Map map3 = destination$iv$iv;
            boolean bl = false;
            Map.Entry entry2 = (Map.Entry)element$iv$iv$iv;
            Object k = it$iv$iv.getKey();
            Map map4 = map3;
            boolean bl2 = false;
            String string = it.getValue().toString();
            map4.put(k, string);
        }
        return destination$iv$iv;
    }

    @NotNull
    public final JsonObject convertStringMapToJson(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, (String)"map");
        return new JsonObject(map);
    }
}

