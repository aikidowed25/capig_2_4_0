/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.SolutionsList
 *  com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates$Result
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.SolutionsList;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.SolutionUpdatesBase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u0000 &2\u00020\u0001:\u0001&B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ&\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u00a4@\u00a2\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u001dJV\u0010\u001e\u001a\u00020\u00142F\u0010\u001f\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0016\u00a2\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0018\u00a2\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0#\u0012\u0006\u0012\u0004\u0018\u00010$0 H\u0096@\u00a2\u0006\u0002\u0010%R\u0014\u0010\u0006\u001a\u00020\u0007X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\b\u001a\u00020\tX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/SolutionUpdatesBase;", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdates;", "solutionVersionsResolver", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;", "builtinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "automaticUpdateManager", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;", "solutionsList", "Lcom/facebook/business/cloudbridge/infra/solutions/SolutionsList;", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;Lcom/facebook/business/cloudbridge/infra/solutions/SolutionsList;)V", "getAutomaticUpdateManager", "()Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;", "getBuiltinSolutionsManager", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "getSolutionVersionsResolver", "()Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;", "getSolutionsList", "()Lcom/facebook/business/cloudbridge/infra/solutions/SolutionsList;", "runUpdate", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdates$Result;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "versionNumber", "", "isAutomaticUpdate", "", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAutomatic", "isAllowed", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nSolutionUpdatesBase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolutionUpdatesBase.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/SolutionUpdatesBase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n774#2:91\n865#2,2:92\n1755#2,2:94\n295#2,2:96\n1757#2:98\n*S KotlinDebug\n*F\n+ 1 SolutionUpdatesBase.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/SolutionUpdatesBase\n*L\n53#1:91\n53#1:92,2\n56#1:94,2\n59#1:96,2\n56#1:98\n*E\n"})
public abstract class SolutionUpdatesBase
implements SolutionUpdates {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final SolutionVersionsResolver solutionVersionsResolver;
    @NotNull
    private final BuiltinSolutionsManager builtinSolutionsManager;
    @NotNull
    private final AutomaticUpdateManager automaticUpdateManager;
    @NotNull
    private final SolutionsList solutionsList;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public SolutionUpdatesBase(@NotNull SolutionVersionsResolver solutionVersionsResolver, @NotNull BuiltinSolutionsManager builtinSolutionsManager, @NotNull AutomaticUpdateManager automaticUpdateManager, @NotNull SolutionsList solutionsList) {
        Intrinsics.checkNotNullParameter((Object)solutionVersionsResolver, (String)"solutionVersionsResolver");
        Intrinsics.checkNotNullParameter((Object)builtinSolutionsManager, (String)"builtinSolutionsManager");
        Intrinsics.checkNotNullParameter((Object)automaticUpdateManager, (String)"automaticUpdateManager");
        Intrinsics.checkNotNullParameter((Object)solutionsList, (String)"solutionsList");
        this.solutionVersionsResolver = solutionVersionsResolver;
        this.builtinSolutionsManager = builtinSolutionsManager;
        this.automaticUpdateManager = automaticUpdateManager;
        this.solutionsList = solutionsList;
    }

    @NotNull
    protected final SolutionVersionsResolver getSolutionVersionsResolver() {
        return this.solutionVersionsResolver;
    }

    @NotNull
    protected final BuiltinSolutionsManager getBuiltinSolutionsManager() {
        return this.builtinSolutionsManager;
    }

    @NotNull
    protected final AutomaticUpdateManager getAutomaticUpdateManager() {
        return this.automaticUpdateManager;
    }

    @NotNull
    protected final SolutionsList getSolutionsList() {
        return this.solutionsList;
    }

    @Nullable
    public Object update(@NotNull BuiltinSolution solution, @NotNull String versionNumber, @NotNull Continuation<? super SolutionUpdates.Result> $completion) {
        return SolutionUpdatesBase.update$suspendImpl(this, solution, versionNumber, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object update$suspendImpl(SolutionUpdatesBase var0, BuiltinSolution var1_1, String var2_2, Continuation<? super SolutionUpdates.Result> $completion) {
        if (!($completion instanceof update.1)) ** GOTO lbl-1000
        var10_4 = $completion;
        if ((var10_4.label & -2147483648) != 0) {
            var10_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ SolutionUpdatesBase this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return SolutionUpdatesBase.update$suspendImpl(this.this$0, null, null, (Continuation<? super SolutionUpdates.Result>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                SolutionUpdatesBase.logger.info((Function0)new Function0<Object>(solution, versionNumber){
                    final /* synthetic */ BuiltinSolution $solution;
                    final /* synthetic */ String $versionNumber;
                    {
                        this.$solution = $solution;
                        this.$versionNumber = $versionNumber;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Attempting manual update of " + this.$solution.getHumanReadableName() + " to version " + this.$versionNumber;
                    }
                });
                $continuation.L$0 = $this;
                $continuation.L$1 = solution;
                $continuation.L$2 = versionNumber;
                $continuation.label = 1;
                v0 = $this.builtinSolutionsManager.isSolutionInstalled(solution, (Continuation)$continuation);
                if (v0 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl27
            }
            case 1: {
                versionNumber = (String)$continuation.L$2;
                solution = (BuiltinSolution)$continuation.L$1;
                $this = (SolutionUpdatesBase)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    return new SolutionUpdates.Result(false, "solution " + solution + " is not present in the system");
                }
                $continuation.L$0 = $this;
                $continuation.L$1 = solution;
                $continuation.L$2 = versionNumber;
                $continuation.label = 2;
                v1 = $this.solutionVersionsResolver.getAvailableVersions(solution, (Continuation)$continuation);
                if (v1 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl43
            }
            case 2: {
                versionNumber = (String)$continuation.L$2;
                solution = (BuiltinSolution)$continuation.L$1;
                $this = (SolutionUpdatesBase)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl43:
                // 2 sources

                var4_7 = (Iterable)v1;
                for (T var6_9 : var4_7) {
                    it = (BuiltinSolutionVersion)var6_9;
                    $i$a$-find-SolutionUpdatesBase$update$3 = false;
                    if (!Intrinsics.areEqual((Object)StringsKt.substringAfter$default((String)it.getId(), (char)'/', null, (int)2, null), (Object)versionNumber)) continue;
                    v2 = var6_9;
                    ** GOTO lbl51
                }
                v2 = null;
lbl51:
                // 2 sources

                if (v2 == null) ** GOTO lbl64
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v3 = $this.runUpdate(solution, versionNumber, false, (Continuation<? super SolutionUpdates.Result>)$continuation);
                if (v3 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl63
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl63:
                // 2 sources

                return v3;
            }
lbl64:
            // 1 sources

            return new SolutionUpdates.Result(false, "Unknown target version " + versionNumber);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object updateAutomatic(@NotNull Function3<? super BuiltinSolution, ? super String, ? super Continuation<? super Boolean>, ? extends Object> isAllowed, @NotNull Continuation<? super SolutionUpdates.Result> $completion) {
        return SolutionUpdatesBase.updateAutomatic$suspendImpl(this, isAllowed, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object updateAutomatic$suspendImpl(SolutionUpdatesBase var0, Function3<? super BuiltinSolution, ? super String, ? super Continuation<? super Boolean>, ? extends Object> var1_1, Continuation<? super SolutionUpdates.Result> $completion) {
        block19: {
            block20: {
                block23: {
                    block22: {
                        block21: {
                            block18: {
                                if (!($completion instanceof updateAutomatic.1)) ** GOTO lbl-1000
                                var18_3 = $completion;
                                if ((var18_3.label & -2147483648) != 0) {
                                    var18_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(var0, $completion){
                                        Object L$0;
                                        Object L$1;
                                        Object L$2;
                                        Object L$3;
                                        Object L$4;
                                        Object L$5;
                                        /* synthetic */ Object result;
                                        final /* synthetic */ SolutionUpdatesBase this$0;
                                        int label;
                                        {
                                            this.this$0 = this$0;
                                            super($completion);
                                        }

                                        @Nullable
                                        public final Object invokeSuspend(@NotNull Object $result) {
                                            this.result = $result;
                                            this.label |= Integer.MIN_VALUE;
                                            return SolutionUpdatesBase.updateAutomatic$suspendImpl(this.this$0, null, (Continuation<? super SolutionUpdates.Result>)((Continuation)this));
                                        }
                                    };
                                }
                                $result = $continuation.result;
                                var19_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        SolutionUpdatesBase.logger.info((Function0)updateAutomatic.2.INSTANCE);
                                        $continuation.L$0 = $this;
                                        $continuation.L$1 = isAllowed;
                                        $continuation.label = 1;
                                        v0 = $this.solutionsList.getInstalledSolutionsSortedByVersion((Continuation)$continuation);
                                        if (v0 == var19_5) {
                                            return var19_5;
                                        }
                                        ** GOTO lbl25
                                    }
                                    case 1: {
                                        isAllowed = (Function3)$continuation.L$1;
                                        $this = (SolutionUpdatesBase)$continuation.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v0 = $result;
lbl25:
                                        // 2 sources

                                        $this$filter$iv = (Iterable)v0;
                                        $i$f$filter = false;
                                        var6_8 = $this$filter$iv;
                                        destination$iv$iv = new ArrayList<E>();
                                        $i$f$filterTo = false;
                                        var9_12 = $this$filterTo$iv$iv.iterator();
lbl31:
                                        // 3 sources

                                        while (var9_12.hasNext()) {
                                            element$iv$iv = var9_12.next();
                                            builtinSolution = (BuiltinSolution)element$iv$iv;
                                            $i$a$-filter-SolutionUpdatesBase$updateAutomatic$isUpdated$1 = false;
                                            $continuation.L$0 = $this;
                                            $continuation.L$1 = isAllowed;
                                            $continuation.L$2 = destination$iv$iv;
                                            $continuation.L$3 = var9_12;
                                            $continuation.L$4 = element$iv$iv;
                                            $continuation.label = 2;
                                            v1 = $this.automaticUpdateManager.isAutomaticUpdateEnabled(builtinSolution.getSolutionType(), (Continuation)$continuation);
                                            if (v1 == var19_5) {
                                                return var19_5;
                                            }
                                            ** GOTO lbl57
                                        }
                                        break;
                                    }
                                    case 2: {
                                        $i$f$filter = false;
                                        $i$f$filterTo = false;
                                        $i$a$-filter-SolutionUpdatesBase$updateAutomatic$isUpdated$1 = false;
                                        element$iv$iv = $continuation.L$4;
                                        var9_12 = (Iterator<T>)$continuation.L$3;
                                        destination$iv$iv = (Collection)$continuation.L$2;
                                        isAllowed = (Function3)$continuation.L$1;
                                        $this = (SolutionUpdatesBase)$continuation.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v1 = $result;
lbl57:
                                        // 2 sources

                                        if (!((Boolean)v1).booleanValue()) ** GOTO lbl31
                                        destination$iv$iv.add(element$iv$iv);
                                        ** GOTO lbl31
                                    }
                                }
                                $this$any$iv = (List)destination$iv$iv;
                                $i$f$any = false;
                                if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) break block18;
                                v2 = false;
                                break block19;
                            }
                            var6_8 = $this$any$iv.iterator();
lbl68:
                            // 2 sources

                            while (var6_8.hasNext()) {
                                element$iv = var6_8.next();
                                builtinSolution = (BuiltinSolution)element$iv;
                                $i$a$-any-SolutionUpdatesBase$updateAutomatic$isUpdated$2 = false;
                                $continuation.L$0 = $this;
                                $continuation.L$1 = isAllowed;
                                $continuation.L$2 = var6_8;
                                $continuation.L$3 = builtinSolution;
                                $continuation.L$4 = null;
                                $continuation.L$5 = null;
                                $continuation.label = 3;
                                v3 = $this.solutionVersionsResolver.getAvailableVersions(builtinSolution, (Continuation)$continuation);
                                if (v3 == var19_5) {
                                    return var19_5;
                                }
                                ** GOTO lbl93
                            }
                            {
                                break block20;
                                case 3: {
                                    $i$f$any = false;
                                    $i$a$-any-SolutionUpdatesBase$updateAutomatic$isUpdated$2 = false;
                                    builtinSolution = (BuiltinSolution)$continuation.L$3;
                                    var6_8 = (Iterator)$continuation.L$2;
                                    isAllowed = (Function3)$continuation.L$1;
                                    $this = (SolutionUpdatesBase)$continuation.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v3 = $result;
lbl93:
                                    // 2 sources

                                    $this$firstOrNull$iv = (Iterable)v3;
                                    $i$f$firstOrNull = false;
                                    $i$a$-filter-SolutionUpdatesBase$updateAutomatic$isUpdated$1 = $this$firstOrNull$iv.iterator();
lbl96:
                                    // 2 sources

                                    while ($i$a$-filter-SolutionUpdatesBase$updateAutomatic$isUpdated$1.hasNext()) {
                                        element$iv = $i$a$-filter-SolutionUpdatesBase$updateAutomatic$isUpdated$1.next();
                                        availVersion = (BuiltinSolutionVersion)element$iv;
                                        $i$a$-firstOrNull-SolutionUpdatesBase$updateAutomatic$isUpdated$2$1 = false;
                                        SolutionUpdatesBase.logger.info((Function0)new Function0<Object>(availVersion, builtinSolution){
                                            final /* synthetic */ BuiltinSolutionVersion $availVersion;
                                            final /* synthetic */ BuiltinSolution $builtinSolution;
                                            {
                                                this.$availVersion = $availVersion;
                                                this.$builtinSolution = $builtinSolution;
                                                super(0);
                                            }

                                            public final Object invoke() {
                                                return "evaluating available version " + this.$availVersion.getVersionNumber() + " of solution " + this.$builtinSolution;
                                            }
                                        });
                                        $continuation.L$0 = $this;
                                        $continuation.L$1 = isAllowed;
                                        $continuation.L$2 = var6_8;
                                        $continuation.L$3 = builtinSolution;
                                        $continuation.L$4 = $i$a$-filter-SolutionUpdatesBase$updateAutomatic$isUpdated$1;
                                        $continuation.L$5 = element$iv;
                                        $continuation.label = 4;
                                        v4 = isAllowed.invoke((Object)builtinSolution, (Object)availVersion.getVersionNumber(), (Object)$continuation);
                                        if (v4 == var19_5) {
                                            return var19_5;
                                        }
                                        ** GOTO lbl127
                                    }
                                    break;
                                }
                                case 4: {
                                    $i$f$any = false;
                                    $i$a$-any-SolutionUpdatesBase$updateAutomatic$isUpdated$2 = false;
                                    $i$f$firstOrNull = false;
                                    $i$a$-firstOrNull-SolutionUpdatesBase$updateAutomatic$isUpdated$2$1 = false;
                                    element$iv = $continuation.L$5;
                                    $i$a$-filter-SolutionUpdatesBase$updateAutomatic$isUpdated$1 = (Iterator<T>)$continuation.L$4;
                                    builtinSolution = (BuiltinSolution)$continuation.L$3;
                                    var6_8 = (Iterator)$continuation.L$2;
                                    isAllowed = (Function3)$continuation.L$1;
                                    $this = (SolutionUpdatesBase)$continuation.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v4 = $result;
lbl127:
                                    // 2 sources

                                    if (!((Boolean)v4).booleanValue()) ** GOTO lbl96
                                    v5 = element$iv;
                                    break block21;
                                }
                            }
                            v5 = null;
                        }
                        var16_24 = (BuiltinSolutionVersion)v5;
                        if (var16_24 == null) break block22;
                        availVersion = var16_24;
                        $i$a$-let-SolutionUpdatesBase$updateAutomatic$isUpdated$2$2 = false;
                        SolutionUpdatesBase.logger.info((Function0)new Function0<Object>(availVersion, builtinSolution){
                            final /* synthetic */ BuiltinSolutionVersion $availVersion;
                            final /* synthetic */ BuiltinSolution $builtinSolution;
                            {
                                this.$availVersion = $availVersion;
                                this.$builtinSolution = $builtinSolution;
                                super(0);
                            }

                            public final Object invoke() {
                                return "applying available version " + this.$availVersion.getVersionNumber() + " of solution " + this.$builtinSolution;
                            }
                        });
                        $continuation.L$0 = $this;
                        $continuation.L$1 = isAllowed;
                        $continuation.L$2 = var6_8;
                        $continuation.L$3 = null;
                        $continuation.L$4 = null;
                        $continuation.L$5 = null;
                        $continuation.label = 5;
                        v6 = $this.runUpdate(builtinSolution, availVersion.getVersionNumber(), true, (Continuation<? super SolutionUpdates.Result>)$continuation);
                        if (v6 == var19_5) {
                            return var19_5;
                        }
                        ** GOTO lbl157
                        {
                            case 5: {
                                $i$f$any = false;
                                $i$a$-any-SolutionUpdatesBase$updateAutomatic$isUpdated$2 = false;
                                $i$a$-let-SolutionUpdatesBase$updateAutomatic$isUpdated$2$2 = false;
                                var6_8 = (Iterator)$continuation.L$2;
                                isAllowed = (Function3)$continuation.L$1;
                                $this = (SolutionUpdatesBase)$continuation.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v6 = $result;
lbl157:
                                // 2 sources

                                v7 = true;
                                break block23;
                            }
                        }
                    }
                    v7 = false;
                }
                if (!v7) ** GOTO lbl68
                v2 = true;
                break block19;
            }
            v2 = false;
        }
        isUpdated = v2;
        return new SolutionUpdates.Result(isUpdated != false, null, 2, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    protected abstract Object runUpdate(@NotNull BuiltinSolution var1, @NotNull String var2, boolean var3, @NotNull Continuation<? super SolutionUpdates.Result> var4);

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/SolutionUpdatesBase$Companion;", "", "()V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        protected final KLogger getLogger() {
            return logger;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

