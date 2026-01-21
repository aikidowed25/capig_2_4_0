/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.BudgetNotification
 *  com.facebook.business.cloudbridge.budget.BudgetService
 *  com.facebook.business.cloudbridge.budget.CostService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.costmanagement;

import com.facebook.business.cloudbridge.budget.BudgetNotification;
import com.facebook.business.cloudbridge.budget.BudgetService;
import com.facebook.business.cloudbridge.budget.CostService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.data.CostDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.costmanagement.CostManagementQuery;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0082@\u00a2\u0006\u0002\u0010\u000bJ\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/costmanagement/CostManagementQuery;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "costService", "Lcom/facebook/business/cloudbridge/budget/CostService;", "budgetService", "Lcom/facebook/business/cloudbridge/budget/BudgetService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/budget/CostService;Lcom/facebook/business/cloudbridge/budget/BudgetService;)V", "costManagement", "Lcom/facebook/business/cloudbridge/hub/graphql/data/CostDTO;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CostManagementQuery {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final CostService costService;
    @NotNull
    private final BudgetService budgetService;

    @Inject
    public CostManagementQuery(@NotNull CloudBridgeScopes scopes, @NotNull CostService costService, @NotNull BudgetService budgetService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)costService, (String)"costService");
        Intrinsics.checkNotNullParameter((Object)budgetService, (String)"budgetService");
        this.scopes = scopes;
        this.costService = costService;
        this.budgetService = budgetService;
    }

    /*
     * Unable to fully structure code
     */
    private final Object costManagement(Continuation<? super CostDTO> $completion) {
        if (!($completion instanceof costManagement.1)) ** GOTO lbl-1000
        var17_2 = $completion;
        if ((var17_2.label & -2147483648) != 0) {
            var17_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                double D$0;
                double D$1;
                double D$2;
                double D$3;
                double D$4;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ CostManagementQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CostManagementQuery.access$costManagement(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var18_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.costService.getTotalCost((Continuation)$continuation);
                if (v0 == var18_4) {
                    return var18_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CostManagementQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                totalCost = ((Number)v0).doubleValue();
                $continuation.L$0 = this;
                $continuation.D$0 = totalCost;
                $continuation.label = 2;
                v1 = this.costService.getProjectedCost((Continuation)$continuation);
                if (v1 == var18_4) {
                    return var18_4;
                }
                ** GOTO lbl35
            }
            case 2: {
                totalCost = $continuation.D$0;
                this = (CostManagementQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                projectedCost = ((Number)v1).doubleValue();
                $continuation.L$0 = this;
                $continuation.D$0 = totalCost;
                $continuation.D$1 = projectedCost;
                $continuation.label = 3;
                v2 = this.costService.getPreviousMonthsAverageCost(6, (Continuation)$continuation);
                if (v2 == var18_4) {
                    return var18_4;
                }
                ** GOTO lbl50
            }
            case 3: {
                projectedCost = $continuation.D$1;
                totalCost = $continuation.D$0;
                this = (CostManagementQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl50:
                // 2 sources

                sixMonthsAverageCost = ((Number)v2).doubleValue();
                $continuation.L$0 = this;
                $continuation.D$0 = totalCost;
                $continuation.D$1 = projectedCost;
                $continuation.D$2 = sixMonthsAverageCost;
                $continuation.label = 4;
                v3 = this.costService.getPreviousMonthsAverageCost(1, (Continuation)$continuation);
                if (v3 == var18_4) {
                    return var18_4;
                }
                ** GOTO lbl67
            }
            case 4: {
                sixMonthsAverageCost = $continuation.D$2;
                projectedCost = $continuation.D$1;
                totalCost = $continuation.D$0;
                this = (CostManagementQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl67:
                // 2 sources

                prevMonthCost = ((Number)v3).doubleValue();
                $continuation.L$0 = this;
                $continuation.D$0 = totalCost;
                $continuation.D$1 = projectedCost;
                $continuation.D$2 = sixMonthsAverageCost;
                $continuation.D$3 = prevMonthCost;
                $continuation.label = 5;
                v4 = this.costService.isCostMonitoringEnabled((Continuation)$continuation);
                if (v4 == var18_4) {
                    return var18_4;
                }
                ** GOTO lbl86
            }
            case 5: {
                prevMonthCost = $continuation.D$3;
                sixMonthsAverageCost = $continuation.D$2;
                projectedCost = $continuation.D$1;
                totalCost = $continuation.D$0;
                this = (CostManagementQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl86:
                // 2 sources

                costMonitoringEnabled = (Boolean)v4;
                $continuation.L$0 = this;
                $continuation.D$0 = totalCost;
                $continuation.D$1 = projectedCost;
                $continuation.D$2 = sixMonthsAverageCost;
                $continuation.D$3 = prevMonthCost;
                $continuation.Z$0 = costMonitoringEnabled;
                $continuation.label = 6;
                v5 = this.budgetService.getBudgetLimit((Continuation)$continuation);
                if (v5 == var18_4) {
                    return var18_4;
                }
                ** GOTO lbl107
            }
            case 6: {
                costMonitoringEnabled = $continuation.Z$0;
                prevMonthCost = $continuation.D$3;
                sixMonthsAverageCost = $continuation.D$2;
                projectedCost = $continuation.D$1;
                totalCost = $continuation.D$0;
                this = (CostManagementQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl107:
                // 2 sources

                budgetLimit = ((Number)v5).doubleValue();
                $continuation.L$0 = null;
                $continuation.D$0 = totalCost;
                $continuation.D$1 = projectedCost;
                $continuation.D$2 = sixMonthsAverageCost;
                $continuation.D$3 = prevMonthCost;
                $continuation.Z$0 = costMonitoringEnabled;
                $continuation.D$4 = budgetLimit;
                $continuation.label = 7;
                v6 = this.budgetService.getBudgetNotification((Continuation)$continuation);
                if (v6 == var18_4) {
                    return var18_4;
                }
                ** GOTO lbl129
            }
            case 7: {
                budgetLimit = $continuation.D$4;
                costMonitoringEnabled = $continuation.Z$0;
                prevMonthCost = $continuation.D$3;
                sixMonthsAverageCost = $continuation.D$2;
                projectedCost = $continuation.D$1;
                totalCost = $continuation.D$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl129:
                // 2 sources

                budgetNotification = (BudgetNotification)v6;
                alertThresholds = budgetNotification.getAlertThresholds();
                budgetAlertEmails = budgetNotification.getSubscribers();
                return new CostDTO((double)var2_5, projectedCost, sixMonthsAverageCost, prevMonthCost, costMonitoringEnabled != false, budgetLimit, alertThresholds, budgetAlertEmails);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<CostDTO>> get() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super CostDTO>, Object>(this, null){
            int label;
            final /* synthetic */ CostManagementQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        this.label = 1;
                        Object object3 = CostManagementQuery.access$costManagement(this.this$0, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super CostDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ Object access$costManagement(CostManagementQuery $this, Continuation $completion) {
        return $this.costManagement((Continuation<? super CostDTO>)$completion);
    }
}

