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
 *  software.amazon.awssdk.services.sts.StsClient
 */
package com.facebook.business.cloudbridge.budget.impl.aws;

import com.facebook.business.cloudbridge.budget.impl.aws.AWSBudgetService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.budgets.BudgetsClient;
import software.amazon.awssdk.services.sts.StsClient;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class AWSBudgetService_Factory
implements Factory<AWSBudgetService> {
    private final Provider<BudgetsClient> budgetClientProvider;
    private final Provider<StsClient> stsClientProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AWSBudgetService_Factory(Provider<BudgetsClient> budgetClientProvider, Provider<StsClient> stsClientProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.budgetClientProvider = budgetClientProvider;
        this.stsClientProvider = stsClientProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public AWSBudgetService get() {
        return AWSBudgetService_Factory.newInstance((BudgetsClient)this.budgetClientProvider.get(), (StsClient)this.stsClientProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AWSBudgetService_Factory create(Provider<BudgetsClient> budgetClientProvider, Provider<StsClient> stsClientProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AWSBudgetService_Factory(budgetClientProvider, stsClientProvider, clusterMetadataProvider);
    }

    public static AWSBudgetService newInstance(BudgetsClient budgetClient, StsClient stsClient, ClusterMetadata clusterMetadata) {
        return new AWSBudgetService(budgetClient, stsClient, clusterMetadata);
    }
}

