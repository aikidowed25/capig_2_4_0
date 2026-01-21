/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.ContainerLogModel
 *  com.facebook.business.cloudbridge.cb.telemetry.ContainerLogService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  io.fabric8.kubernetes.api.model.Container
 *  io.fabric8.kubernetes.api.model.Pod
 *  io.fabric8.kubernetes.api.model.PodList
 *  io.fabric8.kubernetes.client.dsl.ContainerResource
 *  io.fabric8.kubernetes.client.dsl.NonNamespaceOperation
 *  io.fabric8.kubernetes.client.dsl.PodResource
 *  io.fabric8.openshift.client.OpenShiftClient
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs;

import com.facebook.business.cloudbridge.cb.telemetry.ContainerLogModel;
import com.facebook.business.cloudbridge.cb.telemetry.ContainerLogService;
import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.K8sContainerLogService;
import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.K8sContainerLogService$getLogs$;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import io.fabric8.kubernetes.api.model.Container;
import io.fabric8.kubernetes.api.model.Pod;
import io.fabric8.kubernetes.api.model.PodList;
import io.fabric8.kubernetes.client.dsl.ContainerResource;
import io.fabric8.kubernetes.client.dsl.NonNamespaceOperation;
import io.fabric8.kubernetes.client.dsl.PodResource;
import io.fabric8.openshift.client.OpenShiftClient;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0082@\u00a2\u0006\u0002\u0010\rJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\n0\n0\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/K8sContainerLogService;", "Lcom/facebook/business/cloudbridge/cb/telemetry/ContainerLogService;", "kubernetesClient", "Lio/fabric8/openshift/client/OpenShiftClient;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lio/fabric8/openshift/client/OpenShiftClient;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "getContainerLogs", "Lcom/facebook/business/cloudbridge/cb/telemetry/ContainerLogModel;", "pod", "Lio/fabric8/kubernetes/api/model/Pod;", "container", "Lio/fabric8/kubernetes/api/model/Container;", "(Lio/fabric8/kubernetes/api/model/Pod;Lio/fabric8/kubernetes/api/model/Container;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLogs", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPods", "kotlin.jvm.PlatformType", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nK8sContainerLogService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 K8sContainerLogService.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/K8sContainerLogService\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n39#2,6:60\n1#3:66\n*S KotlinDebug\n*F\n+ 1 K8sContainerLogService.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/K8sContainerLogService\n*L\n27#1:60,6\n*E\n"})
public final class K8sContainerLogService
implements ContainerLogService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final OpenShiftClient kubernetesClient;
    @NotNull
    private final CloudBridgeScopes scopes;
    private static final int LINE_LIMIT = 20;

    @Inject
    public K8sContainerLogService(@Named(value="Infra Core OpenShiftClient") @NotNull OpenShiftClient kubernetesClient, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)kubernetesClient, (String)"kubernetesClient");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.kubernetesClient = kubernetesClient;
        this.scopes = scopes;
    }

    @Nullable
    public Object getLogs(@NotNull Continuation<? super Flow<ContainerLogModel>> $completion) {
        Flow<Pod> $this$transform$iv = this.getPods();
        boolean $i$f$transform = false;
        return FlowKt.flow((Function2)((Function2)new Function2<FlowCollector<? super ContainerLogModel>, Continuation<? super Unit>, Object>($this$transform$iv, null, this){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ Flow $this_transform;
            final /* synthetic */ K8sContainerLogService this$0;
            {
                this.$this_transform = $receiver;
                this.this$0 = k8sContainerLogService;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        FlowCollector $this$flow = (FlowCollector)this.L$0;
                        this.label = 1;
                        Object object3 = this.$this_transform.collect(new FlowCollector($this$flow, this.this$0){
                            final /* synthetic */ FlowCollector<ContainerLogModel> $$this$flow;
                            final /* synthetic */ K8sContainerLogService this$0;
                            {
                                this.this$0 = k8sContainerLogService;
                                this.$$this$flow = $$this$flow;
                            }

                            /*
                             * Unable to fully structure code
                             */
                            @Nullable
                            public final Object emit(T var1_1, @NotNull Continuation<? super Unit> $completion) {
                                if (!($completion instanceof getLogs$$inlined$transform$1$1$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        int label;
                                        final /* synthetic */ getLogs$$inlined$transform$1$1 this$0;
                                        Object L$0;
                                        Object L$1;
                                        Object L$2;
                                        Object L$3;
                                        Object L$4;
                                        {
                                            this.this$0 = this$0;
                                            super($completion);
                                        }

                                        @Nullable
                                        public final Object invokeSuspend(@NotNull Object $result) {
                                            this.result = $result;
                                            this.label |= Integer.MIN_VALUE;
                                            return this.this$0.emit(null, (Continuation<Unit>)((Continuation)this));
                                        }
                                    };
                                }
                                $result = $continuation.result;
                                var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        (Continuation)$continuation;
                                        var6_6 = (Pod)value;
                                        $this$getLogs_u24lambda_u241 = this.$$this$flow;
                                        $i$a$-transform-K8sContainerLogService$getLogs$2 = false;
                                        v0 = pod.getSpec().getContainers();
                                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getContainers(...)");
                                        $this$forEach$iv = v0;
                                        $i$f$forEach = false;
                                        var11_11 = $this$forEach$iv.iterator();
lbl22:
                                        // 3 sources

                                        while (var11_11.hasNext()) {
                                            element$iv = var11_11.next();
                                            it = (Container)element$iv;
                                            $i$a$-forEach-K8sContainerLogService$getLogs$2$1 = false;
                                            var15_15 = $this$getLogs_u24lambda_u241;
                                            Intrinsics.checkNotNull((Object)pod);
                                            Intrinsics.checkNotNull((Object)it);
                                            $continuation.L$0 = this;
                                            $continuation.L$1 = pod;
                                            $continuation.L$2 = $this$getLogs_u24lambda_u241;
                                            $continuation.L$3 = var11_11;
                                            $continuation.L$4 = var15_15;
                                            $continuation.label = 1;
                                            v1 = K8sContainerLogService.access$getContainerLogs(this.this$0, pod, it, (Continuation)$continuation);
                                            if (v1 == var5_5) {
                                                return var5_5;
                                            }
                                            ** GOTO lbl51
                                        }
                                        break;
                                    }
                                    case 1: {
                                        $i$a$-transform-K8sContainerLogService$getLogs$2 = false;
                                        $i$f$forEach = false;
                                        $i$a$-forEach-K8sContainerLogService$getLogs$2$1 = false;
                                        var15_15 = (FlowCollector)$continuation.L$4;
                                        var11_11 = (Iterator)$continuation.L$3;
                                        $this$getLogs_u24lambda_u241 = (FlowCollector)$continuation.L$2;
                                        pod = (Pod)$continuation.L$1;
                                        this = $continuation.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v1 = $result;
lbl51:
                                        // 2 sources

                                        $continuation.L$0 = this;
                                        $continuation.L$1 = pod;
                                        $continuation.L$2 = $this$getLogs_u24lambda_u241;
                                        $continuation.L$3 = var11_11;
                                        $continuation.L$4 = null;
                                        $continuation.label = 2;
                                        v2 = var15_15.emit(v1, (Continuation)$continuation);
                                        if (v2 != var5_5) ** GOTO lbl22
                                        return var5_5;
                                    }
                                    case 2: {
                                        $i$a$-transform-K8sContainerLogService$getLogs$2 = false;
                                        $i$f$forEach = false;
                                        $i$a$-forEach-K8sContainerLogService$getLogs$2$1 = false;
                                        var11_11 = (Iterator<T>)$continuation.L$3;
                                        $this$getLogs_u24lambda_u241 = (FlowCollector)$continuation.L$2;
                                        pod = (Pod)$continuation.L$1;
                                        this = $continuation.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v2 = $result;
                                        ** GOTO lbl22
                                    }
                                }
                                return Unit.INSTANCE;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }, (Continuation)this);
                        if (object3 != object2) return Unit.INSTANCE;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            @Nullable
            public final Object invoke(@NotNull FlowCollector<? super ContainerLogModel> p1, @Nullable Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final Flow<Pod> getPods() {
        return FlowKt.flow((Function2)((Function2)new Function2<FlowCollector<? super Pod>, Continuation<? super Unit>, Object>(this, null){
            Object L$1;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ K8sContainerLogService this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var9_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$flow = (FlowCollector)this.L$0;
                        this.L$0 = $this$flow;
                        this.label = 1;
                        v0 = K8sContainerLogService.access$getScopes$p(this.this$0).runBlocking((Function0)new Function0<List<Pod>>(this.this$0){
                            final /* synthetic */ K8sContainerLogService this$0;
                            {
                                this.this$0 = $receiver;
                                super(0);
                            }

                            public final List<Pod> invoke() {
                                return ((PodList)K8sContainerLogService.access$getKubernetesClient$p(this.this$0).pods().list()).getItems();
                            }
                        }, (Continuation)this);
                        if (v0 == var9_2) {
                            return var9_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        $this$flow = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"runBlocking(...)");
                        $this$forEach$iv = (Iterable)v0;
                        $i$f$forEach = false;
                        var5_6 = $this$forEach$iv.iterator();
lbl20:
                        // 3 sources

                        while (var5_6.hasNext()) {
                            element$iv = var5_6.next();
                            it = (Pod)element$iv;
                            $i$a$-forEach-K8sContainerLogService$getPods$1$2 = false;
                            this.L$0 = $this$flow;
                            this.L$1 = var5_6;
                            this.label = 2;
                            v1 = $this$flow.emit((Object)it, (Continuation)this);
                            if (v1 != var9_2) continue;
                            return var9_2;
                        }
                        break;
                    }
                    case 2: {
                        $i$f$forEach = false;
                        $i$a$-forEach-K8sContainerLogService$getPods$1$2 = false;
                        var5_6 = (Iterator<T>)this.L$1;
                        $this$flow = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
                        ** GOTO lbl20
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(FlowCollector<? super Pod> p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object getContainerLogs(Pod var1_1, Container var2_2, Continuation<? super ContainerLogModel> $completion) {
        if (!($completion instanceof getContainerLogs.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ K8sContainerLogService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return K8sContainerLogService.access$getContainerLogs(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var5_7 = this;
                $this$getContainerLogs_u24lambda_u242 = var5_7;
                $i$a$-runCatching-K8sContainerLogService$getContainerLogs$log$1 = false;
                $continuation.L$0 = pod;
                $continuation.L$1 = container;
                $continuation.label = 1;
                v0 = $this$getContainerLogs_u24lambda_u242.scopes.runBlocking((Function0)new Function0<String>((K8sContainerLogService)$this$getContainerLogs_u24lambda_u242, pod, container){
                    final /* synthetic */ K8sContainerLogService $this_runCatching;
                    final /* synthetic */ Pod $pod;
                    final /* synthetic */ Container $container;
                    {
                        this.$this_runCatching = $receiver;
                        this.$pod = $pod;
                        this.$container = $container;
                        super(0);
                    }

                    public final String invoke() {
                        return ((ContainerResource)((PodResource)((NonNamespaceOperation)K8sContainerLogService.access$getKubernetesClient$p(this.$this_runCatching).pods().inNamespace(this.$pod.getMetadata().getNamespace())).withName(this.$pod.getMetadata().getName())).inContainer((Object)this.$container.getName())).tailingLines(20).withPrettyOutput().getLog();
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var10_6) goto lbl24
lbl23:
                // 1 sources

                return var10_6;
lbl24:
                // 1 sources

                ** GOTO lbl34
            }
            case 1: {
                $i$a$-runCatching-K8sContainerLogService$getContainerLogs$log$1 = false;
                container = (Container)$continuation.L$1;
                pod = (Pod)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl34:
                    // 2 sources

                    $this$getContainerLogs_u24lambda_u242 = Result.constructor-impl((Object)((String)v0));
                }
                catch (Throwable $i$a$-runCatching-K8sContainerLogService$getContainerLogs$log$1) {
                    $this$getContainerLogs_u24lambda_u242 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-K8sContainerLogService$getContainerLogs$log$1));
                }
                var5_7 = $this$getContainerLogs_u24lambda_u242;
                v1 = Result.exceptionOrNull-impl((Object)var5_7);
                if (v1 == null) {
                    v2 = var5_7;
                } else {
                    t = v1;
                    $i$a$-getOrElse-K8sContainerLogService$getContainerLogs$log$2 = false;
                    v2 = t.getMessage();
                }
                log = (String)v2;
                v3 = pod.getMetadata().getNamespace();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getNamespace(...)");
                v4 = container.getName();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getName(...)");
                v5 = pod.getMetadata().getName();
                Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"getName(...)");
                return new ContainerLogModel(v3, v4, v5, "Logs for pod - " + pod.getMetadata().getName() + " and container - " + container.getName() + " in namespace - " + pod.getMetadata().getNamespace() + System.lineSeparator() + "  " + log + "  " + System.lineSeparator());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ CloudBridgeScopes access$getScopes$p(K8sContainerLogService $this) {
        return $this.scopes;
    }

    public static final /* synthetic */ OpenShiftClient access$getKubernetesClient$p(K8sContainerLogService $this) {
        return $this.kubernetesClient;
    }

    public static final /* synthetic */ Object access$getContainerLogs(K8sContainerLogService $this, Pod pod, Container container, Continuation $completion) {
        return $this.getContainerLogs(pod, container, (Continuation<? super ContainerLogModel>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/K8sContainerLogService$Companion;", "", "()V", "LINE_LIMIT", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

