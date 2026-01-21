/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.meta.business.ubaia.chat.ZendeskMessageHandler
 *  com.meta.business.ubaia.partners.MetaAIClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.ubaia.chat;

import com.meta.business.ubaia.chat.ZendeskMessageHandler;
import com.meta.business.ubaia.partners.MetaAIClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ZendeskMessageHandler_Factory
implements Factory<ZendeskMessageHandler> {
    private final Provider<MetaAIClient> aiClientProvider;

    public ZendeskMessageHandler_Factory(Provider<MetaAIClient> aiClientProvider) {
        this.aiClientProvider = aiClientProvider;
    }

    public ZendeskMessageHandler get() {
        return ZendeskMessageHandler_Factory.newInstance((MetaAIClient)this.aiClientProvider.get());
    }

    public static ZendeskMessageHandler_Factory create(Provider<MetaAIClient> aiClientProvider) {
        return new ZendeskMessageHandler_Factory(aiClientProvider);
    }

    public static ZendeskMessageHandler newInstance(MetaAIClient aiClient) {
        return new ZendeskMessageHandler(aiClient);
    }
}

