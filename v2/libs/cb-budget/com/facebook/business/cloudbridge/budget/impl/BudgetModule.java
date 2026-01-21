/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.BudgetService
 *  com.facebook.business.cloudbridge.budget.CostService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.budget.impl;

import com.facebook.business.cloudbridge.budget.BudgetService;
import com.facebook.business.cloudbridge.budget.CostService;
import com.facebook.business.cloudbridge.budget.impl.NoopBudgetService;
import com.facebook.business.cloudbridge.budget.impl.NoopCostService;
import com.facebook.business.cloudbridge.budget.impl.aws.AWSBudgetService;
import com.facebook.business.cloudbridge.budget.impl.aws.AWSCostService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import dagger.Module;
import dagger.Provides;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J,\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/budget/impl/BudgetModule;", "", "()V", "providesBudgetService", "Lcom/facebook/business/cloudbridge/budget/BudgetService;", "awsBudgetService", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/budget/impl/aws/AWSBudgetService;", "noopBudgetService", "Lcom/facebook/business/cloudbridge/budget/impl/NoopBudgetService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "providesCostService", "Lcom/facebook/business/cloudbridge/budget/CostService;", "awsCostService", "Lcom/facebook/business/cloudbridge/budget/impl/aws/AWSCostService;", "noopCostService", "Lcom/facebook/business/cloudbridge/budget/impl/NoopCostService;", "signals.cloudbridge.v2.libs.cb-budget.jar-java17"})
public final class BudgetModule {
    @Provides
    @Singleton
    @NotNull
    public final CostService providesCostService(@NotNull Provider<AWSCostService> awsCostService, @NotNull Provider<NoopCostService> noopCostService, @NotNull ClusterMetadata clusterMetadata) {
        CostService costService;
        Intrinsics.checkNotNullParameter(awsCostService, (String)"awsCostService");
        Intrinsics.checkNotNullParameter(noopCostService, (String)"noopCostService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        if (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()] == 1) {
            Object object = awsCostService.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            costService = (CostService)object;
        } else {
            Object object = noopCostService.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            costService = (CostService)object;
        }
        return costService;
    }

    @Provides
    @Singleton
    @NotNull
    public final BudgetService providesBudgetService(@NotNull Provider<AWSBudgetService> awsBudgetService, @NotNull Provider<NoopBudgetService> noopBudgetService, @NotNull ClusterMetadata clusterMetadata) {
        BudgetService budgetService;
        Intrinsics.checkNotNullParameter(awsBudgetService, (String)"awsBudgetService");
        Intrinsics.checkNotNullParameter(noopBudgetService, (String)"noopBudgetService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        if (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()] == 1) {
            Object object = awsBudgetService.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            budgetService = (BudgetService)object;
        } else {
            Object object = noopBudgetService.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            budgetService = (BudgetService)object;
        }
        return budgetService;
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.AWS_APPRUNNER.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

