/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.blockedEventTypes.CapigBlockedEventTypesHandler
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.WebUtils
 *  com.facebook.business.cloudbridge.controlplane.account.OpenApiRouteBuilder
 *  com.facebook.business.cloudbridge.dataplane.routes.DataPlaneRoutesBuilder
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsMeters
 *  io.vertx.core.Future
 *  io.vertx.core.Handler
 *  io.vertx.core.Vertx
 *  io.vertx.core.http.HttpServerOptions
 *  io.vertx.ext.web.Router
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  io.vertx.kotlin.coroutines.CoroutineVerticle
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.controlplane.web.blockedEventTypes.CapigBlockedEventTypesHandler;
import com.facebook.business.cloudbridge.capig.main.AppSdkDataPlaneRoutes;
import com.facebook.business.cloudbridge.capig.main.CapigHttpVerticle;
import com.facebook.business.cloudbridge.capig.main.CapigHttpVerticleKt;
import com.facebook.business.cloudbridge.capig.main.DataplaneInternalMonitoringRoutes;
import com.facebook.business.cloudbridge.capig.main.DataplaneMonitoringRoutes;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.WebUtils;
import com.facebook.business.cloudbridge.controlplane.account.OpenApiRouteBuilder;
import com.facebook.business.cloudbridge.dataplane.routes.DataPlaneRoutesBuilder;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsMeters;
import io.vertx.core.Future;
import io.vertx.core.Handler;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpServerOptions;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import io.vertx.kotlin.coroutines.CoroutineVerticle;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.lang.invoke.LambdaMetafactory;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001Bk\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\u0002\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u000e\u0010#\u001a\u00020\u001fH\u0094@\u00a2\u0006\u0002\u0010$J\u000e\u0010%\u001a\u00020\u001fH\u0094@\u00a2\u0006\u0002\u0010$R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CapigHttpVerticle;", "Lio/vertx/kotlin/coroutines/CoroutineVerticle;", "host", "", "port", "", "dataplaneMonitoringRoutes", "Lcom/facebook/business/cloudbridge/capig/main/DataplaneMonitoringRoutes;", "capigBlockedEventTypesHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/blockedEventTypes/CapigBlockedEventTypesHandler;", "dataplaneInternalMonitoringRoutes", "Lcom/facebook/business/cloudbridge/capig/main/DataplaneInternalMonitoringRoutes;", "appSdkDataPlaneRoutes", "Lcom/facebook/business/cloudbridge/capig/main/AppSdkDataPlaneRoutes;", "dataPlaneRoutesBuilder", "Lcom/facebook/business/cloudbridge/dataplane/routes/DataPlaneRoutesBuilder;", "cloudBridgeScopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "openApiRouteBuilder", "Lcom/facebook/business/cloudbridge/controlplane/account/OpenApiRouteBuilder;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Ljava/lang/String;ILcom/facebook/business/cloudbridge/capig/main/DataplaneMonitoringRoutes;Lcom/facebook/business/cloudbridge/capig/controlplane/web/blockedEventTypes/CapigBlockedEventTypesHandler;Lcom/facebook/business/cloudbridge/capig/main/DataplaneInternalMonitoringRoutes;Lcom/facebook/business/cloudbridge/capig/main/AppSdkDataPlaneRoutes;Lcom/facebook/business/cloudbridge/dataplane/routes/DataPlaneRoutesBuilder;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/controlplane/account/OpenApiRouteBuilder;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "hubRedirectMeters", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsMeters;", "subdeploymentId", "capigToHubHandler", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "fallbackHandler", "start", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCapigHttpVerticle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapigHttpVerticle.kt\ncom/facebook/business/cloudbridge/capig/main/CapigHttpVerticle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1#2:136\n*E\n"})
public final class CapigHttpVerticle
extends CoroutineVerticle {
    @NotNull
    private final String host;
    private final int port;
    @NotNull
    private final DataplaneMonitoringRoutes dataplaneMonitoringRoutes;
    @NotNull
    private final CapigBlockedEventTypesHandler capigBlockedEventTypesHandler;
    @NotNull
    private final DataplaneInternalMonitoringRoutes dataplaneInternalMonitoringRoutes;
    @NotNull
    private final AppSdkDataPlaneRoutes appSdkDataPlaneRoutes;
    @NotNull
    private final DataPlaneRoutesBuilder dataPlaneRoutesBuilder;
    @NotNull
    private final CloudBridgeScopes cloudBridgeScopes;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final OpenApiRouteBuilder openApiRouteBuilder;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudbridgeMetricsMeters hubRedirectMeters;
    @Nullable
    private String subdeploymentId;

    @Inject
    public CapigHttpVerticle(@Named(value="http host") @NotNull String host, @Named(value="http port") int port, @NotNull DataplaneMonitoringRoutes dataplaneMonitoringRoutes, @NotNull CapigBlockedEventTypesHandler capigBlockedEventTypesHandler, @NotNull DataplaneInternalMonitoringRoutes dataplaneInternalMonitoringRoutes, @NotNull AppSdkDataPlaneRoutes appSdkDataPlaneRoutes, @NotNull DataPlaneRoutesBuilder dataPlaneRoutesBuilder, @NotNull CloudBridgeScopes cloudBridgeScopes, @NotNull DomainHelper domainHelper, @NotNull CloudbridgeMetrics metrics, @NotNull OpenApiRouteBuilder openApiRouteBuilder, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)host, (String)"host");
        Intrinsics.checkNotNullParameter((Object)dataplaneMonitoringRoutes, (String)"dataplaneMonitoringRoutes");
        Intrinsics.checkNotNullParameter((Object)capigBlockedEventTypesHandler, (String)"capigBlockedEventTypesHandler");
        Intrinsics.checkNotNullParameter((Object)dataplaneInternalMonitoringRoutes, (String)"dataplaneInternalMonitoringRoutes");
        Intrinsics.checkNotNullParameter((Object)appSdkDataPlaneRoutes, (String)"appSdkDataPlaneRoutes");
        Intrinsics.checkNotNullParameter((Object)dataPlaneRoutesBuilder, (String)"dataPlaneRoutesBuilder");
        Intrinsics.checkNotNullParameter((Object)cloudBridgeScopes, (String)"cloudBridgeScopes");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)openApiRouteBuilder, (String)"openApiRouteBuilder");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.host = host;
        this.port = port;
        this.dataplaneMonitoringRoutes = dataplaneMonitoringRoutes;
        this.capigBlockedEventTypesHandler = capigBlockedEventTypesHandler;
        this.dataplaneInternalMonitoringRoutes = dataplaneInternalMonitoringRoutes;
        this.appSdkDataPlaneRoutes = appSdkDataPlaneRoutes;
        this.dataPlaneRoutesBuilder = dataPlaneRoutesBuilder;
        this.cloudBridgeScopes = cloudBridgeScopes;
        this.domainHelper = domainHelper;
        this.metrics = metrics;
        this.openApiRouteBuilder = openApiRouteBuilder;
        this.clusterMetadata = clusterMetadata;
        this.hubRedirectMeters = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)"capig_to_hub_redirect", (boolean)false, (int)2, null).getMeters();
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object start(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof start.1)) ** GOTO lbl-1000
        var10_2 = $completion;
        if ((var10_2.label & -2147483648) != 0) {
            var10_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CapigHttpVerticle this$0;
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
        var11_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                router = Router.router((Vertx)this.getVertx());
                var8_6 = this;
                Intrinsics.checkNotNull((Object)router);
                $continuation.L$0 = this;
                $continuation.L$1 = router;
                $continuation.L$2 = var8_6;
                $continuation.label = 1;
                v0 = this.dataPlaneRoutesBuilder.build(router).deployCapigDataPlaneVerticle((Continuation)$continuation);
                if (v0 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl29
            }
            case 1: {
                var8_6 = (CapigHttpVerticle)$continuation.L$2;
                router = (Router)$continuation.L$1;
                this = (CapigHttpVerticle)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                var8_6.subdeploymentId = (String)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = router;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.openApiRouteBuilder.buildRouter("appsdk-dataplane-openapi.yaml", (Continuation)$continuation);
                if (v1 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl43
            }
            case 2: {
                router = (Router)$continuation.L$1;
                this = (CapigHttpVerticle)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl43:
                // 2 sources

                appSdkRouterBuilder = (RouterBuilder)v1;
                podOpenApiSpec = this.clusterMetadata.isQueueConsumer() != false ? "consumer-openapi.yaml" : "capig-openapi.yaml";
                $continuation.L$0 = this;
                $continuation.L$1 = router;
                $continuation.L$2 = appSdkRouterBuilder;
                $continuation.label = 3;
                v2 = this.openApiRouteBuilder.buildRouter(podOpenApiSpec, (Continuation)$continuation);
                if (v2 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl59
            }
            case 3: {
                appSdkRouterBuilder = (RouterBuilder)$continuation.L$2;
                router = (Router)$continuation.L$1;
                this = (CapigHttpVerticle)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl59:
                // 2 sources

                podRouterBuilder = (RouterBuilder)v2;
                this.appSdkDataPlaneRoutes.addOpenApiRoutes(appSdkRouterBuilder);
                this.dataplaneMonitoringRoutes.addOpenApiRoutes(podRouterBuilder);
                this.dataplaneInternalMonitoringRoutes.addOpenApiRoutes(podRouterBuilder);
                router.route().subRouter(appSdkRouterBuilder.createRouter());
                router.route().subRouter(podRouterBuilder.createRouter());
                podRouterBuilder.getRoute("getBlockedEventTypes").addHandler((Handler)this.capigBlockedEventTypesHandler);
                router.get("/capig/*").handler((Handler)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, start$lambda$0(com.facebook.business.cloudbridge.capig.main.CapigHttpVerticle io.vertx.ext.web.RoutingContext ), (Lio/vertx/ext/web/RoutingContext;)V)((CapigHttpVerticle)this));
                router.post("/capig/*").handler((Handler)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, start$lambda$1(com.facebook.business.cloudbridge.capig.main.CapigHttpVerticle io.vertx.ext.web.RoutingContext ), (Lio/vertx/ext/web/RoutingContext;)V)((CapigHttpVerticle)this));
                router.route().handler((Handler)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, start$lambda$2(com.facebook.business.cloudbridge.capig.main.CapigHttpVerticle io.vertx.ext.web.RoutingContext ), (Lio/vertx/ext/web/RoutingContext;)V)((CapigHttpVerticle)this));
                options = new HttpServerOptions().setHost(this.host).setPort(this.port).setMaxHeaderSize(16384).setCompressionSupported(true).setDecompressionSupported(true);
                var7_11 = this.getVertx().createHttpServer(options).requestHandler((Handler)router).listen();
                Intrinsics.checkNotNullExpressionValue((Object)var7_11, (String)"listen(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v3 = VertxCoroutineKt.coAwait((Future)var7_11, (Continuation)$continuation);
                if (v3 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl90
            }
            case 4: {
                this = (CapigHttpVerticle)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl90:
                // 2 sources

                CapigHttpVerticleKt.getLogger().debug((Function0)new Function0<Object>(this){
                    final /* synthetic */ CapigHttpVerticle this$0;
                    {
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final Object invoke() {
                        return "CAPIG service is listening from host " + CapigHttpVerticle.access$getHost$p(this.this$0) + " at port " + CapigHttpVerticle.access$getPort$p(this.this$0) + ".";
                    }
                });
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object stop(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof stop.1)) ** GOTO lbl-1000
        var7_2 = $completion;
        if ((var7_2.label & -2147483648) != 0) {
            var7_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CapigHttpVerticle this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.stop((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.subdeploymentId;
                if (v0 == null) break;
                it = var2_5 = v0;
                $i$a$-also-CapigHttpVerticle$stop$2 = false;
                var5_10 = this.getVertx().undeploy(it);
                Intrinsics.checkNotNullExpressionValue((Object)var5_10, (String)"undeploy(...)");
                $continuation.L$0 = var2_5;
                $continuation.label = 1;
                v1 = VertxCoroutineKt.coAwait((Future)var5_10, (Continuation)$continuation);
                if (v1 == var8_4) {
                    return var8_4;
                }
                break;
            }
            case 1: {
                $i$a$-also-CapigHttpVerticle$stop$2 = false;
                var2_6 = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
                break;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void capigToHubHandler(RoutingContext ctx) {
        BuildersKt.launch$default((CoroutineScope)this.cloudBridgeScopes.newScope("capigToHubHandler"), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, ctx, null){
            int label;
            final /* synthetic */ CapigHttpVerticle this$0;
            final /* synthetic */ RoutingContext $ctx;
            {
                this.this$0 = $receiver;
                this.$ctx = $ctx;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = CapigHttpVerticle.access$getDomainHelper$p(this.this$0).getControlPlaneDomain((Continuation)this);
                        if (v0 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        hubDomain = (String)v0;
                        path = this.$ctx.request().path();
                        Intrinsics.checkNotNull((Object)path);
                        newPath = StringsKt.replaceFirst$default((String)path, (String)"/capig/", (String)"/hub/", (boolean)false, (int)4, null);
                        query = this.$ctx.request().query();
                        var7_7 = query;
                        querySuffix = (var7_7 == null || StringsKt.isBlank((CharSequence)var7_7) != false) != false ? "" : "?" + query;
                        newUrl = "https://" + hubDomain + newPath + (String)querySuffix;
                        CapigHttpVerticleKt.getLogger().info((Function0)new Function0<Object>(this.$ctx, newUrl){
                            final /* synthetic */ RoutingContext $ctx;
                            final /* synthetic */ String $newUrl;
                            {
                                this.$ctx = $ctx;
                                this.$newUrl = $newUrl;
                                super(0);
                            }

                            public final Object invoke() {
                                return "[Redirect " + this.$ctx.request().method().name() + "] " + this.$ctx.request().absoluteURI() + " to " + this.$newUrl;
                            }
                        });
                        CapigHttpVerticle.access$getHubRedirectMeters$p(this.this$0).usageCounter().increment();
                        WebUtils.redirectTo$default((WebUtils)WebUtils.INSTANCE, (RoutingContext)this.$ctx, (String)newUrl, null, (int)307, (int)4, null);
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

    private final void fallbackHandler(RoutingContext ctx) {
        BuildersKt.launch$default((CoroutineScope)this.cloudBridgeScopes.newScope("fallbackHandler"), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, ctx, null){
            int label;
            final /* synthetic */ CapigHttpVerticle this$0;
            final /* synthetic */ RoutingContext $ctx;
            {
                this.this$0 = $receiver;
                this.$ctx = $ctx;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = CapigHttpVerticle.access$getDomainHelper$p(this.this$0).getControlPlaneDomain((Continuation)this);
                        if (v0 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        hubDomain = (String)v0;
                        originalPath = this.$ctx.request().path();
                        query = this.$ctx.request().query();
                        var6_6 = query;
                        querySuffix = (var6_6 == null || StringsKt.isBlank((CharSequence)var6_6) != false) != false ? "" : "?" + query;
                        newUrl = "https://" + hubDomain + originalPath + (String)querySuffix;
                        WebUtils.redirectTo$default((WebUtils)WebUtils.INSTANCE, (RoutingContext)this.$ctx, (String)newUrl, null, (int)0, (int)12, null);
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

    private static final void start$lambda$0(CapigHttpVerticle this$0, RoutingContext ctx) {
        Intrinsics.checkNotNull((Object)ctx);
        this$0.capigToHubHandler(ctx);
    }

    private static final void start$lambda$1(CapigHttpVerticle this$0, RoutingContext ctx) {
        Intrinsics.checkNotNull((Object)ctx);
        this$0.capigToHubHandler(ctx);
    }

    private static final void start$lambda$2(CapigHttpVerticle this$0, RoutingContext ctx) {
        Intrinsics.checkNotNull((Object)ctx);
        this$0.fallbackHandler(ctx);
    }

    public static final /* synthetic */ String access$getHost$p(CapigHttpVerticle $this) {
        return $this.host;
    }

    public static final /* synthetic */ int access$getPort$p(CapigHttpVerticle $this) {
        return $this.port;
    }

    public static final /* synthetic */ DomainHelper access$getDomainHelper$p(CapigHttpVerticle $this) {
        return $this.domainHelper;
    }

    public static final /* synthetic */ CloudbridgeMetricsMeters access$getHubRedirectMeters$p(CapigHttpVerticle $this) {
        return $this.hubRedirectMeters;
    }
}

