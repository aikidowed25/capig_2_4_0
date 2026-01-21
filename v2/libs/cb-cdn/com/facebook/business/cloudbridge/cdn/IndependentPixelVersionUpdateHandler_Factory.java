/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cdn.CDNService
 *  com.facebook.business.cloudbridge.commons.update.UpdateChecker
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.cdn.CDNService;
import com.facebook.business.cloudbridge.cdn.IndependentPixelVersionUpdateHandler;
import com.facebook.business.cloudbridge.commons.update.UpdateChecker;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class IndependentPixelVersionUpdateHandler_Factory
implements Factory<IndependentPixelVersionUpdateHandler> {
    private final Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider;
    private final Provider<CDNService> cdnServiceProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<UpdateChecker> updateCheckerProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public IndependentPixelVersionUpdateHandler_Factory(Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider, Provider<CDNService> cdnServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<UpdateChecker> updateCheckerProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.infraTelemetryPublisherProvider = infraTelemetryPublisherProvider;
        this.cdnServiceProvider = cdnServiceProvider;
        this.configDaoProvider = configDaoProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.updateCheckerProvider = updateCheckerProvider;
        this.executorProvider = executorProvider;
    }

    public IndependentPixelVersionUpdateHandler get() {
        IndependentPixelVersionUpdateHandler instance = IndependentPixelVersionUpdateHandler_Factory.newInstance((InfraTelemetryPublisher)this.infraTelemetryPublisherProvider.get(), (CDNService)this.cdnServiceProvider.get(), (ConfigDao)this.configDaoProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (UpdateChecker)this.updateCheckerProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor(instance, (SchedulerTaskExecutor)this.executorProvider.get());
        return instance;
    }

    public static IndependentPixelVersionUpdateHandler_Factory create(Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider, Provider<CDNService> cdnServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<UpdateChecker> updateCheckerProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new IndependentPixelVersionUpdateHandler_Factory(infraTelemetryPublisherProvider, cdnServiceProvider, configDaoProvider, ahpConfigFeaturesProvider, updateCheckerProvider, executorProvider);
    }

    public static IndependentPixelVersionUpdateHandler newInstance(InfraTelemetryPublisher infraTelemetryPublisher, CDNService cdnService, ConfigDao configDao, AHPConfigFeatures ahpConfigFeatures, UpdateChecker updateChecker) {
        return new IndependentPixelVersionUpdateHandler(infraTelemetryPublisher, cdnService, configDao, ahpConfigFeatures, updateChecker);
    }
}

