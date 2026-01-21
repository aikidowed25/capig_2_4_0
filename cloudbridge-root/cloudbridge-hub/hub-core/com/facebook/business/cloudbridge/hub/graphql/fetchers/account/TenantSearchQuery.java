/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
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
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantSearchResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantSearchQuery;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00132\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u0013B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\"\u0010\r\u001a\u00020\u00032\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0012R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantSearchQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantSearchResultDTO;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "searchTenants", "request", "", "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTenantSearchQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TenantSearchQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantSearchQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1557#2:68\n1628#2,3:69\n*S KotlinDebug\n*F\n+ 1 TenantSearchQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantSearchQuery\n*L\n36#1:68\n36#1:69,3\n*E\n"})
public final class TenantSearchQuery
implements DataFetcher<CompletionStage<TenantSearchResultDTO>> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final DataFetcher<CompletionStage<TenantSearchResultDTO>> fetcher;
    public static final int defaultLimit = 10;

    @Inject
    public TenantSearchQuery(@NotNull TenantManager tenantManager, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.tenantManager = tenantManager;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super TenantSearchResultDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ TenantSearchQuery this$0;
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
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = TenantSearchQuery.access$searchTenants(this.this$0, (Map)object3, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super TenantSearchResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object searchTenants(Map<String, ? extends Object> var1_1, Continuation<? super TenantSearchResultDTO> $completion) {
        if (!($completion instanceof searchTenants.1)) ** GOTO lbl-1000
        var22_3 = $completion;
        if ((var22_3.label & -2147483648) != 0) {
            var22_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ TenantSearchQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantSearchQuery.access$searchTenants(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var23_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 /* !! */  = request.get("offset");
                if (v0 /* !! */  == null) {
                    v0 /* !! */  = Boxing.boxInt((int)0);
                }
                offset = (Integer)v0 /* !! */ ;
                v1 /* !! */  = request.get("limit");
                if (v1 /* !! */  == null) {
                    v1 /* !! */  = Boxing.boxInt((int)10);
                }
                limit = (Integer)v1 /* !! */ ;
                v2 /* !! */  = request.get("order");
                if (v2 /* !! */  == null) {
                    v2 /* !! */  = "ID";
                }
                order = (String)v2 /* !! */ ;
                v3 /* !! */  = request.get("sort");
                if (v3 /* !! */  == null) {
                    v3 /* !! */  = "asc";
                }
                sort = (String)v3 /* !! */ ;
                v4 /* !! */  = request.get("filter");
                if (v4 /* !! */  == null) {
                    v4 /* !! */  = "";
                }
                filter = (String)v4 /* !! */ ;
                v5 /* !! */  = request.get("canPartnerManage");
                if (v5 /* !! */  == null) {
                    v5 /* !! */  = Boxing.boxBoolean((boolean)false);
                }
                v6 = (canPartnerManage = ((Boolean)v5 /* !! */ ).booleanValue()) != false;
                $continuation.L$0 = filter;
                $continuation.label = 1;
                v7 = this.tenantManager.getTenantByPage(offset, limit, order, sort, filter, v6, (Continuation)$continuation);
                if (v7 == var23_5) {
                    return var23_5;
                }
                ** GOTO lbl46
            }
            case 1: {
                filter = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl46:
                // 2 sources

                tenantList = (List)v7;
                $this$map$iv = tenantList;
                $i$f$map = false;
                var13_15 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var18_20 = (Tenant)item$iv$iv;
                    var20_22 = destination$iv$iv;
                    $i$a$-map-TenantSearchQuery$searchTenants$tenants$1 = false;
                    var20_22.add(new TenantDTO(tenant.getId(), tenant.getName(), tenant.getStatus().status, tenant.getCanPartnerManage(), null, null, null, false, false, false));
                }
                tenants = (List)destination$iv$iv;
                id = Intrinsics.areEqual((Object)filter, (Object)"") != false ? "AllTenants" : "TenantsSearchResult";
                return new TenantSearchResultDTO(id, tenants);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<TenantSearchResultDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$searchTenants(TenantSearchQuery $this, Map request, Continuation $completion) {
        return $this.searchTenants(request, (Continuation<? super TenantSearchResultDTO>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantSearchQuery$Companion;", "", "()V", "defaultLimit", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

