/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.pipeline.api.PipelineProcessor
 *  com.facebook.business.pipeline.api.PipelineProcessor$DefaultImpls
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  kotlin.Metadata
 *  kotlin.NotImplementedError
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.pipeline.core.plugin.processor;

import com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.pipeline.api.PipelineProcessor;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.meta.business.pipeline.core.util.Web2AppEnrichmentUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b"}, d2={"Lcom/meta/business/pipeline/core/plugin/processor/StorageBasedExtractionProcessor;", "Lcom/facebook/business/pipeline/api/PipelineProcessor;", "()V", "process", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "data", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processWithConfig", "config", "", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
@SourceDebugExtension(value={"SMAP\nStorageBasedExtractionProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StorageBasedExtractionProcessor.kt\ncom/meta/business/pipeline/core/plugin/processor/StorageBasedExtractionProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,26:1\n774#2:27\n865#2,2:28\n1863#2,2:30\n*S KotlinDebug\n*F\n+ 1 StorageBasedExtractionProcessor.kt\ncom/meta/business/pipeline/core/plugin/processor/StorageBasedExtractionProcessor\n*L\n20#1:27\n20#1:28,2\n21#1:30,2\n*E\n"})
public final class StorageBasedExtractionProcessor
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
        void $this$forEach$iv;
        void $this$filterTo$iv$iv;
        Iterable $this$filter$iv;
        Iterable iterable = data.getEventList();
        boolean $i$f$filter = false;
        Iterator iterator = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            ServerSideEvent it = (ServerSideEvent)element$iv$iv;
            boolean bl = false;
            if (!(it.getActionSource() == ActionSource.WEBSITE)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filter$iv = (List)destination$iv$iv;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            ServerSideEvent e = (ServerSideEvent)element$iv;
            boolean bl = false;
            Web2AppEnrichmentUtils.Companion.extractEnrichmentData(e);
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

