/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantIdAndStatus
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  io.micrometer.core.instrument.Timer$Sample
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.util;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantIdAndStatus;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdValidationResult;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import io.micrometer.core.instrument.Timer;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 !2\u00020\u0001:\u0001!B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0002\u0010\u0015J*\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u001dJ\"\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoCacheWrapper;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;", "cbMetrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "getDataSourceEnabledTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "getTenantIdTracker", "getTenantStatusTracker", "validateIdTracker", "getDataSourceEnabled", "", "tenantId", "", "sourceId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantStatus", "Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantIdAndStatus;", "processWithContext", "pixelId", "ctx", "Lio/vertx/ext/web/RoutingContext;", "pixelAgnosticEnabled", "(Ljava/lang/String;Lio/vertx/ext/web/RoutingContext;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateId", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdValidationResult;", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataSourceIdHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSourceIdHelper.kt\ncom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n59#2,2:145\n61#2:150\n62#2,2:152\n66#2:155\n59#2,2:156\n61#2:161\n62#2,5:164\n59#2,2:169\n61#2:174\n62#2,2:176\n66#2:179\n59#2,2:180\n61#2:185\n62#2,5:188\n55#3,3:147\n59#3:154\n55#3,3:158\n59#3:163\n55#3,3:171\n59#3:178\n55#3,3:182\n59#3:187\n1#4:151\n1#4:162\n1#4:175\n1#4:186\n*S KotlinDebug\n*F\n+ 1 DataSourceIdHelper.kt\ncom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper\n*L\n89#1:145,2\n89#1:150\n89#1:152,2\n89#1:155\n97#1:156,2\n97#1:161\n97#1:164,5\n110#1:169,2\n110#1:174\n110#1:176,2\n110#1:179\n126#1:180,2\n126#1:185\n126#1:188,5\n89#1:147,3\n89#1:154\n97#1:158,3\n97#1:163\n110#1:171,3\n110#1:178\n126#1:182,3\n126#1:187\n89#1:151\n97#1:162\n110#1:175\n126#1:186\n*E\n"})
public final class DataSourceIdHelper {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final TenantDbDaoCacheWrapper tenantDbDao;
    @NotNull
    private final DataSourceDbDaoCacheWrapper dataSourceDbDao;
    @NotNull
    private final CloudbridgeMetricsTracker getTenantIdTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getTenantStatusTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getDataSourceEnabledTracker;
    @NotNull
    private final CloudbridgeMetricsTracker validateIdTracker;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public DataSourceIdHelper(@NotNull TenantDbDaoCacheWrapper tenantDbDao, @NotNull DataSourceDbDaoCacheWrapper dataSourceDbDao, @NotNull CloudbridgeMetrics cbMetrics) {
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)cbMetrics, (String)"cbMetrics");
        this.tenantDbDao = tenantDbDao;
        this.dataSourceDbDao = dataSourceDbDao;
        this.getTenantIdTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)cbMetrics, (String)"pipeline_source_DataSourceIdHelper_getTenantId", (boolean)false, (int)2, null);
        this.getTenantStatusTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)cbMetrics, (String)"pipeline_source_DataSourceIdHelper_getTenantStatus", (boolean)false, (int)2, null);
        this.getDataSourceEnabledTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)cbMetrics, (String)"pipeline_source_DataSourceIdHelper_getDataSourceEnabled", (boolean)false, (int)2, null);
        this.validateIdTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)cbMetrics, (String)"pipeline_source_DataSourceIdHelper_validateId", (boolean)false, (int)2, null);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object processWithContext(@Nullable String var1_1, @NotNull RoutingContext var2_2, boolean var3_3, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof processWithContext.1)) ** GOTO lbl-1000
        var10_5 = $completion;
        if ((var10_5.label & -2147483648) != 0) {
            var10_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceIdHelper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.processWithContext(null, null, false, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = ctx;
                $continuation.label = 1;
                v0 = this.validateId((String)pixelId, pixelAgnosticEnabled != false, (Continuation<? super DataSourceIdValidationResult>)$continuation);
                if (v0 == var11_7) {
                    return var11_7;
                }
                ** GOTO lbl22
            }
            case 1: {
                ctx = (RoutingContext)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                result = (DataSourceIdValidationResult)v0;
                var6_9 = 0;
                var7_10 = null;
                switch (WhenMappings.$EnumSwitchMapping$0[result.ordinal()]) {
                    case 1: {
                        return Boxing.boxBoolean((boolean)true);
                    }
                    case 2: {
                        msg = "Data Source Id Or Pixel Id Missing.";
                        var6_9 = HttpResponseStatus.BAD_REQUEST.code();
                        break;
                    }
                    case 3: {
                        statusCode = HttpResponseStatus.NOT_FOUND.code();
                        msg = "Data Source Not Onboarded";
                        break;
                    }
                    case 4: {
                        msg = "Account Deactivated";
                        statusCode = HttpResponseStatus.UNPROCESSABLE_ENTITY.code();
                        break;
                    }
                    case 5: {
                        msg = "Data Source Deactivated";
                        statusCode = HttpResponseStatus.UNPROCESSABLE_ENTITY.code();
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                DataSourceIdHelper.logger.debug((Function0)new Function0<Object>(result){
                    final /* synthetic */ DataSourceIdValidationResult $result;
                    {
                        this.$result = $result;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Reject request due to invalid Data Source Id:" + this.$result;
                    }
                });
                response = ctx.response();
                response.setStatusCode(statusCode);
                response.putHeader("Content-Type", "text/plain");
                response.end(msg);
                return Boxing.boxBoolean((boolean)false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object processWithContext$default(DataSourceIdHelper dataSourceIdHelper, String string, RoutingContext routingContext, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            bl = false;
        }
        return dataSourceIdHelper.processWithContext(string, routingContext, bl, (Continuation<? super Boolean>)continuation);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object getTenantId(@NotNull String var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getTenantId.1)) ** GOTO lbl-1000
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
                final /* synthetic */ DataSourceIdHelper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenantId(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getTenantIdTracker;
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
                $i$a$-track-DataSourceIdHelper$getTenantId$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.getTenantId((String)sourceId, (Continuation)$continuation);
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
                $i$a$-track-DataSourceIdHelper$getTenantId$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl52:
                    // 2 sources

                    var10_17 = Result.constructor-impl((Object)((String)v0));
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
                    ** GOTO lbl86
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
        $i$a$-track-DataSourceIdHelper$getTenantId$2 = false;
        $continuation.label = 2;
        v2 = this.dataSourceDbDao.getTenantId((String)sourceId, (Continuation)$continuation);
        if (v2 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl84
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-DataSourceIdHelper$getTenantId$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl84:
                // 2 sources

                v1 = (String)v2;
lbl86:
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
    private final Object getTenantStatus(String var1_1, Continuation<? super TenantIdAndStatus> $completion) {
        if (!($completion instanceof getTenantStatus.1)) ** GOTO lbl-1000
        var20_3 = $completion;
        if ((var20_3.label & -2147483648) != 0) {
            var20_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceIdHelper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DataSourceIdHelper.access$getTenantStatus(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var21_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getTenantStatusTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var9_20 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var9_20 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-DataSourceIdHelper$getTenantStatus$2 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = this_$iv;
                $continuation.L$2 = this_$iv$iv;
                $continuation.L$3 = sample$iv$iv;
                $continuation.label = 1;
                v0 = this.getTenantId((String)sourceId, (Continuation<? super String>)$continuation);
                ** if (v0 != var21_5) goto lbl38
lbl37:
                // 1 sources

                return var21_5;
lbl38:
                // 1 sources

                ** GOTO lbl53
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-DataSourceIdHelper$getTenantStatus$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$3;
                this_$iv$iv = (MetersTimer)$continuation.L$2;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$1;
                this = (DataSourceIdHelper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl53:
                // 2 sources

                if ((String)v0 != null) ** GOTO lbl58
                var18_30 = null;
                this_$iv$iv.stop(sample$iv$iv);
                return var18_30;
lbl58:
                // 2 sources

                tenantId = v1;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = this_$iv$iv;
                $continuation.L$2 = sample$iv$iv;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v2 = this.tenantDbDao.getByIdFast(tenantId, (Continuation)$continuation);
                ** if (v2 != var21_5) goto lbl67
lbl66:
                // 1 sources

                return var21_5;
lbl67:
                // 1 sources

                ** GOTO lbl82
            }
            case 2: {
                $i$a$-track-DataSourceIdHelper$getTenantStatus$2 = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$f$record = false;
                $i$f$track = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl82:
                    // 2 sources

                    v3 = (Tenant)v2;
                    if (v3 != null) {
                        it = v3;
                        $i$a$-let-DataSourceIdHelper$getTenantStatus$2$1 = false;
                        v4 = it.getId();
                        Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getId(...)");
                        v5 = TenantStatus.fromInt((int)it.getStatus());
                        Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"fromInt(...)");
                        v6 = new TenantIdAndStatus(v4, v5);
                    } else {
                        v6 = null;
                    }
                    var10_21 = Result.constructor-impl(v6);
                    {
                        catch (Throwable var11_23) {
                            var10_21 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var11_23));
                        }
                    }
                    var9_20 /* !! */  = var10_21;
                    if (Result.exceptionOrNull-impl((Object)var9_20 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var9_20 /* !! */ );
                    var17_38 /* !! */  = var9_20 /* !! */ ;
                    v7 = var17_38 /* !! */ ;
                    ** GOTO lbl156
                }
                catch (Throwable var17_39) {
                    throw var17_39;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-DataSourceIdHelper$getTenantStatus$2 = false;
        $continuation.L$0 = this;
        $continuation.label = 3;
        v8 = this.getTenantId((String)sourceId, (Continuation<? super String>)$continuation);
        if (v8 == var21_5) {
            return var21_5;
        }
        ** GOTO lbl128
        {
            case 3: {
                $i$f$track = false;
                $i$a$-track-DataSourceIdHelper$getTenantStatus$2 = false;
                this = (DataSourceIdHelper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl128:
                // 2 sources

                v9 = (String)v8;
                if (v9 == null) {
                    return null;
                }
                tenantId = v9;
                $continuation.L$0 = null;
                $continuation.label = 4;
                v10 = this.tenantDbDao.getByIdFast(tenantId, (Continuation)$continuation);
                if (v10 == var21_5) {
                    return var21_5;
                }
                ** GOTO lbl143
            }
            case 4: {
                $i$f$track = false;
                $i$a$-track-DataSourceIdHelper$getTenantStatus$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl143:
                // 2 sources

                v11 = (Tenant)v10;
                if (v11 != null) {
                    it = v11;
                    $i$a$-let-DataSourceIdHelper$getTenantStatus$2$1 = false;
                    v12 = it.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)v12, (String)"getId(...)");
                    v13 = TenantStatus.fromInt((int)it.getStatus());
                    Intrinsics.checkNotNullExpressionValue((Object)v13, (String)"fromInt(...)");
                    v7 = new TenantIdAndStatus(v12, v13);
                } else {
                    v7 = null;
                }
lbl156:
                // 3 sources

                return v7;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    public final Object getDataSourceEnabled(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof getDataSourceEnabled.1)) ** GOTO lbl-1000
        var17_4 = $completion;
        if ((var17_4.label & -2147483648) != 0) {
            var17_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceIdHelper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataSourceEnabled(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var18_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getDataSourceEnabledTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) ** GOTO lbl69
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var10_17 /* !! */  = this_$iv;
                try {
                    $this$track_u24lambda_u242_u24lambda_u240$iv = var10_17 /* !! */ ;
                    $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                    UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                    $i$a$-track-DataSourceIdHelper$getDataSourceEnabled$2 = false;
                    $continuation.L$0 = this_$iv;
                    $continuation.L$1 = this_$iv$iv;
                    $continuation.L$2 = sample$iv$iv;
                    $continuation.label = 1;
                    v0 = this.dataSourceDbDao.getById((String)tenantId, (String)sourceId, (Continuation)$continuation);
                }
                catch (Throwable var12_21) {
                    var11_18 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var12_21));
                    ** GOTO lbl60
                }
                v1 = v0;
                if (v0 == var18_6) {
                    return var18_6;
                }
                ** GOTO lbl58
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-DataSourceIdHelper$getDataSourceEnabled$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl58:
                    // 2 sources

                    v2 = (DataSourceConfig)v1;
                    var11_18 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)(v2 != null ? v2.getEnabled() : false)));
                }
lbl60:
                // 2 sources

                var10_17 /* !! */  = var11_18;
                if (Result.exceptionOrNull-impl((Object)var10_17 /* !! */ ) != null) {
                    $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                    this_$iv.getMeters().errorCounter().increment();
                }
                ResultKt.throwOnFailure((Object)var10_17 /* !! */ );
                var15_27 /* !! */  = var10_17 /* !! */ ;
                v3 = var15_27 /* !! */ ;
                return v3;
            }
lbl69:
            // 1 sources

            CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
            $i$a$-track-DataSourceIdHelper$getDataSourceEnabled$2 = false;
            $continuation.label = 2;
            v4 = this.dataSourceDbDao.getById((String)tenantId, (String)sourceId, (Continuation)$continuation);
            if (v4 == var18_6) {
                return var18_6;
            }
            ** GOTO lbl82
            case 2: {
                $i$f$track = false;
                $i$a$-track-DataSourceIdHelper$getDataSourceEnabled$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl82:
                // 2 sources

                v5 = (DataSourceConfig)v4;
                v3 = Boxing.boxBoolean((boolean)(v5 != null ? v5.getEnabled() : false));
                return v3;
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
    public final Object validateId(@Nullable String var1_1, boolean var2_2, @NotNull Continuation<? super DataSourceIdValidationResult> $completion) {
        block24: {
            if (!($completion instanceof validateId.1)) ** GOTO lbl-1000
            var19_4 = $completion;
            if ((var19_4.label & -2147483648) != 0) {
                var19_4.label -= -2147483648;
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
                    final /* synthetic */ DataSourceIdHelper this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.validateId(null, false, (Continuation<? super DataSourceIdValidationResult>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var20_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    this_$iv = this.validateIdTracker;
                    $i$f$track = false;
                    if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                    this_$iv$iv = this_$iv.getMeters().timer();
                    $i$f$record = false;
                    sample$iv$iv = this_$iv$iv.start();
                    $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                    var10_21 /* !! */  = this_$iv;
                    $this$track_u24lambda_u242_u24lambda_u240$iv = var10_21 /* !! */ ;
                    $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                    UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                    $i$a$-track-DataSourceIdHelper$validateId$2 = false;
                    var14_31 = sourceId;
                    if (!(var14_31 == null || StringsKt.isBlank((CharSequence)var14_31) != false)) ** GOTO lbl34
                    v0 = DataSourceIdValidationResult.ID_MISSING;
                    ** GOTO lbl97
lbl34:
                    // 1 sources

                    if (pixelAgnosticEnabled == false) ** GOTO lbl39
                    var17_33 = DataSourceIdValidationResult.OK;
                    this_$iv$iv.stop(sample$iv$iv);
                    return var17_33;
lbl39:
                    // 2 sources

                    $continuation.L$0 = this;
                    $continuation.L$1 = sourceId;
                    $continuation.L$2 = this_$iv;
                    $continuation.L$3 = this_$iv$iv;
                    $continuation.L$4 = sample$iv$iv;
                    $continuation.label = 1;
                    v1 = this.getTenantStatus(sourceId, (Continuation<? super TenantIdAndStatus>)$continuation);
                    ** if (v1 != var20_6) goto lbl48
lbl47:
                    // 1 sources

                    return var20_6;
lbl48:
                    // 1 sources

                    ** GOTO lbl64
                }
                case 1: {
                    $i$a$-track-DataSourceIdHelper$validateId$2 = false;
                    $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                    $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                    $i$f$record = false;
                    $i$f$track = false;
                    sample$iv$iv = (Timer.Sample)$continuation.L$4;
                    this_$iv$iv = (MetersTimer)$continuation.L$3;
                    this_$iv = (CloudbridgeMetricsTracker)$continuation.L$2;
                    sourceId = (String)$continuation.L$1;
                    this = (DataSourceIdHelper)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl64:
                    // 2 sources

                    tenantIdAndStatus = (TenantIdAndStatus)v1;
                    if (tenantIdAndStatus != null) ** GOTO lbl69
                    v0 = DataSourceIdValidationResult.ID_NOT_ONBOARDED;
                    ** GOTO lbl97
lbl69:
                    // 1 sources

                    if (tenantIdAndStatus.getStatus() == TenantStatus.ACTIVE) ** GOTO lbl72
                    v0 = DataSourceIdValidationResult.TENANT_INACTIVE;
                    ** GOTO lbl97
lbl72:
                    // 1 sources

                    $continuation.L$0 = this_$iv;
                    $continuation.L$1 = this_$iv$iv;
                    $continuation.L$2 = sample$iv$iv;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.label = 2;
                    v2 = this.getDataSourceEnabled(tenantIdAndStatus.getTenantId(), sourceId, (Continuation<? super Boolean>)$continuation);
                    ** if (v2 != var20_6) goto lbl81
lbl80:
                    // 1 sources

                    return var20_6;
lbl81:
                    // 1 sources

                    ** GOTO lbl96
                }
                case 2: {
                    $i$a$-track-DataSourceIdHelper$validateId$2 = false;
                    $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                    $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                    $i$f$record = false;
                    $i$f$track = false;
                    sample$iv$iv = (Timer.Sample)$continuation.L$2;
                    this_$iv$iv = (MetersTimer)$continuation.L$1;
                    this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl96:
                        // 2 sources

                        v0 = !((Boolean)v2).booleanValue() ? DataSourceIdValidationResult.DATA_SOURCE_DISABLED : DataSourceIdValidationResult.OK;
lbl97:
                        // 4 sources

                        var11_22 = Result.constructor-impl((Object)v0);
                        {
                            catch (Throwable var12_24) {
                                var11_22 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var12_24));
                            }
                        }
                        var10_21 /* !! */  = var11_22;
                        if (Result.exceptionOrNull-impl((Object)var10_21 /* !! */ ) != null) {
                            $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                            this_$iv.getMeters().errorCounter().increment();
                        }
                        ResultKt.throwOnFailure((Object)var10_21 /* !! */ );
                        var16_35 /* !! */  = var10_21 /* !! */ ;
                        v3 = var16_35 /* !! */ ;
                        ** GOTO lbl161
                    }
                    catch (Throwable var16_36) {
                        throw var16_36;
                    }
                    finally {
                        this_$iv$iv.stop(sample$iv$iv);
                    }
                }
            }
            CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
            $i$a$-track-DataSourceIdHelper$validateId$2 = false;
            tenantIdAndStatus /* !! */  = sourceId;
            if (!(tenantIdAndStatus /* !! */  == null || StringsKt.isBlank((CharSequence)tenantIdAndStatus /* !! */ ) != false)) break block24;
            v3 = DataSourceIdValidationResult.ID_MISSING;
            ** GOTO lbl161
        }
        if (pixelAgnosticEnabled != false) {
            return DataSourceIdValidationResult.OK;
        }
        $continuation.L$0 = this;
        $continuation.L$1 = sourceId;
        $continuation.label = 3;
        v4 = this.getTenantStatus(sourceId, (Continuation<? super TenantIdAndStatus>)$continuation);
        if (v4 == var20_6) {
            return var20_6;
        }
        ** GOTO lbl140
        {
            case 3: {
                $i$f$track = false;
                $i$a$-track-DataSourceIdHelper$validateId$2 = false;
                sourceId = (String)$continuation.L$1;
                this = (DataSourceIdHelper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl140:
                // 2 sources

                tenantIdAndStatus /* !! */  = (TenantIdAndStatus)v4;
                if (tenantIdAndStatus /* !! */  != null) ** GOTO lbl145
                v3 = DataSourceIdValidationResult.ID_NOT_ONBOARDED;
                ** GOTO lbl161
lbl145:
                // 1 sources

                if (tenantIdAndStatus /* !! */ .getStatus() == TenantStatus.ACTIVE) ** GOTO lbl148
                v3 = DataSourceIdValidationResult.TENANT_INACTIVE;
                ** GOTO lbl161
lbl148:
                // 1 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 4;
                v5 = this.getDataSourceEnabled(tenantIdAndStatus /* !! */ .getTenantId(), sourceId, (Continuation<? super Boolean>)$continuation);
                if (v5 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl160
            }
            case 4: {
                $i$f$track = false;
                $i$a$-track-DataSourceIdHelper$validateId$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl160:
                // 2 sources

                v3 = !((Boolean)v5).booleanValue() ? DataSourceIdValidationResult.DATA_SOURCE_DISABLED : DataSourceIdValidationResult.OK;
lbl161:
                // 5 sources

                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object validateId$default(DataSourceIdHelper dataSourceIdHelper, String string, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        return dataSourceIdHelper.validateId(string, bl, (Continuation<? super DataSourceIdValidationResult>)continuation);
    }

    public static final /* synthetic */ Object access$getTenantStatus(DataSourceIdHelper $this, String sourceId, Continuation $completion) {
        return $this.getTenantStatus(sourceId, (Continuation<? super TenantIdAndStatus>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DataSourceIdValidationResult.values().length];
            try {
                nArray[DataSourceIdValidationResult.OK.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DataSourceIdValidationResult.ID_MISSING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DataSourceIdValidationResult.ID_NOT_ONBOARDED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DataSourceIdValidationResult.TENANT_INACTIVE.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DataSourceIdValidationResult.DATA_SOURCE_DISABLED.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

