/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.type.TypeReference
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk;

import com.facebook.business.cloudbridge.pipeline.source.model.AppEventPipelineConfig;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.vertx.core.json.JsonObject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\tJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0005R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AHSDKUtils;", "", "()V", "AAM_CONFIGS", "", "", "getAAM_CONFIGS", "()Ljava/util/Map;", "CAPIG_INTERNAL_FIELDS", "", "getCAPIG_INTERNAL_FIELDS", "()Ljava/util/List;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "associateAAMConfig", "rules", "parseEventPipelineConfigs", "", "Lcom/facebook/business/cloudbridge/pipeline/source/model/AppEventPipelineConfig;", "pipelineConfig", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAHSDKUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AHSDKUtils.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahSdk/AHSDKUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1279#2,2:99\n1293#2,4:101\n*S KotlinDebug\n*F\n+ 1 AHSDKUtils.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahSdk/AHSDKUtils\n*L\n95#1:99,2\n95#1:101,4\n*E\n"})
public final class AHSDKUtils {
    @NotNull
    public static final AHSDKUtils INSTANCE = new AHSDKUtils();
    @NotNull
    private static final Map<String, String> AAM_CONFIGS;
    @NotNull
    private static final List<String> CAPIG_INTERNAL_FIELDS;
    @NotNull
    private static final ObjectMapper objectMapper;

    private AHSDKUtils() {
    }

    @NotNull
    public final Map<String, String> getAAM_CONFIGS() {
        return AAM_CONFIGS;
    }

    @NotNull
    public final List<String> getCAPIG_INTERNAL_FIELDS() {
        return CAPIG_INTERNAL_FIELDS;
    }

    @NotNull
    public final List<AppEventPipelineConfig> parseEventPipelineConfigs(@NotNull String pipelineConfig) {
        Intrinsics.checkNotNullParameter((Object)pipelineConfig, (String)"pipelineConfig");
        Object object = objectMapper.readValue(pipelineConfig, (TypeReference)new TypeReference<List<AppEventPipelineConfig>>(){});
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"readValue(...)");
        return (List)object;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Map<String, String> associateAAMConfig(@NotNull List<String> rules) {
        Intrinsics.checkNotNullParameter(rules, (String)"rules");
        Iterable $this$associateWith$iv = rules;
        boolean $i$f$associateWith = false;
        LinkedHashMap result$iv = new LinkedHashMap(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
        Iterable $this$associateWithTo$iv$iv = $this$associateWith$iv;
        boolean $i$f$associateWithTo = false;
        for (Object element$iv$iv : $this$associateWithTo$iv$iv) {
            void it;
            String string = (String)element$iv$iv;
            Object t = element$iv$iv;
            Map map = result$iv;
            boolean bl = false;
            String string2 = AAM_CONFIGS.get(it);
            if (string2 == null) {
                string2 = "";
            }
            String string3 = string2;
            map.put(t, string3);
        }
        return result$iv;
    }

    static {
        Object[] objectArray = new Pair[8];
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"k", (Object)"email,e-mail,em,electronicmail"), TuplesKt.to((Object)"v", (Object)"^([A-Z0-9a-z._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,})$")};
        objectArray[0] = TuplesKt.to((Object)"r1", (Object)JsonObject.mapFrom((Object)MapsKt.mapOf((Pair[])pairArray)).toString());
        pairArray = new Pair[]{TuplesKt.to((Object)"k", (Object)"phone,mobile,contact"), TuplesKt.to((Object)"v", (Object)"^([0-9]{5,15})$")};
        objectArray[1] = TuplesKt.to((Object)"r2", (Object)JsonObject.mapFrom((Object)MapsKt.mapOf((Pair[])pairArray)).toString());
        pairArray = new Pair[]{TuplesKt.to((Object)"k", (Object)"gender,gen,sex"), TuplesKt.to((Object)"v", (Object)"^(male|boy|man|gentleman|female|girl|woman|lady)$")};
        objectArray[2] = TuplesKt.to((Object)"r3", (Object)JsonObject.mapFrom((Object)MapsKt.mapOf((Pair[])pairArray)).toString());
        pairArray = new Pair[]{TuplesKt.to((Object)"k", (Object)"city"), TuplesKt.to((Object)"v", (Object)"")};
        objectArray[3] = TuplesKt.to((Object)"r4", (Object)JsonObject.mapFrom((Object)MapsKt.mapOf((Pair[])pairArray)).toString());
        pairArray = new Pair[]{TuplesKt.to((Object)"k", (Object)"state,province"), TuplesKt.to((Object)"v", (Object)"")};
        objectArray[4] = TuplesKt.to((Object)"r5", (Object)JsonObject.mapFrom((Object)MapsKt.mapOf((Pair[])pairArray)).toString());
        pairArray = new Pair[]{TuplesKt.to((Object)"k", (Object)"zip,zcode,pincode,pcode,postalcode,postcode"), TuplesKt.to((Object)"v", (Object)"^[0-9]{4,7}(?:-[0-9]{4,5})?$")};
        objectArray[5] = TuplesKt.to((Object)"r6", (Object)JsonObject.mapFrom((Object)MapsKt.mapOf((Pair[])pairArray)).toString());
        pairArray = new Pair[]{TuplesKt.to((Object)"k", (Object)"firstname,first name,fn,fname,givenname,forename"), TuplesKt.to((Object)"v", (Object)"")};
        objectArray[6] = TuplesKt.to((Object)"r7", (Object)JsonObject.mapFrom((Object)MapsKt.mapOf((Pair[])pairArray)).toString());
        pairArray = new Pair[]{TuplesKt.to((Object)"k", (Object)"lastname,last name,ln,lname,surname,sname,familyname"), TuplesKt.to((Object)"v", (Object)"")};
        objectArray[7] = TuplesKt.to((Object)"r8", (Object)JsonObject.mapFrom((Object)MapsKt.mapOf((Pair[])pairArray)).toString());
        AAM_CONFIGS = MapsKt.mapOf((Pair[])objectArray);
        objectArray = new String[]{"SelectedIndustry", "SelectedEvents"};
        CAPIG_INTERNAL_FIELDS = CollectionsKt.listOf((Object[])objectArray);
        objectMapper = new ObjectMapper();
    }
}

