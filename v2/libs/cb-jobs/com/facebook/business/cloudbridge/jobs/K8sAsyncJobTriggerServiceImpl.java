/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.jobs.AsyncJob
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  io.fabric8.kubernetes.api.model.Container
 *  io.fabric8.kubernetes.api.model.EnvVar
 *  io.fabric8.kubernetes.api.model.EnvVarBuilder
 *  io.fabric8.kubernetes.api.model.HasMetadata
 *  io.fabric8.kubernetes.api.model.Quantity
 *  io.fabric8.kubernetes.api.model.apps.Deployment
 *  io.fabric8.kubernetes.api.model.batch.v1.JobBuilder
 *  io.fabric8.kubernetes.api.model.batch.v1.JobFluent$MetadataNested
 *  io.fabric8.kubernetes.api.model.batch.v1.JobFluent$SpecNested
 *  io.fabric8.kubernetes.api.model.batch.v1.JobSpecFluent$TemplateNested
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  io.fabric8.kubernetes.client.dsl.RollableScalableResource
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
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
package com.facebook.business.cloudbridge.jobs;

import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.jobs.AsyncJob;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import com.facebook.business.cloudbridge.jobs.K8sAsyncJobTriggerServiceImpl;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import io.fabric8.kubernetes.api.model.Container;
import io.fabric8.kubernetes.api.model.EnvVar;
import io.fabric8.kubernetes.api.model.EnvVarBuilder;
import io.fabric8.kubernetes.api.model.HasMetadata;
import io.fabric8.kubernetes.api.model.Quantity;
import io.fabric8.kubernetes.api.model.apps.Deployment;
import io.fabric8.kubernetes.api.model.batch.v1.JobBuilder;
import io.fabric8.kubernetes.api.model.batch.v1.JobFluent;
import io.fabric8.kubernetes.api.model.batch.v1.JobSpecFluent;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.dsl.RollableScalableResource;
import java.time.Clock;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B)\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@\u00a2\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/jobs/K8sAsyncJobTriggerServiceImpl;", "Lcom/facebook/business/cloudbridge/jobs/AsyncJobTriggerService;", "kubernetesClient", "Lio/fabric8/kubernetes/client/KubernetesClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "telemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "(Lio/fabric8/kubernetes/client/KubernetesClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;)V", "logger", "Lmu/KLogger;", "buildEnvVar", "Lio/fabric8/kubernetes/api/model/EnvVar;", "envVarName", "", "envVarValue", "triggerAsyncJob", "", "job", "Lcom/facebook/business/cloudbridge/jobs/AsyncJob;", "(Lcom/facebook/business/cloudbridge/jobs/AsyncJob;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-jobs.jar-java17"})
public final class K8sAsyncJobTriggerServiceImpl
implements AsyncJobTriggerService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final KubernetesClient kubernetesClient;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final InfraTelemetryPublisher telemetryPublisher;
    @NotNull
    private final KLogger logger;
    @NotNull
    public static final String JOB_API_VERSION = "batch/v1";
    @NotNull
    public static final String JOB_RESTART_POLICY_NEVER = "Never";
    @NotNull
    public static final String CPU_RESOURCE_KEY = "cpu";
    @NotNull
    public static final String MEMORY_RESOURCE_KEY = "memory";

    @Inject
    public K8sAsyncJobTriggerServiceImpl(@Named(value="Infra Core KubeClient") @NotNull KubernetesClient kubernetesClient, @NotNull ClusterMetadata clusterMetadata, @NotNull CloudbridgeFlags flags, @NotNull InfraTelemetryPublisher telemetryPublisher) {
        Intrinsics.checkNotNullParameter((Object)kubernetesClient, (String)"kubernetesClient");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        this.kubernetesClient = kubernetesClient;
        this.clusterMetadata = clusterMetadata;
        this.flags = flags;
        this.telemetryPublisher = telemetryPublisher;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object triggerAsyncJob(@NotNull AsyncJob var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof triggerAsyncJob.1)) ** GOTO lbl-1000
        var17_3 = $completion;
        if ((var17_3.label & -2147483648) != 0) {
            var17_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ K8sAsyncJobTriggerServiceImpl this$0;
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
        var18_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $i$a$-runCatching-K8sAsyncJobTriggerServiceImpl$triggerAsyncJob$2 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = job;
                $continuation.label = 1;
                v0 = this.flags.get("log_level", (Continuation)$continuation);
                ** if (v0 != var18_5) goto lbl22
lbl21:
                // 1 sources

                return var18_5;
lbl22:
                // 1 sources

                ** GOTO lbl31
            }
            case 1: {
                $i$a$-runCatching-K8sAsyncJobTriggerServiceImpl$triggerAsyncJob$2 = false;
                job = (AsyncJob)$continuation.L$1;
                this = (K8sAsyncJobTriggerServiceImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl31:
                    // 2 sources

                    if ((v1 = ((CloudbridgeFlagSet)v0).getString("ROOT")) == null) {
                        v1 = "INFO";
                    }
                    logLevelConfig = v1;
                    timestamp = System.currentTimeMillis();
                    uniqueId = String.valueOf(timestamp);
                    jobName = StringsKt.take((String)(((CharSequence)job.getIdentifier()).length() == 0 != false ? job.getJobName().getValue() + "-" + uniqueId : job.getJobName().getValue() + "-" + job.getIdentifier() + "-" + uniqueId), (int)63);
                    v2 = ((RollableScalableResource)this.kubernetesClient.apps().deployments().withName(job.getContainer().getDeploymentName())).get();
                    Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                    deployment = (Deployment)v2;
                    podSpec = deployment.getSpec().getTemplate().getSpec();
                    if (!job.getUseContainerResourceConfig()) {
                        container = (Container)podSpec.getContainers().get(0);
                        var13_18 = new Pair[]{TuplesKt.to((Object)"cpu", (Object)new Quantity(job.getCpu().getKubernetesValue(), "")), TuplesKt.to((Object)"memory", (Object)new Quantity(String.valueOf(job.getMemory().getValue()), "Mi"))};
                        customResourceLimits /* !! */  = MapsKt.mapOf((Pair[])var13_18);
                        container.getResources().setLimits((Map)customResourceLimits /* !! */ );
                        container.getResources().setRequests((Map)customResourceLimits /* !! */ );
                    }
                    if (Intrinsics.areEqual((Object)job.getContainer().getValue(), (Object)"swakops")) {
                        v3 = podSpec.getContainers();
                        Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getContainers(...)");
                        v4 = (Container)CollectionsKt.firstOrNull((List)v3);
                        if (v4 != null) {
                            $this$triggerAsyncJob_u24lambda_u241_u24lambda_u240 = customResourceLimits /* !! */  = v4;
                            $i$a$-apply-K8sAsyncJobTriggerServiceImpl$triggerAsyncJob$2$1 = false;
                            v5 = $this$triggerAsyncJob_u24lambda_u241_u24lambda_u240.getImage();
                            Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"getImage(...)");
                            $this$triggerAsyncJob_u24lambda_u241_u24lambda_u240.setImage(StringsKt.replace$default((String)v5, (String)"hub-container", (String)"swak-ops", (boolean)false, (int)4, null));
                        }
                    }
                    ((Container)podSpec.getContainers().get(0)).setCommand(job.getContainer().getEntryPoint());
                    podSpec.setRestartPolicy("Never");
                    v6 = ((Container)podSpec.getContainers().get(0)).getEnv();
                    Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"getEnv(...)");
                    envVars = CollectionsKt.toMutableList((Collection)v6);
                    envVars.add(this.buildEnvVar("JOB_NAME", job.getJobName().getValue()));
                    envVars.add(this.buildEnvVar("JOB_LOG_LEVEL", logLevelConfig));
                    envVars.add(this.buildEnvVar("JOB_DURATION_MAX_MINUTES", String.valueOf(job.getMaxDurationMinutes().toMinutes())));
                    envVars.add(this.buildEnvVar("JOB_PARAMS_JSON_STRING", job.getJobParamsJsonString()));
                    ((Container)podSpec.getContainers().get(0)).setEnv(envVars);
                    ((Container)podSpec.getContainers().get(0)).setLivenessProbe(null);
                    ((Container)podSpec.getContainers().get(0)).setReadinessProbe(null);
                    podSpec.setAffinity(null);
                    kubernetesJob = ((JobBuilder)((JobFluent.SpecNested)((JobFluent.SpecNested)((JobFluent.SpecNested)((JobSpecFluent.TemplateNested)((JobBuilder)((JobFluent.MetadataNested)((JobBuilder)new JobBuilder().withApiVersion("batch/v1")).withNewMetadata().withName(jobName)).endMetadata()).withNewSpec().withNewTemplate().withSpec(podSpec)).endTemplate()).withBackoffLimit(Boxing.boxInt((int)0))).withTtlSecondsAfterFinished(Boxing.boxInt((int)120))).endSpec()).build();
                    this.kubernetesClient.resource((HasMetadata)kubernetesJob).create();
                    this.logger.info((Function0)new Function0<Object>(job){
                        final /* synthetic */ AsyncJob $job;
                        {
                            this.$job = $job;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Successfully triggered job " + this.$job.getJobName().getValue();
                        }
                    });
                    var3_7 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var4_21) {
                    var3_7 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var4_21));
                }
                v7 = Result.exceptionOrNull-impl((Object)var3_7);
                if (v7 == null) break;
                ex = var4_22 = v7;
                $i$a$-onFailure-K8sAsyncJobTriggerServiceImpl$triggerAsyncJob$3 = false;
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
                v8 = this.telemetryPublisher.log(new InfraEvent(sessionId, "JobTrigger: " + job.getJobName().getValue(), "failed", "Error message: " + ex.getMessage()), (Continuation)$continuation);
                if (v8 == var18_5) {
                    return var18_5;
                }
                break;
            }
            case 2: {
                $i$a$-onFailure-K8sAsyncJobTriggerServiceImpl$triggerAsyncJob$3 = false;
                var3_8 = $continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
                break;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final EnvVar buildEnvVar(String envVarName, String envVarValue) {
        EnvVar envVar = ((EnvVarBuilder)((EnvVarBuilder)new EnvVarBuilder().withName(envVarName)).withValue(envVarValue)).build();
        Intrinsics.checkNotNullExpressionValue((Object)envVar, (String)"build(...)");
        return envVar;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/jobs/K8sAsyncJobTriggerServiceImpl$Companion;", "", "()V", "CPU_RESOURCE_KEY", "", "JOB_API_VERSION", "JOB_RESTART_POLICY_NEVER", "MEMORY_RESOURCE_KEY", "signals.cloudbridge.v2.libs.cb-jobs.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

