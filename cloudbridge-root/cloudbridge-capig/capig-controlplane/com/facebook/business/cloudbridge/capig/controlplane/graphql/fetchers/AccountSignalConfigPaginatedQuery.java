/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.ConnectionDTO
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.common.PageInfoDTO
 *  com.facebook.business.cloudbridge.common.PaginationInput
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.SGException
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.SignalConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.AccountSignalConfigPaginatedQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.SignalStatusManager;
import com.facebook.business.cloudbridge.common.ConnectionDTO;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.common.PageInfoDTO;
import com.facebook.business.cloudbridge.common.PaginationInput;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.SGException;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.time.Instant;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001:\u0001\u0013B\u001f\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u001f\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0011\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0012R \u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/AccountSignalConfigPaginatedQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/common/ConnectionDTO;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/SignalConfigDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "signalStatusManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/SignalStatusManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/SignalStatusManager;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getAccountWithPagination", "env", "(Lgraphql/schema/DataFetchingEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AccountSignalConfigPaginatedQuery
implements DataFetcher<CompletionStage<ConnectionDTO<SignalConfigDTO>>> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final SignalStatusManager signalStatusManager;
    @NotNull
    private final DataFetcher<CompletionStage<ConnectionDTO<SignalConfigDTO>>> fetcher;
    public static final int defaultLimit = 10;

    @Inject
    public AccountSignalConfigPaginatedQuery(@NotNull CloudBridgeScopes scopes, @NotNull TenantDbDao tenantDbDao, @NotNull SignalStatusManager signalStatusManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)signalStatusManager, (String)"signalStatusManager");
        this.scopes = scopes;
        this.tenantDbDao = tenantDbDao;
        this.signalStatusManager = signalStatusManager;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super ConnectionDTO<SignalConfigDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AccountSignalConfigPaginatedQuery this$0;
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
                        this.label = 1;
                        Object object3 = AccountSignalConfigPaginatedQuery.access$getAccountWithPagination(this.this$0, env, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super ConnectionDTO<SignalConfigDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object getAccountWithPagination(DataFetchingEnvironment var1_1, Continuation<? super ConnectionDTO<SignalConfigDTO>> $completion) {
        if (!($completion instanceof getAccountWithPagination.1)) ** GOTO lbl-1000
        var12_3 = $completion;
        if ((var12_3.label & -2147483648) != 0) {
            var12_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AccountSignalConfigPaginatedQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AccountSignalConfigPaginatedQuery.access$getAccountWithPagination(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                $continuation.L$0 = this;
                $continuation.L$1 = env;
                $continuation.label = 1;
                v0 = TenantHelper.INSTANCE.getActiveTenantFromDB(tenantId, this.tenantDbDao, (Continuation)$continuation);
                if (v0 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                env = (DataFetchingEnvironment)$continuation.L$1;
                this = (AccountSignalConfigPaginatedQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                tenant = (Tenant)v0;
                timeWindowMin = (Integer)env.getArgument("timeWindowMin");
                v1 = (Long)env.getGraphQlContext().get((Object)"queryTimestamp");
                queryTimestamp = v1 == null ? Instant.now().getEpochSecond() : v1.longValue();
                var9_10 = env.getArguments();
                Intrinsics.checkNotNullExpressionValue((Object)var9_10, (String)"getArguments(...)");
                paginationInput = PaginationInput.Companion.fromMap(var9_10);
                var10_13 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)var10_13, (String)"getId(...)");
                v2 = timeWindowMin;
                v3 = paginationInput.getFirst();
                $continuation.L$0 = paginationInput;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v4 = this.signalStatusManager.computeSignalStatusOfPipelineListByPage(var10_13, v2 != null ? v2 : 60, queryTimestamp, v3 != null ? v3 : 10, paginationInput.getAfter(), (Continuation<? super EntityPage<SignalConfigDTO>>)$continuation);
                ** if (v4 != var13_5) goto lbl44
lbl43:
                // 1 sources

                return var13_5;
lbl44:
                // 1 sources

                ** GOTO lbl51
            }
            case 2: {
                paginationInput = (PaginationInput)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl51:
                    // 2 sources

                    signalConfigsPage = (EntityPage)v4;
                    return ConnectionDTO.Companion.fromEntityPage(signalConfigsPage, (Function1)getAccountWithPagination.2.INSTANCE, paginationInput.getAfter());
                }
                catch (SGException var9_11) {
                    return new ConnectionDTO(CollectionsKt.emptyList(), new PageInfoDTO(false, false, null, null, 12, null));
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<ConnectionDTO<SignalConfigDTO>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$getAccountWithPagination(AccountSignalConfigPaginatedQuery $this, DataFetchingEnvironment env, Continuation $completion) {
        return $this.getAccountWithPagination(env, (Continuation<? super ConnectionDTO<SignalConfigDTO>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/AccountSignalConfigPaginatedQuery$Companion;", "", "()V", "defaultLimit", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

