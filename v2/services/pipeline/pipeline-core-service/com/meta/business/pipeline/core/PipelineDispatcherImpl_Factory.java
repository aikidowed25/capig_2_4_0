/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.pipeline.core;

import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.meta.business.pipeline.core.PipelineDispatcherImpl;
import com.meta.business.pipeline.core.PipelineService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelineDispatcherImpl_Factory
implements Factory<PipelineDispatcherImpl> {
    private final Provider<PipelineService> pipelineServiceProvider;
    private final Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;

    public PipelineDispatcherImpl_Factory(Provider<PipelineService> pipelineServiceProvider, Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        this.pipelineServiceProvider = pipelineServiceProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.metricsProvider = metricsProvider;
    }

    public PipelineDispatcherImpl get() {
        return PipelineDispatcherImpl_Factory.newInstance((PipelineService)this.pipelineServiceProvider.get(), (PipelineDbDaoCacheWrapper)this.pipelineDbDaoProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get());
    }

    public static PipelineDispatcherImpl_Factory create(Provider<PipelineService> pipelineServiceProvider, Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        return new PipelineDispatcherImpl_Factory(pipelineServiceProvider, pipelineDbDaoProvider, metricsProvider);
    }

    public static PipelineDispatcherImpl newInstance(PipelineService pipelineService, PipelineDbDaoCacheWrapper pipelineDbDao, CloudbridgeMetrics metrics) {
        return new PipelineDispatcherImpl(pipelineService, pipelineDbDao, metrics);
    }
}

