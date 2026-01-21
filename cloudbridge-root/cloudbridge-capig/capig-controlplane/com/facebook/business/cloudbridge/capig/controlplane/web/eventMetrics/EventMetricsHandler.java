/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.MultiMap
 *  io.vertx.core.http.HttpServerResponse
 *  io.vertx.core.json.Json
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.eventMetrics;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.MultiMap;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.core.json.Json;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0094@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/eventMetrics/EventMetricsHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "(Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class EventMetricsHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    private final Counters counters;

    @Inject
    public EventMetricsHandler(@NotNull Counters counters) {
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        this.counters = counters;
    }

    @Nullable
    protected Object handleCoro(@NotNull RoutingContext ctx, @NotNull Continuation<? super Unit> $completion) {
        MultiMap multiMap = ctx.queryParams();
        String metrics2 = multiMap != null ? multiMap.get("metrics") : null;
        String emptyList = Json.encode((Object)CollectionsKt.emptyList());
        HttpServerResponse response = ctx.response();
        String string = metrics2;
        if (Intrinsics.areEqual((Object)string, (Object)"Domains")) {
            response.setStatusCode(HttpResponseStatus.OK.code()).end(Json.encode((Object)this.counters.readAndResetPixelCategoryDomains()));
        } else if (Intrinsics.areEqual((Object)string, (Object)"EventNameCounter")) {
            response.setStatusCode(HttpResponseStatus.OK.code()).end(Json.encode((Object)this.counters.readAndResetPixelCategoryEventNameCounter()));
        } else {
            response.setStatusCode(HttpResponseStatus.NOT_FOUND.code()).end(emptyList);
        }
        return Unit.INSTANCE;
    }
}

