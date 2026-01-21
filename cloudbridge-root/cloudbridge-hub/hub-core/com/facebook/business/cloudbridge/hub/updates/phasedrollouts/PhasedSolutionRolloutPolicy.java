/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.BucketIndex
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.updates.phasedrollouts;

import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.PhasedSolutionRolloutPolicy;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfig;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigCacheWrapper;
import com.facebook.business.cloudbridge.infra.core.BucketIndex;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy;
import java.lang.invoke.LambdaMetafactory;
import java.util.List;
import java.util.function.Predicate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/PhasedSolutionRolloutPolicy;", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionRolloutPolicy;", "rolloutConfigCache", "Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/RolloutConfigCacheWrapper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/RolloutConfigCacheWrapper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "getRolloutIndex", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isRolloutEnabled", "", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "version", "", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PhasedSolutionRolloutPolicy
implements SolutionRolloutPolicy {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final RolloutConfigCacheWrapper rolloutConfigCache;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public PhasedSolutionRolloutPolicy(@NotNull RolloutConfigCacheWrapper rolloutConfigCache, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)rolloutConfigCache, (String)"rolloutConfigCache");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.rolloutConfigCache = rolloutConfigCache;
        this.clusterMetadata = clusterMetadata;
    }

    @Nullable
    public Object getRolloutIndex(@NotNull Continuation<? super Integer> $completion) {
        return Boxing.boxInt((int)BucketIndex.INSTANCE.get(1, 10, this.clusterMetadata.getInstanceId()));
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object isRolloutEnabled(@NotNull BuiltinSolution var1_1, @NotNull String var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isRolloutEnabled.1)) ** GOTO lbl-1000
        var12_4 = $completion;
        if ((var12_4.label & -2147483648) != 0) {
            var12_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ PhasedSolutionRolloutPolicy this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isRolloutEnabled(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $i$a$-runCatching-PhasedSolutionRolloutPolicy$isRolloutEnabled$2 = false;
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.rolloutConfigCache.getConfigByVersion((String)version, (Continuation<? super RolloutConfig>)$continuation);
                ** if (v0 != var13_6) goto lbl21
lbl20:
                // 1 sources

                return var13_6;
lbl21:
                // 1 sources

                ** GOTO lbl29
            }
            case 1: {
                $i$a$-runCatching-PhasedSolutionRolloutPolicy$isRolloutEnabled$2 = false;
                this = (PhasedSolutionRolloutPolicy)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                config = (RolloutConfig)v0;
                var6_11 = config.getBuckets();
                $continuation.L$0 = this;
                $continuation.L$1 = config;
                $continuation.L$2 = var6_11;
                $continuation.label = 2;
                v1 = this.getRolloutIndex((Continuation<? super Integer>)$continuation);
                ** if (v1 != var13_6) goto lbl38
lbl37:
                // 1 sources

                return var13_6;
lbl38:
                // 1 sources

                ** GOTO lbl48
            }
            case 2: {
                $i$a$-runCatching-PhasedSolutionRolloutPolicy$isRolloutEnabled$2 = false;
                var6_11 = (List<Integer>)$continuation.L$2;
                config = (RolloutConfig)$continuation.L$1;
                this = (PhasedSolutionRolloutPolicy)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl48:
                    // 2 sources

                    isRolloutBucketPresent = var6_11.contains(v1);
                    isRolloutBlocked = config.getBlockedInstanceIds().stream().anyMatch((Predicate<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, isRolloutEnabled$lambda$3$lambda$0(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Z)((Function1)((Function1)new Function1<String, Boolean>(this){
                        final /* synthetic */ PhasedSolutionRolloutPolicy this$0;
                        {
                            this.this$0 = $receiver;
                            super(1);
                        }

                        public final Boolean invoke(String it) {
                            return StringsKt.equals((String)it, (String)PhasedSolutionRolloutPolicy.access$getClusterMetadata$p(this.this$0).getInstanceId(), (boolean)true);
                        }
                    })));
                    isRolloutInstanceIdPresent = config.getAllowedInstanceIds().stream().anyMatch((Predicate<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, isRolloutEnabled$lambda$3$lambda$1(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Z)((Function1)((Function1)new Function1<String, Boolean>(this){
                        final /* synthetic */ PhasedSolutionRolloutPolicy this$0;
                        {
                            this.this$0 = $receiver;
                            super(1);
                        }

                        public final Boolean invoke(String it) {
                            return StringsKt.equals((String)it, (String)PhasedSolutionRolloutPolicy.access$getClusterMetadata$p(this.this$0).getInstanceId(), (boolean)true);
                        }
                    })));
                    isClusterTypeBlocked = config.getBlockedClusterTypes().stream().anyMatch((Predicate<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, isRolloutEnabled$lambda$3$lambda$2(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Z)((Function1)((Function1)new Function1<String, Boolean>(this){
                        final /* synthetic */ PhasedSolutionRolloutPolicy this$0;
                        {
                            this.this$0 = $receiver;
                            super(1);
                        }

                        public final Boolean invoke(String it) {
                            return StringsKt.equals((String)it, (String)PhasedSolutionRolloutPolicy.access$getClusterMetadata$p(this.this$0).getClusterType().getValue(), (boolean)true);
                        }
                    })));
                    var4_8 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)(isRolloutBlocked == false && (isRolloutBucketPresent != false && isClusterTypeBlocked == false || isRolloutInstanceIdPresent != false))));
                }
                catch (Throwable config) {
                    var4_8 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)config));
                }
                v2 = Result.exceptionOrNull-impl((Object)var4_8);
                if (v2 == null) {
                    v3 = var4_8;
                } else {
                    ex = v2;
                    $i$a$-getOrElse-PhasedSolutionRolloutPolicy$isRolloutEnabled$3 = false;
                    PhasedSolutionRolloutPolicy.logger.error(ex, (Function0)isRolloutEnabled.3.1.INSTANCE);
                    v3 = Boxing.boxBoolean((boolean)false);
                }
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final boolean isRolloutEnabled$lambda$3$lambda$0(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean isRolloutEnabled$lambda$3$lambda$1(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean isRolloutEnabled$lambda$3$lambda$2(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(PhasedSolutionRolloutPolicy $this) {
        return $this.clusterMetadata;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/PhasedSolutionRolloutPolicy$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

