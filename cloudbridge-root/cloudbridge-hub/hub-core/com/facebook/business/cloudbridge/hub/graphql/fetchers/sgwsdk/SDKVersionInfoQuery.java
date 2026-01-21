/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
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
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.sgwsdk;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.data.sgwsdk.SDKVersionInfoDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.sgwsdk.SDKVersionInfoQuery;
import com.facebook.business.cloudbridge.hub.web.sgwsdk.GatewaySDKManager;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bJ\u000e\u0010\u000b\u001a\u00020\nH\u0082@\u00a2\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/sgwsdk/SDKVersionInfoQuery;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "gatewaySDKManager", "Lcom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/hub/web/sgwsdk/GatewaySDKManager;)V", "get", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/sgwsdk/SDKVersionInfoDTO;", "getSDKVersion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SDKVersionInfoQuery {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final GatewaySDKManager gatewaySDKManager;

    @Inject
    public SDKVersionInfoQuery(@NotNull CloudBridgeScopes scopes, @NotNull GatewaySDKManager gatewaySDKManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)gatewaySDKManager, (String)"gatewaySDKManager");
        this.scopes = scopes;
        this.gatewaySDKManager = gatewaySDKManager;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getSDKVersion(Continuation<? super SDKVersionInfoDTO> $completion) {
        if (!($completion instanceof getSDKVersion.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ SDKVersionInfoQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return SDKVersionInfoQuery.access$getSDKVersion(this.this$0, (Continuation)this);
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
                v0 = this.gatewaySDKManager.isEnabled((Continuation<? super Boolean>)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                this = (SDKVersionInfoQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                if (((Boolean)v0).booleanValue()) ** GOTO lbl26
                v1 = new SDKVersionInfoDTO(SDKVersionInfoDTO.STATE.DISABLED, null, 2, null);
                ** GOTO lbl53
lbl26:
                // 1 sources

                $continuation.L$0 = this;
                $continuation.label = 2;
                v2 = this.gatewaySDKManager.isInstalled((Continuation<? super Boolean>)$continuation);
                if (v2 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl36
            }
            case 2: {
                this = (SDKVersionInfoQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl36:
                // 2 sources

                if (((Boolean)v2).booleanValue()) ** GOTO lbl39
                v1 = new SDKVersionInfoDTO(SDKVersionInfoDTO.STATE.NOT_INSTALLED, null, 2, null);
                ** GOTO lbl53
lbl39:
                // 1 sources

                var2_5 = SDKVersionInfoDTO.STATE.INSTALLED;
                $continuation.L$0 = var2_5;
                $continuation.label = 3;
                v3 = this.gatewaySDKManager.getCurrentVersion((Continuation<? super String>)$continuation);
                if (v3 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl50
            }
            case 3: {
                var2_5 = (SDKVersionInfoDTO.STATE)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl50:
                // 2 sources

                var5_6 = (String)v3;
                var6_7 = var2_5;
                v1 = new SDKVersionInfoDTO(var6_7, var5_6);
lbl53:
                // 3 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<SDKVersionInfoDTO>> get() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super SDKVersionInfoDTO>, Object>(this, null){
            int label;
            final /* synthetic */ SDKVersionInfoQuery this$0;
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
                        Object object3 = SDKVersionInfoQuery.access$getSDKVersion(this.this$0, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super SDKVersionInfoDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ Object access$getSDKVersion(SDKVersionInfoQuery $this, Continuation $completion) {
        return $this.getSDKVersion((Continuation<? super SDKVersionInfoDTO>)$completion);
    }
}

