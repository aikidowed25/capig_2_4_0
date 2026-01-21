/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.GatewayWhatsAppManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.WhatsAppDataSourceConfigQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.GatewayWhatsAppManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class WhatsAppDataSourceConfigQuery_Factory
implements Factory<WhatsAppDataSourceConfigQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<GatewayWhatsAppManager> whatsAppManagerProvider;

    public WhatsAppDataSourceConfigQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<GatewayWhatsAppManager> whatsAppManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.whatsAppManagerProvider = whatsAppManagerProvider;
    }

    public WhatsAppDataSourceConfigQuery get() {
        return WhatsAppDataSourceConfigQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (GatewayWhatsAppManager)this.whatsAppManagerProvider.get());
    }

    public static WhatsAppDataSourceConfigQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<GatewayWhatsAppManager> whatsAppManagerProvider) {
        return new WhatsAppDataSourceConfigQuery_Factory(scopesProvider, whatsAppManagerProvider);
    }

    public static WhatsAppDataSourceConfigQuery newInstance(CloudBridgeScopes scopes, GatewayWhatsAppManager whatsAppManager) {
        return new WhatsAppDataSourceConfigQuery(scopes, whatsAppManager);
    }
}

