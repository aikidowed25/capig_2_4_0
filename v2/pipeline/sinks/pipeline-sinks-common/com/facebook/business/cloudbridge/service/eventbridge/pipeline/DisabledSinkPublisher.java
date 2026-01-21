/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function0
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.pipeline;

import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.DataSinkHandler;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.DisabledSinkPublisher;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@\u00a2\u0006\u0002\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/DisabledSinkPublisher;", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/DataSinkHandler;", "()V", "destinationType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "getDestinationType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "logger", "Lmu/KLogger;", "process", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "data", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publish", "", "events", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.sinks.pipeline-sinks-common.jar-java17"})
public final class DisabledSinkPublisher
implements DataSinkHandler {
    @NotNull
    public static final DisabledSinkPublisher INSTANCE = new DisabledSinkPublisher();
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    @NotNull
    private static final DataDestinationType destinationType = DataDestinationType.UNKNOWN;

    private DisabledSinkPublisher() {
    }

    @Override
    @NotNull
    public DataDestinationType getDestinationType() {
        return destinationType;
    }

    @Override
    @Nullable
    public Object publish(@NotNull List<ProcessableEvent> events, @NotNull Continuation<? super Unit> $completion) {
        logger.debug((Function0)new Function0<Object>(events){
            final /* synthetic */ List<ProcessableEvent> $events;
            {
                this.$events = $events;
                super(0);
            }

            public final Object invoke() {
                ProcessableEvent processableEvent = (ProcessableEvent)CollectionsKt.firstOrNull(this.$events);
                return "Publishing disabled for sinks: " + (processableEvent != null ? processableEvent.getDestinationId() : null);
            }
        });
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object process(@NotNull PipelineDataRequestVO data, @NotNull Continuation<? super List<ProcessableEvent>> $completion) {
        return CollectionsKt.emptyList();
    }

    @Override
    @Nullable
    public Object shouldPublish(@NotNull PipelineDataRequestVO data, @NotNull Continuation<? super Boolean> $completion) {
        return DataSinkHandler.DefaultImpls.shouldPublish(this, data, $completion);
    }

    @Override
    public void close() {
        DataSinkHandler.DefaultImpls.close(this);
    }

    @Override
    @Nullable
    public Object consume(@NotNull PipelineDataRequestVO data, @NotNull Continuation<? super Unit> $completion) {
        return DataSinkHandler.DefaultImpls.consume(this, data, $completion);
    }

    @Override
    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return DataSinkHandler.DefaultImpls.stop(this, $completion);
    }
}

