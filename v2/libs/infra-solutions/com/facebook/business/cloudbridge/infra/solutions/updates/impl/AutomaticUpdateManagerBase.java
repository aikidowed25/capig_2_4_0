/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType
 *  com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdatePlan
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AutomaticUpdatesConfig
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdatePlan;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.AutomaticUpdateManagerBase;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AutomaticUpdatesConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0082@\u00a2\u0006\u0002\u0010\u0014J\"\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0096@\u00a2\u0006\u0002\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/AutomaticUpdateManagerBase;", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "getConfigDao", "()Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "getSolutionUpdatePlan", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdatePlan;", "solutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSolutionUpdatePlans", "", "solutionTypes", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAutomaticUpdateEnabled", "", "setSolutionUpdatePlan", "solutionUpdatePlan", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdatePlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSolutionUpdatePlanImpl", "setSolutionUpdatePlans", "solutionUpdatePlans", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAutomaticUpdateManagerBase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutomaticUpdateManagerBase.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/AutomaticUpdateManagerBase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1557#2:65\n1628#2,3:66\n1557#2:69\n1628#2,3:70\n*S KotlinDebug\n*F\n+ 1 AutomaticUpdateManagerBase.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/AutomaticUpdateManagerBase\n*L\n46#1:65\n46#1:66,3\n52#1:69\n52#1:70,3\n*E\n"})
public abstract class AutomaticUpdateManagerBase
implements AutomaticUpdateManager {
    @NotNull
    private final ConfigDao configDao;

    public AutomaticUpdateManagerBase(@NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.configDao = configDao;
    }

    @NotNull
    public final ConfigDao getConfigDao() {
        return this.configDao;
    }

    /*
     * Exception decompiling
     */
    private final Object setSolutionUpdatePlanImpl(SolutionUpdatePlan var1_1, Continuation<? super SolutionUpdatePlan> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Nullable
    public Object setSolutionUpdatePlan(@NotNull SolutionUpdatePlan solutionUpdatePlan, @NotNull Continuation<? super SolutionUpdatePlan> $completion) {
        return this.setSolutionUpdatePlanImpl(solutionUpdatePlan, $completion);
    }

    @Nullable
    public Object getSolutionUpdatePlan(@NotNull BuiltinSolutionType solutionType, @NotNull Continuation<? super SolutionUpdatePlan> $completion) {
        return AutomaticUpdateManagerBase.getSolutionUpdatePlan$suspendImpl(this, solutionType, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object getSolutionUpdatePlan$suspendImpl(AutomaticUpdateManagerBase var0, BuiltinSolutionType var1_1, Continuation<? super SolutionUpdatePlan> $completion) {
        if (!($completion instanceof getSolutionUpdatePlan.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AutomaticUpdateManagerBase this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AutomaticUpdateManagerBase.getSolutionUpdatePlan$suspendImpl(this.this$0, null, (Continuation<? super SolutionUpdatePlan>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = solutionType;
                $continuation.L$0 = var3_6;
                $continuation.label = 1;
                v0 = $this.isAutomaticUpdateEnabled((BuiltinSolutionType)solutionType, (Continuation<? super Boolean>)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl23
            }
            case 1: {
                var3_6 = (BuiltinSolutionType)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                var6_7 = (Boolean)v0;
                var7_8 = var3_6;
                return new SolutionUpdatePlan(var7_8, var6_7 != false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object setSolutionUpdatePlans(@NotNull List<SolutionUpdatePlan> solutionUpdatePlans, @NotNull Continuation<? super List<SolutionUpdatePlan>> $completion) {
        return AutomaticUpdateManagerBase.setSolutionUpdatePlans$suspendImpl(this, solutionUpdatePlans, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object setSolutionUpdatePlans$suspendImpl(AutomaticUpdateManagerBase var0, List<SolutionUpdatePlan> var1_1, Continuation<? super List<SolutionUpdatePlan>> $completion) {
        if (!($completion instanceof setSolutionUpdatePlans.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ AutomaticUpdateManagerBase this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AutomaticUpdateManagerBase.setSolutionUpdatePlans$suspendImpl(this.this$0, null, (Continuation<? super List<SolutionUpdatePlan>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$map$iv = (Iterable)solutionUpdatePlans;
                $i$f$map = false;
                var5_8 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var8_11 = $this$mapTo$iv$iv.iterator();
lbl18:
                // 2 sources

                while (var8_11.hasNext()) {
                    item$iv$iv = var8_11.next();
                    var10_13 = (SolutionUpdatePlan)item$iv$iv;
                    var12_15 = destination$iv$iv;
                    $i$a$-map-AutomaticUpdateManagerBase$setSolutionUpdatePlans$2 = false;
                    $continuation.L$0 = $this;
                    $continuation.L$1 = destination$iv$iv;
                    $continuation.L$2 = var8_11;
                    $continuation.L$3 = var12_15;
                    $continuation.label = 1;
                    v0 = $this.setSolutionUpdatePlanImpl((SolutionUpdatePlan)it, (Continuation<? super SolutionUpdatePlan>)$continuation);
                    if (v0 == var15_5) {
                        return var15_5;
                    }
                    ** GOTO lbl43
                }
                break;
            }
            case 1: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-AutomaticUpdateManagerBase$setSolutionUpdatePlans$2 = false;
                var12_15 = (Collection)$continuation.L$3;
                var8_11 = (Iterator<T>)$continuation.L$2;
                destination$iv$iv = (Collection)$continuation.L$1;
                $this = (AutomaticUpdateManagerBase)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl43:
                // 2 sources

                var12_15.add((SolutionUpdatePlan)v0);
                ** GOTO lbl18
            }
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getSolutionUpdatePlans(@NotNull List<? extends BuiltinSolutionType> solutionTypes, @NotNull Continuation<? super List<SolutionUpdatePlan>> $completion) {
        return AutomaticUpdateManagerBase.getSolutionUpdatePlans$suspendImpl(this, solutionTypes, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object getSolutionUpdatePlans$suspendImpl(AutomaticUpdateManagerBase var0, List<? extends BuiltinSolutionType> var1_1, Continuation<? super List<SolutionUpdatePlan>> $completion) {
        if (!($completion instanceof getSolutionUpdatePlans.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ AutomaticUpdateManagerBase this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AutomaticUpdateManagerBase.getSolutionUpdatePlans$suspendImpl(this.this$0, null, (Continuation<? super List<SolutionUpdatePlan>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$map$iv = (Iterable)solutionTypes;
                $i$f$map = false;
                var5_8 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var8_11 = $this$mapTo$iv$iv.iterator();
lbl18:
                // 2 sources

                while (var8_11.hasNext()) {
                    item$iv$iv = var8_11.next();
                    var10_13 = (BuiltinSolutionType)item$iv$iv;
                    var12_15 = destination$iv$iv;
                    $i$a$-map-AutomaticUpdateManagerBase$getSolutionUpdatePlans$2 = false;
                    $continuation.L$0 = $this;
                    $continuation.L$1 = destination$iv$iv;
                    $continuation.L$2 = var8_11;
                    $continuation.L$3 = var12_15;
                    $continuation.label = 1;
                    v0 = $this.getSolutionUpdatePlan((BuiltinSolutionType)it, (Continuation<? super SolutionUpdatePlan>)$continuation);
                    if (v0 == var15_5) {
                        return var15_5;
                    }
                    ** GOTO lbl43
                }
                break;
            }
            case 1: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-AutomaticUpdateManagerBase$getSolutionUpdatePlans$2 = false;
                var12_15 = (Collection)$continuation.L$3;
                var8_11 = (Iterator<T>)$continuation.L$2;
                destination$iv$iv = (Collection)$continuation.L$1;
                $this = (AutomaticUpdateManagerBase)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl43:
                // 2 sources

                var12_15.add((SolutionUpdatePlan)v0);
                ** GOTO lbl18
            }
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object isAutomaticUpdateEnabled(@NotNull BuiltinSolutionType solutionType, @NotNull Continuation<? super Boolean> $completion) {
        return AutomaticUpdateManagerBase.isAutomaticUpdateEnabled$suspendImpl(this, solutionType, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object isAutomaticUpdateEnabled$suspendImpl(AutomaticUpdateManagerBase var0, BuiltinSolutionType var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isAutomaticUpdateEnabled.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AutomaticUpdateManagerBase this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AutomaticUpdateManagerBase.isAutomaticUpdateEnabled$suspendImpl(this.this$0, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = solutionType;
                $continuation.label = 1;
                v0 = $this.configDao.readConfig(Reflection.getOrCreateKotlinClass(AutomaticUpdatesConfig.class), (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                solutionType = (BuiltinSolutionType)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                config = (AutomaticUpdatesConfig)v0;
                var4_7 = solutionType;
                switch (WhenMappings.$EnumSwitchMapping$0[var4_7.ordinal()]) {
                    case 1: {
                        v1 = config.getHubEnabled();
                        break;
                    }
                    case 2: {
                        v1 = config.getCapigEnabled();
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return Boxing.boxBoolean((boolean)v1);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$setSolutionUpdatePlanImpl(AutomaticUpdateManagerBase $this, SolutionUpdatePlan solutionUpdatePlan, Continuation $completion) {
        return $this.setSolutionUpdatePlanImpl(solutionUpdatePlan, (Continuation<? super SolutionUpdatePlan>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[BuiltinSolutionType.values().length];
            try {
                nArray[BuiltinSolutionType.FSH.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[BuiltinSolutionType.CAPIG.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

