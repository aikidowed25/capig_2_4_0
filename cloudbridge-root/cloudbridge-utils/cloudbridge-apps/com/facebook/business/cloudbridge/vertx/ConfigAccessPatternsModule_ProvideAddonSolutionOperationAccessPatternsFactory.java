/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AddonSolutionOperationAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.config.access.AddonSolutionOperationAccessPatterns;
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
public final class ConfigAccessPatternsModule_ProvideAddonSolutionOperationAccessPatternsFactory
implements Factory<AddonSolutionOperationAccessPatterns> {
    private final ConfigAccessPatternsModule module;
    private final Provider<ConfigRepository> configRepositoryProvider;

    public ConfigAccessPatternsModule_ProvideAddonSolutionOperationAccessPatternsFactory(ConfigAccessPatternsModule module, Provider<ConfigRepository> configRepositoryProvider) {
        this.module = module;
        this.configRepositoryProvider = configRepositoryProvider;
    }

    public AddonSolutionOperationAccessPatterns get() {
        return ConfigAccessPatternsModule_ProvideAddonSolutionOperationAccessPatternsFactory.provideAddonSolutionOperationAccessPatterns(this.module, (ConfigRepository)this.configRepositoryProvider.get());
    }

    public static ConfigAccessPatternsModule_ProvideAddonSolutionOperationAccessPatternsFactory create(ConfigAccessPatternsModule module, Provider<ConfigRepository> configRepositoryProvider) {
        return new ConfigAccessPatternsModule_ProvideAddonSolutionOperationAccessPatternsFactory(module, configRepositoryProvider);
    }

    public static AddonSolutionOperationAccessPatterns provideAddonSolutionOperationAccessPatterns(ConfigAccessPatternsModule instance, ConfigRepository configRepository) {
        return (AddonSolutionOperationAccessPatterns)Preconditions.checkNotNullFromProvides((Object)instance.provideAddonSolutionOperationAccessPatterns(configRepository));
    }
}

