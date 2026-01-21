/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.JobMetadata
 *  com.facebook.business.cloudbridge.jobs.AsyncJob
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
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
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.ecs.EcsClient
 *  software.amazon.awssdk.services.ecs.model.AssignPublicIp
 *  software.amazon.awssdk.services.ecs.model.AwsVpcConfiguration
 *  software.amazon.awssdk.services.ecs.model.ContainerDefinition
 *  software.amazon.awssdk.services.ecs.model.ContainerOverride
 *  software.amazon.awssdk.services.ecs.model.DescribeTaskDefinitionRequest
 *  software.amazon.awssdk.services.ecs.model.KeyValuePair
 *  software.amazon.awssdk.services.ecs.model.LaunchType
 *  software.amazon.awssdk.services.ecs.model.NetworkConfiguration
 *  software.amazon.awssdk.services.ecs.model.RunTaskRequest
 *  software.amazon.awssdk.services.ecs.model.Tag
 *  software.amazon.awssdk.services.ecs.model.TaskOverride
 */
package com.facebook.business.cloudbridge.jobs;

import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.JobMetadata;
import com.facebook.business.cloudbridge.jobs.AsyncJob;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import com.facebook.business.cloudbridge.jobs.EcsAsyncJobTriggerServiceImpl;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import java.time.Clock;
import java.util.Collection;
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
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.ecs.EcsClient;
import software.amazon.awssdk.services.ecs.model.AssignPublicIp;
import software.amazon.awssdk.services.ecs.model.AwsVpcConfiguration;
import software.amazon.awssdk.services.ecs.model.ContainerDefinition;
import software.amazon.awssdk.services.ecs.model.ContainerOverride;
import software.amazon.awssdk.services.ecs.model.DescribeTaskDefinitionRequest;
import software.amazon.awssdk.services.ecs.model.KeyValuePair;
import software.amazon.awssdk.services.ecs.model.LaunchType;
import software.amazon.awssdk.services.ecs.model.NetworkConfiguration;
import software.amazon.awssdk.services.ecs.model.RunTaskRequest;
import software.amazon.awssdk.services.ecs.model.Tag;
import software.amazon.awssdk.services.ecs.model.TaskOverride;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/jobs/EcsAsyncJobTriggerServiceImpl;", "Lcom/facebook/business/cloudbridge/jobs/AsyncJobTriggerService;", "ecsClient", "Lsoftware/amazon/awssdk/services/ecs/EcsClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "jobMetadata", "Lcom/facebook/business/cloudbridge/infra/core/JobMetadata;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "telemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "(Lsoftware/amazon/awssdk/services/ecs/EcsClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/infra/core/JobMetadata;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;)V", "logger", "Lmu/KLogger;", "triggerAsyncJob", "", "job", "Lcom/facebook/business/cloudbridge/jobs/AsyncJob;", "(Lcom/facebook/business/cloudbridge/jobs/AsyncJob;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-jobs.jar-java17"})
public final class EcsAsyncJobTriggerServiceImpl
implements AsyncJobTriggerService {
    @NotNull
    private final EcsClient ecsClient;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final JobMetadata jobMetadata;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final InfraTelemetryPublisher telemetryPublisher;
    @NotNull
    private final KLogger logger;

    @Inject
    public EcsAsyncJobTriggerServiceImpl(@NotNull EcsClient ecsClient, @NotNull ClusterMetadata clusterMetadata, @NotNull JobMetadata jobMetadata, @NotNull CloudbridgeFlags flags, @NotNull InfraTelemetryPublisher telemetryPublisher) {
        Intrinsics.checkNotNullParameter((Object)ecsClient, (String)"ecsClient");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)jobMetadata, (String)"jobMetadata");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        this.ecsClient = ecsClient;
        this.clusterMetadata = clusterMetadata;
        this.jobMetadata = jobMetadata;
        this.flags = flags;
        this.telemetryPublisher = telemetryPublisher;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object triggerAsyncJob(@NotNull AsyncJob var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof triggerAsyncJob.1)) ** GOTO lbl-1000
        var11_3 = $completion;
        if ((var11_3.label & -2147483648) != 0) {
            var11_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ EcsAsyncJobTriggerServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.triggerAsyncJob(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $i$a$-runCatching-EcsAsyncJobTriggerServiceImpl$triggerAsyncJob$2 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = job;
                $continuation.label = 1;
                v0 = this.flags.get("log_level", (Continuation)$continuation);
                ** if (v0 != var12_5) goto lbl22
lbl21:
                // 1 sources

                return var12_5;
lbl22:
                // 1 sources

                ** GOTO lbl31
            }
            case 1: {
                $i$a$-runCatching-EcsAsyncJobTriggerServiceImpl$triggerAsyncJob$2 = false;
                job = (AsyncJob)$continuation.L$1;
                this = (EcsAsyncJobTriggerServiceImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl31:
                    // 2 sources

                    if ((v1 = ((CloudbridgeFlagSet)v0).getString("ROOT")) == null) {
                        v1 = "INFO";
                    }
                    logLevelConfig = v1;
                    taskDefinitionName = job.getContainer().getValue() + "_" + this.clusterMetadata.getInstanceId();
                    taskDefinitionResponse = this.ecsClient.describeTaskDefinition((DescribeTaskDefinitionRequest)DescribeTaskDefinitionRequest.builder().taskDefinition(taskDefinitionName).build());
                    var7_15 = ((ContainerDefinition)taskDefinitionResponse.taskDefinition().containerDefinitions().get(0)).environment();
                    Intrinsics.checkNotNullExpressionValue((Object)var7_15, (String)"environment(...)");
                    environment = CollectionsKt.toMutableList((Collection)var7_15);
                    environment.add(KeyValuePair.builder().name("JOB_NAME").value(job.getJobName().getValue()).build());
                    environment.add(KeyValuePair.builder().name("JOB_LOG_LEVEL").value(logLevelConfig).build());
                    environment.add(KeyValuePair.builder().name("JOB_DURATION_MAX_MINUTES").value(String.valueOf(job.getMaxDurationMinutes().toMinutes())).build());
                    environment.add(KeyValuePair.builder().name("JOB_PARAMS_JSON_STRING").value(job.getJobParamsJsonString()).build());
                    var9_17 = new String[]{this.jobMetadata.getSubnetId()};
                    v2 = AwsVpcConfiguration.builder().subnets(var9_17);
                    var9_17 = new String[]{this.jobMetadata.getSecurityGroupId()};
                    v3 = RunTaskRequest.builder().taskDefinition(taskDefinitionName).cluster(this.jobMetadata.getEcsClusterArn()).launchType(LaunchType.FARGATE).networkConfiguration((NetworkConfiguration)NetworkConfiguration.builder().awsvpcConfiguration((AwsVpcConfiguration)v2.securityGroups(var9_17).assignPublicIp(AssignPublicIp.ENABLED).build()).build());
                    var9_17 = new ContainerOverride[]{ContainerOverride.builder().name(taskDefinitionName).cpu(Boxing.boxInt((int)job.getCpu().getAppRunnerValue())).memory(Boxing.boxInt((int)job.getMemory().getValue())).environment((Collection)environment).build()};
                    v4 = v3.overrides((TaskOverride)TaskOverride.builder().containerOverrides((ContainerOverride[])var9_17).cpu(String.valueOf(job.getCpu().getAppRunnerValue())).memory(String.valueOf(job.getMemory().getValue())).build()).enableECSManagedTags(Boxing.boxBoolean((boolean)true));
                    var9_17 = new Tag[]{Tag.builder().key("InstanceId").value(this.clusterMetadata.getInstanceId()).build()};
                    runTaskRequest = (RunTaskRequest)v4.tags((Tag[])var9_17).count(Boxing.boxInt((int)1)).build();
                    var3_7 = Result.constructor-impl((Object)this.ecsClient.runTask(runTaskRequest));
                }
                catch (Throwable var4_11) {
                    var3_7 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var4_11));
                }
                v5 = Result.exceptionOrNull-impl((Object)var3_7);
                if (v5 == null) break;
                ex = var4_10 = v5;
                $i$a$-onFailure-EcsAsyncJobTriggerServiceImpl$triggerAsyncJob$3 = false;
                this.logger.error(ex, (Function0)new Function0<Object>(job){
                    final /* synthetic */ AsyncJob $job;
                    {
                        this.$job = $job;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Failed to trigger job " + this.$job.getJobName().getValue();
                    }
                });
                sessionId = String.valueOf(Clock.systemUTC().millis());
                $continuation.L$0 = var3_7;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v6 = this.telemetryPublisher.log(new InfraEvent(sessionId, "JobTrigger: " + job.getJobName().getValue(), "failed", "Error message: " + ex.getMessage()), (Continuation)$continuation);
                if (v6 == var12_5) {
                    return var12_5;
                }
                break;
            }
            case 2: {
                $i$a$-onFailure-EcsAsyncJobTriggerServiceImpl$triggerAsyncJob$3 = false;
                var3_8 = $continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
                break;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

