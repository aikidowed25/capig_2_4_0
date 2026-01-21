/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.ApiAuthConfig
 *  com.facebook.business.cloudbridge.commons.web.AuthConfig
 *  com.facebook.business.cloudbridge.commons.web.InternalApiAuthConfig
 *  com.facebook.business.cloudbridge.commons.web.NoAuthConfig
 *  com.facebook.business.cloudbridge.commons.web.RouteUtilsKt
 *  com.facebook.business.cloudbridge.commons.web.UiAuthConfig
 *  io.vertx.core.Future
 *  io.vertx.core.Handler
 *  io.vertx.core.Vertx
 *  io.vertx.core.http.HttpMethod
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.handler.BodyHandler
 *  io.vertx.ext.web.handler.CorsHandler
 *  io.vertx.ext.web.openapi.router.OpenAPIRoute
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  io.vertx.openapi.contract.OpenAPIContract
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.commons.web.ApiAuthConfig;
import com.facebook.business.cloudbridge.commons.web.AuthConfig;
import com.facebook.business.cloudbridge.commons.web.InternalApiAuthConfig;
import com.facebook.business.cloudbridge.commons.web.NoAuthConfig;
import com.facebook.business.cloudbridge.commons.web.RouteUtilsKt;
import com.facebook.business.cloudbridge.commons.web.UiAuthConfig;
import com.facebook.business.cloudbridge.controlplane.account.AccountAuthHandlers;
import com.facebook.business.cloudbridge.controlplane.account.OpenApiRouteBuilder;
import io.vertx.core.Future;
import io.vertx.core.Handler;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpMethod;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.handler.BodyHandler;
import io.vertx.ext.web.handler.CorsHandler;
import io.vertx.ext.web.openapi.router.OpenAPIRoute;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import io.vertx.openapi.contract.OpenAPIContract;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\"\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0002J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\nH\u0002J\u0010\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/OpenApiRouteBuilder;", "", "vertx", "Lio/vertx/core/Vertx;", "accountAuthHandlers", "Lcom/facebook/business/cloudbridge/controlplane/account/AccountAuthHandlers;", "(Lio/vertx/core/Vertx;Lcom/facebook/business/cloudbridge/controlplane/account/AccountAuthHandlers;)V", "addCorsHandler", "", "route", "Lio/vertx/ext/web/openapi/router/OpenAPIRoute;", "addHttpBodyHandler", "applyAuthHandlers", "authConfig", "Lcom/facebook/business/cloudbridge/commons/web/AuthConfig;", "useSessionHandler", "", "buildRouter", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "contractFileName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cSPHandlerExclusionList", "routeBuilder", "getAuthConfig", "authHandler", "httpMethodNeedsBodyHandler", "httpMethod", "Lio/vertx/core/http/HttpMethod;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@SourceDebugExtension(value={"SMAP\nOpenApiRouteBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenApiRouteBuilder.kt\ncom/facebook/business/cloudbridge/controlplane/account/OpenApiRouteBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,198:1\n1863#2,2:199\n1863#2,2:201\n1863#2,2:203\n1863#2,2:205\n1863#2,2:207\n*S KotlinDebug\n*F\n+ 1 OpenApiRouteBuilder.kt\ncom/facebook/business/cloudbridge/controlplane/account/OpenApiRouteBuilder\n*L\n53#1:199,2\n117#1:201,2\n124#1:203,2\n134#1:205,2\n190#1:207,2\n*E\n"})
public final class OpenApiRouteBuilder {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final AccountAuthHandlers accountAuthHandlers;
    @NotNull
    private static final Set<String> CSP_EXCLUDED_ROUTES;

    @Inject
    public OpenApiRouteBuilder(@NotNull Vertx vertx, @NotNull AccountAuthHandlers accountAuthHandlers) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)accountAuthHandlers, (String)"accountAuthHandlers");
        this.vertx = vertx;
        this.accountAuthHandlers = accountAuthHandlers;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object buildRouter(@NotNull String var1_1, @NotNull Continuation<? super RouterBuilder> $completion) {
        if (!($completion instanceof buildRouter.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ OpenApiRouteBuilder this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.buildRouter(null, (Continuation<? super RouterBuilder>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = OpenAPIContract.from((Vertx)this.vertx, (String)contractFileName);
                Intrinsics.checkNotNullExpressionValue((Object)var4_6, (String)"from(...)");
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var4_6, (Continuation)$continuation);
                if (v0 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                this = (OpenApiRouteBuilder)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                contract = (OpenAPIContract)v0;
                router = RouterBuilder.create((Vertx)this.vertx, (OpenAPIContract)contract);
                v1 = router.getRoutes();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getRoutes(...)");
                $this$forEach$iv = v1;
                $i$f$forEach = false;
                for (T element$iv : $this$forEach$iv) {
                    it = (OpenAPIRoute)element$iv;
                    $i$a$-forEach-OpenApiRouteBuilder$buildRouter$2 = false;
                    it.setDoSecurity(false);
                    it.setDoValidation(false);
                    Intrinsics.checkNotNull((Object)it);
                    this.addCorsHandler(it);
                    var11_15 = it.getOperation().getExtensions().get("x-authHandler");
                    opAuth = var11_15 instanceof String != false ? (String)var11_15 : null;
                    var13_17 = it.getOperation().getExtensions().get("x-useSessionHandler");
                    v2 = var13_17 instanceof Boolean != false ? (Boolean)var13_17 : null;
                    useSessionHandler = v2 != null ? v2 : false;
                    authConfig = this.getAuthConfig(opAuth);
                    this.applyAuthHandlers(it, authConfig, useSessionHandler != false);
                }
                Intrinsics.checkNotNull((Object)router);
                return router;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @NotNull
    public final AuthConfig getAuthConfig(@Nullable String authHandler) {
        String string = authHandler;
        if (string == null) throw new IllegalArgumentException("unknown authHandler " + authHandler);
        int n = -1;
        switch (string.hashCode()) {
            case 1085598455: {
                if (string.equals("apiInternal")) {
                    n = 1;
                }
                break;
            }
            case 3732: {
                if (string.equals("ui")) {
                    n = 2;
                }
                break;
            }
            case -237165384: {
                if (string.equals("apiPreActivationHeadless")) {
                    n = 3;
                }
                break;
            }
            case 1510199781: {
                if (string.equals("uiPreActivation")) {
                    n = 4;
                }
                break;
            }
            case 3387192: {
                if (string.equals("none")) {
                    n = 5;
                }
                break;
            }
            case -1028822367: {
                if (string.equals("apiPartnerAdmin")) {
                    n = 6;
                }
                break;
            }
            case -599874637: {
                if (string.equals("apiHeadless")) {
                    n = 7;
                }
                break;
            }
            case 779552298: {
                if (string.equals("uiPreActivationView")) {
                    n = 8;
                }
                break;
            }
        }
        switch (n) {
            case 6: {
                AuthConfig authConfig = (AuthConfig)this.accountAuthHandlers.getApiPartnerAdminAuthConfig();
                return authConfig;
            }
            case 7: {
                AuthConfig authConfig = (AuthConfig)this.accountAuthHandlers.getApiHeadlessAuthConfig();
                return authConfig;
            }
            case 3: {
                AuthConfig authConfig = (AuthConfig)this.accountAuthHandlers.getApiPreActivationHeadlessAuthConfig();
                return authConfig;
            }
            case 1: {
                AuthConfig authConfig = (AuthConfig)this.accountAuthHandlers.getApiInternalAuthConfig();
                return authConfig;
            }
            case 2: {
                AuthConfig authConfig = (AuthConfig)this.accountAuthHandlers.getUiAuthConfig();
                return authConfig;
            }
            case 8: {
                AuthConfig authConfig = (AuthConfig)this.accountAuthHandlers.getUiPreActivationViewAuthConfig();
                return authConfig;
            }
            case 4: {
                AuthConfig authConfig = (AuthConfig)this.accountAuthHandlers.getUiPreActivationAuthConfig();
                return authConfig;
            }
            case 5: {
                AuthConfig authConfig = (AuthConfig)NoAuthConfig.INSTANCE;
                return authConfig;
            }
            default: {
                throw new IllegalArgumentException("unknown authHandler " + authHandler);
            }
        }
    }

    private final void applyAuthHandlers(OpenAPIRoute route, AuthConfig authConfig, boolean useSessionHandler) {
        AuthConfig authConfig2 = authConfig;
        if (authConfig2 instanceof ApiAuthConfig) {
            route.addHandler((Handler)((ApiAuthConfig)authConfig).getSessionHandler());
            route.addHandler((Handler)RouteUtilsKt.createCSPHandler());
            this.addHttpBodyHandler(route);
            route.addHandler(arg_0 -> OpenApiRouteBuilder.applyAuthHandlers$lambda$1(authConfig, arg_0));
            Iterable $this$forEach$iv = ((ApiAuthConfig)authConfig).getAuthHandlers();
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Handler it = (Handler)element$iv;
                boolean bl = false;
                route.addHandler(it);
            }
            route.addHandler(RouteUtilsKt.jsonContentTypeHandler());
        } else if (authConfig2 instanceof UiAuthConfig) {
            route.addHandler((Handler)((UiAuthConfig)authConfig).getSessionHandler());
            route.addHandler((Handler)((UiAuthConfig)authConfig).getCsrfHandler());
            Iterable $this$forEach$iv = ((UiAuthConfig)authConfig).getAuthHandlers();
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Handler it = (Handler)element$iv;
                boolean bl = false;
                route.addHandler(it);
            }
        } else if (authConfig2 instanceof InternalApiAuthConfig) {
            route.addHandler((Handler)RouteUtilsKt.createCSPHandler());
            this.addHttpBodyHandler(route);
            Iterable $this$forEach$iv = ((InternalApiAuthConfig)authConfig).getAuthHandlers();
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Handler it = (Handler)element$iv;
                boolean bl = false;
                route.addHandler(it);
            }
            route.addHandler(RouteUtilsKt.jsonContentTypeHandler());
        } else if (authConfig2 instanceof NoAuthConfig) {
            if (useSessionHandler) {
                route.addHandler((Handler)this.accountAuthHandlers.getSessionHandler());
            }
            if (!this.cSPHandlerExclusionList(route)) {
                route.addHandler((Handler)RouteUtilsKt.createCSPHandler());
            }
            this.addHttpBodyHandler(route);
            route.addHandler(RouteUtilsKt.jsonContentTypeHandler());
        }
    }

    static /* synthetic */ void applyAuthHandlers$default(OpenApiRouteBuilder openApiRouteBuilder, OpenAPIRoute openAPIRoute, AuthConfig authConfig, boolean bl, int n, Object object) {
        if ((n & 4) != 0) {
            bl = false;
        }
        openApiRouteBuilder.applyAuthHandlers(openAPIRoute, authConfig, bl);
    }

    private final boolean cSPHandlerExclusionList(OpenAPIRoute routeBuilder) {
        String path = routeBuilder.getOperation().getOperationId();
        return CSP_EXCLUDED_ROUTES.contains(path);
    }

    private final void addHttpBodyHandler(OpenAPIRoute route) {
        HttpMethod httpMethod = route.getOperation().getHttpMethod();
        Intrinsics.checkNotNullExpressionValue((Object)httpMethod, (String)"getHttpMethod(...)");
        if (this.httpMethodNeedsBodyHandler(httpMethod)) {
            route.addHandler((Handler)BodyHandler.create());
        }
    }

    private final boolean httpMethodNeedsBodyHandler(HttpMethod httpMethod) {
        HttpMethod httpMethod2 = httpMethod;
        return ((Intrinsics.areEqual((Object)httpMethod2, (Object)HttpMethod.POST) ? true : Intrinsics.areEqual((Object)httpMethod2, (Object)HttpMethod.PUT)) ? true : Intrinsics.areEqual((Object)httpMethod2, (Object)HttpMethod.OPTIONS)) ? true : ((Intrinsics.areEqual((Object)httpMethod2, (Object)HttpMethod.GET) ? true : Intrinsics.areEqual((Object)httpMethod2, (Object)HttpMethod.DELETE)) ? false : false);
    }

    private final void addCorsHandler(OpenAPIRoute route) {
        Object corsConfig;
        Map map = route.getOperation().getExtensions();
        Object object = corsConfig = map != null ? map.get("x-cors") : null;
        if (corsConfig != null) {
            JsonObject deserializedCorsConfig = JsonObject.mapFrom(corsConfig);
            CorsHandler corsHandler = CorsHandler.create();
            Boolean bl = deserializedCorsConfig.getBoolean("allowCredentials");
            Intrinsics.checkNotNullExpressionValue((Object)bl, (String)"getBoolean(...)");
            CorsHandler corsHandler2 = corsHandler.allowCredentials(bl.booleanValue());
            JsonArray jsonArray = deserializedCorsConfig.getJsonArray("allowedMethods");
            Intrinsics.checkNotNullExpressionValue((Object)jsonArray, (String)"getJsonArray(...)");
            Iterable $this$forEach$iv = (Iterable)jsonArray;
            boolean $i$f$forEach = false;
            Iterator iterator = $this$forEach$iv.iterator();
            while (iterator.hasNext()) {
                Object element$iv;
                Object it = element$iv = iterator.next();
                boolean bl2 = false;
                corsHandler2.allowedMethod(HttpMethod.valueOf((String)it.toString()));
            }
            route.addHandler((Handler)corsHandler2);
        }
    }

    private static final void applyAuthHandlers$lambda$1(AuthConfig $authConfig, RoutingContext ctx) {
        if (ctx.user() != null) {
            ((ApiAuthConfig)$authConfig).getCsrfHandler().handle((Object)ctx);
        } else {
            ctx.next();
        }
    }

    static {
        Object[] objectArray = new String[]{"getLoginPage", "getForgotPasswordPage", "getVerifyPage", "getCreateSystemAdminPage", "getVerifySystemAdminInvitePage", "serveAuthStaticFiles"};
        CSP_EXCLUDED_ROUTES = SetsKt.setOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/OpenApiRouteBuilder$Companion;", "", "()V", "CSP_EXCLUDED_ROUTES", "", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

