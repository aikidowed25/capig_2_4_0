/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.repositories;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.repositories.DataDestinationRuleRepository;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.AudienceConsumerStatusCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiAccessTokenStatusCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiDestinationStatusCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiEventMatchQualityAvailabilityCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiEventMatchQualityScoreCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.OutboundEventTrafficCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.PublishErrorRateCheck;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataDestinationRuleRepository_Factory
implements Factory<DataDestinationRuleRepository> {
    private final Provider<CapiDestinationStatusCheck> capiDestinationStatusCheckRuleProvider;
    private final Provider<CapiAccessTokenStatusCheck> capiAccessTokenStatusCheckRuleProvider;
    private final Provider<AudienceConsumerStatusCheck> audienceConsumerStatusCheckRuleProvider;
    private final Provider<OutboundEventTrafficCheck> outboundEventTrafficCheckRuleProvider;
    private final Provider<CapiEventMatchQualityScoreCheck> capiEventMatchQualityScoreCheckRuleProvider;
    private final Provider<CapiEventMatchQualityAvailabilityCheck> capiEventMatchQualityAvailabilityCheckRuleProvider;
    private final Provider<PublishErrorRateCheck> publishErrorRateCheckRuleProvider;

    public DataDestinationRuleRepository_Factory(Provider<CapiDestinationStatusCheck> capiDestinationStatusCheckRuleProvider, Provider<CapiAccessTokenStatusCheck> capiAccessTokenStatusCheckRuleProvider, Provider<AudienceConsumerStatusCheck> audienceConsumerStatusCheckRuleProvider, Provider<OutboundEventTrafficCheck> outboundEventTrafficCheckRuleProvider, Provider<CapiEventMatchQualityScoreCheck> capiEventMatchQualityScoreCheckRuleProvider, Provider<CapiEventMatchQualityAvailabilityCheck> capiEventMatchQualityAvailabilityCheckRuleProvider, Provider<PublishErrorRateCheck> publishErrorRateCheckRuleProvider) {
        this.capiDestinationStatusCheckRuleProvider = capiDestinationStatusCheckRuleProvider;
        this.capiAccessTokenStatusCheckRuleProvider = capiAccessTokenStatusCheckRuleProvider;
        this.audienceConsumerStatusCheckRuleProvider = audienceConsumerStatusCheckRuleProvider;
        this.outboundEventTrafficCheckRuleProvider = outboundEventTrafficCheckRuleProvider;
        this.capiEventMatchQualityScoreCheckRuleProvider = capiEventMatchQualityScoreCheckRuleProvider;
        this.capiEventMatchQualityAvailabilityCheckRuleProvider = capiEventMatchQualityAvailabilityCheckRuleProvider;
        this.publishErrorRateCheckRuleProvider = publishErrorRateCheckRuleProvider;
    }

    public DataDestinationRuleRepository get() {
        return DataDestinationRuleRepository_Factory.newInstance((CapiDestinationStatusCheck)this.capiDestinationStatusCheckRuleProvider.get(), (CapiAccessTokenStatusCheck)this.capiAccessTokenStatusCheckRuleProvider.get(), (AudienceConsumerStatusCheck)this.audienceConsumerStatusCheckRuleProvider.get(), (OutboundEventTrafficCheck)this.outboundEventTrafficCheckRuleProvider.get(), (CapiEventMatchQualityScoreCheck)this.capiEventMatchQualityScoreCheckRuleProvider.get(), (CapiEventMatchQualityAvailabilityCheck)this.capiEventMatchQualityAvailabilityCheckRuleProvider.get(), (PublishErrorRateCheck)this.publishErrorRateCheckRuleProvider.get());
    }

    public static DataDestinationRuleRepository_Factory create(Provider<CapiDestinationStatusCheck> capiDestinationStatusCheckRuleProvider, Provider<CapiAccessTokenStatusCheck> capiAccessTokenStatusCheckRuleProvider, Provider<AudienceConsumerStatusCheck> audienceConsumerStatusCheckRuleProvider, Provider<OutboundEventTrafficCheck> outboundEventTrafficCheckRuleProvider, Provider<CapiEventMatchQualityScoreCheck> capiEventMatchQualityScoreCheckRuleProvider, Provider<CapiEventMatchQualityAvailabilityCheck> capiEventMatchQualityAvailabilityCheckRuleProvider, Provider<PublishErrorRateCheck> publishErrorRateCheckRuleProvider) {
        return new DataDestinationRuleRepository_Factory(capiDestinationStatusCheckRuleProvider, capiAccessTokenStatusCheckRuleProvider, audienceConsumerStatusCheckRuleProvider, outboundEventTrafficCheckRuleProvider, capiEventMatchQualityScoreCheckRuleProvider, capiEventMatchQualityAvailabilityCheckRuleProvider, publishErrorRateCheckRuleProvider);
    }

    public static DataDestinationRuleRepository newInstance(CapiDestinationStatusCheck capiDestinationStatusCheckRule, CapiAccessTokenStatusCheck capiAccessTokenStatusCheckRule, AudienceConsumerStatusCheck audienceConsumerStatusCheckRule, OutboundEventTrafficCheck outboundEventTrafficCheckRule, CapiEventMatchQualityScoreCheck capiEventMatchQualityScoreCheckRule, CapiEventMatchQualityAvailabilityCheck capiEventMatchQualityAvailabilityCheckRule, PublishErrorRateCheck publishErrorRateCheckRule) {
        return new DataDestinationRuleRepository(capiDestinationStatusCheckRule, capiAccessTokenStatusCheckRule, audienceConsumerStatusCheckRule, outboundEventTrafficCheckRule, capiEventMatchQualityScoreCheckRule, capiEventMatchQualityAvailabilityCheckRule, publishErrorRateCheckRule);
    }
}

