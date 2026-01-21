/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.Future
 *  io.vertx.core.Handler
 *  io.vertx.core.Vertx
 *  io.vertx.core.http.HttpServerOptions
 *  io.vertx.ext.web.Router
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  io.vertx.kotlin.coroutines.CoroutineVerticle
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
package com.facebook.business.cloudbridge.producer.main;

import com.facebook.business.cloudbridge.producer.main.ProducerMainVerticle;
import com.facebook.business.cloudbridge.producer.main.ProducerOpenAPIRouteBuilder;
import com.facebook.business.cloudbridge.producer.main.ProducerPublicRoutes;
import io.vertx.core.Future;
import io.vertx.core.Handler;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpServerOptions;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import io.vertx.kotlin.coroutines.CoroutineVerticle;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0082@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\nH\u0094@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/producer/main/ProducerMainVerticle;", "Lio/vertx/kotlin/coroutines/CoroutineVerticle;", "producerPublicRoutes", "Lcom/facebook/business/cloudbridge/producer/main/ProducerPublicRoutes;", "routeBuilder", "Lcom/facebook/business/cloudbridge/producer/main/ProducerOpenAPIRouteBuilder;", "(Lcom/facebook/business/cloudbridge/producer/main/ProducerPublicRoutes;Lcom/facebook/business/cloudbridge/producer/main/ProducerOpenAPIRouteBuilder;)V", "createServerOptions", "Lio/vertx/core/http/HttpServerOptions;", "setupHttpServer", "", "router", "Lio/vertx/ext/web/Router;", "(Lio/vertx/ext/web/Router;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-producer.producer-app.jar-java17"})
public final class ProducerMainVerticle
extends CoroutineVerticle {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ProducerPublicRoutes producerPublicRoutes;
    @NotNull
    private final ProducerOpenAPIRouteBuilder routeBuilder;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    private static final int MAX_HEADER_SIZE = 16384;
    @NotNull
    private static final String HOST_DEFAULT = "0.0.0.0";
    private static final int PORT_DEFAULT = 8080;

    @Inject
    public ProducerMainVerticle(@NotNull ProducerPublicRoutes producerPublicRoutes, @NotNull ProducerOpenAPIRouteBuilder routeBuilder) {
        Intrinsics.checkNotNullParameter((Object)producerPublicRoutes, (String)"producerPublicRoutes");
        Intrinsics.checkNotNullParameter((Object)routeBuilder, (String)"routeBuilder");
        this.producerPublicRoutes = producerPublicRoutes;
        this.routeBuilder = routeBuilder;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object start(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof start.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ProducerMainVerticle this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.start((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                router = Router.router((Vertx)this.getVertx());
                $continuation.L$0 = this;
                $continuation.L$1 = router;
                $continuation.label = 1;
                v0 = this.routeBuilder.buildRouter("producer-openapi.yaml", (Continuation<? super RouterBuilder>)$continuation);
                ** if (v0 != var6_4) goto lbl21
lbl20:
                // 1 sources

                return var6_4;
lbl21:
                // 1 sources

                ** GOTO lbl29
            }
            case 1: {
                router = (Router)$continuation.L$1;
                this = (ProducerMainVerticle)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                producerRouterBuilder = (RouterBuilder)v0;
                this.producerPublicRoutes.addProducerOpenApiRoutes(producerRouterBuilder);
                router.route().subRouter(producerRouterBuilder.createRouter());
                Intrinsics.checkNotNull((Object)router);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.setupHttpServer(router, (Continuation<? super Unit>)$continuation);
                ** if (v1 != var6_4) goto lbl40
lbl39:
                // 1 sources

                return var6_4;
lbl40:
                // 1 sources

                ** GOTO lbl50
            }
            case 2: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
                }
                catch (Exception e) {
                    ProducerMainVerticle.logger.error((Throwable)e, (Function0)start.2.INSTANCE);
                    throw e;
                }
lbl50:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object setupHttpServer(Router var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof setupHttpServer.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ ProducerMainVerticle this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ProducerMainVerticle.access$setupHttpServer(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                serverOptions = this.createServerOptions();
                var4_7 = this.getVertx().createHttpServer(serverOptions).requestHandler((Handler)router).listen();
                Intrinsics.checkNotNullExpressionValue((Object)var4_7, (String)"listen(...)");
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var4_7, (Continuation)$continuation);
                ** if (v0 != var7_5) goto lbl21
lbl20:
                // 1 sources

                return var7_5;
lbl21:
                // 1 sources

                ** GOTO lbl27
            }
            case 1: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl27:
                    // 2 sources

                    ProducerMainVerticle.logger.info((Function0)setupHttpServer.2.INSTANCE);
                }
                catch (Exception e) {
                    ProducerMainVerticle.logger.error((Throwable)e, (Function0)setupHttpServer.3.INSTANCE);
                    throw e;
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final HttpServerOptions createServerOptions() {
        HttpServerOptions httpServerOptions;
        HttpServerOptions $this$createServerOptions_u24lambda_u240 = httpServerOptions = new HttpServerOptions();
        boolean bl = false;
        $this$createServerOptions_u24lambda_u240.setHost(HOST_DEFAULT);
        $this$createServerOptions_u24lambda_u240.setPort(8080);
        $this$createServerOptions_u24lambda_u240.setMaxHeaderSize(16384);
        $this$createServerOptions_u24lambda_u240.setCompressionSupported(true);
        $this$createServerOptions_u24lambda_u240.setDecompressionSupported(true);
        return httpServerOptions;
    }

    public static final /* synthetic */ Object access$setupHttpServer(ProducerMainVerticle $this, Router router, Continuation $completion) {
        return $this.setupHttpServer(router, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/producer/main/ProducerMainVerticle$Companion;", "", "()V", "HOST_DEFAULT", "", "MAX_HEADER_SIZE", "", "PORT_DEFAULT", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-producer.producer-app.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

