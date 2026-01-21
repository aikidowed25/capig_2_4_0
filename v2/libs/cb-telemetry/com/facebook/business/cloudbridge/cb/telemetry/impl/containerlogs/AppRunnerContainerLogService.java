/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.ContainerLogModel
 *  com.facebook.business.cloudbridge.cb.telemetry.ContainerLogService
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs;

import com.facebook.business.cloudbridge.cb.telemetry.ContainerLogModel;
import com.facebook.business.cloudbridge.cb.telemetry.ContainerLogService;
import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.AppRunnerContainerLogService;
import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.helper.CloudWatchLogsHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096@\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/AppRunnerContainerLogService;", "Lcom/facebook/business/cloudbridge/cb/telemetry/ContainerLogService;", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "cloudwatchLogsHelper", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/helper/CloudWatchLogsHelper;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/helper/CloudWatchLogsHelper;)V", "getLogs", "Lkotlinx/coroutines/flow/Flow;", "Lcom/facebook/business/cloudbridge/cb/telemetry/ContainerLogModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getServiceLogs", "service", "", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class AppRunnerContainerLogService
implements ContainerLogService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterDataService clusterDataService;
    @NotNull
    private final CloudWatchLogsHelper cloudwatchLogsHelper;
    @NotNull
    public static final String STREAM_NAME_CONST = "instance";

    @Inject
    public AppRunnerContainerLogService(@NotNull ClusterDataService clusterDataService, @NotNull CloudWatchLogsHelper cloudwatchLogsHelper) {
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        Intrinsics.checkNotNullParameter((Object)cloudwatchLogsHelper, (String)"cloudwatchLogsHelper");
        this.clusterDataService = clusterDataService;
        this.cloudwatchLogsHelper = cloudwatchLogsHelper;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getLogs(@NotNull Continuation<? super Flow<ContainerLogModel>> $completion) {
        if (!($completion instanceof getLogs.1)) ** GOTO lbl-1000
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AppRunnerContainerLogService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getLogs((Continuation<? super Flow<ContainerLogModel>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.clusterDataService.getDataEntry("APPRUNNER_CONFIG", (Continuation)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AppRunnerContainerLogService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((v1 = (String)(appRunnerConfig = (Map)v0).get("HUB_SERVICE_ARN")) == null) {
                    v1 = hubServiceArn = "";
                }
                if ((v2 = (String)appRunnerConfig.get("CAPIG_SERVICE_ARN")) == null) {
                    v2 = "";
                }
                capigServiceArn = v2;
                return FlowKt.flow((Function2)((Function2)new Function2<FlowCollector<? super ContainerLogModel>, Continuation<? super Unit>, Object>(this, hubServiceArn, capigServiceArn, null){
                    int label;
                    private /* synthetic */ Object L$0;
                    final /* synthetic */ AppRunnerContainerLogService this$0;
                    final /* synthetic */ String $hubServiceArn;
                    final /* synthetic */ String $capigServiceArn;
                    {
                        this.this$0 = $receiver;
                        this.$hubServiceArn = $hubServiceArn;
                        this.$capigServiceArn = $capigServiceArn;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                $this$flow = (FlowCollector)this.L$0;
                                this.L$0 = $this$flow;
                                this.label = 1;
                                v0 = $this$flow.emit((Object)AppRunnerContainerLogService.access$getServiceLogs(this.this$0, this.$hubServiceArn), (Continuation)this);
                                if (v0 == var3_2) {
                                    return var3_2;
                                }
                                ** GOTO lbl16
                            }
                            case 1: {
                                $this$flow = (FlowCollector)this.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl16:
                                // 2 sources

                                this.L$0 = null;
                                this.label = 2;
                                v1 = $this$flow.emit((Object)AppRunnerContainerLogService.access$getServiceLogs(this.this$0, this.$capigServiceArn), (Continuation)this);
                                if (v1 == var3_2) {
                                    return var3_2;
                                }
                                ** GOTO lbl25
                            }
                            case 2: {
                                ResultKt.throwOnFailure((Object)$result);
                                v1 = $result;
lbl25:
                                // 2 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        var var3_3 = new /* invalid duplicate definition of identical inner class */;
                        var3_3.L$0 = value;
                        return (Continuation)var3_3;
                    }

                    public final Object invoke(FlowCollector<? super ContainerLogModel> p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final ContainerLogModel getServiceLogs(String service) {
        String logGroupName = this.cloudwatchLogsHelper.getLogGroupName(service);
        String log2 = this.cloudwatchLogsHelper.getCloudWatchLogs(logGroupName, STREAM_NAME_CONST);
        return new ContainerLogModel("", service, "", "Logs for service - " + service + " " + System.lineSeparator() + "  " + log2 + "  " + System.lineSeparator());
    }

    public static final /* synthetic */ ContainerLogModel access$getServiceLogs(AppRunnerContainerLogService $this, String service) {
        return $this.getServiceLogs(service);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/AppRunnerContainerLogService$Companion;", "", "()V", "STREAM_NAME_CONST", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

