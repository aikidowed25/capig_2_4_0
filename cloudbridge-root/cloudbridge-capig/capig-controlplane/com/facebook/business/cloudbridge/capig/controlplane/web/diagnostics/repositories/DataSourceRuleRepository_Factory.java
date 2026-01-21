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

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.repositories.DataSourceRuleRepository;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.AHSDKUpgradeCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.DataDestinationLinkingStatusCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.InboundEventTrafficCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.MetaPixelInstanceStatusCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.PurchaseEventCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.SKAdNetworkConfigCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.SelectedEventTrafficCheck;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataSourceRuleRepository_Factory
implements Factory<DataSourceRuleRepository> {
    private final Provider<AHSDKUpgradeCheck> ahsdkUpgradeRuleProvider;
    private final Provider<DataDestinationLinkingStatusCheck> dataDestinationLinkingStatusRuleProvider;
    private final Provider<InboundEventTrafficCheck> inboundEventTrafficRuleProvider;
    private final Provider<PurchaseEventCheck> purchaseEventRuleProvider;
    private final Provider<SelectedEventTrafficCheck> selectedEventTrafficRuleProvider;
    private final Provider<SKAdNetworkConfigCheck> skAdNetworkConfigRuleProvider;
    private final Provider<MetaPixelInstanceStatusCheck> metaPixelOnboardedInstanceStatusCheckProvider;

    public DataSourceRuleRepository_Factory(Provider<AHSDKUpgradeCheck> ahsdkUpgradeRuleProvider, Provider<DataDestinationLinkingStatusCheck> dataDestinationLinkingStatusRuleProvider, Provider<InboundEventTrafficCheck> inboundEventTrafficRuleProvider, Provider<PurchaseEventCheck> purchaseEventRuleProvider, Provider<SelectedEventTrafficCheck> selectedEventTrafficRuleProvider, Provider<SKAdNetworkConfigCheck> skAdNetworkConfigRuleProvider, Provider<MetaPixelInstanceStatusCheck> metaPixelOnboardedInstanceStatusCheckProvider) {
        this.ahsdkUpgradeRuleProvider = ahsdkUpgradeRuleProvider;
        this.dataDestinationLinkingStatusRuleProvider = dataDestinationLinkingStatusRuleProvider;
        this.inboundEventTrafficRuleProvider = inboundEventTrafficRuleProvider;
        this.purchaseEventRuleProvider = purchaseEventRuleProvider;
        this.selectedEventTrafficRuleProvider = selectedEventTrafficRuleProvider;
        this.skAdNetworkConfigRuleProvider = skAdNetworkConfigRuleProvider;
        this.metaPixelOnboardedInstanceStatusCheckProvider = metaPixelOnboardedInstanceStatusCheckProvider;
    }

    public DataSourceRuleRepository get() {
        return DataSourceRuleRepository_Factory.newInstance((AHSDKUpgradeCheck)this.ahsdkUpgradeRuleProvider.get(), (DataDestinationLinkingStatusCheck)this.dataDestinationLinkingStatusRuleProvider.get(), (InboundEventTrafficCheck)this.inboundEventTrafficRuleProvider.get(), (PurchaseEventCheck)this.purchaseEventRuleProvider.get(), (SelectedEventTrafficCheck)this.selectedEventTrafficRuleProvider.get(), (SKAdNetworkConfigCheck)this.skAdNetworkConfigRuleProvider.get(), (MetaPixelInstanceStatusCheck)this.metaPixelOnboardedInstanceStatusCheckProvider.get());
    }

    public static DataSourceRuleRepository_Factory create(Provider<AHSDKUpgradeCheck> ahsdkUpgradeRuleProvider, Provider<DataDestinationLinkingStatusCheck> dataDestinationLinkingStatusRuleProvider, Provider<InboundEventTrafficCheck> inboundEventTrafficRuleProvider, Provider<PurchaseEventCheck> purchaseEventRuleProvider, Provider<SelectedEventTrafficCheck> selectedEventTrafficRuleProvider, Provider<SKAdNetworkConfigCheck> skAdNetworkConfigRuleProvider, Provider<MetaPixelInstanceStatusCheck> metaPixelOnboardedInstanceStatusCheckProvider) {
        return new DataSourceRuleRepository_Factory(ahsdkUpgradeRuleProvider, dataDestinationLinkingStatusRuleProvider, inboundEventTrafficRuleProvider, purchaseEventRuleProvider, selectedEventTrafficRuleProvider, skAdNetworkConfigRuleProvider, metaPixelOnboardedInstanceStatusCheckProvider);
    }

    public static DataSourceRuleRepository newInstance(AHSDKUpgradeCheck ahsdkUpgradeRule, DataDestinationLinkingStatusCheck dataDestinationLinkingStatusRule, InboundEventTrafficCheck inboundEventTrafficRule, PurchaseEventCheck purchaseEventRule, SelectedEventTrafficCheck selectedEventTrafficRule, SKAdNetworkConfigCheck skAdNetworkConfigRule, MetaPixelInstanceStatusCheck metaPixelOnboardedInstanceStatusCheck) {
        return new DataSourceRuleRepository(ahsdkUpgradeRule, dataDestinationLinkingStatusRule, inboundEventTrafficRule, purchaseEventRule, selectedEventTrafficRule, skAdNetworkConfigRule, metaPixelOnboardedInstanceStatusCheck);
    }
}

