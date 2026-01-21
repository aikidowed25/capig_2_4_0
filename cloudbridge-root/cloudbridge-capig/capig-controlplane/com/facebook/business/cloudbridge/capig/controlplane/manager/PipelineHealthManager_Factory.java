/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.notification.NotificationService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineHealthManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineHealthManagerMetrics;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.notification.NotificationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PipelineHealthManager_Factory
implements Factory<PipelineHealthManager> {
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<PipelineHealthManagerMetrics> pipelineHealthManagerMetricsProvider;
    private final Provider<NotificationService> notificationServiceProvider;
    private final Provider<AHPConfigFeatures> featuresProvider;

    public PipelineHealthManager_Factory(Provider<PipelineManager> pipelineManagerProvider, Provider<PipelineHealthManagerMetrics> pipelineHealthManagerMetricsProvider, Provider<NotificationService> notificationServiceProvider, Provider<AHPConfigFeatures> featuresProvider) {
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.pipelineHealthManagerMetricsProvider = pipelineHealthManagerMetricsProvider;
        this.notificationServiceProvider = notificationServiceProvider;
        this.featuresProvider = featuresProvider;
    }

    public PipelineHealthManager get() {
        return PipelineHealthManager_Factory.newInstance((PipelineManager)this.pipelineManagerProvider.get(), (PipelineHealthManagerMetrics)this.pipelineHealthManagerMetricsProvider.get(), (NotificationService)this.notificationServiceProvider.get(), (AHPConfigFeatures)this.featuresProvider.get());
    }

    public static PipelineHealthManager_Factory create(Provider<PipelineManager> pipelineManagerProvider, Provider<PipelineHealthManagerMetrics> pipelineHealthManagerMetricsProvider, Provider<NotificationService> notificationServiceProvider, Provider<AHPConfigFeatures> featuresProvider) {
        return new PipelineHealthManager_Factory(pipelineManagerProvider, pipelineHealthManagerMetricsProvider, notificationServiceProvider, featuresProvider);
    }

    public static PipelineHealthManager newInstance(PipelineManager pipelineManager, PipelineHealthManagerMetrics pipelineHealthManagerMetrics, NotificationService notificationService, AHPConfigFeatures features) {
        return new PipelineHealthManager(pipelineManager, pipelineHealthManagerMetrics, notificationService, features);
    }
}

