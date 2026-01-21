/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.NotificationConfigKey
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.notification;

import com.facebook.business.cloudbridge.config.access.NotificationConfigKey;
import com.facebook.business.cloudbridge.notification.KeyValuePairDTO;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 52\u00020\u0001:\u00015Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010\u00a2\u0006\u0002\u0010\u0013J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010'\u001a\u00020\u0006H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\nH\u00c6\u0003J\t\u0010+\u001a\u00020\fH\u00c6\u0003J\t\u0010,\u001a\u00020\u000eH\u00c6\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H\u00c6\u0003Jy\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010H\u00c6\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\t\u00102\u001a\u000203H\u00d6\u0001J\t\u00104\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001c\u00a8\u00066"}, d2={"Lcom/facebook/business/cloudbridge/notification/NotificationDTO;", "", "id", "", "tenantId", "app", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "subjectId", "notificationType", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "createTime", "", "additionalIds", "", "additionalData", "Lcom/facebook/business/cloudbridge/notification/KeyValuePairDTO;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;JLjava/util/List;Ljava/util/List;)V", "getAdditionalData", "()Ljava/util/List;", "getAdditionalIds", "getApp", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getCreateTime", "()J", "getId", "()Ljava/lang/String;", "getNotificationType", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSubjectId", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getTenantId", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.services.cb-notification-api.jar-java17"})
public final class NotificationDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String id;
    @NotNull
    private final String tenantId;
    @NotNull
    private final NotificationApplication app;
    @NotNull
    private final String subjectId;
    @NotNull
    private final String notificationType;
    @NotNull
    private final NotificationSeverity severity;
    @NotNull
    private final NotificationSubjectType subjectType;
    private final long createTime;
    @NotNull
    private final List<String> additionalIds;
    @NotNull
    private final List<KeyValuePairDTO> additionalData;

    public NotificationDTO(@NotNull String id, @NotNull String tenantId, @NotNull NotificationApplication app, @NotNull String subjectId, @NotNull String notificationType, @NotNull NotificationSeverity severity, @NotNull NotificationSubjectType subjectType, long createTime, @NotNull List<String> additionalIds, @NotNull List<KeyValuePairDTO> additionalData) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)app, (String)"app");
        Intrinsics.checkNotNullParameter((Object)subjectId, (String)"subjectId");
        Intrinsics.checkNotNullParameter((Object)notificationType, (String)"notificationType");
        Intrinsics.checkNotNullParameter((Object)severity, (String)"severity");
        Intrinsics.checkNotNullParameter((Object)subjectType, (String)"subjectType");
        Intrinsics.checkNotNullParameter(additionalIds, (String)"additionalIds");
        Intrinsics.checkNotNullParameter(additionalData, (String)"additionalData");
        this.id = id;
        this.tenantId = tenantId;
        this.app = app;
        this.subjectId = subjectId;
        this.notificationType = notificationType;
        this.severity = severity;
        this.subjectType = subjectType;
        this.createTime = createTime;
        this.additionalIds = additionalIds;
        this.additionalData = additionalData;
    }

    public /* synthetic */ NotificationDTO(String string, String string2, NotificationApplication notificationApplication, String string3, String string4, NotificationSeverity notificationSeverity, NotificationSubjectType notificationSubjectType, long l, List list, List list2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x100) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 0x200) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        this(string, string2, notificationApplication, string3, string4, notificationSeverity, notificationSubjectType, l, list, list2);
    }

    @NotNull
    public final String getId() {
        return this.id;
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
    public final NotificationSeverity getSeverity() {
        return this.severity;
    }

    @NotNull
    public final NotificationSubjectType getSubjectType() {
        return this.subjectType;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    public final List<String> getAdditionalIds() {
        return this.additionalIds;
    }

    @NotNull
    public final List<KeyValuePairDTO> getAdditionalData() {
        return this.additionalData;
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof NotificationDTO)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.id, (Object)((NotificationDTO)other).id) && Intrinsics.areEqual((Object)this.tenantId, (Object)((NotificationDTO)other).tenantId) && this.app == ((NotificationDTO)other).app && Intrinsics.areEqual((Object)this.subjectId, (Object)((NotificationDTO)other).subjectId) && Intrinsics.areEqual((Object)this.notificationType, (Object)((NotificationDTO)other).notificationType) && this.severity == ((NotificationDTO)other).severity && this.subjectType == ((NotificationDTO)other).subjectType && Intrinsics.areEqual(this.additionalIds, ((NotificationDTO)other).additionalIds) && Intrinsics.areEqual(this.additionalData, ((NotificationDTO)other).additionalData);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.tenantId;
    }

    @NotNull
    public final NotificationApplication component3() {
        return this.app;
    }

    @NotNull
    public final String component4() {
        return this.subjectId;
    }

    @NotNull
    public final String component5() {
        return this.notificationType;
    }

    @NotNull
    public final NotificationSeverity component6() {
        return this.severity;
    }

    @NotNull
    public final NotificationSubjectType component7() {
        return this.subjectType;
    }

    public final long component8() {
        return this.createTime;
    }

    @NotNull
    public final List<String> component9() {
        return this.additionalIds;
    }

    @NotNull
    public final List<KeyValuePairDTO> component10() {
        return this.additionalData;
    }

    @NotNull
    public final NotificationDTO copy(@NotNull String id, @NotNull String tenantId, @NotNull NotificationApplication app, @NotNull String subjectId, @NotNull String notificationType, @NotNull NotificationSeverity severity, @NotNull NotificationSubjectType subjectType, long createTime, @NotNull List<String> additionalIds, @NotNull List<KeyValuePairDTO> additionalData) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)app, (String)"app");
        Intrinsics.checkNotNullParameter((Object)subjectId, (String)"subjectId");
        Intrinsics.checkNotNullParameter((Object)notificationType, (String)"notificationType");
        Intrinsics.checkNotNullParameter((Object)severity, (String)"severity");
        Intrinsics.checkNotNullParameter((Object)subjectType, (String)"subjectType");
        Intrinsics.checkNotNullParameter(additionalIds, (String)"additionalIds");
        Intrinsics.checkNotNullParameter(additionalData, (String)"additionalData");
        return new NotificationDTO(id, tenantId, app, subjectId, notificationType, severity, subjectType, createTime, additionalIds, additionalData);
    }

    public static /* synthetic */ NotificationDTO copy$default(NotificationDTO notificationDTO, String string, String string2, NotificationApplication notificationApplication, String string3, String string4, NotificationSeverity notificationSeverity, NotificationSubjectType notificationSubjectType, long l, List list, List list2, int n, Object object) {
        if ((n & 1) != 0) {
            string = notificationDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = notificationDTO.tenantId;
        }
        if ((n & 4) != 0) {
            notificationApplication = notificationDTO.app;
        }
        if ((n & 8) != 0) {
            string3 = notificationDTO.subjectId;
        }
        if ((n & 0x10) != 0) {
            string4 = notificationDTO.notificationType;
        }
        if ((n & 0x20) != 0) {
            notificationSeverity = notificationDTO.severity;
        }
        if ((n & 0x40) != 0) {
            notificationSubjectType = notificationDTO.subjectType;
        }
        if ((n & 0x80) != 0) {
            l = notificationDTO.createTime;
        }
        if ((n & 0x100) != 0) {
            list = notificationDTO.additionalIds;
        }
        if ((n & 0x200) != 0) {
            list2 = notificationDTO.additionalData;
        }
        return notificationDTO.copy(string, string2, notificationApplication, string3, string4, notificationSeverity, notificationSubjectType, l, list, list2);
    }

    @NotNull
    public String toString() {
        return "NotificationDTO(id=" + this.id + ", tenantId=" + this.tenantId + ", app=" + this.app + ", subjectId=" + this.subjectId + ", notificationType=" + this.notificationType + ", severity=" + this.severity + ", subjectType=" + this.subjectType + ", createTime=" + this.createTime + ", additionalIds=" + this.additionalIds + ", additionalData=" + this.additionalData + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.tenantId.hashCode();
        result = result * 31 + this.app.hashCode();
        result = result * 31 + this.subjectId.hashCode();
        result = result * 31 + this.notificationType.hashCode();
        result = result * 31 + this.severity.hashCode();
        result = result * 31 + this.subjectType.hashCode();
        result = result * 31 + Long.hashCode(this.createTime);
        result = result * 31 + ((Object)this.additionalIds).hashCode();
        result = result * 31 + ((Object)this.additionalData).hashCode();
        return result;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/notification/NotificationDTO$Companion;", "", "()V", "fromNotification", "Lcom/facebook/business/cloudbridge/notification/NotificationDTO;", "notification", "Lcom/facebook/business/cloudbridge/notification/Notification;", "signals.cloudbridge.v2.services.cb-notification-api.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nNotificationDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationDTO.kt\ncom/facebook/business/cloudbridge/notification/NotificationDTO$Companion\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,73:1\n126#2:74\n153#2,3:75\n*S KotlinDebug\n*F\n+ 1 NotificationDTO.kt\ncom/facebook/business/cloudbridge/notification/NotificationDTO$Companion\n*L\n68#1:74\n68#1:75,3\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        @NotNull
        public final NotificationDTO fromNotification(@NotNull Notification notification) {
            void $this$mapTo$iv$iv;
            Intrinsics.checkNotNullParameter((Object)notification, (String)"notification");
            NotificationChannel notificationChannel = (NotificationChannel)CollectionsKt.firstOrNull(notification.getDeliveryChannels());
            if (notificationChannel == null) {
                notificationChannel = NotificationChannel.DIAGNOSTICS;
            }
            NotificationConfigKey key = new NotificationConfigKey(notificationChannel, notification.getSeverity(), notification.getTenantId(), notification.getSubjectId(), notification.getNotificationType(), notification.getAdditionalIds());
            String string = key.getNotificationId();
            String string2 = notification.getTenantId();
            NotificationApplication notificationApplication = notification.getApp();
            String string3 = notification.getSubjectId();
            String string4 = notification.getNotificationType();
            List<String> list = notification.getAdditionalIds();
            NotificationSeverity notificationSeverity = notification.getSeverity();
            NotificationSubjectType notificationSubjectType = notification.getSubjectType();
            long l = notification.getCreateTime() != 0L ? notification.getCreateTime() : Instant.now().getEpochSecond();
            Map<String, String> $this$map$iv = notification.getAdditionalData();
            boolean $i$f$map = false;
            Map<String, String> map = $this$map$iv;
            Collection destination$iv$iv = new ArrayList($this$map$iv.size());
            boolean $i$f$mapTo = false;
            Iterator iterator = $this$mapTo$iv$iv.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry item$iv$iv;
                Map.Entry entry = item$iv$iv = iterator.next();
                Collection collection = destination$iv$iv;
                boolean bl = false;
                String key2 = (String)entry.getKey();
                String value = (String)entry.getValue();
                collection.add(new KeyValuePairDTO(key2, value));
            }
            List list2 = (List)destination$iv$iv;
            return new NotificationDTO(string, string2, notificationApplication, string3, string4, notificationSeverity, notificationSubjectType, l, list, list2);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

