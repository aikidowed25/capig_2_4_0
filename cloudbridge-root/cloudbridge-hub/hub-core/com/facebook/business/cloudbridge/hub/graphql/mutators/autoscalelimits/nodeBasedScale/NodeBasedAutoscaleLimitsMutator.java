/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.AutoscaleManager
 *  com.facebook.business.cloudbridge.autoscale.NodeBasedAutoscale$AutoscaleLimits
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.nodeBasedScale;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.NodeBasedAutoscale;
import com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.nodeBasedScale.NodeBasedAutoscaleLimitsMutator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/autoscalelimits/nodeBasedScale/NodeBasedAutoscaleLimitsMutator;", "", "autoscaleManager", "Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;", "(Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;)V", "updateAutoscaleLimits", "", "maximumInstances", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class NodeBasedAutoscaleLimitsMutator {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AutoscaleManager autoscaleManager;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public NodeBasedAutoscaleLimitsMutator(@NotNull AutoscaleManager autoscaleManager) {
        Intrinsics.checkNotNullParameter((Object)autoscaleManager, (String)"autoscaleManager");
        this.autoscaleManager = autoscaleManager;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateAutoscaleLimits(int var1_1, @NotNull Continuation<? super Boolean> $completion) {
        block12: {
            if (!($completion instanceof updateAutoscaleLimits.1)) ** GOTO lbl-1000
            var10_3 = $completion;
            if ((var10_3.label & -2147483648) != 0) {
                var10_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    /* synthetic */ Object result;
                    final /* synthetic */ NodeBasedAutoscaleLimitsMutator this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.updateAutoscaleLimits(0, (Continuation<? super Boolean>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = this.autoscaleManager.getNodeBasedAutoscale();
                    if (v0 == null) break;
                    nodeBasedAutoscale = v0;
                    $i$a$-let-NodeBasedAutoscaleLimitsMutator$updateAutoscaleLimits$2 = false;
                    var5_9 = this;
                    (NodeBasedAutoscaleLimitsMutator)var5_9;
                    $i$a$-runCatching-NodeBasedAutoscaleLimitsMutator$updateAutoscaleLimits$2$1 = false;
                    $continuation.label = 1;
                    v1 = var3_6.setMaxInstanceLimits(new NodeBasedAutoscale.AutoscaleLimits(null, Boxing.boxInt((int)maximumInstances), null, 5, null), (Continuation)$continuation);
                    ** if (v1 != var11_5) goto lbl27
lbl26:
                    // 1 sources

                    return var11_5;
lbl27:
                    // 1 sources

                    ** GOTO lbl35
                }
                case 1: {
                    $i$a$-let-NodeBasedAutoscaleLimitsMutator$updateAutoscaleLimits$2 = false;
                    $i$a$-runCatching-NodeBasedAutoscaleLimitsMutator$updateAutoscaleLimits$2$1 = false;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl35:
                        // 2 sources

                        NodeBasedAutoscaleLimitsMutator.logger.info("Status of updating autoscale limits: " + ((updated = ((Boolean)v1).booleanValue()) != false));
                        var6_13 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)(updated != false)));
                    }
                    catch (Throwable $i$a$-runCatching-NodeBasedAutoscaleLimitsMutator$updateAutoscaleLimits$2$1) {
                        var6_13 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-NodeBasedAutoscaleLimitsMutator$updateAutoscaleLimits$2$1));
                    }
                    var5_9 = var6_13;
                    v2 = Result.exceptionOrNull-impl((Object)var5_9);
                    if (v2 == null) {
                        v3 = var5_9;
                    } else {
                        ex = v2;
                        $i$a$-getOrElse-NodeBasedAutoscaleLimitsMutator$updateAutoscaleLimits$2$2 = false;
                        NodeBasedAutoscaleLimitsMutator.logger.error(ex, (Function0)updateAutoscaleLimits.2.2.1.INSTANCE);
                        v3 = Boxing.boxBoolean((boolean)false);
                    }
                    v4 = (Boolean)v3;
                    break block12;
                }
            }
            v4 = false;
        }
        return Boxing.boxBoolean((boolean)v4);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/autoscalelimits/nodeBasedScale/NodeBasedAutoscaleLimitsMutator$Companion;", "", "()V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final KLogger getLogger() {
            return logger;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

