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
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.lcs;

import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.lcs.LCSAutomaticUpdateManager;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class LCSAutomaticUpdateManager_Factory
implements Factory<LCSAutomaticUpdateManager> {
    private final Provider<ConfigDao> configDaoProvider;

    public LCSAutomaticUpdateManager_Factory(Provider<ConfigDao> configDaoProvider) {
        this.configDaoProvider = configDaoProvider;
    }

    public LCSAutomaticUpdateManager get() {
        return LCSAutomaticUpdateManager_Factory.newInstance((ConfigDao)this.configDaoProvider.get());
    }

    public static LCSAutomaticUpdateManager_Factory create(Provider<ConfigDao> configDaoProvider) {
        return new LCSAutomaticUpdateManager_Factory(configDaoProvider);
    }

    public static LCSAutomaticUpdateManager newInstance(ConfigDao configDao) {
        return new LCSAutomaticUpdateManager(configDao);
    }
}

