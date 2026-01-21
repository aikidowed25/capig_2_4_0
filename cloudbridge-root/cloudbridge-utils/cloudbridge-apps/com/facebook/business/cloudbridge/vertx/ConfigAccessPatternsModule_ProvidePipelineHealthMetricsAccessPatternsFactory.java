/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  com.facebook.business.cloudbridge.config.access.PipelineHealthMetricsAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.config.access.PipelineHealthMetricsAccessPatterns;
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
public final class ConfigAccessPatternsModule_ProvidePipelineHealthMetricsAccessPatternsFactory
implements Factory<PipelineHealthMetricsAccessPatterns> {
    private final ConfigAccessPatternsModule module;
    private final Provider<ConfigRepository> configRepositoryProvider;

    public ConfigAccessPatternsModule_ProvidePipelineHealthMetricsAccessPatternsFactory(ConfigAccessPatternsModule module, Provider<ConfigRepository> configRepositoryProvider) {
        this.module = module;
        this.configRepositoryProvider = configRepositoryProvider;
    }

    public PipelineHealthMetricsAccessPatterns get() {
        return ConfigAccessPatternsModule_ProvidePipelineHealthMetricsAccessPatternsFactory.providePipelineHealthMetricsAccessPatterns(this.module, (ConfigRepository)this.configRepositoryProvider.get());
    }

    public static ConfigAccessPatternsModule_ProvidePipelineHealthMetricsAccessPatternsFactory create(ConfigAccessPatternsModule module, Provider<ConfigRepository> configRepositoryProvider) {
        return new ConfigAccessPatternsModule_ProvidePipelineHealthMetricsAccessPatternsFactory(module, configRepositoryProvider);
    }

    public static PipelineHealthMetricsAccessPatterns providePipelineHealthMetricsAccessPatterns(ConfigAccessPatternsModule instance, ConfigRepository configRepository) {
        return (PipelineHealthMetricsAccessPatterns)Preconditions.checkNotNullFromProvides((Object)instance.providePipelineHealthMetricsAccessPatterns(configRepository));
    }
}

