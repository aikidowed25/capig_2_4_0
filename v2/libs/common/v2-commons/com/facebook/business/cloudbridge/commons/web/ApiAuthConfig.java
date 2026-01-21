/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.Handler
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.handler.InputTrustHandler
 *  io.vertx.ext.web.handler.SessionHandler
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.web.AuthConfig;
import io.vertx.core.Handler;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.handler.InputTrustHandler;
import io.vertx.ext.web.handler.SessionHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\tH\u00c6\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/ApiAuthConfig;", "Lcom/facebook/business/cloudbridge/commons/web/AuthConfig;", "sessionHandler", "Lio/vertx/ext/web/handler/SessionHandler;", "authHandlers", "", "Lio/vertx/core/Handler;", "Lio/vertx/ext/web/RoutingContext;", "csrfHandler", "Lio/vertx/ext/web/handler/InputTrustHandler;", "(Lio/vertx/ext/web/handler/SessionHandler;Ljava/util/List;Lio/vertx/ext/web/handler/InputTrustHandler;)V", "getAuthHandlers", "()Ljava/util/List;", "getCsrfHandler", "()Lio/vertx/ext/web/handler/InputTrustHandler;", "getSessionHandler", "()Lio/vertx/ext/web/handler/SessionHandler;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class ApiAuthConfig
implements AuthConfig {
    @NotNull
    private final SessionHandler sessionHandler;
    @NotNull
    private final List<Handler<RoutingContext>> authHandlers;
    @NotNull
    private final InputTrustHandler csrfHandler;

    public ApiAuthConfig(@NotNull SessionHandler sessionHandler, @NotNull List<? extends Handler<RoutingContext>> authHandlers, @NotNull InputTrustHandler csrfHandler) {
        Intrinsics.checkNotNullParameter((Object)sessionHandler, (String)"sessionHandler");
        Intrinsics.checkNotNullParameter(authHandlers, (String)"authHandlers");
        Intrinsics.checkNotNullParameter((Object)csrfHandler, (String)"csrfHandler");
        this.sessionHandler = sessionHandler;
        this.authHandlers = authHandlers;
        this.csrfHandler = csrfHandler;
    }

    @NotNull
    public final SessionHandler getSessionHandler() {
        return this.sessionHandler;
    }

    @NotNull
    public final List<Handler<RoutingContext>> getAuthHandlers() {
        return this.authHandlers;
    }

    @NotNull
    public final InputTrustHandler getCsrfHandler() {
        return this.csrfHandler;
    }

    @NotNull
    public final SessionHandler component1() {
        return this.sessionHandler;
    }

    @NotNull
    public final List<Handler<RoutingContext>> component2() {
        return this.authHandlers;
    }

    @NotNull
    public final InputTrustHandler component3() {
        return this.csrfHandler;
    }

    @NotNull
    public final ApiAuthConfig copy(@NotNull SessionHandler sessionHandler, @NotNull List<? extends Handler<RoutingContext>> authHandlers, @NotNull InputTrustHandler csrfHandler) {
        Intrinsics.checkNotNullParameter((Object)sessionHandler, (String)"sessionHandler");
        Intrinsics.checkNotNullParameter(authHandlers, (String)"authHandlers");
        Intrinsics.checkNotNullParameter((Object)csrfHandler, (String)"csrfHandler");
        return new ApiAuthConfig(sessionHandler, authHandlers, csrfHandler);
    }

    public static /* synthetic */ ApiAuthConfig copy$default(ApiAuthConfig apiAuthConfig, SessionHandler sessionHandler, List list, InputTrustHandler inputTrustHandler, int n, Object object) {
        if ((n & 1) != 0) {
            sessionHandler = apiAuthConfig.sessionHandler;
        }
        if ((n & 2) != 0) {
            list = apiAuthConfig.authHandlers;
        }
        if ((n & 4) != 0) {
            inputTrustHandler = apiAuthConfig.csrfHandler;
        }
        return apiAuthConfig.copy(sessionHandler, list, inputTrustHandler);
    }

    @NotNull
    public String toString() {
        return "ApiAuthConfig(sessionHandler=" + this.sessionHandler + ", authHandlers=" + this.authHandlers + ", csrfHandler=" + this.csrfHandler + ")";
    }

    public int hashCode() {
        int result = this.sessionHandler.hashCode();
        result = result * 31 + ((Object)this.authHandlers).hashCode();
        result = result * 31 + this.csrfHandler.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiAuthConfig)) {
            return false;
        }
        ApiAuthConfig apiAuthConfig = (ApiAuthConfig)other;
        if (!Intrinsics.areEqual((Object)this.sessionHandler, (Object)apiAuthConfig.sessionHandler)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.authHandlers, apiAuthConfig.authHandlers)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.csrfHandler, (Object)apiAuthConfig.csrfHandler);
    }
}

