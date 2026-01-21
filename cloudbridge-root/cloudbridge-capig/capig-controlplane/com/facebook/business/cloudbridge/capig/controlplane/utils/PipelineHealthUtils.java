/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSummary
 *  com.facebook.business.cloudbridge.notification.Notification
 *  com.facebook.business.cloudbridge.notification.NotificationFilter
 *  com.facebook.business.cloudbridge.notification.NotificationService
 *  com.facebook.business.cloudbridge.notification.NotificationService$DefaultImpls
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.utils;

import com.facebook.business.cloudbridge.capig.controlplane.utils.PipelineHealthConstants;
import com.facebook.business.cloudbridge.capig.controlplane.utils.PipelineHealthUtils;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils.NotificationUtils;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSummary;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.notification.NotificationFilter;
import com.facebook.business.cloudbridge.notification.NotificationService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J'\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002\u00a2\u0006\u0002\u0010\tJ\u001f\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002\u00a2\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\u0016J,\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0086@\u00a2\u0006\u0002\u0010\u001dJ.\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 H\u0086@\u00a2\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020\r2\u0006\u0010#\u001a\u00020$J\u0015\u0010&\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020$\u00a2\u0006\u0002\u0010'J\u0015\u0010(\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020$\u00a2\u0006\u0002\u0010'J\u0014\u0010)\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0014\u0010*\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0014\u0010+\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0014\u0010,\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0014\u0010-\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a8\u0006."}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthUtils;", "", "()V", "calculateDropRate", "", "eventsReceived", "", "eventsSent", "eventsError", "(JJJ)Ljava/lang/Double;", "calculateErrorRate", "(JJ)Ljava/lang/Double;", "checkDiagnosticPresent", "", "diagnostics", "", "Lcom/facebook/business/cloudbridge/notification/Notification;", "diagnosticCode", "Lcom/meta/business/cloudbridge/pipeline/observers/DiagnosticCode;", "getHealthScoreLevel", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthLevel;", "score", "(Ljava/lang/Double;)Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthLevel;", "getSubjectDiagnostics", "notificationService", "Lcom/facebook/business/cloudbridge/notification/NotificationService;", "tenantId", "", "componentId", "(Lcom/facebook/business/cloudbridge/notification/NotificationService;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasComponentDiagnostics", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "(Lcom/facebook/business/cloudbridge/notification/NotificationService;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasEventsReceived", "metrics", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSummary;", "hasEventsSent", "hasHighDropRate", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSummary;)Ljava/lang/Boolean;", "hasHighErrorRate", "hasLowEmqDiagnostic", "hasNoEventReceivedDiagnostic", "hasNoEventSentDiagnostic", "hasRelevantDiagnostics", "hasUnavailableEmqDiagnostic", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPipelineHealthUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineHealthUtils.kt\ncom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1755#2,3:191\n1368#2:194\n1454#2,5:195\n774#2:200\n865#2,2:201\n1755#2,2:203\n1734#2,3:205\n1757#2:208\n1755#2,3:209\n*S KotlinDebug\n*F\n+ 1 PipelineHealthUtils.kt\ncom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthUtils\n*L\n100#1:191,3\n111#1:194\n111#1:195,5\n123#1:200\n123#1:201,2\n141#1:203,2\n146#1:205,3\n141#1:208\n184#1:209,3\n*E\n"})
public final class PipelineHealthUtils {
    @NotNull
    public static final PipelineHealthUtils INSTANCE = new PipelineHealthUtils();

    private PipelineHealthUtils() {
    }

    @Nullable
    public final PipelineHealthConstants.PipelineHealthLevel getHealthScoreLevel(@Nullable Double score) {
        return score == null ? null : (score > 3.0 ? null : (score >= 2.0 ? PipelineHealthConstants.PipelineHealthLevel.HIGH : (score >= 1.0 ? PipelineHealthConstants.PipelineHealthLevel.MEDIUM : (score >= 0.0 ? PipelineHealthConstants.PipelineHealthLevel.LOW : null))));
    }

    @Nullable
    public final Boolean hasHighErrorRate(@NotNull EventMetricsSummary metrics2) {
        Intrinsics.checkNotNullParameter((Object)metrics2, (String)"metrics");
        Double errorRate = this.calculateErrorRate(metrics2.getEventsSent(), metrics2.getEventsError());
        if (!this.hasEventsSent(metrics2) || errorRate == null) {
            return null;
        }
        return errorRate > PipelineHealthConstants.INSTANCE.getERROR_RATE_THRESHOLD();
    }

    @Nullable
    public final Boolean hasHighDropRate(@NotNull EventMetricsSummary metrics2) {
        Intrinsics.checkNotNullParameter((Object)metrics2, (String)"metrics");
        Double dropRate = this.calculateDropRate(metrics2.getEventsReceived(), metrics2.getEventsSent(), metrics2.getEventsError());
        if (!this.hasEventsSent(metrics2) || dropRate == null) {
            return null;
        }
        return dropRate > PipelineHealthConstants.INSTANCE.getDROP_RATE_THRESHOLD();
    }

    public final boolean hasEventsReceived(@NotNull EventMetricsSummary metrics2) {
        Intrinsics.checkNotNullParameter((Object)metrics2, (String)"metrics");
        return metrics2.getEventsReceived() > 0L;
    }

    public final boolean hasEventsSent(@NotNull EventMetricsSummary metrics2) {
        Intrinsics.checkNotNullParameter((Object)metrics2, (String)"metrics");
        return metrics2.getEventsSent() > 0L;
    }

    private final Double calculateErrorRate(long eventsSent, long eventsError) {
        if (eventsSent < 0L || eventsError < 0L) {
            return null;
        }
        double numerator = eventsError;
        double denominator = eventsSent + eventsError;
        return denominator <= 0.0 || numerator < 0.0 ? null : Double.valueOf(numerator / denominator);
    }

    private final Double calculateDropRate(long eventsReceived, long eventsSent, long eventsError) {
        if (eventsReceived <= 0L || eventsSent < 0L || eventsError < 0L) {
            return null;
        }
        double numerator = eventsReceived - eventsSent - eventsError;
        double denominator = eventsReceived - eventsError;
        return denominator <= 0.0 || numerator < 0.0 ? null : Double.valueOf(numerator / denominator);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object hasComponentDiagnostics(@NotNull NotificationService var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull NotificationSeverity var4_4, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof hasComponentDiagnostics.1)) ** GOTO lbl-1000
        var15_6 = $completion;
        if ((var15_6.label & -2147483648) != 0) {
            var15_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ PipelineHealthUtils this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.hasComponentDiagnostics(null, null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                filter = new NotificationFilter(NotificationChannel.MESSAGE_CENTER, var2_2, var3_3, (NotificationSeverity)severity, null, 16, null);
                $continuation.label = 1;
                v0 = NotificationService.DefaultImpls.getNotificationsForTenant$default((NotificationService)notificationService, (NotificationFilter)filter, null, (Continuation)$continuation, (int)2, null);
                if (v0 == var16_8) {
                    return var16_8;
                }
                ** GOTO lbl21
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl21:
                // 2 sources

                notifications = ((EntityPage)v0).getItems();
                $this$any$iv = notifications;
                $i$f$any = false;
                if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl27
                v1 = false;
                ** GOTO lbl34
lbl27:
                // 2 sources

                for (T element$iv : $this$any$iv) {
                    it = (Notification)element$iv;
                    $i$a$-any-PipelineHealthUtils$hasComponentDiagnostics$2 = false;
                    if (!PipelineHealthConstants.INSTANCE.getRELEVANT_NOTIFICATION_TYPES().contains(it.getSubjectType())) continue;
                    v1 = true;
                    ** GOTO lbl34
                }
                v1 = false;
lbl34:
                // 3 sources

                return Boxing.boxBoolean((boolean)v1);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getSubjectDiagnostics(@NotNull NotificationService var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super List<Notification>> $completion) {
        if (!($completion instanceof getSubjectDiagnostics.1)) ** GOTO lbl-1000
        var18_5 = $completion;
        if ((var18_5.label & -2147483648) != 0) {
            var18_5.label -= -2147483648;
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
                final /* synthetic */ PipelineHealthUtils this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getSubjectDiagnostics(null, null, null, (Continuation<? super List<Notification>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var19_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$flatMap$iv = PipelineHealthConstants.INSTANCE.getRELEVANT_NOTIFICATION_SEVERITIES();
                $i$f$flatMap = false;
                var8_10 = $this$flatMap$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$flatMapTo = false;
                var11_13 = $this$flatMapTo$iv$iv.iterator();
lbl18:
                // 2 sources

                while (var11_13.hasNext()) {
                    element$iv$iv = var11_13.next();
                    severity = (NotificationSeverity)element$iv$iv;
                    $i$a$-flatMap-PipelineHealthUtils$getSubjectDiagnostics$notifications$1 = false;
                    filter = new NotificationFilter(NotificationChannel.MESSAGE_CENTER, tenantId, componentId, severity, null, 16, null);
                    $continuation.L$0 = notificationService;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = componentId;
                    $continuation.L$3 = destination$iv$iv;
                    $continuation.L$4 = var11_13;
                    $continuation.label = 1;
                    v0 = NotificationService.DefaultImpls.getNotificationsForTenant$default((NotificationService)notificationService, (NotificationFilter)filter, null, (Continuation)$continuation, (int)2, null);
                    if (v0 == var19_7) {
                        return var19_7;
                    }
                    ** GOTO lbl45
                }
                break;
            }
            case 1: {
                $i$f$flatMap = false;
                $i$f$flatMapTo = false;
                $i$a$-flatMap-PipelineHealthUtils$getSubjectDiagnostics$notifications$1 = false;
                var11_13 = (Iterator<T>)$continuation.L$4;
                destination$iv$iv = (Collection)$continuation.L$3;
                componentId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                notificationService = (NotificationService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl45:
                // 2 sources

                list$iv$iv = ((EntityPage)v0).getItems();
                CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                ** GOTO lbl18
            }
        }
        notifications = (List)destination$iv$iv;
        $this$filter$iv = notifications;
        $i$f$filter = false;
        $this$flatMapTo$iv$iv = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            notification = (Notification)element$iv$iv;
            $i$a$-filter-PipelineHealthUtils$getSubjectDiagnostics$2 = false;
            if (!PipelineHealthConstants.INSTANCE.getRELEVANT_NOTIFICATION_TYPES().contains(notification.getSubjectType())) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final boolean hasRelevantDiagnostics(@NotNull List<Notification> diagnostics) {
        boolean bl;
        block10: {
            Intrinsics.checkNotNullParameter(diagnostics, (String)"diagnostics");
            Object[] objectArray = new DiagnosticCode[]{DiagnosticCode.NO_EVENT_RECEIVED, DiagnosticCode.NO_EVENT_SENT, DiagnosticCode.CAPI_EVENT_MATCH_QUALITY_UNAVAILABLE, DiagnosticCode.CAPI_EVENT_MATCH_QUALITY_LOW};
            Set codesIgnored = SetsKt.setOf((Object[])objectArray);
            Iterable $this$any$iv = diagnostics;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    boolean bl2;
                    Notification it = (Notification)element$iv;
                    boolean bl3 = false;
                    String string = (String)it.getAdditionalData().get("event_code");
                    if (string == null) {
                        string = "";
                    }
                    DiagnosticCode eventCode = DiagnosticCode.Companion.fromName(string);
                    if (NotificationUtils.Companion.getAGGREGATE_NOTIFICATION_TYPES().contains(it.getNotificationType())) {
                        boolean bl4;
                        block9: {
                            Iterable $this$all$iv = NotificationUtils.Companion.extractDiagnosticCodes(it);
                            boolean $i$f$all = false;
                            if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                                bl4 = true;
                            } else {
                                for (Object element$iv2 : $this$all$iv) {
                                    DiagnosticCode code = (DiagnosticCode)element$iv2;
                                    boolean bl5 = false;
                                    if (codesIgnored.contains(code)) continue;
                                    bl4 = false;
                                    break block9;
                                }
                                bl4 = true;
                            }
                        }
                        bl2 = !bl4;
                    } else {
                        bl2 = eventCode == null || !codesIgnored.contains(eventCode);
                    }
                    if (!bl2) continue;
                    bl = true;
                    break block10;
                }
                bl = false;
            }
        }
        return bl;
    }

    public final boolean hasNoEventSentDiagnostic(@NotNull List<Notification> diagnostics) {
        Intrinsics.checkNotNullParameter(diagnostics, (String)"diagnostics");
        return this.checkDiagnosticPresent(diagnostics, DiagnosticCode.NO_EVENT_SENT);
    }

    public final boolean hasNoEventReceivedDiagnostic(@NotNull List<Notification> diagnostics) {
        Intrinsics.checkNotNullParameter(diagnostics, (String)"diagnostics");
        return this.checkDiagnosticPresent(diagnostics, DiagnosticCode.NO_EVENT_RECEIVED);
    }

    public final boolean hasLowEmqDiagnostic(@NotNull List<Notification> diagnostics) {
        Intrinsics.checkNotNullParameter(diagnostics, (String)"diagnostics");
        return this.checkDiagnosticPresent(diagnostics, DiagnosticCode.CAPI_EVENT_MATCH_QUALITY_LOW);
    }

    public final boolean hasUnavailableEmqDiagnostic(@NotNull List<Notification> diagnostics) {
        Intrinsics.checkNotNullParameter(diagnostics, (String)"diagnostics");
        return this.checkDiagnosticPresent(diagnostics, DiagnosticCode.CAPI_EVENT_MATCH_QUALITY_UNAVAILABLE);
    }

    private final boolean checkDiagnosticPresent(List<Notification> diagnostics, DiagnosticCode diagnosticCode) {
        boolean bl;
        block3: {
            Iterable $this$any$iv = diagnostics;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    Notification it = (Notification)element$iv;
                    boolean bl2 = false;
                    if (!(Intrinsics.areEqual(it.getAdditionalData().get("event_code"), (Object)diagnosticCode.name()) || NotificationUtils.Companion.extractDiagnosticCodes(it).contains(diagnosticCode))) continue;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
        }
        return bl;
    }
}

