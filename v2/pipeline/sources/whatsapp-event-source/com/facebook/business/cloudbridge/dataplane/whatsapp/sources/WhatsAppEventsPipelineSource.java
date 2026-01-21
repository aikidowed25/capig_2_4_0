/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.pipeline.api.PipelineSource
 *  com.facebook.business.pipeline.api.PipelineSource$DefaultImpls
 *  io.vertx.core.Handler
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.whatsapp.sources;

import com.facebook.business.cloudbridge.dataplane.whatsapp.GatewayWhatsAppWebhookGetHandler;
import com.facebook.business.cloudbridge.dataplane.whatsapp.GatewayWhatsAppWebhookPostHandler;
import com.facebook.business.pipeline.api.PipelineSource;
import io.vertx.core.Handler;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/sources/WhatsAppEventsPipelineSource;", "Lcom/facebook/business/pipeline/api/PipelineSource;", "postHandler", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/GatewayWhatsAppWebhookPostHandler;", "getHandler", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/GatewayWhatsAppWebhookGetHandler;", "(Lcom/facebook/business/cloudbridge/dataplane/whatsapp/GatewayWhatsAppWebhookPostHandler;Lcom/facebook/business/cloudbridge/dataplane/whatsapp/GatewayWhatsAppWebhookGetHandler;)V", "addRoutes", "", "router", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "(Lio/vertx/ext/web/openapi/router/RouterBuilder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
public final class WhatsAppEventsPipelineSource
implements PipelineSource {
    @NotNull
    private final GatewayWhatsAppWebhookPostHandler postHandler;
    @NotNull
    private final GatewayWhatsAppWebhookGetHandler getHandler;

    @Inject
    public WhatsAppEventsPipelineSource(@NotNull GatewayWhatsAppWebhookPostHandler postHandler, @NotNull GatewayWhatsAppWebhookGetHandler getHandler) {
        Intrinsics.checkNotNullParameter((Object)((Object)postHandler), (String)"postHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)getHandler), (String)"getHandler");
        this.postHandler = postHandler;
        this.getHandler = getHandler;
    }

    @Nullable
    public Object start(@NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object addRoutes(@NotNull RouterBuilder router, @NotNull Continuation<? super Unit> $completion) {
        router.getRoute("postWhatsAppEvents").addHandler((Handler)this.postHandler);
        router.getRoute("getWhatsAppEvents").addHandler((Handler)this.getHandler);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PipelineSource.DefaultImpls.stop((PipelineSource)this, $completion);
    }
}

