/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.StopDomainManagementCronJobsMutations;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class StopDomainManagementCronJobsMutations_Factory
implements Factory<StopDomainManagementCronJobsMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AuthManager> authManagerProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public StopDomainManagementCronJobsMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthManager> authManagerProvider, Provider<ConfigDao> configDaoProvider) {
        this.scopesProvider = scopesProvider;
        this.authManagerProvider = authManagerProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public StopDomainManagementCronJobsMutations get() {
        return StopDomainManagementCronJobsMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AuthManager)this.authManagerProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static StopDomainManagementCronJobsMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthManager> authManagerProvider, Provider<ConfigDao> configDaoProvider) {
        return new StopDomainManagementCronJobsMutations_Factory(scopesProvider, authManagerProvider, configDaoProvider);
    }

    public static StopDomainManagementCronJobsMutations newInstance(CloudBridgeScopes scopes, AuthManager authManager, ConfigDao configDao) {
        return new StopDomainManagementCronJobsMutations(scopes, authManager, configDao);
    }
}

