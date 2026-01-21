/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.aws.CloudfrontManager
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.aws.CloudfrontManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.CloudfrontHandler;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudfrontHandler_Factory
implements Factory<CloudfrontHandler> {
    private final Provider<CloudfrontManager> cloudfrontManagerProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public CloudfrontHandler_Factory(Provider<CloudfrontManager> cloudfrontManagerProvider, Provider<ConfigDao> configDaoProvider) {
        this.cloudfrontManagerProvider = cloudfrontManagerProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public CloudfrontHandler get() {
        return CloudfrontHandler_Factory.newInstance((CloudfrontManager)this.cloudfrontManagerProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static CloudfrontHandler_Factory create(Provider<CloudfrontManager> cloudfrontManagerProvider, Provider<ConfigDao> configDaoProvider) {
        return new CloudfrontHandler_Factory(cloudfrontManagerProvider, configDaoProvider);
    }

    public static CloudfrontHandler newInstance(CloudfrontManager cloudfrontManager, ConfigDao configDao) {
        return new CloudfrontHandler(cloudfrontManager, configDao);
    }
}

