/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.handler.SessionHandler
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.handler;

import com.facebook.business.cloudbridge.controlplane.account.handler.CloudbridgeUserAuthHandler;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.handler.SessionHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0094@\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/handler/RedirectNonAuthHandler;", "Lcom/facebook/business/cloudbridge/controlplane/account/handler/CloudbridgeUserAuthHandler;", "sessionHandler", "Lio/vertx/ext/web/handler/SessionHandler;", "(Lio/vertx/ext/web/handler/SessionHandler;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class RedirectNonAuthHandler
extends CloudbridgeUserAuthHandler {
    public RedirectNonAuthHandler(@NotNull SessionHandler sessionHandler) {
        Intrinsics.checkNotNullParameter((Object)sessionHandler, (String)"sessionHandler");
        super(sessionHandler);
    }

    @Nullable
    protected Object handleCoro(@NotNull RoutingContext ctx, @NotNull Continuation<? super Unit> $completion) {
        if (this.hasUser(ctx)) {
            ctx.next();
        } else {
            this.clearSessionCookie(ctx);
            CloudbridgeUserAuthHandler.sendRedirect$default(this, ctx, null, 1, null);
        }
        return Unit.INSTANCE;
    }
}

