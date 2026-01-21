/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticServiceBase
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.notification.Notification
 *  com.facebook.business.cloudbridge.notification.NotificationService
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  io.micrometer.core.instrument.Timer$Sample
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigDiagnosticsService;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRule;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRuleRepository;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils.NotificationUtils;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticServiceBase;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.notification.NotificationService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import io.micrometer.core.instrument.Timer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001Bc\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\u0002\u0010\u0017JJ\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d\"\b\b\u0000\u0010\u001f*\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u001f0\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u0002H\u001f0\u001dH\u0082@\u00a2\u0006\u0002\u0010(JJ\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d\"\b\b\u0000\u0010\u001f*\u00020 2\u0006\u0010%\u001a\u00020&2\u0006\u0010#\u001a\u00020$2\f\u0010*\u001a\b\u0012\u0004\u0012\u0002H\u001f0\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u0002H\u001f0\u001dH\u0082@\u00a2\u0006\u0002\u0010+J \u0010,\u001a\u00020-\"\b\b\u0000\u0010\u001f*\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u001f0\"H\u0002J\u000e\u0010.\u001a\u00020/H\u0094@\u00a2\u0006\u0002\u00100R\u0014\u0010\u0018\u001a\u00020\u00198TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00061"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticsService;", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticServiceBase;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "dataSourceManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;", "dataDestinationManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;", "notificationService", "Lcom/facebook/business/cloudbridge/notification/NotificationService;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "dataSourceRuleRepository", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRuleRepository;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "dataDestinationRuleRepository", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;Lcom/facebook/business/cloudbridge/notification/NotificationService;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRuleRepository;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRuleRepository;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "application", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getApplication", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "createDiagnosticNotifications", "", "Lcom/facebook/business/cloudbridge/notification/Notification;", "T", "", "rule", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "subjects", "(Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateMessageNotifications", "rulesRepository", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRuleRepository;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetricTrackerForRule", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "runJob", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCapigDiagnosticsService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapigDiagnosticsService.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticsService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n*L\n1#1,132:1\n1863#2,2:133\n1368#2:135\n1454#2,5:136\n1485#2:141\n1510#2,3:142\n1513#2,3:152\n381#3,7:145\n136#4,9:155\n216#4:164\n217#4:166\n145#4:167\n1#5:165\n55#6,5:168\n*S KotlinDebug\n*F\n+ 1 CapigDiagnosticsService.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticsService\n*L\n50#1:133,2\n91#1:135\n91#1:136,5\n96#1:141\n96#1:142,3\n96#1:152,3\n96#1:145,7\n97#1:155,9\n97#1:164\n97#1:166\n97#1:167\n97#1:165\n109#1:168,5\n*E\n"})
public final class CapigDiagnosticsService
extends DiagnosticServiceBase {
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final DataSourceManager dataSourceManager;
    @NotNull
    private final DataDestinationManager dataDestinationManager;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final CapigNotificationDiagnosticRuleRepository<DataSourceDTO> dataSourceRuleRepository;
    @NotNull
    private final CapigNotificationDiagnosticRuleRepository<DataDestinationDTO> dataDestinationRuleRepository;

    @Inject
    public CapigDiagnosticsService(@NotNull CloudBridgeScopes scopes, @NotNull TenantDbDao tenantDbDao, @NotNull DataSourceManager dataSourceManager, @NotNull DataDestinationManager dataDestinationManager, @NotNull NotificationService notificationService, @NotNull CloudbridgeMetrics metrics2, @NotNull CapigNotificationDiagnosticRuleRepository<DataSourceDTO> dataSourceRuleRepository, @NotNull CapigNotificationDiagnosticRuleRepository<DataDestinationDTO> dataDestinationRuleRepository, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceManager, (String)"dataSourceManager");
        Intrinsics.checkNotNullParameter((Object)dataDestinationManager, (String)"dataDestinationManager");
        Intrinsics.checkNotNullParameter((Object)notificationService, (String)"notificationService");
        Intrinsics.checkNotNullParameter((Object)metrics2, (String)"metrics");
        Intrinsics.checkNotNullParameter(dataSourceRuleRepository, (String)"dataSourceRuleRepository");
        Intrinsics.checkNotNullParameter(dataDestinationRuleRepository, (String)"dataDestinationRuleRepository");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        super(scopes, ahpConfigFeatures, notificationService, flags, metrics2);
        this.tenantDbDao = tenantDbDao;
        this.dataSourceManager = dataSourceManager;
        this.dataDestinationManager = dataDestinationManager;
        this.metrics = metrics2;
        this.dataSourceRuleRepository = dataSourceRuleRepository;
        this.dataDestinationRuleRepository = dataDestinationRuleRepository;
    }

    @NotNull
    protected NotificationApplication getApplication() {
        return NotificationApplication.CAPIG;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object runJob(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof runJob.1)) ** GOTO lbl-1000
        var16_2 = $completion;
        if ((var16_2.label & -2147483648) != 0) {
            var16_2.label -= -2147483648;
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
                final /* synthetic */ CapigDiagnosticsService this$0;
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
        var17_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAll((Continuation)$continuation);
                if (v0 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CapigDiagnosticsService)$continuation.L$0;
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
                    it = (Tenant)element$iv;
                    $i$a$-forEach-CapigDiagnosticsService$runJob$2 = false;
                    v1 = it.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getId(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = var5_8;
                    $continuation.L$2 = it;
                    $continuation.label = 2;
                    v2 = DataSourceManager.getDataSourcesForTenant$default(this.dataSourceManager, v1, null, (Continuation)$continuation, 2, null);
                    if (v2 == var17_4) {
                        return var17_4;
                    }
                    ** GOTO lbl49
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDiagnosticsService$runJob$2 = false;
                it = (Tenant)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (CapigDiagnosticsService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl49:
                // 2 sources

                dataSources = (List)v2;
                v3 = it.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getId(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = it;
                $continuation.L$3 = dataSources;
                $continuation.label = 3;
                v4 = DataDestinationManager.getDataDestinationsForTenant$default(this.dataDestinationManager, v3, null, null, (Continuation)$continuation, 4, null);
                if (v4 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl70
            }
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDiagnosticsService$runJob$2 = false;
                dataSources = (List)$continuation.L$3;
                it = (Tenant)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (CapigDiagnosticsService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl70:
                // 2 sources

                dataDestinations = (List)v4;
                v5 = it.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"getId(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = it;
                $continuation.L$3 = dataDestinations;
                $continuation.L$4 = dataSources;
                $continuation.label = 4;
                v6 = this.getExistingMessageNotifications(v5, (Continuation)$continuation);
                if (v6 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl93
            }
            case 4: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDiagnosticsService$runJob$2 = false;
                dataSources = (List)$continuation.L$4;
                dataDestinations = (List)$continuation.L$3;
                it = (Tenant)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (CapigDiagnosticsService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl93:
                // 2 sources

                existingNotifications = (List)v6;
                $continuation.L$0 = this;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = it;
                $continuation.L$3 = dataDestinations;
                $continuation.L$4 = existingNotifications;
                $continuation.label = 5;
                v7 = this.generateMessageNotifications(it, NotificationSubjectType.DATA_SOURCE, this.dataSourceRuleRepository, dataSources, (Continuation<? super List<Notification>>)$continuation);
                if (v7 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl114
            }
            case 5: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDiagnosticsService$runJob$2 = false;
                existingNotifications = (List)$continuation.L$4;
                dataDestinations = (List)$continuation.L$3;
                it = (Tenant)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (CapigDiagnosticsService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl114:
                // 2 sources

                dsNotification = (List)v7;
                $continuation.L$0 = this;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = existingNotifications;
                $continuation.L$3 = dsNotification;
                $continuation.L$4 = null;
                $continuation.label = 6;
                v8 = this.generateMessageNotifications(it, NotificationSubjectType.DATA_DESTINATION, this.dataDestinationRuleRepository, dataDestinations, (Continuation<? super List<Notification>>)$continuation);
                if (v8 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl134
            }
            case 6: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDiagnosticsService$runJob$2 = false;
                dsNotification = (List)$continuation.L$3;
                existingNotifications = (List)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (CapigDiagnosticsService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl134:
                // 2 sources

                ddNotification = (List)v8;
                notificationsToTrigger = CollectionsKt.plus((Collection)dsNotification, (Iterable)ddNotification);
                $continuation.L$0 = this;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = existingNotifications;
                $continuation.L$3 = notificationsToTrigger;
                $continuation.label = 7;
                v9 = this.triggerNotifications(notificationsToTrigger, existingNotifications, (Continuation)$continuation);
                if (v9 == var17_4) {
                    return var17_4;
                }
                ** GOTO lbl154
            }
            case 7: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDiagnosticsService$runJob$2 = false;
                notificationsToTrigger = (List)$continuation.L$3;
                existingNotifications = (List)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (CapigDiagnosticsService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl154:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 8;
                v10 = this.dismissResolvedNotifications(notificationsToTrigger, existingNotifications, (Continuation)$continuation);
                if (v10 != var17_4) ** GOTO lbl26
                return var17_4;
            }
            case 8: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDiagnosticsService$runJob$2 = false;
                var5_8 = (Iterator)$continuation.L$1;
                this = (CapigDiagnosticsService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
                ** GOTO lbl26
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final <T> Object generateMessageNotifications(Tenant var1_1, NotificationSubjectType var2_2, CapigNotificationDiagnosticRuleRepository<T> var3_3, List<? extends T> var4_4, Continuation<? super List<Notification>> $completion) {
        if (!($completion instanceof generateMessageNotifications.1)) ** GOTO lbl-1000
        var23_6 = $completion;
        if ((var23_6.label & -2147483648) != 0) {
            var23_6.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ CapigDiagnosticsService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CapigDiagnosticsService.access$generateMessageNotifications(this.this$0, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var24_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$flatMap$iv = rulesRepository.getRules();
                $i$f$flatMap = false;
                var9_11 = $this$flatMap$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$flatMapTo = false;
                var12_14 = $this$flatMapTo$iv$iv.iterator();
lbl18:
                // 2 sources

                while (var12_14.hasNext()) {
                    element$iv$iv = var12_14.next();
                    it = (CapigNotificationDiagnosticRule)element$iv$iv;
                    $i$a$-flatMap-CapigDiagnosticsService$generateMessageNotifications$diagnosticNotifications$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = subjectType;
                    $continuation.L$3 = subjects;
                    $continuation.L$4 = destination$iv$iv;
                    $continuation.L$5 = var12_14;
                    $continuation.label = 1;
                    v0 = this.createDiagnosticNotifications(it, subjectType, tenant, subjects, (Continuation<? super List<Notification>>)$continuation);
                    if (v0 == var24_8) {
                        return var24_8;
                    }
                    ** GOTO lbl46
                }
                break;
            }
            case 1: {
                $i$f$flatMap = false;
                $i$f$flatMapTo = false;
                $i$a$-flatMap-CapigDiagnosticsService$generateMessageNotifications$diagnosticNotifications$1 = false;
                var12_14 = (Iterator<T>)$continuation.L$5;
                destination$iv$iv = (Collection)$continuation.L$4;
                subjects = (List)$continuation.L$3;
                subjectType = (NotificationSubjectType)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (CapigDiagnosticsService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl46:
                // 2 sources

                list$iv$iv = (List)v0;
                CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                ** GOTO lbl18
            }
        }
        diagnosticNotifications = (List)destination$iv$iv;
        $this$groupBy$iv = diagnosticNotifications;
        $i$f$groupBy = false;
        $this$flatMapTo$iv$iv = $this$groupBy$iv;
        destination$iv$iv = new LinkedHashMap<K, V>();
        $i$f$groupByTo = false;
        var12_14 = $this$groupByTo$iv$iv.iterator();
        while (var12_14.hasNext()) {
            element$iv$iv = var12_14.next();
            it = (Notification)element$iv$iv;
            $i$a$-groupBy-CapigDiagnosticsService$generateMessageNotifications$2 = false;
            key$iv$iv = it.getSubjectId();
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
        $this$mapNotNull$iv = destination$iv$iv;
        $i$f$mapNotNull = false;
        $this$groupByTo$iv$iv = $this$mapNotNull$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$mapNotNullTo = false;
        $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        $i$f$forEach = false;
        var14_17 = $this$forEach$iv$iv$iv.entrySet().iterator();
        while (var14_17.hasNext()) {
            element$iv$iv = element$iv$iv$iv = var14_17.next();
            $i$a$-forEach-MapsKt___MapsKt$mapNotNullTo$1$iv$iv = false;
            it = element$iv$iv;
            $i$a$-mapNotNull-CapigDiagnosticsService$generateMessageNotifications$3 = false;
            if (NotificationUtils.Companion.createAggregateNotificationForSubject((List)it.getValue()) == null) continue;
            $i$a$-let-MapsKt___MapsKt$mapNotNullTo$1$1$iv$iv = false;
            destination$iv$iv.add(it$iv$iv);
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    private final <T> Object createDiagnosticNotifications(CapigNotificationDiagnosticRule<T> var1_1, NotificationSubjectType var2_2, Tenant var3_3, List<? extends T> var4_4, Continuation<? super List<Notification>> $completion) {
        if (!($completion instanceof createDiagnosticNotifications.1)) ** GOTO lbl-1000
        var15_6 = $completion;
        if ((var15_6.label & -2147483648) != 0) {
            var15_6.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ CapigDiagnosticsService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CapigDiagnosticsService.access$createDiagnosticNotifications(this.this$0, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                tracker = this.getMetricTrackerForRule(rule);
                this_$iv = tracker.getMeters().timer();
                $i$f$record = false;
                sample$iv = this_$iv.start();
                $i$a$-record-CapigDiagnosticsService$createDiagnosticNotifications$2 = false;
                $continuation.L$0 = rule;
                $continuation.L$1 = subjectType;
                $continuation.L$2 = tenant;
                $continuation.L$3 = tracker;
                $continuation.L$4 = this_$iv;
                $continuation.L$5 = sample$iv;
                $continuation.label = 1;
                v0 = rule.runWithNotifications(tenant, subjects, (Continuation<? super List<Notification>>)$continuation);
                ** if (v0 != var16_8) goto lbl31
lbl30:
                // 1 sources

                return var16_8;
lbl31:
                // 1 sources

                ** GOTO lbl46
            }
            case 1: {
                $i$f$record = false;
                $i$a$-record-CapigDiagnosticsService$createDiagnosticNotifications$2 = false;
                sample$iv = (Timer.Sample)$continuation.L$5;
                this_$iv = (MetersTimer)$continuation.L$4;
                tracker = (CloudbridgeMetricsTracker)$continuation.L$3;
                tenant = (Tenant)$continuation.L$2;
                subjectType = (NotificationSubjectType)$continuation.L$1;
                rule = (CapigNotificationDiagnosticRule)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl46:
                    // 2 sources

                    result = (List)v0;
                    tracker.getMeters().usageCounter().increment();
                    var13_18 = result;
                    return var13_18;
                    {
                        catch (Throwable var12_19) {
                            throw var12_19;
                        }
                    }
                    finally {
                        this_$iv.stop(sample$iv);
                    }
                }
                catch (Throwable e) {
                    tracker.getMeters().errorCounter().increment();
                    DiagnosticServiceBase.getLogger().error("[Diagnostics][" + subjectType.getLabel() + "][Error] {ruleName:" + rule.getName() + ", tenantName:" + tenant.getName() + ", tenantId=" + tenant.getId() + "}", e);
                    return CollectionsKt.emptyList();
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final <T> CloudbridgeMetricsTracker getMetricTrackerForRule(CapigNotificationDiagnosticRule<T> rule) {
        return CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)("capig_diagnostics_service_rule_" + rule.getName()), (boolean)false, (int)2, null);
    }

    public static final /* synthetic */ Object access$generateMessageNotifications(CapigDiagnosticsService $this, Tenant tenant, NotificationSubjectType subjectType, CapigNotificationDiagnosticRuleRepository rulesRepository, List subjects, Continuation $completion) {
        return $this.generateMessageNotifications(tenant, subjectType, rulesRepository, subjects, (Continuation<? super List<Notification>>)$completion);
    }

    public static final /* synthetic */ Object access$createDiagnosticNotifications(CapigDiagnosticsService $this, CapigNotificationDiagnosticRule rule, NotificationSubjectType subjectType, Tenant tenant, List subjects, Continuation $completion) {
        return $this.createDiagnosticNotifications(rule, subjectType, tenant, subjects, (Continuation<? super List<Notification>>)$completion);
    }
}

