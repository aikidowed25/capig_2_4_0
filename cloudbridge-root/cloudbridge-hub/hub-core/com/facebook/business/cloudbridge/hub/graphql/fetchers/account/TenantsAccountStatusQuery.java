/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus
 *  com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao
 *  com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.datamodels.healthcheck.DataSetHealthCheck
 *  com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckRuleName
 *  com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckStatus
 *  com.facebook.business.cloudbridge.datamodels.partner.PartnerUsage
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
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus;
import com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao;
import com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.datamodels.healthcheck.DataSetHealthCheck;
import com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckRuleName;
import com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckStatus;
import com.facebook.business.cloudbridge.datamodels.partner.PartnerUsage;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantsAccountStatusByPixelDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantsAccountStatusDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsAccountStatusQuery;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.Collection;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0019\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\u000e\u0010\u0011\u001a\u00020\u0003H\u0082@\u00a2\u0006\u0002\u0010\u0012R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsAccountStatusQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantsAccountStatusDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "partnerUsageDbDao", "Lcom/facebook/business/cloudbridge/dao/partner/PartnerUsageDbDao;", "dataSetHealthCheckDbDao", "Lcom/facebook/business/cloudbridge/dao/dataset/DataSetHealthCheckDbDao;", "tenantDbDaoCache", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoCacheWrapper;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/dao/partner/PartnerUsageDbDao;Lcom/facebook/business/cloudbridge/dao/dataset/DataSetHealthCheckDbDao;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoCacheWrapper;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getTenantsAccountStatusDTO", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTenantsAccountStatusQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TenantsAccountStatusQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsAccountStatusQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n1782#2,4:53\n1782#2,4:57\n*S KotlinDebug\n*F\n+ 1 TenantsAccountStatusQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsAccountStatusQuery\n*L\n31#1:53,4\n38#1:57,4\n*E\n"})
public final class TenantsAccountStatusQuery
implements DataFetcher<CompletionStage<TenantsAccountStatusDTO>> {
    @NotNull
    private final PartnerUsageDbDao partnerUsageDbDao;
    @NotNull
    private final DataSetHealthCheckDbDao dataSetHealthCheckDbDao;
    @NotNull
    private final TenantDbDaoCacheWrapper tenantDbDaoCache;
    @NotNull
    private final DataFetcher<CompletionStage<TenantsAccountStatusDTO>> fetcher;

    @Inject
    public TenantsAccountStatusQuery(@NotNull CloudBridgeScopes scopes, @NotNull PartnerUsageDbDao partnerUsageDbDao, @NotNull DataSetHealthCheckDbDao dataSetHealthCheckDbDao, @NotNull TenantDbDaoCacheWrapper tenantDbDaoCache) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)partnerUsageDbDao, (String)"partnerUsageDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSetHealthCheckDbDao, (String)"dataSetHealthCheckDbDao");
        Intrinsics.checkNotNullParameter((Object)tenantDbDaoCache, (String)"tenantDbDaoCache");
        this.partnerUsageDbDao = partnerUsageDbDao;
        this.dataSetHealthCheckDbDao = dataSetHealthCheckDbDao;
        this.tenantDbDaoCache = tenantDbDaoCache;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super TenantsAccountStatusDTO>, Object>(this, null){
            int label;
            final /* synthetic */ TenantsAccountStatusQuery this$0;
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
                        Object object3 = TenantsAccountStatusQuery.access$getTenantsAccountStatusDTO(this.this$0, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super TenantsAccountStatusDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object getTenantsAccountStatusDTO(Continuation<? super TenantsAccountStatusDTO> $completion) {
        if (!($completion instanceof getTenantsAccountStatusDTO.1)) ** GOTO lbl-1000
        var15_2 = $completion;
        if ((var15_2.label & -2147483648) != 0) {
            var15_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                int I$0;
                int I$1;
                int I$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantsAccountStatusQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantsAccountStatusQuery.access$getTenantsAccountStatusDTO(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var21_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.partnerUsageDbDao.get("capig-partner-id", (Continuation)$continuation);
                if (v0 == var21_4) {
                    return var21_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (TenantsAccountStatusQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                partnerUsage = (PartnerUsage)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = partnerUsage;
                $continuation.label = 2;
                v1 = this.tenantDbDaoCache.getAllFast((Continuation)$continuation);
                if (v1 == var21_4) {
                    return var21_4;
                }
                ** GOTO lbl35
            }
            case 2: {
                partnerUsage = (PartnerUsage)$continuation.L$1;
                this = (TenantsAccountStatusQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                $this$count$iv = (Iterable)v1;
                $i$f$count = false;
                if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                    v2 = 0;
                } else {
                    count$iv = 0;
                    for (T element$iv : $this$count$iv) {
                        t = (Tenant)element$iv;
                        $i$a$-count-TenantsAccountStatusQuery$getTenantsAccountStatusDTO$2 = false;
                        if (!(t.getStatus() == TenantStatus.ACTIVE.status && t.getIngressDomains().isEmpty() != false) || ++count$iv >= 0) continue;
                        CollectionsKt.throwCountOverflow();
                    }
                    v2 = count$iv;
                }
                v3 = partnerUsage;
                v4 = v3 != null ? v3.getDataSetsNotPublishingToMeta() : null;
                v5 = partnerUsage;
                v6 = v5 != null ? v5.getDataSetsNotPublishingToCloudBridge() : null;
                var12_13 = v6 == null ? 0 : v6;
                var11_14 = v4 == null ? 0 : v4;
                var10_15 = v2;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.I$0 = var10_15;
                $continuation.I$1 = var11_14;
                $continuation.I$2 = var12_13;
                $continuation.label = 3;
                v7 = this.dataSetHealthCheckDbDao.getAll((Continuation)$continuation);
                if (v7 == var21_4) {
                    return var21_4;
                }
                ** GOTO lbl71
            }
            case 3: {
                var12_13 = $continuation.I$2;
                var11_14 = $continuation.I$1;
                var10_15 = $continuation.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl71:
                // 2 sources

                var13_16 = v7;
                $this$count$iv = (Iterable)var13_16;
                $i$f$count = false;
                if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                    v8 = 0;
                } else {
                    count$iv = 0;
                    for (T element$iv : $this$count$iv) {
                        d = (DataSetHealthCheck)element$iv;
                        $i$a$-count-TenantsAccountStatusQuery$getTenantsAccountStatusDTO$3 = false;
                        if (!(d.getRuleName() == HealthCheckRuleName.ACCESS_TOKEN_RULE && d.getStatus() == HealthCheckStatus.FAIL) || ++count$iv >= 0) continue;
                        CollectionsKt.throwCountOverflow();
                    }
                    v8 = count$iv;
                }
                var16_18 = var13_17 = v8;
                var17_19 = var12_13;
                var18_20 = var11_14;
                var19_21 = new TenantsAccountStatusByPixelDTO(var18_20, var17_19, var16_18);
                var20_22 = var10_15;
                return new TenantsAccountStatusDTO(var20_22, var19_21);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<TenantsAccountStatusDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$getTenantsAccountStatusDTO(TenantsAccountStatusQuery $this, Continuation $completion) {
        return $this.getTenantsAccountStatusDTO((Continuation<? super TenantsAccountStatusDTO>)$completion);
    }
}

