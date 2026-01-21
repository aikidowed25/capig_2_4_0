/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.pipeline.api;

import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.pipeline.api.PipelinePiece;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00e6\u0080\u0001\u0018\u00002\u00020\u0001J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\nR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/pipeline/api/PipelineSinkProcessor;", "Lcom/facebook/business/pipeline/api/PipelinePiece;", "name", "", "getName", "()Ljava/lang/String;", "process", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "event", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.pipeline.pipeline-api.jar-java17"})
public interface PipelineSinkProcessor
extends PipelinePiece {
    @NotNull
    public String getName();

    @Nullable
    public Object process(@NotNull ProcessableEvent var1, @NotNull Continuation<? super List<ProcessableEvent>> var2);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        @NotNull
        public static String getName(@NotNull PipelineSinkProcessor $this) {
            return "P-" + $this.getClass().getSimpleName();
        }

        @Nullable
        public static Object stop(@NotNull PipelineSinkProcessor $this, @NotNull Continuation<? super Unit> $completion) {
            Object object = PipelinePiece.DefaultImpls.stop($this, $completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
    }
}

