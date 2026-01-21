/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  io.vertx.core.json.Json
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.commons.update;

import com.facebook.business.cloudbridge.commons.update.RolloutConfigResponse;
import com.facebook.business.cloudbridge.commons.update.UpdateChecker;
import com.facebook.business.cloudbridge.commons.update.UpdateRequestType;
import com.facebook.business.cloudbridge.commons.web.GraphApiClient;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import io.vertx.core.json.Json;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/commons/update/UpdateChecker;", "", "graphApiClient", "Lcom/facebook/business/cloudbridge/commons/web/GraphApiClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/commons/web/GraphApiClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "getGraphApiUrl", "", "isEligibleForUpdate", "Lcom/facebook/business/cloudbridge/commons/update/RolloutConfigResponse;", "currentVersion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class UpdateChecker {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final GraphApiClient graphApiClient;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    public static final String SIGNALS_GATEWAY_ENDPOINT = "signals_gateway_rollout";

    @Inject
    public UpdateChecker(@NotNull GraphApiClient graphApiClient, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)graphApiClient, (String)"graphApiClient");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.graphApiClient = graphApiClient;
        this.clusterMetadata = clusterMetadata;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object isEligibleForUpdate(@NotNull String var1_1, @NotNull Continuation<? super RolloutConfigResponse> $completion) {
        if (!($completion instanceof isEligibleForUpdate.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ UpdateChecker this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isEligibleForUpdate(null, (Continuation<? super RolloutConfigResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                url = this.getGraphApiUrl();
                var5_8 = new Pair[]{TuplesKt.to((Object)"request_type", (Object)UpdateRequestType.FIRST_PARTY_PIXEL.getValue()), TuplesKt.to((Object)"instance_id", (Object)this.clusterMetadata.getInstanceId()), TuplesKt.to((Object)"cluster_type", (Object)this.clusterMetadata.getClusterType().getValue()), TuplesKt.to((Object)"current_version", (Object)currentVersion)};
                request = MapsKt.mapOf((Pair[])var5_8);
                $continuation.L$0 = currentVersion;
                $continuation.label = 1;
                v0 = this.graphApiClient.post(url, request, (Continuation<? super String>)$continuation);
                ** if (v0 != var9_5) goto lbl22
lbl21:
                // 1 sources

                return var9_5;
lbl22:
                // 1 sources

                ** GOTO lbl29
            }
            case 1: {
                currentVersion = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl29:
                    // 2 sources

                    responseJson = (String)v0;
                    response = (RolloutConfigResponse)Json.decodeValue((String)responseJson, RolloutConfigResponse.class);
                    UpdateChecker.logger.debug((Function0)new Function0<Object>(response){
                        final /* synthetic */ RolloutConfigResponse $response;
                        {
                            this.$response = $response;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Loaded first party pixel rollout config " + this.$response;
                        }
                    });
                    Intrinsics.checkNotNull((Object)response);
                    return response;
                }
                catch (Throwable e) {
                    UpdateChecker.logger.error(e, (Function0)isEligibleForUpdate.3.INSTANCE);
                    return new RolloutConfigResponse(false, currentVersion);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String getGraphApiUrl() {
        return "https://graph.facebook.com/v21.0/signals_gateway_rollout";
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/commons/update/UpdateChecker$Companion;", "", "()V", "SIGNALS_GATEWAY_ENDPOINT", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

