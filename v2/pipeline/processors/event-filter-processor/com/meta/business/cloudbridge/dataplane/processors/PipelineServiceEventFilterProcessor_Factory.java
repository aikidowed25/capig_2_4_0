/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.queue.QueueService;
import com.meta.business.cloudbridge.dataplane.processors.PipelineServiceEventFilterProcessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelineServiceEventFilterProcessor_Factory
implements Factory<PipelineServiceEventFilterProcessor> {
    private final Provider<Counters> countersProvider;
    private final Provider<QueueService> queueServiceProvider;

    public PipelineServiceEventFilterProcessor_Factory(Provider<Counters> countersProvider, Provider<QueueService> queueServiceProvider) {
        this.countersProvider = countersProvider;
        this.queueServiceProvider = queueServiceProvider;
    }

    public PipelineServiceEventFilterProcessor get() {
        return PipelineServiceEventFilterProcessor_Factory.newInstance((Counters)this.countersProvider.get(), (QueueService)this.queueServiceProvider.get());
    }

    public static PipelineServiceEventFilterProcessor_Factory create(Provider<Counters> countersProvider, Provider<QueueService> queueServiceProvider) {
        return new PipelineServiceEventFilterProcessor_Factory(countersProvider, queueServiceProvider);
    }

    public static PipelineServiceEventFilterProcessor newInstance(Counters counters, QueueService queueService) {
        return new PipelineServiceEventFilterProcessor(counters, queueService);
    }
}

