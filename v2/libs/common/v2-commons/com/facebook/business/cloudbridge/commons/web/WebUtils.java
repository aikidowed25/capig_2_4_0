/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.handler.codec.http.HttpStatusClass
 *  io.vertx.core.http.HttpHeaders
 *  io.vertx.core.http.HttpServerResponse
 *  io.vertx.ext.web.Router
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.web;

import io.netty.handler.codec.http.HttpStatusClass;
import io.vertx.core.http.HttpHeaders;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ*\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\n\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/WebUtils;", "", "()V", "addXFrameOptionsHeaderWithSameOrigin", "", "router", "Lio/vertx/ext/web/Router;", "isSuccessResponse", "", "code", "", "redirectTo", "context", "Lio/vertx/ext/web/RoutingContext;", "url", "", "msg", "httpStatus", "HttpStatus", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class WebUtils {
    @NotNull
    public static final WebUtils INSTANCE = new WebUtils();

    private WebUtils() {
    }

    public final void redirectTo(@NotNull RoutingContext context, @NotNull String url, @NotNull String msg, int httpStatus) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        Intrinsics.checkNotNullParameter((Object)msg, (String)"msg");
        context.response().setStatusCode(httpStatus).putHeader(HttpHeaders.CONTENT_TYPE, (CharSequence)"text/html; charset=utf-8").putHeader("X-Content-Type-Options", "nosniff").putHeader(HttpHeaders.CACHE_CONTROL, (CharSequence)"no-store").putHeader(HttpHeaders.LOCATION, (CharSequence)url).end(msg);
    }

    public static /* synthetic */ void redirectTo$default(WebUtils webUtils, RoutingContext routingContext, String string, String string2, int n, int n2, Object object) {
        if ((n2 & 4) != 0) {
            string2 = "";
        }
        if ((n2 & 8) != 0) {
            n = 302;
        }
        webUtils.redirectTo(routingContext, string, string2, n);
    }

    public final boolean isSuccessResponse(int code) {
        return HttpStatusClass.SUCCESS.contains(code);
    }

    public final void addXFrameOptionsHeaderWithSameOrigin(@NotNull Router router) {
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        router.route().handler(WebUtils::addXFrameOptionsHeaderWithSameOrigin$lambda$0);
    }

    private static final void addXFrameOptionsHeaderWithSameOrigin$lambda$0(RoutingContext routingContext) {
        Intrinsics.checkNotNullParameter((Object)routingContext, (String)"routingContext");
        HttpServerResponse response = routingContext.response();
        response.putHeader("X-Frame-Options", "SAMEORIGIN");
        routingContext.next();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/WebUtils$HttpStatus;", "", "()V", "BAD_REQUEST", "", "FORBIDDEN", "FOUND", "NOT_FOUND", "OK", "SERVER_ERROR", "TEMPORARY_REDIRECT", "UNAUTHORIZED", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
    public static final class HttpStatus {
        @NotNull
        public static final HttpStatus INSTANCE = new HttpStatus();
        public static final int OK = 200;
        public static final int FOUND = 302;
        public static final int TEMPORARY_REDIRECT = 307;
        public static final int NOT_FOUND = 404;
        public static final int UNAUTHORIZED = 401;
        public static final int FORBIDDEN = 403;
        public static final int BAD_REQUEST = 400;
        public static final int SERVER_ERROR = 500;

        private HttpStatus() {
        }
    }
}

