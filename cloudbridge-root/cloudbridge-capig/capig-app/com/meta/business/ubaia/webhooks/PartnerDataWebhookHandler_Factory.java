/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.meta.business.ubaia.partners.GenericPartnerClient
 *  com.meta.business.ubaia.webhooks.PartnerDataWebhookHandler
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.ubaia.webhooks;

import com.meta.business.ubaia.partners.GenericPartnerClient;
import com.meta.business.ubaia.webhooks.PartnerDataWebhookHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PartnerDataWebhookHandler_Factory
implements Factory<PartnerDataWebhookHandler> {
    private final Provider<GenericPartnerClient> partnerClientProvider;

    public PartnerDataWebhookHandler_Factory(Provider<GenericPartnerClient> partnerClientProvider) {
        this.partnerClientProvider = partnerClientProvider;
    }

    public PartnerDataWebhookHandler get() {
        return PartnerDataWebhookHandler_Factory.newInstance((GenericPartnerClient)this.partnerClientProvider.get());
    }

    public static PartnerDataWebhookHandler_Factory create(Provider<GenericPartnerClient> partnerClientProvider) {
        return new PartnerDataWebhookHandler_Factory(partnerClientProvider);
    }

    public static PartnerDataWebhookHandler newInstance(GenericPartnerClient partnerClient) {
        return new PartnerDataWebhookHandler(partnerClient);
    }
}

