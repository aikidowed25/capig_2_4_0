/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.PipelineHealthMetricsAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.pipelinehealth;

import com.facebook.business.cloudbridge.config.access.PipelineHealthMetricsAccessPatterns;
import com.facebook.business.cloudbridge.config.access.pipelinehealth.PipelineHealthMetricsDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.time.Clock;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelineHealthMetricsDaoImpl_Factory
implements Factory<PipelineHealthMetricsDaoImpl> {
    private final Provider<PipelineHealthMetricsAccessPatterns> accessPatternsProvider;
    private final Provider<Clock> clockProvider;

    public PipelineHealthMetricsDaoImpl_Factory(Provider<PipelineHealthMetricsAccessPatterns> accessPatternsProvider, Provider<Clock> clockProvider) {
        this.accessPatternsProvider = accessPatternsProvider;
        this.clockProvider = clockProvider;
    }

    public PipelineHealthMetricsDaoImpl get() {
        return PipelineHealthMetricsDaoImpl_Factory.newInstance((PipelineHealthMetricsAccessPatterns)this.accessPatternsProvider.get(), (Clock)this.clockProvider.get());
    }

    public static PipelineHealthMetricsDaoImpl_Factory create(Provider<PipelineHealthMetricsAccessPatterns> accessPatternsProvider, Provider<Clock> clockProvider) {
        return new PipelineHealthMetricsDaoImpl_Factory(accessPatternsProvider, clockProvider);
    }

    public static PipelineHealthMetricsDaoImpl newInstance(PipelineHealthMetricsAccessPatterns accessPatterns, Clock clock) {
        return new PipelineHealthMetricsDaoImpl(accessPatterns, clock);
    }
}

