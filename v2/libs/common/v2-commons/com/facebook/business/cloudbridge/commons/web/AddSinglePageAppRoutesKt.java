/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.Handler
 *  io.vertx.core.http.HttpHeaders
 *  io.vertx.ext.web.Router
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.handler.StaticHandler
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.web;

import io.vertx.core.Handler;
import io.vertx.core.http.HttpHeaders;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.handler.StaticHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u00a8\u0006\u0005"}, d2={"addSinglePageAppRoutes", "Lio/vertx/ext/web/Router;", "entryPointURI", "", "webResourcesRoot", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class AddSinglePageAppRoutesKt {
    @NotNull
    public static final Router addSinglePageAppRoutes(@NotNull Router $this$addSinglePageAppRoutes, @NotNull String entryPointURI, @NotNull String webResourcesRoot) {
        Intrinsics.checkNotNullParameter((Object)$this$addSinglePageAppRoutes, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)entryPointURI, (String)"entryPointURI");
        Intrinsics.checkNotNullParameter((Object)webResourcesRoot, (String)"webResourcesRoot");
        Handler noCacheHandler = AddSinglePageAppRoutesKt::addSinglePageAppRoutes$lambda$0;
        $this$addSinglePageAppRoutes.route().handler((Handler)StaticHandler.create((String)webResourcesRoot).setCachingEnabled(false).setEnableFSTuning(false)).handler(noCacheHandler);
        $this$addSinglePageAppRoutes.route(entryPointURI).handler(arg_0 -> AddSinglePageAppRoutesKt.addSinglePageAppRoutes$lambda$1(webResourcesRoot, arg_0));
        $this$addSinglePageAppRoutes.route().handler(arg_0 -> AddSinglePageAppRoutesKt.addSinglePageAppRoutes$lambda$2(entryPointURI, arg_0));
        return $this$addSinglePageAppRoutes;
    }

    private static final void addSinglePageAppRoutes$lambda$0(RoutingContext ctx) {
        ctx.response().putHeader(HttpHeaders.CACHE_CONTROL, (CharSequence)"no-store");
        ctx.next();
    }

    private static final void addSinglePageAppRoutes$lambda$1(String $webResourcesRoot, RoutingContext ctx) {
        ctx.response().putHeader(HttpHeaders.CONTENT_TYPE, (CharSequence)"text/html").putHeader(HttpHeaders.CACHE_CONTROL, (CharSequence)"no-store").sendFile($webResourcesRoot + "/index.html");
    }

    private static final void addSinglePageAppRoutes$lambda$2(String $entryPointURI, RoutingContext ctx) {
        if (!Intrinsics.areEqual((Object)ctx.request().path(), (Object)$entryPointURI)) {
            ctx.reroute($entryPointURI);
        } else {
            ctx.next();
        }
    }
}

