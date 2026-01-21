/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.NotificationConfigEntry
 *  com.facebook.business.cloudbridge.config.access.NotificationConfigKey
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.notification;

import com.facebook.business.cloudbridge.config.access.NotificationConfigEntry;
import com.facebook.business.cloudbridge.config.access.NotificationConfigKey;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 >2\u00020\u0001:\u0001>B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0015J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0013H\u00c6\u0003J\t\u0010,\u001a\u00020\u0013H\u00c6\u0003J\t\u0010-\u001a\u00020\u0005H\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\t\u00101\u001a\u00020\fH\u00c6\u0003J\t\u00102\u001a\u00020\u000eH\u00c6\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0003J\u0015\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011H\u00c6\u0003J\u008f\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u00c6\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00109\u001a\u00020:H\u00d6\u0001J\u000e\u0010;\u001a\u0002072\u0006\u0010<\u001a\u00020\u0000J\t\u0010=\u001a\u00020\u0003H\u00d6\u0001R&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\"\u00a8\u0006?"}, d2={"Lcom/facebook/business/cloudbridge/notification/Notification;", "", "tenantId", "", "app", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "subjectId", "notificationType", "deliveryChannels", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationChannel;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "additionalIds", "additionalData", "", "retention", "", "createTime", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;Ljava/util/List;Ljava/util/Map;JJ)V", "getAdditionalData", "()Ljava/util/Map;", "setAdditionalData", "(Ljava/util/Map;)V", "getAdditionalIds", "()Ljava/util/List;", "getApp", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getCreateTime", "()J", "getDeliveryChannels", "getNotificationType", "()Ljava/lang/String;", "getRetention", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSubjectId", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getTenantId", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "isEqual", "notification", "toString", "Companion", "signals.cloudbridge.v2.services.cb-notification-api.jar-java17"})
public final class Notification {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String tenantId;
    @NotNull
    private final NotificationApplication app;
    @NotNull
    private final String subjectId;
    @NotNull
    private final String notificationType;
    @NotNull
    private final List<NotificationChannel> deliveryChannels;
    @NotNull
    private final NotificationSeverity severity;
    @NotNull
    private final NotificationSubjectType subjectType;
    @NotNull
    private final List<String> additionalIds;
    @NotNull
    private Map<String, String> additionalData;
    private final long retention;
    private final long createTime;

    public Notification(@NotNull String tenantId, @NotNull NotificationApplication app, @NotNull String subjectId, @NotNull String notificationType, @NotNull List<? extends NotificationChannel> deliveryChannels, @NotNull NotificationSeverity severity, @NotNull NotificationSubjectType subjectType, @NotNull List<String> additionalIds, @NotNull Map<String, String> additionalData, long retention, long createTime) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)app, (String)"app");
        Intrinsics.checkNotNullParameter((Object)subjectId, (String)"subjectId");
        Intrinsics.checkNotNullParameter((Object)notificationType, (String)"notificationType");
        Intrinsics.checkNotNullParameter(deliveryChannels, (String)"deliveryChannels");
        Intrinsics.checkNotNullParameter((Object)severity, (String)"severity");
        Intrinsics.checkNotNullParameter((Object)subjectType, (String)"subjectType");
        Intrinsics.checkNotNullParameter(additionalIds, (String)"additionalIds");
        Intrinsics.checkNotNullParameter(additionalData, (String)"additionalData");
        this.tenantId = tenantId;
        this.app = app;
        this.subjectId = subjectId;
        this.notificationType = notificationType;
        this.deliveryChannels = deliveryChannels;
        this.severity = severity;
        this.subjectType = subjectType;
        this.additionalIds = additionalIds;
        this.additionalData = additionalData;
        this.retention = retention;
        this.createTime = createTime;
    }

    public /* synthetic */ Notification(String string, NotificationApplication notificationApplication, String string2, String string3, List list, NotificationSeverity notificationSeverity, NotificationSubjectType notificationSubjectType, List list2, Map map, long l, long l2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x80) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((n & 0x100) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((n & 0x200) != 0) {
            l = 604800L;
        }
        if ((n & 0x400) != 0) {
            l2 = 0L;
        }
        this(string, notificationApplication, string2, string3, list, notificationSeverity, notificationSubjectType, list2, map, l, l2);
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
    }

    @NotNull
    public final NotificationApplication getApp() {
        return this.app;
    }

    @NotNull
    public final String getSubjectId() {
        return this.subjectId;
    }

    @NotNull
    public final String getNotificationType() {
        return this.notificationType;
    }

    @NotNull
    public final List<NotificationChannel> getDeliveryChannels() {
        return this.deliveryChannels;
    }

    @NotNull
    public final NotificationSeverity getSeverity() {
        return this.severity;
    }

    @NotNull
    public final NotificationSubjectType getSubjectType() {
        return this.subjectType;
    }

    @NotNull
    public final List<String> getAdditionalIds() {
        return this.additionalIds;
    }

    @NotNull
    public final Map<String, String> getAdditionalData() {
        return this.additionalData;
    }

    public final void setAdditionalData(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.additionalData = map;
    }

    public final long getRetention() {
        return this.retention;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final boolean isEqual(@NotNull Notification notification) {
        Intrinsics.checkNotNullParameter((Object)notification, (String)"notification");
        return Intrinsics.areEqual((Object)notification.tenantId, (Object)this.tenantId) && Intrinsics.areEqual((Object)notification.subjectId, (Object)this.subjectId) && Intrinsics.areEqual(notification.additionalIds, this.additionalIds) && Intrinsics.areEqual((Object)notification.notificationType, (Object)this.notificationType) && notification.app == this.app && notification.severity == this.severity && Intrinsics.areEqual(notification.additionalData, this.additionalData);
    }

    @NotNull
    public final String component1() {
        return this.tenantId;
    }

    @NotNull
    public final NotificationApplication component2() {
        return this.app;
    }

    @NotNull
    public final String component3() {
        return this.subjectId;
    }

    @NotNull
    public final String component4() {
        return this.notificationType;
    }

    @NotNull
    public final List<NotificationChannel> component5() {
        return this.deliveryChannels;
    }

    @NotNull
    public final NotificationSeverity component6() {
        return this.severity;
    }

    @NotNull
    public final NotificationSubjectType component7() {
        return this.subjectType;
    }

    @NotNull
    public final List<String> component8() {
        return this.additionalIds;
    }

    @NotNull
    public final Map<String, String> component9() {
        return this.additionalData;
    }

    public final long component10() {
        return this.retention;
    }

    public final long component11() {
        return this.createTime;
    }

    @NotNull
    public final Notification copy(@NotNull String tenantId, @NotNull NotificationApplication app, @NotNull String subjectId, @NotNull String notificationType, @NotNull List<? extends NotificationChannel> deliveryChannels, @NotNull NotificationSeverity severity, @NotNull NotificationSubjectType subjectType, @NotNull List<String> additionalIds, @NotNull Map<String, String> additionalData, long retention, long createTime) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)app, (String)"app");
        Intrinsics.checkNotNullParameter((Object)subjectId, (String)"subjectId");
        Intrinsics.checkNotNullParameter((Object)notificationType, (String)"notificationType");
        Intrinsics.checkNotNullParameter(deliveryChannels, (String)"deliveryChannels");
        Intrinsics.checkNotNullParameter((Object)severity, (String)"severity");
        Intrinsics.checkNotNullParameter((Object)subjectType, (String)"subjectType");
        Intrinsics.checkNotNullParameter(additionalIds, (String)"additionalIds");
        Intrinsics.checkNotNullParameter(additionalData, (String)"additionalData");
        return new Notification(tenantId, app, subjectId, notificationType, deliveryChannels, severity, subjectType, additionalIds, additionalData, retention, createTime);
    }

    public static /* synthetic */ Notification copy$default(Notification notification, String string, NotificationApplication notificationApplication, String string2, String string3, List list, NotificationSeverity notificationSeverity, NotificationSubjectType notificationSubjectType, List list2, Map map, long l, long l2, int n, Object object) {
        if ((n & 1) != 0) {
            string = notification.tenantId;
        }
        if ((n & 2) != 0) {
            notificationApplication = notification.app;
        }
        if ((n & 4) != 0) {
            string2 = notification.subjectId;
        }
        if ((n & 8) != 0) {
            string3 = notification.notificationType;
        }
        if ((n & 0x10) != 0) {
            list = notification.deliveryChannels;
        }
        if ((n & 0x20) != 0) {
            notificationSeverity = notification.severity;
        }
        if ((n & 0x40) != 0) {
            notificationSubjectType = notification.subjectType;
        }
        if ((n & 0x80) != 0) {
            list2 = notification.additionalIds;
        }
        if ((n & 0x100) != 0) {
            map = notification.additionalData;
        }
        if ((n & 0x200) != 0) {
            l = notification.retention;
        }
        if ((n & 0x400) != 0) {
            l2 = notification.createTime;
        }
        return notification.copy(string, notificationApplication, string2, string3, list, notificationSeverity, notificationSubjectType, list2, map, l, l2);
    }

    @NotNull
    public String toString() {
        return "Notification(tenantId=" + this.tenantId + ", app=" + this.app + ", subjectId=" + this.subjectId + ", notificationType=" + this.notificationType + ", deliveryChannels=" + this.deliveryChannels + ", severity=" + this.severity + ", subjectType=" + this.subjectType + ", additionalIds=" + this.additionalIds + ", additionalData=" + this.additionalData + ", retention=" + this.retention + ", createTime=" + this.createTime + ")";
    }

    public int hashCode() {
        int result = this.tenantId.hashCode();
        result = result * 31 + this.app.hashCode();
        result = result * 31 + this.subjectId.hashCode();
        result = result * 31 + this.notificationType.hashCode();
        result = result * 31 + ((Object)this.deliveryChannels).hashCode();
        result = result * 31 + this.severity.hashCode();
        result = result * 31 + this.subjectType.hashCode();
        result = result * 31 + ((Object)this.additionalIds).hashCode();
        result = result * 31 + ((Object)this.additionalData).hashCode();
        result = result * 31 + Long.hashCode(this.retention);
        result = result * 31 + Long.hashCode(this.createTime);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Notification)) {
            return false;
        }
        Notification notification = (Notification)other;
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)notification.tenantId)) {
            return false;
        }
        if (this.app != notification.app) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.subjectId, (Object)notification.subjectId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.notificationType, (Object)notification.notificationType)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.deliveryChannels, notification.deliveryChannels)) {
            return false;
        }
        if (this.severity != notification.severity) {
            return false;
        }
        if (this.subjectType != notification.subjectType) {
            return false;
        }
        if (!Intrinsics.areEqual(this.additionalIds, notification.additionalIds)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.additionalData, notification.additionalData)) {
            return false;
        }
        if (this.retention != notification.retention) {
            return false;
        }
        return this.createTime == notification.createTime;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u00020\u0004\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/notification/Notification$Companion;", "", "()V", "fromNotificationConfigEntry", "Lcom/facebook/business/cloudbridge/notification/Notification;", "notificationConfigEntry", "Lcom/facebook/business/cloudbridge/config/access/NotificationConfigEntry;", "toNotificationConfigKeys", "", "Lcom/facebook/business/cloudbridge/config/access/NotificationConfigKey;", "signals.cloudbridge.v2.services.cb-notification-api.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nNotification.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Notification.kt\ncom/facebook/business/cloudbridge/notification/Notification$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,104:1\n11102#2:105\n11437#2,3:106\n*S KotlinDebug\n*F\n+ 1 Notification.kt\ncom/facebook/business/cloudbridge/notification/Notification$Companion\n*L\n74#1:105\n74#1:106,3\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Notification fromNotificationConfigEntry(@NotNull NotificationConfigEntry notificationConfigEntry) {
            Intrinsics.checkNotNullParameter((Object)notificationConfigEntry, (String)"notificationConfigEntry");
            String string = notificationConfigEntry.getKey().getTenantId();
            NotificationApplication notificationApplication = notificationConfigEntry.getConfig().getApp();
            String string2 = notificationConfigEntry.getKey().getSubjectId();
            String string3 = notificationConfigEntry.getKey().getNotificationType();
            List list = CollectionsKt.listOf((Object)notificationConfigEntry.getKey().getChannel());
            List list2 = notificationConfigEntry.getKey().getAdditionalIds();
            NotificationSeverity notificationSeverity = notificationConfigEntry.getKey().getSeverity();
            NotificationSubjectType notificationSubjectType = notificationConfigEntry.getConfig().getSubjectType();
            long l = notificationConfigEntry.getConfig().getCreateTime();
            Map map = notificationConfigEntry.getConfig().getAdditionalData();
            return new Notification(string, notificationApplication, string2, string3, list, notificationSeverity, notificationSubjectType, list2, map, 0L, l, 512, null);
        }

        /*
         * WARNING - void declaration
         */
        @NotNull
        public final List<NotificationConfigKey> toNotificationConfigKeys(@NotNull Notification $this$toNotificationConfigKeys) {
            void $this$mapTo$iv$iv;
            Intrinsics.checkNotNullParameter((Object)$this$toNotificationConfigKeys, (String)"<this>");
            NotificationChannel[] $this$map$iv = NotificationChannel.values();
            boolean $i$f$map = false;
            NotificationChannel[] notificationChannelArray = $this$map$iv;
            Collection destination$iv$iv = new ArrayList($this$map$iv.length);
            boolean $i$f$mapTo = false;
            int n = ((void)$this$mapTo$iv$iv).length;
            for (int i = 0; i < n; ++i) {
                void channel;
                void item$iv$iv;
                void var10_10 = item$iv$iv = $this$mapTo$iv$iv[i];
                Collection collection = destination$iv$iv;
                boolean bl = false;
                collection.add(new NotificationConfigKey((NotificationChannel)channel, $this$toNotificationConfigKeys.getSeverity(), $this$toNotificationConfigKeys.getTenantId(), $this$toNotificationConfigKeys.getSubjectId(), $this$toNotificationConfigKeys.getNotificationType(), $this$toNotificationConfigKeys.getAdditionalIds()));
            }
            return (List)destination$iv$iv;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

