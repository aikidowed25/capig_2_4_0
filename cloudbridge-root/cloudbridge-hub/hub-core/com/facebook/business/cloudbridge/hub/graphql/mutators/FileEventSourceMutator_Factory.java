/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.mutators.FileEventSourceMutator;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class FileEventSourceMutator_Factory
implements Factory<FileEventSourceMutator> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantAwareConfigDao> configDaoProvider;
    private final Provider<ClusterSecretService> secretServiceProvider;

    public FileEventSourceMutator_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantAwareConfigDao> configDaoProvider, Provider<ClusterSecretService> secretServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
        this.secretServiceProvider = secretServiceProvider;
    }

    public FileEventSourceMutator get() {
        return FileEventSourceMutator_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TenantAwareConfigDao)this.configDaoProvider.get(), (ClusterSecretService)this.secretServiceProvider.get());
    }

    public static FileEventSourceMutator_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantAwareConfigDao> configDaoProvider, Provider<ClusterSecretService> secretServiceProvider) {
        return new FileEventSourceMutator_Factory(scopesProvider, configDaoProvider, secretServiceProvider);
    }

    public static FileEventSourceMutator newInstance(CloudBridgeScopes scopes, TenantAwareConfigDao configDao, ClusterSecretService secretService) {
        return new FileEventSourceMutator(scopes, configDao, secretService);
    }
}

