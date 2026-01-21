/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.CostService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.budget.impl;

import com.facebook.business.cloudbridge.budget.CostService;
import com.facebook.business.cloudbridge.budget.impl.BudgetModule;
import com.facebook.business.cloudbridge.budget.impl.NoopCostService;
import com.facebook.business.cloudbridge.budget.impl.aws.AWSCostService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class BudgetModule_ProvidesCostServiceFactory
implements Factory<CostService> {
    private final BudgetModule module;
    private final Provider<AWSCostService> awsCostServiceProvider;
    private final Provider<NoopCostService> noopCostServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public BudgetModule_ProvidesCostServiceFactory(BudgetModule module, Provider<AWSCostService> awsCostServiceProvider, Provider<NoopCostService> noopCostServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.awsCostServiceProvider = awsCostServiceProvider;
        this.noopCostServiceProvider = noopCostServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CostService get() {
        return BudgetModule_ProvidesCostServiceFactory.providesCostService(this.module, this.awsCostServiceProvider, this.noopCostServiceProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static BudgetModule_ProvidesCostServiceFactory create(BudgetModule module, Provider<AWSCostService> awsCostServiceProvider, Provider<NoopCostService> noopCostServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new BudgetModule_ProvidesCostServiceFactory(module, awsCostServiceProvider, noopCostServiceProvider, clusterMetadataProvider);
    }

    public static CostService providesCostService(BudgetModule instance, Provider<AWSCostService> awsCostService, Provider<NoopCostService> noopCostService, ClusterMetadata clusterMetadata) {
        return (CostService)Preconditions.checkNotNullFromProvides((Object)instance.providesCostService(awsCostService, noopCostService, clusterMetadata));
    }
}

