/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticEventData
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.notification.Notification
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigDiagnosticResult;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigDiagnosticRule;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRule;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.DiagnosticType;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticEventData;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \"*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\"B\u0005\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\rH\u0014J\u0016\u0010\u0019\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\rH\u0002J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\rH\u0014J\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\rH\u0002J*\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\r2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0086@\u00a2\u0006\u0002\u0010!R\u0012\u0010\u0005\u001a\u00020\u0006X\u00a4\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX\u00a4\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0094\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006#"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule;", "T", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticRule;", "()V", "isEventNotification", "", "()Z", "notificationApplication", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getNotificationApplication", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "notificationChannels", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationChannel;", "getNotificationChannels", "()Ljava/util/List;", "systemLevelNotificationCode", "", "getSystemLevelNotificationCode", "()Ljava/lang/String;", "eventResultsToNotifications", "Lcom/facebook/business/cloudbridge/notification/Notification;", "results", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticResult;", "listToString", "values", "nonEventResultsToNotifications", "resultsToNotifications", "runWithNotifications", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "subjects", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCapigNotificationDiagnosticRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapigNotificationDiagnosticRule.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,149:1\n1368#2:150\n1454#2,2:151\n1557#2:153\n1628#2,3:154\n1456#2,3:157\n1557#2:160\n1628#2,3:161\n774#2:164\n865#2,2:165\n*S KotlinDebug\n*F\n+ 1 CapigNotificationDiagnosticRule.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule\n*L\n81#1:150\n81#1:151,2\n82#1:153\n82#1:154,3\n81#1:157,3\n116#1:160\n116#1:161,3\n137#1:164\n137#1:165,2\n*E\n"})
public abstract class CapigNotificationDiagnosticRule<T>
extends CapigDiagnosticRule<T> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private final String systemLevelNotificationCode;
    @NotNull
    public static final String SUBJECT_NAME_KEY = "subject_name";
    @NotNull
    public static final String TENANT_NAME_KEY = "tenant_name";
    @NotNull
    public static final String EVENT_COUNT_KEY = "event_count";
    @NotNull
    public static final String EVENT_EPOCH_SECONDS_KEY = "event_epoch_seconds";
    @NotNull
    public static final String EVENT_NAME = "event_name";
    @NotNull
    public static final String EVENT_CODE = "event_code";
    @NotNull
    public static final String DIAGNOSTIC_TYPE = "diagnostic_type";
    @NotNull
    protected static final String DELIMITER = "|";

    @NotNull
    protected abstract NotificationApplication getNotificationApplication();

    @NotNull
    protected List<NotificationChannel> getNotificationChannels() {
        return CollectionsKt.listOf((Object)NotificationChannel.DIAGNOSTICS);
    }

    protected abstract boolean isEventNotification();

    @Nullable
    protected String getSystemLevelNotificationCode() {
        return this.systemLevelNotificationCode;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object runWithNotifications(@NotNull Tenant var1_1, @NotNull List<? extends T> var2_2, @NotNull Continuation<? super List<Notification>> $completion) {
        if (!($completion instanceof runWithNotifications.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CapigNotificationDiagnosticRule<T> this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.runWithNotifications(null, null, (Continuation<List<Notification>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = this;
                $continuation.L$0 = var4_7;
                $continuation.label = 1;
                v0 = this.run((Tenant)tenant, subjects, (Continuation<? super List<CapigDiagnosticResult>>)((Continuation<List<CapigDiagnosticResult>>)$continuation));
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                var4_7 = (CapigNotificationDiagnosticRule)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                return var4_7.resultsToNotifications((List)v0);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    protected List<Notification> eventResultsToNotifications(@NotNull List<CapigDiagnosticResult> results) {
        void $this$flatMapTo$iv$iv;
        Intrinsics.checkNotNullParameter(results, (String)"results");
        Iterable $this$flatMap$iv = results;
        boolean $i$f$flatMap = false;
        Iterable iterable = $this$flatMap$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$flatMapTo = false;
        for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
            void $this$mapTo$iv$iv;
            CapigDiagnosticResult result = (CapigDiagnosticResult)((Object)element$iv$iv);
            boolean bl = false;
            Iterable $this$map$iv = result.getEventData();
            boolean $i$f$map = false;
            Iterable iterable2 = $this$map$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void eventData;
                DiagnosticEventData diagnosticEventData = (DiagnosticEventData)item$iv$iv;
                Collection collection = destination$iv$iv2;
                boolean bl2 = false;
                String string = result.getTenant().getId();
                NotificationApplication notificationApplication = this.getNotificationApplication();
                String string2 = result.getSubjectId();
                Object object = new String[]{eventData.getEventName(), eventData.getCode()};
                List list = CollectionsKt.listOf((Object[])object);
                object = result.getName();
                List<NotificationChannel> list2 = this.getNotificationChannels();
                NotificationSeverity notificationSeverity = result.getSeverity();
                NotificationSubjectType notificationSubjectType = result.getSubjectType();
                Pair[] pairArray = new Pair[]{TuplesKt.to((Object)SUBJECT_NAME_KEY, (Object)result.getSubjectName()), TuplesKt.to((Object)TENANT_NAME_KEY, (Object)result.getTenant().getName()), TuplesKt.to((Object)EVENT_COUNT_KEY, (Object)String.valueOf(eventData.getCount())), TuplesKt.to((Object)EVENT_EPOCH_SECONDS_KEY, (Object)String.valueOf(eventData.getEpochSeconds())), TuplesKt.to((Object)EVENT_NAME, (Object)eventData.getEventName()), TuplesKt.to((Object)EVENT_CODE, (Object)eventData.getCode()), TuplesKt.to((Object)DIAGNOSTIC_TYPE, (Object)DiagnosticType.EVENT.toString())};
                Map map = MapsKt.mapOf((Pair[])pairArray);
                Intrinsics.checkNotNull((Object)string);
                collection.add(new Notification(string, notificationApplication, string2, (String)object, list2, notificationSeverity, notificationSubjectType, list, map, 0L, 0L, 1536, null));
            }
            Iterable list$iv$iv = (List)destination$iv$iv2;
            CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    protected List<Notification> nonEventResultsToNotifications(@NotNull List<CapigDiagnosticResult> results) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter(results, (String)"results");
        Iterable $this$map$iv = results;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void result;
            CapigDiagnosticResult capigDiagnosticResult = (CapigDiagnosticResult)((Object)item$iv$iv);
            Collection collection = destination$iv$iv;
            boolean bl = false;
            String string = result.getTenant().getId();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getId(...)");
            NotificationApplication notificationApplication = this.getNotificationApplication();
            String string2 = result.getSubjectId();
            String string3 = result.getName();
            List<NotificationChannel> list = this.getNotificationChannels();
            NotificationSeverity notificationSeverity = result.getSeverity();
            NotificationSubjectType notificationSubjectType = result.getSubjectType();
            Pair[] pairArray = new Pair[4];
            pairArray[0] = TuplesKt.to((Object)SUBJECT_NAME_KEY, (Object)result.getSubjectName());
            pairArray[1] = TuplesKt.to((Object)TENANT_NAME_KEY, (Object)result.getTenant().getName());
            pairArray[2] = TuplesKt.to((Object)DIAGNOSTIC_TYPE, (Object)DiagnosticType.SYSTEM.toString());
            String string4 = this.getSystemLevelNotificationCode();
            if (string4 == null) {
                string4 = "";
            }
            pairArray[3] = TuplesKt.to((Object)EVENT_CODE, (Object)string4);
            collection.add(new Notification(string, notificationApplication, string2, string3, list, notificationSeverity, notificationSubjectType, null, MapsKt.mapOf((Pair[])pairArray), 0L, 0L, 1664, null));
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    private final List<Notification> resultsToNotifications(List<CapigDiagnosticResult> results) {
        void $this$filterTo$iv$iv;
        Iterable $this$filter$iv = results;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            CapigDiagnosticResult it = (CapigDiagnosticResult)((Object)element$iv$iv);
            boolean bl = false;
            if (!(it.getStatus() == DiagnosticResultStatus.FAIL)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List failedResults = (List)destination$iv$iv;
        if (this.isEventNotification()) {
            return this.eventResultsToNotifications(failedResults);
        }
        return this.nonEventResultsToNotifications(failedResults);
    }

    private final String listToString(List<String> values) {
        return CollectionsKt.joinToString$default((Iterable)values, (CharSequence)DELIMITER, null, null, (int)0, null, null, (int)62, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0084T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigNotificationDiagnosticRule$Companion;", "", "()V", "DELIMITER", "", "DIAGNOSTIC_TYPE", "EVENT_CODE", "EVENT_COUNT_KEY", "EVENT_EPOCH_SECONDS_KEY", "EVENT_NAME", "SUBJECT_NAME_KEY", "TENANT_NAME_KEY", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

