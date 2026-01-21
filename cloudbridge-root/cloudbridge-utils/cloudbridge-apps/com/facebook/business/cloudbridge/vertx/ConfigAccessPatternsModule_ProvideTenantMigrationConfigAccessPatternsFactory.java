/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  com.facebook.business.cloudbridge.config.access.TenantMigrationConfigAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.config.access.TenantMigrationConfigAccessPatterns;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class ConfigAccessPatternsModule_ProvideTenantMigrationConfigAccessPatternsFactory
implements Factory<TenantMigrationConfigAccessPatterns> {
    private final ConfigAccessPatternsModule module;
    private final Provider<ConfigRepository> configRepositoryProvider;

    public ConfigAccessPatternsModule_ProvideTenantMigrationConfigAccessPatternsFactory(ConfigAccessPatternsModule module, Provider<ConfigRepository> configRepositoryProvider) {
        this.module = module;
        this.configRepositoryProvider = configRepositoryProvider;
    }

    public TenantMigrationConfigAccessPatterns get() {
        return ConfigAccessPatternsModule_ProvideTenantMigrationConfigAccessPatternsFactory.provideTenantMigrationConfigAccessPatterns(this.module, (ConfigRepository)this.configRepositoryProvider.get());
    }

    public static ConfigAccessPatternsModule_ProvideTenantMigrationConfigAccessPatternsFactory create(ConfigAccessPatternsModule module, Provider<ConfigRepository> configRepositoryProvider) {
        return new ConfigAccessPatternsModule_ProvideTenantMigrationConfigAccessPatternsFactory(module, configRepositoryProvider);
    }

    public static TenantMigrationConfigAccessPatterns provideTenantMigrationConfigAccessPatterns(ConfigAccessPatternsModule instance, ConfigRepository configRepository) {
        return (TenantMigrationConfigAccessPatterns)Preconditions.checkNotNullFromProvides((Object)instance.provideTenantMigrationConfigAccessPatterns(configRepository));
    }
}

