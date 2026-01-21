/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.SolutionsList
 *  com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates$Result
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate$Status
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver
 *  javax.inject.Inject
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
 *  kotlin.time.Duration
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp;

import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.SolutionsList;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.SolutionUpdatesBase;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.GKESolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.UpdateRunner;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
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
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001c\u001dB7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0015J&\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0010H\u0094@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GKESolutionUpdates;", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/SolutionUpdatesBase;", "solutionVersionsResolver", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;", "builtinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "automaticUpdateManager", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;", "solutionsList", "Lcom/facebook/business/cloudbridge/infra/solutions/SolutionsList;", "updateRunner", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/UpdateRunner;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;Lcom/facebook/business/cloudbridge/infra/solutions/SolutionsList;Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/UpdateRunner;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "isAutomaticUpdateBlockEnabled", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAutomaticUpdateBlocked", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runUpdate", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdates$Result;", "versionNumber", "", "isAutomaticUpdate", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "FailedUpdateEvaluationWindow", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGKESolutionUpdates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GKESolutionUpdates.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GKESolutionUpdates\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n774#2:131\n865#2,2:132\n1755#2,2:134\n774#2:136\n865#2:137\n866#2:139\n1757#2:140\n1#3:138\n*S KotlinDebug\n*F\n+ 1 GKESolutionUpdates.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GKESolutionUpdates\n*L\n85#1:131\n85#1:132,2\n90#1:134,2\n94#1:136\n94#1:137\n94#1:139\n90#1:140\n*E\n"})
public final class GKESolutionUpdates
extends SolutionUpdatesBase {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final UpdateRunner updateRunner;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public GKESolutionUpdates(@NotNull SolutionVersionsResolver solutionVersionsResolver, @NotNull BuiltinSolutionsManager builtinSolutionsManager, @NotNull AutomaticUpdateManager automaticUpdateManager, @NotNull SolutionsList solutionsList, @NotNull UpdateRunner updateRunner, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)solutionVersionsResolver, (String)"solutionVersionsResolver");
        Intrinsics.checkNotNullParameter((Object)builtinSolutionsManager, (String)"builtinSolutionsManager");
        Intrinsics.checkNotNullParameter((Object)automaticUpdateManager, (String)"automaticUpdateManager");
        Intrinsics.checkNotNullParameter((Object)solutionsList, (String)"solutionsList");
        Intrinsics.checkNotNullParameter((Object)updateRunner, (String)"updateRunner");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        super(solutionVersionsResolver, builtinSolutionsManager, automaticUpdateManager, solutionsList);
        this.updateRunner = updateRunner;
        this.flags = flags;
    }

    /*
     * Unable to fully structure code
     */
    private final Object isAutomaticUpdateBlockEnabled(Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isAutomaticUpdateBlockEnabled.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ GKESolutionUpdates this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return GKESolutionUpdates.access$isAutomaticUpdateBlockEnabled(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.flags.get("automatic_update", (Continuation)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                automaticUpdateFeatureSet = (CloudbridgeFlagSet)v0;
                v1 = automaticUpdateFeatureSet.getBool("automatic_update_block_enabled");
                v2 = automaticUpdateBlockEnabled = v1 != null ? v1 : false;
                if (automaticUpdateBlockEnabled) {
                    GKESolutionUpdates.logger.info((Function0)isAutomaticUpdateBlockEnabled.2.INSTANCE);
                } else {
                    GKESolutionUpdates.logger.info((Function0)isAutomaticUpdateBlockEnabled.3.INSTANCE);
                }
                return Boxing.boxBoolean((boolean)(automaticUpdateBlockEnabled != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object isAutomaticUpdateBlocked(BuiltinSolution var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isAutomaticUpdateBlocked.1)) ** GOTO lbl-1000
        var30_3 = $completion;
        if ((var30_3.label & -2147483648) != 0) {
            var30_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ GKESolutionUpdates this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return GKESolutionUpdates.access$isAutomaticUpdateBlocked(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var31_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = new FailedUpdateEvaluationWindow[]{new FailedUpdateEvaluationWindow(480L, 3), new FailedUpdateEvaluationWindow(120L, 2), new FailedUpdateEvaluationWindow(30L, 1)};
                failedUpdateEvaluationWindows = CollectionsKt.listOf((Object[])var4_6);
                $continuation.L$0 = solution;
                $continuation.L$1 = failedUpdateEvaluationWindows;
                $continuation.label = 1;
                v0 = this.updateRunner.getUpdates(solution, (Continuation<? super List<SolutionVersionUpdate>>)$continuation);
                if (v0 == var31_5) {
                    return var31_5;
                }
                ** GOTO lbl26
            }
            case 1: {
                failedUpdateEvaluationWindows = (List)$continuation.L$1;
                solution = (BuiltinSolution)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                $this$filter$iv = (Iterable)v0;
                $i$f$filter = false;
                var7_12 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (SolutionVersionUpdate)element$iv$iv;
                    $i$a$-filter-GKESolutionUpdates$isAutomaticUpdateBlocked$updates$1 = false;
                    if (!(it.getStatus() == SolutionVersionUpdate.Status.FAILED)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                updates = (List)destination$iv$iv;
                $this$any$iv = failedUpdateEvaluationWindows;
                $i$f$any = false;
                if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl44
                v1 = false;
                ** GOTO lbl80
lbl44:
                // 2 sources

                for (T element$iv : $this$any$iv) {
                    window = (FailedUpdateEvaluationWindow)element$iv;
                    $i$a$-any-GKESolutionUpdates$isAutomaticUpdateBlocked$shouldBlock$1 = false;
                    v2 = Instant.now();
                    var12_21 = DurationKt.toDuration((long)window.getDurationMinutes(), (DurationUnit)DurationUnit.MINUTES);
                    var14_23 = Duration.getNanosecondsComponent-impl((long)var12_21);
                    var15_24 = Duration.getInWholeSeconds-impl((long)var12_21);
                    v3 = java.time.Duration.ofSeconds(var15_24, var14_23);
                    Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"toComponents-impl(...)");
                    timeEval = v2.minus(v3);
                    $this$filter$iv = updates;
                    $i$f$filter = false;
                    var19_27 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        update = (SolutionVersionUpdate)element$iv$iv;
                        $i$a$-filter-GKESolutionUpdates$isAutomaticUpdateBlocked$shouldBlock$1$count$1 = false;
                        if (update.getStartedAtTime() != null) {
                            $i$a$-let-GKESolutionUpdates$isAutomaticUpdateBlocked$shouldBlock$1$count$1$1 = false;
                            v4 = it.isAfter(timeEval);
                        } else {
                            v4 = false;
                        }
                        if (!v4) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    count = ((List)destination$iv$iv).size();
                    if (count >= window.getMaxFailed()) {
                        GKESolutionUpdates.logger.info((Function0)new Function0<Object>(solution, count, window){
                            final /* synthetic */ BuiltinSolution $solution;
                            final /* synthetic */ int $count;
                            final /* synthetic */ FailedUpdateEvaluationWindow $window;
                            {
                                this.$solution = $solution;
                                this.$count = $count;
                                this.$window = $window;
                                super(0);
                            }

                            public final Object invoke() {
                                return "solution " + this.$solution.getSolutionName() + " has " + this.$count + " failed updates in last " + this.$window.getDurationMinutes() + " minutes.";
                            }
                        });
                    }
                    if (!(count >= window.getMaxFailed())) continue;
                    v1 = true;
                    ** GOTO lbl80
                }
                v1 = false;
lbl80:
                // 3 sources

                shouldBlock = v1;
                return Boxing.boxBoolean((boolean)(shouldBlock != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    protected Object runUpdate(@NotNull BuiltinSolution var1_1, @NotNull String var2_2, boolean var3_3, @NotNull Continuation<? super SolutionUpdates.Result> $completion) {
        if (!($completion instanceof runUpdate.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ GKESolutionUpdates this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.runUpdate(null, null, false, (Continuation<? super SolutionUpdates.Result>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = solution;
                $continuation.L$2 = versionNumber;
                $continuation.Z$0 = isAutomaticUpdate;
                $continuation.label = 1;
                v0 = this.getSolutionVersionsResolver().hasPendingUpdateVersion(solution, (Continuation)$continuation);
                if (v0 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                isAutomaticUpdate = $continuation.Z$0;
                versionNumber = (String)$continuation.L$2;
                solution = (BuiltinSolution)$continuation.L$1;
                this = (GKESolutionUpdates)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) ** GOTO lbl31
                v1 = new SolutionUpdates.Result(false, "An update is already pending");
                ** GOTO lbl101
lbl31:
                // 1 sources

                if (!isAutomaticUpdate) ** GOTO lbl64
                $continuation.L$0 = this;
                $continuation.L$1 = solution;
                $continuation.L$2 = versionNumber;
                $continuation.label = 2;
                v2 = this.isAutomaticUpdateBlockEnabled((Continuation<? super Boolean>)$continuation);
                if (v2 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl46
            }
            case 2: {
                versionNumber = (String)$continuation.L$2;
                solution = (BuiltinSolution)$continuation.L$1;
                this = (GKESolutionUpdates)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl46:
                // 2 sources

                if (!((Boolean)v2).booleanValue()) ** GOTO lbl64
                $continuation.L$0 = this;
                $continuation.L$1 = solution;
                $continuation.L$2 = versionNumber;
                $continuation.label = 3;
                v3 = this.isAutomaticUpdateBlocked(solution, (Continuation<? super Boolean>)$continuation);
                if (v3 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl61
            }
            case 3: {
                versionNumber = (String)$continuation.L$2;
                solution = (BuiltinSolution)$continuation.L$1;
                this = (GKESolutionUpdates)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl61:
                // 2 sources

                if (!((Boolean)v3).booleanValue()) ** GOTO lbl64
                v1 = new SolutionUpdates.Result(false, "Automatic update for solution " + solution.getSolutionName() + " is blocked");
                ** GOTO lbl101
lbl64:
                // 3 sources

                var5_8 = this;
                $this$runUpdate_u24lambda_u244 = (GKESolutionUpdates)var5_8;
                $i$a$-runCatching-GKESolutionUpdates$runUpdate$2 = false;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v4 = $this$runUpdate_u24lambda_u244.updateRunner.runUpdate(solution, versionNumber, (Continuation<? super Unit>)$continuation);
                ** if (v4 != var10_7) goto lbl77
lbl76:
                // 1 sources

                return var10_7;
lbl77:
                // 1 sources

                ** GOTO lbl84
            }
            case 4: {
                $i$a$-runCatching-GKESolutionUpdates$runUpdate$2 = false;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl84:
                    // 2 sources

                    $this$runUpdate_u24lambda_u244 = Result.constructor-impl((Object)new SolutionUpdates.Result(true, null, 2, null));
                }
                catch (Throwable $i$a$-runCatching-GKESolutionUpdates$runUpdate$2) {
                    $this$runUpdate_u24lambda_u244 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-GKESolutionUpdates$runUpdate$2));
                }
                var5_8 = $this$runUpdate_u24lambda_u244;
                v5 = Result.exceptionOrNull-impl((Object)var5_8);
                if (v5 == null) {
                    v6 = var5_8;
                } else {
                    ex = v5;
                    $i$a$-getOrElse-GKESolutionUpdates$runUpdate$3 = false;
                    v7 = ex.getMessage();
                    if (v7 == null) {
                        v7 = "Unknown Error";
                    }
                    v6 = new SolutionUpdates.Result(false, v7);
                }
                v1 = (SolutionUpdates.Result)v6;
lbl101:
                // 3 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$isAutomaticUpdateBlockEnabled(GKESolutionUpdates $this, Continuation $completion) {
        return $this.isAutomaticUpdateBlockEnabled((Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$isAutomaticUpdateBlocked(GKESolutionUpdates $this, BuiltinSolution solution, Continuation $completion) {
        return $this.isAutomaticUpdateBlocked(solution, (Continuation<? super Boolean>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GKESolutionUpdates$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GKESolutionUpdates$FailedUpdateEvaluationWindow;", "", "durationMinutes", "", "maxFailed", "", "(JI)V", "getDurationMinutes", "()J", "getMaxFailed", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class FailedUpdateEvaluationWindow {
        private final long durationMinutes;
        private final int maxFailed;

        public FailedUpdateEvaluationWindow(long durationMinutes, int maxFailed) {
            this.durationMinutes = durationMinutes;
            this.maxFailed = maxFailed;
        }

        public final long getDurationMinutes() {
            return this.durationMinutes;
        }

        public final int getMaxFailed() {
            return this.maxFailed;
        }

        public final long component1() {
            return this.durationMinutes;
        }

        public final int component2() {
            return this.maxFailed;
        }

        @NotNull
        public final FailedUpdateEvaluationWindow copy(long durationMinutes, int maxFailed) {
            return new FailedUpdateEvaluationWindow(durationMinutes, maxFailed);
        }

        public static /* synthetic */ FailedUpdateEvaluationWindow copy$default(FailedUpdateEvaluationWindow failedUpdateEvaluationWindow, long l, int n, int n2, Object object) {
            if ((n2 & 1) != 0) {
                l = failedUpdateEvaluationWindow.durationMinutes;
            }
            if ((n2 & 2) != 0) {
                n = failedUpdateEvaluationWindow.maxFailed;
            }
            return failedUpdateEvaluationWindow.copy(l, n);
        }

        @NotNull
        public String toString() {
            return "FailedUpdateEvaluationWindow(durationMinutes=" + this.durationMinutes + ", maxFailed=" + this.maxFailed + ")";
        }

        public int hashCode() {
            int result = Long.hashCode(this.durationMinutes);
            result = result * 31 + Integer.hashCode(this.maxFailed);
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FailedUpdateEvaluationWindow)) {
                return false;
            }
            FailedUpdateEvaluationWindow failedUpdateEvaluationWindow = (FailedUpdateEvaluationWindow)other;
            if (this.durationMinutes != failedUpdateEvaluationWindow.durationMinutes) {
                return false;
            }
            return this.maxFailed == failedUpdateEvaluationWindow.maxFailed;
        }
    }
}

