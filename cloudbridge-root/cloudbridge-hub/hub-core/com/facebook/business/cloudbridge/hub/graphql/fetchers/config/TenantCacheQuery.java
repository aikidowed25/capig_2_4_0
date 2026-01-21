/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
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
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.config;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.hub.graphql.data.config.TenantCacheItemDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.config.TenantCacheResultDTO;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/config/TenantCacheQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/config/TenantCacheResultDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "cache", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoCacheWrapper;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoCacheWrapper;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantCacheQuery
implements DataFetcher<CompletionStage<TenantCacheResultDTO>> {
    @NotNull
    private final TenantDbDaoCacheWrapper cache;
    @NotNull
    private final DataFetcher<CompletionStage<TenantCacheResultDTO>> fetcher;

    @Inject
    public TenantCacheQuery(@NotNull CloudBridgeScopes scopes, @NotNull TenantDbDaoCacheWrapper cache2) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)cache2, (String)"cache");
        this.cache = cache2;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super TenantCacheResultDTO>, Object>(this, null){
            int I$0;
            int I$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ TenantCacheQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var40_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getArgument("tenantId");
                        v0 = (Integer)env.getArgument("limit");
                        if (v0 == null) {
                            v0 = Boxing.boxInt((int)10);
                        }
                        limit = ((Number)v0).intValue();
                        v1 = (Integer)env.getArgument("offset");
                        if (v1 == null) {
                            v1 = Boxing.boxInt((int)0);
                        }
                        offset = ((Number)v1).intValue();
                        if (tenantId != null) break;
                        this.I$0 = limit;
                        this.I$1 = offset;
                        this.label = 1;
                        v2 = TenantCacheQuery.access$getCache$p(this.this$0).getAllFast((Continuation)this);
                        if (v2 == var40_2) {
                            return var40_2;
                        }
                        ** GOTO lbl28
                    }
                    case 1: {
                        offset = this.I$1;
                        limit = this.I$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl28:
                        // 2 sources

                        v3 = (List)v2;
                        ** GOTO lbl50
                    }
                }
                this.I$0 = limit;
                this.I$1 = offset;
                this.label = 2;
                v4 = TenantCacheQuery.access$getCache$p(this.this$0).getByIdFast(tenantId, (Continuation)this);
                if (v4 == var40_2) {
                    return var40_2;
                }
                ** GOTO lbl42
                {
                    case 2: {
                        offset = this.I$1;
                        limit = this.I$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl42:
                        // 2 sources

                        if ((v3 = (Tenant)v4) == null) ** GOTO lbl49
                        it = v3;
                        $i$a$-let-TenantCacheQuery$fetcher$1$tenants$1 = false;
                        v5 = CollectionsKt.listOf((Object)it);
                        v3 = v5;
                        if (v5 != null) ** GOTO lbl50
lbl49:
                        // 2 sources

                        v3 = CollectionsKt.emptyList();
lbl50:
                        // 3 sources

                        tenants = v3;
                        $this$map$iv = CollectionsKt.take((Iterable)CollectionsKt.drop((Iterable)tenants, (int)offset), (int)limit);
                        $i$f$map = false;
                        var9_12 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            var14_15 = (Tenant)item$iv$iv;
                            var31_32 = destination$iv$iv;
                            $i$a$-map-TenantCacheQuery$fetcher$1$1 = false;
                            Intrinsics.checkNotNullExpressionValue((Object)tenant.getId(), (String)"getId(...)");
                            Intrinsics.checkNotNullExpressionValue((Object)tenant.getName(), (String)"getName(...)");
                            v6 = TenantStatus.fromInt((int)tenant.getStatus()).name();
                            v7 = tenant.getCanPartnerManage();
                            v8 = tenant.getIsSGWTermsAccepted();
                            v9 = tenant.getIngressDomains();
                            Intrinsics.checkNotNullExpressionValue((Object)v9, (String)"getIngressDomains(...)");
                            var16_17 = v9;
                            var17_18 = v8;
                            var18_19 = v7;
                            var19_20 = v6;
                            $i$f$map = false;
                            var23_24 = $this$map$iv;
                            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                            $i$f$mapTo = false;
                            for (T item$iv$iv : $this$mapTo$iv$iv) {
                                var28_29 = (TenantIngressDomain)item$iv$iv;
                                var29_30 = destination$iv$iv;
                                $i$a$-map-TenantCacheQuery$fetcher$1$1$1 = false;
                                var29_30.add(it.getIngressDomain());
                            }
                            var32_33 = var29_30 = (List)destination$iv$iv;
                            var33_34 = var17_18;
                            var34_35 = var18_19;
                            var35_36 = var19_20;
                            var36_37 = var20_21;
                            var37_38 = var21_22;
                            var31_32.add(new TenantCacheItemDTO(var37_38, var36_37, var35_36, var34_35 != false, var33_34 != false, (List<String>)var32_33));
                        }
                        var31_32 = (List)destination$iv$iv;
                        this.L$0 = var31_32;
                        this.label = 3;
                        v10 = TenantCacheQuery.access$getCache$p(this.this$0).getCountFast((Continuation)this);
                        if (v10 == var40_2) {
                            return var40_2;
                        }
                        ** GOTO lbl103
                    }
                    case 3: {
                        var31_32 = (List)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
lbl103:
                        // 2 sources

                        var38_39 = ((Number)v10).intValue();
                        var39_40 = var31_32;
                        return new TenantCacheResultDTO(var39_40, var38_39);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super TenantCacheResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public CompletionStage<TenantCacheResultDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ TenantDbDaoCacheWrapper access$getCache$p(TenantCacheQuery $this) {
        return $this.cache;
    }
}

