/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.notification.Notification
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils.NotificationUtils;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import com.meta.business.cloudbridge.pipeline.observers.DiagnosticCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/NotificationUtils;", "", "()V", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class NotificationUtils {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final String AGGREGATE_PREFIX = "Aggregate";
    @NotNull
    private static final String AGGREGATE_DATA_SOURCE_NOTIFICATION_TYPE = "AggregateDataSourceNotification";
    @NotNull
    private static final String AGGREGATE_DATA_DESTINATION_NOTIFICATION_TYPE = "AggregateDataDestinationNotification";
    @NotNull
    private static final Set<String> AGGREGATE_NOTIFICATION_TYPES;
    @NotNull
    private static final Set<NotificationSubjectType> supportedSubjectTypes;
    @NotNull
    public static final String AGGREGATE_KEY = "diagnostic_codes";
    @NotNull
    public static final String AGGREGATE_DELIMITER = "|";

    static {
        Object[] objectArray = new String[]{AGGREGATE_DATA_SOURCE_NOTIFICATION_TYPE, AGGREGATE_DATA_DESTINATION_NOTIFICATION_TYPE};
        AGGREGATE_NOTIFICATION_TYPES = SetsKt.setOf((Object[])objectArray);
        objectArray = new NotificationSubjectType[]{NotificationSubjectType.DATA_SOURCE, NotificationSubjectType.DATA_DESTINATION};
        supportedSubjectTypes = SetsKt.setOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013JR\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0004H\u0002J\u0014\u0010 \u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00132\u0006\u0010#\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/NotificationUtils$Companion;", "", "()V", "AGGREGATE_DATA_DESTINATION_NOTIFICATION_TYPE", "", "AGGREGATE_DATA_SOURCE_NOTIFICATION_TYPE", "AGGREGATE_DELIMITER", "AGGREGATE_KEY", "AGGREGATE_NOTIFICATION_TYPES", "", "getAGGREGATE_NOTIFICATION_TYPES", "()Ljava/util/Set;", "AGGREGATE_PREFIX", "supportedSubjectTypes", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getSupportedSubjectTypes", "createAggregateNotificationForSubject", "Lcom/facebook/business/cloudbridge/notification/Notification;", "notifications", "", "createNotification", "notificationType", "app", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "tenantId", "tenantName", "subjectId", "subjectName", "subjectType", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "aggregateData", "encodeDiagnosticCodes", "extractDiagnosticCodes", "Lcom/meta/business/cloudbridge/pipeline/observers/DiagnosticCode;", "notification", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nNotificationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationUtils.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/NotificationUtils$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1971#2,14:113\n1611#2,9:127\n1863#2:136\n1864#2:138\n1620#2:139\n1611#2,9:140\n1863#2:149\n1864#2:151\n1620#2:152\n1#3:137\n1#3:150\n*S KotlinDebug\n*F\n+ 1 NotificationUtils.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/NotificationUtils$Companion\n*L\n58#1:113,14\n94#1:127,9\n94#1:136\n94#1:138\n94#1:139\n95#1:140,9\n95#1:149\n95#1:151\n95#1:152\n94#1:137\n95#1:150\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Set<String> getAGGREGATE_NOTIFICATION_TYPES() {
            return AGGREGATE_NOTIFICATION_TYPES;
        }

        @NotNull
        public final Set<NotificationSubjectType> getSupportedSubjectTypes() {
            return supportedSubjectTypes;
        }

        @Nullable
        public final Notification createAggregateNotificationForSubject(@NotNull List<Notification> notifications) {
            Object v3;
            String notificationType;
            Intrinsics.checkNotNullParameter(notifications, (String)"notifications");
            if (notifications.isEmpty()) {
                return null;
            }
            Notification firstNotification = (Notification)CollectionsKt.first(notifications);
            NotificationSubjectType subjectType = firstNotification.getSubjectType();
            switch (WhenMappings.$EnumSwitchMapping$0[subjectType.ordinal()]) {
                case 1: {
                    String string = NotificationUtils.AGGREGATE_DATA_SOURCE_NOTIFICATION_TYPE;
                    break;
                }
                case 2: {
                    String string = NotificationUtils.AGGREGATE_DATA_DESTINATION_NOTIFICATION_TYPE;
                    break;
                }
                default: {
                    String string = notificationType = null;
                }
            }
            if (notificationType == null) {
                return null;
            }
            String string = firstNotification.getTenantId();
            String string2 = (String)firstNotification.getAdditionalData().get("tenant_name");
            if (string2 == null) {
                string2 = "";
            }
            String string3 = string2;
            String string4 = firstNotification.getSubjectId();
            NotificationApplication notificationApplication = firstNotification.getApp();
            String string5 = (String)firstNotification.getAdditionalData().get("subject_name");
            if (string5 == null) {
                string5 = "";
            }
            String string6 = string5;
            Iterable $this$maxByOrNull$iv = notifications;
            boolean $i$f$maxByOrNull = false;
            Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
            if (!iterator$iv.hasNext()) {
                v3 = null;
            } else {
                Object maxElem$iv = iterator$iv.next();
                if (!iterator$iv.hasNext()) {
                    v3 = maxElem$iv;
                } else {
                    Notification it = (Notification)maxElem$iv;
                    boolean bl = false;
                    int maxValue$iv = it.getSeverity().getValue();
                    do {
                        Object e$iv = iterator$iv.next();
                        Notification it2 = (Notification)e$iv;
                        $i$a$-maxByOrNull-NotificationUtils$Companion$createAggregateNotificationForSubject$1 = false;
                        int v$iv = it2.getSeverity().getValue();
                        if (maxValue$iv >= v$iv) continue;
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    } while (iterator$iv.hasNext());
                    v3 = maxElem$iv;
                }
            }
            Intrinsics.checkNotNull(v3);
            NotificationSeverity notificationSeverity = ((Notification)v3).getSeverity();
            String string7 = this.encodeDiagnosticCodes(notifications);
            return this.createNotification(notificationType, notificationApplication, string, string3, string4, string6, subjectType, notificationSeverity, string7);
        }

        private final Notification createNotification(String notificationType, NotificationApplication app, String tenantId, String tenantName, String subjectId, String subjectName, NotificationSubjectType subjectType, NotificationSeverity severity, String aggregateData) {
            List list = CollectionsKt.listOf((Object)NotificationChannel.MESSAGE_CENTER);
            Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"tenant_name", (Object)tenantName), TuplesKt.to((Object)"subject_name", (Object)subjectName), TuplesKt.to((Object)NotificationUtils.AGGREGATE_KEY, (Object)aggregateData)};
            Map map = MapsKt.mapOf((Pair[])pairArray);
            return new Notification(tenantId, app, subjectId, notificationType, list, severity, subjectType, null, map, 0L, 0L, 1664, null);
        }

        static /* synthetic */ Notification createNotification$default(Companion companion, String string, NotificationApplication notificationApplication, String string2, String string3, String string4, String string5, NotificationSubjectType notificationSubjectType, NotificationSeverity notificationSeverity, String string6, int n, Object object) {
            if ((n & 0x100) != 0) {
                string6 = "";
            }
            return companion.createNotification(string, notificationApplication, string2, string3, string4, string5, notificationSubjectType, notificationSeverity, string6);
        }

        @NotNull
        public final String encodeDiagnosticCodes(@NotNull List<Notification> notifications) {
            Object it$iv$iv;
            boolean bl;
            Object it;
            boolean bl2;
            Object element$iv$iv;
            Object element$iv$iv$iv;
            Iterable $this$mapNotNullTo$iv$iv;
            Intrinsics.checkNotNullParameter(notifications, (String)"notifications");
            Iterable $this$mapNotNull$iv = notifications;
            boolean $i$f$mapNotNull = false;
            Iterable iterable = $this$mapNotNull$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$mapNotNullTo = false;
            Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
            boolean $i$f$forEach = false;
            Iterator iterator = $this$forEach$iv$iv$iv.iterator();
            while (iterator.hasNext()) {
                element$iv$iv = element$iv$iv$iv = iterator.next();
                bl2 = false;
                it = (Notification)element$iv$iv;
                boolean bl3 = false;
                if ((String)it.getAdditionalData().get("event_code") == null) continue;
                bl = false;
                destination$iv$iv.add(it$iv$iv);
            }
            $this$mapNotNull$iv = (List)destination$iv$iv;
            $i$f$mapNotNull = false;
            $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
            destination$iv$iv = new ArrayList();
            $i$f$mapNotNullTo = false;
            $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
            $i$f$forEach = false;
            iterator = $this$forEach$iv$iv$iv.iterator();
            while (iterator.hasNext()) {
                element$iv$iv = element$iv$iv$iv = iterator.next();
                bl2 = false;
                it = (String)element$iv$iv;
                boolean bl4 = false;
                DiagnosticCode diagnosticCode = DiagnosticCode.Companion.fromName((String)it);
                if ((diagnosticCode != null ? Integer.valueOf(diagnosticCode.getCode()) : null) == null) continue;
                it$iv$iv = it$iv$iv;
                bl = false;
                destination$iv$iv.add(it$iv$iv);
            }
            return CollectionsKt.joinToString$default((Iterable)((List)destination$iv$iv), (CharSequence)NotificationUtils.AGGREGATE_DELIMITER, null, null, (int)0, null, null, (int)62, null);
        }

        @NotNull
        public final List<DiagnosticCode> extractDiagnosticCodes(@NotNull Notification notification) {
            Intrinsics.checkNotNullParameter((Object)notification, (String)"notification");
            if (!this.getAGGREGATE_NOTIFICATION_TYPES().contains(notification.getNotificationType())) {
                return CollectionsKt.emptyList();
            }
            String string = (String)notification.getAdditionalData().get(NotificationUtils.AGGREGATE_KEY);
            if (string == null) {
                return CollectionsKt.emptyList();
            }
            String aggregateData = string;
            String[] stringArray = new String[]{NotificationUtils.AGGREGATE_DELIMITER};
            return SequencesKt.toList((Sequence)SequencesKt.mapNotNull((Sequence)StringsKt.splitToSequence$default((CharSequence)aggregateData, (String[])stringArray, (boolean)false, (int)0, (int)6, null), (Function1)extractDiagnosticCodes.1.INSTANCE));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }

        @Metadata(mv={1, 9, 0}, k=3, xi=48)
        public final class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] nArray = new int[NotificationSubjectType.values().length];
                try {
                    nArray[NotificationSubjectType.DATA_SOURCE.ordinal()] = 1;
                }
                catch (NoSuchFieldError noSuchFieldError) {
                    // empty catch block
                }
                try {
                    nArray[NotificationSubjectType.DATA_DESTINATION.ordinal()] = 2;
                }
                catch (NoSuchFieldError noSuchFieldError) {
                    // empty catch block
                }
                $EnumSwitchMapping$0 = nArray;
            }
        }
    }
}

