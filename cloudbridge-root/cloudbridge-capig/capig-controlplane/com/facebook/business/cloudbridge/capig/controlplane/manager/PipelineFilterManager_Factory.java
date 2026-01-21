/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineFilterManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelineFilterManager_Factory
implements Factory<PipelineFilterManager> {
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<PipelineServiceIdGenerator> idGeneratorProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;

    public PipelineFilterManager_Factory(Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<PipelineServiceIdGenerator> idGeneratorProvider, Provider<PipelineManager> pipelineManagerProvider) {
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.idGeneratorProvider = idGeneratorProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
    }

    public PipelineFilterManager get() {
        return PipelineFilterManager_Factory.newInstance((PipelineDbDao)this.pipelineDbDaoProvider.get(), (PipelineServiceIdGenerator)this.idGeneratorProvider.get(), (PipelineManager)this.pipelineManagerProvider.get());
    }

    public static PipelineFilterManager_Factory create(Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<PipelineServiceIdGenerator> idGeneratorProvider, Provider<PipelineManager> pipelineManagerProvider) {
        return new PipelineFilterManager_Factory(pipelineDbDaoProvider, idGeneratorProvider, pipelineManagerProvider);
    }

    public static PipelineFilterManager newInstance(PipelineDbDao pipelineDbDao, PipelineServiceIdGenerator idGenerator, PipelineManager pipelineManager) {
        return new PipelineFilterManager(pipelineDbDao, idGenerator, pipelineManager);
    }
}

