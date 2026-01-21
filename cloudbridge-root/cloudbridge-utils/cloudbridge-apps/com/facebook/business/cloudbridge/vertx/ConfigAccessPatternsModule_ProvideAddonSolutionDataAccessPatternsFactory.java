/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AddonSolutionDataAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.config.access.AddonSolutionDataAccessPatterns;
import com.facebook.business.cloudbridge.config.access.ConfigRepository;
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
public final class ConfigAccessPatternsModule_ProvideAddonSolutionDataAccessPatternsFactory
implements Factory<AddonSolutionDataAccessPatterns> {
    private final ConfigAccessPatternsModule module;
    private final Provider<ConfigRepository> configRepositoryProvider;

    public ConfigAccessPatternsModule_ProvideAddonSolutionDataAccessPatternsFactory(ConfigAccessPatternsModule module, Provider<ConfigRepository> configRepositoryProvider) {
        this.module = module;
        this.configRepositoryProvider = configRepositoryProvider;
    }

    public AddonSolutionDataAccessPatterns get() {
        return ConfigAccessPatternsModule_ProvideAddonSolutionDataAccessPatternsFactory.provideAddonSolutionDataAccessPatterns(this.module, (ConfigRepository)this.configRepositoryProvider.get());
    }

    public static ConfigAccessPatternsModule_ProvideAddonSolutionDataAccessPatternsFactory create(ConfigAccessPatternsModule module, Provider<ConfigRepository> configRepositoryProvider) {
        return new ConfigAccessPatternsModule_ProvideAddonSolutionDataAccessPatternsFactory(module, configRepositoryProvider);
    }

    public static AddonSolutionDataAccessPatterns provideAddonSolutionDataAccessPatterns(ConfigAccessPatternsModule instance, ConfigRepository configRepository) {
        return (AddonSolutionDataAccessPatterns)Preconditions.checkNotNullFromProvides((Object)instance.provideAddonSolutionDataAccessPatterns(configRepository));
    }
}

