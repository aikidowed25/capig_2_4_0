/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.Handler
 *  io.vertx.ext.web.Route
 *  io.vertx.ext.web.Router
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.handler.BodyHandler
 *  io.vertx.ext.web.handler.CSPHandler
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.web.ApiAuthConfig;
import com.facebook.business.cloudbridge.commons.web.AuthConfig;
import com.facebook.business.cloudbridge.commons.web.InternalApiAuthConfig;
import com.facebook.business.cloudbridge.commons.web.NoAuthConfig;
import com.facebook.business.cloudbridge.commons.web.UiAuthConfig;
import io.vertx.core.Handler;
import io.vertx.ext.web.Route;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.handler.BodyHandler;
import io.vertx.ext.web.handler.CSPHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\u001a\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b\u001a \u0010\f\u001a\u00020\u0006*\u00020\u00062\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u000eH\u0002\u001a\u001a\u0010\u000f\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0010\u001a\"\u0010\u0011\u001a\u00020\u0012*\u00020\u00072\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007\u001a\u001a\u0010\u0016\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0017\u00a8\u0006\u0018"}, d2={"createCSPHandler", "Lio/vertx/ext/web/handler/CSPHandler;", "jsonContentTypeHandler", "Lio/vertx/core/Handler;", "Lio/vertx/ext/web/RoutingContext;", "apiRoute", "Lio/vertx/ext/web/Route;", "Lio/vertx/ext/web/Router;", "basePath", "", "authConfig", "Lcom/facebook/business/cloudbridge/commons/web/ApiAuthConfig;", "handlers", "list", "", "internalApiRoute", "Lcom/facebook/business/cloudbridge/commons/web/InternalApiAuthConfig;", "mountNestedRouter", "", "mountPoint", "Lcom/facebook/business/cloudbridge/commons/web/AuthConfig;", "nestedRouter", "uiRoute", "Lcom/facebook/business/cloudbridge/commons/web/UiAuthConfig;", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
@SourceDebugExtension(value={"SMAP\nRouteUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RouteUtils.kt\ncom/facebook/business/cloudbridge/commons/web/RouteUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1797#2,3:84\n*S KotlinDebug\n*F\n+ 1 RouteUtils.kt\ncom/facebook/business/cloudbridge/commons/web/RouteUtilsKt\n*L\n73#1:84,3\n*E\n"})
public final class RouteUtilsKt {
    public static final void mountNestedRouter(@NotNull Router $this$mountNestedRouter, @NotNull String mountPoint, @NotNull AuthConfig authConfig, @NotNull Router nestedRouter) {
        Intrinsics.checkNotNullParameter((Object)$this$mountNestedRouter, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)mountPoint, (String)"mountPoint");
        Intrinsics.checkNotNullParameter((Object)authConfig, (String)"authConfig");
        Intrinsics.checkNotNullParameter((Object)nestedRouter, (String)"nestedRouter");
        String wildcardMountPoint = StringsKt.removeSuffix((String)mountPoint, (CharSequence)"/") + "/*";
        AuthConfig authConfig2 = authConfig;
        if (authConfig2 instanceof UiAuthConfig) {
            RouteUtilsKt.uiRoute($this$mountNestedRouter, wildcardMountPoint, (UiAuthConfig)authConfig);
        } else if (authConfig2 instanceof ApiAuthConfig) {
            RouteUtilsKt.apiRoute($this$mountNestedRouter, wildcardMountPoint, (ApiAuthConfig)authConfig);
        } else if (authConfig2 instanceof InternalApiAuthConfig) {
            RouteUtilsKt.internalApiRoute($this$mountNestedRouter, wildcardMountPoint, (InternalApiAuthConfig)authConfig);
        } else if (authConfig2 instanceof NoAuthConfig) {
            // empty if block
        }
        $this$mountNestedRouter.route(wildcardMountPoint).subRouter(nestedRouter);
    }

    @NotNull
    public static final Route uiRoute(@NotNull Router $this$uiRoute, @NotNull String basePath, @NotNull UiAuthConfig authConfig) {
        Intrinsics.checkNotNullParameter((Object)$this$uiRoute, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)basePath, (String)"basePath");
        Intrinsics.checkNotNullParameter((Object)authConfig, (String)"authConfig");
        Route route = $this$uiRoute.route(basePath).handler((Handler)authConfig.getSessionHandler()).handler((Handler)authConfig.getCsrfHandler());
        Intrinsics.checkNotNullExpressionValue((Object)route, (String)"handler(...)");
        return RouteUtilsKt.handlers(route, authConfig.getAuthHandlers());
    }

    @NotNull
    public static final Route apiRoute(@NotNull Router $this$apiRoute, @NotNull String basePath, @NotNull ApiAuthConfig authConfig) {
        Intrinsics.checkNotNullParameter((Object)$this$apiRoute, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)basePath, (String)"basePath");
        Intrinsics.checkNotNullParameter((Object)authConfig, (String)"authConfig");
        Route route = $this$apiRoute.route(basePath).handler((Handler)authConfig.getSessionHandler()).handler((Handler)RouteUtilsKt.createCSPHandler()).handler((Handler)BodyHandler.create()).handler(arg_0 -> RouteUtilsKt.apiRoute$lambda$0(authConfig, arg_0));
        Intrinsics.checkNotNullExpressionValue((Object)route, (String)"handler(...)");
        Route route2 = RouteUtilsKt.handlers(route, authConfig.getAuthHandlers()).handler(RouteUtilsKt.jsonContentTypeHandler());
        Intrinsics.checkNotNullExpressionValue((Object)route2, (String)"handler(...)");
        return route2;
    }

    @NotNull
    public static final Route internalApiRoute(@NotNull Router $this$internalApiRoute, @NotNull String basePath, @NotNull InternalApiAuthConfig authConfig) {
        Intrinsics.checkNotNullParameter((Object)$this$internalApiRoute, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)basePath, (String)"basePath");
        Intrinsics.checkNotNullParameter((Object)authConfig, (String)"authConfig");
        Route route = $this$internalApiRoute.route(basePath).handler((Handler)RouteUtilsKt.createCSPHandler()).handler((Handler)BodyHandler.create());
        Intrinsics.checkNotNullExpressionValue((Object)route, (String)"handler(...)");
        Route route2 = RouteUtilsKt.handlers(route, authConfig.getAuthHandlers()).handler(RouteUtilsKt.jsonContentTypeHandler());
        Intrinsics.checkNotNullExpressionValue((Object)route2, (String)"handler(...)");
        return route2;
    }

    /*
     * WARNING - void declaration
     */
    private static final Route handlers(Route $this$handlers, List<? extends Handler<RoutingContext>> list) {
        Iterable $this$fold$iv = list;
        boolean $i$f$fold = false;
        Route accumulator$iv = $this$handlers;
        for (Object element$iv : $this$fold$iv) {
            void handler;
            Handler handler2 = (Handler)element$iv;
            Route route = accumulator$iv;
            boolean bl = false;
            Intrinsics.checkNotNullExpressionValue((Object)route.handler((Handler)handler), (String)"handler(...)");
        }
        return accumulator$iv;
    }

    @NotNull
    public static final Handler<RoutingContext> jsonContentTypeHandler() {
        return RouteUtilsKt::jsonContentTypeHandler$lambda$2;
    }

    @NotNull
    public static final CSPHandler createCSPHandler() {
        CSPHandler cSPHandler = CSPHandler.create().setDirective("default-src", "'none'");
        Intrinsics.checkNotNullExpressionValue((Object)cSPHandler, (String)"setDirective(...)");
        return cSPHandler;
    }

    private static final void apiRoute$lambda$0(ApiAuthConfig $authConfig, RoutingContext ctx) {
        if (ctx.user() != null) {
            $authConfig.getCsrfHandler().handle((Object)ctx);
        } else {
            ctx.next();
        }
    }

    private static final void jsonContentTypeHandler$lambda$2(RoutingContext ctx) {
        ctx.response().putHeader("Content-Type", "application/json");
        ctx.next();
    }
}

