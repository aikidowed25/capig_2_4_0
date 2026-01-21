/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.jinja.Jinja
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.webhook.mapper;

import com.facebook.business.cloudbridge.dataplane.webhook.mapper.WebhookPayloadMapper;
import com.facebook.business.cloudbridge.jinja.Jinja;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class WebhookPayloadMapper_Factory
implements Factory<WebhookPayloadMapper> {
    private final Provider<Jinja> jinjaEngineProvider;

    public WebhookPayloadMapper_Factory(Provider<Jinja> jinjaEngineProvider) {
        this.jinjaEngineProvider = jinjaEngineProvider;
    }

    public WebhookPayloadMapper get() {
        return WebhookPayloadMapper_Factory.newInstance((Jinja)this.jinjaEngineProvider.get());
    }

    public static WebhookPayloadMapper_Factory create(Provider<Jinja> jinjaEngineProvider) {
        return new WebhookPayloadMapper_Factory(jinjaEngineProvider);
    }

    public static WebhookPayloadMapper newInstance(Jinja jinjaEngine) {
        return new WebhookPayloadMapper(jinjaEngine);
    }
}

