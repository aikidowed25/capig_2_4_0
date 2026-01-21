/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.jinja.Jinja
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.GatewayWhatsAppManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.service;

import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceWebhookService;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.jinja.Jinja;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.GatewayWhatsAppManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataSourceWebhookService_Factory
implements Factory<DataSourceWebhookService> {
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<GatewayWhatsAppManager> gatewayWhatsAppManagerProvider;
    private final Provider<GenericWebhookManager> genericWebhookManagerProvider;
    private final Provider<Jinja> jinjaProvider;

    public DataSourceWebhookService_Factory(Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<GatewayWhatsAppManager> gatewayWhatsAppManagerProvider, Provider<GenericWebhookManager> genericWebhookManagerProvider, Provider<Jinja> jinjaProvider) {
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.gatewayWhatsAppManagerProvider = gatewayWhatsAppManagerProvider;
        this.genericWebhookManagerProvider = genericWebhookManagerProvider;
        this.jinjaProvider = jinjaProvider;
    }

    public DataSourceWebhookService get() {
        return DataSourceWebhookService_Factory.newInstance((AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (GatewayWhatsAppManager)this.gatewayWhatsAppManagerProvider.get(), (GenericWebhookManager)this.genericWebhookManagerProvider.get(), (Jinja)this.jinjaProvider.get());
    }

    public static DataSourceWebhookService_Factory create(Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<GatewayWhatsAppManager> gatewayWhatsAppManagerProvider, Provider<GenericWebhookManager> genericWebhookManagerProvider, Provider<Jinja> jinjaProvider) {
        return new DataSourceWebhookService_Factory(ahpConfigFeaturesProvider, gatewayWhatsAppManagerProvider, genericWebhookManagerProvider, jinjaProvider);
    }

    public static DataSourceWebhookService newInstance(AHPConfigFeatures ahpConfigFeatures, GatewayWhatsAppManager gatewayWhatsAppManager, GenericWebhookManager genericWebhookManager, Jinja jinja) {
        return new DataSourceWebhookService(ahpConfigFeatures, gatewayWhatsAppManager, genericWebhookManager, jinja);
    }
}

