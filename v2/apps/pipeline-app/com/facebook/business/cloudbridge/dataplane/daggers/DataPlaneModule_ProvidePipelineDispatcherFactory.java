/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  com.meta.business.pipeline.core.PipelineDispatcherImpl
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.daggers;

import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import com.meta.business.pipeline.core.PipelineDispatcherImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="com.facebook.business.cloudbridge.dataplane.DataPlaneScoped")
@QualifierMetadata
@DaggerGenerated
public final class DataPlaneModule_ProvidePipelineDispatcherFactory
implements Factory<PipelineDispatcher> {
    private final DataPlaneModule module;
    private final Provider<PipelineDispatcherImpl> pipelineDispatcherImplProvider;

    public DataPlaneModule_ProvidePipelineDispatcherFactory(DataPlaneModule module, Provider<PipelineDispatcherImpl> pipelineDispatcherImplProvider) {
        this.module = module;
        this.pipelineDispatcherImplProvider = pipelineDispatcherImplProvider;
    }

    public PipelineDispatcher get() {
        return DataPlaneModule_ProvidePipelineDispatcherFactory.providePipelineDispatcher(this.module, (PipelineDispatcherImpl)this.pipelineDispatcherImplProvider.get());
    }

    public static DataPlaneModule_ProvidePipelineDispatcherFactory create(DataPlaneModule module, Provider<PipelineDispatcherImpl> pipelineDispatcherImplProvider) {
        return new DataPlaneModule_ProvidePipelineDispatcherFactory(module, pipelineDispatcherImplProvider);
    }

    public static PipelineDispatcher providePipelineDispatcher(DataPlaneModule instance, PipelineDispatcherImpl pipelineDispatcherImpl) {
        return (PipelineDispatcher)Preconditions.checkNotNullFromProvides((Object)instance.providePipelineDispatcher(pipelineDispatcherImpl));
    }
}

