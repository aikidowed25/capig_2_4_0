/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.AudienceStoreMultiDestPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.CustomHttpMultiDestPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.KinesisPublisher
 *  com.facebook.business.pipeline.api.PipelineSink
 *  com.meta.business.cloudbridge.service.pipeline.ConversionsAPIMultiDestPublisher
 *  com.meta.business.cloudbridge.service.pipeline.PrivateConversionsAPIMultiDestPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.daggers;

import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.AudienceStoreMultiDestPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.CustomHttpMultiDestPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.KinesisPublisher;
import com.facebook.business.pipeline.api.PipelineSink;
import com.meta.business.cloudbridge.service.pipeline.ConversionsAPIMultiDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.PrivateConversionsAPIMultiDestPublisher;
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
public final class DataPlaneModule_ProvidePipelineServiceSinksFactory
implements Factory<List<PipelineSink>> {
    private final DataPlaneModule module;
    private final Provider<ConversionsAPIMultiDestPublisher> capiPublisherProvider;
    private final Provider<PrivateConversionsAPIMultiDestPublisher> privateCAPIPublisherProvider;
    private final Provider<KinesisPublisher> kinesisPublisherProvider;
    private final Provider<CustomHttpMultiDestPublisher> customHttpMultiDestPublisherProvider;
    private final Provider<AudienceStoreMultiDestPublisher> audienceStorePublisherProvider;

    public DataPlaneModule_ProvidePipelineServiceSinksFactory(DataPlaneModule module, Provider<ConversionsAPIMultiDestPublisher> capiPublisherProvider, Provider<PrivateConversionsAPIMultiDestPublisher> privateCAPIPublisherProvider, Provider<KinesisPublisher> kinesisPublisherProvider, Provider<CustomHttpMultiDestPublisher> customHttpMultiDestPublisherProvider, Provider<AudienceStoreMultiDestPublisher> audienceStorePublisherProvider) {
        this.module = module;
        this.capiPublisherProvider = capiPublisherProvider;
        this.privateCAPIPublisherProvider = privateCAPIPublisherProvider;
        this.kinesisPublisherProvider = kinesisPublisherProvider;
        this.customHttpMultiDestPublisherProvider = customHttpMultiDestPublisherProvider;
        this.audienceStorePublisherProvider = audienceStorePublisherProvider;
    }

    public List<PipelineSink> get() {
        return DataPlaneModule_ProvidePipelineServiceSinksFactory.providePipelineServiceSinks(this.module, (ConversionsAPIMultiDestPublisher)this.capiPublisherProvider.get(), (PrivateConversionsAPIMultiDestPublisher)this.privateCAPIPublisherProvider.get(), (KinesisPublisher)this.kinesisPublisherProvider.get(), (CustomHttpMultiDestPublisher)this.customHttpMultiDestPublisherProvider.get(), (AudienceStoreMultiDestPublisher)this.audienceStorePublisherProvider.get());
    }

    public static DataPlaneModule_ProvidePipelineServiceSinksFactory create(DataPlaneModule module, Provider<ConversionsAPIMultiDestPublisher> capiPublisherProvider, Provider<PrivateConversionsAPIMultiDestPublisher> privateCAPIPublisherProvider, Provider<KinesisPublisher> kinesisPublisherProvider, Provider<CustomHttpMultiDestPublisher> customHttpMultiDestPublisherProvider, Provider<AudienceStoreMultiDestPublisher> audienceStorePublisherProvider) {
        return new DataPlaneModule_ProvidePipelineServiceSinksFactory(module, capiPublisherProvider, privateCAPIPublisherProvider, kinesisPublisherProvider, customHttpMultiDestPublisherProvider, audienceStorePublisherProvider);
    }

    public static List<PipelineSink> providePipelineServiceSinks(DataPlaneModule instance, ConversionsAPIMultiDestPublisher capiPublisher, PrivateConversionsAPIMultiDestPublisher privateCAPIPublisher, KinesisPublisher kinesisPublisher, CustomHttpMultiDestPublisher customHttpMultiDestPublisher, AudienceStoreMultiDestPublisher audienceStorePublisher) {
        return (List)Preconditions.checkNotNullFromProvides(instance.providePipelineServiceSinks(capiPublisher, privateCAPIPublisher, kinesisPublisher, customHttpMultiDestPublisher, audienceStorePublisher));
    }
}

