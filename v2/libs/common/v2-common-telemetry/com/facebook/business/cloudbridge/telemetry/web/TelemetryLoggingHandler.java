/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.telemetry.web;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.telemetry.web.LoggerProcessor;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryLoggingHandler;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0094@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryLoggingHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "loggerProcessor", "Lcom/facebook/business/cloudbridge/telemetry/web/LoggerProcessor;", "(Lcom/facebook/business/cloudbridge/telemetry/web/LoggerProcessor;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
public final class TelemetryLoggingHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    private final LoggerProcessor loggerProcessor;

    @Inject
    public TelemetryLoggingHandler(@NotNull LoggerProcessor loggerProcessor) {
        Intrinsics.checkNotNullParameter((Object)loggerProcessor, (String)"loggerProcessor");
        this.loggerProcessor = loggerProcessor;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ TelemetryLoggingHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.handleCoro(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                responseStatus = "Failed";
                var4_7 = ctx.body().asJsonArray();
                Intrinsics.checkNotNullExpressionValue((Object)var4_7, (String)"asJsonArray(...)");
                $continuation.L$0 = ctx;
                $continuation.L$1 = responseStatus;
                $continuation.label = 1;
                v0 = this.loggerProcessor.publish(var4_7, (Continuation<? super String>)$continuation);
                ** if (v0 != var7_5) goto lbl23
lbl22:
                // 1 sources

                return var7_5;
lbl23:
                // 1 sources

                ** GOTO lbl31
            }
            case 1: {
                responseStatus = (String)$continuation.L$1;
                ctx = (RoutingContext)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl31:
                    // 2 sources

                    responseStatus = (String)v0;
                }
                catch (Throwable var4_8) {
                    throw var4_8;
                }
                finally {
                    ctx.response().end(responseStatus);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

