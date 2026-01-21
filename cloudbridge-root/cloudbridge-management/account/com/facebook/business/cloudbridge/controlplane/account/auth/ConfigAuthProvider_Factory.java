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
package com.facebook.business.cloudbridge.controlplane.account.auth;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.auth.ConfigAuthProvider;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ConfigAuthProvider_Factory
implements Factory<ConfigAuthProvider> {
    private final Provider<CloudBridgeScopes> cloudBridgeScopesProvider;
    private final Provider<AccountManagementService> accountManagementServiceProvider;

    public ConfigAuthProvider_Factory(Provider<CloudBridgeScopes> cloudBridgeScopesProvider, Provider<AccountManagementService> accountManagementServiceProvider) {
        this.cloudBridgeScopesProvider = cloudBridgeScopesProvider;
        this.accountManagementServiceProvider = accountManagementServiceProvider;
    }

    public ConfigAuthProvider get() {
        return ConfigAuthProvider_Factory.newInstance((CloudBridgeScopes)this.cloudBridgeScopesProvider.get(), (AccountManagementService)this.accountManagementServiceProvider.get());
    }

    public static ConfigAuthProvider_Factory create(Provider<CloudBridgeScopes> cloudBridgeScopesProvider, Provider<AccountManagementService> accountManagementServiceProvider) {
        return new ConfigAuthProvider_Factory(cloudBridgeScopesProvider, accountManagementServiceProvider);
    }

    public static ConfigAuthProvider newInstance(CloudBridgeScopes cloudBridgeScopes, AccountManagementService accountManagementService) {
        return new ConfigAuthProvider(cloudBridgeScopes, accountManagementService);
    }
}

