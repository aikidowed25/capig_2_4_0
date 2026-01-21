/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.common.PaginationInput
 *  com.facebook.business.cloudbridge.config.access.NotificationConfigAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.NotificationConfigEntry
 *  com.facebook.business.cloudbridge.config.access.NotificationConfigKey
 *  com.facebook.business.cloudbridge.config.access.NotificationConfigKey$Companion
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodel.role.AgencyRole
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.role.RoleKt
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  com.facebook.business.cloudbridge.notification.Notification
 *  com.facebook.business.cloudbridge.notification.Notification$Companion
 *  com.facebook.business.cloudbridge.notification.NotificationFilter
 *  com.facebook.business.cloudbridge.notification.NotificationResult
 *  com.facebook.business.cloudbridge.notification.NotificationResultStatus
 *  com.facebook.business.cloudbridge.notification.NotificationService
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  io.micrometer.core.instrument.Timer$Sample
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
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.AwaitKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.notification;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.common.PaginationInput;
import com.facebook.business.cloudbridge.config.access.NotificationConfigAccessPatterns;
import com.facebook.business.cloudbridge.config.access.NotificationConfigEntry;
import com.facebook.business.cloudbridge.config.access.NotificationConfigKey;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodel.role.AgencyRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.role.RoleKt;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.notification.NotificationFilter;
import com.facebook.business.cloudbridge.notification.NotificationResult;
import com.facebook.business.cloudbridge.notification.NotificationResultStatus;
import com.facebook.business.cloudbridge.notification.NotificationService;
import com.facebook.business.cloudbridge.notification.NotificationServiceImpl;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import io.micrometer.core.instrument.Timer;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0015J\"\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0015J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0018\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0019JF\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u001b\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\"\u0010\u001f\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001c0\u001b0!\u0012\u0006\u0012\u0004\u0018\u00010\"0 H\u0082@\u00a2\u0006\u0002\u0010#JD\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010+\u001a\u00020,H\u0082@\u00a2\u0006\u0002\u0010-J\"\u0010.\u001a\b\u0012\u0004\u0012\u00020%0\u001b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020%0\u001bH\u0082@\u00a2\u0006\u0002\u00100J4\u00101\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b2\f\u00102\u001a\b\u0012\u0004\u0012\u0002030\u00112\u0006\u0010\u001d\u001a\u00020\u001e2\b\u00104\u001a\u0004\u0018\u000105H\u0082@\u00a2\u0006\u0002\u00106J&\u00107\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u00104\u001a\u0004\u0018\u000105H\u0082@\u00a2\u0006\u0002\u00108J&\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u00104\u001a\u0004\u0018\u000105H\u0096@\u00a2\u0006\u0002\u00108J4\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b2\f\u00102\u001a\b\u0012\u0004\u0012\u0002030\u00112\u0006\u0010\u001d\u001a\u00020\u001e2\b\u00104\u001a\u0004\u0018\u000105H\u0096@\u00a2\u0006\u0002\u00106JN\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u00104\u001a\u0004\u0018\u0001052\u001c\b\u0002\u0010<\u001a\u0016\u0012\u0004\u0012\u00020'\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00110 2\b\b\u0002\u0010+\u001a\u00020,H\u0082@\u00a2\u0006\u0002\u0010=J \u0010>\u001a\b\u0012\u0004\u0012\u00020'0\u00112\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010*\u001a\u0004\u0018\u00010\nH\u0002J.\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\b\u00104\u001a\u0004\u0018\u0001052\u0006\u0010&\u001a\u00020'H\u0002J\u0018\u0010A\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010B\u001a\u00020\nH\u0002J\u0018\u0010C\u001a\u00020\n2\u0006\u0010D\u001a\u00020E2\u0006\u0010\u0018\u001a\u00020\u0014H\u0002J\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0018\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0019J\"\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b*\b\u0012\u0004\u0012\u00020%0\u00112\b\u0010H\u001a\u0004\u0018\u00010\nH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006I"}, d2={"Lcom/facebook/business/cloudbridge/notification/NotificationServiceImpl;", "Lcom/facebook/business/cloudbridge/notification/NotificationService;", "notificationConfigAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/NotificationConfigAccessPatterns;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "(Lcom/facebook/business/cloudbridge/config/access/NotificationConfigAccessPatterns;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;)V", "dismissTracker", "", "getTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "logger", "Lmu/KLogger;", "triggerTracker", "batchDismissNotifications", "", "Lcom/facebook/business/cloudbridge/notification/NotificationResult;", "notifications", "Lcom/facebook/business/cloudbridge/notification/Notification;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "batchTriggerNotifications", "dismissNotification", "notification", "(Lcom/facebook/business/cloudbridge/notification/Notification;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeWithTracking", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "Notification", "filter", "Lcom/facebook/business/cloudbridge/notification/NotificationFilter;", "action", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/facebook/business/cloudbridge/notification/NotificationFilter;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEntries", "Lcom/facebook/business/cloudbridge/config/access/NotificationConfigEntry;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "pageLimit", "", "exclusiveStartKey", "shouldFilterForAgencyUser", "", "(Lcom/facebook/business/cloudbridge/notification/NotificationFilter;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;Ljava/lang/Integer;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filterNotificationsForAgencyUser", "notificationPage", "(Lcom/facebook/business/cloudbridge/common/EntityPage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNotificationsForAdvertiserUser", "roles", "Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "paginationInput", "Lcom/facebook/business/cloudbridge/common/PaginationInput;", "(Ljava/util/List;Lcom/facebook/business/cloudbridge/notification/NotificationFilter;Lcom/facebook/business/cloudbridge/common/PaginationInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNotificationsForAgencyUser", "(Lcom/facebook/business/cloudbridge/notification/NotificationFilter;Lcom/facebook/business/cloudbridge/common/PaginationInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNotificationsForTenant", "getNotificationsForUser", "getNotificationsImpl", "getTenantsToProcess", "(Lcom/facebook/business/cloudbridge/notification/NotificationFilter;Lcom/facebook/business/cloudbridge/common/PaginationInput;Lkotlin/jvm/functions/Function1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRelevantSeverities", "getRemainingTenantsForSeverity", "allTenants", "getTrackerWithNotificationType", "notificationType", "putNotification", "key", "Lcom/facebook/business/cloudbridge/config/access/NotificationConfigKey;", "triggerNotification", "toNotificationsPage", "lastEvaluatedKey", "signals.cloudbridge.v2.libs.cb-notification.jar-java17"})
@SourceDebugExtension(value={"SMAP\nNotificationServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationServiceImpl.kt\ncom/facebook/business/cloudbridge/notification/NotificationServiceImpl\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,363:1\n59#2,2:364\n61#2:369\n62#2,2:375\n66#2:378\n59#2,2:382\n61#2:387\n62#2,2:390\n66#2:393\n59#2,2:394\n61#2:399\n62#2,2:405\n66#2:408\n55#3,3:366\n59#3:377\n55#3,3:384\n59#3:392\n55#3,3:396\n59#3:407\n1#4:370\n1#4:388\n1#4:389\n1#4:400\n1557#5:371\n1628#5,3:372\n1755#5,3:379\n1557#5:401\n1628#5,3:402\n1368#5:409\n1454#5,5:410\n774#5:415\n865#5,2:416\n1557#5:418\n1628#5,3:419\n360#5,7:422\n*S KotlinDebug\n*F\n+ 1 NotificationServiceImpl.kt\ncom/facebook/business/cloudbridge/notification/NotificationServiceImpl\n*L\n43#1:364,2\n43#1:369\n43#1:375,2\n43#1:378\n223#1:382,2\n223#1:387\n223#1:390,2\n223#1:393\n239#1:394,2\n239#1:399\n239#1:405,2\n239#1:408\n43#1:366,3\n43#1:377\n223#1:384,3\n223#1:392\n239#1:396,3\n239#1:407\n43#1:370\n223#1:388\n239#1:400\n44#1:371\n44#1:372,3\n108#1:379,3\n240#1:401\n240#1:402,3\n254#1:409\n254#1:410,5\n314#1:415\n314#1:416,2\n324#1:418\n324#1:419,3\n359#1:422,7\n*E\n"})
public final class NotificationServiceImpl
implements NotificationService {
    @NotNull
    private final NotificationConfigAccessPatterns notificationConfigAccessPatterns;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final CloudbridgeMetricsTracker getTracker;
    @NotNull
    private final String triggerTracker;
    @NotNull
    private final String dismissTracker;
    @NotNull
    private final KLogger logger;

    @Inject
    public NotificationServiceImpl(@NotNull NotificationConfigAccessPatterns notificationConfigAccessPatterns, @NotNull CloudbridgeMetrics metrics, @NotNull TenantDbDao tenantDbDao) {
        Intrinsics.checkNotNullParameter((Object)notificationConfigAccessPatterns, (String)"notificationConfigAccessPatterns");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        this.notificationConfigAccessPatterns = notificationConfigAccessPatterns;
        this.metrics = metrics;
        this.tenantDbDao = tenantDbDao;
        this.getTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)"notification_get", (boolean)false, (int)2, null);
        this.triggerTracker = "notification_trigger";
        this.dismissTracker = "notification_dismiss";
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    private final CloudbridgeMetricsTracker getTrackerWithNotificationType(String action, String notificationType) {
        return CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)(action + ":" + notificationType), (boolean)false, (int)2, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @Nullable
    public Object triggerNotification(@NotNull Notification notification, @NotNull Continuation<? super List<NotificationResult>> $completion) {
        List list;
        CloudbridgeMetricsTracker this_$iv = this.getTrackerWithNotificationType(this.triggerTracker, notification.getNotificationType());
        boolean $i$f$track = false;
        if (((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) {
            MetersTimer this_$iv$iv = this_$iv.getMeters().timer();
            boolean $i$f$record = false;
            Timer.Sample sample$iv$iv = this_$iv$iv.start();
            try {
                Object object;
                boolean bl = false;
                Object object2 = this_$iv;
                try {
                    void $this$mapTo$iv$iv;
                    CloudbridgeMetricsTracker $this$track_u24lambda_u242_u24lambda_u240$iv = object2;
                    boolean bl2 = false;
                    CloudbridgeMetricsTracker it = UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                    boolean bl3 = false;
                    Iterable $this$map$iv = notification.getDeliveryChannels();
                    boolean $i$f$map = false;
                    Iterable iterable = $this$map$iv;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    boolean $i$f$mapTo = false;
                    for (Object item$iv$iv : $this$mapTo$iv$iv) {
                        Object object3;
                        Object $this$triggerNotification_u24lambda_u243_u24lambda_u242_u24lambda_u240;
                        void channel;
                        NotificationChannel notificationChannel = (NotificationChannel)item$iv$iv;
                        Collection collection = destination$iv$iv;
                        boolean bl4 = false;
                        Object object4 = notification.getTenantId();
                        String string = notification.getSubjectId();
                        NotificationSeverity notificationSeverity = notification.getSeverity();
                        List list2 = notification.getAdditionalIds();
                        String string2 = notification.getNotificationType();
                        NotificationConfigKey configKey = new NotificationConfigKey((NotificationChannel)channel, notificationSeverity, (String)object4, string, string2, list2);
                        object4 = this;
                        try {
                            $this$triggerNotification_u24lambda_u243_u24lambda_u242_u24lambda_u240 = (NotificationServiceImpl)object4;
                            boolean bl5 = false;
                            $this$triggerNotification_u24lambda_u243_u24lambda_u242_u24lambda_u240 = Result.constructor-impl((Object)new NotificationResult(super.putNotification(configKey, notification), NotificationResultStatus.SUCCESS, null, 4, null));
                        }
                        catch (Throwable bl5) {
                            $this$triggerNotification_u24lambda_u243_u24lambda_u242_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl5));
                        }
                        object4 = $this$triggerNotification_u24lambda_u243_u24lambda_u242_u24lambda_u240;
                        if (Result.exceptionOrNull-impl((Object)object4) == null) {
                            object3 = object4;
                        } else {
                            Throwable e;
                            boolean bl6 = false;
                            this.logger.error("Error while triggering notification: " + notification, e);
                            object3 = new NotificationResult(configKey.getNotificationId(), NotificationResultStatus.FAILURE, e.getMessage());
                        }
                        collection.add((NotificationResult)object3);
                    }
                    object = Result.constructor-impl((Object)((List)destination$iv$iv));
                }
                catch (Throwable bl2) {
                    object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl2));
                }
                object2 = object;
                Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
                if (throwable != null) {
                    Throwable it$iv = throwable;
                    boolean bl7 = false;
                    this_$iv.getMeters().errorCounter().increment();
                }
                ResultKt.throwOnFailure((Object)object2);
                Object object5 = object2;
                list = object5;
            }
            finally {
                this_$iv$iv.stop(sample$iv$iv);
            }
        }
        CloudbridgeMetricsTracker it = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        boolean bl = false;
        Iterable $this$map$iv = notification.getDeliveryChannels();
        boolean $i$f$map = false;
        Iterable $this$mapTo$iv$iv = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Object object;
            Object $this$triggerNotification_u24lambda_u243_u24lambda_u242_u24lambda_u240;
            NotificationChannel channel = (NotificationChannel)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl8 = false;
            Object object6 = notification.getTenantId();
            Object e = notification.getSubjectId();
            NotificationSeverity bl6 = notification.getSeverity();
            List list3 = notification.getAdditionalIds();
            String string = notification.getNotificationType();
            NotificationConfigKey configKey = new NotificationConfigKey(channel, bl6, (String)object6, (String)e, string, list3);
            object6 = this;
            try {
                $this$triggerNotification_u24lambda_u243_u24lambda_u242_u24lambda_u240 = (NotificationServiceImpl)object6;
                boolean bl9 = false;
                $this$triggerNotification_u24lambda_u243_u24lambda_u242_u24lambda_u240 = Result.constructor-impl((Object)new NotificationResult(super.putNotification(configKey, notification), NotificationResultStatus.SUCCESS, null, 4, null));
            }
            catch (Throwable bl9) {
                $this$triggerNotification_u24lambda_u243_u24lambda_u242_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl9));
            }
            object6 = $this$triggerNotification_u24lambda_u243_u24lambda_u242_u24lambda_u240;
            Throwable throwable = Result.exceptionOrNull-impl((Object)object6);
            if (throwable == null) {
                object = object6;
            } else {
                e = throwable;
                boolean bl10 = false;
                this.logger.error("Error while triggering notification: " + notification, (Throwable)e);
                object = new NotificationResult(configKey.getNotificationId(), NotificationResultStatus.FAILURE, ((Throwable)e).getMessage());
            }
            collection.add((NotificationResult)object);
        }
        list = (List)destination$iv$iv;
        return list;
    }

    @Nullable
    public Object batchTriggerNotifications(@NotNull List<Notification> notifications, @NotNull Continuation<? super List<NotificationResult>> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends NotificationResult>>, Object>(notifications, this, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ List<Notification> $notifications;
            final /* synthetic */ NotificationServiceImpl this$0;
            {
                this.$notifications = $notifications;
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
                        void $this$mapTo$iv$iv;
                        ResultKt.throwOnFailure((Object)object);
                        CoroutineScope $this$coroutineScope = (CoroutineScope)this.L$0;
                        Iterable $this$map$iv = this.$notifications;
                        NotificationServiceImpl notificationServiceImpl = this.this$0;
                        boolean $i$f$map = false;
                        Iterable iterable = $this$map$iv;
                        Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        boolean $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            void notification;
                            Notification notification2 = (Notification)item$iv$iv;
                            Collection collection = destination$iv$iv;
                            boolean bl = false;
                            collection.add(BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends NotificationResult>>, Object>(notificationServiceImpl, (Notification)notification, null){
                                int label;
                                final /* synthetic */ NotificationServiceImpl this$0;
                                final /* synthetic */ Notification $notification;
                                {
                                    this.this$0 = $receiver;
                                    this.$notification = $notification;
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
                                            Object object3 = this.this$0.triggerNotification(this.$notification, (Continuation<? super List<NotificationResult>>)((Continuation)this));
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

                                public final Object invoke(CoroutineScope p1, Continuation<? super List<NotificationResult>> p2) {
                                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }), (int)3, null));
                        }
                        this.label = 1;
                        Object object3 = AwaitKt.awaitAll((Collection)((List)destination$iv$iv), (Continuation)((Continuation)this));
                        if (object3 != object2) return CollectionsKt.flatten((Iterable)((Iterable)object3));
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return CollectionsKt.flatten((Iterable)((Iterable)object3));
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super List<NotificationResult>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    private final String putNotification(NotificationConfigKey key, Notification notification) {
        Instant currentTime = Instant.now();
        NotificationConfig config = new NotificationConfig(notification.getApp(), currentTime.getEpochSecond(), notification.getSubjectType(), notification.getAdditionalData());
        Instant instant = currentTime.plusSeconds(notification.getRetention());
        Intrinsics.checkNotNullExpressionValue((Object)instant, (String)"plusSeconds(...)");
        return this.notificationConfigAccessPatterns.createNotificationConfig(key, config, instant);
    }

    @Nullable
    public Object getNotificationsForTenant(@NotNull NotificationFilter filter, @Nullable PaginationInput paginationInput, @NotNull Continuation<? super EntityPage<Notification>> $completion) {
        return NotificationServiceImpl.getNotificationsImpl$default(this, filter, paginationInput, null, false, $completion, 12, null);
    }

    @Nullable
    public Object getNotificationsForUser(@NotNull List<? extends Role> roles, @NotNull NotificationFilter filter, @Nullable PaginationInput paginationInput, @NotNull Continuation<? super EntityPage<Notification>> $completion) {
        boolean bl;
        block4: {
            Iterable $this$any$iv = roles;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    Role it = (Role)element$iv;
                    boolean bl2 = false;
                    if (!(it instanceof AgencyRole)) continue;
                    bl = true;
                    break block4;
                }
                bl = false;
            }
        }
        if (bl) {
            return this.getNotificationsForAgencyUser(filter, paginationInput, $completion);
        }
        return this.getNotificationsForAdvertiserUser(roles, filter, paginationInput, $completion);
    }

    private final Object getNotificationsForAdvertiserUser(List<? extends Role> roles, NotificationFilter filter, PaginationInput paginationInput, Continuation<? super EntityPage<Notification>> $completion) {
        List allTenants = RoleKt.getTenantIdsForUserRoles(roles);
        return this.getNotificationsImpl(filter, paginationInput, (Function1<? super NotificationSeverity, ? extends List<String>>)((Function1)new Function1<NotificationSeverity, List<? extends String>>(this, (List<String>)allTenants, paginationInput){
            final /* synthetic */ NotificationServiceImpl this$0;
            final /* synthetic */ List<String> $allTenants;
            final /* synthetic */ PaginationInput $paginationInput;
            {
                this.this$0 = $receiver;
                this.$allTenants = $allTenants;
                this.$paginationInput = $paginationInput;
                super(1);
            }

            public final List<String> invoke(NotificationSeverity severity) {
                Intrinsics.checkNotNullParameter((Object)severity, (String)"severity");
                return NotificationServiceImpl.access$getRemainingTenantsForSeverity(this.this$0, this.$allTenants, this.$paginationInput, severity);
            }
        }), false, $completion);
    }

    private final List<String> getRemainingTenantsForSeverity(List<String> allTenants, PaginationInput paginationInput, NotificationSeverity severity) {
        String exclusiveStartKey;
        PaginationInput paginationInput2 = paginationInput;
        String string = exclusiveStartKey = paginationInput2 != null ? paginationInput2.getAfter() : null;
        if (exclusiveStartKey != null && Intrinsics.areEqual((Object)severity.name(), (Object)NotificationConfigKey.Companion.getSeverityFromSortKey(exclusiveStartKey))) {
            int startIndex = CollectionsKt.indexOf(allTenants, (Object)NotificationConfigKey.Companion.getTenantIdFromSortKey(exclusiveStartKey));
            return allTenants.subList(startIndex + 1, allTenants.size());
        }
        return allTenants;
    }

    private final Object getNotificationsForAgencyUser(NotificationFilter filter, PaginationInput paginationInput, Continuation<? super EntityPage<Notification>> $completion) {
        return NotificationServiceImpl.getNotificationsImpl$default(this, filter, paginationInput, null, true, $completion, 4, null);
    }

    /*
     * Unable to fully structure code
     */
    private final Object getNotificationsImpl(NotificationFilter var1_1, PaginationInput var2_2, Function1<? super NotificationSeverity, ? extends List<String>> var3_3, boolean var4_4, Continuation<? super EntityPage<Notification>> $completion) {
        if (!($completion instanceof getNotificationsImpl.1)) ** GOTO lbl-1000
        var19_6 = $completion;
        if ((var19_6.label & -2147483648) != 0) {
            var19_6.label -= -2147483648;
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
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ NotificationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return NotificationServiceImpl.access$getNotificationsImpl(this.this$0, null, null, null, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var20_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = paginationInput;
                pageLimit = v0 != null ? v0.getFirst() : null;
                v1 = paginationInput;
                severities = this.getRelevantSeverities(filter, v1 != null ? v1.getAfter() : null);
                entries = new ArrayList<E>();
                lastEvaluatedKey = null;
                var10_13 = severities.iterator();
                while (var10_13.hasNext()) {
                    severity = var10_13.next();
                    tenantsToProcess = (List)getTenantsToProcess.invoke((Object)severity);
                    var13_16 = tenantsToProcess.iterator();
lbl23:
                    // 2 sources

                    while (var13_16.hasNext()) {
                        tenantId = (String)var13_16.next();
                        v2 = pageLimit;
                        v3 = paginationInput;
                        $continuation.L$0 = this;
                        $continuation.L$1 = filter;
                        $continuation.L$2 = paginationInput;
                        $continuation.L$3 = getTenantsToProcess;
                        $continuation.L$4 = pageLimit;
                        $continuation.L$5 = entries;
                        $continuation.L$6 = var10_13;
                        $continuation.L$7 = severity;
                        $continuation.L$8 = var13_16;
                        $continuation.Z$0 = shouldFilterForAgencyUser;
                        $continuation.label = 1;
                        v4 = this.fetchEntries(NotificationFilter.copy$default((NotificationFilter)filter, null, (String)tenantId, null, null, null, (int)29, null), severity, v2 != null ? Boxing.boxInt((int)(v2 - entries.size())) : null, v3 != null ? v3.getAfter() : null, shouldFilterForAgencyUser != false, (Continuation<? super EntityPage<NotificationConfigEntry>>)$continuation);
                        if (v4 == var20_8) {
                            return var20_8;
                        }
                        ** GOTO lbl57
                    }
                }
                ** GOTO lbl64
            }
            case 1: {
                shouldFilterForAgencyUser = $continuation.Z$0;
                var13_16 = (Iterator<E>)$continuation.L$8;
                severity = (NotificationSeverity)$continuation.L$7;
                var10_13 = (Iterator<NotificationSeverity>)$continuation.L$6;
                entries = (List)$continuation.L$5;
                pageLimit = (Integer)$continuation.L$4;
                getTenantsToProcess = (Function1)$continuation.L$3;
                paginationInput = (PaginationInput)$continuation.L$2;
                filter = (NotificationFilter)$continuation.L$1;
                this = (NotificationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl57:
                // 2 sources

                var15_18 = (EntityPage)v4;
                partialEntries = var15_18.component1();
                partialLastEvaluatedKey = var15_18.component2();
                entries.addAll(partialEntries);
                lastEvaluatedKey = partialLastEvaluatedKey;
                if (pageLimit == null || entries.size() != pageLimit.intValue()) ** GOTO lbl23
lbl64:
                // 2 sources

                return this.toNotificationsPage(entries, lastEvaluatedKey);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object getNotificationsImpl$default(NotificationServiceImpl notificationServiceImpl, NotificationFilter notificationFilter, PaginationInput paginationInput, Function1 function1, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            function1 = (Function1)new Function1<NotificationSeverity, List<? extends String>>(notificationFilter){
                final /* synthetic */ NotificationFilter $filter;
                {
                    this.$filter = $filter;
                    super(1);
                }

                public final List<String> invoke(NotificationSeverity it) {
                    Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                    return CollectionsKt.listOf((Object)this.$filter.getTenantId());
                }
            };
        }
        if ((n & 8) != 0) {
            bl = false;
        }
        return notificationServiceImpl.getNotificationsImpl(notificationFilter, paginationInput, (Function1<? super NotificationSeverity, ? extends List<String>>)function1, bl, (Continuation<? super EntityPage<Notification>>)continuation);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final <Notification> Object executeWithTracking(NotificationFilter var1_1, Function1<? super Continuation<? super EntityPage<Notification>>, ? extends Object> var2_2, Continuation<? super EntityPage<Notification>> $completion) {
        if (!($completion instanceof executeWithTracking.1)) ** GOTO lbl-1000
        var20_4 = $completion;
        if ((var20_4.label & -2147483648) != 0) {
            var20_4.label -= -2147483648;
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
                final /* synthetic */ NotificationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return NotificationServiceImpl.access$executeWithTracking(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var21_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.getTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) ** GOTO lbl100
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var10_17 /* !! */  = this_$iv;
                try {
                    $this$track_u24lambda_u242_u24lambda_u240$iv = var10_17 /* !! */ ;
                    $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                    UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                    $i$a$-track-NotificationServiceImpl$executeWithTracking$2 = false;
                    var14_26 = this;
                    try {
                        (NotificationServiceImpl)var14_26;
                        $i$a$-runCatching-NotificationServiceImpl$executeWithTracking$2$1 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = filter;
                        $continuation.L$2 = this_$iv;
                        $continuation.L$3 = this_$iv$iv;
                        $continuation.L$4 = sample$iv$iv;
                        $continuation.label = 1;
                        v0 = action.invoke($continuation);
                    }
                    catch (Throwable $i$a$-runCatching-NotificationServiceImpl$executeWithTracking$2$1) {
                        var15_35 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-NotificationServiceImpl$executeWithTracking$2$1));
                        ** GOTO lbl75
                    }
                }
                catch (Throwable var12_21) {
                    var11_18 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var12_21));
                    ** GOTO lbl91
                }
                v1 = v0;
                if (v0 == var21_6) {
                    return var21_6;
                }
                ** GOTO lbl74
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-NotificationServiceImpl$executeWithTracking$2 = false;
                $i$a$-runCatching-NotificationServiceImpl$executeWithTracking$2$1 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$4;
                this_$iv$iv = (MetersTimer)$continuation.L$3;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$2;
                filter = (NotificationFilter)$continuation.L$1;
                this = (NotificationServiceImpl)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl74:
                    // 2 sources

                    var15_35 = Result.constructor-impl((Object)((EntityPage)v1));
                }
lbl75:
                // 2 sources

                var14_26 = var15_35;
                if (Result.isSuccess-impl((Object)var14_26)) {
                    result = (EntityPage)var14_26;
                    $i$a$-onSuccess-NotificationServiceImpl$executeWithTracking$2$2 = false;
                    this.getTracker.getMeters().usageCounter().increment((double)result.getItems().size());
                }
                v2 = Result.exceptionOrNull-impl((Object)var14_26);
                if (v2 == null) {
                    v3 = var14_26;
                } else {
                    e = v2;
                    $i$a$-getOrElse-NotificationServiceImpl$executeWithTracking$2$3 = false;
                    this.logger.error("Error while getting notifications with filters: [TenantId: " + filter.getTenantId() + ", Channel: " + filter.getChannel() + ", Severity: " + filter.getSeverity() + ", App: " + filter.getApp() + ", SubjectId: " + filter.getSubjectId() + "]", e);
                    v3 = new EntityPage(CollectionsKt.emptyList(), null);
                }
                var11_18 = Result.constructor-impl((Object)((EntityPage)v3));
lbl91:
                // 2 sources

                var10_17 /* !! */  = var11_18;
                if (Result.exceptionOrNull-impl((Object)var10_17 /* !! */ ) != null) {
                    $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                    this_$iv.getMeters().errorCounter().increment();
                }
                ResultKt.throwOnFailure((Object)var10_17 /* !! */ );
                var18_38 /* !! */  = var10_17 /* !! */ ;
                v4 = var18_38 /* !! */ ;
                return v4;
            }
lbl100:
            // 1 sources

            CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
            $i$a$-track-NotificationServiceImpl$executeWithTracking$2 = false;
            var14_27 = this;
            try {
                $i$a$-runCatching-NotificationServiceImpl$executeWithTracking$2$1 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = filter;
                $continuation.label = 2;
                v5 = action.invoke($continuation);
            }
            catch (Throwable $i$a$-runCatching-NotificationServiceImpl$executeWithTracking$2$1) {
                e = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-NotificationServiceImpl$executeWithTracking$2$1));
                ** GOTO lbl132
            }
            v6 = v5;
            if (v5 == var21_6) {
                return var21_6;
            }
            ** GOTO lbl131
            case 2: {
                $i$f$track = false;
                $i$a$-track-NotificationServiceImpl$executeWithTracking$2 = false;
                $i$a$-runCatching-NotificationServiceImpl$executeWithTracking$2$1 = false;
                filter = (NotificationFilter)$continuation.L$1;
                this = (NotificationServiceImpl)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)$result);
                    v6 = $result;
lbl131:
                    // 2 sources

                    e = Result.constructor-impl((Object)((EntityPage)v6));
                }
lbl132:
                // 2 sources

                var14_27 = e;
                if (Result.isSuccess-impl((Object)var14_27)) {
                    result = (EntityPage)var14_27;
                    $i$a$-onSuccess-NotificationServiceImpl$executeWithTracking$2$2 = false;
                    this.getTracker.getMeters().usageCounter().increment((double)result.getItems().size());
                }
                v7 = Result.exceptionOrNull-impl((Object)var14_27);
                if (v7 == null) {
                    v8 = var14_27;
                } else {
                    e = v7;
                    $i$a$-getOrElse-NotificationServiceImpl$executeWithTracking$2$3 = false;
                    this.logger.error("Error while getting notifications with filters: [TenantId: " + filter.getTenantId() + ", Channel: " + filter.getChannel() + ", Severity: " + filter.getSeverity() + ", App: " + filter.getApp() + ", SubjectId: " + filter.getSubjectId() + "]", (Throwable)e);
                    v8 = new EntityPage(CollectionsKt.emptyList(), null);
                }
                v4 = (EntityPage)v8;
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @Nullable
    public Object dismissNotification(@NotNull Notification notification, @NotNull Continuation<? super List<NotificationResult>> $completion) {
        List list;
        CloudbridgeMetricsTracker this_$iv = this.getTrackerWithNotificationType(this.dismissTracker, notification.getNotificationType());
        boolean $i$f$track = false;
        if (((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) {
            MetersTimer this_$iv$iv = this_$iv.getMeters().timer();
            boolean $i$f$record = false;
            Timer.Sample sample$iv$iv = this_$iv$iv.start();
            try {
                Object object;
                boolean bl = false;
                Object object2 = this_$iv;
                try {
                    void $this$mapTo$iv$iv;
                    CloudbridgeMetricsTracker $this$track_u24lambda_u242_u24lambda_u240$iv = object2;
                    boolean bl2 = false;
                    CloudbridgeMetricsTracker it = UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                    boolean bl3 = false;
                    Iterable $this$map$iv = Notification.Companion.toNotificationConfigKeys(notification);
                    boolean $i$f$map = false;
                    Iterable iterable = $this$map$iv;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    boolean $i$f$mapTo = false;
                    for (Object item$iv$iv : $this$mapTo$iv$iv) {
                        NotificationResult notificationResult;
                        void configKey;
                        NotificationConfigKey notificationConfigKey = (NotificationConfigKey)item$iv$iv;
                        Collection collection = destination$iv$iv;
                        boolean bl4 = false;
                        String notificationId = configKey.getNotificationId();
                        try {
                            this.notificationConfigAccessPatterns.deleteNotificationConfig((NotificationConfigKey)configKey);
                            notificationResult = new NotificationResult(notificationId, NotificationResultStatus.SUCCESS, null, 4, null);
                        }
                        catch (Exception e) {
                            this.logger.error("Error while dismissing notification: " + notification, (Throwable)e);
                            notificationResult = new NotificationResult(notificationId, NotificationResultStatus.FAILURE, e.getMessage());
                        }
                        collection.add(notificationResult);
                    }
                    object = Result.constructor-impl((Object)((List)destination$iv$iv));
                }
                catch (Throwable bl2) {
                    object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl2));
                }
                object2 = object;
                Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
                if (throwable != null) {
                    Throwable it$iv = throwable;
                    boolean bl5 = false;
                    this_$iv.getMeters().errorCounter().increment();
                }
                ResultKt.throwOnFailure((Object)object2);
                Object object3 = object2;
                list = object3;
            }
            finally {
                this_$iv$iv.stop(sample$iv$iv);
            }
        }
        CloudbridgeMetricsTracker it = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        boolean bl = false;
        Iterable $this$map$iv = Notification.Companion.toNotificationConfigKeys(notification);
        boolean $i$f$map = false;
        Iterable $this$mapTo$iv$iv = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            NotificationResult notificationResult;
            NotificationConfigKey configKey = (NotificationConfigKey)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl6 = false;
            String notificationId = configKey.getNotificationId();
            try {
                this.notificationConfigAccessPatterns.deleteNotificationConfig(configKey);
                notificationResult = new NotificationResult(notificationId, NotificationResultStatus.SUCCESS, null, 4, null);
            }
            catch (Exception e) {
                this.logger.error("Error while dismissing notification: " + notification, (Throwable)e);
                notificationResult = new NotificationResult(notificationId, NotificationResultStatus.FAILURE, e.getMessage());
            }
            collection.add(notificationResult);
        }
        list = (List)destination$iv$iv;
        return list;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object batchDismissNotifications(@NotNull List<Notification> var1_1, @NotNull Continuation<? super List<NotificationResult>> $completion) {
        if (!($completion instanceof batchDismissNotifications.1)) ** GOTO lbl-1000
        var13_3 = $completion;
        if ((var13_3.label & -2147483648) != 0) {
            var13_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ NotificationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.batchDismissNotifications(null, (Continuation<? super List<NotificationResult>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$flatMap$iv = (Iterable)notifications;
                $i$f$flatMap = false;
                var5_8 = $this$flatMap$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$flatMapTo = false;
                var8_11 = $this$flatMapTo$iv$iv.iterator();
lbl18:
                // 2 sources

                while (var8_11.hasNext()) {
                    element$iv$iv = var8_11.next();
                    it = (Notification)element$iv$iv;
                    $i$a$-flatMap-NotificationServiceImpl$batchDismissNotifications$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = destination$iv$iv;
                    $continuation.L$2 = var8_11;
                    $continuation.label = 1;
                    v0 = this.dismissNotification(it, (Continuation<? super List<NotificationResult>>)$continuation);
                    if (v0 == var14_5) {
                        return var14_5;
                    }
                    ** GOTO lbl40
                }
                break;
            }
            case 1: {
                $i$f$flatMap = false;
                $i$f$flatMapTo = false;
                $i$a$-flatMap-NotificationServiceImpl$batchDismissNotifications$2 = false;
                var8_11 = (Iterator<T>)$continuation.L$2;
                destination$iv$iv = (Collection)$continuation.L$1;
                this = (NotificationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl40:
                // 2 sources

                list$iv$iv = (List)v0;
                CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                ** GOTO lbl18
            }
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object fetchEntries(NotificationFilter filter, NotificationSeverity severity, Integer pageLimit, String exclusiveStartKey, boolean shouldFilterForAgencyUser, Continuation<? super EntityPage<NotificationConfigEntry>> $completion) {
        return this.executeWithTracking(filter, (Function1)new Function1<Continuation<? super EntityPage<NotificationConfigEntry>>, Object>(this, filter, severity, pageLimit, exclusiveStartKey, shouldFilterForAgencyUser, null){
            int label;
            final /* synthetic */ NotificationServiceImpl this$0;
            final /* synthetic */ NotificationFilter $filter;
            final /* synthetic */ NotificationSeverity $severity;
            final /* synthetic */ Integer $pageLimit;
            final /* synthetic */ String $exclusiveStartKey;
            final /* synthetic */ boolean $shouldFilterForAgencyUser;
            {
                this.this$0 = $receiver;
                this.$filter = $filter;
                this.$severity = $severity;
                this.$pageLimit = $pageLimit;
                this.$exclusiveStartKey = $exclusiveStartKey;
                this.$shouldFilterForAgencyUser = $shouldFilterForAgencyUser;
                super(1, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var14_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        result = NotificationServiceImpl.access$getNotificationConfigAccessPatterns$p(this.this$0).getNotificationConfigBySortKeyBeginsWith(this.$filter.getChannel(), NotificationConfigKey.Companion.buildSortKeyBeginsWith$default((NotificationConfigKey.Companion)NotificationConfigKey.Companion, (NotificationSeverity)this.$severity, (String)this.$filter.getTenantId(), (String)this.$filter.getSubjectId(), null, null, (int)24, null), this.$pageLimit, this.$exclusiveStartKey);
                        if (!this.$shouldFilterForAgencyUser) ** GOTO lbl16
                        this.label = 1;
                        v0 = NotificationServiceImpl.access$filterNotificationsForAgencyUser(this.this$0, result, (Continuation)this);
                        if (v0 == var14_2) {
                            return var14_2;
                        }
                        ** GOTO lbl15
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl15:
                        // 2 sources

                        result = (EntityPage)v0;
lbl16:
                        // 2 sources

                        if (this.$filter.getApp() != null) {
                            var3_4 = result.getItems();
                            var4_5 = this.$filter;
                            var13_6 = result;
                            $i$f$filter = false;
                            var6_8 = $this$filter$iv;
                            destination$iv$iv = new ArrayList<E>();
                            $i$f$filterTo = false;
                            for (T element$iv$iv : $this$filterTo$iv$iv) {
                                configEntry = (NotificationConfigEntry)element$iv$iv;
                                $i$a$-filter-NotificationServiceImpl$fetchEntries$2$1 = false;
                                if (!(configEntry.getConfig().getApp() == var4_5.getApp())) continue;
                                destination$iv$iv.add(element$iv$iv);
                            }
                            return EntityPage.copy$default((EntityPage)var13_6, (List)((List)destination$iv$iv), null, (int)2, null);
                        }
                        return result;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(Continuation<? super EntityPage<NotificationConfigEntry>> p1) {
                return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
            }
        }, $completion);
    }

    static /* synthetic */ Object fetchEntries$default(NotificationServiceImpl notificationServiceImpl, NotificationFilter notificationFilter, NotificationSeverity notificationSeverity, Integer n, String string, boolean bl, Continuation continuation, int n2, Object object) {
        if ((n2 & 8) != 0) {
            string = null;
        }
        if ((n2 & 0x10) != 0) {
            bl = false;
        }
        return notificationServiceImpl.fetchEntries(notificationFilter, notificationSeverity, n, string, bl, (Continuation<? super EntityPage<NotificationConfigEntry>>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    private final Object filterNotificationsForAgencyUser(EntityPage<NotificationConfigEntry> var1_1, Continuation<? super EntityPage<NotificationConfigEntry>> $completion) {
        if (!($completion instanceof filterNotificationsForAgencyUser.1)) ** GOTO lbl-1000
        var15_3 = $completion;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ NotificationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return NotificationServiceImpl.access$filterNotificationsForAgencyUser(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = notificationPage;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAllPartnerAllowedTenantIds((Continuation)$continuation);
                if (v0 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                notificationPage = (EntityPage)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                allPartnerAllowedTenants = CollectionsKt.plus((Collection)((Collection)v0), (Object)"SYSTEM");
                var4_7 = notificationPage.getItems();
                var13_8 = notificationPage;
                $i$f$filter = false;
                var6_10 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    configEntry = (NotificationConfigEntry)element$iv$iv;
                    $i$a$-filter-NotificationServiceImpl$filterNotificationsForAgencyUser$2 = false;
                    if (!allPartnerAllowedTenants.contains(configEntry.getKey().getTenantId())) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                return EntityPage.copy$default((EntityPage)var13_8, (List)((List)destination$iv$iv), null, (int)2, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final EntityPage<Notification> toNotificationsPage(List<NotificationConfigEntry> $this$toNotificationsPage, String lastEvaluatedKey) {
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Iterable iterable = $this$toNotificationsPage;
        Notification.Companion companion = Notification.Companion;
        boolean $i$f$map = false;
        void var6_6 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void p0;
            NotificationConfigEntry notificationConfigEntry = (NotificationConfigEntry)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(companion.fromNotificationConfigEntry((NotificationConfigEntry)p0));
        }
        String string = lastEvaluatedKey;
        List list = (List)destination$iv$iv;
        return new EntityPage(list, string);
    }

    private final List<NotificationSeverity> getRelevantSeverities(NotificationFilter filter, String exclusiveStartKey) {
        int n;
        List allSeverities;
        block4: {
            allSeverities = ArraysKt.toList((Object[])NotificationSeverity.values());
            if (filter.getSeverity() != null) {
                NotificationSeverity notificationSeverity = filter.getSeverity();
                Intrinsics.checkNotNull((Object)notificationSeverity);
                return CollectionsKt.listOf((Object)notificationSeverity);
            }
            if (exclusiveStartKey == null) {
                return allSeverities;
            }
            String severity = NotificationConfigKey.Companion.getSeverityFromSortKey(exclusiveStartKey);
            List $this$indexOfFirst$iv = allSeverities;
            boolean $i$f$indexOfFirst = false;
            int index$iv = 0;
            for (Object item$iv : $this$indexOfFirst$iv) {
                NotificationSeverity it = (NotificationSeverity)item$iv;
                boolean bl = false;
                if (Intrinsics.areEqual((Object)it.name(), (Object)severity)) {
                    n = index$iv;
                    break block4;
                }
                ++index$iv;
            }
            n = -1;
        }
        int index = n;
        return index != -1 ? allSeverities.subList(index, allSeverities.size()) : allSeverities;
    }

    public static final /* synthetic */ Object access$getNotificationsForAdvertiserUser(NotificationServiceImpl $this, List roles, NotificationFilter filter, PaginationInput paginationInput, Continuation $completion) {
        return $this.getNotificationsForAdvertiserUser(roles, filter, paginationInput, (Continuation<? super EntityPage<Notification>>)$completion);
    }

    public static final /* synthetic */ List access$getRemainingTenantsForSeverity(NotificationServiceImpl $this, List allTenants, PaginationInput paginationInput, NotificationSeverity severity) {
        return $this.getRemainingTenantsForSeverity(allTenants, paginationInput, severity);
    }

    public static final /* synthetic */ Object access$getNotificationsForAgencyUser(NotificationServiceImpl $this, NotificationFilter filter, PaginationInput paginationInput, Continuation $completion) {
        return $this.getNotificationsForAgencyUser(filter, paginationInput, (Continuation<? super EntityPage<Notification>>)$completion);
    }

    public static final /* synthetic */ Object access$getNotificationsImpl(NotificationServiceImpl $this, NotificationFilter filter, PaginationInput paginationInput, Function1 getTenantsToProcess, boolean shouldFilterForAgencyUser, Continuation $completion) {
        return $this.getNotificationsImpl(filter, paginationInput, (Function1<? super NotificationSeverity, ? extends List<String>>)getTenantsToProcess, shouldFilterForAgencyUser, (Continuation<? super EntityPage<Notification>>)$completion);
    }

    public static final /* synthetic */ Object access$executeWithTracking(NotificationServiceImpl $this, NotificationFilter filter, Function1 action, Continuation $completion) {
        return $this.executeWithTracking(filter, action, $completion);
    }

    public static final /* synthetic */ Object access$fetchEntries(NotificationServiceImpl $this, NotificationFilter filter, NotificationSeverity severity, Integer pageLimit, String exclusiveStartKey, boolean shouldFilterForAgencyUser, Continuation $completion) {
        return $this.fetchEntries(filter, severity, pageLimit, exclusiveStartKey, shouldFilterForAgencyUser, (Continuation<? super EntityPage<NotificationConfigEntry>>)$completion);
    }

    public static final /* synthetic */ NotificationConfigAccessPatterns access$getNotificationConfigAccessPatterns$p(NotificationServiceImpl $this) {
        return $this.notificationConfigAccessPatterns;
    }

    public static final /* synthetic */ Object access$filterNotificationsForAgencyUser(NotificationServiceImpl $this, EntityPage notificationPage, Continuation $completion) {
        return $this.filterNotificationsForAgencyUser((EntityPage<NotificationConfigEntry>)notificationPage, (Continuation<? super EntityPage<NotificationConfigEntry>>)$completion);
    }
}

