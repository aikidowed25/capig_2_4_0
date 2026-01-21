/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  io.vertx.core.Future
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
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.main.CapigHealthChecks;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import io.vertx.core.Future;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/DataplaneMonitoringRoutes;", "", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "capigHealthChecks", "Lcom/facebook/business/cloudbridge/capig/main/CapigHealthChecks;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/capig/main/CapigHealthChecks;)V", "addOpenApiRoutes", "", "router", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public final class DataplaneMonitoringRoutes {
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CapigHealthChecks capigHealthChecks;

    @Inject
    public DataplaneMonitoringRoutes(@NotNull ClusterMetadata clusterMetadata, @NotNull CapigHealthChecks capigHealthChecks) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)capigHealthChecks, (String)"capigHealthChecks");
        this.clusterMetadata = clusterMetadata;
        this.capigHealthChecks = capigHealthChecks;
    }

    public final void addOpenApiRoutes(@NotNull RouterBuilder router) {
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        HealthChecks healthChecks = this.capigHealthChecks.create();
        router.getRoute("getHealthCheck").addHandler(arg_0 -> DataplaneMonitoringRoutes.addOpenApiRoutes$lambda$0(healthChecks, arg_0));
        router.getRoute("getHealthCheckLiveness").addHandler(arg_0 -> DataplaneMonitoringRoutes.addOpenApiRoutes$lambda$1(healthChecks, arg_0));
        router.getRoute("getHealthCheckReadiness").addHandler(arg_0 -> DataplaneMonitoringRoutes.addOpenApiRoutes$lambda$2(healthChecks, arg_0));
        if (this.clusterMetadata.getClusterType() != ClusterType.AWS_APPRUNNER) {
            router.getRoute("getPrometheusMetrics").addHandler(PrometheusScrapingHandler.create());
        }
    }

    private static final void addOpenApiRoutes$lambda$0(HealthChecks $healthChecks, RoutingContext ctx) {
        BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getDefault())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(ctx, $healthChecks, null){
            Object L$0;
            int label;
            final /* synthetic */ RoutingContext $ctx;
            final /* synthetic */ HealthChecks $healthChecks;
            {
                this.$ctx = $ctx;
                this.$healthChecks = $healthChecks;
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
                        v0 = this.$healthChecks.checkStatus();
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

    private static final void addOpenApiRoutes$lambda$1(HealthChecks $healthChecks, RoutingContext ctx) {
        BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getDefault())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(ctx, $healthChecks, null){
            Object L$0;
            int label;
            final /* synthetic */ RoutingContext $ctx;
            final /* synthetic */ HealthChecks $healthChecks;
            {
                this.$ctx = $ctx;
                this.$healthChecks = $healthChecks;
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
                        v0 = this.$healthChecks.checkStatus("liveness");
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

    private static final void addOpenApiRoutes$lambda$2(HealthChecks $healthChecks, RoutingContext ctx) {
        BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getDefault())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(ctx, $healthChecks, null){
            Object L$0;
            int label;
            final /* synthetic */ RoutingContext $ctx;
            final /* synthetic */ HealthChecks $healthChecks;
            {
                this.$ctx = $ctx;
                this.$healthChecks = $healthChecks;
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
                        v0 = this.$healthChecks.checkStatus("readiness");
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

