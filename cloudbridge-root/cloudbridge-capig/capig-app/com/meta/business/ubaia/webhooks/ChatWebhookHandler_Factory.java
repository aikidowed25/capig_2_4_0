/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.meta.business.ubaia.chat.ChatHandlerFactory
 *  com.meta.business.ubaia.webhooks.ChatWebhookHandler
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.ubaia.webhooks;

import com.meta.business.ubaia.chat.ChatHandlerFactory;
import com.meta.business.ubaia.webhooks.ChatWebhookHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ChatWebhookHandler_Factory
implements Factory<ChatWebhookHandler> {
    private final Provider<ChatHandlerFactory> chatHandlerFactoryProvider;

    public ChatWebhookHandler_Factory(Provider<ChatHandlerFactory> chatHandlerFactoryProvider) {
        this.chatHandlerFactoryProvider = chatHandlerFactoryProvider;
    }

    public ChatWebhookHandler get() {
        return ChatWebhookHandler_Factory.newInstance((ChatHandlerFactory)this.chatHandlerFactoryProvider.get());
    }

    public static ChatWebhookHandler_Factory create(Provider<ChatHandlerFactory> chatHandlerFactoryProvider) {
        return new ChatWebhookHandler_Factory(chatHandlerFactoryProvider);
    }

    public static ChatWebhookHandler newInstance(ChatHandlerFactory chatHandlerFactory) {
        return new ChatWebhookHandler(chatHandlerFactory);
    }
}

