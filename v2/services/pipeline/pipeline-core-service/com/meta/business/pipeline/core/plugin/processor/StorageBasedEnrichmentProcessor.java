/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.pipeline.api.PipelineProcessor
 *  com.facebook.business.pipeline.api.PipelineProcessor$DefaultImpls
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  kotlin.Metadata
 *  kotlin.NotImplementedError
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.serialization.json.Json
 *  kotlinx.serialization.json.JsonElement
 *  kotlinx.serialization.json.JsonElementKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.pipeline.core.plugin.processor;

import com.facebook.business.pipeline.api.PipelineProcessor;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b"}, d2={"Lcom/meta/business/pipeline/core/plugin/processor/StorageBasedEnrichmentProcessor;", "Lcom/facebook/business/pipeline/api/PipelineProcessor;", "()V", "process", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "data", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processWithConfig", "config", "", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
@SourceDebugExtension(value={"SMAP\nStorageBasedEnrichmentProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StorageBasedEnrichmentProcessor.kt\ncom/meta/business/pipeline/core/plugin/processor/StorageBasedEnrichmentProcessor\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,22:1\n462#2:23\n412#2:24\n1246#3,4:25\n*S KotlinDebug\n*F\n+ 1 StorageBasedEnrichmentProcessor.kt\ncom/meta/business/pipeline/core/plugin/processor/StorageBasedEnrichmentProcessor\n*L\n18#1:23\n18#1:24\n18#1:25,4\n*E\n"})
public final class StorageBasedEnrichmentProcessor
implements PipelineProcessor {
    @Nullable
    public Object process(@NotNull PipelineDataRequestVO data, @NotNull Continuation<? super PipelineDataRequestVO> $completion) {
        throw new NotImplementedError("Please call processWithConfig instead.");
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object processWithConfig(@NotNull PipelineDataRequestVO data, @NotNull String config, @NotNull Continuation<? super PipelineDataRequestVO> $completion) {
        void $this$mapValuesTo$iv$iv;
        JsonElement jsonElement = Json.Default.parseToJsonElement(config);
        Map $this$mapValues$iv = (Map)JsonElementKt.getJsonObject((JsonElement)jsonElement);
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
            String string = ((JsonElement)it.getValue()).toString();
            map4.put(k, string);
        }
        return data;
    }

    @NotNull
    public String getName() {
        return PipelineProcessor.DefaultImpls.getName((PipelineProcessor)this);
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PipelineProcessor.DefaultImpls.stop((PipelineProcessor)this, $completion);
    }
}

