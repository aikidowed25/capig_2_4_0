/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.metrics.handler;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.web.metrics.CloudbridgeMetricsServiceImpl;
import com.facebook.business.cloudbridge.hub.web.metrics.handler.MetricsRoutesHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class MetricsRoutesHandler_Factory
implements Factory<MetricsRoutesHandler> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<CloudbridgeMetricsServiceImpl> cloudbridgeMetricsServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public MetricsRoutesHandler_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeMetricsServiceImpl> cloudbridgeMetricsServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.scopesProvider = scopesProvider;
        this.cloudbridgeMetricsServiceProvider = cloudbridgeMetricsServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.flagsProvider = flagsProvider;
        this.executorProvider = executorProvider;
    }

    public MetricsRoutesHandler get() {
        MetricsRoutesHandler instance = MetricsRoutesHandler_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (CloudbridgeMetricsServiceImpl)((Object)this.cloudbridgeMetricsServiceProvider.get()), (ClusterMetadata)this.clusterMetadataProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static MetricsRoutesHandler_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeMetricsServiceImpl> cloudbridgeMetricsServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new MetricsRoutesHandler_Factory(scopesProvider, cloudbridgeMetricsServiceProvider, clusterMetadataProvider, flagsProvider, executorProvider);
    }

    public static MetricsRoutesHandler newInstance(CloudBridgeScopes scopes, CloudbridgeMetricsServiceImpl cloudbridgeMetricsService, ClusterMetadata clusterMetadata, CloudbridgeFlags flags) {
        return new MetricsRoutesHandler(scopes, cloudbridgeMetricsService, clusterMetadata, flags);
    }
}

