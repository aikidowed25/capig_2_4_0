/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  com.facebook.business.cloudbridge.config.access.TestEventConfigAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.config.access.TestEventConfigAccessPatterns;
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
public final class ConfigAccessPatternsModule_ProvideTestEventConfigAccessPatternsFactory
implements Factory<TestEventConfigAccessPatterns> {
    private final ConfigAccessPatternsModule module;
    private final Provider<ConfigRepository> configRepositoryProvider;

    public ConfigAccessPatternsModule_ProvideTestEventConfigAccessPatternsFactory(ConfigAccessPatternsModule module, Provider<ConfigRepository> configRepositoryProvider) {
        this.module = module;
        this.configRepositoryProvider = configRepositoryProvider;
    }

    public TestEventConfigAccessPatterns get() {
        return ConfigAccessPatternsModule_ProvideTestEventConfigAccessPatternsFactory.provideTestEventConfigAccessPatterns(this.module, (ConfigRepository)this.configRepositoryProvider.get());
    }

    public static ConfigAccessPatternsModule_ProvideTestEventConfigAccessPatternsFactory create(ConfigAccessPatternsModule module, Provider<ConfigRepository> configRepositoryProvider) {
        return new ConfigAccessPatternsModule_ProvideTestEventConfigAccessPatternsFactory(module, configRepositoryProvider);
    }

    public static TestEventConfigAccessPatterns provideTestEventConfigAccessPatterns(ConfigAccessPatternsModule instance, ConfigRepository configRepository) {
        return (TestEventConfigAccessPatterns)Preconditions.checkNotNullFromProvides((Object)instance.provideTestEventConfigAccessPatterns(configRepository));
    }
}

