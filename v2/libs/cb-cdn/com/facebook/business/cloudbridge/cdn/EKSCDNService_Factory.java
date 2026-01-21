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
import com.facebook.business.cloudbridge.cdn.EKSCDNService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class EKSCDNService_Factory
implements Factory<EKSCDNService> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<AWSCDNUtils> cdnUtilsProvider;

    public EKSCDNService_Factory(Provider<ConfigDao> configDaoProvider, Provider<AWSCDNUtils> cdnUtilsProvider) {
        this.configDaoProvider = configDaoProvider;
        this.cdnUtilsProvider = cdnUtilsProvider;
    }

    public EKSCDNService get() {
        return EKSCDNService_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (AWSCDNUtils)this.cdnUtilsProvider.get());
    }

    public static EKSCDNService_Factory create(Provider<ConfigDao> configDaoProvider, Provider<AWSCDNUtils> cdnUtilsProvider) {
        return new EKSCDNService_Factory(configDaoProvider, cdnUtilsProvider);
    }

    public static EKSCDNService newInstance(ConfigDao configDao, AWSCDNUtils cdnUtils) {
        return new EKSCDNService(configDao, cdnUtils);
    }
}

