/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.jobs.AsyncJob
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobContainer
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobMemory
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobName
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.codebuild.model.EnvironmentVariable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.CodeBuildEnvironmentVariables;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.LongRunningJobUpdateRunner;
import com.facebook.business.cloudbridge.jobs.AsyncJob;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobContainer;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobMemory;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobName;
import io.vertx.core.json.JsonObject;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.codebuild.model.EnvironmentVariable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/LongRunningJobUpdateRunner;", "", "environmentVariables", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/CodeBuildEnvironmentVariables;", "asyncJobTriggerService", "Lcom/facebook/business/cloudbridge/jobs/AsyncJobTriggerService;", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/CodeBuildEnvironmentVariables;Lcom/facebook/business/cloudbridge/jobs/AsyncJobTriggerService;)V", "updateRunnerType", "", "runUpdate", "", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "targetVersion", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nLongRunningJobUpdateRunner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongRunningJobUpdateRunner.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/LongRunningJobUpdateRunner\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1863#2,2:50\n*S KotlinDebug\n*F\n+ 1 LongRunningJobUpdateRunner.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/LongRunningJobUpdateRunner\n*L\n36#1:50,2\n*E\n"})
public final class LongRunningJobUpdateRunner {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CodeBuildEnvironmentVariables environmentVariables;
    @NotNull
    private final AsyncJobTriggerService asyncJobTriggerService;
    @NotNull
    private final String updateRunnerType;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public LongRunningJobUpdateRunner(@NotNull CodeBuildEnvironmentVariables environmentVariables, @NotNull AsyncJobTriggerService asyncJobTriggerService) {
        Intrinsics.checkNotNullParameter((Object)environmentVariables, (String)"environmentVariables");
        Intrinsics.checkNotNullParameter((Object)asyncJobTriggerService, (String)"asyncJobTriggerService");
        this.environmentVariables = environmentVariables;
        this.asyncJobTriggerService = asyncJobTriggerService;
        this.updateRunnerType = "LongRunningJob";
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object runUpdate(@NotNull BuiltinSolution var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof runUpdate.1)) ** GOTO lbl-1000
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
                final /* synthetic */ LongRunningJobUpdateRunner this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.runUpdate(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                LongRunningJobUpdateRunner.logger.info((Function0)runUpdate.2.INSTANCE);
                jobParam = new JsonObject();
                $continuation.L$0 = this;
                $continuation.L$1 = solution;
                $continuation.L$2 = jobParam;
                $continuation.label = 1;
                v0 = this.environmentVariables.getEnvironmentVariables(solution, (String)targetVersion, this.updateRunnerType, (Continuation<? super List<EnvironmentVariable>>)$continuation);
                if (v0 == var13_6) {
                    return var13_6;
                }
                ** GOTO lbl28
            }
            case 1: {
                jobParam = (JsonObject)$continuation.L$2;
                solution = (BuiltinSolution)$continuation.L$1;
                this = (LongRunningJobUpdateRunner)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                $this$forEach$iv = (Iterable)v0;
                $i$f$forEach = false;
                for (T element$iv : $this$forEach$iv) {
                    envVar = (EnvironmentVariable)element$iv;
                    $i$a$-forEach-LongRunningJobUpdateRunner$runUpdate$3 = false;
                    jobParam.put(envVar.name(), (Object)envVar.value());
                }
                var5_8 = JobName.SOLUTION_UPDATE;
                var6_10 = JobContainer.NOOLM_UPDATER;
                var7_11 = jobParam.encode();
                var8_12 = JobMemory.TWO_GB;
                var9_13 = solution.getSolutionName();
                Intrinsics.checkNotNull((Object)var7_11);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.asyncJobTriggerService.triggerAsyncJob(new AsyncJob(var5_8, var6_10, null, var8_12, null, var7_11, var9_13, false, 148, null), (Continuation)$continuation);
                if (v1 == var13_6) {
                    return var13_6;
                }
                ** GOTO lbl53
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl53:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/LongRunningJobUpdateRunner$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

