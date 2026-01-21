/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.backup;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.mutators.backup.AutomaticBackupConsentMutations;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AutomaticBackupConsentMutations_Factory
implements Factory<AutomaticBackupConsentMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public AutomaticBackupConsentMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public AutomaticBackupConsentMutations get() {
        return AutomaticBackupConsentMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static AutomaticBackupConsentMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider) {
        return new AutomaticBackupConsentMutations_Factory(scopesProvider, configDaoProvider);
    }

    public static AutomaticBackupConsentMutations newInstance(CloudBridgeScopes scopes, ConfigDao configDao) {
        return new AutomaticBackupConsentMutations(scopes, configDao);
    }
}

