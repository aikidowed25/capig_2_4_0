/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.ubaia.webhooks;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.meta.business.ubaia.chat.ChatHandlerFactory;
import io.vertx.ext.web.RoutingContext;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0094@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/meta/business/ubaia/webhooks/ChatWebhookHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "chatHandlerFactory", "Lcom/meta/business/ubaia/chat/ChatHandlerFactory;", "(Lcom/meta/business/ubaia/chat/ChatHandlerFactory;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.experimental.omni-ai-agent.jar-java17"})
public final class ChatWebhookHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    private final ChatHandlerFactory chatHandlerFactory;

    @Inject
    public ChatWebhookHandler(@NotNull ChatHandlerFactory chatHandlerFactory) {
        Intrinsics.checkNotNullParameter((Object)chatHandlerFactory, (String)"chatHandlerFactory");
        this.chatHandlerFactory = chatHandlerFactory;
    }

    @Nullable
    protected Object handleCoro(@NotNull RoutingContext ctx, @NotNull Continuation<? super Unit> $completion) {
        String string;
        String string2 = ctx.pathParam("partner");
        if (string2 != null) {
            String string3 = string2.toUpperCase(Locale.ROOT);
            string = string3;
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toUpperCase(...)");
        } else {
            string = null;
        }
        String partner = string;
        Object object = this.chatHandlerFactory.getChatHandler(partner).handleMessage(ctx, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }
}

