/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  graphql.schema.DataFetchingFieldSelectionSet
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.AccountDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.SignalConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.AccountQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.SignalStatusManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import graphql.schema.DataFetchingFieldSelectionSet;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ*\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011J\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00140\u0013J2\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0082@\u00a2\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/AccountQuery;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "signalStatusManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/SignalStatusManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/SignalStatusManager;)V", "fetchAccount", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/AccountDTO;", "env", "Lgraphql/schema/DataFetchingEnvironment;", "tenantId", "", "timeWindowMin", "", "(Lgraphql/schema/DataFetchingEnvironment;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "getInternal", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "queryTimestamp", "", "selectionSet", "Lgraphql/schema/DataFetchingFieldSelectionSet;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/Integer;Ljava/lang/Long;Lgraphql/schema/DataFetchingFieldSelectionSet;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AccountQuery {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final SignalStatusManager signalStatusManager;

    @Inject
    public AccountQuery(@NotNull CloudBridgeScopes scopes, @NotNull TenantDbDao tenantDbDao, @NotNull SignalStatusManager signalStatusManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)signalStatusManager, (String)"signalStatusManager");
        this.scopes = scopes;
        this.tenantDbDao = tenantDbDao;
        this.signalStatusManager = signalStatusManager;
    }

    @NotNull
    public final DataFetcher<CompletionStage<AccountDTO>> get() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super AccountDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AccountQuery this$0;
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
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Integer timeWindowMin = (Integer)env.getArgument("timeWindowMin");
                        this.label = 1;
                        Object object3 = this.this$0.fetchAccount(env, tenantId, timeWindowMin, (Continuation<? super AccountDTO>)((Continuation)this));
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
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super AccountDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object fetchAccount(@NotNull DataFetchingEnvironment var1_1, @Nullable String var2_2, @Nullable Integer var3_3, @NotNull Continuation<? super AccountDTO> $completion) {
        if (!($completion instanceof fetchAccount.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ AccountQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchAccount(null, null, null, (Continuation<? super AccountDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                queryTimestamp = (Long)env.getGraphQlContext().get((Object)"queryTimestamp");
                $continuation.L$0 = this;
                $continuation.L$1 = env;
                $continuation.L$2 = timeWindowMin;
                $continuation.L$3 = queryTimestamp;
                $continuation.label = 1;
                v0 = TenantHelper.INSTANCE.getActiveTenantFromDB((String)tenantId, this.tenantDbDao, (Continuation)$continuation);
                if (v0 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl29
            }
            case 1: {
                queryTimestamp = (Long)$continuation.L$3;
                timeWindowMin = (Integer)$continuation.L$2;
                env = (DataFetchingEnvironment)$continuation.L$1;
                this = (AccountQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                tenant = (Tenant)v0;
                var7_10 = env.getSelectionSet();
                Intrinsics.checkNotNullExpressionValue((Object)var7_10, (String)"getSelectionSet(...)");
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.getInternal(tenant, var3_3, queryTimestamp, var7_10, (Continuation<? super AccountDTO>)$continuation);
                if (v1 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl44
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getInternal(Tenant var1_1, Integer var2_2, Long var3_3, DataFetchingFieldSelectionSet var4_4, Continuation<? super AccountDTO> $completion) {
        if (!($completion instanceof getInternal.1)) ** GOTO lbl-1000
        var8_6 = $completion;
        if ((var8_6.label & -2147483648) != 0) {
            var8_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AccountQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AccountQuery.access$getInternal(this.this$0, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!selectionSet.contains("signalConfigs")) {
                    var6_9 = tenant.getName();
                    Intrinsics.checkNotNullExpressionValue((Object)var6_9, (String)"getName(...)");
                    return new AccountDTO(var6_9, 1, CollectionsKt.emptyList());
                }
                v0 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getId(...)");
                v1 = timeWindowMin;
                v2 = queryTimestamp;
                $continuation.L$0 = tenant;
                $continuation.label = 1;
                v3 = this.signalStatusManager.computeSignalStatusOfPipelineList(v0, v1 != null ? v1.intValue() : 60, v2 != null ? v2.longValue() : Instant.now().getEpochSecond(), (Continuation<? super List<SignalConfigDTO>>)$continuation);
                if (v3 == var9_8) {
                    return var9_8;
                }
                ** GOTO lbl30
            }
            case 1: {
                tenant = (Tenant)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl30:
                // 2 sources

                signalConfigs = (List)v3;
                v4 = tenant.getName();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getName(...)");
                return new AccountDTO(v4, 1, signalConfigs);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getInternal(AccountQuery $this, Tenant tenant, Integer timeWindowMin, Long queryTimestamp, DataFetchingFieldSelectionSet selectionSet, Continuation $completion) {
        return $this.getInternal(tenant, timeWindowMin, queryTimestamp, selectionSet, (Continuation<? super AccountDTO>)$completion);
    }
}

