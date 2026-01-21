/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.pipeline.api.PreProcessingPipelineObserver
 *  com.facebook.business.pipeline.api.PreProcessingPipelineObserver$DefaultImpls
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.pipeline.observers;

import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.pipeline.api.PreProcessingPipelineObserver;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.meta.business.cloudbridge.pipeline.observers.DiagnosticEventCode;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J,\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\u0016\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/meta/business/cloudbridge/pipeline/observers/MissingRequiredParameterObserver;", "Lcom/facebook/business/pipeline/api/PreProcessingPipelineObserver;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "(Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;)V", "incrementErrorCounter", "", "dataSourceId", "", "eventName", "errorCode", "actionSource", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ActionSource;", "observe", "data", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateEvent", "event", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "signals.cloudbridge.v2.pipeline.observers.pipeline-observer.jar-java17"})
@SourceDebugExtension(value={"SMAP\nMissingRequiredParameterObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MissingRequiredParameterObserver.kt\ncom/meta/business/cloudbridge/pipeline/observers/MissingRequiredParameterObserver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,47:1\n1863#2,2:48\n*S KotlinDebug\n*F\n+ 1 MissingRequiredParameterObserver.kt\ncom/meta/business/cloudbridge/pipeline/observers/MissingRequiredParameterObserver\n*L\n18#1:48,2\n*E\n"})
public final class MissingRequiredParameterObserver
implements PreProcessingPipelineObserver {
    @NotNull
    private final Counters counters;

    @Inject
    public MissingRequiredParameterObserver(@NotNull Counters counters) {
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        this.counters = counters;
    }

    @Nullable
    public Object observe(@NotNull PipelineDataRequestVO data, @NotNull Continuation<? super Unit> $completion) {
        String dataSourceId = data.getSourceId();
        Iterable $this$forEach$iv = data.getEventList();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            ServerSideEvent event = (ServerSideEvent)element$iv;
            boolean bl = false;
            this.validateEvent(dataSourceId, event);
        }
        return Unit.INSTANCE;
    }

    private final void validateEvent(String dataSourceId, ServerSideEvent event) {
        String eventName = event.getEventName();
        CharSequence charSequence = eventName;
        if (charSequence == null || charSequence.length() == 0) {
            String errorCode = String.valueOf(DiagnosticEventCode.MISS_EVENT_NAME.getCode());
            this.incrementErrorCounter(dataSourceId, eventName, errorCode, event.getActionSource());
        }
    }

    private final void incrementErrorCounter(String dataSourceId, String eventName, String errorCode, ActionSource actionSource) {
        String code = eventName + ";" + errorCode;
        ActionSource actionSource2 = actionSource;
        switch (actionSource2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[actionSource2.ordinal()]) {
            case 1: {
                this.counters.incPixelSourceEventError(dataSourceId, code);
                break;
            }
            case 2: {
                this.counters.incSDKSourceEventError(dataSourceId, code);
                break;
            }
            default: {
                return;
            }
        }
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PreProcessingPipelineObserver.DefaultImpls.stop((PreProcessingPipelineObserver)this, $completion);
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ActionSource.values().length];
            try {
                nArray[ActionSource.WEBSITE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ActionSource.APP.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

