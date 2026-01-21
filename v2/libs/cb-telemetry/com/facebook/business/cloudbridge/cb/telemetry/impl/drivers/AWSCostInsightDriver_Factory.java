/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.budgets.BudgetsClient
 *  software.amazon.awssdk.services.costexplorer.CostExplorerClient
 *  software.amazon.awssdk.services.sts.StsClient
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers;

import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.AWSCostInsightDriver;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.budgets.BudgetsClient;
import software.amazon.awssdk.services.costexplorer.CostExplorerClient;
import software.amazon.awssdk.services.sts.StsClient;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class AWSCostInsightDriver_Factory
implements Factory<AWSCostInsightDriver> {
    private final Provider<CostExplorerClient> costExplorerClientProvider;
    private final Provider<BudgetsClient> budgetClientProvider;
    private final Provider<StsClient> stsClientProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AWSCostInsightDriver_Factory(Provider<CostExplorerClient> costExplorerClientProvider, Provider<BudgetsClient> budgetClientProvider, Provider<StsClient> stsClientProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.costExplorerClientProvider = costExplorerClientProvider;
        this.budgetClientProvider = budgetClientProvider;
        this.stsClientProvider = stsClientProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public AWSCostInsightDriver get() {
        return AWSCostInsightDriver_Factory.newInstance((CostExplorerClient)this.costExplorerClientProvider.get(), (BudgetsClient)this.budgetClientProvider.get(), (StsClient)this.stsClientProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AWSCostInsightDriver_Factory create(Provider<CostExplorerClient> costExplorerClientProvider, Provider<BudgetsClient> budgetClientProvider, Provider<StsClient> stsClientProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AWSCostInsightDriver_Factory(costExplorerClientProvider, budgetClientProvider, stsClientProvider, clusterMetadataProvider);
    }

    public static AWSCostInsightDriver newInstance(CostExplorerClient costExplorerClient, BudgetsClient budgetClient, StsClient stsClient, ClusterMetadata clusterMetadata) {
        return new AWSCostInsightDriver(costExplorerClient, budgetClient, stsClient, clusterMetadata);
    }
}

