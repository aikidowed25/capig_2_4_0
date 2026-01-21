/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.BudgetNotification
 *  com.facebook.business.cloudbridge.budget.BudgetResult
 *  com.facebook.business.cloudbridge.budget.BudgetService
 *  com.facebook.business.cloudbridge.budget.BudgetStatus
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.budgets.BudgetsClient
 *  software.amazon.awssdk.services.budgets.model.Budget
 *  software.amazon.awssdk.services.budgets.model.BudgetType
 *  software.amazon.awssdk.services.budgets.model.ComparisonOperator
 *  software.amazon.awssdk.services.budgets.model.CreateBudgetRequest
 *  software.amazon.awssdk.services.budgets.model.CreateNotificationRequest
 *  software.amazon.awssdk.services.budgets.model.DeleteNotificationRequest
 *  software.amazon.awssdk.services.budgets.model.DescribeBudgetRequest
 *  software.amazon.awssdk.services.budgets.model.DescribeBudgetResponse
 *  software.amazon.awssdk.services.budgets.model.DescribeNotificationsForBudgetRequest
 *  software.amazon.awssdk.services.budgets.model.DescribeNotificationsForBudgetResponse
 *  software.amazon.awssdk.services.budgets.model.DescribeSubscribersForNotificationRequest
 *  software.amazon.awssdk.services.budgets.model.Expression
 *  software.amazon.awssdk.services.budgets.model.Notification
 *  software.amazon.awssdk.services.budgets.model.NotificationType
 *  software.amazon.awssdk.services.budgets.model.NotificationWithSubscribers
 *  software.amazon.awssdk.services.budgets.model.Spend
 *  software.amazon.awssdk.services.budgets.model.Subscriber
 *  software.amazon.awssdk.services.budgets.model.SubscriptionType
 *  software.amazon.awssdk.services.budgets.model.TagValues
 *  software.amazon.awssdk.services.budgets.model.ThresholdType
 *  software.amazon.awssdk.services.budgets.model.UpdateBudgetRequest
 *  software.amazon.awssdk.services.sts.StsClient
 *  software.amazon.awssdk.services.sts.model.GetCallerIdentityResponse
 */
package com.facebook.business.cloudbridge.budget.impl.aws;

import com.facebook.business.cloudbridge.budget.BudgetNotification;
import com.facebook.business.cloudbridge.budget.BudgetResult;
import com.facebook.business.cloudbridge.budget.BudgetService;
import com.facebook.business.cloudbridge.budget.BudgetStatus;
import com.facebook.business.cloudbridge.budget.impl.aws.AWSBudgetService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.budgets.BudgetsClient;
import software.amazon.awssdk.services.budgets.model.Budget;
import software.amazon.awssdk.services.budgets.model.BudgetType;
import software.amazon.awssdk.services.budgets.model.ComparisonOperator;
import software.amazon.awssdk.services.budgets.model.CreateBudgetRequest;
import software.amazon.awssdk.services.budgets.model.CreateNotificationRequest;
import software.amazon.awssdk.services.budgets.model.DeleteNotificationRequest;
import software.amazon.awssdk.services.budgets.model.DescribeBudgetRequest;
import software.amazon.awssdk.services.budgets.model.DescribeBudgetResponse;
import software.amazon.awssdk.services.budgets.model.DescribeNotificationsForBudgetRequest;
import software.amazon.awssdk.services.budgets.model.DescribeNotificationsForBudgetResponse;
import software.amazon.awssdk.services.budgets.model.DescribeSubscribersForNotificationRequest;
import software.amazon.awssdk.services.budgets.model.Expression;
import software.amazon.awssdk.services.budgets.model.Notification;
import software.amazon.awssdk.services.budgets.model.NotificationType;
import software.amazon.awssdk.services.budgets.model.NotificationWithSubscribers;
import software.amazon.awssdk.services.budgets.model.Spend;
import software.amazon.awssdk.services.budgets.model.Subscriber;
import software.amazon.awssdk.services.budgets.model.SubscriptionType;
import software.amazon.awssdk.services.budgets.model.TagValues;
import software.amazon.awssdk.services.budgets.model.ThresholdType;
import software.amazon.awssdk.services.budgets.model.UpdateBudgetRequest;
import software.amazon.awssdk.services.sts.StsClient;
import software.amazon.awssdk.services.sts.model.GetCallerIdentityResponse;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 02\u00020\u0001:\u00010B#\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0011H\u0002J\u001e\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u001b2\u0006\u0010\u0017\u001a\u00020\u0011H\u0002J\u000e\u0010\u001c\u001a\u00020\u001dH\u0082@\u00a2\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u001bH\u0082@\u00a2\u0006\u0002\u0010\u001eJ\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001bH\u0082@\u00a2\u0006\u0002\u0010\u001eJ\u0010\u0010!\u001a\u0004\u0018\u00010\u0014H\u0082@\u00a2\u0006\u0002\u0010\u001eJ\u000e\u0010\"\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u001eJ\u000e\u0010#\u001a\u00020$H\u0096@\u00a2\u0006\u0002\u0010\u001eJ\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u001bH\u0002J,\u0010'\u001a\u00020(2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u001b2\u0006\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020(2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010-J\u0014\u0010.\u001a\u00020/*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0011H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00061"}, d2={"Lcom/facebook/business/cloudbridge/budget/impl/aws/AWSBudgetService;", "Lcom/facebook/business/cloudbridge/budget/BudgetService;", "budgetClient", "Lsoftware/amazon/awssdk/services/budgets/BudgetsClient;", "stsClient", "Lsoftware/amazon/awssdk/services/sts/StsClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lsoftware/amazon/awssdk/services/budgets/BudgetsClient;Lsoftware/amazon/awssdk/services/sts/StsClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "accountId", "", "budgetName", "instanceID", "createBudget", "", "email", "maxBudget", "", "(Ljava/lang/String;Ljava/lang/Double;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createBudgetObject", "Lsoftware/amazon/awssdk/services/budgets/model/Budget;", "createNotification", "Lsoftware/amazon/awssdk/services/budgets/model/Notification;", "threshold", "createNotificationWithSubscriber", "Lsoftware/amazon/awssdk/services/budgets/model/NotificationWithSubscribers;", "emails", "", "describeBudgetNotifications", "Lsoftware/amazon/awssdk/services/budgets/model/DescribeNotificationsForBudgetResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAlertLimits", "getAllBudgetAlertEmails", "getBudget", "getBudgetLimit", "getBudgetNotification", "Lcom/facebook/business/cloudbridge/budget/BudgetNotification;", "getSubscribers", "Lsoftware/amazon/awssdk/services/budgets/model/Subscriber;", "setAlertLimits", "Lcom/facebook/business/cloudbridge/budget/BudgetResult;", "minThreshold", "maxThreshold", "(Ljava/util/List;DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setBudgetLimit", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "matchesThreshold", "", "Companion", "signals.cloudbridge.v2.libs.cb-budget.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAWSBudgetService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AWSBudgetService.kt\ncom/facebook/business/cloudbridge/budget/impl/aws/AWSBudgetService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,274:1\n1#2:275\n774#3:276\n865#3,2:277\n1557#3:279\n1628#3,3:280\n1863#3,2:283\n1863#3,2:285\n1557#3:287\n1628#3,3:288\n1368#3:291\n1454#3,5:292\n774#3:297\n865#3,2:298\n1557#3:300\n1628#3,3:301\n*S KotlinDebug\n*F\n+ 1 AWSBudgetService.kt\ncom/facebook/business/cloudbridge/budget/impl/aws/AWSBudgetService\n*L\n118#1:276\n118#1:277,2\n119#1:279\n119#1:280,3\n136#1:283,2\n147#1:285,2\n203#1:287\n203#1:288,3\n232#1:291\n232#1:292,5\n243#1:297\n243#1:298,2\n244#1:300\n244#1:301,3\n*E\n"})
public final class AWSBudgetService
implements BudgetService {
    @NotNull
    public static final Companion Companion = new Companion(null);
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
    private static final String BUDGET_NAME = "capig-monthly-budget";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final BudgetType budgetType = BudgetType.COST;
    @NotNull
    private static final String TIME_UNIT = "MONTHLY";
    private static final double DEFAULT_BUDGET_AMOUNT = 100.0;
    private static final double DEFAULT_MIN_THRESHOLD = 80.0;
    private static final double DEFAULT_MAX_THRESHOLD = 100.0;
    @NotNull
    private static final String TAG_KEY = "TagKeyValue";

    @Inject
    public AWSBudgetService(@Named(value="Infra Core BudgetClient") @NotNull BudgetsClient budgetClient, @Named(value="Infra Core AWSSTSClient") @NotNull StsClient stsClient, @NotNull ClusterMetadata clusterMetadata) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)budgetClient, (String)"budgetClient");
        Intrinsics.checkNotNullParameter((Object)stsClient, (String)"stsClient");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.budgetClient = budgetClient;
        this.stsClient = stsClient;
        this.clusterMetadata = clusterMetadata;
        Object object2 = this;
        AWSBudgetService aWSBudgetService = this;
        try {
            AWSBudgetService $this$accountId_u24lambda_u240 = object2;
            boolean bl = false;
            GetCallerIdentityResponse callerIdentity = $this$accountId_u24lambda_u240.stsClient.getCallerIdentity();
            object = Result.constructor-impl((Object)callerIdentity.account());
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object2 = object;
        aWSBudgetService.accountId = (String)(Result.isFailure-impl((Object)object2) ? null : object2);
        this.instanceID = this.clusterMetadata.getInstanceId();
        this.budgetName = "capig-monthly-budget-" + this.instanceID;
    }

    @Nullable
    public Object getBudgetLimit(@NotNull Continuation<? super Double> $completion) {
        Object object;
        Object $this$getBudgetLimit_u24lambda_u241;
        Object object2 = this;
        try {
            $this$getBudgetLimit_u24lambda_u241 = object2;
            boolean bl = false;
            DescribeBudgetRequest request = (DescribeBudgetRequest)DescribeBudgetRequest.builder().accountId(((AWSBudgetService)$this$getBudgetLimit_u24lambda_u241).accountId).budgetName(((AWSBudgetService)$this$getBudgetLimit_u24lambda_u241).budgetName).build();
            DescribeBudgetResponse response = ((AWSBudgetService)$this$getBudgetLimit_u24lambda_u241).budgetClient.describeBudget(request);
            Object object3 = response.budget();
            $this$getBudgetLimit_u24lambda_u241 = Result.constructor-impl((Object)Boxing.boxDouble((double)(object3 != null && (object3 = object3.budgetLimit()) != null && (object3 = object3.amount()) != null ? ((BigDecimal)object3).doubleValue() : -1.0)));
        }
        catch (Throwable bl) {
            $this$getBudgetLimit_u24lambda_u241 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$getBudgetLimit_u24lambda_u241;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable e = throwable;
            boolean bl = false;
            logger.error(e, (Function0)getBudgetLimit.3.1.INSTANCE);
            object = Boxing.boxDouble((double)-1.0);
        }
        return object;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object setBudgetLimit(double var1_1, @NotNull Continuation<? super BudgetResult> $completion) {
        if (!($completion instanceof setBudgetLimit.1)) ** GOTO lbl-1000
        var12_3 = $completion;
        if ((var12_3.label & -2147483648) != 0) {
            var12_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                double D$0;
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AWSBudgetService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setBudgetLimit(0.0, (Continuation<? super BudgetResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = this;
                $this$setBudgetLimit_u24lambda_u244 = var4_6;
                $i$a$-runCatching-AWSBudgetService$setBudgetLimit$2 = false;
                $continuation.L$0 = $this$setBudgetLimit_u24lambda_u244;
                $continuation.D$0 = maxBudget;
                $continuation.label = 1;
                v0 = super.getBudget((Continuation<? super Budget>)$continuation);
                ** if (v0 != var13_5) goto lbl24
lbl23:
                // 1 sources

                return var13_5;
lbl24:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                $i$a$-runCatching-AWSBudgetService$setBudgetLimit$2 = false;
                maxBudget = $continuation.D$0;
                $this$setBudgetLimit_u24lambda_u244 = (AWSBudgetService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl33:
                    // 2 sources

                    v1 = existingBudget = (Budget)v0;
                    if (v1 != null) {
                        it = v1;
                        $i$a$-let-AWSBudgetService$setBudgetLimit$2$1 = false;
                        updatedBudget = (Budget)it.toBuilder().budgetLimit((Spend)Spend.builder().amount(new BigDecimal(String.valueOf(maxBudget))).unit("USD").build()).build();
                        $this$setBudgetLimit_u24lambda_u244.budgetClient.updateBudget((UpdateBudgetRequest)UpdateBudgetRequest.builder().accountId($this$setBudgetLimit_u24lambda_u244.accountId).newBudget(updatedBudget).build());
                        AWSBudgetService.logger.info((Function0)setBudgetLimit.2.1.1.INSTANCE);
                    }
                    $this$setBudgetLimit_u24lambda_u244 = Result.constructor-impl((Object)new BudgetResult(BudgetStatus.SUCCESS, null, 2, null));
                }
                catch (Throwable $i$a$-runCatching-AWSBudgetService$setBudgetLimit$2) {
                    $this$setBudgetLimit_u24lambda_u244 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AWSBudgetService$setBudgetLimit$2));
                }
                var4_6 = $this$setBudgetLimit_u24lambda_u244;
                v2 = Result.exceptionOrNull-impl((Object)var4_6);
                if (v2 == null) {
                    v3 = var4_6;
                } else {
                    e = v2;
                    $i$a$-getOrElse-AWSBudgetService$setBudgetLimit$3 = false;
                    AWSBudgetService.logger.error(e, (Function0)setBudgetLimit.3.1.INSTANCE);
                    v3 = new BudgetResult(BudgetStatus.FAILURE, e.getMessage());
                }
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object createBudget(@NotNull String email, @Nullable Double maxBudget, @NotNull Continuation<? super Unit> $completion) {
        block2: {
            Object object;
            Object object2 = this;
            try {
                AWSBudgetService $this$createBudget_u24lambda_u246 = object2;
                boolean bl = false;
                List initialEmail = CollectionsKt.listOf((Object)email);
                Double d = maxBudget;
                double effectiveBudget = d != null ? d : 100.0;
                Object[] objectArray = new NotificationWithSubscribers[]{$this$createBudget_u24lambda_u246.createNotificationWithSubscriber(initialEmail, 80.0), $this$createBudget_u24lambda_u246.createNotificationWithSubscriber(initialEmail, 100.0)};
                List notificationWithSubscriberList = CollectionsKt.listOf((Object[])objectArray);
                Budget budget = $this$createBudget_u24lambda_u246.createBudgetObject(effectiveBudget);
                CreateBudgetRequest createBudgetRequest = (CreateBudgetRequest)CreateBudgetRequest.builder().budget(budget).notificationsWithSubscribers((Collection)notificationWithSubscriberList).accountId($this$createBudget_u24lambda_u246.accountId).build();
                $this$createBudget_u24lambda_u246.budgetClient.createBudget(createBudgetRequest);
                logger.info((Function0)createBudget.2.1.INSTANCE);
                object = Result.constructor-impl((Object)Unit.INSTANCE);
            }
            catch (Throwable bl) {
                object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
            }
            object2 = object;
            Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
            if (throwable == null) break block2;
            Object e = object = throwable;
            boolean bl = false;
            logger.error((Throwable)e, (Function0)createBudget.3.1.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getAlertLimits(Continuation<? super List<Double>> $completion) {
        if (!($completion instanceof getAlertLimits.1)) ** GOTO lbl-1000
        var17_2 = $completion;
        if ((var17_2.label & -2147483648) != 0) {
            var17_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AWSBudgetService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AWSBudgetService.access$getAlertLimits(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var18_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_5 = this;
                $this$getAlertLimits_u24lambda_u2410 = var2_5;
                $i$a$-runCatching-AWSBudgetService$getAlertLimits$2 = false;
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = super.describeBudgetNotifications((Continuation<? super DescribeNotificationsForBudgetResponse>)$continuation);
                ** if (v0 != var18_4) goto lbl23
lbl22:
                // 1 sources

                return var18_4;
lbl23:
                // 1 sources

                ** GOTO lbl31
            }
            case 1: {
                $i$a$-runCatching-AWSBudgetService$getAlertLimits$2 = false;
                this = (AWSBudgetService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl31:
                    // 2 sources

                    response = (DescribeNotificationsForBudgetResponse)v0;
                    v1 = response.notifications();
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"notifications(...)");
                    $this$filter$iv = v1;
                    $i$f$filter = false;
                    var8_12 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        it = (Notification)element$iv$iv;
                        $i$a$-filter-AWSBudgetService$getAlertLimits$2$1 = false;
                        if (!(it.comparisonOperator() == ComparisonOperator.GREATER_THAN)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$map$iv = (List)destination$iv$iv;
                    $i$f$map = false;
                    $this$filterTo$iv$iv = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        it = (Notification)item$iv$iv;
                        var15_19 = destination$iv$iv;
                        $i$a$-map-AWSBudgetService$getAlertLimits$2$2 = false;
                        var15_19.add(Boxing.boxDouble((double)it.threshold()));
                    }
                    $this$getAlertLimits_u24lambda_u2410 = Result.constructor-impl((Object)((List)destination$iv$iv));
                }
                catch (Throwable $i$a$-runCatching-AWSBudgetService$getAlertLimits$2) {
                    $this$getAlertLimits_u24lambda_u2410 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AWSBudgetService$getAlertLimits$2));
                }
                var2_5 = $this$getAlertLimits_u24lambda_u2410;
                v2 = Result.exceptionOrNull-impl((Object)var2_5);
                if (v2 == null) {
                    v3 = var2_5;
                } else {
                    e = v2;
                    $i$a$-getOrElse-AWSBudgetService$getAlertLimits$3 = false;
                    AWSBudgetService.logger.error(e, (Function0)new Function0<Object>(this){
                        final /* synthetic */ AWSBudgetService this$0;
                        {
                            this.this$0 = $receiver;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to retrieve alert limits for budget: " + AWSBudgetService.access$getBudgetName$p(this.this$0);
                        }
                    });
                    v3 = CollectionsKt.emptyList();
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
    public Object setAlertLimits(@NotNull List<String> var1_1, double var2_2, double var4_3, @NotNull Continuation<? super BudgetResult> $completion) {
        if (!($completion instanceof setAlertLimits.1)) ** GOTO lbl-1000
        var22_5 = $completion;
        if ((var22_5.label & -2147483648) != 0) {
            var22_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                double D$0;
                double D$1;
                /* synthetic */ Object result;
                final /* synthetic */ AWSBudgetService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setAlertLimits(null, 0.0, 0.0, (Continuation<? super BudgetResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var23_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var7_8 = this;
                $this$setAlertLimits_u24lambda_u2414 = var7_8;
                $i$a$-runCatching-AWSBudgetService$setAlertLimits$2 = false;
                $continuation.L$0 = emails;
                $continuation.L$1 = $this$setAlertLimits_u24lambda_u2414;
                $continuation.D$0 = minThreshold;
                $continuation.D$1 = maxThreshold;
                $continuation.label = 1;
                v0 = super.describeBudgetNotifications((Continuation<? super DescribeNotificationsForBudgetResponse>)$continuation);
                ** if (v0 != var23_7) goto lbl26
lbl25:
                // 1 sources

                return var23_7;
lbl26:
                // 1 sources

                ** GOTO lbl37
            }
            case 1: {
                $i$a$-runCatching-AWSBudgetService$setAlertLimits$2 = false;
                maxThreshold = $continuation.D$1;
                minThreshold = $continuation.D$0;
                $this$setAlertLimits_u24lambda_u2414 = (AWSBudgetService)$continuation.L$1;
                emails = (List)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl37:
                    // 2 sources

                    existingNotifications = ((DescribeNotificationsForBudgetResponse)v0).notifications();
                    Intrinsics.checkNotNull((Object)existingNotifications);
                    $this$forEach$iv = (Object[])existingNotifications;
                    $i$f$forEach = false;
                    var13_15 = $this$forEach$iv.iterator();
                    while (var13_15.hasNext()) {
                        element$iv = var13_15.next();
                        oldNotification = (Notification)element$iv;
                        $i$a$-forEach-AWSBudgetService$setAlertLimits$2$1 = false;
                        $this$setAlertLimits_u24lambda_u2414.budgetClient.deleteNotification((DeleteNotificationRequest)DeleteNotificationRequest.builder().accountId($this$setAlertLimits_u24lambda_u2414.accountId).budgetName($this$setAlertLimits_u24lambda_u2414.budgetName).notification(oldNotification).build());
                    }
                    $this$forEach$iv = new Double[]{Boxing.boxDouble((double)minThreshold), Boxing.boxDouble((double)maxThreshold)};
                    $this$forEach$iv = SetsKt.setOf((Object[])$this$forEach$iv);
                    $i$f$forEach = false;
                    var13_15 = $this$forEach$iv.iterator();
                    while (var13_15.hasNext()) {
                        element$iv = var13_15.next();
                        threshold = ((Number)element$iv).doubleValue();
                        $i$a$-forEach-AWSBudgetService$setAlertLimits$2$2 = false;
                        notificationWithSubscriber = super.createNotificationWithSubscriber(emails, threshold);
                        $this$setAlertLimits_u24lambda_u2414.budgetClient.createNotification((CreateNotificationRequest)CreateNotificationRequest.builder().accountId($this$setAlertLimits_u24lambda_u2414.accountId).budgetName($this$setAlertLimits_u24lambda_u2414.budgetName).notification(notificationWithSubscriber.notification()).subscribers((Collection)notificationWithSubscriber.subscribers()).build());
                    }
                    AWSBudgetService.logger.info((Function0)new Function0<Object>(minThreshold, maxThreshold){
                        final /* synthetic */ double $minThreshold;
                        final /* synthetic */ double $maxThreshold;
                        {
                            this.$minThreshold = $minThreshold;
                            this.$maxThreshold = $maxThreshold;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Successfully updated budget with new alert limits for thresholds: " + this.$minThreshold + "% and " + this.$maxThreshold + "%";
                        }
                    });
                    $this$setAlertLimits_u24lambda_u2414 = Result.constructor-impl((Object)new BudgetResult(BudgetStatus.SUCCESS, null, 2, null));
                }
                catch (Throwable $i$a$-runCatching-AWSBudgetService$setAlertLimits$2) {
                    $this$setAlertLimits_u24lambda_u2414 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AWSBudgetService$setAlertLimits$2));
                }
                var7_8 = $this$setAlertLimits_u24lambda_u2414;
                v1 = Result.exceptionOrNull-impl((Object)var7_8);
                if (v1 == null) {
                    v2 = var7_8;
                } else {
                    e = v1;
                    $i$a$-getOrElse-AWSBudgetService$setAlertLimits$3 = false;
                    AWSBudgetService.logger.error(e, (Function0)setAlertLimits.3.1.INSTANCE);
                    v2 = new BudgetResult(BudgetStatus.FAILURE, e.getMessage());
                }
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final boolean matchesThreshold(Notification $this$matchesThreshold, double threshold) {
        return $this$matchesThreshold.threshold() == threshold && $this$matchesThreshold.comparisonOperator() == ComparisonOperator.GREATER_THAN;
    }

    private final Object getBudget(Continuation<? super Budget> $completion) {
        return this.budgetClient.describeBudget((DescribeBudgetRequest)DescribeBudgetRequest.builder().accountId(this.accountId).budgetName(this.budgetName).build()).budget();
    }

    private final Budget createBudgetObject(double maxBudget) {
        List tagKeyValue = CollectionsKt.listOf((Object)("user:InstanceId$" + this.instanceID));
        logger.info((Function0)new Function0<Object>((List<String>)tagKeyValue){
            final /* synthetic */ List<String> $tagKeyValue;
            {
                this.$tagKeyValue = $tagKeyValue;
                super(0);
            }

            public final Object invoke() {
                return "tag key value is  " + this.$tagKeyValue;
            }
        });
        Expression filterExpression = (Expression)Expression.builder().tags((TagValues)TagValues.builder().key(TAG_KEY).values((Collection)tagKeyValue).build()).build();
        Object object = Budget.builder().budgetName(this.budgetName).budgetLimit((Spend)Spend.builder().amount(new BigDecimal(String.valueOf(maxBudget))).unit("USD").build()).budgetType(budgetType).filterExpression(filterExpression).timeUnit(TIME_UNIT).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (Budget)object;
    }

    /*
     * WARNING - void declaration
     */
    private final List<Subscriber> getSubscribers(List<String> emails) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = emails;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void email;
            String string = (String)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add((Subscriber)Subscriber.builder().subscriptionType(SubscriptionType.EMAIL).address((String)email).build());
        }
        return (List)destination$iv$iv;
    }

    private final Notification createNotification(double threshold) {
        Object object = Notification.builder().comparisonOperator(ComparisonOperator.GREATER_THAN).threshold(Double.valueOf(threshold)).thresholdType(ThresholdType.PERCENTAGE).notificationType(NotificationType.ACTUAL).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (Notification)object;
    }

    private final NotificationWithSubscribers createNotificationWithSubscriber(List<String> emails, double threshold) {
        List<Subscriber> subscribers = this.getSubscribers(emails);
        Notification notification = this.createNotification(threshold);
        Object object = NotificationWithSubscribers.builder().notification(notification).subscribers((Collection)subscribers).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (NotificationWithSubscribers)object;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getAllBudgetAlertEmails(Continuation<? super List<String>> $completion) {
        if (!($completion instanceof getAllBudgetAlertEmails.1)) ** GOTO lbl-1000
        var16_2 = $completion;
        if ((var16_2.label & -2147483648) != 0) {
            var16_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AWSBudgetService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AWSBudgetService.access$getAllBudgetAlertEmails(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_5 = this;
                $this$getAllBudgetAlertEmails_u24lambda_u2420 = var2_5;
                $i$a$-runCatching-AWSBudgetService$getAllBudgetAlertEmails$2 = false;
                $continuation.L$0 = $this$getAllBudgetAlertEmails_u24lambda_u2420;
                $continuation.label = 1;
                v0 = super.describeBudgetNotifications((Continuation<? super DescribeNotificationsForBudgetResponse>)$continuation);
                ** if (v0 != var17_4) goto lbl23
lbl22:
                // 1 sources

                return var17_4;
lbl23:
                // 1 sources

                ** GOTO lbl31
            }
            case 1: {
                $i$a$-runCatching-AWSBudgetService$getAllBudgetAlertEmails$2 = false;
                $this$getAllBudgetAlertEmails_u24lambda_u2420 = (AWSBudgetService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl31:
                    // 2 sources

                    v1 = ((DescribeNotificationsForBudgetResponse)v0).notifications();
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"notifications(...)");
                    $this$flatMap$iv = v1;
                    $i$f$flatMap = false;
                    var7_11 = $this$flatMap$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$flatMapTo = false;
                    for (T element$iv$iv : $this$flatMapTo$iv$iv) {
                        notification = (Notification)element$iv$iv;
                        $i$a$-flatMap-AWSBudgetService$getAllBudgetAlertEmails$2$1 = false;
                        v2 = $this$getAllBudgetAlertEmails_u24lambda_u2420.budgetClient.describeSubscribersForNotification((DescribeSubscribersForNotificationRequest)DescribeSubscribersForNotificationRequest.builder().accountId($this$getAllBudgetAlertEmails_u24lambda_u2420.accountId).budgetName($this$getAllBudgetAlertEmails_u24lambda_u2420.budgetName).notification(notification).build()).subscribers();
                        Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"subscribers(...)");
                        list$iv$iv = v2;
                        CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                    }
                    $this$filter$iv = (List)destination$iv$iv;
                    $i$f$filter = false;
                    $this$flatMapTo$iv$iv = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        it = (Subscriber)element$iv$iv;
                        $i$a$-filter-AWSBudgetService$getAllBudgetAlertEmails$2$2 = false;
                        if (!(it.subscriptionType() == SubscriptionType.EMAIL)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$map$iv = (List)destination$iv$iv;
                    $i$f$map = false;
                    $this$filterTo$iv$iv = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        it = (Subscriber)item$iv$iv;
                        var14_18 = destination$iv$iv;
                        $i$a$-map-AWSBudgetService$getAllBudgetAlertEmails$2$3 = false;
                        var14_18.add(it.address());
                    }
                    $this$getAllBudgetAlertEmails_u24lambda_u2420 = Result.constructor-impl((Object)CollectionsKt.distinct((Iterable)((List)destination$iv$iv)));
                }
                catch (Throwable $i$a$-runCatching-AWSBudgetService$getAllBudgetAlertEmails$2) {
                    $this$getAllBudgetAlertEmails_u24lambda_u2420 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AWSBudgetService$getAllBudgetAlertEmails$2));
                }
                var2_5 = $this$getAllBudgetAlertEmails_u24lambda_u2420;
                v3 = Result.exceptionOrNull-impl((Object)var2_5);
                if (v3 == null) {
                    v4 = var2_5;
                } else {
                    e = v3;
                    $i$a$-getOrElse-AWSBudgetService$getAllBudgetAlertEmails$3 = false;
                    AWSBudgetService.logger.error(e, (Function0)getAllBudgetAlertEmails.3.1.INSTANCE);
                    v4 = CollectionsKt.emptyList();
                }
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object describeBudgetNotifications(Continuation<? super DescribeNotificationsForBudgetResponse> $completion) {
        Object $this$describeBudgetNotifications_u24lambda_u2422;
        Object object = this;
        try {
            $this$describeBudgetNotifications_u24lambda_u2422 = object;
            boolean bl = false;
            $this$describeBudgetNotifications_u24lambda_u2422 = Result.constructor-impl((Object)((AWSBudgetService)$this$describeBudgetNotifications_u24lambda_u2422).budgetClient.describeNotificationsForBudget((DescribeNotificationsForBudgetRequest)DescribeNotificationsForBudgetRequest.builder().accountId(((AWSBudgetService)$this$describeBudgetNotifications_u24lambda_u2422).accountId).budgetName(((AWSBudgetService)$this$describeBudgetNotifications_u24lambda_u2422).budgetName).build()));
        }
        catch (Throwable bl) {
            $this$describeBudgetNotifications_u24lambda_u2422 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object = $this$describeBudgetNotifications_u24lambda_u2422;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object);
        if (throwable != null) {
            Throwable e = throwable;
            boolean bl = false;
            logger.error(e, (Function0)new Function0<Object>(this){
                final /* synthetic */ AWSBudgetService this$0;
                {
                    this.this$0 = $receiver;
                    super(0);
                }

                public final Object invoke() {
                    return "Failed to describe notifications for budget: " + AWSBudgetService.access$getBudgetName$p(this.this$0);
                }
            });
            throw e;
        }
        Object object2 = object;
        Intrinsics.checkNotNullExpressionValue((Object)object2, (String)"getOrElse(...)");
        return object2;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getBudgetNotification(@NotNull Continuation<? super BudgetNotification> $completion) {
        if (!($completion instanceof getBudgetNotification.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AWSBudgetService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getBudgetNotification((Continuation<? super BudgetNotification>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getAlertLimits((Continuation<? super List<Double>>)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AWSBudgetService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                var2_5 = (List)v0;
                $continuation.L$0 = var2_5;
                $continuation.label = 2;
                v1 = this.getAllBudgetAlertEmails((Continuation<? super List<String>>)$continuation);
                if (v1 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl33
            }
            case 2: {
                var2_5 = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                var5_6 = (List)v1;
                var6_7 = var2_5;
                return new BudgetNotification(var6_7, var5_6);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getAlertLimits(AWSBudgetService $this, Continuation $completion) {
        return $this.getAlertLimits((Continuation<? super List<Double>>)$completion);
    }

    public static final /* synthetic */ Object access$getBudget(AWSBudgetService $this, Continuation $completion) {
        return $this.getBudget((Continuation<? super Budget>)$completion);
    }

    public static final /* synthetic */ Object access$getAllBudgetAlertEmails(AWSBudgetService $this, Continuation $completion) {
        return $this.getAllBudgetAlertEmails((Continuation<? super List<String>>)$completion);
    }

    public static final /* synthetic */ Object access$describeBudgetNotifications(AWSBudgetService $this, Continuation $completion) {
        return $this.describeBudgetNotifications((Continuation<? super DescribeNotificationsForBudgetResponse>)$completion);
    }

    public static final /* synthetic */ String access$getBudgetName$p(AWSBudgetService $this) {
        return $this.budgetName;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/budget/impl/aws/AWSBudgetService$Companion;", "", "()V", "BUDGET_NAME", "", "DEFAULT_BUDGET_AMOUNT", "", "DEFAULT_MAX_THRESHOLD", "DEFAULT_MIN_THRESHOLD", "TAG_KEY", "TIME_UNIT", "budgetType", "Lsoftware/amazon/awssdk/services/budgets/model/BudgetType;", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-budget.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

