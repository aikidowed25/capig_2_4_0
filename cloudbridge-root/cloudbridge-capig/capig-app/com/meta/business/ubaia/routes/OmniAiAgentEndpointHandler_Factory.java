/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.meta.business.ubaia.routes.OmniAiAgentEndpointHandler
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.ubaia.routes;

import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.meta.business.ubaia.routes.OmniAiAgentEndpointHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class OmniAiAgentEndpointHandler_Factory
implements Factory<OmniAiAgentEndpointHandler> {
    private final Provider<CloudbridgeFlags> cbFlagsProvider;

    public OmniAiAgentEndpointHandler_Factory(Provider<CloudbridgeFlags> cbFlagsProvider) {
        this.cbFlagsProvider = cbFlagsProvider;
    }

    public OmniAiAgentEndpointHandler get() {
        return OmniAiAgentEndpointHandler_Factory.newInstance((CloudbridgeFlags)this.cbFlagsProvider.get());
    }

    public static OmniAiAgentEndpointHandler_Factory create(Provider<CloudbridgeFlags> cbFlagsProvider) {
        return new OmniAiAgentEndpointHandler_Factory(cbFlagsProvider);
    }

    public static OmniAiAgentEndpointHandler newInstance(CloudbridgeFlags cbFlags) {
        return new OmniAiAgentEndpointHandler(cbFlags);
    }
}

