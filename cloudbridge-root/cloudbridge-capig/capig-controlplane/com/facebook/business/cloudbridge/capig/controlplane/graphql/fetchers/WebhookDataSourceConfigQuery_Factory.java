/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.WebhookDataSourceConfigQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class WebhookDataSourceConfigQuery_Factory
implements Factory<WebhookDataSourceConfigQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<GenericWebhookManager> genericWebhookManagerProvider;

    public WebhookDataSourceConfigQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<GenericWebhookManager> genericWebhookManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.genericWebhookManagerProvider = genericWebhookManagerProvider;
    }

    public WebhookDataSourceConfigQuery get() {
        return WebhookDataSourceConfigQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (GenericWebhookManager)this.genericWebhookManagerProvider.get());
    }

    public static WebhookDataSourceConfigQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<GenericWebhookManager> genericWebhookManagerProvider) {
        return new WebhookDataSourceConfigQuery_Factory(scopesProvider, genericWebhookManagerProvider);
    }

    public static WebhookDataSourceConfigQuery newInstance(CloudBridgeScopes scopes, GenericWebhookManager genericWebhookManager) {
        return new WebhookDataSourceConfigQuery(scopes, genericWebhookManager);
    }
}

