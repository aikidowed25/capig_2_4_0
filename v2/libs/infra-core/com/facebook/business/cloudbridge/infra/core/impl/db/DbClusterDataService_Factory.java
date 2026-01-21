/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.core.impl.db;

import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterDataService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DbClusterDataService_Factory
implements Factory<DbClusterDataService> {
    private final Provider<ConfigRepository> configRepositoryProvider;

    public DbClusterDataService_Factory(Provider<ConfigRepository> configRepositoryProvider) {
        this.configRepositoryProvider = configRepositoryProvider;
    }

    public DbClusterDataService get() {
        return DbClusterDataService_Factory.newInstance((ConfigRepository)this.configRepositoryProvider.get());
    }

    public static DbClusterDataService_Factory create(Provider<ConfigRepository> configRepositoryProvider) {
        return new DbClusterDataService_Factory(configRepositoryProvider);
    }

    public static DbClusterDataService newInstance(ConfigRepository configRepository) {
        return new DbClusterDataService(configRepository);
    }
}

