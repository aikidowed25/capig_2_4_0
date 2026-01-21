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
 *  software.amazon.awssdk.services.cloudfront.CloudFrontClient
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.CloudfrontManager;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.cloudfront.CloudFrontClient;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudfrontManager_Factory
implements Factory<CloudfrontManager> {
    private final Provider<CloudFrontClient> amazonCloudFrontProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public CloudfrontManager_Factory(Provider<CloudFrontClient> amazonCloudFrontProvider, Provider<ConfigDao> configDaoProvider) {
        this.amazonCloudFrontProvider = amazonCloudFrontProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public CloudfrontManager get() {
        return CloudfrontManager_Factory.newInstance((CloudFrontClient)this.amazonCloudFrontProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static CloudfrontManager_Factory create(Provider<CloudFrontClient> amazonCloudFrontProvider, Provider<ConfigDao> configDaoProvider) {
        return new CloudfrontManager_Factory(amazonCloudFrontProvider, configDaoProvider);
    }

    public static CloudfrontManager newInstance(CloudFrontClient amazonCloudFront, ConfigDao configDao) {
        return new CloudfrontManager(amazonCloudFront, configDao);
    }
}

