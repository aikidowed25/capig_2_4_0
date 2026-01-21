/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.pipeline.api;

import com.facebook.business.pipeline.api.PipelinePiece;
import com.facebook.business.pipeline.api.PipelineProcessor;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00e6\u0080\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0003H\u0096@\u00a2\u0006\u0002\u0010\fR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\r"}, d2={"Lcom/facebook/business/pipeline/api/PipelineProcessor;", "Lcom/facebook/business/pipeline/api/PipelinePiece;", "name", "", "getName", "()Ljava/lang/String;", "process", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "data", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processWithConfig", "config", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.pipeline.pipeline-api.jar-java17"})
public interface PipelineProcessor
extends PipelinePiece {
    @NotNull
    public String getName();

    @Nullable
    public Object process(@NotNull PipelineDataRequestVO var1, @NotNull Continuation<? super PipelineDataRequestVO> var2);

    @Nullable
    public Object processWithConfig(@NotNull PipelineDataRequestVO var1, @NotNull String var2, @NotNull Continuation<? super PipelineDataRequestVO> var3);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    @SourceDebugExtension(value={"SMAP\nPipelineProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineProcessor.kt\ncom/facebook/business/pipeline/api/PipelineProcessor$DefaultImpls\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
    public static final class DefaultImpls {
        @NotNull
        public static String getName(@NotNull PipelineProcessor $this) {
            return "P-" + $this.getClass().getSimpleName();
        }

        /*
         * Unable to fully structure code
         */
        @Nullable
        public static Object processWithConfig(@NotNull PipelineProcessor var0, @NotNull PipelineDataRequestVO var1_1, @NotNull String var2_2, @NotNull Continuation<? super PipelineDataRequestVO> $completion) {
            if (!($completion instanceof processWithConfig.1)) ** GOTO lbl-1000
            var8_4 = $completion;
            if ((var8_4.label & -2147483648) != 0) {
                var8_4.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl($completion){
                    Object L$0;
                    /* synthetic */ Object result;
                    int label;

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return DefaultImpls.processWithConfig(null, null, null, (Continuation<? super PipelineDataRequestVO>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    var4_7 = $this;
                    $this$processWithConfig_u24lambda_u240 = var4_7;
                    $i$a$-runCatching-PipelineProcessor$processWithConfig$2 = false;
                    $continuation.L$0 = data;
                    $continuation.label = 1;
                    v0 = $this$processWithConfig_u24lambda_u240.process(data, (Continuation<? super PipelineDataRequestVO>)$continuation);
                    ** if (v0 != var9_6) goto lbl23
lbl22:
                    // 1 sources

                    return var9_6;
lbl23:
                    // 1 sources

                    ** GOTO lbl31
                }
                case 1: {
                    $i$a$-runCatching-PipelineProcessor$processWithConfig$2 = false;
                    data = (PipelineDataRequestVO)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl31:
                        // 2 sources

                        var5_8 = Result.constructor-impl((Object)((PipelineDataRequestVO)v0));
                    }
                    catch (Throwable $i$a$-runCatching-PipelineProcessor$processWithConfig$2) {
                        var5_8 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-PipelineProcessor$processWithConfig$2));
                    }
                    var4_7 = var5_8;
                    if (Result.exceptionOrNull-impl((Object)var4_7) == null) {
                        v1 = var4_7;
                    } else {
                        $i$a$-getOrElse-PipelineProcessor$processWithConfig$3 = false;
                        v1 = var1_1;
                    }
                    return v1;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Nullable
        public static Object stop(@NotNull PipelineProcessor $this, @NotNull Continuation<? super Unit> $completion) {
            Object object = PipelinePiece.DefaultImpls.stop($this, $completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
    }
}

