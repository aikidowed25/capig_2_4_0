/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageConfig
 *  com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.datamodels.healthcheck.DataSetHealthCheck
 *  com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckRuleName
 *  com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckStatus
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  io.vertx.ext.web.RoutingContext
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
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageConfig;
import com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodels.healthcheck.DataSetHealthCheck;
import com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckRuleName;
import com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckStatus;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantsAccountIssueTypeDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantsDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsAccountIssuesQuery;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.vertx.ext.web.RoutingContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010 \u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010!\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010\u001eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsAccountIssuesQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantsDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "dataSetHealthCheckDao", "Lcom/facebook/business/cloudbridge/dao/dataset/DataSetHealthCheckDbDao;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/dao/dataset/DataSetHealthCheckDbDao;Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getTenant", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantDTO;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "roleStore", "Lcom/facebook/business/cloudbridge/controlplane/account/role/RoutingContextRoleStore;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lcom/facebook/business/cloudbridge/controlplane/account/role/RoutingContextRoleStore;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantsAccountIssues", "env", "(Lgraphql/schema/DataFetchingEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantsDataSetInvalidToken", "(Lcom/facebook/business/cloudbridge/controlplane/account/role/RoutingContextRoleStore;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantsDataSetNotPublishing", "getTenantsDataSetNotReceiving", "getTenantsDomainSetupIncomplete", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTenantsAccountIssuesQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TenantsAccountIssuesQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsAccountIssuesQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,149:1\n774#2:150\n865#2,2:151\n1557#2:153\n1628#2,3:154\n1485#2:157\n1510#2,3:158\n1513#2,3:168\n774#2:171\n865#2:172\n1755#2,3:173\n866#2:176\n1557#2:177\n1628#2,3:178\n774#2:181\n865#2,2:182\n1557#2:184\n1628#2,3:185\n774#2:188\n865#2,2:189\n1557#2:191\n1628#2,3:192\n381#3,7:161\n*S KotlinDebug\n*F\n+ 1 TenantsAccountIssuesQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsAccountIssuesQuery\n*L\n59#1:150\n59#1:151,2\n60#1:153\n60#1:154,3\n67#1:157\n67#1:158,3\n67#1:168,3\n71#1:171\n71#1:172\n73#1:173,3\n71#1:176\n75#1:177\n75#1:178,3\n85#1:181\n85#1:182,2\n90#1:184\n90#1:185,3\n100#1:188\n100#1:189,2\n105#1:191\n105#1:192,3\n67#1:161,7\n*E\n"})
public final class TenantsAccountIssuesQuery
implements DataFetcher<CompletionStage<TenantsDTO>> {
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final DataSetHealthCheckDbDao dataSetHealthCheckDao;
    @NotNull
    private final TenantAwareConfigDao configDao;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final DataFetcher<CompletionStage<TenantsDTO>> fetcher;

    @Inject
    public TenantsAccountIssuesQuery(@NotNull CloudBridgeScopes scopes, @NotNull AuthzEngine authzEngine, @NotNull DataSetHealthCheckDbDao dataSetHealthCheckDao, @NotNull TenantAwareConfigDao configDao, @NotNull TenantDbDao tenantDbDao) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)dataSetHealthCheckDao, (String)"dataSetHealthCheckDao");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        this.authzEngine = authzEngine;
        this.dataSetHealthCheckDao = dataSetHealthCheckDao;
        this.configDao = configDao;
        this.tenantDbDao = tenantDbDao;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super TenantsDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ TenantsAccountIssuesQuery this$0;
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
                        Object object3 = TenantsAccountIssuesQuery.access$getTenantsAccountIssues(this.this$0, env, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super TenantsDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final Object getTenantsAccountIssues(DataFetchingEnvironment env, Continuation<? super TenantsDTO> $completion) {
        RoutingContext ctx = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env);
        RoutingContextRoleStore roleStore = new RoutingContextRoleStore(ctx);
        Object object = env.getArgument("input");
        Intrinsics.checkNotNull((Object)object);
        String typeInput = (String)object;
        switch (WhenMappings.$EnumSwitchMapping$0[TenantsAccountIssueTypeDTO.valueOf(typeInput).ordinal()]) {
            case 1: {
                return this.getTenantsDomainSetupIncomplete(roleStore, $completion);
            }
            case 2: {
                return this.getTenantsDataSetNotReceiving(roleStore, $completion);
            }
            case 3: {
                return this.getTenantsDataSetNotPublishing(roleStore, $completion);
            }
            case 4: {
                return this.getTenantsDataSetInvalidToken(roleStore, $completion);
            }
        }
        return new TenantsDTO(CollectionsKt.emptyList());
    }

    /*
     * Unable to fully structure code
     */
    private final Object getTenantsDomainSetupIncomplete(RoutingContextRoleStore var1_1, Continuation<? super TenantsDTO> $completion) {
        if (!($completion instanceof getTenantsDomainSetupIncomplete.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ TenantsAccountIssuesQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantsAccountIssuesQuery.access$getTenantsDomainSetupIncomplete(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = roleStore;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAll((Continuation)$continuation);
                if (v0 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                roleStore = (RoutingContextRoleStore)$continuation.L$1;
                this = (TenantsAccountIssuesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                $this$filter$iv = (Iterable)v0;
                $i$f$filter = false;
                var5_8 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    t = (Tenant)element$iv$iv;
                    $i$a$-filter-TenantsAccountIssuesQuery$getTenantsDomainSetupIncomplete$2 = false;
                    if (!(t.getStatus() == TenantStatus.ACTIVE.status && t.getIngressDomains().isEmpty() != false)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$map$iv = (List)destination$iv$iv;
                $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var8_11 = $this$mapTo$iv$iv.iterator();
lbl42:
                // 2 sources

                while (var8_11.hasNext()) {
                    item$iv$iv = var8_11.next();
                    t = (Tenant)item$iv$iv;
                    var12_15 = destination$iv$iv;
                    $i$a$-map-TenantsAccountIssuesQuery$getTenantsDomainSetupIncomplete$3 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = roleStore;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var8_11;
                    $continuation.L$4 = var12_15;
                    $continuation.label = 2;
                    v1 = this.getTenant((Tenant)tenant, roleStore, (Continuation<? super TenantDTO>)$continuation);
                    if (v1 == var16_5) {
                        return var16_5;
                    }
                    ** GOTO lbl69
                }
                break;
            }
            case 2: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-TenantsAccountIssuesQuery$getTenantsDomainSetupIncomplete$3 = false;
                var12_15 = (Collection)$continuation.L$4;
                var8_11 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                roleStore = (RoutingContextRoleStore)$continuation.L$1;
                this = (TenantsAccountIssuesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl69:
                // 2 sources

                var12_15.add((TenantDTO)v1);
                ** GOTO lbl42
            }
        }
        var15_16 = (List)destination$iv$iv;
        return new TenantsDTO(var15_16);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object getTenantsDataSetInvalidToken(RoutingContextRoleStore var1_1, Continuation<? super TenantsDTO> $completion) {
        if (!($completion instanceof getTenantsDataSetInvalidToken.1)) ** GOTO lbl-1000
        var22_3 = $completion;
        if ((var22_3.label & -2147483648) != 0) {
            var22_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ TenantsAccountIssuesQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantsAccountIssuesQuery.access$getTenantsDataSetInvalidToken(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var24_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = roleStore;
                $continuation.label = 1;
                v0 = this.dataSetHealthCheckDao.getAll((Continuation)$continuation);
                if (v0 == var24_5) {
                    return var24_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                roleStore = (RoutingContextRoleStore)$continuation.L$1;
                this = (TenantsAccountIssuesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                $this$groupBy$iv = (Iterable)v0;
                $i$f$groupBy = false;
                var6_8 = $this$groupBy$iv;
                destination$iv$iv = new LinkedHashMap<K, V>();
                $i$f$groupByTo = false;
                for (T element$iv$iv : $this$groupByTo$iv$iv) {
                    it = (DataSetHealthCheck)element$iv$iv;
                    $i$a$-groupBy-TenantsAccountIssuesQuery$getTenantsDataSetInvalidToken$dataSetHealthByTenant$1 = false;
                    key$iv$iv = it.getTenantId();
                    $this$getOrPut$iv$iv$iv = destination$iv$iv;
                    $i$f$getOrPut = false;
                    value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
                    if (value$iv$iv$iv == null) {
                        $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv = false;
                        answer$iv$iv$iv = new ArrayList<E>();
                        $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                        v1 /* !! */  = answer$iv$iv$iv;
                    } else {
                        v1 /* !! */  = value$iv$iv$iv;
                    }
                    list$iv$iv = (List)v1 /* !! */ ;
                    list$iv$iv.add(element$iv$iv);
                }
                dataSetHealthByTenant = destination$iv$iv;
                $continuation.L$0 = this;
                $continuation.L$1 = roleStore;
                $continuation.L$2 = dataSetHealthByTenant;
                $continuation.label = 2;
                v2 = this.tenantDbDao.getAll((Continuation)$continuation);
                if (v2 == var24_5) {
                    return var24_5;
                }
                ** GOTO lbl64
            }
            case 2: {
                dataSetHealthByTenant = (Map)$continuation.L$2;
                roleStore = (RoutingContextRoleStore)$continuation.L$1;
                this = (TenantsAccountIssuesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl64:
                // 2 sources

                $this$filter$iv = (Iterable)v2;
                $i$f$filter = false;
                $this$groupByTo$iv$iv = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    tenant = (Tenant)element$iv$iv;
                    $i$a$-filter-TenantsAccountIssuesQuery$getTenantsDataSetInvalidToken$2 = false;
                    v3 = (List)dataSetHealthByTenant.get(tenant.getId());
                    if (v3 == null) {
                        v3 = CollectionsKt.emptyList();
                    }
                    health = v3;
                    $this$any$iv = health;
                    $i$f$any = false;
                    if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl81
                    v4 = false;
                    ** GOTO lbl89
lbl81:
                    // 2 sources

                    for (T element$iv : $this$any$iv) {
                        it = (DataSetHealthCheck)element$iv;
                        $i$a$-any-TenantsAccountIssuesQuery$getTenantsDataSetInvalidToken$2$1 = false;
                        if (!(it.getRuleName() == HealthCheckRuleName.ACCESS_TOKEN_RULE && it.getStatus() == HealthCheckStatus.FAIL)) continue;
                        v4 = true;
                        ** GOTO lbl89
                    }
                    v4 = false;
lbl89:
                    // 3 sources

                    if (!v4) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$map$iv = (List)destination$iv$iv;
                $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var9_11 = $this$mapTo$iv$iv.iterator();
lbl99:
                // 2 sources

                while (var9_11.hasNext()) {
                    item$iv$iv = var9_11.next();
                    tenant = (Tenant)item$iv$iv;
                    var20_24 = destination$iv$iv;
                    $i$a$-map-TenantsAccountIssuesQuery$getTenantsDataSetInvalidToken$3 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = roleStore;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var9_11;
                    $continuation.L$4 = var20_24;
                    $continuation.label = 3;
                    v5 = this.getTenant(tenant, roleStore, (Continuation<? super TenantDTO>)$continuation);
                    if (v5 == var24_5) {
                        return var24_5;
                    }
                    ** GOTO lbl126
                }
                break;
            }
            case 3: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-TenantsAccountIssuesQuery$getTenantsDataSetInvalidToken$3 = false;
                var20_24 = (Collection)$continuation.L$4;
                var9_11 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                roleStore = (RoutingContextRoleStore)$continuation.L$1;
                this = (TenantsAccountIssuesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl126:
                // 2 sources

                var20_24.add((TenantDTO)v5);
                ** GOTO lbl99
            }
        }
        var23_25 = (List)destination$iv$iv;
        return new TenantsDTO(var23_25);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getTenantsDataSetNotPublishing(RoutingContextRoleStore var1_1, Continuation<? super TenantsDTO> $completion) {
        if (!($completion instanceof getTenantsDataSetNotPublishing.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ TenantsAccountIssuesQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantsAccountIssuesQuery.access$getTenantsDataSetNotPublishing(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var18_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = roleStore;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAll((Continuation)$continuation);
                if (v0 == var18_5) {
                    return var18_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                roleStore = (RoutingContextRoleStore)$continuation.L$1;
                this = (TenantsAccountIssuesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                $this$filter$iv = (Iterable)v0;
                $i$f$filter = false;
                var5_8 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                var8_11 = $this$filterTo$iv$iv.iterator();
lbl30:
                // 3 sources

                while (var8_11.hasNext()) {
                    element$iv$iv = var8_11.next();
                    tenant = (Tenant)element$iv$iv;
                    $i$a$-filter-TenantsAccountIssuesQuery$getTenantsDataSetNotPublishing$2 = false;
                    var12_15 = tenant.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)var12_15, (String)"getId(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = roleStore;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var8_11;
                    $continuation.L$4 = element$iv$iv;
                    $continuation.label = 2;
                    v1 = this.configDao.forTenant(var12_15).readConfig(Reflection.getOrCreateKotlinClass(TenantUsageConfig.class), (Continuation)$continuation);
                    if (v1 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl58
                }
                break;
            }
            case 2: {
                $i$f$filter = false;
                $i$f$filterTo = false;
                $i$a$-filter-TenantsAccountIssuesQuery$getTenantsDataSetNotPublishing$2 = false;
                element$iv$iv = $continuation.L$4;
                var8_11 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                roleStore = (RoutingContextRoleStore)$continuation.L$1;
                this = (TenantsAccountIssuesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl58:
                // 2 sources

                if (!((usage = (TenantUsageConfig)v1).getTotalInactiveDestinationCount() > 0)) ** GOTO lbl30
                destination$iv$iv.add(element$iv$iv);
                ** GOTO lbl30
            }
        }
        $this$map$iv = (List)destination$iv$iv;
        $i$f$map = false;
        $this$filterTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $i$f$mapTo = false;
        var8_11 = $this$mapTo$iv$iv.iterator();
lbl68:
        // 2 sources

        while (var8_11.hasNext()) {
            item$iv$iv = var8_11.next();
            tenant = (Tenant)item$iv$iv;
            var14_17 = destination$iv$iv;
            $i$a$-map-TenantsAccountIssuesQuery$getTenantsDataSetNotPublishing$3 = false;
            $continuation.L$0 = this;
            $continuation.L$1 = roleStore;
            $continuation.L$2 = destination$iv$iv;
            $continuation.L$3 = var8_11;
            $continuation.L$4 = var14_17;
            $continuation.label = 3;
            v2 = this.getTenant(tenant, roleStore, (Continuation<? super TenantDTO>)$continuation);
            if (v2 == var18_5) {
                return var18_5;
            }
            ** GOTO lbl95
        }
        {
            break;
            case 3: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-TenantsAccountIssuesQuery$getTenantsDataSetNotPublishing$3 = false;
                var14_17 = (Collection)$continuation.L$4;
                var8_11 = (Iterator)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                roleStore = (RoutingContextRoleStore)$continuation.L$1;
                this = (TenantsAccountIssuesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl95:
                // 2 sources

                var14_17.add((TenantDTO)v2);
                ** GOTO lbl68
            }
        }
        var17_18 = (List)destination$iv$iv;
        return new TenantsDTO(var17_18);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getTenantsDataSetNotReceiving(RoutingContextRoleStore var1_1, Continuation<? super TenantsDTO> $completion) {
        if (!($completion instanceof getTenantsDataSetNotReceiving.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ TenantsAccountIssuesQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantsAccountIssuesQuery.access$getTenantsDataSetNotReceiving(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var18_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = roleStore;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAll((Continuation)$continuation);
                if (v0 == var18_5) {
                    return var18_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                roleStore = (RoutingContextRoleStore)$continuation.L$1;
                this = (TenantsAccountIssuesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                $this$filter$iv = (Iterable)v0;
                $i$f$filter = false;
                var5_8 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                var8_11 = $this$filterTo$iv$iv.iterator();
lbl30:
                // 3 sources

                while (var8_11.hasNext()) {
                    element$iv$iv = var8_11.next();
                    tenant = (Tenant)element$iv$iv;
                    $i$a$-filter-TenantsAccountIssuesQuery$getTenantsDataSetNotReceiving$2 = false;
                    var12_15 = tenant.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)var12_15, (String)"getId(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = roleStore;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var8_11;
                    $continuation.L$4 = element$iv$iv;
                    $continuation.label = 2;
                    v1 = this.configDao.forTenant(var12_15).readConfig(Reflection.getOrCreateKotlinClass(TenantUsageConfig.class), (Continuation)$continuation);
                    if (v1 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl58
                }
                break;
            }
            case 2: {
                $i$f$filter = false;
                $i$f$filterTo = false;
                $i$a$-filter-TenantsAccountIssuesQuery$getTenantsDataSetNotReceiving$2 = false;
                element$iv$iv = $continuation.L$4;
                var8_11 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                roleStore = (RoutingContextRoleStore)$continuation.L$1;
                this = (TenantsAccountIssuesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl58:
                // 2 sources

                if (!((usage = (TenantUsageConfig)v1).getTotalDataSources() != usage.getTotalActiveSourceCount())) ** GOTO lbl30
                destination$iv$iv.add(element$iv$iv);
                ** GOTO lbl30
            }
        }
        $this$map$iv = (List)destination$iv$iv;
        $i$f$map = false;
        $this$filterTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $i$f$mapTo = false;
        var8_11 = $this$mapTo$iv$iv.iterator();
lbl68:
        // 2 sources

        while (var8_11.hasNext()) {
            item$iv$iv = var8_11.next();
            tenant = (Tenant)item$iv$iv;
            var14_17 = destination$iv$iv;
            $i$a$-map-TenantsAccountIssuesQuery$getTenantsDataSetNotReceiving$3 = false;
            $continuation.L$0 = this;
            $continuation.L$1 = roleStore;
            $continuation.L$2 = destination$iv$iv;
            $continuation.L$3 = var8_11;
            $continuation.L$4 = var14_17;
            $continuation.label = 3;
            v2 = this.getTenant(tenant, roleStore, (Continuation<? super TenantDTO>)$continuation);
            if (v2 == var18_5) {
                return var18_5;
            }
            ** GOTO lbl95
        }
        {
            break;
            case 3: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-TenantsAccountIssuesQuery$getTenantsDataSetNotReceiving$3 = false;
                var14_17 = (Collection)$continuation.L$4;
                var8_11 = (Iterator)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                roleStore = (RoutingContextRoleStore)$continuation.L$1;
                this = (TenantsAccountIssuesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl95:
                // 2 sources

                var14_17.add((TenantDTO)v2);
                ** GOTO lbl68
            }
        }
        var17_18 = (List)destination$iv$iv;
        return new TenantsDTO(var17_18);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getTenant(Tenant var1_1, RoutingContextRoleStore var2_2, Continuation<? super TenantDTO> $completion) {
        if (!($completion instanceof getTenant.1)) ** GOTO lbl-1000
        var15_4 = $completion;
        if ((var15_4.label & -2147483648) != 0) {
            var15_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int I$0;
                boolean Z$0;
                boolean Z$1;
                boolean Z$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantsAccountIssuesQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantsAccountIssuesQuery.access$getTenant(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var26_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getId(...)");
                v1 = tenant.getName();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getName(...)");
                var10_7 = null;
                var9_8 = null;
                var8_9 = null;
                var7_10 = tenant.getCanPartnerManage();
                var6_11 = tenant.getStatus();
                var5_12 = v1;
                var4_13 = v0;
                v2 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"getId(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = roleStore;
                $continuation.L$3 = var4_13;
                $continuation.L$4 = var5_12;
                $continuation.I$0 = var6_11;
                $continuation.Z$0 = var7_10;
                $continuation.label = 1;
                v3 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.MANAGE, (String)v2, (RoleStore)((RoleStore)roleStore), (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                if (v3 == var26_6) {
                    return var26_6;
                }
                ** GOTO lbl50
            }
            case 1: {
                var7_10 = $continuation.Z$0;
                var6_11 = $continuation.I$0;
                var10_7 = null;
                var9_8 = null;
                var8_9 = null;
                var5_12 = (String)$continuation.L$4;
                var4_13 = (String)$continuation.L$3;
                roleStore = (RoutingContextRoleStore)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (TenantsAccountIssuesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl50:
                // 2 sources

                var11_14 = v3;
                var11_15 = (Boolean)var11_14;
                v4 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getId(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = roleStore;
                $continuation.L$3 = var4_13;
                $continuation.L$4 = var5_12;
                $continuation.I$0 = var6_11;
                $continuation.Z$0 = var7_10;
                $continuation.Z$1 = var11_15;
                $continuation.label = 2;
                v5 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.VIEW, (String)v4, (RoleStore)((RoleStore)roleStore), (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                if (v5 == var26_6) {
                    return var26_6;
                }
                ** GOTO lbl81
            }
            case 2: {
                var11_15 = $continuation.Z$1;
                var7_10 = $continuation.Z$0;
                var6_11 = $continuation.I$0;
                var10_7 = null;
                var9_8 = null;
                var8_9 = null;
                var5_12 = (String)$continuation.L$4;
                var4_13 = (String)$continuation.L$3;
                roleStore = (RoutingContextRoleStore)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (TenantsAccountIssuesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl81:
                // 2 sources

                var12_16 = v5;
                var12_17 = (Boolean)var12_16;
                v6 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"getId(...)");
                $continuation.L$0 = var4_13;
                $continuation.L$1 = var5_12;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.I$0 = var6_11;
                $continuation.Z$0 = var7_10;
                $continuation.Z$1 = var11_15;
                $continuation.Z$2 = var12_17;
                $continuation.label = 3;
                v7 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.ADMIN, (String)v6, (RoleStore)((RoleStore)roleStore), (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                if (v7 == var26_6) {
                    return var26_6;
                }
                ** GOTO lbl111
            }
            case 3: {
                var12_17 = $continuation.Z$2;
                var11_15 = $continuation.Z$1;
                var7_10 = $continuation.Z$0;
                var6_11 = $continuation.I$0;
                var10_7 = null;
                var9_8 = null;
                var8_9 = null;
                var5_12 = (String)$continuation.L$1;
                var4_13 = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl111:
                // 2 sources

                var13_18 = v7;
                var16_19 = (Boolean)var13_18;
                var17_20 = var12_17;
                var18_21 = var11_15;
                var19_22 = var10_7;
                var20_23 = var9_8;
                var21_24 = var8_9;
                var22_25 = var7_10;
                var23_26 = var6_11;
                var24_27 = var5_12;
                var25_28 = var4_13;
                return new TenantDTO(var25_28, var24_27, var23_26, var22_25 != false, var21_24, var20_23, var19_22, var18_21 != false, var17_20 != false, var16_19 != false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<TenantsDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$getTenantsAccountIssues(TenantsAccountIssuesQuery $this, DataFetchingEnvironment env, Continuation $completion) {
        return $this.getTenantsAccountIssues(env, (Continuation<? super TenantsDTO>)$completion);
    }

    public static final /* synthetic */ Object access$getTenantsDomainSetupIncomplete(TenantsAccountIssuesQuery $this, RoutingContextRoleStore roleStore, Continuation $completion) {
        return $this.getTenantsDomainSetupIncomplete(roleStore, (Continuation<? super TenantsDTO>)$completion);
    }

    public static final /* synthetic */ Object access$getTenantsDataSetInvalidToken(TenantsAccountIssuesQuery $this, RoutingContextRoleStore roleStore, Continuation $completion) {
        return $this.getTenantsDataSetInvalidToken(roleStore, (Continuation<? super TenantsDTO>)$completion);
    }

    public static final /* synthetic */ Object access$getTenantsDataSetNotPublishing(TenantsAccountIssuesQuery $this, RoutingContextRoleStore roleStore, Continuation $completion) {
        return $this.getTenantsDataSetNotPublishing(roleStore, (Continuation<? super TenantsDTO>)$completion);
    }

    public static final /* synthetic */ Object access$getTenantsDataSetNotReceiving(TenantsAccountIssuesQuery $this, RoutingContextRoleStore roleStore, Continuation $completion) {
        return $this.getTenantsDataSetNotReceiving(roleStore, (Continuation<? super TenantsDTO>)$completion);
    }

    public static final /* synthetic */ Object access$getTenant(TenantsAccountIssuesQuery $this, Tenant tenant, RoutingContextRoleStore roleStore, Continuation $completion) {
        return $this.getTenant(tenant, roleStore, (Continuation<? super TenantDTO>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[TenantsAccountIssueTypeDTO.values().length];
            try {
                nArray[TenantsAccountIssueTypeDTO.DOMAIN_SETUP_INCOMPLETE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[TenantsAccountIssueTypeDTO.DATASET_NOT_RECEIVING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[TenantsAccountIssueTypeDTO.DATASET_NOT_PUBLISHING.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[TenantsAccountIssueTypeDTO.DATASET_INVALID_TOKEN.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

