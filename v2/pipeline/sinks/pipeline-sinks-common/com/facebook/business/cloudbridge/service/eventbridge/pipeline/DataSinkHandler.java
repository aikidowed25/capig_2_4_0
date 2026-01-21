/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.pipeline.api.PipelineSink
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.pipeline;

import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.DataSinkHandler;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher;
import com.facebook.business.pipeline.api.PipelineSink;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\u000f\u001a\u00020\u0005H\u0096@\u00a2\u0006\u0002\u0010\u0010\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/DataSinkHandler;", "Ljava/lang/AutoCloseable;", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventsPublisher;", "Lcom/facebook/business/pipeline/api/PipelineSink;", "close", "", "consume", "data", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "process", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "shouldPublish", "", "stop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.sinks.pipeline-sinks-common.jar-java17"})
public interface DataSinkHandler
extends AutoCloseable,
EventsPublisher,
PipelineSink {
    @Nullable
    public Object process(@NotNull PipelineDataRequestVO var1, @NotNull Continuation<? super List<ProcessableEvent>> var2);

    @Nullable
    public Object shouldPublish(@NotNull PipelineDataRequestVO var1, @NotNull Continuation<? super Boolean> var2);

    @Override
    public void close();

    @Nullable
    public Object consume(@NotNull PipelineDataRequestVO var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> var1);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        @Nullable
        public static Object shouldPublish(@NotNull DataSinkHandler $this, @NotNull PipelineDataRequestVO data, @NotNull Continuation<? super Boolean> $completion) {
            return Boxing.boxBoolean((boolean)true);
        }

        public static void close(@NotNull DataSinkHandler $this) {
        }

        /*
         * Unable to fully structure code
         */
        @Nullable
        public static Object consume(@NotNull DataSinkHandler var0, @NotNull PipelineDataRequestVO var1_1, @NotNull Continuation<? super Unit> $completion) {
            if (!($completion instanceof consume.1)) ** GOTO lbl-1000
            var5_3 = $completion;
            if ((var5_3.label & -2147483648) != 0) {
                var5_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl($completion){
                    Object L$0;
                    Object L$1;
                    /* synthetic */ Object result;
                    int label;

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return DefaultImpls.consume(null, null, (Continuation<? super Unit>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = $this;
                    $continuation.L$1 = data;
                    $continuation.label = 1;
                    v0 = $this.shouldPublish(data, (Continuation<? super Boolean>)$continuation);
                    if (v0 == var6_5) {
                        return var6_5;
                    }
                    ** GOTO lbl24
                }
                case 1: {
                    data = (PipelineDataRequestVO)$continuation.L$1;
                    $this = (DataSinkHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl24:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) break;
                    $continuation.L$0 = $this;
                    $continuation.L$1 = null;
                    $continuation.label = 2;
                    v1 = $this.process(data, (Continuation<? super List<ProcessableEvent>>)$continuation);
                    if (v1 == var6_5) {
                        return var6_5;
                    }
                    ** GOTO lbl36
                }
                case 2: {
                    $this = (DataSinkHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl36:
                    // 2 sources

                    processed = (List)v1;
                    $continuation.L$0 = null;
                    $continuation.label = 3;
                    v2 = $this.publish(processed, (Continuation<? super Unit>)$continuation);
                    if (v2 == var6_5) {
                        return var6_5;
                    }
                    ** GOTO lbl46
                }
                case 3: {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl46:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Nullable
        public static Object stop(@NotNull DataSinkHandler $this, @NotNull Continuation<? super Unit> $completion) {
            $this.close();
            return Unit.INSTANCE;
        }
    }
}

