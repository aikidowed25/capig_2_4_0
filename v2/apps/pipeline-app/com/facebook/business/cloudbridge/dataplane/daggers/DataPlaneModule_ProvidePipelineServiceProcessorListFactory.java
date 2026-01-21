/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.processors.ModifyEventTimePipelineProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.RemoveInvalidFieldsPipelineProcessor
 *  com.facebook.business.pipeline.api.PipelineProcessor
 *  com.meta.business.cloudbridge.dataplane.processors.PipelineServiceEventFilterProcessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.daggers;

import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule;
import com.facebook.business.cloudbridge.dataplane.processors.ModifyEventTimePipelineProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.RemoveInvalidFieldsPipelineProcessor;
import com.facebook.business.pipeline.api.PipelineProcessor;
import com.meta.business.cloudbridge.dataplane.processors.PipelineServiceEventFilterProcessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.List;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class DataPlaneModule_ProvidePipelineServiceProcessorListFactory
implements Factory<List<PipelineProcessor>> {
    private final DataPlaneModule module;
    private final Provider<PipelineServiceEventFilterProcessor> eventFilterProcessorProvider;
    private final Provider<RemoveInvalidFieldsPipelineProcessor> sanitizingProcessorProvider;
    private final Provider<ModifyEventTimePipelineProcessor> eventTimeProcessorProvider;

    public DataPlaneModule_ProvidePipelineServiceProcessorListFactory(DataPlaneModule module, Provider<PipelineServiceEventFilterProcessor> eventFilterProcessorProvider, Provider<RemoveInvalidFieldsPipelineProcessor> sanitizingProcessorProvider, Provider<ModifyEventTimePipelineProcessor> eventTimeProcessorProvider) {
        this.module = module;
        this.eventFilterProcessorProvider = eventFilterProcessorProvider;
        this.sanitizingProcessorProvider = sanitizingProcessorProvider;
        this.eventTimeProcessorProvider = eventTimeProcessorProvider;
    }

    public List<PipelineProcessor> get() {
        return DataPlaneModule_ProvidePipelineServiceProcessorListFactory.providePipelineServiceProcessorList(this.module, (PipelineServiceEventFilterProcessor)this.eventFilterProcessorProvider.get(), (RemoveInvalidFieldsPipelineProcessor)this.sanitizingProcessorProvider.get(), (ModifyEventTimePipelineProcessor)this.eventTimeProcessorProvider.get());
    }

    public static DataPlaneModule_ProvidePipelineServiceProcessorListFactory create(DataPlaneModule module, Provider<PipelineServiceEventFilterProcessor> eventFilterProcessorProvider, Provider<RemoveInvalidFieldsPipelineProcessor> sanitizingProcessorProvider, Provider<ModifyEventTimePipelineProcessor> eventTimeProcessorProvider) {
        return new DataPlaneModule_ProvidePipelineServiceProcessorListFactory(module, eventFilterProcessorProvider, sanitizingProcessorProvider, eventTimeProcessorProvider);
    }

    public static List<PipelineProcessor> providePipelineServiceProcessorList(DataPlaneModule instance, PipelineServiceEventFilterProcessor eventFilterProcessor, RemoveInvalidFieldsPipelineProcessor sanitizingProcessor, ModifyEventTimePipelineProcessor eventTimeProcessor) {
        return (List)Preconditions.checkNotNullFromProvides(instance.providePipelineServiceProcessorList(eventFilterProcessor, sanitizingProcessor, eventTimeProcessor));
    }
}

