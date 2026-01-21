/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  com.facebook.business.cloudbridge.config.access.NotificationConfigAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.config.access.NotificationConfigAccessPatterns;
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
public final class ConfigAccessPatternsModule_ProvideNotificationConfigAccessPatternsFactory
implements Factory<NotificationConfigAccessPatterns> {
    private final ConfigAccessPatternsModule module;
    private final Provider<ConfigRepository> configRepositoryProvider;

    public ConfigAccessPatternsModule_ProvideNotificationConfigAccessPatternsFactory(ConfigAccessPatternsModule module, Provider<ConfigRepository> configRepositoryProvider) {
        this.module = module;
        this.configRepositoryProvider = configRepositoryProvider;
    }

    public NotificationConfigAccessPatterns get() {
        return ConfigAccessPatternsModule_ProvideNotificationConfigAccessPatternsFactory.provideNotificationConfigAccessPatterns(this.module, (ConfigRepository)this.configRepositoryProvider.get());
    }

    public static ConfigAccessPatternsModule_ProvideNotificationConfigAccessPatternsFactory create(ConfigAccessPatternsModule module, Provider<ConfigRepository> configRepositoryProvider) {
        return new ConfigAccessPatternsModule_ProvideNotificationConfigAccessPatternsFactory(module, configRepositoryProvider);
    }

    public static NotificationConfigAccessPatterns provideNotificationConfigAccessPatterns(ConfigAccessPatternsModule instance, ConfigRepository configRepository) {
        return (NotificationConfigAccessPatterns)Preconditions.checkNotNullFromProvides((Object)instance.provideNotificationConfigAccessPatterns(configRepository));
    }
}

