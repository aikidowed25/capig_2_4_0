/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppSupportModule_ProvideConfigRepositoryFactory
implements Factory<ConfigRepository> {
    private final CloudbridgeAppSupportModule module;

    public CloudbridgeAppSupportModule_ProvideConfigRepositoryFactory(CloudbridgeAppSupportModule module) {
        this.module = module;
    }

    public ConfigRepository get() {
        return CloudbridgeAppSupportModule_ProvideConfigRepositoryFactory.provideConfigRepository(this.module);
    }

    public static CloudbridgeAppSupportModule_ProvideConfigRepositoryFactory create(CloudbridgeAppSupportModule module) {
        return new CloudbridgeAppSupportModule_ProvideConfigRepositoryFactory(module);
    }

    public static ConfigRepository provideConfigRepository(CloudbridgeAppSupportModule instance) {
        return (ConfigRepository)Preconditions.checkNotNullFromProvides((Object)instance.provideConfigRepository());
    }
}

