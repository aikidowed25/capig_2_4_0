/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.ubaia.chat;

import com.meta.business.ubaia.chat.ChatMessageHandler;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b"}, d2={"Lcom/meta/business/ubaia/chat/UnknownMessageHandler;", "Lcom/meta/business/ubaia/chat/ChatMessageHandler;", "()V", "handleMessage", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.experimental.omni-ai-agent.jar-java17"})
public final class UnknownMessageHandler
implements ChatMessageHandler {
    @Inject
    public UnknownMessageHandler() {
    }

    @Override
    @Nullable
    public Object handleMessage(@NotNull RoutingContext ctx, @NotNull Continuation<? super Unit> $completion) {
        ctx.response().setStatusCode(HttpResponseStatus.BAD_REQUEST.code());
        ctx.end("partner not supported");
        return Unit.INSTANCE;
    }
}

