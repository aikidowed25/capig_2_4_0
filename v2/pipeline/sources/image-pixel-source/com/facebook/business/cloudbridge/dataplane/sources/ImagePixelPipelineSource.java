/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.pipeline.api.PipelineSource
 *  com.facebook.business.pipeline.api.PipelineSource$DefaultImpls
 *  com.facebook.business.pipeline.metrics.PipelineSourceMetricsHandler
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
package com.facebook.business.cloudbridge.dataplane.sources;

import com.facebook.business.cloudbridge.dataplane.ImagePixelRequestParamsHandler;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.pipeline.api.PipelineSource;
import com.facebook.business.pipeline.metrics.PipelineSourceMetricsHandler;
import io.vertx.core.Handler;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/ImagePixelPipelineSource;", "Lcom/facebook/business/pipeline/api/PipelineSource;", "handler", "Lcom/facebook/business/cloudbridge/dataplane/ImagePixelRequestParamsHandler;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Lcom/facebook/business/cloudbridge/dataplane/ImagePixelRequestParamsHandler;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "trackingHandler", "Lcom/facebook/business/pipeline/metrics/PipelineSourceMetricsHandler;", "addRoutes", "", "router", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "(Lio/vertx/ext/web/openapi/router/RouterBuilder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.sources.image-pixel-source.jar-java17"})
public final class ImagePixelPipelineSource
implements PipelineSource {
    @NotNull
    private final ImagePixelRequestParamsHandler handler;
    @NotNull
    private final PipelineSourceMetricsHandler trackingHandler;

    @Inject
    public ImagePixelPipelineSource(@NotNull ImagePixelRequestParamsHandler handler, @NotNull CloudbridgeMetrics metrics) {
        Intrinsics.checkNotNullParameter((Object)((Object)handler), (String)"handler");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this.handler = handler;
        this.trackingHandler = new PipelineSourceMetricsHandler("image_pixel", metrics);
    }

    @Nullable
    public Object start(@NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object addRoutes(@NotNull RouterBuilder router, @NotNull Continuation<? super Unit> $completion) {
        router.getRoute("getImagePixel").addHandler((Handler)this.trackingHandler).addHandler((Handler)this.handler);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PipelineSource.DefaultImpls.stop((PipelineSource)this, $completion);
    }
}

