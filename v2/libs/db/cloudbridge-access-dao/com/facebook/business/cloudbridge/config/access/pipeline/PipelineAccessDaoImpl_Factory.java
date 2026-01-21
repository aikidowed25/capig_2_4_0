/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.PipelineAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.pipeline;

import com.facebook.business.cloudbridge.config.access.PipelineAccessPatterns;
import com.facebook.business.cloudbridge.config.access.pipeline.PipelineAccessDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelineAccessDaoImpl_Factory
implements Factory<PipelineAccessDaoImpl> {
    private final Provider<PipelineAccessPatterns> pipelineAccessPatternsProvider;

    public PipelineAccessDaoImpl_Factory(Provider<PipelineAccessPatterns> pipelineAccessPatternsProvider) {
        this.pipelineAccessPatternsProvider = pipelineAccessPatternsProvider;
    }

    public PipelineAccessDaoImpl get() {
        return PipelineAccessDaoImpl_Factory.newInstance((PipelineAccessPatterns)this.pipelineAccessPatternsProvider.get());
    }

    public static PipelineAccessDaoImpl_Factory create(Provider<PipelineAccessPatterns> pipelineAccessPatternsProvider) {
        return new PipelineAccessDaoImpl_Factory(pipelineAccessPatternsProvider);
    }

    public static PipelineAccessDaoImpl newInstance(PipelineAccessPatterns pipelineAccessPatterns) {
        return new PipelineAccessDaoImpl(pipelineAccessPatterns);
    }
}

