/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates$Result
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.random.Random
 *  kotlinx.coroutines.DelayKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.update;

import com.facebook.business.cloudbridge.hub.web.update.SolutionUpdateHandler;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.DelayKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0094@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u0082@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/update/SolutionUpdateHandler;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskBaseHandler;", "solutionUpdates", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdates;", "solutionRolloutPolicy", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionRolloutPolicy;", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdates;Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionRolloutPolicy;)V", "run", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAutomatic", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SolutionUpdateHandler
extends SchedulerTaskBaseHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final SolutionUpdates solutionUpdates;
    @NotNull
    private final SolutionRolloutPolicy solutionRolloutPolicy;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    private static final long MAX_DELAY_MS = 60000L;

    @Inject
    public SolutionUpdateHandler(@NotNull SolutionUpdates solutionUpdates, @NotNull SolutionRolloutPolicy solutionRolloutPolicy) {
        Intrinsics.checkNotNullParameter((Object)solutionUpdates, (String)"solutionUpdates");
        Intrinsics.checkNotNullParameter((Object)solutionRolloutPolicy, (String)"solutionRolloutPolicy");
        super("Scheduler_Task_AutomaticUpdates");
        this.solutionUpdates = solutionUpdates;
        this.solutionRolloutPolicy = solutionRolloutPolicy;
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateAutomatic(Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateAutomatic.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ SolutionUpdateHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return SolutionUpdateHandler.access$updateAutomatic(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.solutionUpdates.updateAutomatic((Function3)new Function3<BuiltinSolution, String, Continuation<? super Boolean>, Object>(this, null){
                    int label;
                    /* synthetic */ Object L$0;
                    /* synthetic */ Object L$1;
                    final /* synthetic */ SolutionUpdateHandler this$0;
                    {
                        this.this$0 = $receiver;
                        super(3, $completion);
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
                                BuiltinSolution builtinSolution = (BuiltinSolution)this.L$0;
                                String versionNumber = (String)this.L$1;
                                this.L$0 = null;
                                this.label = 1;
                                Object object3 = SolutionUpdateHandler.access$getSolutionRolloutPolicy$p(this.this$0).isRolloutEnabled(builtinSolution, versionNumber, (Continuation)this);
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

                    public final Object invoke(BuiltinSolution p1, String p2, Continuation<? super Boolean> p3) {
                        var var4_4 = new /* invalid duplicate definition of identical inner class */;
                        var4_4.L$0 = p1;
                        var4_4.L$1 = p2;
                        return var4_4.invokeSuspend(Unit.INSTANCE);
                    }
                }, (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                if ((isUpdated = (SolutionUpdates.Result)v0).getResult()) {
                    SolutionUpdateHandler.logger.info((Function0)new Function0<Object>(isUpdated){
                        final /* synthetic */ SolutionUpdates.Result $isUpdated;
                        {
                            this.$isUpdated = $isUpdated;
                            super(0);
                        }

                        public final Object invoke() {
                            String string = this.$isUpdated.getReason();
                            if (string == null) {
                                string = "";
                            }
                            return "SolutionUpdateHandler completed successfully. " + string;
                        }
                    });
                } else {
                    SolutionUpdateHandler.logger.info((Function0)new Function0<Object>(isUpdated){
                        final /* synthetic */ SolutionUpdates.Result $isUpdated;
                        {
                            this.$isUpdated = $isUpdated;
                            super(0);
                        }

                        public final Object invoke() {
                            String string = this.$isUpdated.getReason();
                            if (string == null) {
                                string = "";
                            }
                            return "SolutionUpdateHandler failed. " + string;
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object run(@NotNull Continuation<? super SchedulerTaskResult> $completion) {
        if (!($completion instanceof run.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ SolutionUpdateHandler this$0;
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
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = DelayKt.delay((long)Random.Default.nextLong(60000L), (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (SolutionUpdateHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.updateAutomatic((Continuation<? super Unit>)$continuation);
                if (v1 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl31
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl31:
                // 2 sources

                return new SchedulerTaskResult(SchedulerTaskStatus.SUCCESS, null, 2, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$updateAutomatic(SolutionUpdateHandler $this, Continuation $completion) {
        return $this.updateAutomatic((Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ SolutionRolloutPolicy access$getSolutionRolloutPolicy$p(SolutionUpdateHandler $this) {
        return $this.solutionRolloutPolicy;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/update/SolutionUpdateHandler$Companion;", "", "()V", "MAX_DELAY_MS", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

