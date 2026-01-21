/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ConfigDaoSettings
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.infra.core.ConfigDaoSettings;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppSupportModule_ProvideConfigDaoSettingsFactory
implements Factory<ConfigDaoSettings> {
    private final CloudbridgeAppSupportModule module;

    public CloudbridgeAppSupportModule_ProvideConfigDaoSettingsFactory(CloudbridgeAppSupportModule module) {
        this.module = module;
    }

    public ConfigDaoSettings get() {
        return CloudbridgeAppSupportModule_ProvideConfigDaoSettingsFactory.provideConfigDaoSettings(this.module);
    }

    public static CloudbridgeAppSupportModule_ProvideConfigDaoSettingsFactory create(CloudbridgeAppSupportModule module) {
        return new CloudbridgeAppSupportModule_ProvideConfigDaoSettingsFactory(module);
    }

    public static ConfigDaoSettings provideConfigDaoSettings(CloudbridgeAppSupportModule instance) {
        return (ConfigDaoSettings)Preconditions.checkNotNullFromProvides((Object)instance.provideConfigDaoSettings());
    }
}

