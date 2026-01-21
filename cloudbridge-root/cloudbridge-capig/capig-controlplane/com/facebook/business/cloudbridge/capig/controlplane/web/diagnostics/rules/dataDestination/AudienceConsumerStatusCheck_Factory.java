/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService
 *  com.facebook.business.audience.services.interfaces.AudienceService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination;

import com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService;
import com.facebook.business.audience.services.interfaces.AudienceService;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.AudienceConsumerStatusCheck;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceConsumerStatusCheck_Factory
implements Factory<AudienceConsumerStatusCheck> {
    private final Provider<AudienceConsumerService> audienceConsumerServiceProvider;
    private final Provider<DataDestinationManager> dataDestinationManagerProvider;
    private final Provider<AudienceService> audienceServiceProvider;

    public AudienceConsumerStatusCheck_Factory(Provider<AudienceConsumerService> audienceConsumerServiceProvider, Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<AudienceService> audienceServiceProvider) {
        this.audienceConsumerServiceProvider = audienceConsumerServiceProvider;
        this.dataDestinationManagerProvider = dataDestinationManagerProvider;
        this.audienceServiceProvider = audienceServiceProvider;
    }

    public AudienceConsumerStatusCheck get() {
        return AudienceConsumerStatusCheck_Factory.newInstance((AudienceConsumerService)this.audienceConsumerServiceProvider.get(), (DataDestinationManager)this.dataDestinationManagerProvider.get(), (AudienceService)this.audienceServiceProvider.get());
    }

    public static AudienceConsumerStatusCheck_Factory create(Provider<AudienceConsumerService> audienceConsumerServiceProvider, Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<AudienceService> audienceServiceProvider) {
        return new AudienceConsumerStatusCheck_Factory(audienceConsumerServiceProvider, dataDestinationManagerProvider, audienceServiceProvider);
    }

    public static AudienceConsumerStatusCheck newInstance(AudienceConsumerService audienceConsumerService, DataDestinationManager dataDestinationManager, AudienceService audienceService) {
        return new AudienceConsumerStatusCheck(audienceConsumerService, dataDestinationManager, audienceService);
    }
}

