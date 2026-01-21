/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.BudgetService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.costmanagement;

import com.facebook.business.cloudbridge.budget.BudgetService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.mutators.costmanagement.CostManagementMutation;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CostManagementMutation_Factory
implements Factory<CostManagementMutation> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<BudgetService> budgetServiceProvider;

    public CostManagementMutation_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<BudgetService> budgetServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.budgetServiceProvider = budgetServiceProvider;
    }

    public CostManagementMutation get() {
        return CostManagementMutation_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (BudgetService)this.budgetServiceProvider.get());
    }

    public static CostManagementMutation_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<BudgetService> budgetServiceProvider) {
        return new CostManagementMutation_Factory(scopesProvider, budgetServiceProvider);
    }

    public static CostManagementMutation newInstance(CloudBridgeScopes scopes, BudgetService budgetService) {
        return new CostManagementMutation(scopes, budgetService);
    }
}

