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
import com.facebook.business.cloudbridge.vertx.StartupSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class StartupSupportModule_ConfigDaoSettingsFactory
implements Factory<ConfigDaoSettings> {
    private final StartupSupportModule module;

    public StartupSupportModule_ConfigDaoSettingsFactory(StartupSupportModule module) {
        this.module = module;
    }

    public ConfigDaoSettings get() {
        return StartupSupportModule_ConfigDaoSettingsFactory.configDaoSettings(this.module);
    }

    public static StartupSupportModule_ConfigDaoSettingsFactory create(StartupSupportModule module) {
        return new StartupSupportModule_ConfigDaoSettingsFactory(module);
    }

    public static ConfigDaoSettings configDaoSettings(StartupSupportModule instance) {
        return (ConfigDaoSettings)Preconditions.checkNotNullFromProvides((Object)instance.configDaoSettings());
    }
}

