/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.config;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigDaoDebugService;
import com.facebook.business.cloudbridge.hub.graphql.mutators.config.PartnerConfigObjectMutations;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PartnerConfigObjectMutations_Factory
implements Factory<PartnerConfigObjectMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ConfigDaoDebugService> configShellProvider;

    public PartnerConfigObjectMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDaoDebugService> configShellProvider) {
        this.scopesProvider = scopesProvider;
        this.configShellProvider = configShellProvider;
    }

    public PartnerConfigObjectMutations get() {
        return PartnerConfigObjectMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ConfigDaoDebugService)this.configShellProvider.get());
    }

    public static PartnerConfigObjectMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDaoDebugService> configShellProvider) {
        return new PartnerConfigObjectMutations_Factory(scopesProvider, configShellProvider);
    }

    public static PartnerConfigObjectMutations newInstance(CloudBridgeScopes scopes, ConfigDaoDebugService configShell) {
        return new PartnerConfigObjectMutations(scopes, configShell);
    }
}

