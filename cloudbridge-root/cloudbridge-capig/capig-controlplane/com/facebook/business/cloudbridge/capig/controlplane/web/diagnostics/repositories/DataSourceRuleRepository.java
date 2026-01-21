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

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRule;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRuleRepository;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.AHSDKUpgradeCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.DataDestinationLinkingStatusCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.InboundEventTrafficCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.MetaPixelInstanceStatusCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.PurchaseEventCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.SKAdNetworkConfigCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.SelectedEventTrafficCheck;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00140\u0013H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/repositories/DataSourceRuleRepository;", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRuleRepository;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "ahsdkUpgradeRule", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/AHSDKUpgradeCheck;", "dataDestinationLinkingStatusRule", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/DataDestinationLinkingStatusCheck;", "inboundEventTrafficRule", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/InboundEventTrafficCheck;", "purchaseEventRule", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/PurchaseEventCheck;", "selectedEventTrafficRule", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/SelectedEventTrafficCheck;", "skAdNetworkConfigRule", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/SKAdNetworkConfigCheck;", "metaPixelOnboardedInstanceStatusCheck", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/MetaPixelInstanceStatusCheck;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/AHSDKUpgradeCheck;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/DataDestinationLinkingStatusCheck;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/InboundEventTrafficCheck;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/PurchaseEventCheck;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/SelectedEventTrafficCheck;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/SKAdNetworkConfigCheck;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/rules/dataSource/MetaPixelInstanceStatusCheck;)V", "getRules", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataSourceRuleRepository
implements CapigNotificationDiagnosticRuleRepository<DataSourceDTO> {
    @NotNull
    private final AHSDKUpgradeCheck ahsdkUpgradeRule;
    @NotNull
    private final DataDestinationLinkingStatusCheck dataDestinationLinkingStatusRule;
    @NotNull
    private final InboundEventTrafficCheck inboundEventTrafficRule;
    @NotNull
    private final PurchaseEventCheck purchaseEventRule;
    @NotNull
    private final SelectedEventTrafficCheck selectedEventTrafficRule;
    @NotNull
    private final SKAdNetworkConfigCheck skAdNetworkConfigRule;
    @NotNull
    private final MetaPixelInstanceStatusCheck metaPixelOnboardedInstanceStatusCheck;

    @Inject
    public DataSourceRuleRepository(@NotNull AHSDKUpgradeCheck ahsdkUpgradeRule, @NotNull DataDestinationLinkingStatusCheck dataDestinationLinkingStatusRule, @NotNull InboundEventTrafficCheck inboundEventTrafficRule, @NotNull PurchaseEventCheck purchaseEventRule, @NotNull SelectedEventTrafficCheck selectedEventTrafficRule, @NotNull SKAdNetworkConfigCheck skAdNetworkConfigRule, @NotNull MetaPixelInstanceStatusCheck metaPixelOnboardedInstanceStatusCheck) {
        Intrinsics.checkNotNullParameter((Object)ahsdkUpgradeRule, (String)"ahsdkUpgradeRule");
        Intrinsics.checkNotNullParameter((Object)dataDestinationLinkingStatusRule, (String)"dataDestinationLinkingStatusRule");
        Intrinsics.checkNotNullParameter((Object)inboundEventTrafficRule, (String)"inboundEventTrafficRule");
        Intrinsics.checkNotNullParameter((Object)purchaseEventRule, (String)"purchaseEventRule");
        Intrinsics.checkNotNullParameter((Object)selectedEventTrafficRule, (String)"selectedEventTrafficRule");
        Intrinsics.checkNotNullParameter((Object)skAdNetworkConfigRule, (String)"skAdNetworkConfigRule");
        Intrinsics.checkNotNullParameter((Object)metaPixelOnboardedInstanceStatusCheck, (String)"metaPixelOnboardedInstanceStatusCheck");
        this.ahsdkUpgradeRule = ahsdkUpgradeRule;
        this.dataDestinationLinkingStatusRule = dataDestinationLinkingStatusRule;
        this.inboundEventTrafficRule = inboundEventTrafficRule;
        this.purchaseEventRule = purchaseEventRule;
        this.selectedEventTrafficRule = selectedEventTrafficRule;
        this.skAdNetworkConfigRule = skAdNetworkConfigRule;
        this.metaPixelOnboardedInstanceStatusCheck = metaPixelOnboardedInstanceStatusCheck;
    }

    @Override
    @NotNull
    public List<CapigNotificationDiagnosticRule<DataSourceDTO>> getRules() {
        Object[] objectArray = new CapigNotificationDiagnosticRule[]{this.ahsdkUpgradeRule, this.dataDestinationLinkingStatusRule, this.inboundEventTrafficRule, this.purchaseEventRule, this.selectedEventTrafficRule, this.skAdNetworkConfigRule, this.metaPixelOnboardedInstanceStatusCheck};
        return CollectionsKt.listOf((Object[])objectArray);
    }
}

