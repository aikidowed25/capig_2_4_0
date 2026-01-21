/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageUtils
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantUsage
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
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageUtils;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantUsage;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantUsageByTrafficDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantUsageDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantUsageQuery;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\u0016\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0010R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantUsageQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantUsageDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "tenantUsageUtils", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantUsageUtils;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantUsageUtils;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getTenantUsageDTO", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantUsageQuery
implements DataFetcher<CompletionStage<TenantUsageDTO>> {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final TenantUsageUtils tenantUsageUtils;
    @NotNull
    private final DataFetcher<CompletionStage<TenantUsageDTO>> fetcher;

    @Inject
    public TenantUsageQuery(@NotNull CloudBridgeScopes scopes, @NotNull TenantUsageUtils tenantUsageUtils) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)tenantUsageUtils, (String)"tenantUsageUtils");
        this.scopes = scopes;
        this.tenantUsageUtils = tenantUsageUtils;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super TenantUsageDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ TenantUsageQuery this$0;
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
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object3 = env.getArgument("tenantId");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = TenantUsageQuery.access$getTenantUsageDTO(this.this$0, (String)object3, (Continuation)this);
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super TenantUsageDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object getTenantUsageDTO(String var1_1, Continuation<? super TenantUsageDTO> $completion) {
        if (!($completion instanceof getTenantUsageDTO.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantUsageQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantUsageQuery.access$getTenantUsageDTO(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var23_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.tenantUsageUtils.getTenantUsage((String)tenantId, (Continuation)$continuation);
                if (v0 == var23_5) {
                    return var23_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                tenantUsage = (TenantUsage)v0;
                v1 = tenantUsage.getTotalPixels();
                v2 = tenantUsage.getTotalPipelines();
                v3 = tenantUsage.getPixelIds();
                v4 = tenantUsage.getTotalActivePixels();
                v5 = tenantUsage.getTotalActivePipelines();
                v6 = tenantUsage.getTotalInactivePixels();
                v7 = tenantUsage.getTenantUsageByTraffic();
                if (v7 != null) {
                    var4_7 = v7;
                    var11_8 = v6;
                    var10_9 = v5;
                    var9_10 = v4;
                    var8_11 = v3;
                    var7_12 = v2;
                    var6_13 = v1;
                    $i$a$-let-TenantUsageQuery$getTenantUsageDTO$2 = false;
                    var12_15 = new TenantUsageByTrafficDTO(t.getTotalPixelsWithTraffic(), t.getTotalEventsReceived(), t.getPublishError(), t.getDurationInHours(), String.valueOf(t.getLastUpdatedAt()));
                    v1 = var6_13;
                    v2 = var7_12;
                    v3 = var8_11;
                    v4 = var9_10;
                    v5 = var10_9;
                    v6 = var11_8;
                    v8 = var12_15;
                } else {
                    v8 = null;
                }
                var15_16 = tenantUsage.isSubdomainSetup();
                var16_17 = v8;
                var17_18 = v6;
                var18_19 = v5;
                var19_20 = v4;
                var20_21 = v3;
                var21_22 = v2;
                var22_23 = v1;
                return new TenantUsageDTO(var22_23, var21_22, var20_21, var19_20, var18_19, var17_18, var16_17, var15_16 != false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<TenantUsageDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$getTenantUsageDTO(TenantUsageQuery $this, String tenantId, Continuation $completion) {
        return $this.getTenantUsageDTO(tenantId, (Continuation<? super TenantUsageDTO>)$completion);
    }
}

