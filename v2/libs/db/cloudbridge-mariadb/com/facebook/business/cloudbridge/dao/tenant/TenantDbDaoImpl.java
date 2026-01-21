/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.filters.FilterObject
 *  com.facebook.business.cloudbridge.dao.filters.FilterParam
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantEntityUtilKt
 *  com.facebook.business.cloudbridge.datamodels.dataset.DataSet
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant_
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  io.micrometer.core.instrument.Timer$Sample
 *  jakarta.persistence.criteria.CriteriaQuery
 *  jakarta.persistence.criteria.Expression
 *  jakarta.persistence.criteria.Order
 *  jakarta.persistence.criteria.Predicate
 *  jakarta.persistence.criteria.Selection
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.hibernate.CacheMode
 *  org.hibernate.Filter
 *  org.hibernate.Session
 *  org.hibernate.SessionFactory
 *  org.hibernate.query.Query
 *  org.hibernate.query.criteria.HibernateCriteriaBuilder
 *  org.hibernate.query.criteria.JpaCriteriaQuery
 *  org.hibernate.query.criteria.JpaOrder
 *  org.hibernate.query.criteria.JpaPath
 *  org.hibernate.query.criteria.JpaRoot
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dao.tenant;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.DbDaoImpl;
import com.facebook.business.cloudbridge.dao.filters.FilterObject;
import com.facebook.business.cloudbridge.dao.filters.FilterParam;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantEntityUtilKt;
import com.facebook.business.cloudbridge.datamodels.dataset.DataSet;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant_;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import io.micrometer.core.instrument.Timer;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Order;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Selection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.hibernate.CacheMode;
import org.hibernate.Filter;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;
import org.hibernate.query.criteria.JpaCriteriaQuery;
import org.hibernate.query.criteria.JpaOrder;
import org.hibernate.query.criteria.JpaPath;
import org.hibernate.query.criteria.JpaRoot;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0096@\u00a2\u0006\u0002\u0010\u0011JF\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010\u001eJ8\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u001f2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010\u00192\b\u0010!\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010\"J\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013H\u0096@\u00a2\u0006\u0002\u0010$J\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0096@\u00a2\u0006\u0002\u0010$J\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013H\u0096@\u00a2\u0006\u0002\u0010$J'\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190\u00132\u0006\u0010'\u001a\u00020(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001dH\u0002\u00a2\u0006\u0002\u0010*JH\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010'\u001a\u00020(2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010-\u001a\u00020\u0019H\u0096@\u00a2\u0006\u0002\u0010.J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010'\u001a\u00020(2\u0006\u0010-\u001a\u00020\u0019H\u0002J\u0018\u00100\u001a\u0002012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0096@\u00a2\u0006\u0002\u0010.R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00062"}, d2={"Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/DbDaoImpl;", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "sessionFactory", "Lorg/hibernate/SessionFactory;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lorg/hibernate/SessionFactory;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "getAllPartnerAllowedTenantIdsTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "getAllTenantIdsTracker", "delete", "", "dbObject", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAfterCursor", "", "Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "offset", "", "limit", "order", "", "sort", "filter", "canPartnerManage", "", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "lastEvaluatedKey", "tenantNameFilter", "(ILjava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllPartnerAllowedTenantIds", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllPartnerAllowedTenants", "getAllTenantIds", "session", "Lorg/hibernate/Session;", "canPartnerManageFilter", "(Lorg/hibernate/Session;Ljava/lang/Boolean;)Ljava/util/List;", "getPageInternal", "getTenantsByName", "name", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantsByNameInternal", "getTotalCount", "", "signals.cloudbridge.v2.libs.db.cloudbridge-mariadb.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTenantDbDaoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TenantDbDaoImpl.kt\ncom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 4 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,237:1\n1557#2:238\n1628#2,3:239\n59#3,2:242\n61#3:247\n62#3,2:249\n66#3:252\n59#3,2:253\n61#3:258\n62#3,2:260\n66#3:263\n55#4,3:244\n59#4:251\n55#4,3:255\n59#4:262\n1#5:248\n1#5:259\n*S KotlinDebug\n*F\n+ 1 TenantDbDaoImpl.kt\ncom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoImpl\n*L\n66#1:238\n66#1:239,3\n73#1:242,2\n73#1:247\n73#1:249,2\n73#1:252\n84#1:253,2\n84#1:258\n84#1:260,2\n84#1:263\n73#1:244,3\n73#1:251\n84#1:255,3\n84#1:262\n73#1:248\n84#1:259\n*E\n"})
public final class TenantDbDaoImpl
extends DbDaoImpl<Tenant>
implements TenantDbDao {
    @NotNull
    private final SessionFactory sessionFactory;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final CloudbridgeMetricsTracker getAllPartnerAllowedTenantIdsTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getAllTenantIdsTracker;

    @Inject
    public TenantDbDaoImpl(@NotNull SessionFactory sessionFactory, @NotNull CloudbridgeMetrics metrics, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)sessionFactory, (String)"sessionFactory");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        super(sessionFactory, metrics, scopes);
        this.sessionFactory = sessionFactory;
        this.scopes = scopes;
        this.getAllPartnerAllowedTenantIdsTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"tenant_access_dao_getAllPartnerAllowedTenantIds", (boolean)false, (int)2, null);
        this.getAllTenantIdsTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"tenant_access_dao_getAllTenantIds", (boolean)false, (int)2, null);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getTotalCount(@Nullable String var1_1, @NotNull Continuation<? super Long> $completion) {
        if (!($completion instanceof getTotalCount.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantDbDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTotalCount(null, (Continuation<? super Long>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<Long>(this, (String)filter){
                    final /* synthetic */ TenantDbDaoImpl this$0;
                    final /* synthetic */ String $filter;
                    {
                        this.this$0 = $receiver;
                        this.$filter = $filter;
                        super(0);
                    }

                    public final Long invoke() {
                        return (Long)TenantDbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> getTotalCount.2.invoke$lambda$0(this.$filter, arg_0));
                    }

                    private static final Long invoke$lambda$0(String $filter, Session it) {
                        HibernateCriteriaBuilder criteriaBuilder = it.getCriteriaBuilder();
                        JpaCriteriaQuery criteriaQuery = criteriaBuilder.createQuery(Long.TYPE);
                        JpaRoot rootCount = criteriaQuery.from(Tenant.class);
                        Predicate[] predicateArray = (Predicate[])$filter;
                        if (!(predicateArray == null || StringsKt.isBlank((CharSequence)predicateArray))) {
                            predicateArray = new Predicate[]{criteriaBuilder.like((Expression)rootCount.get("name"), (Expression)criteriaBuilder.literal((Object)("%" + $filter + "%")))};
                            criteriaQuery.where(predicateArray);
                        }
                        criteriaQuery.select((Selection)criteriaBuilder.count((Expression)rootCount));
                        Query query = it.createQuery((CriteriaQuery)criteriaQuery);
                        return (Long)query.getSingleResult();
                    }
                }, (Continuation)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"runBlocking(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object delete(@NotNull Tenant dbObject, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.scopes.runBlocking((Function0)new Function0<Unit>(this, dbObject){
            final /* synthetic */ TenantDbDaoImpl this$0;
            final /* synthetic */ Tenant $dbObject;
            {
                this.this$0 = $receiver;
                this.$dbObject = $dbObject;
                super(0);
            }

            public final void invoke() {
                TenantDbDaoImpl.access$getSessionFactory$p(this.this$0).inTransaction(arg_0 -> delete.2.invoke$lambda$2(this.$dbObject, arg_0));
            }

            private static final void invoke$lambda$2(Tenant $dbObject, Session it) {
                List list = $dbObject.getDataSets();
                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getDataSets(...)");
                Iterable $this$forEach$iv = list;
                boolean $i$f$forEach = false;
                for (T element$iv : $this$forEach$iv) {
                    DataSet d = (DataSet)element$iv;
                    boolean bl = false;
                    it.remove((Object)d);
                }
                List list2 = $dbObject.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)list2, (String)"getIngressDomains(...)");
                $this$forEach$iv = list2;
                $i$f$forEach = false;
                for (T element$iv : $this$forEach$iv) {
                    TenantIngressDomain i = (TenantIngressDomain)element$iv;
                    boolean bl = false;
                    it.remove((Object)i);
                }
                it.remove((Object)$dbObject);
            }
        }, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getAllPartnerAllowedTenants(@NotNull Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>> $completion) {
        if (!($completion instanceof getAllPartnerAllowedTenants.1)) ** GOTO lbl-1000
        var14_2 = $completion;
        if ((var14_2.label & -2147483648) != 0) {
            var14_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantDbDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAllPartnerAllowedTenants((Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                filters = CollectionsKt.listOf((Object)new FilterObject("allPartnerAllowedTenants", CollectionsKt.listOf((Object)new FilterParam("canPartnerManage", (Object)Boxing.boxBoolean((boolean)true)))));
                $continuation.label = 1;
                v0 = this.get(filters, $continuation);
                if (v0 == var15_4) {
                    return var15_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl21:
                // 2 sources

                $this$map$iv = (Iterable)v0;
                $i$f$map = false;
                var5_8 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var10_13 = (Tenant)item$iv$iv;
                    var12_15 = destination$iv$iv;
                    $i$a$-map-TenantDbDaoImpl$getAllPartnerAllowedTenants$2 = false;
                    var12_15.add(TenantEntityUtilKt.toTenant((Tenant)it));
                }
                return (List)destination$iv$iv;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object getAllPartnerAllowedTenantIds(@NotNull Continuation<? super List<String>> $completion) {
        if (!($completion instanceof getAllPartnerAllowedTenantIds.1)) ** GOTO lbl-1000
        var15_2 = $completion;
        if ((var15_2.label & -2147483648) != 0) {
            var15_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantDbDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAllPartnerAllowedTenantIds((Continuation<? super List<String>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getAllPartnerAllowedTenantIdsTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var8_15 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var8_15 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-TenantDbDaoImpl$getAllPartnerAllowedTenantIds$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<List<? extends String>>(this){
                    final /* synthetic */ TenantDbDaoImpl this$0;
                    {
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final List<String> invoke() {
                        return (List)TenantDbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> getAllPartnerAllowedTenantIds.2.1.invoke$lambda$0(this.this$0, arg_0));
                    }

                    private static final List invoke$lambda$0(TenantDbDaoImpl this$0, Session session) {
                        Intrinsics.checkNotNull((Object)session);
                        return TenantDbDaoImpl.access$getAllTenantIds(this$0, session, true);
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var16_4) goto lbl37
lbl36:
                // 1 sources

                return var16_4;
lbl37:
                // 1 sources

                ** GOTO lbl53
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-TenantDbDaoImpl$getAllPartnerAllowedTenantIds$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl53:
                    // 2 sources

                    var9_16 = Result.constructor-impl((Object)((List)v0));
                    {
                        catch (Throwable var10_19) {
                            var9_16 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var10_19));
                        }
                    }
                    var8_15 /* !! */  = var9_16;
                    if (Result.exceptionOrNull-impl((Object)var8_15 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var8_15 /* !! */ );
                    var13_25 /* !! */  = var8_15 /* !! */ ;
                    v1 = var13_25 /* !! */ ;
                    ** GOTO lbl88
                }
                catch (Throwable var13_26) {
                    throw var13_26;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-TenantDbDaoImpl$getAllPartnerAllowedTenantIds$2 = false;
        $continuation.label = 2;
        v2 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v2 == var16_4) {
            return var16_4;
        }
        ** GOTO lbl85
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-TenantDbDaoImpl$getAllPartnerAllowedTenantIds$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl85:
                // 2 sources

                v1 = (List)v2;
lbl88:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"track(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object getAllTenantIds(@NotNull Continuation<? super List<String>> $completion) {
        if (!($completion instanceof getAllTenantIds.1)) ** GOTO lbl-1000
        var15_2 = $completion;
        if ((var15_2.label & -2147483648) != 0) {
            var15_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantDbDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAllTenantIds((Continuation<? super List<String>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getAllTenantIdsTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var8_15 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var8_15 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-TenantDbDaoImpl$getAllTenantIds$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<List<? extends String>>(this){
                    final /* synthetic */ TenantDbDaoImpl this$0;
                    {
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final List<String> invoke() {
                        return (List)TenantDbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> getAllTenantIds.2.1.invoke$lambda$0(this.this$0, arg_0));
                    }

                    private static final List invoke$lambda$0(TenantDbDaoImpl this$0, Session session) {
                        Intrinsics.checkNotNull((Object)session);
                        return TenantDbDaoImpl.getAllTenantIds$default(this$0, session, null, 2, null);
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var16_4) goto lbl37
lbl36:
                // 1 sources

                return var16_4;
lbl37:
                // 1 sources

                ** GOTO lbl52
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-TenantDbDaoImpl$getAllTenantIds$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    var9_16 = Result.constructor-impl((Object)((List)v0));
                    {
                        catch (Throwable var10_19) {
                            var9_16 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var10_19));
                        }
                    }
                    var8_15 /* !! */  = var9_16;
                    if (Result.exceptionOrNull-impl((Object)var8_15 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var8_15 /* !! */ );
                    var13_25 /* !! */  = var8_15 /* !! */ ;
                    v1 = var13_25 /* !! */ ;
                    ** GOTO lbl86
                }
                catch (Throwable var13_26) {
                    throw var13_26;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-TenantDbDaoImpl$getAllTenantIds$2 = false;
        $continuation.label = 2;
        v2 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v2 == var16_4) {
            return var16_4;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-TenantDbDaoImpl$getAllTenantIds$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl84:
                // 2 sources

                v1 = (List)v2;
lbl86:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"track(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final List<String> getAllTenantIds(Session session, Boolean canPartnerManageFilter) {
        HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
        JpaCriteriaQuery criteriaQuery = criteriaBuilder.createQuery(String.class);
        JpaRoot tenantPath = criteriaQuery.from(Tenant.class);
        JpaPath tenantIdPath = tenantPath.get(Tenant_.id);
        criteriaQuery.select((Selection)tenantIdPath);
        if (canPartnerManageFilter != null) {
            JpaPath tenantCanPartnerManagePath = tenantPath.get(Tenant_.canPartnerManage);
            Predicate[] predicateArray = new Predicate[]{criteriaBuilder.equal((Expression)tenantCanPartnerManagePath, (Object)canPartnerManageFilter)};
            criteriaQuery.where(predicateArray);
        }
        List list = session.createQuery((CriteriaQuery)criteriaQuery).list();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"list(...)");
        return list;
    }

    static /* synthetic */ List getAllTenantIds$default(TenantDbDaoImpl tenantDbDaoImpl, Session session, Boolean bl, int n, Object object) {
        if ((n & 2) != 0) {
            bl = null;
        }
        return tenantDbDaoImpl.getAllTenantIds(session, bl);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getAfterCursor(int var1_1, int var2_2, @NotNull String var3_3, @NotNull String var4_4, @Nullable String var5_5, boolean var6_6, @NotNull Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>> $completion) {
        if (!($completion instanceof getAfterCursor.1)) ** GOTO lbl-1000
        var9_8 = $completion;
        if ((var9_8.label & -2147483648) != 0) {
            var9_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantDbDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAfterCursor(0, 0, null, null, null, false, (Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<List<? extends com.facebook.business.cloudbridge.datamodel.tenant.Tenant>>(this, (int)offset, (int)limit, (String)order, (String)sort, (String)filter, canPartnerManage != false){
                    final /* synthetic */ TenantDbDaoImpl this$0;
                    final /* synthetic */ int $offset;
                    final /* synthetic */ int $limit;
                    final /* synthetic */ String $order;
                    final /* synthetic */ String $sort;
                    final /* synthetic */ String $filter;
                    final /* synthetic */ boolean $canPartnerManage;
                    {
                        this.this$0 = $receiver;
                        this.$offset = $offset;
                        this.$limit = $limit;
                        this.$order = $order;
                        this.$sort = $sort;
                        this.$filter = $filter;
                        this.$canPartnerManage = $canPartnerManage;
                        super(0);
                    }

                    public final List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant> invoke() {
                        return (List)TenantDbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> getAfterCursor.2.invoke$lambda$1(this.this$0, this.$offset, this.$limit, this.$order, this.$sort, this.$filter, this.$canPartnerManage, arg_0));
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private static final List invoke$lambda$1(TenantDbDaoImpl this$0, int $offset, int $limit, String $order, String $sort, String $filter, boolean $canPartnerManage, Session it) {
                        void $this$mapTo$iv$iv;
                        it.setCacheMode(CacheMode.REFRESH);
                        Intrinsics.checkNotNull((Object)it);
                        Iterable $this$map$iv = TenantDbDaoImpl.access$getPageInternal(this$0, it, $offset, $limit, $order, $sort, $filter, $canPartnerManage);
                        boolean $i$f$map = false;
                        Iterable iterable = $this$map$iv;
                        Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        boolean $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            void it2;
                            Tenant tenant = (Tenant)item$iv$iv;
                            Collection collection = destination$iv$iv;
                            boolean bl = false;
                            collection.add(TenantEntityUtilKt.toTenant((Tenant)it2));
                        }
                        return (List)destination$iv$iv;
                    }
                }, (Continuation)$continuation);
                if (v0 == var10_10) {
                    return var10_10;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"runBlocking(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getAfterCursor(int var1_1, @Nullable String var2_2, @Nullable String var3_3, boolean var4_4, @NotNull Continuation<? super EntityPage<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>> $completion) {
        if (!($completion instanceof getAfterCursor.3)) ** GOTO lbl-1000
        var7_6 = $completion;
        if ((var7_6.label & -2147483648) != 0) {
            var7_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantDbDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAfterCursor(0, null, null, false, (Continuation<? super EntityPage<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<EntityPage<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>>(this, (String)tenantNameFilter, canPartnerManage != false, (String)lastEvaluatedKey, (int)limit){
                    final /* synthetic */ TenantDbDaoImpl this$0;
                    final /* synthetic */ String $tenantNameFilter;
                    final /* synthetic */ boolean $canPartnerManage;
                    final /* synthetic */ String $lastEvaluatedKey;
                    final /* synthetic */ int $limit;
                    {
                        this.this$0 = $receiver;
                        this.$tenantNameFilter = $tenantNameFilter;
                        this.$canPartnerManage = $canPartnerManage;
                        this.$lastEvaluatedKey = $lastEvaluatedKey;
                        this.$limit = $limit;
                        super(0);
                    }

                    public final EntityPage<com.facebook.business.cloudbridge.datamodel.tenant.Tenant> invoke() {
                        return (EntityPage)TenantDbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> getAfterCursor.4.invoke$lambda$1(this.$tenantNameFilter, this.$canPartnerManage, this.$lastEvaluatedKey, this.$limit, arg_0));
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private static final EntityPage invoke$lambda$1(String $tenantNameFilter, boolean $canPartnerManage, String $lastEvaluatedKey, int $limit, Session session) {
                        void $this$mapTo$iv$iv;
                        Object canPartnerManageFilter;
                        session.setCacheMode(CacheMode.REFRESH);
                        HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
                        JpaCriteriaQuery criteriaQuery = criteriaBuilder.createQuery(Tenant.class);
                        JpaRoot root = criteriaQuery.from(Tenant.class);
                        Predicate[] predicateArray = (Predicate[])$tenantNameFilter;
                        if (!(predicateArray == null || StringsKt.isBlank((CharSequence)predicateArray))) {
                            predicateArray = new Predicate[]{criteriaBuilder.like((Expression)root.get("name"), (Expression)criteriaBuilder.literal((Object)("%" + $tenantNameFilter + "%")))};
                            criteriaQuery.where(predicateArray);
                        }
                        if ($canPartnerManage) {
                            canPartnerManageFilter = session.enableFilter("allPartnerAllowedTenants");
                            canPartnerManageFilter.setParameter("canPartnerManage", (Object)true);
                        }
                        canPartnerManageFilter = new Order[]{criteriaBuilder.asc((Expression)root.get("id"))};
                        criteriaQuery.orderBy(canPartnerManageFilter);
                        canPartnerManageFilter = $lastEvaluatedKey;
                        if (!(canPartnerManageFilter == null || StringsKt.isBlank((CharSequence)canPartnerManageFilter))) {
                            canPartnerManageFilter = new Predicate[]{criteriaBuilder.greaterThan((Expression)root.get("id"), (Comparable)((Object)$lastEvaluatedKey))};
                            criteriaQuery.where((Predicate[])canPartnerManageFilter);
                        }
                        Query query = session.createQuery((CriteriaQuery)criteriaQuery).setMaxResults($limit);
                        List resultList = query.getResultList();
                        Intrinsics.checkNotNull((Object)resultList);
                        String nextCursor = !((Collection)resultList).isEmpty() ? ((Tenant)CollectionsKt.last((List)resultList)).getId() : null;
                        Iterable $this$map$iv = resultList;
                        boolean $i$f$map = false;
                        Iterable iterable = $this$map$iv;
                        Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        boolean $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            void it;
                            Tenant tenant = (Tenant)item$iv$iv;
                            Collection collection = destination$iv$iv;
                            boolean bl = false;
                            Intrinsics.checkNotNull((Object)it);
                            collection.add(TenantEntityUtilKt.toTenant((Tenant)it));
                        }
                        String string = nextCursor;
                        List list = (List)destination$iv$iv;
                        return new EntityPage(list, string);
                    }
                }, (Continuation)$continuation);
                if (v0 == var8_8) {
                    return var8_8;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"runBlocking(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final List<Tenant> getPageInternal(Session session, int offset, int limit, String order, String sort, String filter, boolean canPartnerManage) {
        JpaOrder jpaOrder;
        if (canPartnerManage) {
            Filter canPartnerManageFilter = session.enableFilter("allPartnerAllowedTenants");
            canPartnerManageFilter.setParameter("canPartnerManage", (Object)true);
        }
        HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
        JpaCriteriaQuery criteriaQuery = criteriaBuilder.createQuery(Tenant.class);
        JpaRoot root = criteriaQuery.from(Tenant.class);
        Predicate[] predicateArray = (Predicate[])filter;
        if (!(predicateArray == null || StringsKt.isBlank((CharSequence)predicateArray))) {
            predicateArray = new Predicate[]{criteriaBuilder.like((Expression)root.get("name"), (Expression)criteriaBuilder.literal((Object)("%" + filter + "%")))};
            criteriaQuery.where(predicateArray);
        }
        criteriaQuery.select((Selection)root);
        Object[] objectArray = new String[]{"ID", "name", "status"};
        Object[] availableSorter = objectArray;
        if (!ArraysKt.contains((Object[])availableSorter, (Object)order)) {
            throw new IllegalArgumentException("The input order should be chosen from \"ID\", \"name\", \"status\".");
        }
        if (StringsKt.equals((String)sort, (String)"asc", (boolean)true)) {
            jpaOrder = criteriaBuilder.asc((Expression)root.get(order), false);
        } else if (StringsKt.equals((String)sort, (String)"desc", (boolean)true)) {
            jpaOrder = criteriaBuilder.desc((Expression)root.get(order), false);
        } else {
            throw new IllegalArgumentException("The input sort should be either asc or desc.");
        }
        JpaOrder orderBy = jpaOrder;
        Order[] orderArray = new Order[]{orderBy};
        criteriaQuery.orderBy(orderArray);
        Query query = session.createQuery((CriteriaQuery)criteriaQuery).setFirstResult(offset).setMaxResults(limit);
        List list = query.getResultList();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getResultList(...)");
        return list;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getTenantsByName(@NotNull String var1_1, @NotNull Continuation<? super List<? extends Tenant>> $completion) {
        if (!($completion instanceof getTenantsByName.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantDbDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenantsByName(null, (Continuation<? super List<? extends Tenant>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<List<? extends Tenant>>(this, (String)name){
                    final /* synthetic */ TenantDbDaoImpl this$0;
                    final /* synthetic */ String $name;
                    {
                        this.this$0 = $receiver;
                        this.$name = $name;
                        super(0);
                    }

                    public final List<Tenant> invoke() {
                        return (List)TenantDbDaoImpl.access$getSessionFactory$p(this.this$0).fromSession(arg_0 -> getTenantsByName.2.invoke$lambda$0(this.this$0, this.$name, arg_0));
                    }

                    private static final List invoke$lambda$0(TenantDbDaoImpl this$0, String $name, Session it) {
                        it.setCacheMode(CacheMode.REFRESH);
                        Intrinsics.checkNotNull((Object)it);
                        return TenantDbDaoImpl.access$getTenantsByNameInternal(this$0, it, $name);
                    }
                }, (Continuation)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"runBlocking(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final List<Tenant> getTenantsByNameInternal(Session session, String name) {
        HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
        JpaCriteriaQuery criteriaQuery = criteriaBuilder.createQuery(Tenant.class);
        JpaRoot root = criteriaQuery.from(Tenant.class);
        Predicate[] predicateArray = new Predicate[]{criteriaBuilder.like((Expression)root.get("name"), (Expression)criteriaBuilder.literal((Object)name))};
        criteriaQuery.where(predicateArray);
        Query query = session.createQuery((CriteriaQuery)criteriaQuery);
        List list = query.getResultList();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getResultList(...)");
        return list;
    }

    public static final /* synthetic */ SessionFactory access$getSessionFactory$p(TenantDbDaoImpl $this) {
        return $this.sessionFactory;
    }

    public static final /* synthetic */ List access$getPageInternal(TenantDbDaoImpl $this, Session session, int offset, int limit, String order, String sort, String filter, boolean canPartnerManage) {
        return $this.getPageInternal(session, offset, limit, order, sort, filter, canPartnerManage);
    }

    public static final /* synthetic */ List access$getTenantsByNameInternal(TenantDbDaoImpl $this, Session session, String name) {
        return $this.getTenantsByNameInternal(session, name);
    }

    public static final /* synthetic */ List access$getAllTenantIds(TenantDbDaoImpl $this, Session session, Boolean canPartnerManageFilter) {
        return $this.getAllTenantIds(session, canPartnerManageFilter);
    }
}

