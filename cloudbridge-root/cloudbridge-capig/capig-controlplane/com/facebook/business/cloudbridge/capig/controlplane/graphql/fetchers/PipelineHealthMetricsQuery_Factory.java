/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.pipeline.health.PipelineHealthMetricsService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineHealthMetricsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.pipeline.health.PipelineHealthMetricsService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelineHealthMetricsQuery_Factory
implements Factory<PipelineHealthMetricsQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<PipelineHealthMetricsService> pipelineHealthMetricsServiceProvider;

    public PipelineHealthMetricsQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<PipelineHealthMetricsService> pipelineHealthMetricsServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.pipelineHealthMetricsServiceProvider = pipelineHealthMetricsServiceProvider;
    }

    public PipelineHealthMetricsQuery get() {
        return PipelineHealthMetricsQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (PipelineManager)this.pipelineManagerProvider.get(), (PipelineHealthMetricsService)this.pipelineHealthMetricsServiceProvider.get());
    }

    public static PipelineHealthMetricsQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<PipelineHealthMetricsService> pipelineHealthMetricsServiceProvider) {
        return new PipelineHealthMetricsQuery_Factory(scopesProvider, pipelineManagerProvider, pipelineHealthMetricsServiceProvider);
    }

    public static PipelineHealthMetricsQuery newInstance(CloudBridgeScopes scopes, PipelineManager pipelineManager, PipelineHealthMetricsService pipelineHealthMetricsService) {
        return new PipelineHealthMetricsQuery(scopes, pipelineManager, pipelineHealthMetricsService);
    }
}

