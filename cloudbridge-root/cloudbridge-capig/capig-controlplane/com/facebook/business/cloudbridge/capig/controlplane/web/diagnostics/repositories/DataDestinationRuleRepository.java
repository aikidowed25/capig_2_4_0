/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.repositories;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRule;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRuleRepository;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.AudienceConsumerStatusCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiAccessTokenStatusCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiDestinationStatusCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiEventMatchQualityAvailabilityCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiEventMatchQualityScoreCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.OutboundEventTrafficCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.PublishErrorRateCheck;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00140\u0013H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/repositories/DataDestinationRuleRepository;", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRuleRepository;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "capiDestinationStatusCheckRule", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiDestinationStatusCheck;", "capiAccessTokenStatusCheckRule", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiAccessTokenStatusCheck;", "audienceConsumerStatusCheckRule", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/AudienceConsumerStatusCheck;", "outboundEventTrafficCheckRule", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/OutboundEventTrafficCheck;", "capiEventMatchQualityScoreCheckRule", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiEventMatchQualityScoreCheck;", "capiEventMatchQualityAvailabilityCheckRule", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiEventMatchQualityAvailabilityCheck;", "publishErrorRateCheckRule", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/PublishErrorRateCheck;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiDestinationStatusCheck;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiAccessTokenStatusCheck;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/AudienceConsumerStatusCheck;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/OutboundEventTrafficCheck;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiEventMatchQualityScoreCheck;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/CapiEventMatchQualityAvailabilityCheck;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataDestination/PublishErrorRateCheck;)V", "getRules", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataDestinationRuleRepository
implements CapigNotificationDiagnosticRuleRepository<DataDestinationDTO> {
    @NotNull
    private final CapiDestinationStatusCheck capiDestinationStatusCheckRule;
    @NotNull
    private final CapiAccessTokenStatusCheck capiAccessTokenStatusCheckRule;
    @NotNull
    private final AudienceConsumerStatusCheck audienceConsumerStatusCheckRule;
    @NotNull
    private final OutboundEventTrafficCheck outboundEventTrafficCheckRule;
    @NotNull
    private final CapiEventMatchQualityScoreCheck capiEventMatchQualityScoreCheckRule;
    @NotNull
    private final CapiEventMatchQualityAvailabilityCheck capiEventMatchQualityAvailabilityCheckRule;
    @NotNull
    private final PublishErrorRateCheck publishErrorRateCheckRule;

    @Inject
    public DataDestinationRuleRepository(@NotNull CapiDestinationStatusCheck capiDestinationStatusCheckRule, @NotNull CapiAccessTokenStatusCheck capiAccessTokenStatusCheckRule, @NotNull AudienceConsumerStatusCheck audienceConsumerStatusCheckRule, @NotNull OutboundEventTrafficCheck outboundEventTrafficCheckRule, @NotNull CapiEventMatchQualityScoreCheck capiEventMatchQualityScoreCheckRule, @NotNull CapiEventMatchQualityAvailabilityCheck capiEventMatchQualityAvailabilityCheckRule, @NotNull PublishErrorRateCheck publishErrorRateCheckRule) {
        Intrinsics.checkNotNullParameter((Object)capiDestinationStatusCheckRule, (String)"capiDestinationStatusCheckRule");
        Intrinsics.checkNotNullParameter((Object)capiAccessTokenStatusCheckRule, (String)"capiAccessTokenStatusCheckRule");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerStatusCheckRule, (String)"audienceConsumerStatusCheckRule");
        Intrinsics.checkNotNullParameter((Object)outboundEventTrafficCheckRule, (String)"outboundEventTrafficCheckRule");
        Intrinsics.checkNotNullParameter((Object)capiEventMatchQualityScoreCheckRule, (String)"capiEventMatchQualityScoreCheckRule");
        Intrinsics.checkNotNullParameter((Object)capiEventMatchQualityAvailabilityCheckRule, (String)"capiEventMatchQualityAvailabilityCheckRule");
        Intrinsics.checkNotNullParameter((Object)publishErrorRateCheckRule, (String)"publishErrorRateCheckRule");
        this.capiDestinationStatusCheckRule = capiDestinationStatusCheckRule;
        this.capiAccessTokenStatusCheckRule = capiAccessTokenStatusCheckRule;
        this.audienceConsumerStatusCheckRule = audienceConsumerStatusCheckRule;
        this.outboundEventTrafficCheckRule = outboundEventTrafficCheckRule;
        this.capiEventMatchQualityScoreCheckRule = capiEventMatchQualityScoreCheckRule;
        this.capiEventMatchQualityAvailabilityCheckRule = capiEventMatchQualityAvailabilityCheckRule;
        this.publishErrorRateCheckRule = publishErrorRateCheckRule;
    }

    @Override
    @NotNull
    public List<CapigNotificationDiagnosticRule<DataDestinationDTO>> getRules() {
        Object[] objectArray = new CapigNotificationDiagnosticRule[]{this.capiDestinationStatusCheckRule, this.capiAccessTokenStatusCheckRule, this.audienceConsumerStatusCheckRule, this.outboundEventTrafficCheckRule, this.capiEventMatchQualityScoreCheckRule, this.capiEventMatchQualityAvailabilityCheckRule, this.publishErrorRateCheckRule};
        return CollectionsKt.listOf((Object[])objectArray);
    }
}

