/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.kover.CoverageIgnore
 *  com.facebook.business.cloudbridge.dataplane.CookieMiddlewareHandler
 *  com.facebook.business.cloudbridge.dataplane.CorsInvalidOriginFailureHandler
 *  com.facebook.business.cloudbridge.dataplane.RateLimitHandler
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  io.vertx.core.Future
 *  io.vertx.core.Handler
 *  io.vertx.ext.healthchecks.CheckResult
 *  io.vertx.ext.healthchecks.HealthChecks
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  io.vertx.micrometer.PrometheusScrapingHandler
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.producer.main;

import com.facebook.business.cloudbridge.commons.kover.CoverageIgnore;
import com.facebook.business.cloudbridge.dataplane.CookieMiddlewareHandler;
import com.facebook.business.cloudbridge.dataplane.CorsInvalidOriginFailureHandler;
import com.facebook.business.cloudbridge.dataplane.RateLimitHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.producer.ProducerHealthChecks;
import com.facebook.business.cloudbridge.producer.main.ProducerRouteHandler;
import io.vertx.core.Future;
import io.vertx.core.Handler;
import io.vertx.ext.healthchecks.CheckResult;
import io.vertx.ext.healthchecks.HealthChecks;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import io.vertx.micrometer.PrometheusScrapingHandler;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@CoverageIgnore(reason="This class add routes to router. We write integration tests for these APIs")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/producer/main/ProducerPublicRoutes;", "", "cookieMiddlewareHandler", "Lcom/facebook/business/cloudbridge/dataplane/CookieMiddlewareHandler;", "handler", "Lcom/facebook/business/cloudbridge/producer/main/ProducerRouteHandler;", "corsFailureHandler", "Lcom/facebook/business/cloudbridge/dataplane/CorsInvalidOriginFailureHandler;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "rateLimitHandler", "Lcom/facebook/business/cloudbridge/dataplane/RateLimitHandler;", "producerHealthChecks", "Lcom/facebook/business/cloudbridge/producer/ProducerHealthChecks;", "(Lcom/facebook/business/cloudbridge/dataplane/CookieMiddlewareHandler;Lcom/facebook/business/cloudbridge/producer/main/ProducerRouteHandler;Lcom/facebook/business/cloudbridge/dataplane/CorsInvalidOriginFailureHandler;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/dataplane/RateLimitHandler;Lcom/facebook/business/cloudbridge/producer/ProducerHealthChecks;)V", "addProducerOpenApiRoutes", "", "routerBuilder", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-producer.producer-app.jar-java17"})
public final class ProducerPublicRoutes {
    @NotNull
    private final CookieMiddlewareHandler cookieMiddlewareHandler;
    @NotNull
    private final ProducerRouteHandler handler;
    @NotNull
    private final CorsInvalidOriginFailureHandler corsFailureHandler;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final RateLimitHandler rateLimitHandler;
    @NotNull
    private final ProducerHealthChecks producerHealthChecks;

    @Inject
    public ProducerPublicRoutes(@NotNull CookieMiddlewareHandler cookieMiddlewareHandler, @NotNull ProducerRouteHandler handler, @NotNull CorsInvalidOriginFailureHandler corsFailureHandler, @NotNull ClusterMetadata clusterMetadata, @NotNull RateLimitHandler rateLimitHandler, @NotNull ProducerHealthChecks producerHealthChecks) {
        Intrinsics.checkNotNullParameter((Object)cookieMiddlewareHandler, (String)"cookieMiddlewareHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)handler), (String)"handler");
        Intrinsics.checkNotNullParameter((Object)corsFailureHandler, (String)"corsFailureHandler");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)rateLimitHandler, (String)"rateLimitHandler");
        Intrinsics.checkNotNullParameter((Object)producerHealthChecks, (String)"producerHealthChecks");
        this.cookieMiddlewareHandler = cookieMiddlewareHandler;
        this.handler = handler;
        this.corsFailureHandler = corsFailureHandler;
        this.clusterMetadata = clusterMetadata;
        this.rateLimitHandler = rateLimitHandler;
        this.producerHealthChecks = producerHealthChecks;
    }

    public final void addProducerOpenApiRoutes(@NotNull RouterBuilder routerBuilder) {
        Intrinsics.checkNotNullParameter((Object)routerBuilder, (String)"routerBuilder");
        routerBuilder.getRoute("handleEvents").addHandler((Handler)this.rateLimitHandler).addHandler((Handler)this.cookieMiddlewareHandler).addHandler((Handler)this.handler).addFailureHandler((Handler)this.corsFailureHandler);
        routerBuilder.getRoute("handleEventsOptions").addFailureHandler((Handler)this.corsFailureHandler);
        HealthChecks healthCheckHandler = this.producerHealthChecks.create();
        routerBuilder.getRoute("getProducerHealthLiveness").addHandler(arg_0 -> ProducerPublicRoutes.addProducerOpenApiRoutes$lambda$0(healthCheckHandler, arg_0));
        routerBuilder.getRoute("getProducerHealthReadiness").addHandler(arg_0 -> ProducerPublicRoutes.addProducerOpenApiRoutes$lambda$1(healthCheckHandler, arg_0));
        routerBuilder.getRoute("getProducerHealth").addHandler(arg_0 -> ProducerPublicRoutes.addProducerOpenApiRoutes$lambda$2(healthCheckHandler, arg_0));
        if (this.clusterMetadata.getClusterType() != ClusterType.AWS_APPRUNNER) {
            routerBuilder.getRoute("getProducerPrometheusMetrics").addHandler(PrometheusScrapingHandler.create());
        }
    }

    private static final void addProducerOpenApiRoutes$lambda$0(HealthChecks $healthCheckHandler, RoutingContext ctx) {
        BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getDefault())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(ctx, $healthCheckHandler, null){
            Object L$0;
            int label;
            final /* synthetic */ RoutingContext $ctx;
            final /* synthetic */ HealthChecks $healthCheckHandler;
            {
                this.$ctx = $ctx;
                this.$healthCheckHandler = $healthCheckHandler;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        var2_3 = this.$ctx;
                        v0 = this.$healthCheckHandler.checkStatus("liveness");
                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"checkStatus(...)");
                        this.L$0 = var2_3;
                        this.label = 1;
                        v1 = VertxCoroutineKt.coAwait((Future)v0, (Continuation)((Continuation)this));
                        if (v1 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl18
                    }
                    case 1: {
                        var2_3 = (RoutingContext)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl18:
                        // 2 sources

                        var2_3.end(((CheckResult)v1).toJson().toBuffer());
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    private static final void addProducerOpenApiRoutes$lambda$1(HealthChecks $healthCheckHandler, RoutingContext ctx) {
        BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getDefault())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(ctx, $healthCheckHandler, null){
            Object L$0;
            int label;
            final /* synthetic */ RoutingContext $ctx;
            final /* synthetic */ HealthChecks $healthCheckHandler;
            {
                this.$ctx = $ctx;
                this.$healthCheckHandler = $healthCheckHandler;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        var2_3 = this.$ctx;
                        v0 = this.$healthCheckHandler.checkStatus("readiness");
                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"checkStatus(...)");
                        this.L$0 = var2_3;
                        this.label = 1;
                        v1 = VertxCoroutineKt.coAwait((Future)v0, (Continuation)((Continuation)this));
                        if (v1 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl18
                    }
                    case 1: {
                        var2_3 = (RoutingContext)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl18:
                        // 2 sources

                        var2_3.end(((CheckResult)v1).toJson().toBuffer());
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    private static final void addProducerOpenApiRoutes$lambda$2(HealthChecks $healthCheckHandler, RoutingContext ctx) {
        BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getDefault())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(ctx, $healthCheckHandler, null){
            Object L$0;
            int label;
            final /* synthetic */ RoutingContext $ctx;
            final /* synthetic */ HealthChecks $healthCheckHandler;
            {
                this.$ctx = $ctx;
                this.$healthCheckHandler = $healthCheckHandler;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        var2_3 = this.$ctx;
                        v0 = this.$healthCheckHandler.checkStatus();
                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"checkStatus(...)");
                        this.L$0 = var2_3;
                        this.label = 1;
                        v1 = VertxCoroutineKt.coAwait((Future)v0, (Continuation)((Continuation)this));
                        if (v1 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl18
                    }
                    case 1: {
                        var2_3 = (RoutingContext)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl18:
                        // 2 sources

                        var2_3.end(((CheckResult)v1).toJson().toBuffer());
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }
}

