/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.DataSetAccessPatterns
 *  com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao
 *  com.facebook.business.cloudbridge.datamodels.healthcheck.DataSetHealthCheck
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSetSpecificConfigObject
 *  io.micrometer.core.instrument.Timer$Sample
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.dataset.health;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.access.DataSetAccessPatterns;
import com.facebook.business.cloudbridge.config.access.dataset.health.DataSetHealthCheckAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.dataset.health.DataSetHealthValue;
import com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao;
import com.facebook.business.cloudbridge.datamodels.healthcheck.DataSetHealthCheck;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSetSpecificConfigObject;
import io.micrometer.core.instrument.Timer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096@\u00a2\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096@\u00a2\u0006\u0002\u0010\u001bJ\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e*\b\u0012\u0004\u0012\u00020\u001d0\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/config/access/dataset/health/DataSetHealthCheckAccessDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/dataset/DataSetHealthCheckDbDao;", "dataSetAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/DataSetAccessPatterns;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/config/access/DataSetAccessPatterns;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "getAllForTenantTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "getAllTracker", "saveOrUpdateTracker", "getAll", "", "Lcom/facebook/business/cloudbridge/datamodels/healthcheck/DataSetHealthCheck;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllForTenant", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOrUpdate", "", "dbObject", "(Lcom/facebook/business/cloudbridge/datamodels/healthcheck/DataSetHealthCheck;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOrUpdateAll", "data", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unwrap", "Lcom/facebook/business/cloudbridge/config/access/dataset/health/DataSetHealthValue;", "Companion", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataSetHealthCheckAccessDaoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSetHealthCheckAccessDaoImpl.kt\ncom/facebook/business/cloudbridge/config/access/dataset/health/DataSetHealthCheckAccessDaoImpl\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n59#2,2:71\n61#2:76\n62#2,2:78\n66#2:81\n59#2,2:82\n61#2:87\n62#2,2:89\n66#2:92\n59#2,2:95\n61#2:100\n62#2,2:102\n66#2:105\n55#3,3:73\n59#3:80\n55#3,3:84\n59#3:91\n55#3,3:97\n59#3:104\n1#4:77\n1#4:88\n1#4:101\n1#4:116\n1863#5,2:93\n1611#5,9:106\n1863#5:115\n1864#5:117\n1620#5:118\n*S KotlinDebug\n*F\n+ 1 DataSetHealthCheckAccessDaoImpl.kt\ncom/facebook/business/cloudbridge/config/access/dataset/health/DataSetHealthCheckAccessDaoImpl\n*L\n26#1:71,2\n26#1:76\n26#1:78,2\n26#1:81\n37#1:82,2\n37#1:87\n37#1:89,2\n37#1:92\n57#1:95,2\n57#1:100\n57#1:102,2\n57#1:105\n26#1:73,3\n26#1:80\n37#1:84,3\n37#1:91\n57#1:97,3\n57#1:104\n26#1:77\n37#1:88\n57#1:101\n67#1:116\n51#1:93,2\n67#1:106,9\n67#1:115\n67#1:117\n67#1:118\n*E\n"})
public final class DataSetHealthCheckAccessDaoImpl
implements DataSetHealthCheckDbDao {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataSetAccessPatterns dataSetAccessPatterns;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final CloudbridgeMetricsTracker getAllTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getAllForTenantTracker;
    @NotNull
    private final CloudbridgeMetricsTracker saveOrUpdateTracker;
    private static final int MAX_RESULTS_GLOBAL = 50000;
    private static final int MAX_RESULTS_PER_TENANT = 20000;

    @Inject
    public DataSetHealthCheckAccessDaoImpl(@NotNull DataSetAccessPatterns dataSetAccessPatterns, @NotNull CloudbridgeMetrics metrics, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)dataSetAccessPatterns, (String)"dataSetAccessPatterns");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.dataSetAccessPatterns = dataSetAccessPatterns;
        this.scopes = scopes;
        this.getAllTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"dataset_health_access_dao_getAll", (boolean)false, (int)2, null);
        this.getAllForTenantTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"dataset_health_access_dao_getAllForTenant", (boolean)false, (int)2, null);
        this.saveOrUpdateTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"dataset_health_access_dao_saveOrUpdate", (boolean)false, (int)2, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object getAll(@NotNull Continuation<? super List<? extends DataSetHealthCheck>> $completion) {
        if (!($completion instanceof getAll.1)) ** GOTO lbl-1000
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
                final /* synthetic */ DataSetHealthCheckAccessDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAll((Continuation<? super List<? extends DataSetHealthCheck>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getAllTracker;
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
                $i$a$-track-DataSetHealthCheckAccessDaoImpl$getAll$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<List<? extends DataSetHealthCheck>>(this){
                    final /* synthetic */ DataSetHealthCheckAccessDaoImpl this$0;
                    {
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final List<DataSetHealthCheck> invoke() {
                        return DataSetHealthCheckAccessDaoImpl.access$unwrap(this.this$0, DataSetHealthCheckAccessDaoImpl.access$getDataSetAccessPatterns$p(this.this$0).loadAllDataSetConfigs(Reflection.getOrCreateKotlinClass(DataSetHealthValue.class), true, 50000));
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
                $i$a$-track-DataSetHealthCheckAccessDaoImpl$getAll$2 = false;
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
        $i$a$-track-DataSetHealthCheckAccessDaoImpl$getAll$2 = false;
        $continuation.label = 2;
        v2 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v2 == var16_4) {
            return var16_4;
        }
        ** GOTO lbl85
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DataSetHealthCheckAccessDaoImpl$getAll$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl85:
                // 2 sources

                v1 = (List)v2;
lbl88:
                // 2 sources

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
    public Object getAllForTenant(@NotNull String var1_1, @NotNull Continuation<? super List<? extends DataSetHealthCheck>> $completion) {
        if (!($completion instanceof getAllForTenant.1)) ** GOTO lbl-1000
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
                /* synthetic */ Object result;
                final /* synthetic */ DataSetHealthCheckAccessDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAllForTenant(null, (Continuation<? super List<? extends DataSetHealthCheck>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getAllForTenantTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var9_16 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var9_16 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-DataSetHealthCheckAccessDaoImpl$getAllForTenant$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<List<? extends DataSetHealthCheck>>(this, (String)tenantId){
                    final /* synthetic */ DataSetHealthCheckAccessDaoImpl this$0;
                    final /* synthetic */ String $tenantId;
                    {
                        this.this$0 = $receiver;
                        this.$tenantId = $tenantId;
                        super(0);
                    }

                    public final List<DataSetHealthCheck> invoke() {
                        return DataSetHealthCheckAccessDaoImpl.access$unwrap(this.this$0, DataSetHealthCheckAccessDaoImpl.access$getDataSetAccessPatterns$p(this.this$0).loadAllDataSetConfigs(Reflection.getOrCreateKotlinClass(DataSetHealthValue.class), this.$tenantId, true, 20000));
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var17_5) goto lbl37
lbl36:
                // 1 sources

                return var17_5;
lbl37:
                // 1 sources

                ** GOTO lbl53
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-DataSetHealthCheckAccessDaoImpl$getAllForTenant$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl53:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)((List)v0));
                    {
                        catch (Throwable var11_20) {
                            var10_17 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var11_20));
                        }
                    }
                    var9_16 /* !! */  = var10_17;
                    if (Result.exceptionOrNull-impl((Object)var9_16 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var9_16 /* !! */ );
                    var14_26 /* !! */  = var9_16 /* !! */ ;
                    v1 = var14_26 /* !! */ ;
                    ** GOTO lbl88
                }
                catch (Throwable var14_27) {
                    throw var14_27;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-DataSetHealthCheckAccessDaoImpl$getAllForTenant$2 = false;
        $continuation.label = 2;
        v2 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v2 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl85
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DataSetHealthCheckAccessDaoImpl$getAllForTenant$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl85:
                // 2 sources

                v1 = (List)v2;
lbl88:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object saveOrUpdateAll(@NotNull List<? extends DataSetHealthCheck> var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof saveOrUpdateAll.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ DataSetHealthCheckAccessDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.saveOrUpdateAll(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$forEach$iv = (Iterable)data;
                $i$f$forEach = false;
                var5_8 = $this$forEach$iv.iterator();
lbl15:
                // 3 sources

                while (var5_8.hasNext()) {
                    element$iv = var5_8.next();
                    it = (DataSetHealthCheck)element$iv;
                    $i$a$-forEach-DataSetHealthCheckAccessDaoImpl$saveOrUpdateAll$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = var5_8;
                    $continuation.label = 1;
                    v0 = this.saveOrUpdate(it, (Continuation<? super Unit>)$continuation);
                    if (v0 != var11_5) continue;
                    return var11_5;
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-DataSetHealthCheckAccessDaoImpl$saveOrUpdateAll$2 = false;
                var5_8 = (Iterator<T>)$continuation.L$1;
                this = (DataSetHealthCheckAccessDaoImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
                ** GOTO lbl15
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object saveOrUpdate(@NotNull DataSetHealthCheck var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof saveOrUpdate.1)) ** GOTO lbl-1000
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
                /* synthetic */ Object result;
                final /* synthetic */ DataSetHealthCheckAccessDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.saveOrUpdate(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.saveOrUpdateTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var9_16 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var9_16 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-DataSetHealthCheckAccessDaoImpl$saveOrUpdate$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<Unit>((DataSetHealthCheck)dbObject, this){
                    final /* synthetic */ DataSetHealthCheck $dbObject;
                    final /* synthetic */ DataSetHealthCheckAccessDaoImpl this$0;
                    {
                        this.$dbObject = $dbObject;
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final void invoke() {
                        String dataSetId = this.$dbObject.getDataSetId();
                        String tenantId = this.$dbObject.getTenantId();
                        DataSetHealthValue value = new DataSetHealthValue(this.$dbObject);
                        DataSetAccessPatterns dataSetAccessPatterns = DataSetHealthCheckAccessDaoImpl.access$getDataSetAccessPatterns$p(this.this$0);
                        DataSetSpecificConfigObject dataSetSpecificConfigObject = value;
                        Intrinsics.checkNotNull((Object)tenantId);
                        Intrinsics.checkNotNull((Object)dataSetId);
                        dataSetAccessPatterns.storeDataSetConfig(dataSetSpecificConfigObject, tenantId, dataSetId);
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var17_5) goto lbl37
lbl36:
                // 1 sources

                return var17_5;
lbl37:
                // 1 sources

                ** GOTO lbl52
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-DataSetHealthCheckAccessDaoImpl$saveOrUpdate$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)Unit.INSTANCE);
                    {
                        catch (Throwable var11_20) {
                            var10_17 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var11_20));
                        }
                    }
                    var9_16 /* !! */  = var10_17;
                    if (Result.exceptionOrNull-impl((Object)var9_16 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var9_16 /* !! */ );
                    var14_26 /* !! */  = var9_16 /* !! */ ;
                    ** GOTO lbl84
                }
                catch (Throwable var14_27) {
                    throw var14_27;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-DataSetHealthCheckAccessDaoImpl$saveOrUpdate$2 = false;
        $continuation.label = 2;
        v1 = this.scopes.runBlocking((Function0)new /* invalid duplicate definition of identical inner class */, (Continuation)$continuation);
        if (v1 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DataSetHealthCheckAccessDaoImpl$saveOrUpdate$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl84:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final List<DataSetHealthCheck> unwrap(List<DataSetHealthValue> $this$unwrap) {
        void $this$mapNotNullTo$iv$iv;
        Iterable $this$mapNotNull$iv = $this$unwrap;
        boolean $i$f$mapNotNull = false;
        Iterable iterable = $this$mapNotNull$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv$iv$iv.iterator();
        while (iterator.hasNext()) {
            DataSetHealthCheck it$iv$iv;
            Object element$iv$iv$iv;
            Object element$iv$iv = element$iv$iv$iv = iterator.next();
            boolean bl = false;
            DataSetHealthValue kv = (DataSetHealthValue)((Object)element$iv$iv);
            boolean bl2 = false;
            if (kv.getDataSetHealth() == null) continue;
            boolean bl3 = false;
            destination$iv$iv.add(it$iv$iv);
        }
        return (List)destination$iv$iv;
    }

    public static final /* synthetic */ List access$unwrap(DataSetHealthCheckAccessDaoImpl $this, List $receiver) {
        return $this.unwrap($receiver);
    }

    public static final /* synthetic */ DataSetAccessPatterns access$getDataSetAccessPatterns$p(DataSetHealthCheckAccessDaoImpl $this) {
        return $this.dataSetAccessPatterns;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/config/access/dataset/health/DataSetHealthCheckAccessDaoImpl$Companion;", "", "()V", "MAX_RESULTS_GLOBAL", "", "MAX_RESULTS_PER_TENANT", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

