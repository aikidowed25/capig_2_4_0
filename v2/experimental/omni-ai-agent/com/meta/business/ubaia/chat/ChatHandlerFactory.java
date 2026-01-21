/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.ubaia.chat;

import com.meta.business.ubaia.chat.ChatMessageHandler;
import com.meta.business.ubaia.chat.UnknownMessageHandler;
import com.meta.business.ubaia.chat.ZendeskMessageHandler;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/meta/business/ubaia/chat/ChatHandlerFactory;", "", "zendeskMessageHandler", "Lcom/meta/business/ubaia/chat/ZendeskMessageHandler;", "unknownMessageHandler", "Lcom/meta/business/ubaia/chat/UnknownMessageHandler;", "(Lcom/meta/business/ubaia/chat/ZendeskMessageHandler;Lcom/meta/business/ubaia/chat/UnknownMessageHandler;)V", "getChatHandler", "Lcom/meta/business/ubaia/chat/ChatMessageHandler;", "partner", "", "signals.cloudbridge.v2.experimental.omni-ai-agent.jar-java17"})
public final class ChatHandlerFactory {
    @NotNull
    private final ZendeskMessageHandler zendeskMessageHandler;
    @NotNull
    private final UnknownMessageHandler unknownMessageHandler;

    @Inject
    public ChatHandlerFactory(@NotNull ZendeskMessageHandler zendeskMessageHandler, @NotNull UnknownMessageHandler unknownMessageHandler) {
        Intrinsics.checkNotNullParameter((Object)zendeskMessageHandler, (String)"zendeskMessageHandler");
        Intrinsics.checkNotNullParameter((Object)unknownMessageHandler, (String)"unknownMessageHandler");
        this.zendeskMessageHandler = zendeskMessageHandler;
        this.unknownMessageHandler = unknownMessageHandler;
    }

    @NotNull
    public final ChatMessageHandler getChatHandler(@Nullable String partner) {
        return Intrinsics.areEqual((Object)partner, (Object)"ZENDESK") ? (ChatMessageHandler)this.zendeskMessageHandler : (ChatMessageHandler)this.unknownMessageHandler;
    }
}

