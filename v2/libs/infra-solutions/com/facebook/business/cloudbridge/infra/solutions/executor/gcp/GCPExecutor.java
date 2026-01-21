/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.JavaDurationExtension
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor$ExecutionResult
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor$ExecutionResult$RESULT
 *  com.google.cloudbuild.v1.Build$Status
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.executor.gcp;

import com.facebook.business.cloudbridge.commons.JavaDurationExtension;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.executor.CloudExecutor;
import com.facebook.business.cloudbridge.infra.solutions.executor.Executor;
import com.facebook.business.cloudbridge.infra.solutions.executor.ExecutorHelper;
import com.facebook.business.cloudbridge.infra.solutions.executor.gcp.CloudBuild;
import com.facebook.business.cloudbridge.infra.solutions.executor.gcp.GCPExecutor;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.BuildTrigger;
import com.google.cloudbuild.v1.Build;
import java.time.Duration;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJN\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/gcp/GCPExecutor;", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/CloudExecutor;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "isAvailable", "", "result", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor$ExecutionResult;", "executionId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "taskId", "scriptUrl", "scriptParams", "", "customAttributes", "", "timeoutDuration", "Ljava/time/Duration;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/time/Duration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class GCPExecutor
implements CloudExecutor {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private static final Set<Build.Status> BUILD_RUNNING_STATUS;

    @Inject
    public GCPExecutor(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.clusterMetadata = clusterMetadata;
    }

    @Override
    public boolean isAvailable() {
        String triggerName = BuildTrigger.Companion.clusterNameToTriggerName(this.clusterMetadata.getClusterName());
        return BuildTrigger.Companion.exists(this.clusterMetadata.getProjectID(), this.clusterMetadata.getClusterRegion(), triggerName);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object run(@NotNull String var1_1, @NotNull String var2_2, @NotNull Map<String, String> var3_3, @NotNull Map<String, ? extends Object> var4_4, @NotNull Duration var5_5, @NotNull Continuation<? super Executor.ExecutionResult> $completion) {
        if (!($completion instanceof run.1)) ** GOTO lbl-1000
        var15_7 = $completion;
        if ((var15_7.label & -2147483648) != 0) {
            var15_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ GCPExecutor this$0;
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
        var16_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var7_10 = this;
                $this$run_u24lambda_u240 = var7_10;
                $i$a$-runCatching-GCPExecutor$run$2 = false;
                triggerName = BuildTrigger.Companion.clusterNameToTriggerName($this$run_u24lambda_u240.clusterMetadata.getClusterName());
                buildTrigger = BuildTrigger.Companion.get($this$run_u24lambda_u240.clusterMetadata.getProjectID(), $this$run_u24lambda_u240.clusterMetadata.getClusterRegion(), triggerName);
                buildId = buildTrigger.runBuild(BuiltinSolution.HUB, "script-exec", "v1.0", var2_2, false);
                if (JavaDurationExtension.INSTANCE.isDurationPositive((Duration)timeoutDuration)) ** GOTO lbl24
                v0 = new Executor.ExecutionResult(ExecutorHelper.INSTANCE.buildExecutionId(taskId, buildId), Executor.ExecutionResult.RESULT.IN_PROGRESS, null, 4, null);
                ** GOTO lbl41
lbl24:
                // 1 sources

                cloudBuild = new CloudBuild($this$run_u24lambda_u240.clusterMetadata);
                $continuation.L$0 = taskId;
                $continuation.L$1 = buildId;
                $continuation.label = 1;
                v1 = cloudBuild.waitBuildComplete(buildId, (Duration)timeoutDuration, (Continuation<? super Build.Status>)$continuation);
                ** if (v1 != var16_9) goto lbl31
lbl30:
                // 1 sources

                return var16_9;
lbl31:
                // 1 sources

                ** GOTO lbl40
            }
            case 1: {
                $i$a$-runCatching-GCPExecutor$run$2 = false;
                buildId = (String)$continuation.L$1;
                taskId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl40:
                    // 2 sources

                    v0 = WhenMappings.$EnumSwitchMapping$0[((Build.Status)v1).ordinal()] == 1 ? new Executor.ExecutionResult(ExecutorHelper.INSTANCE.buildExecutionId(taskId, buildId), Executor.ExecutionResult.RESULT.SUCCEEDED, null, 4, null) : new Executor.ExecutionResult(ExecutorHelper.INSTANCE.buildExecutionId(taskId, buildId), Executor.ExecutionResult.RESULT.FAILED, "build " + buildId + " failed or timed out");
lbl41:
                    // 2 sources

                    $this$run_u24lambda_u240 = Result.constructor-impl((Object)v0);
                }
                catch (Throwable $i$a$-runCatching-GCPExecutor$run$2) {
                    $this$run_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-GCPExecutor$run$2));
                }
                var7_10 = $this$run_u24lambda_u240;
                v2 = Result.exceptionOrNull-impl((Object)var7_10);
                if (v2 == null) {
                    v3 = var7_10;
                } else {
                    ex = v2;
                    $i$a$-getOrElse-GCPExecutor$run$3 = false;
                    v4 = ExecutorHelper.INSTANCE.buildExecutionId(taskId, "");
                    v5 = ex.getMessage();
                    if (v5 == null) {
                        v5 = "Unknown Error";
                    }
                    v3 = new Executor.ExecutionResult(v4, Executor.ExecutionResult.RESULT.FAILED, v5);
                }
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object result(@NotNull String executionId, @NotNull Continuation<? super Executor.ExecutionResult> $completion) {
        Object object;
        Object $this$result_u24lambda_u243;
        Object object2 = this;
        try {
            Executor.ExecutionResult executionResult;
            $this$result_u24lambda_u243 = object2;
            boolean bl = false;
            String buildId = ExecutorHelper.INSTANCE.parseBuildId(executionId);
            CharSequence charSequence = buildId;
            if (charSequence == null || charSequence.length() == 0) {
                executionResult = new Executor.ExecutionResult(executionId, Executor.ExecutionResult.RESULT.UNKNOWN, "No buildId in executionId " + executionId);
            } else {
                CloudBuild cloudBuild = new CloudBuild(((GCPExecutor)$this$result_u24lambda_u243).clusterMetadata);
                Build.Status status = cloudBuild.getBuildStatus(buildId);
                if (status != null) {
                    Build.Status status2 = status;
                    boolean bl2 = false;
                    Build.Status status3 = status2;
                    Executor.ExecutionResult.RESULT rESULT = BUILD_RUNNING_STATUS.contains(status3) ? Executor.ExecutionResult.RESULT.IN_PROGRESS : (status3 == Build.Status.SUCCESS ? Executor.ExecutionResult.RESULT.SUCCEEDED : Executor.ExecutionResult.RESULT.FAILED);
                    executionResult = new Executor.ExecutionResult(executionId, rESULT, null, 4, null);
                } else {
                    executionResult = new Executor.ExecutionResult(executionId, Executor.ExecutionResult.RESULT.UNKNOWN, "No matching build");
                }
            }
            $this$result_u24lambda_u243 = Result.constructor-impl((Object)executionResult);
        }
        catch (Throwable bl) {
            $this$result_u24lambda_u243 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$result_u24lambda_u243;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable ex = throwable;
            boolean bl = false;
            object = new Executor.ExecutionResult(executionId, Executor.ExecutionResult.RESULT.UNKNOWN, "Failed to get execution result: " + ex.getMessage());
        }
        return object;
    }

    @Nullable
    public Object runNoWait(@NotNull String taskId, @NotNull String scriptUrl, @NotNull Map<String, String> scriptParams, @NotNull Map<String, ? extends Object> customAttributes, @NotNull Continuation<? super Executor.ExecutionResult> $completion) {
        return CloudExecutor.DefaultImpls.runNoWait(this, taskId, scriptUrl, scriptParams, customAttributes, $completion);
    }

    static {
        Object[] objectArray = new Build.Status[]{Build.Status.PENDING, Build.Status.QUEUED, Build.Status.WORKING};
        BUILD_RUNNING_STATUS = SetsKt.setOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/gcp/GCPExecutor$Companion;", "", "()V", "BUILD_RUNNING_STATUS", "", "Lcom/google/cloudbuild/v1/Build$Status;", "getBUILD_RUNNING_STATUS", "()Ljava/util/Set;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Set<Build.Status> getBUILD_RUNNING_STATUS() {
            return BUILD_RUNNING_STATUS;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[Build.Status.values().length];
            try {
                nArray[Build.Status.SUCCESS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

