/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor$DefaultImpls
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor$ExecutionResult
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.executor.dual;

import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.solutions.executor.CloudExecutor;
import com.facebook.business.cloudbridge.infra.solutions.executor.Executor;
import com.facebook.business.cloudbridge.infra.solutions.executor.LocalExecutor;
import com.facebook.business.cloudbridge.infra.solutions.executor.dual.DualExecutor;
import java.time.Duration;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0082@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010JN\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@\u00a2\u0006\u0002\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/dual/DualExecutor;", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor;", "localExecutor", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/LocalExecutor;", "cloudExecutor", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/CloudExecutor;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/infra/solutions/executor/LocalExecutor;Lcom/facebook/business/cloudbridge/infra/solutions/executor/CloudExecutor;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "isForceLocalExecutorEnabled", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor$ExecutionResult;", "executionId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "taskId", "scriptUrl", "scriptParams", "", "customAttributes", "", "timeoutDuration", "Ljava/time/Duration;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/time/Duration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class DualExecutor
implements Executor {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final LocalExecutor localExecutor;
    @NotNull
    private final CloudExecutor cloudExecutor;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public DualExecutor(@NotNull LocalExecutor localExecutor, @NotNull CloudExecutor cloudExecutor, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)localExecutor, (String)"localExecutor");
        Intrinsics.checkNotNullParameter((Object)cloudExecutor, (String)"cloudExecutor");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        this.localExecutor = localExecutor;
        this.cloudExecutor = cloudExecutor;
        this.flags = flags;
    }

    /*
     * Unable to fully structure code
     */
    private final Object isForceLocalExecutorEnabled(Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isForceLocalExecutorEnabled.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DualExecutor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DualExecutor.access$isForceLocalExecutorEnabled(this.this$0, (Continuation)this);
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
                v1 = automaticUpdateFeatureSet.getBool("force_local_executor_enabled");
                v2 = forceLocalExecutorEnabled = v1 != null ? v1 : false;
                if (forceLocalExecutorEnabled) {
                    DualExecutor.logger.info((Function0)isForceLocalExecutorEnabled.2.INSTANCE);
                } else {
                    DualExecutor.logger.info((Function0)isForceLocalExecutorEnabled.3.INSTANCE);
                }
                return Boxing.boxBoolean((boolean)(forceLocalExecutorEnabled != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object run(@NotNull String var1_1, @NotNull String var2_2, @NotNull Map<String, String> var3_3, @NotNull Map<String, ? extends Object> var4_4, @NotNull Duration var5_5, @NotNull Continuation<? super Executor.ExecutionResult> $completion) {
        block13: {
            if (!($completion instanceof run.1)) ** GOTO lbl-1000
            var8_7 = $completion;
            if ((var8_7.label & -2147483648) != 0) {
                var8_7.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    /* synthetic */ Object result;
                    final /* synthetic */ DualExecutor this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.run(null, null, null, null, null, (Continuation<? super Executor.ExecutionResult>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var9_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.L$1 = taskId;
                    $continuation.L$2 = scriptUrl;
                    $continuation.L$3 = scriptParams;
                    $continuation.L$4 = customAttributes;
                    $continuation.L$5 = timeoutDuration;
                    $continuation.label = 1;
                    v0 = this.isForceLocalExecutorEnabled((Continuation<? super Boolean>)$continuation);
                    if (v0 == var9_9) {
                        return var9_9;
                    }
                    ** GOTO lbl33
                }
                case 1: {
                    timeoutDuration = (Duration)$continuation.L$5;
                    customAttributes = (Map)$continuation.L$4;
                    scriptParams = (Map)$continuation.L$3;
                    scriptUrl = (String)$continuation.L$2;
                    taskId = (String)$continuation.L$1;
                    this = (DualExecutor)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl33:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) break;
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.L$5 = null;
                    $continuation.label = 2;
                    v1 = this.localExecutor.run(taskId, scriptUrl, scriptParams, customAttributes, timeoutDuration, (Continuation)$continuation);
                    if (v1 == var9_9) {
                        return var9_9;
                    }
                    ** GOTO lbl48
                }
                case 2: {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl48:
                    // 2 sources

                    return v1;
                }
            }
            if (!this.cloudExecutor.isAvailable()) break block13;
            $continuation.L$0 = null;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.L$4 = null;
            $continuation.L$5 = null;
            $continuation.label = 3;
            v2 = this.cloudExecutor.run(taskId, scriptUrl, scriptParams, customAttributes, timeoutDuration, (Continuation)$continuation);
            if (v2 == var9_9) {
                return var9_9;
            }
            ** GOTO lbl64
            {
                case 3: {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl64:
                    // 2 sources

                    return v2;
                }
            }
        }
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.label = 4;
        v3 = this.localExecutor.run(taskId, scriptUrl, scriptParams, customAttributes, timeoutDuration, (Continuation)$continuation);
        if (v3 == var9_9) {
            return var9_9;
        }
        ** GOTO lbl80
        {
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl80:
                // 2 sources

                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object result(@NotNull String executionId, @NotNull Continuation<? super Executor.ExecutionResult> $completion) {
        if (StringsKt.startsWith$default((String)executionId, (String)"local-", (boolean)false, (int)2, null)) {
            return this.localExecutor.result(executionId, $completion);
        }
        return this.cloudExecutor.result(executionId, $completion);
    }

    @Nullable
    public Object runNoWait(@NotNull String taskId, @NotNull String scriptUrl, @NotNull Map<String, String> scriptParams, @NotNull Map<String, ? extends Object> customAttributes, @NotNull Continuation<? super Executor.ExecutionResult> $completion) {
        return Executor.DefaultImpls.runNoWait((Executor)this, (String)taskId, (String)scriptUrl, scriptParams, customAttributes, $completion);
    }

    public static final /* synthetic */ Object access$isForceLocalExecutorEnabled(DualExecutor $this, Continuation $completion) {
        return $this.isForceLocalExecutorEnabled((Continuation<? super Boolean>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/dual/DualExecutor$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

