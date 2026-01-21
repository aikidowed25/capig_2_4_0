/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.BudgetService
 *  com.facebook.business.cloudbridge.budget.CostService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.costmanagement;

import com.facebook.business.cloudbridge.budget.BudgetService;
import com.facebook.business.cloudbridge.budget.CostService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.costmanagement.CostManagementQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CostManagementQuery_Factory
implements Factory<CostManagementQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<CostService> costServiceProvider;
    private final Provider<BudgetService> budgetServiceProvider;

    public CostManagementQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<CostService> costServiceProvider, Provider<BudgetService> budgetServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.costServiceProvider = costServiceProvider;
        this.budgetServiceProvider = budgetServiceProvider;
    }

    public CostManagementQuery get() {
        return CostManagementQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (CostService)this.costServiceProvider.get(), (BudgetService)this.budgetServiceProvider.get());
    }

    public static CostManagementQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<CostService> costServiceProvider, Provider<BudgetService> budgetServiceProvider) {
        return new CostManagementQuery_Factory(scopesProvider, costServiceProvider, budgetServiceProvider);
    }

    public static CostManagementQuery newInstance(CloudBridgeScopes scopes, CostService costService, BudgetService budgetService) {
        return new CostManagementQuery(scopes, costService, budgetService);
    }
}

