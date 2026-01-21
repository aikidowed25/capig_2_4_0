/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.dataplane.CrashMinidumpHandler;
import com.facebook.business.cloudbridge.versioning.AhSdkApiVersioningHelper;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/CrashMinidumpHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "versioningHelper", "Lcom/facebook/business/cloudbridge/versioning/AhSdkApiVersioningHelper;", "(Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/versioning/AhSdkApiVersioningHelper;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
public final class CrashMinidumpHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final AhSdkApiVersioningHelper versioningHelper;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CrashMinidumpHandler(@NotNull WebClient webClient, @NotNull AhSdkApiVersioningHelper versioningHelper) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)versioningHelper, (String)"versioningHelper");
        this.webClient = webClient;
        this.versioningHelper = versioningHelper;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CrashMinidumpHandler this$0;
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
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                userAgent = ctx.request().getHeader("User-Agent");
                if (ctx.response().ended()) {
                    return Unit.INSTANCE;
                }
                ctx.response().putHeader("Content-Type", "application/json");
                url = "https://graph.facebook.com/v21.0/ahsdk_crashlogs?access_token=533664028219413|d8ab15d291ab172ae52b2f3519c74703";
                body = ctx.body().asJsonObject();
                var7_10 = this.webClient.postAbs(url).sendJsonObject(body);
                Intrinsics.checkNotNullExpressionValue((Object)var7_10, (String)"sendJsonObject(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userAgent;
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var7_10, (Continuation)$continuation);
                ** if (v0 != var10_5) goto lbl30
lbl29:
                // 1 sources

                return var10_5;
lbl30:
                // 1 sources

                ** GOTO lbl39
            }
            case 1: {
                userAgent = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (CrashMinidumpHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl39:
                    // 2 sources

                    postResponse = (HttpResponse)v0;
                    CrashMinidumpHandler.logger.debug((Function0)new Function0<Object>((HttpResponse<Buffer>)postResponse){
                        final /* synthetic */ HttpResponse<Buffer> $postResponse;
                        {
                            this.$postResponse = $postResponse;
                            super(0);
                        }

                        public final Object invoke() {
                            return "App minidump sent, response code: " + this.$postResponse.statusCode();
                        }
                    });
                    Intrinsics.checkNotNull((Object)userAgent);
                    jsonResponse = this.versioningHelper.buildVersionResponseForAhSdkOrDefault(ctx, userAgent, true);
                    ctx.response().setStatusCode(HttpResponseStatus.OK.code()).end(jsonResponse);
                }
                catch (Exception e) {
                    CrashMinidumpHandler.logger.error("App minidump sending error:", (Throwable)e);
                    Intrinsics.checkNotNull((Object)userAgent);
                    jsonResponse = this.versioningHelper.buildVersionResponseForAhSdkOrDefault(ctx, userAgent, false);
                    ctx.response().setStatusCode(HttpResponseStatus.INTERNAL_SERVER_ERROR.code()).end(jsonResponse);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/CrashMinidumpHandler$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

