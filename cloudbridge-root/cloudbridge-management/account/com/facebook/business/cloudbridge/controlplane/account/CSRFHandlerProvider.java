/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.Vertx
 *  io.vertx.ext.web.handler.CSRFHandler
 *  io.vertx.ext.web.handler.InputTrustHandler
 *  javax.inject.Inject
 *  javax.inject.Named
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.controlplane.account;

import io.vertx.core.Vertx;
import io.vertx.ext.web.handler.CSRFHandler;
import io.vertx.ext.web.handler.InputTrustHandler;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/CSRFHandlerProvider;", "", "vertx", "Lio/vertx/core/Vertx;", "appSecret", "", "(Lio/vertx/core/Vertx;Ljava/lang/String;)V", "createCSRFHandler", "Lio/vertx/ext/web/handler/InputTrustHandler;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class CSRFHandlerProvider {
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final String appSecret;

    @Inject
    public CSRFHandlerProvider(@NotNull Vertx vertx, @Named(value="app secret") @NotNull String appSecret) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)appSecret, (String)"appSecret");
        this.vertx = vertx;
        this.appSecret = appSecret;
    }

    @NotNull
    public final InputTrustHandler createCSRFHandler() {
        CSRFHandler cSRFHandler = CSRFHandler.create((Vertx)this.vertx, (String)this.appSecret);
        Intrinsics.checkNotNullExpressionValue((Object)cSRFHandler, (String)"create(...)");
        return (InputTrustHandler)cSRFHandler;
    }
}

