/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.future.FutureKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.apprunner.AppRunnerAsyncClient
 *  software.amazon.awssdk.services.apprunner.model.AutoScalingConfigurationSummary
 *  software.amazon.awssdk.services.apprunner.model.CreateAutoScalingConfigurationRequest
 *  software.amazon.awssdk.services.apprunner.model.CreateAutoScalingConfigurationResponse
 *  software.amazon.awssdk.services.apprunner.model.DeleteAutoScalingConfigurationRequest
 *  software.amazon.awssdk.services.apprunner.model.DescribeAutoScalingConfigurationRequest
 *  software.amazon.awssdk.services.apprunner.model.DescribeAutoScalingConfigurationResponse
 *  software.amazon.awssdk.services.apprunner.model.DescribeServiceRequest
 *  software.amazon.awssdk.services.apprunner.model.DescribeServiceResponse
 *  software.amazon.awssdk.services.apprunner.model.InstanceConfiguration
 *  software.amazon.awssdk.services.apprunner.model.ListAutoScalingConfigurationsRequest
 *  software.amazon.awssdk.services.apprunner.model.ListAutoScalingConfigurationsResponse
 *  software.amazon.awssdk.services.apprunner.model.ServiceStatus
 *  software.amazon.awssdk.services.apprunner.model.UpdateServiceRequest
 *  software.amazon.awssdk.services.lambda.LambdaAsyncClient
 *  software.amazon.awssdk.services.lambda.model.UpdateFunctionConfigurationRequest
 */
package com.facebook.business.cloudbridge.autoscale.impl.lcs;

import com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.AppRunnerClusterAutoscaleService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import java.time.Clock;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.future.FutureKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.apprunner.AppRunnerAsyncClient;
import software.amazon.awssdk.services.apprunner.model.AutoScalingConfigurationSummary;
import software.amazon.awssdk.services.apprunner.model.CreateAutoScalingConfigurationRequest;
import software.amazon.awssdk.services.apprunner.model.CreateAutoScalingConfigurationResponse;
import software.amazon.awssdk.services.apprunner.model.DeleteAutoScalingConfigurationRequest;
import software.amazon.awssdk.services.apprunner.model.DescribeAutoScalingConfigurationRequest;
import software.amazon.awssdk.services.apprunner.model.DescribeAutoScalingConfigurationResponse;
import software.amazon.awssdk.services.apprunner.model.DescribeServiceRequest;
import software.amazon.awssdk.services.apprunner.model.DescribeServiceResponse;
import software.amazon.awssdk.services.apprunner.model.InstanceConfiguration;
import software.amazon.awssdk.services.apprunner.model.ListAutoScalingConfigurationsRequest;
import software.amazon.awssdk.services.apprunner.model.ListAutoScalingConfigurationsResponse;
import software.amazon.awssdk.services.apprunner.model.ServiceStatus;
import software.amazon.awssdk.services.apprunner.model.UpdateServiceRequest;
import software.amazon.awssdk.services.lambda.LambdaAsyncClient;
import software.amazon.awssdk.services.lambda.model.UpdateFunctionConfigurationRequest;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u000e\u0018\u0000 52\u00020\u0001:\u00015B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ*\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u0010\u001dJ.\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001cH\u0096@\u00a2\u0006\u0002\u0010%JB\u0010&\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001c2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0(H\u0096@\u00a2\u0006\u0002\u0010)J\u001e\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010,JH\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u001c2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010#\u001a\u0004\u0018\u00010\u001c2\b\u0010$\u001a\u0004\u0018\u00010\u001c2\b\u0010/\u001a\u0004\u0018\u00010\u0012H\u0096@\u00a2\u0006\u0002\u00100J&\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001cH\u0096@\u00a2\u0006\u0002\u00103J\u0016\u00104\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00066"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/AppRunnerClusterAutoscaleService;", "Lcom/facebook/business/cloudbridge/autoscale/ClusterAutoscaleService;", "appRunnerAsyncClient", "Lsoftware/amazon/awssdk/services/apprunner/AppRunnerAsyncClient;", "lambdaAsyncClient", "Lsoftware/amazon/awssdk/services/lambda/LambdaAsyncClient;", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lsoftware/amazon/awssdk/services/apprunner/AppRunnerAsyncClient;Lsoftware/amazon/awssdk/services/lambda/LambdaAsyncClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "checkCurrentAutoScalingConfiguration", "", "configuration", "Lsoftware/amazon/awssdk/services/apprunner/model/AutoScalingConfigurationSummary;", "autoscaleMaxInstances", "", "autoscaleMinInstances", "(Lsoftware/amazon/awssdk/services/apprunner/model/AutoScalingConfigurationSummary;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanupPreviousAutoScalingConfigurationRevision", "", "(Lsoftware/amazon/awssdk/services/apprunner/model/AutoScalingConfigurationSummary;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enableVPAForGMP", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAutoScalingConfiguration", "serviceArn", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getServiceArn", "serviceName", "updateDeploymentResourceLimit", "deploymentName", "containerName", "cpuLimit", "memoryLimit", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeploymentResourceLimitandAntiAffinity", "label", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMetricIngesterLambdaMemory", "lambdaArn", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateReplicas", "resourceName", "concurrencyLimit", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStsCPULimit", "statefulSetName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForServiceIsReady", "Companion", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAppRunnerClusterAutoscaleService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppRunnerClusterAutoscaleService.kt\ncom/facebook/business/cloudbridge/autoscale/impl/lcs/AppRunnerClusterAutoscaleService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,243:1\n1863#2,2:244\n*S KotlinDebug\n*F\n+ 1 AppRunnerClusterAutoscaleService.kt\ncom/facebook/business/cloudbridge/autoscale/impl/lcs/AppRunnerClusterAutoscaleService\n*L\n98#1:244,2\n*E\n"})
public final class AppRunnerClusterAutoscaleService
implements ClusterAutoscaleService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AppRunnerAsyncClient appRunnerAsyncClient;
    @NotNull
    private final LambdaAsyncClient lambdaAsyncClient;
    @NotNull
    private final ClusterDataService clusterDataService;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    public static final int CONCURRENCY = 75;

    @Inject
    public AppRunnerClusterAutoscaleService(@NotNull AppRunnerAsyncClient appRunnerAsyncClient, @NotNull LambdaAsyncClient lambdaAsyncClient, @NotNull ClusterDataService clusterDataService, @NotNull InfraTelemetryPublisher telemetryLogger, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)appRunnerAsyncClient, (String)"appRunnerAsyncClient");
        Intrinsics.checkNotNullParameter((Object)lambdaAsyncClient, (String)"lambdaAsyncClient");
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.appRunnerAsyncClient = appRunnerAsyncClient;
        this.lambdaAsyncClient = lambdaAsyncClient;
        this.clusterDataService = clusterDataService;
        this.telemetryLogger = telemetryLogger;
        this.scopes = scopes;
    }

    private final Object getServiceArn(String serviceName, Continuation<? super String> $completion) {
        String string = serviceName;
        if (Intrinsics.areEqual((Object)string, (Object)"capig")) {
            return this.clusterDataService.getDataValue("APPRUNNER_CONFIG", "HUB_SERVICE_ARN", $completion);
        }
        if (Intrinsics.areEqual((Object)string, (Object)"hub")) {
            return this.clusterDataService.getDataValue("APPRUNNER_CONFIG", "CAPIG_SERVICE_ARN", $completion);
        }
        logger.error((Function0)getServiceArn.2.INSTANCE);
        return "";
    }

    /*
     * Unable to fully structure code
     */
    private final Object getAutoScalingConfiguration(String var1_1, Continuation<? super AutoScalingConfigurationSummary> $completion) {
        if (!($completion instanceof getAutoScalingConfiguration.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerClusterAutoscaleService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppRunnerClusterAutoscaleService.access$getAutoScalingConfiguration(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                request = (DescribeServiceRequest)DescribeServiceRequest.builder().serviceArn((String)serviceArn).build();
                var5_7 = this.appRunnerAsyncClient.describeService(request);
                Intrinsics.checkNotNullExpressionValue((Object)var5_7, (String)"describeService(...)");
                $continuation.label = 1;
                v0 = FutureKt.await((CompletionStage)var5_7, (Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl23
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                service = (DescribeServiceResponse)v0;
                configuration = service.service().autoScalingConfigurationSummary();
                Intrinsics.checkNotNull((Object)configuration);
                return configuration;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object waitForServiceIsReady(String var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof waitForServiceIsReady.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerClusterAutoscaleService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppRunnerClusterAutoscaleService.access$waitForServiceIsReady(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                request = (DescribeServiceRequest)DescribeServiceRequest.builder().serviceArn((String)serviceArn).build();
                v0 = this.appRunnerAsyncClient.describeService(request);
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"describeService(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = request;
                $continuation.label = 1;
                v1 = FutureKt.await((CompletionStage)v0, (Continuation)$continuation);
                if (v1 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                request = (DescribeServiceRequest)$continuation.L$1;
                this = (AppRunnerClusterAutoscaleService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl27:
                // 2 sources

                service = (DescribeServiceResponse)v1;
                status = service.service().status();
                times = 0;
lbl30:
                // 2 sources

                while (status == ServiceStatus.OPERATION_IN_PROGRESS) {
                    if (++times > 30) {
                        return Boxing.boxBoolean((boolean)false);
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = request;
                    $continuation.I$0 = times;
                    $continuation.label = 2;
                    v2 = DelayKt.delay((long)10000L, (Continuation)$continuation);
                    if (v2 == var9_5) {
                        return var9_5;
                    }
                    ** GOTO lbl48
                }
                break;
            }
            case 2: {
                times = $continuation.I$0;
                request = (DescribeServiceRequest)$continuation.L$1;
                this = (AppRunnerClusterAutoscaleService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl48:
                // 2 sources

                v3 = this.appRunnerAsyncClient.describeService(request);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"describeService(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = request;
                $continuation.I$0 = times;
                $continuation.label = 3;
                v4 = FutureKt.await((CompletionStage)v3, (Continuation)$continuation);
                if (v4 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl64
            }
            case 3: {
                times = $continuation.I$0;
                request = (DescribeServiceRequest)$continuation.L$1;
                this = (AppRunnerClusterAutoscaleService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl64:
                // 2 sources

                status = ((DescribeServiceResponse)v4).service().status();
                ** GOTO lbl30
            }
        }
        return Boxing.boxBoolean((boolean)(status == ServiceStatus.RUNNING));
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object cleanupPreviousAutoScalingConfigurationRevision(AutoScalingConfigurationSummary var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof cleanupPreviousAutoScalingConfigurationRevision.1)) ** GOTO lbl-1000
        var15_3 = $completion;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerClusterAutoscaleService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppRunnerClusterAutoscaleService.access$cleanupPreviousAutoScalingConfigurationRevision(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                request = (ListAutoScalingConfigurationsRequest)ListAutoScalingConfigurationsRequest.builder().autoScalingConfigurationName(configuration.autoScalingConfigurationName()).build();
                var5_7 = this.appRunnerAsyncClient.listAutoScalingConfigurations(request);
                Intrinsics.checkNotNullExpressionValue((Object)var5_7, (String)"listAutoScalingConfigurations(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = configuration;
                $continuation.label = 1;
                v0 = FutureKt.await((CompletionStage)((CompletionStage)var5_7), (Continuation)$continuation);
                if (v0 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                configuration = (AutoScalingConfigurationSummary)$continuation.L$1;
                this = (AppRunnerClusterAutoscaleService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                result = (ListAutoScalingConfigurationsResponse)v0;
                var5_7 = result.autoScalingConfigurationSummaryList();
                Intrinsics.checkNotNullExpressionValue((Object)var5_7, (String)"autoScalingConfigurationSummaryList(...)");
                $this$forEach$iv = (Iterable)var5_7;
                $i$f$forEach = false;
                var7_10 = $this$forEach$iv.iterator();
lbl33:
                // 5 sources

                while (var7_10.hasNext()) {
                    element$iv = var7_10.next();
                    it = (AutoScalingConfigurationSummary)element$iv;
                    $i$a$-forEach-AppRunnerClusterAutoscaleService$cleanupPreviousAutoScalingConfigurationRevision$2 = false;
                    arn = it.autoScalingConfigurationArn();
                    if (Intrinsics.areEqual((Object)it.autoScalingConfigurationArn(), (Object)configuration.autoScalingConfigurationArn())) continue;
                    v1 = it.autoScalingConfigurationRevision();
                    var12_15 = 1;
                    if (v1 != null && v1 == var12_15) continue;
                    deleteRequest = (DeleteAutoScalingConfigurationRequest)DeleteAutoScalingConfigurationRequest.builder().autoScalingConfigurationArn(arn).build();
                    var13_17 = this.appRunnerAsyncClient.deleteAutoScalingConfiguration(deleteRequest);
                    Intrinsics.checkNotNullExpressionValue((Object)var13_17, (String)"deleteAutoScalingConfiguration(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = configuration;
                    $continuation.L$2 = var7_10;
                    $continuation.label = 2;
                    v2 = FutureKt.await((CompletionStage)var13_17, (Continuation)$continuation);
                    if (v2 != var16_5) continue;
                    return var16_5;
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-AppRunnerClusterAutoscaleService$cleanupPreviousAutoScalingConfigurationRevision$2 = false;
                var7_10 = (Iterator<T>)$continuation.L$2;
                configuration = (AutoScalingConfigurationSummary)$continuation.L$1;
                this = (AppRunnerClusterAutoscaleService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
                ** GOTO lbl33
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object checkCurrentAutoScalingConfiguration(AutoScalingConfigurationSummary var1_1, Integer var2_2, Integer var3_3, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof checkCurrentAutoScalingConfiguration.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerClusterAutoscaleService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppRunnerClusterAutoscaleService.access$checkCurrentAutoScalingConfiguration(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                request = (DescribeAutoScalingConfigurationRequest)DescribeAutoScalingConfigurationRequest.builder().autoScalingConfigurationArn(configuration.autoScalingConfigurationArn()).build();
                var7_9 = this.appRunnerAsyncClient.describeAutoScalingConfiguration(request);
                Intrinsics.checkNotNullExpressionValue((Object)var7_9, (String)"describeAutoScalingConfiguration(...)");
                $continuation.L$0 = autoscaleMaxInstances;
                $continuation.L$1 = autoscaleMinInstances;
                $continuation.label = 1;
                v0 = FutureKt.await((CompletionStage)var7_9, (Continuation)$continuation);
                if (v0 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl27
            }
            case 1: {
                autoscaleMinInstances = (Integer)$continuation.L$1;
                autoscaleMaxInstances = (Integer)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                return Boxing.boxBoolean((boolean)(Intrinsics.areEqual((Object)autoscaleMaxInstances, (Object)(result = (DescribeAutoScalingConfigurationResponse)v0).autoScalingConfiguration().maxSize()) != false && Intrinsics.areEqual((Object)autoscaleMinInstances, (Object)result.autoScalingConfiguration().minSize()) != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object updateReplicas(@NotNull String resourceName, @Nullable Integer autoscaleMaxInstances, @Nullable Integer autoscaleMinInstances, @Nullable String cpuLimit, @Nullable String memoryLimit, @Nullable Integer concurrencyLimit, @NotNull Continuation<? super Unit> $completion) {
        String string = this.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
        BuildersKt.launch$default((CoroutineScope)this.scopes.newScope(string), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, resourceName, autoscaleMaxInstances, autoscaleMinInstances, concurrencyLimit, cpuLimit, memoryLimit, null){
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ AppRunnerClusterAutoscaleService this$0;
            final /* synthetic */ String $resourceName;
            final /* synthetic */ Integer $autoscaleMaxInstances;
            final /* synthetic */ Integer $autoscaleMinInstances;
            final /* synthetic */ Integer $concurrencyLimit;
            final /* synthetic */ String $cpuLimit;
            final /* synthetic */ String $memoryLimit;
            {
                this.this$0 = $receiver;
                this.$resourceName = $resourceName;
                this.$autoscaleMaxInstances = $autoscaleMaxInstances;
                this.$autoscaleMinInstances = $autoscaleMinInstances;
                this.$concurrencyLimit = $concurrencyLimit;
                this.$cpuLimit = $cpuLimit;
                this.$memoryLimit = $memoryLimit;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var13_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = AppRunnerClusterAutoscaleService.access$getServiceArn(this.this$0, this.$resourceName, (Continuation)this);
                        if (v0 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        serviceArn = (String)v0;
                        this.L$0 = serviceArn;
                        this.label = 2;
                        v1 = AppRunnerClusterAutoscaleService.access$getAutoScalingConfiguration(this.this$0, serviceArn, (Continuation)this);
                        if (v1 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl24
                    }
                    case 2: {
                        serviceArn = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl24:
                        // 2 sources

                        autoscalingConfiguration = (AutoScalingConfigurationSummary)v1;
                        this.L$0 = serviceArn;
                        this.L$1 = autoscalingConfiguration;
                        this.label = 3;
                        v2 = AppRunnerClusterAutoscaleService.access$checkCurrentAutoScalingConfiguration(this.this$0, autoscalingConfiguration, this.$autoscaleMaxInstances, this.$autoscaleMinInstances, (Continuation)this);
                        if (v2 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl37
                    }
                    case 3: {
                        autoscalingConfiguration = (AutoScalingConfigurationSummary)this.L$1;
                        serviceArn = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl37:
                        // 2 sources

                        if (((Boolean)v2).booleanValue()) ** GOTO lbl118
                        this.L$0 = serviceArn;
                        this.L$1 = autoscalingConfiguration;
                        this.label = 4;
                        v3 = AppRunnerClusterAutoscaleService.access$cleanupPreviousAutoScalingConfigurationRevision(this.this$0, autoscalingConfiguration, (Continuation)this);
                        if (v3 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl50
                    }
                    case 4: {
                        autoscalingConfiguration = (AutoScalingConfigurationSummary)this.L$1;
                        serviceArn = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl50:
                        // 2 sources

                        v4 = this.$concurrencyLimit;
                        concurrency = v4 != null ? v4 : 75;
                        createRevisionRequest = (CreateAutoScalingConfigurationRequest)CreateAutoScalingConfigurationRequest.builder().autoScalingConfigurationName(autoscalingConfiguration.autoScalingConfigurationName()).maxConcurrency(Boxing.boxInt((int)concurrency)).maxSize(this.$autoscaleMaxInstances).minSize(this.$autoscaleMinInstances).build();
                        var7_7 = AppRunnerClusterAutoscaleService.access$getAppRunnerAsyncClient$p(this.this$0).createAutoScalingConfiguration(createRevisionRequest);
                        Intrinsics.checkNotNullExpressionValue((Object)var7_7, (String)"createAutoScalingConfiguration(...)");
                        this.L$0 = serviceArn;
                        this.L$1 = null;
                        this.label = 5;
                        v5 = FutureKt.await((CompletionStage)var7_7, (Continuation)((Continuation)this));
                        if (v5 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl66
                    }
                    case 5: {
                        serviceArn = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl66:
                        // 2 sources

                        result = (CreateAutoScalingConfigurationResponse)v5;
                        v6 = this.$cpuLimit;
                        if (v6 == null) {
                            v6 = cpu = "0.25 vCPU";
                        }
                        if ((v7 = this.$memoryLimit) == null) {
                            v7 = "1 GB";
                        }
                        memory = v7;
                        instanceConfiguration = (InstanceConfiguration)InstanceConfiguration.builder().cpu(cpu).memory(memory).build();
                        updateServiceRequest = (UpdateServiceRequest)UpdateServiceRequest.builder().serviceArn(serviceArn).instanceConfiguration(instanceConfiguration).autoScalingConfigurationArn(result.autoScalingConfiguration().autoScalingConfigurationArn()).build();
                        this.L$0 = updateServiceRequest;
                        this.label = 6;
                        v8 = AppRunnerClusterAutoscaleService.access$waitForServiceIsReady(this.this$0, serviceArn, (Continuation)this);
                        if (v8 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl85
                    }
                    case 6: {
                        updateServiceRequest = (UpdateServiceRequest)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v8 = $result;
lbl85:
                        // 2 sources

                        if (serviceIsReady = ((Boolean)v8).booleanValue()) break;
                        AppRunnerClusterAutoscaleService.Companion.getLogger().error((Function0)updateReplicas.1.INSTANCE);
                        sessionId = String.valueOf(Clock.systemUTC().millis());
                        this.L$0 = null;
                        this.label = 7;
                        v9 = AppRunnerClusterAutoscaleService.access$getTelemetryLogger$p(this.this$0).log(new InfraEvent(sessionId, "scaling config update", "Failed", "maximum_limit: " + this.$autoscaleMaxInstances + ", minimal_limit: " + this.$autoscaleMinInstances), (Continuation)this);
                        if (v9 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl118
                    }
                    case 7: {
                        ResultKt.throwOnFailure((Object)$result);
                        v9 = $result;
                        ** GOTO lbl118
                    }
                }
                sessionId = AppRunnerClusterAutoscaleService.access$getAppRunnerAsyncClient$p(this.this$0).updateService(updateServiceRequest);
                Intrinsics.checkNotNullExpressionValue((Object)sessionId, (String)"updateService(...)");
                this.L$0 = null;
                this.label = 8;
                v10 = FutureKt.await((CompletionStage)((CompletionStage)sessionId), (Continuation)((Continuation)this));
                if (v10 == var13_2) {
                    return var13_2;
                }
                ** GOTO lbl109
                {
                    case 8: {
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
lbl109:
                        // 2 sources

                        sessionId = String.valueOf(Clock.systemUTC().millis());
                        this.label = 9;
                        v11 = AppRunnerClusterAutoscaleService.access$getTelemetryLogger$p(this.this$0).log(new InfraEvent((String)sessionId, "scaling config update", "finished", "maximum_limit: " + this.$autoscaleMaxInstances + ", minimal_limit: " + this.$autoscaleMinInstances), (Continuation)this);
                        if (v11 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl118
                    }
                    case 9: {
                        ResultKt.throwOnFailure((Object)$result);
                        v11 = $result;
lbl118:
                        // 5 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object updateMetricIngesterLambdaMemory(@NotNull String lambdaArn, int memoryLimit, @NotNull Continuation<? super Unit> $completion) {
        UpdateFunctionConfigurationRequest request = (UpdateFunctionConfigurationRequest)UpdateFunctionConfigurationRequest.builder().functionName(lambdaArn).memorySize(Boxing.boxInt((int)memoryLimit)).build();
        this.lambdaAsyncClient.updateFunctionConfiguration(request);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object updateDeploymentResourceLimit(@NotNull String deploymentName, @NotNull String containerName, @NotNull String cpuLimit, @NotNull String memoryLimit, @NotNull Continuation<? super Unit> $completion) {
        logger.info((Function0)updateDeploymentResourceLimit.2.INSTANCE);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object updateDeploymentResourceLimitandAntiAffinity(@NotNull String deploymentName, @NotNull String containerName, @NotNull String cpuLimit, @NotNull String memoryLimit, @NotNull Map<String, String> label, @NotNull Continuation<? super Unit> $completion) {
        logger.info((Function0)updateDeploymentResourceLimitandAntiAffinity.2.INSTANCE);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object updateStsCPULimit(@NotNull String statefulSetName, @NotNull String containerName, @NotNull String cpuLimit, @NotNull Continuation<? super Unit> $completion) {
        logger.info((Function0)updateStsCPULimit.2.INSTANCE);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object enableVPAForGMP(@NotNull Continuation<? super Unit> $completion) {
        logger.info((Function0)enableVPAForGMP.2.INSTANCE);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Object access$getServiceArn(AppRunnerClusterAutoscaleService $this, String serviceName, Continuation $completion) {
        return $this.getServiceArn(serviceName, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$getAutoScalingConfiguration(AppRunnerClusterAutoscaleService $this, String serviceArn, Continuation $completion) {
        return $this.getAutoScalingConfiguration(serviceArn, (Continuation<? super AutoScalingConfigurationSummary>)$completion);
    }

    public static final /* synthetic */ Object access$waitForServiceIsReady(AppRunnerClusterAutoscaleService $this, String serviceArn, Continuation $completion) {
        return $this.waitForServiceIsReady(serviceArn, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$cleanupPreviousAutoScalingConfigurationRevision(AppRunnerClusterAutoscaleService $this, AutoScalingConfigurationSummary configuration, Continuation $completion) {
        return $this.cleanupPreviousAutoScalingConfigurationRevision(configuration, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$checkCurrentAutoScalingConfiguration(AppRunnerClusterAutoscaleService $this, AutoScalingConfigurationSummary configuration, Integer autoscaleMaxInstances, Integer autoscaleMinInstances, Continuation $completion) {
        return $this.checkCurrentAutoScalingConfiguration(configuration, autoscaleMaxInstances, autoscaleMinInstances, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ AppRunnerAsyncClient access$getAppRunnerAsyncClient$p(AppRunnerClusterAutoscaleService $this) {
        return $this.appRunnerAsyncClient;
    }

    public static final /* synthetic */ InfraTelemetryPublisher access$getTelemetryLogger$p(AppRunnerClusterAutoscaleService $this) {
        return $this.telemetryLogger;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/AppRunnerClusterAutoscaleService$Companion;", "", "()V", "CONCURRENCY", "", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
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

