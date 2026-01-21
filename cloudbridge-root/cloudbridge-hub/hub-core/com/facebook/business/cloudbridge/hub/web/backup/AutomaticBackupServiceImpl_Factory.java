/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.backup;

import com.facebook.business.cloudbridge.hub.web.backup.AutomaticBackupServiceImpl;
import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AutomaticBackupServiceImpl_Factory
implements Factory<AutomaticBackupServiceImpl> {
    private final Provider<CloudbridgeBackupService> cloudbridgeBackupServiceProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public AutomaticBackupServiceImpl_Factory(Provider<CloudbridgeBackupService> cloudbridgeBackupServiceProvider, Provider<ConfigDao> configDaoProvider) {
        this.cloudbridgeBackupServiceProvider = cloudbridgeBackupServiceProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public AutomaticBackupServiceImpl get() {
        return AutomaticBackupServiceImpl_Factory.newInstance((CloudbridgeBackupService)this.cloudbridgeBackupServiceProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static AutomaticBackupServiceImpl_Factory create(Provider<CloudbridgeBackupService> cloudbridgeBackupServiceProvider, Provider<ConfigDao> configDaoProvider) {
        return new AutomaticBackupServiceImpl_Factory(cloudbridgeBackupServiceProvider, configDaoProvider);
    }

    public static AutomaticBackupServiceImpl newInstance(CloudbridgeBackupService cloudbridgeBackupService, ConfigDao configDao) {
        return new AutomaticBackupServiceImpl(cloudbridgeBackupService, configDao);
    }
}

