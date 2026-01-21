/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  com.facebook.business.cloudbridge.config.access.DatasetMigrationConfigAccessPattern
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.config.access.DatasetMigrationConfigAccessPattern;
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
public final class ConfigAccessPatternsModule_ProvideDatasetMigrationConfigPatternsFactory
implements Factory<DatasetMigrationConfigAccessPattern> {
    private final ConfigAccessPatternsModule module;
    private final Provider<ConfigRepository> configRepositoryProvider;

    public ConfigAccessPatternsModule_ProvideDatasetMigrationConfigPatternsFactory(ConfigAccessPatternsModule module, Provider<ConfigRepository> configRepositoryProvider) {
        this.module = module;
        this.configRepositoryProvider = configRepositoryProvider;
    }

    public DatasetMigrationConfigAccessPattern get() {
        return ConfigAccessPatternsModule_ProvideDatasetMigrationConfigPatternsFactory.provideDatasetMigrationConfigPatterns(this.module, (ConfigRepository)this.configRepositoryProvider.get());
    }

    public static ConfigAccessPatternsModule_ProvideDatasetMigrationConfigPatternsFactory create(ConfigAccessPatternsModule module, Provider<ConfigRepository> configRepositoryProvider) {
        return new ConfigAccessPatternsModule_ProvideDatasetMigrationConfigPatternsFactory(module, configRepositoryProvider);
    }

    public static DatasetMigrationConfigAccessPattern provideDatasetMigrationConfigPatterns(ConfigAccessPatternsModule instance, ConfigRepository configRepository) {
        return (DatasetMigrationConfigAccessPattern)Preconditions.checkNotNullFromProvides((Object)instance.provideDatasetMigrationConfigPatterns(configRepository));
    }
}

