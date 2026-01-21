/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0094@\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/DataSourceIdPayloadParamHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "()V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
public final class DataSourceIdPayloadParamHandler
extends AbstractCoroutineRouteHandler {
    @Inject
    public DataSourceIdPayloadParamHandler() {
    }

    @Nullable
    protected Object handleCoro(@NotNull RoutingContext ctx, @NotNull Continuation<? super Unit> $completion) {
        String datasetId = ctx.body().asJsonObject().getString("id");
        if (datasetId == null) {
            ctx.response().setStatusCode(HttpResponseStatus.NOT_ACCEPTABLE.code()).end(JsonObject.of((String)"success", (Object)"false").toString());
        }
        ctx.put("cb-data-source-id", (Object)datasetId);
        ctx.next();
        return Unit.INSTANCE;
    }
}

