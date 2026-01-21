/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.pipeline.api.PipelineProcessor
 *  com.facebook.business.pipeline.api.PipelineProcessor$DefaultImpls
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.pipeline.api.PipelineProcessor;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\t\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/ModifyEventTimePipelineProcessor;", "Lcom/facebook/business/pipeline/api/PipelineProcessor;", "()V", "formatEventTime", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "input", "process", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "data", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.processors.invalid-field-processor.jar-java17"})
@SourceDebugExtension(value={"SMAP\nModifyEventTimePipelineProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifyEventTimePipelineProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/ModifyEventTimePipelineProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1557#2:39\n1628#2,3:40\n*S KotlinDebug\n*F\n+ 1 ModifyEventTimePipelineProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/ModifyEventTimePipelineProcessor\n*L\n12#1:39\n12#1:40,3\n*E\n"})
public final class ModifyEventTimePipelineProcessor
implements PipelineProcessor {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long SECS_PER_DAY = 86400L;
    public static final long MILLIS_PER_SECOND = 1000L;
    public static final long ONE_WEEK_IN_SECS = 604800L;

    @Inject
    public ModifyEventTimePipelineProcessor() {
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object process(@NotNull PipelineDataRequestVO data, @NotNull Continuation<? super PipelineDataRequestVO> $completion) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = data.getEventList();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            ServerSideEvent serverSideEvent = (ServerSideEvent)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.formatEventTime((ServerSideEvent)it));
        }
        List cleanedEvents = (List)destination$iv$iv;
        return PipelineDataRequestVO.copy$default((PipelineDataRequestVO)data, null, null, null, null, null, (List)cleanedEvents, null, (long)0L, null, null, null, null, (int)4063, null);
    }

    private final ServerSideEvent formatEventTime(ServerSideEvent input) {
        boolean isValidOutdatedTimestamp;
        long currentTimeInSec = System.currentTimeMillis() / 1000L;
        Object object = input.getEventTime();
        long eventTimeInSec = object != null && (object = StringsKt.toLongOrNull((String)object)) != null ? (Long)object : 0L;
        boolean isTimeStampInFuture = eventTimeInSec > currentTimeInSec;
        boolean isFromAppOrPixel = input.getActionSource() == ActionSource.APP || input.getActionSource() == ActionSource.WEBSITE;
        boolean bl = isValidOutdatedTimestamp = eventTimeInSec <= currentTimeInSec - 604800L && isFromAppOrPixel;
        if (isTimeStampInFuture || isValidOutdatedTimestamp) {
            input.setEventTime(String.valueOf(currentTimeInSec));
        }
        return input;
    }

    @NotNull
    public String getName() {
        return PipelineProcessor.DefaultImpls.getName((PipelineProcessor)this);
    }

    @Nullable
    public Object processWithConfig(@NotNull PipelineDataRequestVO data, @NotNull String config, @NotNull Continuation<? super PipelineDataRequestVO> $completion) {
        return PipelineProcessor.DefaultImpls.processWithConfig((PipelineProcessor)this, (PipelineDataRequestVO)data, (String)config, $completion);
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PipelineProcessor.DefaultImpls.stop((PipelineProcessor)this, $completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/ModifyEventTimePipelineProcessor$Companion;", "", "()V", "MILLIS_PER_SECOND", "", "ONE_WEEK_IN_SECS", "SECS_PER_DAY", "signals.cloudbridge.v2.pipeline.processors.invalid-field-processor.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

