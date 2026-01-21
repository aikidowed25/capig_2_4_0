/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.notification.Notification
 *  com.facebook.business.cloudbridge.notification.NotificationFilter
 *  com.facebook.business.cloudbridge.notification.NotificationFilter$Builder
 *  com.facebook.business.cloudbridge.notification.NotificationResult
 *  com.facebook.business.cloudbridge.notification.NotificationResultStatus
 *  com.facebook.business.cloudbridge.notification.NotificationService
 *  com.facebook.business.cloudbridge.notification.NotificationService$DefaultImpls
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel
 *  io.micrometer.core.instrument.Timer$Sample
 *  io.vertx.kotlin.coroutines.CoroutineVerticle
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Job
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.diagnostic;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticServiceBase;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.notification.NotificationFilter;
import com.facebook.business.cloudbridge.notification.NotificationResult;
import com.facebook.business.cloudbridge.notification.NotificationResultStatus;
import com.facebook.business.cloudbridge.notification.NotificationService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel;
import io.micrometer.core.instrument.Timer;
import io.vertx.kotlin.coroutines.CoroutineVerticle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 '2\u00020\u0001:\u0001'B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ*\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001cJ\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0086@\u00a2\u0006\u0002\u0010 J\u000e\u0010!\u001a\u00020\"H\u0086@\u00a2\u0006\u0002\u0010#J\u000e\u0010$\u001a\u00020\u0017H\u00a4@\u00a2\u0006\u0002\u0010#J*\u0010%\u001a\u00020\u00172\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u000eX\u00a4\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2={"Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticServiceBase;", "Lio/vertx/kotlin/coroutines/CoroutineVerticle;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "notificationService", "Lcom/facebook/business/cloudbridge/notification/NotificationService;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/notification/NotificationService;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "application", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getApplication", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "notificationDismissTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "notificationReadTracker", "notificationTriggerTracker", "serviceTracker", "dismissResolvedNotifications", "", "notificationsToKeep", "", "Lcom/facebook/business/cloudbridge/notification/Notification;", "existingNotifications", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExistingMessageNotifications", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "Lkotlinx/coroutines/Job;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runJob", "triggerNotifications", "detectedNotifications", "Companion", "signals.cloudbridge.v2.services.cb-diagnostic-api.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDiagnosticServiceBase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiagnosticServiceBase.kt\ncom/facebook/business/cloudbridge/diagnostic/DiagnosticServiceBase\n+ 2 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n55#2,5:137\n55#2,3:148\n59#2:155\n55#2,3:156\n59#2:169\n774#3:142\n865#3:143\n2632#3,3:144\n866#3:147\n1782#3,4:151\n774#3:159\n865#3:160\n2632#3,3:161\n866#3:164\n1782#3,4:165\n*S KotlinDebug\n*F\n+ 1 DiagnosticServiceBase.kt\ncom/facebook/business/cloudbridge/diagnostic/DiagnosticServiceBase\n*L\n65#1:137,5\n92#1:148,3\n92#1:155\n114#1:156,3\n114#1:169\n86#1:142\n86#1:143\n87#1:144,3\n86#1:147\n94#1:151,4\n116#1:159\n116#1:160\n117#1:161,3\n116#1:164\n123#1:165,4\n*E\n"})
public abstract class DiagnosticServiceBase
extends CoroutineVerticle {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final NotificationService notificationService;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final CloudbridgeMetricsTracker serviceTracker;
    @NotNull
    private final CloudbridgeMetricsTracker notificationTriggerTracker;
    @NotNull
    private final CloudbridgeMetricsTracker notificationDismissTracker;
    @NotNull
    private final CloudbridgeMetricsTracker notificationReadTracker;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public DiagnosticServiceBase(@NotNull CloudBridgeScopes scopes, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull NotificationService notificationService, @NotNull CloudbridgeFlags flags, @NotNull CloudbridgeMetrics metrics) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)notificationService, (String)"notificationService");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this.scopes = scopes;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.notificationService = notificationService;
        this.flags = flags;
        this.serviceTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)("diagnostics_service_" + this.getApplication()), (boolean)false, (int)2, null);
        this.notificationTriggerTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)("diagnostics_notifications_triggered_" + this.getApplication()), (boolean)false, (int)2, null);
        this.notificationDismissTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)("diagnostics_notifications_dismissed_" + this.getApplication()), (boolean)false, (int)2, null);
        this.notificationReadTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)("diagnostics_notifications_read_" + this.getApplication()), (boolean)false, (int)2, null);
    }

    @NotNull
    protected abstract NotificationApplication getApplication();

    @Nullable
    protected abstract Object runJob(@NotNull Continuation<? super Unit> var1);

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object run(@NotNull Continuation<? super Job> $completion) {
        if (!($completion instanceof run.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ DiagnosticServiceBase this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.run((Continuation<? super Job>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.flags.get("crontask", (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (DiagnosticServiceBase)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = ((CloudbridgeFlagSet)v0).getBool("disable_diagnostics");
                disableDiagnostics = (int)(v1 != null ? v1 : false);
                $continuation.L$0 = this;
                $continuation.I$0 = disableDiagnostics;
                $continuation.label = 2;
                v2 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v2 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl36
            }
            case 2: {
                disableDiagnostics = $continuation.I$0;
                this = (DiagnosticServiceBase)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl36:
                // 2 sources

                if (!((Boolean)v2).booleanValue() || disableDiagnostics != 0) {
                    v3 = this.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getSimpleName(...)");
                    return BuildersKt.launch$default((CoroutineScope)this.scopes.newScope(v3), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
                        int label;

                        public final Object invokeSuspend(Object object) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)object);
                                    return Unit.INSTANCE;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (int)3, null);
                }
                v4 = this.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getSimpleName(...)");
                return BuildersKt.launch$default((CoroutineScope)this.scopes.newScope(v4), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    final /* synthetic */ DiagnosticServiceBase this$0;
                    {
                        this.this$0 = $receiver;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - Removed try catching itself - possible behaviour change.
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                var2_3 = DiagnosticServiceBase.access$getServiceTracker$p(this.this$0).getMeters().timer();
                                var3_5 = this.this$0;
                                $i$f$record = false;
                                sample$iv = this_$iv.start();
                                $i$a$-record-DiagnosticServiceBase$run$3$1 = false;
                                DiagnosticServiceBase.getLogger().info("[Diagnostics][" + var3_5.getApplication() + "][Cron Job][Start]");
                                this.L$0 = this_$iv;
                                this.L$1 = var3_5;
                                this.L$2 = sample$iv;
                                this.label = 1;
                                v0 = var3_5.runJob((Continuation<? super Unit>)this);
                                ** if (v0 != var7_2) goto lbl23
lbl22:
                                // 1 sources

                                return var7_2;
lbl23:
                                // 1 sources

                                ** GOTO lbl35
                            }
                            case 1: {
                                $i$f$record = false;
                                $i$a$-record-DiagnosticServiceBase$run$3$1 = false;
                                sample$iv = (Timer.Sample)this.L$2;
                                var3_5 = (DiagnosticServiceBase)this.L$1;
                                this_$iv = (MetersTimer)this.L$0;
                                try {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = $result;
lbl35:
                                    // 2 sources

                                    DiagnosticServiceBase.access$getServiceTracker$p(var3_5).getMeters().usageCounter().increment();
                                    DiagnosticServiceBase.getLogger().info("[Diagnostics][" + var3_5.getApplication() + "][Cron Job][End]");
                                    var6_11 = Unit.INSTANCE;
                                    ** GOTO lbl50
                                    {
                                        catch (Throwable var6_12) {
                                            throw var6_12;
                                        }
                                    }
                                    finally {
                                        this_$iv.stop(sample$iv);
                                    }
                                }
                                catch (Throwable e) {
                                    DiagnosticServiceBase.access$getServiceTracker$p(this.this$0).getMeters().errorCounter().increment();
                                    DiagnosticServiceBase.getLogger().error("[Diagnostics][" + this.this$0.getApplication() + "][Cron Job][Error]", e);
                                }
lbl50:
                                // 2 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)3, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Nullable
    public final Object getExistingMessageNotifications(@NotNull String var1_1, @NotNull Continuation<? super List<Notification>> $completion) {
        if (!($completion instanceof getExistingMessageNotifications.1)) ** GOTO lbl-1000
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
                final /* synthetic */ DiagnosticServiceBase this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getExistingMessageNotifications(null, (Continuation<? super List<Notification>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.notificationReadTracker.getMeters().timer();
                $i$f$record = false;
                sample$iv = this_$iv.start();
                $i$a$-record-DiagnosticServiceBase$getExistingMessageNotifications$2 = false;
                $continuation.L$0 = this_$iv;
                $continuation.L$1 = sample$iv;
                $continuation.label = 1;
                v0 = NotificationService.DefaultImpls.getNotificationsForTenant$default((NotificationService)this.notificationService, (NotificationFilter)new NotificationFilter.Builder(var1_1, null, NotificationChannel.MESSAGE_CENTER, null, this.getApplication(), 10, null).build(), null, (Continuation)$continuation, (int)2, null);
                ** if (v0 != var11_5) goto lbl24
lbl23:
                // 1 sources

                return var11_5;
lbl24:
                // 1 sources

                ** GOTO lbl34
            }
            case 1: {
                $i$f$record = false;
                $i$a$-record-DiagnosticServiceBase$getExistingMessageNotifications$2 = false;
                sample$iv = (Timer.Sample)$continuation.L$1;
                this_$iv = (MetersTimer)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl34:
                    // 2 sources

                    var8_12 = ((EntityPage)v0).getItems();
                    return var8_12;
                }
                catch (Throwable var7_13) {
                    throw var7_13;
                }
                finally {
                    this_$iv.stop(sample$iv);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Nullable
    public final Object triggerNotifications(@NotNull List<Notification> var1_1, @NotNull List<Notification> var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof triggerNotifications.1)) ** GOTO lbl-1000
        var21_4 = $completion;
        if ((var21_4.label & -2147483648) != 0) {
            var21_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DiagnosticServiceBase this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.triggerNotifications(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var22_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (detectedNotifications.isEmpty()) {
                    return Unit.INSTANCE;
                }
                $this$filter$iv = (Iterable)detectedNotifications;
                $i$f$filter = false;
                var7_9 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    detectedNotification = (Notification)element$iv$iv;
                    $i$a$-filter-DiagnosticServiceBase$triggerNotifications$notificationsToTrigger$1 = false;
                    $this$none$iv = (Iterable)existingNotifications;
                    $i$f$none = false;
                    if (!($this$none$iv instanceof Collection) || !((Collection)$this$none$iv).isEmpty()) ** GOTO lbl27
                    v0 = true;
                    ** GOTO lbl35
lbl27:
                    // 2 sources

                    for (T element$iv : $this$none$iv) {
                        it = (Notification)element$iv;
                        $i$a$-none-DiagnosticServiceBase$triggerNotifications$notificationsToTrigger$1$1 = false;
                        if (!it.isEqual(detectedNotification)) continue;
                        v0 = false;
                        ** GOTO lbl35
                    }
                    v0 = true;
lbl35:
                    // 3 sources

                    if (!v0) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                notificationsToTrigger = (List)destination$iv$iv;
                if (notificationsToTrigger.isEmpty()) {
                    return Unit.INSTANCE;
                }
                this_$iv = this.notificationTriggerTracker.getMeters().timer();
                $i$f$record = false;
                sample$iv = this_$iv.start();
                $i$a$-record-DiagnosticServiceBase$triggerNotifications$2 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = this_$iv;
                $continuation.L$2 = sample$iv;
                $continuation.label = 1;
                v1 = this.notificationService.batchTriggerNotifications(notificationsToTrigger, (Continuation)$continuation);
                ** if (v1 != var22_6) goto lbl55
lbl54:
                // 1 sources

                return var22_6;
lbl55:
                // 1 sources

                ** GOTO lbl66
            }
            case 1: {
                $i$f$record = false;
                $i$a$-record-DiagnosticServiceBase$triggerNotifications$2 = false;
                sample$iv = (Timer.Sample)$continuation.L$2;
                this_$iv = (MetersTimer)$continuation.L$1;
                this = (DiagnosticServiceBase)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl66:
                    // 2 sources

                    results = (List)v1;
                    $this$count$iv = results;
                    $i$f$count = false;
                    if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                        v2 = 0;
                    } else {
                        count$iv = 0;
                        for (T element$iv : $this$count$iv) {
                            it = (NotificationResult)element$iv;
                            $i$a$-count-DiagnosticServiceBase$triggerNotifications$2$failureCount$1 = false;
                            if (!(it.getStatus() == NotificationResultStatus.FAILURE) || ++count$iv >= 0) continue;
                            CollectionsKt.throwCountOverflow();
                        }
                        v2 = count$iv;
                    }
                    failureCount = v2;
                    successCount = results.size() - failureCount;
                    this.notificationTriggerTracker.getMeters().usageCounter().increment((double)successCount);
                    this.notificationTriggerTracker.getMeters().errorCounter().increment((double)failureCount);
                    DiagnosticServiceBase.logger.debug((Function0)new Function0<Object>(this, (List<NotificationResult>)results, successCount, failureCount){
                        final /* synthetic */ DiagnosticServiceBase this$0;
                        final /* synthetic */ List<NotificationResult> $results;
                        final /* synthetic */ int $successCount;
                        final /* synthetic */ int $failureCount;
                        {
                            this.this$0 = $receiver;
                            this.$results = $results;
                            this.$successCount = $successCount;
                            this.$failureCount = $failureCount;
                            super(0);
                        }

                        public final Object invoke() {
                            return "[Diagnostics][Notification][" + this.this$0.getApplication() + "] Trigger results {attempted:" + this.$results.size() + ", success:" + this.$successCount + ", failure:" + this.$failureCount + "}";
                        }
                    });
                    var18_29 = Unit.INSTANCE;
                }
                catch (Throwable var18_30) {
                    throw var18_30;
                }
                finally {
                    this_$iv.stop(sample$iv);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Nullable
    public final Object dismissResolvedNotifications(@NotNull List<Notification> var1_1, @NotNull List<Notification> var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof dismissResolvedNotifications.1)) ** GOTO lbl-1000
        var26_4 = $completion;
        if ((var26_4.label & -2147483648) != 0) {
            var26_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DiagnosticServiceBase this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.dismissResolvedNotifications(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var27_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.notificationDismissTracker.getMeters().timer();
                $i$f$record = false;
                sample$iv = this_$iv.start();
                $i$a$-record-DiagnosticServiceBase$dismissResolvedNotifications$2 = false;
                $this$filter$iv = (Iterable)existingNotifications;
                $i$f$filter = false;
                var10_13 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    existingNotification = (Notification)element$iv$iv;
                    $i$a$-filter-DiagnosticServiceBase$dismissResolvedNotifications$2$diagnosticNotificationsToDismiss$1 = false;
                    $this$none$iv = (Iterable)notificationsToKeep;
                    $i$f$none = false;
                    if (!($this$none$iv instanceof Collection) || !((Collection)$this$none$iv).isEmpty()) ** GOTO lbl31
                    v0 = true;
                    ** GOTO lbl39
lbl31:
                    // 2 sources

                    for (T element$iv : $this$none$iv) {
                        it = (Notification)element$iv;
                        $i$a$-none-DiagnosticServiceBase$dismissResolvedNotifications$2$diagnosticNotificationsToDismiss$1$1 = false;
                        if (!existingNotification.isEqual(it)) continue;
                        v0 = false;
                        ** GOTO lbl39
                    }
                    v0 = true;
lbl39:
                    // 3 sources

                    if (!v0) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                diagnosticNotificationsToDismiss = (List)destination$iv$iv;
                if (!(((Collection)diagnosticNotificationsToDismiss).isEmpty() == false)) ** GOTO lbl83
                $continuation.L$0 = this;
                $continuation.L$1 = this_$iv;
                $continuation.L$2 = sample$iv;
                $continuation.label = 1;
                v1 = this.notificationService.batchDismissNotifications(diagnosticNotificationsToDismiss, (Continuation)$continuation);
                ** if (v1 != var27_6) goto lbl52
lbl51:
                // 1 sources

                return var27_6;
lbl52:
                // 1 sources

                ** GOTO lbl63
            }
            case 1: {
                $i$f$record = false;
                $i$a$-record-DiagnosticServiceBase$dismissResolvedNotifications$2 = false;
                sample$iv = (Timer.Sample)$continuation.L$2;
                this_$iv = (MetersTimer)$continuation.L$1;
                this = (DiagnosticServiceBase)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl63:
                    // 2 sources

                    results = (List)v1;
                    $this$count$iv = results;
                    $i$f$count = false;
                    if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                        v2 = 0;
                    } else {
                        count$iv = 0;
                        for (T element$iv : $this$count$iv) {
                            it = (NotificationResult)element$iv;
                            $i$a$-count-DiagnosticServiceBase$dismissResolvedNotifications$2$failureCount$1 = false;
                            if (!(it.getStatus() == NotificationResultStatus.FAILURE) || ++count$iv >= 0) continue;
                            CollectionsKt.throwCountOverflow();
                        }
                        v2 = count$iv;
                    }
                    failureCount = v2;
                    successCount = results.size() - failureCount;
                    this.notificationDismissTracker.getMeters().usageCounter().increment((double)successCount);
                    this.notificationDismissTracker.getMeters().errorCounter().increment((double)failureCount);
                    DiagnosticServiceBase.logger.debug((Function0)new Function0<Object>(this, (List<NotificationResult>)results, successCount, failureCount){
                        final /* synthetic */ DiagnosticServiceBase this$0;
                        final /* synthetic */ List<NotificationResult> $results;
                        final /* synthetic */ int $successCount;
                        final /* synthetic */ int $failureCount;
                        {
                            this.this$0 = $receiver;
                            this.$results = $results;
                            this.$successCount = $successCount;
                            this.$failureCount = $failureCount;
                            super(0);
                        }

                        public final Object invoke() {
                            return "[Diagnostics][Notification][" + this.this$0.getApplication() + "] Dismiss results {attempted:" + this.$results.size() + ", success:" + this.$successCount + ", failure:" + this.$failureCount + "}";
                        }
                    });
lbl83:
                    // 2 sources

                    var24_29 = Unit.INSTANCE;
                }
                catch (Throwable var24_30) {
                    throw var24_30;
                }
                finally {
                    this_$iv.stop(sample$iv);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    protected static final KLogger getLogger() {
        return Companion.getLogger();
    }

    public static final /* synthetic */ CloudbridgeMetricsTracker access$getServiceTracker$p(DiagnosticServiceBase $this) {
        return $this.serviceTracker;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0004X\u0085\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticServiceBase$Companion;", "", "()V", "logger", "Lmu/KLogger;", "getLogger$annotations", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.v2.services.cb-diagnostic-api.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        protected final KLogger getLogger() {
            return logger;
        }

        @JvmStatic
        protected static /* synthetic */ void getLogger$annotations() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

