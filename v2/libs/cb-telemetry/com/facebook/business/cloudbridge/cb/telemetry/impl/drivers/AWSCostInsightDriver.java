/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.ResourceCostModel
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.CostInsightDriver
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.budgets.BudgetsClient
 *  software.amazon.awssdk.services.budgets.model.DescribeBudgetRequest
 *  software.amazon.awssdk.services.budgets.model.DescribeBudgetResponse
 *  software.amazon.awssdk.services.costexplorer.CostExplorerClient
 *  software.amazon.awssdk.services.costexplorer.model.DateInterval
 *  software.amazon.awssdk.services.costexplorer.model.Expression
 *  software.amazon.awssdk.services.costexplorer.model.GetCostAndUsageRequest
 *  software.amazon.awssdk.services.costexplorer.model.GetCostAndUsageRequest$Builder
 *  software.amazon.awssdk.services.costexplorer.model.Granularity
 *  software.amazon.awssdk.services.costexplorer.model.Group
 *  software.amazon.awssdk.services.costexplorer.model.GroupDefinition
 *  software.amazon.awssdk.services.costexplorer.model.GroupDefinitionType
 *  software.amazon.awssdk.services.costexplorer.model.MetricValue
 *  software.amazon.awssdk.services.costexplorer.model.ResultByTime
 *  software.amazon.awssdk.services.costexplorer.model.TagValues
 *  software.amazon.awssdk.services.sts.StsClient
 *  software.amazon.awssdk.services.sts.model.GetCallerIdentityResponse
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers;

import com.facebook.business.cloudbridge.budget.ResourceCostModel;
import com.facebook.business.cloudbridge.cb.telemetry.drivers.CostInsightDriver;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.budgets.BudgetsClient;
import software.amazon.awssdk.services.budgets.model.DescribeBudgetRequest;
import software.amazon.awssdk.services.budgets.model.DescribeBudgetResponse;
import software.amazon.awssdk.services.costexplorer.CostExplorerClient;
import software.amazon.awssdk.services.costexplorer.model.DateInterval;
import software.amazon.awssdk.services.costexplorer.model.Expression;
import software.amazon.awssdk.services.costexplorer.model.GetCostAndUsageRequest;
import software.amazon.awssdk.services.costexplorer.model.Granularity;
import software.amazon.awssdk.services.costexplorer.model.Group;
import software.amazon.awssdk.services.costexplorer.model.GroupDefinition;
import software.amazon.awssdk.services.costexplorer.model.GroupDefinitionType;
import software.amazon.awssdk.services.costexplorer.model.MetricValue;
import software.amazon.awssdk.services.costexplorer.model.ResultByTime;
import software.amazon.awssdk.services.costexplorer.model.TagValues;
import software.amazon.awssdk.services.sts.StsClient;
import software.amazon.awssdk.services.sts.model.GetCallerIdentityResponse;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B-\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\r\u001a\u00020\u000eH\u0002J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0012R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/AWSCostInsightDriver;", "Lcom/facebook/business/cloudbridge/cb/telemetry/drivers/CostInsightDriver;", "costExplorerClient", "Lsoftware/amazon/awssdk/services/costexplorer/CostExplorerClient;", "budgetClient", "Lsoftware/amazon/awssdk/services/budgets/BudgetsClient;", "stsClient", "Lsoftware/amazon/awssdk/services/sts/StsClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lsoftware/amazon/awssdk/services/costexplorer/CostExplorerClient;Lsoftware/amazon/awssdk/services/budgets/BudgetsClient;Lsoftware/amazon/awssdk/services/sts/StsClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "accountId", "", "getCostAndUsageRequest", "Lsoftware/amazon/awssdk/services/costexplorer/model/GetCostAndUsageRequest$Builder;", "getCostForEachResource", "", "Lcom/facebook/business/cloudbridge/budget/ResourceCostModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTotalCost", "", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAWSCostInsightDriver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AWSCostInsightDriver.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/AWSCostInsightDriver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1557#2:97\n1628#2,3:98\n*S KotlinDebug\n*F\n+ 1 AWSCostInsightDriver.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/AWSCostInsightDriver\n*L\n78#1:97\n78#1:98,3\n*E\n"})
public final class AWSCostInsightDriver
implements CostInsightDriver {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CostExplorerClient costExplorerClient;
    @NotNull
    private final BudgetsClient budgetClient;
    @NotNull
    private final StsClient stsClient;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @Nullable
    private final String accountId;
    @NotNull
    private static final String UNBLENDED_COST_METRICS = "UnblendedCost";
    @NotNull
    private static final String BUDGET_NAME = "capig-monthly-budget";

    @Inject
    public AWSCostInsightDriver(@Named(value="Infra Core CostExplorerClient") @NotNull CostExplorerClient costExplorerClient, @Named(value="Infra Core BudgetClient") @NotNull BudgetsClient budgetClient, @Named(value="Infra Core AWSSTSClient") @NotNull StsClient stsClient, @NotNull ClusterMetadata clusterMetadata) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)costExplorerClient, (String)"costExplorerClient");
        Intrinsics.checkNotNullParameter((Object)budgetClient, (String)"budgetClient");
        Intrinsics.checkNotNullParameter((Object)stsClient, (String)"stsClient");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.costExplorerClient = costExplorerClient;
        this.budgetClient = budgetClient;
        this.stsClient = stsClient;
        this.clusterMetadata = clusterMetadata;
        Object object2 = this;
        AWSCostInsightDriver aWSCostInsightDriver = this;
        try {
            AWSCostInsightDriver $this$accountId_u24lambda_u240 = object2;
            boolean bl = false;
            GetCallerIdentityResponse callerIdentity = $this$accountId_u24lambda_u240.stsClient.getCallerIdentity();
            object = Result.constructor-impl((Object)callerIdentity.account());
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object2 = object;
        aWSCostInsightDriver.accountId = (String)(Result.isFailure-impl((Object)object2) ? null : object2);
    }

    private final GetCostAndUsageRequest.Builder getCostAndUsageRequest() {
        LocalDate end = LocalDate.now();
        LocalDate start = end.withDayOfMonth(1);
        String[] stringArray = new String[]{this.clusterMetadata.getInstanceId()};
        GetCostAndUsageRequest.Builder builder = GetCostAndUsageRequest.builder().timePeriod((DateInterval)DateInterval.builder().start(start.toString()).end(end.toString()).build()).granularity(Granularity.MONTHLY).filter((Expression)Expression.builder().tags((TagValues)TagValues.builder().key("InstanceId").values(stringArray).build()).build());
        stringArray = new String[]{UNBLENDED_COST_METRICS};
        GetCostAndUsageRequest.Builder builder2 = builder.metrics(stringArray);
        Intrinsics.checkNotNullExpressionValue((Object)builder2, (String)"metrics(...)");
        return builder2;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object getCostForEachResource(@NotNull Continuation<? super List<ResourceCostModel>> $completion) {
        void $this$mapTo$iv$iv;
        GroupDefinition[] groupDefinitionArray = new GroupDefinition[]{GroupDefinition.builder().type(GroupDefinitionType.DIMENSION).key("SERVICE").build()};
        List serviceCostMetrics = ((ResultByTime)this.costExplorerClient.getCostAndUsage((GetCostAndUsageRequest)this.getCostAndUsageRequest().groupBy(groupDefinitionArray).build()).resultsByTime().get(0)).groups();
        Intrinsics.checkNotNull((Object)serviceCostMetrics);
        Iterable $this$map$iv = serviceCostMetrics;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void group;
            Group group2 = (Group)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            Object e = group.keys().get(0);
            Intrinsics.checkNotNullExpressionValue(e, (String)"get(...)");
            String serviceName = StringsKt.replace$default((String)((String)e), (String)" ", (String)"-", (boolean)false, (int)4, null);
            MetricValue metricValue = (MetricValue)group.metrics().get(UNBLENDED_COST_METRICS);
            String costString = metricValue != null ? metricValue.amount() : null;
            Object object = costString;
            double cost = object != null && (object = StringsKt.toDoubleOrNull((String)object)) != null ? (Double)object : -1.0;
            collection.add(new ResourceCostModel(serviceName, cost));
        }
        return (List)destination$iv$iv;
    }

    @Nullable
    public Object getTotalCost(@NotNull Continuation<? super Double> $completion) {
        String budgetName = "capig-monthly-budget-" + this.clusterMetadata.getInstanceId();
        DescribeBudgetRequest request = (DescribeBudgetRequest)DescribeBudgetRequest.builder().accountId(this.accountId).budgetName(budgetName).build();
        DescribeBudgetResponse response = this.budgetClient.describeBudget(request);
        Object object = response.budget();
        return Boxing.boxDouble((double)(object != null && (object = object.calculatedSpend()) != null && (object = object.actualSpend()) != null && (object = object.amount()) != null ? ((BigDecimal)object).doubleValue() : -1.0));
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/AWSCostInsightDriver$Companion;", "", "()V", "BUDGET_NAME", "", "UNBLENDED_COST_METRICS", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

