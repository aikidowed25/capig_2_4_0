/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.meta.business.ubaia.chat.ChatHandlerFactory
 *  com.meta.business.ubaia.chat.UnknownMessageHandler
 *  com.meta.business.ubaia.chat.ZendeskMessageHandler
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.ubaia.chat;

import com.meta.business.ubaia.chat.ChatHandlerFactory;
import com.meta.business.ubaia.chat.UnknownMessageHandler;
import com.meta.business.ubaia.chat.ZendeskMessageHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ChatHandlerFactory_Factory
implements Factory<ChatHandlerFactory> {
    private final Provider<ZendeskMessageHandler> zendeskMessageHandlerProvider;
    private final Provider<UnknownMessageHandler> unknownMessageHandlerProvider;

    public ChatHandlerFactory_Factory(Provider<ZendeskMessageHandler> zendeskMessageHandlerProvider, Provider<UnknownMessageHandler> unknownMessageHandlerProvider) {
        this.zendeskMessageHandlerProvider = zendeskMessageHandlerProvider;
        this.unknownMessageHandlerProvider = unknownMessageHandlerProvider;
    }

    public ChatHandlerFactory get() {
        return ChatHandlerFactory_Factory.newInstance((ZendeskMessageHandler)this.zendeskMessageHandlerProvider.get(), (UnknownMessageHandler)this.unknownMessageHandlerProvider.get());
    }

    public static ChatHandlerFactory_Factory create(Provider<ZendeskMessageHandler> zendeskMessageHandlerProvider, Provider<UnknownMessageHandler> unknownMessageHandlerProvider) {
        return new ChatHandlerFactory_Factory(zendeskMessageHandlerProvider, unknownMessageHandlerProvider);
    }

    public static ChatHandlerFactory newInstance(ZendeskMessageHandler zendeskMessageHandler, UnknownMessageHandler unknownMessageHandler) {
        return new ChatHandlerFactory(zendeskMessageHandler, unknownMessageHandler);
    }
}

