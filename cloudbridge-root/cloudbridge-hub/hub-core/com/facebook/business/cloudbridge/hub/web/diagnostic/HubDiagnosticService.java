/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticNotificationResult
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticServiceBase
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.notification.Notification
 *  com.facebook.business.cloudbridge.notification.NotificationService
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  io.micrometer.core.instrument.Timer$Sample
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.diagnostic;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticNotificationResult;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticServiceBase;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.web.diagnostic.HubDiagnosticRule;
import com.facebook.business.cloudbridge.hub.web.diagnostic.HubDiagnosticService;
import com.facebook.business.cloudbridge.hub.web.diagnostic.HubSystemDiagnosticRule;
import com.facebook.business.cloudbridge.hub.web.diagnostic.HubTenantDiagnosticRule;
import com.facebook.business.cloudbridge.hub.web.diagnostic.repositories.HubSystemDiagnosticRuleRepository;
import com.facebook.business.cloudbridge.hub.web.diagnostic.repositories.HubTenantDiagnosticRuleRepository;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.notification.NotificationService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import io.micrometer.core.instrument.Timer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\u001c\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0082@\u00a2\u0006\u0002\u0010\u001cJ$\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020 0\u001aH\u0082@\u00a2\u0006\u0002\u0010!J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001a2\u0006\u0010$\u001a\u00020%H\u0082@\u00a2\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0002J$\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00182\f\u0010.\u001a\b\u0012\u0004\u0012\u00020#0\u001aH\u0082@\u00a2\u0006\u0002\u0010/J\u000e\u00100\u001a\u00020,H\u0082@\u00a2\u0006\u0002\u00101J\u000e\u00102\u001a\u00020,H\u0082@\u00a2\u0006\u0002\u00101J\u000e\u00103\u001a\u00020,H\u0094@\u00a2\u0006\u0002\u00101R\u0014\u0010\u0013\u001a\u00020\u00148TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00064"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/diagnostic/HubDiagnosticService;", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticServiceBase;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "notificationService", "Lcom/facebook/business/cloudbridge/notification/NotificationService;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "hubTenantDiagnosticRuleRepository", "Lcom/facebook/business/cloudbridge/hub/web/diagnostic/repositories/HubTenantDiagnosticRuleRepository;", "hubSystemDiagnosticRuleRepository", "Lcom/facebook/business/cloudbridge/hub/web/diagnostic/repositories/HubSystemDiagnosticRuleRepository;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/notification/NotificationService;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/hub/web/diagnostic/repositories/HubTenantDiagnosticRuleRepository;Lcom/facebook/business/cloudbridge/hub/web/diagnostic/repositories/HubSystemDiagnosticRuleRepository;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "application", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getApplication", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "createSystemNotifications", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticNotificationResult;", "rules", "", "Lcom/facebook/business/cloudbridge/hub/web/diagnostic/HubSystemDiagnosticRule;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createTenantNotifications", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "Lcom/facebook/business/cloudbridge/hub/web/diagnostic/HubTenantDiagnosticRule;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExistingNotifications", "Lcom/facebook/business/cloudbridge/notification/Notification;", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetricTrackerForRule", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "rule", "Lcom/facebook/business/cloudbridge/hub/web/diagnostic/HubDiagnosticRule;", "processNotifications", "", "notifications", "existingNotifications", "(Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticNotificationResult;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processSystemNotifications", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processTenantNotifications", "runJob", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nHubDiagnosticService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubDiagnosticService.kt\ncom/facebook/business/cloudbridge/hub/web/diagnostic/HubDiagnosticService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n*L\n1#1,156:1\n1863#2,2:157\n1863#2:159\n1864#2:165\n1863#2:166\n1864#2:172\n55#3,5:160\n55#3,5:167\n*S KotlinDebug\n*F\n+ 1 HubDiagnosticService.kt\ncom/facebook/business/cloudbridge/hub/web/diagnostic/HubDiagnosticService\n*L\n50#1:157,2\n83#1:159\n83#1:165\n120#1:166\n120#1:172\n87#1:160,5\n124#1:167,5\n*E\n"})
public final class HubDiagnosticService
extends DiagnosticServiceBase {
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final HubTenantDiagnosticRuleRepository hubTenantDiagnosticRuleRepository;
    @NotNull
    private final HubSystemDiagnosticRuleRepository hubSystemDiagnosticRuleRepository;

    @Inject
    public HubDiagnosticService(@NotNull CloudBridgeScopes scopes, @NotNull TenantDbDao tenantDbDao, @NotNull NotificationService notificationService, @NotNull CloudbridgeMetrics metrics, @NotNull HubTenantDiagnosticRuleRepository hubTenantDiagnosticRuleRepository, @NotNull HubSystemDiagnosticRuleRepository hubSystemDiagnosticRuleRepository, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)notificationService, (String)"notificationService");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)hubTenantDiagnosticRuleRepository, (String)"hubTenantDiagnosticRuleRepository");
        Intrinsics.checkNotNullParameter((Object)hubSystemDiagnosticRuleRepository, (String)"hubSystemDiagnosticRuleRepository");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        super(scopes, ahpConfigFeatures, notificationService, flags, metrics);
        this.tenantDbDao = tenantDbDao;
        this.metrics = metrics;
        this.hubTenantDiagnosticRuleRepository = hubTenantDiagnosticRuleRepository;
        this.hubSystemDiagnosticRuleRepository = hubSystemDiagnosticRuleRepository;
    }

    @NotNull
    protected NotificationApplication getApplication() {
        return NotificationApplication.HUB;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object runJob(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof runJob.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ HubDiagnosticService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.runJob((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.processTenantNotifications((Continuation<? super Unit>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (HubDiagnosticService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.processSystemNotifications((Continuation<? super Unit>)$continuation);
                if (v1 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl31
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl31:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object processTenantNotifications(Continuation<? super Unit> $completion) {
        if (!($completion instanceof processTenantNotifications.1)) ** GOTO lbl-1000
        var12_2 = $completion;
        if ((var12_2.label & -2147483648) != 0) {
            var12_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ HubDiagnosticService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return HubDiagnosticService.access$processTenantNotifications(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAll((Continuation)$continuation);
                if (v0 == var13_4) {
                    return var13_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (HubDiagnosticService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                tenants = (List)v0;
                $this$forEach$iv = tenants;
                $i$f$forEach = false;
                var5_8 = $this$forEach$iv.iterator();
lbl26:
                // 3 sources

                while (var5_8.hasNext()) {
                    element$iv = var5_8.next();
                    tenant = (Tenant)element$iv;
                    $i$a$-forEach-HubDiagnosticService$processTenantNotifications$2 = false;
                    v1 = tenant.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getId(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = var5_8;
                    $continuation.L$2 = tenant;
                    $continuation.label = 2;
                    v2 = this.getExistingNotifications(v1, (Continuation<? super List<Notification>>)$continuation);
                    if (v2 == var13_4) {
                        return var13_4;
                    }
                    ** GOTO lbl49
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-HubDiagnosticService$processTenantNotifications$2 = false;
                tenant = (Tenant)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (HubDiagnosticService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl49:
                // 2 sources

                existingNotifications = (List)v2;
                $continuation.L$0 = this;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = existingNotifications;
                $continuation.label = 3;
                v3 = this.createTenantNotifications(tenant, this.hubTenantDiagnosticRuleRepository.getRules(), (Continuation<? super DiagnosticNotificationResult>)$continuation);
                if (v3 == var13_4) {
                    return var13_4;
                }
                ** GOTO lbl66
            }
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-HubDiagnosticService$processTenantNotifications$2 = false;
                existingNotifications = (List)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (HubDiagnosticService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl66:
                // 2 sources

                notifications = (DiagnosticNotificationResult)v3;
                $continuation.L$0 = this;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v4 = this.processNotifications(notifications, existingNotifications, (Continuation<? super Unit>)$continuation);
                if (v4 != var13_4) ** GOTO lbl26
                return var13_4;
            }
            case 4: {
                $i$f$forEach = false;
                $i$a$-forEach-HubDiagnosticService$processTenantNotifications$2 = false;
                var5_8 = (Iterator<T>)$continuation.L$1;
                this = (HubDiagnosticService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
                ** GOTO lbl26
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object processSystemNotifications(Continuation<? super Unit> $completion) {
        if (!($completion instanceof processSystemNotifications.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ HubDiagnosticService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return HubDiagnosticService.access$processSystemNotifications(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getExistingNotifications("SYSTEM", (Continuation<? super List<Notification>>)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (HubDiagnosticService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                existingNotifications = (List)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = existingNotifications;
                $continuation.label = 2;
                v1 = this.createSystemNotifications(this.hubSystemDiagnosticRuleRepository.getRules(), (Continuation<? super DiagnosticNotificationResult>)$continuation);
                if (v1 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl35
            }
            case 2: {
                existingNotifications = (List)$continuation.L$1;
                this = (HubDiagnosticService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                notifications = (DiagnosticNotificationResult)v1;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v2 = this.processNotifications(notifications, existingNotifications, (Continuation<? super Unit>)$continuation);
                if (v2 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl46
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl46:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object getExistingNotifications(String tenantId, Continuation<? super List<Notification>> $completion) {
        return this.getExistingMessageNotifications(tenantId, $completion);
    }

    /*
     * Unable to fully structure code
     */
    private final Object processNotifications(DiagnosticNotificationResult var1_1, List<Notification> var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof processNotifications.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ HubDiagnosticService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return HubDiagnosticService.access$processNotifications(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = notifications;
                $continuation.L$2 = existingNotifications;
                $continuation.label = 1;
                v0 = this.triggerNotifications(notifications.getNotificationsToTrigger(), existingNotifications, (Continuation)$continuation);
                if (v0 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                existingNotifications = (List)$continuation.L$2;
                notifications = (DiagnosticNotificationResult)$continuation.L$1;
                this = (HubDiagnosticService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.dismissResolvedNotifications(notifications.getNotificationsToTrigger(), existingNotifications, (Continuation)$continuation);
                if (v1 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl37
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    private final Object createTenantNotifications(Tenant var1_1, List<? extends HubTenantDiagnosticRule> var2_2, Continuation<? super DiagnosticNotificationResult> $completion) {
        if (!($completion instanceof createTenantNotifications.1)) ** GOTO lbl-1000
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
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                /* synthetic */ Object result;
                final /* synthetic */ HubDiagnosticService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return HubDiagnosticService.access$createTenantNotifications(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var22_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                notificationsToTrigger = new ArrayList<E>();
                notificationsToDismiss = new ArrayList<E>();
                $this$forEach$iv = (Iterable)rules;
                $i$f$forEach = false;
                var8_11 = $this$forEach$iv.iterator();
lbl17:
                // 4 sources

                while (var8_11.hasNext()) {
                    element$iv = var8_11.next();
                    rule = (HubTenantDiagnosticRule)element$iv;
                    $i$a$-forEach-HubDiagnosticService$createTenantNotifications$2 = false;
                    tracker = this.getMetricTrackerForRule(rule);
                    this_$iv = tracker.getMeters().timer();
                    $i$f$record = false;
                    sample$iv = this_$iv.start();
                    $i$a$-record-HubDiagnosticService$createTenantNotifications$2$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = notificationsToTrigger;
                    $continuation.L$3 = notificationsToDismiss;
                    $continuation.L$4 = var8_11;
                    $continuation.L$5 = rule;
                    $continuation.L$6 = tracker;
                    $continuation.L$7 = this_$iv;
                    $continuation.L$8 = sample$iv;
                    $continuation.label = 1;
                    v0 = rule.run(tenant, (Continuation<? super DiagnosticResultStatus>)$continuation);
                    ** if (v0 != var22_6) goto lbl43
lbl42:
                    // 1 sources

                    return var22_6;
lbl43:
                    // 1 sources

                    ** GOTO lbl64
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-HubDiagnosticService$createTenantNotifications$2 = false;
                $i$f$record = false;
                $i$a$-record-HubDiagnosticService$createTenantNotifications$2$1 = false;
                sample$iv = (Timer.Sample)$continuation.L$8;
                this_$iv = (MetersTimer)$continuation.L$7;
                tracker = (CloudbridgeMetricsTracker)$continuation.L$6;
                rule = (HubTenantDiagnosticRule)$continuation.L$5;
                var8_11 = (Iterator)$continuation.L$4;
                notificationsToDismiss = (List)$continuation.L$3;
                notificationsToTrigger = (List)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (HubDiagnosticService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl64:
                    // 2 sources

                    result = (DiagnosticResultStatus)v0;
                    notification = rule.getNotification(tenant);
                    if (result == DiagnosticResultStatus.FAIL) {
                        notificationsToTrigger.add(notification);
                    } else {
                        notificationsToDismiss.add(notification);
                    }
                    tracker.getMeters().usageCounter().increment();
                    var19_23 = Unit.INSTANCE;
                    ** GOTO lbl17
                    {
                        catch (Throwable var19_24) {
                            throw var19_24;
                        }
                    }
                    finally {
                        this_$iv.stop(sample$iv);
                    }
                }
                catch (Throwable e) {
                    tracker.getMeters().errorCounter().increment();
                    DiagnosticServiceBase.getLogger().error("[Diagnostics][" + rule.getSubjectType().getLabel() + "][Error] {ruleName:" + rule.getName() + ", tenantName:" + tenant.getName() + ", tenantId=" + tenant.getId() + "}", e);
                }
                ** GOTO lbl17
            }
        }
        return new DiagnosticNotificationResult(notificationsToTrigger, notificationsToDismiss);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    private final Object createSystemNotifications(List<? extends HubSystemDiagnosticRule> var1_1, Continuation<? super DiagnosticNotificationResult> $completion) {
        if (!($completion instanceof createSystemNotifications.1)) ** GOTO lbl-1000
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
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                /* synthetic */ Object result;
                final /* synthetic */ HubDiagnosticService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return HubDiagnosticService.access$createSystemNotifications(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var21_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                notificationsToTrigger = new ArrayList<E>();
                notificationsToDismiss = new ArrayList<E>();
                $this$forEach$iv = (Iterable)rules;
                $i$f$forEach = false;
                var7_10 = $this$forEach$iv.iterator();
lbl17:
                // 4 sources

                while (var7_10.hasNext()) {
                    element$iv = var7_10.next();
                    rule = (HubSystemDiagnosticRule)element$iv;
                    $i$a$-forEach-HubDiagnosticService$createSystemNotifications$2 = false;
                    tracker = this.getMetricTrackerForRule(rule);
                    this_$iv = tracker.getMeters().timer();
                    $i$f$record = false;
                    sample$iv = this_$iv.start();
                    $i$a$-record-HubDiagnosticService$createSystemNotifications$2$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = notificationsToTrigger;
                    $continuation.L$2 = notificationsToDismiss;
                    $continuation.L$3 = var7_10;
                    $continuation.L$4 = rule;
                    $continuation.L$5 = tracker;
                    $continuation.L$6 = this_$iv;
                    $continuation.L$7 = sample$iv;
                    $continuation.label = 1;
                    v0 = rule.run((Continuation<? super DiagnosticResultStatus>)$continuation);
                    ** if (v0 != var21_5) goto lbl42
lbl41:
                    // 1 sources

                    return var21_5;
lbl42:
                    // 1 sources

                    ** GOTO lbl62
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-HubDiagnosticService$createSystemNotifications$2 = false;
                $i$f$record = false;
                $i$a$-record-HubDiagnosticService$createSystemNotifications$2$1 = false;
                sample$iv = (Timer.Sample)$continuation.L$7;
                this_$iv = (MetersTimer)$continuation.L$6;
                tracker = (CloudbridgeMetricsTracker)$continuation.L$5;
                rule = (HubSystemDiagnosticRule)$continuation.L$4;
                var7_10 = (Iterator)$continuation.L$3;
                notificationsToDismiss = (List)$continuation.L$2;
                notificationsToTrigger = (List)$continuation.L$1;
                this = (HubDiagnosticService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl62:
                    // 2 sources

                    result = (DiagnosticResultStatus)v0;
                    notification = rule.getNotification();
                    if (result == DiagnosticResultStatus.FAIL) {
                        notificationsToTrigger.add(notification);
                    } else {
                        notificationsToDismiss.add(notification);
                    }
                    tracker.getMeters().usageCounter().increment();
                    var18_22 = Unit.INSTANCE;
                    ** GOTO lbl17
                    {
                        catch (Throwable var18_23) {
                            throw var18_23;
                        }
                    }
                    finally {
                        this_$iv.stop(sample$iv);
                    }
                }
                catch (Throwable e) {
                    tracker.getMeters().errorCounter().increment();
                    DiagnosticServiceBase.getLogger().error("[Diagnostics][" + rule.getSubjectType().getLabel() + "][Error] {ruleName:" + rule.getName() + ", tenantName:SYSTEM, tenantId=SYSTEM}", e);
                }
                ** GOTO lbl17
            }
        }
        return new DiagnosticNotificationResult(notificationsToTrigger, notificationsToDismiss);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final CloudbridgeMetricsTracker getMetricTrackerForRule(HubDiagnosticRule rule) {
        return CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)("hub_diagnostics_service_rule_" + rule.getName()), (boolean)false, (int)2, null);
    }

    public static final /* synthetic */ Object access$processTenantNotifications(HubDiagnosticService $this, Continuation $completion) {
        return $this.processTenantNotifications((Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$processSystemNotifications(HubDiagnosticService $this, Continuation $completion) {
        return $this.processSystemNotifications((Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getExistingNotifications(HubDiagnosticService $this, String tenantId, Continuation $completion) {
        return $this.getExistingNotifications(tenantId, (Continuation<? super List<Notification>>)$completion);
    }

    public static final /* synthetic */ Object access$processNotifications(HubDiagnosticService $this, DiagnosticNotificationResult notifications, List existingNotifications, Continuation $completion) {
        return $this.processNotifications(notifications, existingNotifications, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$createTenantNotifications(HubDiagnosticService $this, Tenant tenant, List rules, Continuation $completion) {
        return $this.createTenantNotifications(tenant, rules, (Continuation<? super DiagnosticNotificationResult>)$completion);
    }

    public static final /* synthetic */ Object access$createSystemNotifications(HubDiagnosticService $this, List rules, Continuation $completion) {
        return $this.createSystemNotifications(rules, (Continuation<? super DiagnosticNotificationResult>)$completion);
    }
}

