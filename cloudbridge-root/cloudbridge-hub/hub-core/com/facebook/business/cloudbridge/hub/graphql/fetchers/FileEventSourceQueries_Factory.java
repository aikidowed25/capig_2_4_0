/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.FileEventSourceQueries;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class FileEventSourceQueries_Factory
implements Factory<FileEventSourceQueries> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantAwareConfigDao> configDaoProvider;

    public FileEventSourceQueries_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantAwareConfigDao> configDaoProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public FileEventSourceQueries get() {
        return FileEventSourceQueries_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TenantAwareConfigDao)this.configDaoProvider.get());
    }

    public static FileEventSourceQueries_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantAwareConfigDao> configDaoProvider) {
        return new FileEventSourceQueries_Factory(scopesProvider, configDaoProvider);
    }

    public static FileEventSourceQueries newInstance(CloudBridgeScopes scopes, TenantAwareConfigDao configDao) {
        return new FileEventSourceQueries(scopes, configDao);
    }
}

