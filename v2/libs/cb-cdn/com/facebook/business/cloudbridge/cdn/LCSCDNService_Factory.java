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
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.cdn.AWSCDNUtils;
import com.facebook.business.cloudbridge.cdn.LCSCDNService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class LCSCDNService_Factory
implements Factory<LCSCDNService> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<AWSCDNUtils> cdnUtilsProvider;

    public LCSCDNService_Factory(Provider<ConfigDao> configDaoProvider, Provider<AWSCDNUtils> cdnUtilsProvider) {
        this.configDaoProvider = configDaoProvider;
        this.cdnUtilsProvider = cdnUtilsProvider;
    }

    public LCSCDNService get() {
        return LCSCDNService_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (AWSCDNUtils)this.cdnUtilsProvider.get());
    }

    public static LCSCDNService_Factory create(Provider<ConfigDao> configDaoProvider, Provider<AWSCDNUtils> cdnUtilsProvider) {
        return new LCSCDNService_Factory(configDaoProvider, cdnUtilsProvider);
    }

    public static LCSCDNService newInstance(ConfigDao configDao, AWSCDNUtils cdnUtils) {
        return new LCSCDNService(configDao, cdnUtils);
    }
}

