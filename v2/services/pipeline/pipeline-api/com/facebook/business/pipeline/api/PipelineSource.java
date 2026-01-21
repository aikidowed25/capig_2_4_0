/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.vertx.OpenAPIRouteProvider
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.pipeline.api;

import com.facebook.business.cloudbridge.vertx.OpenAPIRouteProvider;
import com.facebook.business.pipeline.api.PipelinePiece;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000e\u0010\u0003\u001a\u00020\u0004H\u00a6@\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/pipeline/api/PipelineSource;", "Lcom/facebook/business/pipeline/api/PipelinePiece;", "Lcom/facebook/business/cloudbridge/vertx/OpenAPIRouteProvider;", "start", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.pipeline.pipeline-api.jar-java17"})
public interface PipelineSource
extends PipelinePiece,
OpenAPIRouteProvider {
    @Nullable
    public Object start(@NotNull Continuation<? super Unit> var1);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        @Nullable
        public static Object stop(@NotNull PipelineSource $this, @NotNull Continuation<? super Unit> $completion) {
            Object object = PipelinePiece.DefaultImpls.stop($this, $completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
    }
}

