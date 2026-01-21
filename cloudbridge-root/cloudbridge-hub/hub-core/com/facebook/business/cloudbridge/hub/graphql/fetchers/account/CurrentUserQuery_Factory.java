/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.AccountUtils;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.CurrentUserQuery;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CurrentUserQuery_Factory
implements Factory<CurrentUserQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<AccountUtils> accountUtilsProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public CurrentUserQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<AccountUtils> accountUtilsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
        this.accountUtilsProvider = accountUtilsProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CurrentUserQuery get() {
        return CurrentUserQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ConfigDao)this.configDaoProvider.get(), (AccountUtils)this.accountUtilsProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static CurrentUserQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<AccountUtils> accountUtilsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new CurrentUserQuery_Factory(scopesProvider, configDaoProvider, accountUtilsProvider, clusterMetadataProvider);
    }

    public static CurrentUserQuery newInstance(CloudBridgeScopes scopes, ConfigDao configDao, AccountUtils accountUtils, ClusterMetadata clusterMetadata) {
        return new CurrentUserQuery(scopes, configDao, accountUtils, clusterMetadata);
    }
}

