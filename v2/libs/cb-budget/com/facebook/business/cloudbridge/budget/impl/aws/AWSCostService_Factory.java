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
package com.facebook.business.cloudbridge.budget.impl.aws;

import com.facebook.business.cloudbridge.budget.impl.aws.AWSCostService;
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
public final class AWSCostService_Factory
implements Factory<AWSCostService> {
    private final Provider<CostExplorerClient> costExplorerClientProvider;
    private final Provider<BudgetsClient> budgetClientProvider;
    private final Provider<StsClient> stsClientProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AWSCostService_Factory(Provider<CostExplorerClient> costExplorerClientProvider, Provider<BudgetsClient> budgetClientProvider, Provider<StsClient> stsClientProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.costExplorerClientProvider = costExplorerClientProvider;
        this.budgetClientProvider = budgetClientProvider;
        this.stsClientProvider = stsClientProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public AWSCostService get() {
        return AWSCostService_Factory.newInstance((CostExplorerClient)this.costExplorerClientProvider.get(), (BudgetsClient)this.budgetClientProvider.get(), (StsClient)this.stsClientProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AWSCostService_Factory create(Provider<CostExplorerClient> costExplorerClientProvider, Provider<BudgetsClient> budgetClientProvider, Provider<StsClient> stsClientProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AWSCostService_Factory(costExplorerClientProvider, budgetClientProvider, stsClientProvider, clusterMetadataProvider);
    }

    public static AWSCostService newInstance(CostExplorerClient costExplorerClient, BudgetsClient budgetClient, StsClient stsClient, ClusterMetadata clusterMetadata) {
        return new AWSCostService(costExplorerClient, budgetClient, stsClient, clusterMetadata);
    }
}

