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
package com.facebook.business.cloudbridge.dataplane.webhook.sources;

import com.facebook.business.cloudbridge.dataplane.webhook.GenericWebhookGetHandler;
import com.facebook.business.cloudbridge.dataplane.webhook.GenericWebhookPostHandler;
import com.facebook.business.cloudbridge.dataplane.webhook.SGWWebhookEndpointHandler;
import com.facebook.business.cloudbridge.dataplane.webhook.sources.WebhookEventsPipelineSource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class WebhookEventsPipelineSource_Factory
implements Factory<WebhookEventsPipelineSource> {
    private final Provider<GenericWebhookPostHandler> postHandlerProvider;
    private final Provider<GenericWebhookGetHandler> getHandlerProvider;
    private final Provider<SGWWebhookEndpointHandler> sgwWebhookEndpointHandlerProvider;

    public WebhookEventsPipelineSource_Factory(Provider<GenericWebhookPostHandler> postHandlerProvider, Provider<GenericWebhookGetHandler> getHandlerProvider, Provider<SGWWebhookEndpointHandler> sgwWebhookEndpointHandlerProvider) {
        this.postHandlerProvider = postHandlerProvider;
        this.getHandlerProvider = getHandlerProvider;
        this.sgwWebhookEndpointHandlerProvider = sgwWebhookEndpointHandlerProvider;
    }

    public WebhookEventsPipelineSource get() {
        return WebhookEventsPipelineSource_Factory.newInstance((GenericWebhookPostHandler)((Object)this.postHandlerProvider.get()), (GenericWebhookGetHandler)((Object)this.getHandlerProvider.get()), (SGWWebhookEndpointHandler)((Object)this.sgwWebhookEndpointHandlerProvider.get()));
    }

    public static WebhookEventsPipelineSource_Factory create(Provider<GenericWebhookPostHandler> postHandlerProvider, Provider<GenericWebhookGetHandler> getHandlerProvider, Provider<SGWWebhookEndpointHandler> sgwWebhookEndpointHandlerProvider) {
        return new WebhookEventsPipelineSource_Factory(postHandlerProvider, getHandlerProvider, sgwWebhookEndpointHandlerProvider);
    }

    public static WebhookEventsPipelineSource newInstance(GenericWebhookPostHandler postHandler, GenericWebhookGetHandler getHandler, SGWWebhookEndpointHandler sgwWebhookEndpointHandler) {
        return new WebhookEventsPipelineSource(postHandler, getHandler, sgwWebhookEndpointHandler);
    }
}

