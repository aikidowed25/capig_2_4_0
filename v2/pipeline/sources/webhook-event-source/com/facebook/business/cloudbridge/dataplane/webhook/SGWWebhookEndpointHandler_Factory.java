/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.webhook;

import com.facebook.business.cloudbridge.dataplane.webhook.SGWWebhookEndpointHandler;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SGWWebhookEndpointHandler_Factory
implements Factory<SGWWebhookEndpointHandler> {
    private final Provider<CloudbridgeFlags> cbFlagsProvider;

    public SGWWebhookEndpointHandler_Factory(Provider<CloudbridgeFlags> cbFlagsProvider) {
        this.cbFlagsProvider = cbFlagsProvider;
    }

    public SGWWebhookEndpointHandler get() {
        return SGWWebhookEndpointHandler_Factory.newInstance((CloudbridgeFlags)this.cbFlagsProvider.get());
    }

    public static SGWWebhookEndpointHandler_Factory create(Provider<CloudbridgeFlags> cbFlagsProvider) {
        return new SGWWebhookEndpointHandler_Factory(cbFlagsProvider);
    }

    public static SGWWebhookEndpointHandler newInstance(CloudbridgeFlags cbFlags) {
        return new SGWWebhookEndpointHandler(cbFlags);
    }
}

