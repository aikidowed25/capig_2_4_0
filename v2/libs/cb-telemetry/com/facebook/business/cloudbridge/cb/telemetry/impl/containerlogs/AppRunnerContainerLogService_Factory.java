/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs;

import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.AppRunnerContainerLogService;
import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.helper.CloudWatchLogsHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AppRunnerContainerLogService_Factory
implements Factory<AppRunnerContainerLogService> {
    private final Provider<ClusterDataService> clusterDataServiceProvider;
    private final Provider<CloudWatchLogsHelper> cloudwatchLogsHelperProvider;

    public AppRunnerContainerLogService_Factory(Provider<ClusterDataService> clusterDataServiceProvider, Provider<CloudWatchLogsHelper> cloudwatchLogsHelperProvider) {
        this.clusterDataServiceProvider = clusterDataServiceProvider;
        this.cloudwatchLogsHelperProvider = cloudwatchLogsHelperProvider;
    }

    public AppRunnerContainerLogService get() {
        return AppRunnerContainerLogService_Factory.newInstance((ClusterDataService)this.clusterDataServiceProvider.get(), (CloudWatchLogsHelper)this.cloudwatchLogsHelperProvider.get());
    }

    public static AppRunnerContainerLogService_Factory create(Provider<ClusterDataService> clusterDataServiceProvider, Provider<CloudWatchLogsHelper> cloudwatchLogsHelperProvider) {
        return new AppRunnerContainerLogService_Factory(clusterDataServiceProvider, cloudwatchLogsHelperProvider);
    }

    public static AppRunnerContainerLogService newInstance(ClusterDataService clusterDataService, CloudWatchLogsHelper cloudwatchLogsHelper) {
        return new AppRunnerContainerLogService(clusterDataService, cloudwatchLogsHelper);
    }
}

