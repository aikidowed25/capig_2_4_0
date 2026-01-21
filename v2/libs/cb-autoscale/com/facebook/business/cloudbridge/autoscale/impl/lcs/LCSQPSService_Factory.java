/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.cloudwatch.CloudWatchClient
 */
package com.facebook.business.cloudbridge.autoscale.impl.lcs;

import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSQPSService;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.cloudwatch.CloudWatchClient;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class LCSQPSService_Factory
implements Factory<LCSQPSService> {
    private final Provider<CloudWatchClient> cloudwatchClientProvider;
    private final Provider<ClusterDataService> clusterDataServiceProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public LCSQPSService_Factory(Provider<CloudWatchClient> cloudwatchClientProvider, Provider<ClusterDataService> clusterDataServiceProvider, Provider<ConfigDao> configDaoProvider) {
        this.cloudwatchClientProvider = cloudwatchClientProvider;
        this.clusterDataServiceProvider = clusterDataServiceProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public LCSQPSService get() {
        return LCSQPSService_Factory.newInstance((CloudWatchClient)this.cloudwatchClientProvider.get(), (ClusterDataService)this.clusterDataServiceProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static LCSQPSService_Factory create(Provider<CloudWatchClient> cloudwatchClientProvider, Provider<ClusterDataService> clusterDataServiceProvider, Provider<ConfigDao> configDaoProvider) {
        return new LCSQPSService_Factory(cloudwatchClientProvider, clusterDataServiceProvider, configDaoProvider);
    }

    public static LCSQPSService newInstance(CloudWatchClient cloudwatchClient, ClusterDataService clusterDataService, ConfigDao configDao) {
        return new LCSQPSService(cloudwatchClient, clusterDataService, configDao);
    }
}

