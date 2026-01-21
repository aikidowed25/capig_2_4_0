/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.random.Random
 *  kotlin.time.Duration
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.metrics.handler;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.web.metrics.CloudbridgeMetricsServiceImpl;
import com.facebook.business.cloudbridge.hub.web.metrics.handler.MetricsRoutesHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus;
import java.time.Clock;
import java.time.Instant;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\r\u001a\u00020\u000eH\u0094@\u00a2\u0006\u0002\u0010\u000fJ%\u0010\u0010\u001a\u00020\u0011*\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0012H\u0002\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/metrics/handler/MetricsRoutesHandler;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskBaseHandler;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "cloudbridgeMetricsService", "Lcom/facebook/business/cloudbridge/hub/web/metrics/CloudbridgeMetricsServiceImpl;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/hub/web/metrics/CloudbridgeMetricsServiceImpl;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "getScopes", "()Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "run", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sample", "Lkotlin/time/Duration;", "Lkotlin/Pair;", "sample-5sfh64U", "(Lkotlin/Pair;)J", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class MetricsRoutesHandler
extends SchedulerTaskBaseHandler {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final CloudbridgeMetricsServiceImpl cloudbridgeMetricsService;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudbridgeFlags flags;

    @Inject
    public MetricsRoutesHandler(@NotNull CloudBridgeScopes scopes, @NotNull CloudbridgeMetricsServiceImpl cloudbridgeMetricsService, @NotNull ClusterMetadata clusterMetadata, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)((Object)cloudbridgeMetricsService), (String)"cloudbridgeMetricsService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        super("Scheduler_Task_Metrics");
        this.scopes = scopes;
        this.cloudbridgeMetricsService = cloudbridgeMetricsService;
        this.clusterMetadata = clusterMetadata;
        this.flags = flags;
    }

    @NotNull
    public final CloudBridgeScopes getScopes() {
        return this.scopes;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object run(@NotNull Continuation<? super SchedulerTaskResult> $completion) {
        if (!($completion instanceof run.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ MetricsRoutesHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.run((Continuation<? super SchedulerTaskResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.flags.get("telemetry", (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (MetricsRoutesHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = ((CloudbridgeFlagSet)v0).getBool("lcs_enable_cb_metrics_query");
                v2 = enableLCSMetricsQuery = v1 != null ? v1 : true;
                if (this.clusterMetadata.getClusterType() != ClusterType.AWS_APPRUNNER || enableLCSMetricsQuery) {
                    v3 = this.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getSimpleName(...)");
                    BuildersKt.launch$default((CoroutineScope)this.scopes.newScope(v3), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
                        Object L$0;
                        int label;
                        final /* synthetic */ MetricsRoutesHandler this$0;
                        {
                            this.this$0 = $receiver;
                            super(2, $completion);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object var1_1) {
                            var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    executionTime = Clock.systemDefaultZone().instant();
                                    jitterDuration = MetricsRoutesHandler.access$sample-5sfh64U(this.this$0, TuplesKt.to((Object)Duration.box-impl((long)DurationKt.toDuration((int)0, (DurationUnit)DurationUnit.MINUTES)), (Object)Duration.box-impl((long)DurationKt.toDuration((int)1, (DurationUnit)DurationUnit.MINUTES))));
                                    this.L$0 = executionTime;
                                    this.label = 1;
                                    v0 = DelayKt.delay-VtjQ1oo((long)jitterDuration, (Continuation)((Continuation)this));
                                    if (v0 == var5_2) {
                                        return var5_2;
                                    }
                                    ** GOTO lbl19
                                }
                                case 1: {
                                    executionTime = (Instant)this.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = $result;
lbl19:
                                    // 2 sources

                                    v1 = MetricsRoutesHandler.access$getCloudbridgeMetricsService$p(this.this$0);
                                    Intrinsics.checkNotNull((Object)executionTime);
                                    this.L$0 = null;
                                    this.label = 2;
                                    v2 = v1.publishMetrics(executionTime, (Continuation<? super Unit>)((Continuation)this));
                                    if (v2 == var5_2) {
                                        return var5_2;
                                    }
                                    ** GOTO lbl30
                                }
                                case 2: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v2 = $result;
lbl30:
                                    // 2 sources

                                    return Unit.INSTANCE;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (int)3, null);
                }
                return new SchedulerTaskResult(SchedulerTaskStatus.SUCCESS, null, 2, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final long sample-5sfh64U(Pair<Duration, Duration> $this$sample_u2d5sfh64U) {
        return DurationKt.toDuration((long)Random.Default.nextLong(Duration.getInWholeMilliseconds-impl((long)((Duration)$this$sample_u2d5sfh64U.getFirst()).unbox-impl()), Duration.getInWholeMilliseconds-impl((long)((Duration)$this$sample_u2d5sfh64U.getSecond()).unbox-impl())), (DurationUnit)DurationUnit.MILLISECONDS);
    }

    public static final /* synthetic */ long access$sample-5sfh64U(MetricsRoutesHandler $this, Pair $receiver) {
        return $this.sample-5sfh64U((Pair<Duration, Duration>)$receiver);
    }

    public static final /* synthetic */ CloudbridgeMetricsServiceImpl access$getCloudbridgeMetricsService$p(MetricsRoutesHandler $this) {
        return $this.cloudbridgeMetricsService;
    }
}

