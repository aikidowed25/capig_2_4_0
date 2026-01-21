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
package com.facebook.business.cloudbridge.dataplane.webhook.sources;

import com.facebook.business.cloudbridge.dataplane.webhook.GenericWebhookGetHandler;
import com.facebook.business.cloudbridge.dataplane.webhook.GenericWebhookPostHandler;
import com.facebook.business.cloudbridge.dataplane.webhook.SGWWebhookEndpointHandler;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/webhook/sources/WebhookEventsPipelineSource;", "Lcom/facebook/business/pipeline/api/PipelineSource;", "postHandler", "Lcom/facebook/business/cloudbridge/dataplane/webhook/GenericWebhookPostHandler;", "getHandler", "Lcom/facebook/business/cloudbridge/dataplane/webhook/GenericWebhookGetHandler;", "sgwWebhookEndpointHandler", "Lcom/facebook/business/cloudbridge/dataplane/webhook/SGWWebhookEndpointHandler;", "(Lcom/facebook/business/cloudbridge/dataplane/webhook/GenericWebhookPostHandler;Lcom/facebook/business/cloudbridge/dataplane/webhook/GenericWebhookGetHandler;Lcom/facebook/business/cloudbridge/dataplane/webhook/SGWWebhookEndpointHandler;)V", "addRoutes", "", "router", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "(Lio/vertx/ext/web/openapi/router/RouterBuilder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.sources.webhook-event-source.jar-java17"})
public final class WebhookEventsPipelineSource
implements PipelineSource {
    @NotNull
    private final GenericWebhookPostHandler postHandler;
    @NotNull
    private final GenericWebhookGetHandler getHandler;
    @NotNull
    private final SGWWebhookEndpointHandler sgwWebhookEndpointHandler;

    @Inject
    public WebhookEventsPipelineSource(@NotNull GenericWebhookPostHandler postHandler, @NotNull GenericWebhookGetHandler getHandler, @NotNull SGWWebhookEndpointHandler sgwWebhookEndpointHandler) {
        Intrinsics.checkNotNullParameter((Object)((Object)postHandler), (String)"postHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)getHandler), (String)"getHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)sgwWebhookEndpointHandler), (String)"sgwWebhookEndpointHandler");
        this.postHandler = postHandler;
        this.getHandler = getHandler;
        this.sgwWebhookEndpointHandler = sgwWebhookEndpointHandler;
    }

    @Nullable
    public Object start(@NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object addRoutes(@NotNull RouterBuilder router, @NotNull Continuation<? super Unit> $completion) {
        router.getRoute("postWebhookEvents").addHandler((Handler)this.sgwWebhookEndpointHandler).addHandler((Handler)this.postHandler);
        router.getRoute("getWebhookEvents").addHandler((Handler)this.sgwWebhookEndpointHandler).addHandler((Handler)this.getHandler);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PipelineSource.DefaultImpls.stop((PipelineSource)this, $completion);
    }
}

