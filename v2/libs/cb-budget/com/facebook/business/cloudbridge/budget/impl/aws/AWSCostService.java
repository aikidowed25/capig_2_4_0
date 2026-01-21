/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.CostService
 *  com.facebook.business.cloudbridge.budget.ResourceCostModel
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.budgets.BudgetsClient
 *  software.amazon.awssdk.services.budgets.model.BudgetedAndActualAmounts
 *  software.amazon.awssdk.services.budgets.model.DescribeBudgetPerformanceHistoryRequest
 *  software.amazon.awssdk.services.budgets.model.DescribeBudgetPerformanceHistoryResponse
 *  software.amazon.awssdk.services.budgets.model.DescribeBudgetRequest
 *  software.amazon.awssdk.services.budgets.model.DescribeBudgetResponse
 *  software.amazon.awssdk.services.budgets.model.TimePeriod
 *  software.amazon.awssdk.services.costexplorer.CostExplorerClient
 *  software.amazon.awssdk.services.costexplorer.model.CostAllocationTag
 *  software.amazon.awssdk.services.costexplorer.model.CostAllocationTagStatus
 *  software.amazon.awssdk.services.costexplorer.model.CostAllocationTagStatusEntry
 *  software.amazon.awssdk.services.costexplorer.model.DateInterval
 *  software.amazon.awssdk.services.costexplorer.model.Expression
 *  software.amazon.awssdk.services.costexplorer.model.GetCostAndUsageRequest
 *  software.amazon.awssdk.services.costexplorer.model.GetCostAndUsageRequest$Builder
 *  software.amazon.awssdk.services.costexplorer.model.Granularity
 *  software.amazon.awssdk.services.costexplorer.model.Group
 *  software.amazon.awssdk.services.costexplorer.model.GroupDefinition
 *  software.amazon.awssdk.services.costexplorer.model.GroupDefinitionType
 *  software.amazon.awssdk.services.costexplorer.model.ListCostAllocationTagsRequest
 *  software.amazon.awssdk.services.costexplorer.model.ListCostAllocationTagsResponse
 *  software.amazon.awssdk.services.costexplorer.model.MetricValue
 *  software.amazon.awssdk.services.costexplorer.model.ResultByTime
 *  software.amazon.awssdk.services.costexplorer.model.TagValues
 *  software.amazon.awssdk.services.costexplorer.model.UpdateCostAllocationTagsStatusRequest
 *  software.amazon.awssdk.services.sts.StsClient
 *  software.amazon.awssdk.services.sts.model.GetCallerIdentityResponse
 */
package com.facebook.business.cloudbridge.budget.impl.aws;

import com.facebook.business.cloudbridge.budget.CostService;
import com.facebook.business.cloudbridge.budget.ResourceCostModel;
import com.facebook.business.cloudbridge.budget.impl.aws.AWSCostService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.budgets.BudgetsClient;
import software.amazon.awssdk.services.budgets.model.BudgetedAndActualAmounts;
import software.amazon.awssdk.services.budgets.model.DescribeBudgetPerformanceHistoryRequest;
import software.amazon.awssdk.services.budgets.model.DescribeBudgetPerformanceHistoryResponse;
import software.amazon.awssdk.services.budgets.model.DescribeBudgetRequest;
import software.amazon.awssdk.services.budgets.model.DescribeBudgetResponse;
import software.amazon.awssdk.services.budgets.model.TimePeriod;
import software.amazon.awssdk.services.costexplorer.CostExplorerClient;
import software.amazon.awssdk.services.costexplorer.model.CostAllocationTag;
import software.amazon.awssdk.services.costexplorer.model.CostAllocationTagStatus;
import software.amazon.awssdk.services.costexplorer.model.CostAllocationTagStatusEntry;
import software.amazon.awssdk.services.costexplorer.model.DateInterval;
import software.amazon.awssdk.services.costexplorer.model.Expression;
import software.amazon.awssdk.services.costexplorer.model.GetCostAndUsageRequest;
import software.amazon.awssdk.services.costexplorer.model.Granularity;
import software.amazon.awssdk.services.costexplorer.model.Group;
import software.amazon.awssdk.services.costexplorer.model.GroupDefinition;
import software.amazon.awssdk.services.costexplorer.model.GroupDefinitionType;
import software.amazon.awssdk.services.costexplorer.model.ListCostAllocationTagsRequest;
import software.amazon.awssdk.services.costexplorer.model.ListCostAllocationTagsResponse;
import software.amazon.awssdk.services.costexplorer.model.MetricValue;
import software.amazon.awssdk.services.costexplorer.model.ResultByTime;
import software.amazon.awssdk.services.costexplorer.model.TagValues;
import software.amazon.awssdk.services.costexplorer.model.UpdateCostAllocationTagsStatusRequest;
import software.amazon.awssdk.services.sts.StsClient;
import software.amazon.awssdk.services.sts.model.GetCallerIdentityResponse;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \"2\u00020\u0001:\u0001\"B-\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000f\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0011J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0096@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@\u00a2\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\u001aH\u0096@\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010\u001f\u001a\u00020\u001aH\u0096@\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010 \u001a\u00020!H\u0096@\u00a2\u0006\u0002\u0010\u0011R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2={"Lcom/facebook/business/cloudbridge/budget/impl/aws/AWSCostService;", "Lcom/facebook/business/cloudbridge/budget/CostService;", "costExplorerClient", "Lsoftware/amazon/awssdk/services/costexplorer/CostExplorerClient;", "budgetClient", "Lsoftware/amazon/awssdk/services/budgets/BudgetsClient;", "stsClient", "Lsoftware/amazon/awssdk/services/sts/StsClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lsoftware/amazon/awssdk/services/costexplorer/CostExplorerClient;Lsoftware/amazon/awssdk/services/budgets/BudgetsClient;Lsoftware/amazon/awssdk/services/sts/StsClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "accountId", "", "budgetName", "instanceID", "describeBudget", "Lsoftware/amazon/awssdk/services/budgets/model/DescribeBudgetResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enableCostMonitoring", "", "getCostAndUsageRequest", "Lsoftware/amazon/awssdk/services/costexplorer/model/GetCostAndUsageRequest$Builder;", "getGranularCost", "", "Lcom/facebook/business/cloudbridge/budget/ResourceCostModel;", "getPreviousMonthsAverageCost", "", "months", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProjectedCost", "getTotalCost", "isCostMonitoringEnabled", "", "Companion", "signals.cloudbridge.v2.libs.cb-budget.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAWSCostService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AWSCostService.kt\ncom/facebook/business/cloudbridge/budget/impl/aws/AWSCostService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,199:1\n1557#2:200\n1628#2,3:201\n1611#2,9:204\n1863#2:213\n1864#2:215\n1620#2:216\n295#2,2:217\n1#3:214\n*S KotlinDebug\n*F\n+ 1 AWSCostService.kt\ncom/facebook/business/cloudbridge/budget/impl/aws/AWSCostService\n*L\n110#1:200\n110#1:201,3\n140#1:204,9\n140#1:213\n140#1:215\n140#1:216\n190#1:217,2\n140#1:214\n*E\n"})
public final class AWSCostService
implements CostService {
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
    private final String instanceID;
    @NotNull
    private final String budgetName;
    @NotNull
    private static final String UNBLENDED_COST_METRICS = "UnblendedCost";
    @NotNull
    private static final String BUDGET_NAME = "capig-monthly-budget";
    @NotNull
    private static final String COST_MONITORING_TAG = "InstanceId";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AWSCostService(@Named(value="Infra Core CostExplorerClient") @NotNull CostExplorerClient costExplorerClient, @Named(value="Infra Core BudgetClient") @NotNull BudgetsClient budgetClient, @Named(value="Infra Core AWSSTSClient") @NotNull StsClient stsClient, @NotNull ClusterMetadata clusterMetadata) {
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
        AWSCostService aWSCostService = this;
        try {
            AWSCostService $this$accountId_u24lambda_u240 = object2;
            boolean bl = false;
            GetCallerIdentityResponse callerIdentity = $this$accountId_u24lambda_u240.stsClient.getCallerIdentity();
            object = Result.constructor-impl((Object)callerIdentity.account());
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object2 = object;
        aWSCostService.accountId = (String)(Result.isFailure-impl((Object)object2) ? null : object2);
        this.instanceID = this.clusterMetadata.getInstanceId();
        this.budgetName = "capig-monthly-budget-" + this.instanceID;
    }

    private final GetCostAndUsageRequest.Builder getCostAndUsageRequest() {
        LocalDate end = LocalDate.now();
        LocalDate start = end.withDayOfMonth(1);
        String[] stringArray = new String[]{this.instanceID};
        GetCostAndUsageRequest.Builder builder = GetCostAndUsageRequest.builder().timePeriod((DateInterval)DateInterval.builder().start(start.toString()).end(end.toString()).build()).granularity(Granularity.MONTHLY).filter((Expression)Expression.builder().tags((TagValues)TagValues.builder().key(COST_MONITORING_TAG).values(stringArray).build()).build());
        stringArray = new String[]{UNBLENDED_COST_METRICS};
        GetCostAndUsageRequest.Builder builder2 = builder.metrics(stringArray);
        Intrinsics.checkNotNullExpressionValue((Object)builder2, (String)"metrics(...)");
        return builder2;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getTotalCost(@NotNull Continuation<? super Double> $completion) {
        if (!($completion instanceof getTotalCost.1)) ** GOTO lbl-1000
        var7_2 = $completion;
        if ((var7_2.label & -2147483648) != 0) {
            var7_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AWSCostService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTotalCost((Continuation<? super Double>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_5 = this;
                $this$getTotalCost_u24lambda_u241 = var2_5;
                $i$a$-runCatching-AWSCostService$getTotalCost$2 = false;
                $continuation.label = 1;
                v0 = super.describeBudget((Continuation<? super DescribeBudgetResponse>)$continuation);
                ** if (v0 != var8_4) goto lbl22
lbl21:
                // 1 sources

                return var8_4;
lbl22:
                // 1 sources

                ** GOTO lbl29
            }
            case 1: {
                $i$a$-runCatching-AWSCostService$getTotalCost$2 = false;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl29:
                    // 2 sources

                    $this$getTotalCost_u24lambda_u241 = Result.constructor-impl((Object)Boxing.boxDouble((double)((v1 = (response = (DescribeBudgetResponse)v0).budget()) != null && (v1 = v1.calculatedSpend()) != null && (v1 = v1.actualSpend()) != null && (v1 = v1.amount()) != null ? v1.doubleValue() : -1.0)));
                }
                catch (Throwable $i$a$-runCatching-AWSCostService$getTotalCost$2) {
                    $this$getTotalCost_u24lambda_u241 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AWSCostService$getTotalCost$2));
                }
                var2_5 = $this$getTotalCost_u24lambda_u241;
                v2 = Result.exceptionOrNull-impl((Object)var2_5);
                if (v2 == null) {
                    v3 = var2_5;
                } else {
                    e = v2;
                    $i$a$-getOrElse-AWSCostService$getTotalCost$3 = false;
                    AWSCostService.logger.error(e, (Function0)getTotalCost.3.1.INSTANCE);
                    v3 = Boxing.boxDouble((double)-1.0);
                }
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getProjectedCost(@NotNull Continuation<? super Double> $completion) {
        if (!($completion instanceof getProjectedCost.1)) ** GOTO lbl-1000
        var7_2 = $completion;
        if ((var7_2.label & -2147483648) != 0) {
            var7_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AWSCostService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getProjectedCost((Continuation<? super Double>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_5 = this;
                $this$getProjectedCost_u24lambda_u243 = var2_5;
                $i$a$-runCatching-AWSCostService$getProjectedCost$2 = false;
                $continuation.label = 1;
                v0 = super.describeBudget((Continuation<? super DescribeBudgetResponse>)$continuation);
                ** if (v0 != var8_4) goto lbl22
lbl21:
                // 1 sources

                return var8_4;
lbl22:
                // 1 sources

                ** GOTO lbl29
            }
            case 1: {
                $i$a$-runCatching-AWSCostService$getProjectedCost$2 = false;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl29:
                    // 2 sources

                    $this$getProjectedCost_u24lambda_u243 = Result.constructor-impl((Object)Boxing.boxDouble((double)((v1 = (response = (DescribeBudgetResponse)v0).budget()) != null && (v1 = v1.calculatedSpend()) != null && (v1 = v1.forecastedSpend()) != null && (v1 = v1.amount()) != null ? v1.doubleValue() : -1.0)));
                }
                catch (Throwable $i$a$-runCatching-AWSCostService$getProjectedCost$2) {
                    $this$getProjectedCost_u24lambda_u243 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AWSCostService$getProjectedCost$2));
                }
                var2_5 = $this$getProjectedCost_u24lambda_u243;
                v2 = Result.exceptionOrNull-impl((Object)var2_5);
                if (v2 == null) {
                    v3 = var2_5;
                } else {
                    e = v2;
                    $i$a$-getOrElse-AWSCostService$getProjectedCost$3 = false;
                    AWSCostService.logger.error(e, (Function0)getProjectedCost.3.1.INSTANCE);
                    v3 = Boxing.boxDouble((double)-1.0);
                }
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object describeBudget(Continuation<? super DescribeBudgetResponse> $completion) {
        DescribeBudgetRequest request = (DescribeBudgetRequest)DescribeBudgetRequest.builder().accountId(this.accountId).budgetName(this.budgetName).build();
        DescribeBudgetResponse describeBudgetResponse = this.budgetClient.describeBudget(request);
        Intrinsics.checkNotNullExpressionValue((Object)describeBudgetResponse, (String)"describeBudget(...)");
        return describeBudgetResponse;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object getGranularCost(@NotNull Continuation<? super List<ResourceCostModel>> $completion) {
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

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object getPreviousMonthsAverageCost(int months, @NotNull Continuation<? super Double> $completion) {
        Object object;
        Object $this$getPreviousMonthsAverageCost_u24lambda_u248;
        Object object2 = this;
        try {
            double d;
            $this$getPreviousMonthsAverageCost_u24lambda_u248 = object2;
            boolean bl = false;
            if (months > 0) {
                Collection collection;
                void $this$mapNotNullTo$iv$iv;
                LocalDate endDate = LocalDate.now().withDayOfMonth(1).minusDays(1L);
                LocalDate startDate = endDate.minusMonths(months);
                Instant startDateInstant = startDate.atStartOfDay(ZoneId.systemDefault()).toInstant();
                Instant endDateInstant = endDate.atStartOfDay(ZoneId.systemDefault()).toInstant();
                DescribeBudgetPerformanceHistoryRequest request = (DescribeBudgetPerformanceHistoryRequest)DescribeBudgetPerformanceHistoryRequest.builder().accountId(((AWSCostService)$this$getPreviousMonthsAverageCost_u24lambda_u248).accountId).budgetName(((AWSCostService)$this$getPreviousMonthsAverageCost_u24lambda_u248).budgetName).timePeriod((TimePeriod)TimePeriod.builder().start(startDateInstant).end(endDateInstant).build()).build();
                DescribeBudgetPerformanceHistoryResponse response = ((AWSCostService)$this$getPreviousMonthsAverageCost_u24lambda_u248).budgetClient.describeBudgetPerformanceHistory(request);
                List list = response.budgetPerformanceHistory().budgetedAndActualAmountsList();
                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"budgetedAndActualAmountsList(...)");
                Iterable $this$mapNotNull$iv = list;
                boolean $i$f$mapNotNull = false;
                Iterable iterable = $this$mapNotNull$iv;
                Collection destination$iv$iv = new ArrayList();
                boolean $i$f$mapNotNullTo = false;
                void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                boolean $i$f$forEach = false;
                Iterator iterator = $this$forEach$iv$iv$iv.iterator();
                while (iterator.hasNext()) {
                    Double it$iv$iv;
                    Object element$iv$iv$iv;
                    Object element$iv$iv = element$iv$iv$iv = iterator.next();
                    boolean bl2 = false;
                    BudgetedAndActualAmounts entry = (BudgetedAndActualAmounts)element$iv$iv;
                    boolean bl3 = false;
                    Object object3 = entry.actualAmount();
                    if ((object3 != null && (object3 = object3.amount()) != null ? Boxing.boxDouble((double)((BigDecimal)object3).doubleValue()) : null) == null) continue;
                    it$iv$iv = it$iv$iv;
                    boolean bl4 = false;
                    destination$iv$iv.add(it$iv$iv);
                }
                List totalCost = (List)destination$iv$iv;
                Collection collection2 = totalCost;
                if (collection2.isEmpty()) {
                    boolean bl5 = false;
                    logger.debug((Function0)getPreviousMonthsAverageCost.2.1.1.INSTANCE);
                    collection = CollectionsKt.listOf((Object)Boxing.boxDouble((double)0.0));
                } else {
                    collection = collection2;
                }
                d = CollectionsKt.averageOfDouble((Iterable)collection);
            } else {
                logger.error((Function0)getPreviousMonthsAverageCost.2.2.INSTANCE);
                d = 0.0;
            }
            $this$getPreviousMonthsAverageCost_u24lambda_u248 = Result.constructor-impl((Object)Boxing.boxDouble((double)d));
        }
        catch (Throwable bl) {
            $this$getPreviousMonthsAverageCost_u24lambda_u248 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$getPreviousMonthsAverageCost_u24lambda_u248;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable e = throwable;
            boolean bl = false;
            logger.error(e, (Function0)new Function0<Object>(months){
                final /* synthetic */ int $months;
                {
                    this.$months = $months;
                    super(0);
                }

                public final Object invoke() {
                    return "Failed to get average cost for the previous " + this.$months + " months";
                }
            });
            object = Boxing.boxDouble((double)0.0);
        }
        return object;
    }

    @Nullable
    public Object enableCostMonitoring(@NotNull Continuation<? super Unit> $completion) {
        try {
            List tagStatusEntries = CollectionsKt.listOf((Object)CostAllocationTagStatusEntry.builder().tagKey(COST_MONITORING_TAG).status(CostAllocationTagStatus.ACTIVE).build());
            UpdateCostAllocationTagsStatusRequest request = (UpdateCostAllocationTagsStatusRequest)UpdateCostAllocationTagsStatusRequest.builder().costAllocationTagsStatus((Collection)tagStatusEntries).build();
            this.costExplorerClient.updateCostAllocationTagsStatus(request);
        }
        catch (Exception e) {
            logger.error((Throwable)e, (Function0)new Function0<Object>(e){
                final /* synthetic */ Exception $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return " Failed to enable to cost allocation tag to track cost with error: " + this.$e;
                }
            });
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object isCostMonitoringEnabled(@NotNull Continuation<? super Boolean> $completion) {
        Object object;
        Object $this$isCostMonitoringEnabled_u24lambda_u2411;
        Object object2 = this;
        try {
            Object v1;
            block5: {
                void $this$firstOrNull$iv;
                $this$isCostMonitoringEnabled_u24lambda_u2411 = object2;
                boolean bl = false;
                ListCostAllocationTagsRequest request = (ListCostAllocationTagsRequest)ListCostAllocationTagsRequest.builder().build();
                ListCostAllocationTagsResponse response = ((AWSCostService)$this$isCostMonitoringEnabled_u24lambda_u2411).costExplorerClient.listCostAllocationTags(request);
                List list = response.costAllocationTags();
                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"costAllocationTags(...)");
                Iterable iterable = list;
                boolean $i$f$firstOrNull = false;
                for (Object element$iv : $this$firstOrNull$iv) {
                    CostAllocationTag it = (CostAllocationTag)element$iv;
                    boolean bl2 = false;
                    if (!Intrinsics.areEqual((Object)it.tagKey(), (Object)COST_MONITORING_TAG)) continue;
                    v1 = element$iv;
                    break block5;
                }
                v1 = null;
            }
            CostAllocationTag costAllocationTag = v1;
            $this$isCostMonitoringEnabled_u24lambda_u2411 = Result.constructor-impl((Object)Boxing.boxBoolean(((costAllocationTag != null ? costAllocationTag.status() : null) == CostAllocationTagStatus.ACTIVE ? 1 : 0) != 0));
        }
        catch (Throwable bl) {
            $this$isCostMonitoringEnabled_u24lambda_u2411 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$isCostMonitoringEnabled_u24lambda_u2411;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable it = throwable;
            boolean bl = false;
            logger.error(it, (Function0)isCostMonitoringEnabled.3.1.INSTANCE);
            object = Boxing.boxBoolean((boolean)false);
        }
        return object;
    }

    public static final /* synthetic */ Object access$describeBudget(AWSCostService $this, Continuation $completion) {
        return $this.describeBudget((Continuation<? super DescribeBudgetResponse>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/budget/impl/aws/AWSCostService$Companion;", "", "()V", "BUDGET_NAME", "", "COST_MONITORING_TAG", "UNBLENDED_COST_METRICS", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-budget.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

