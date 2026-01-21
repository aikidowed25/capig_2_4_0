/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.AutoscaleManager
 *  com.facebook.business.cloudbridge.autoscale.NodeBasedAutoscale$AutoscaleLimits
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.SGException
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.eks.model.AccessDeniedException
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.nodeBasedScale;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.NodeBasedAutoscale;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.SGException;
import com.facebook.business.cloudbridge.hub.graphql.data.autoscalelimits.EKSAutoscaleLimitsDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.nodeBasedScale.NodeBasedAutoscaleLimitsQuery;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.NoSuchElementException;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.eks.model.AccessDeniedException;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00112\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u0011B\u001f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\u000e\u0010\u000f\u001a\u00020\u0003H\u0082@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/nodeBasedScale/NodeBasedAutoscaleLimitsQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/autoscalelimits/EKSAutoscaleLimitsDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "autoscaleManager", "Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getAutoscaleLimits", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public class NodeBasedAutoscaleLimitsQuery
implements DataFetcher<CompletionStage<EKSAutoscaleLimitsDTO>> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AutoscaleManager autoscaleManager;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final DataFetcher<CompletionStage<EKSAutoscaleLimitsDTO>> fetcher;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    public static final int UNEXPECTED_ERROR_CODE = 500;
    public static final int ACCESS_DENIED_ERROR_CODE = 403;
    public static final int SUCCESS_STATUS_CODE = 200;

    @Inject
    public NodeBasedAutoscaleLimitsQuery(@NotNull CloudBridgeScopes scopes, @NotNull AutoscaleManager autoscaleManager, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)autoscaleManager, (String)"autoscaleManager");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.autoscaleManager = autoscaleManager;
        this.clusterMetadata = clusterMetadata;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super EKSAutoscaleLimitsDTO>, Object>(this, null){
            int label;
            final /* synthetic */ NodeBasedAutoscaleLimitsQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        this.label = 1;
                        Object object3 = NodeBasedAutoscaleLimitsQuery.access$getAutoscaleLimits(this.this$0, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super EKSAutoscaleLimitsDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object getAutoscaleLimits(Continuation<? super EKSAutoscaleLimitsDTO> $completion) {
        if (!($completion instanceof getAutoscaleLimits.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ NodeBasedAutoscaleLimitsQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return NodeBasedAutoscaleLimitsQuery.access$getAutoscaleLimits(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (this.autoscaleManager.getNodeBasedAutoscale() == null) {
                    throw new RuntimeException("The current cluster is not an EKS based cluster");
                }
                NodeBasedAutoscaleLimitsQuery.logger.info("Cluster name is: " + this.clusterMetadata.getClusterName());
                v0 = this.autoscaleManager.getNodeBasedAutoscale();
                Intrinsics.checkNotNull((Object)v0);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v1 = v0.applyScaleInProtection((Continuation)$continuation);
                ** if (v1 != var5_4) goto lbl24
lbl23:
                // 1 sources

                return var5_4;
lbl24:
                // 1 sources

                ** GOTO lbl31
            }
            case 1: {
                this = (NodeBasedAutoscaleLimitsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl31:
                // 2 sources

                v2 = this.autoscaleManager.getNodeBasedAutoscale();
                Intrinsics.checkNotNull((Object)v2);
                $continuation.L$0 = this;
                $continuation.label = 2;
                v3 = v2.getMinAndMaxInstanceLimits((Continuation)$continuation);
                ** if (v3 != var5_4) goto lbl38
lbl37:
                // 1 sources

                return var5_4;
lbl38:
                // 1 sources

                ** GOTO lbl45
            }
            case 2: {
                this = (NodeBasedAutoscaleLimitsQuery)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl45:
                    // 2 sources

                    limits = (NodeBasedAutoscale.AutoscaleLimits)v3;
                    return new EKSAutoscaleLimitsDTO(limits.getMinimumInstances(), limits.getMaximumInstances(), limits.getCurrentInstances(), 200, null, this.clusterMetadata.getClusterName());
                }
                catch (NoSuchElementException e) {
                    v4 = e.getMessage();
                    Intrinsics.checkNotNull((Object)v4);
                    throw new SGException(v4, 500, "unexpected-error", null, (Throwable)e, 8, null);
                }
                catch (AccessDeniedException e) {
                    NodeBasedAutoscaleLimitsQuery.logger.error("Access denied while getting minimum and maximum instances for autoscale limits. " + e.getMessage(), (Throwable)e);
                    return new EKSAutoscaleLimitsDTO(null, null, null, 403, "access-denied", this.clusterMetadata.getClusterName());
                }
                catch (RuntimeException e) {
                    throw new SGException("Could not find the minimum and maximum instances for autoscale limits. " + e.getMessage(), 500, "unexpected-error", null, null, 24, null);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<EKSAutoscaleLimitsDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$getAutoscaleLimits(NodeBasedAutoscaleLimitsQuery $this, Continuation $completion) {
        return $this.getAutoscaleLimits((Continuation<? super EKSAutoscaleLimitsDTO>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/nodeBasedScale/NodeBasedAutoscaleLimitsQuery$Companion;", "", "()V", "ACCESS_DENIED_ERROR_CODE", "", "SUCCESS_STATUS_CODE", "UNEXPECTED_ERROR_CODE", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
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

