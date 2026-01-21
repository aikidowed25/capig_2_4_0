/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.whatsapp.sources;

import com.facebook.business.cloudbridge.dataplane.whatsapp.GatewayWhatsAppWebhookGetHandler;
import com.facebook.business.cloudbridge.dataplane.whatsapp.GatewayWhatsAppWebhookPostHandler;
import com.facebook.business.cloudbridge.dataplane.whatsapp.sources.WhatsAppEventsPipelineSource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class WhatsAppEventsPipelineSource_Factory
implements Factory<WhatsAppEventsPipelineSource> {
    private final Provider<GatewayWhatsAppWebhookPostHandler> postHandlerProvider;
    private final Provider<GatewayWhatsAppWebhookGetHandler> getHandlerProvider;

    public WhatsAppEventsPipelineSource_Factory(Provider<GatewayWhatsAppWebhookPostHandler> postHandlerProvider, Provider<GatewayWhatsAppWebhookGetHandler> getHandlerProvider) {
        this.postHandlerProvider = postHandlerProvider;
        this.getHandlerProvider = getHandlerProvider;
    }

    public WhatsAppEventsPipelineSource get() {
        return WhatsAppEventsPipelineSource_Factory.newInstance((GatewayWhatsAppWebhookPostHandler)((Object)this.postHandlerProvider.get()), (GatewayWhatsAppWebhookGetHandler)((Object)this.getHandlerProvider.get()));
    }

    public static WhatsAppEventsPipelineSource_Factory create(Provider<GatewayWhatsAppWebhookPostHandler> postHandlerProvider, Provider<GatewayWhatsAppWebhookGetHandler> getHandlerProvider) {
        return new WhatsAppEventsPipelineSource_Factory(postHandlerProvider, getHandlerProvider);
    }

    public static WhatsAppEventsPipelineSource newInstance(GatewayWhatsAppWebhookPostHandler postHandler, GatewayWhatsAppWebhookGetHandler getHandler) {
        return new WhatsAppEventsPipelineSource(postHandler, getHandler);
    }
}

