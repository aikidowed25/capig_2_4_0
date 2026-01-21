/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher
 *  io.netty.handler.codec.http.HttpHeaderNames
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.http.HttpHeaders
 *  io.vertx.core.http.HttpServerResponse
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.routes;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkProfilingHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.ESTUtils;
import com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.http.HttpHeaders;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0094@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkProfilingHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "telemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/pixel/PixelSdkProflingTelemetryPublisher;", "(Lcom/facebook/business/cloudbridge/telemetry/pixel/PixelSdkProflingTelemetryPublisher;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
public final class BrowserSdkProfilingHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final PixelSdkProflingTelemetryPublisher telemetryPublisher;
    @NotNull
    public static final String SYSTEM = "BROWSER-SDK-PROFILE-EVENT";

    @Inject
    public BrowserSdkProfilingHandler(@NotNull PixelSdkProflingTelemetryPublisher telemetryPublisher) {
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        this.telemetryPublisher = telemetryPublisher;
    }

    /*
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
                /* synthetic */ Object result;
                final /* synthetic */ BrowserSdkProfilingHandler this$0;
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
                response = ctx.response();
                body = ESTUtils.Companion.safeGetJsonObject((RoutingContext)ctx);
                if (body == null) ** GOTO lbl29
                $continuation.L$0 = response;
                $continuation.label = 1;
                v0 = this.telemetryPublisher.log(body, "BROWSER-SDK-PROFILE-EVENT", (Continuation)$continuation);
                ** if (v0 != var7_5) goto lbl22
lbl21:
                // 1 sources

                return var7_5;
lbl22:
                // 1 sources

                ** GOTO lbl29
            }
            case 1: {
                response = (HttpServerResponse)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl29:
                    // 3 sources

                    response.setStatusCode(HttpResponseStatus.OK.code());
                    response.putHeader(HttpHeaders.CONTENT_TYPE, (CharSequence)"application/json");
                    response.putHeader((CharSequence)HttpHeaderNames.PRAGMA, (CharSequence)"public");
                    response.end();
                }
                catch (Exception var4_8) {
                    response.setStatusCode(HttpResponseStatus.BAD_REQUEST.code());
                    response.end();
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkProfilingHandler$Companion;", "", "()V", "SYSTEM", "", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

