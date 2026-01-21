/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.notification;

import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0002#$B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nH\u00c6\u0003JC\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0013\"\u0004\b\u0015\u0010\u0016\u00a8\u0006%"}, d2={"Lcom/facebook/business/cloudbridge/notification/NotificationFilter;", "", "channel", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationChannel;", "tenantId", "", "subjectId", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "app", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationChannel;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;)V", "getApp", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getChannel", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationChannel;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getSubjectId", "()Ljava/lang/String;", "getTenantId", "setTenantId", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Builder", "Companion", "signals.cloudbridge.v2.services.cb-notification-api.jar-java17"})
public final class NotificationFilter {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final NotificationChannel channel;
    @Nullable
    private String tenantId;
    @Nullable
    private final String subjectId;
    @Nullable
    private final NotificationSeverity severity;
    @Nullable
    private final NotificationApplication app;

    public NotificationFilter(@NotNull NotificationChannel channel, @Nullable String tenantId, @Nullable String subjectId, @Nullable NotificationSeverity severity, @Nullable NotificationApplication app) {
        Intrinsics.checkNotNullParameter((Object)channel, (String)"channel");
        this.channel = channel;
        this.tenantId = tenantId;
        this.subjectId = subjectId;
        this.severity = severity;
        this.app = app;
    }

    public /* synthetic */ NotificationFilter(NotificationChannel notificationChannel, String string, String string2, NotificationSeverity notificationSeverity, NotificationApplication notificationApplication, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = null;
        }
        if ((n & 4) != 0) {
            string2 = null;
        }
        if ((n & 8) != 0) {
            notificationSeverity = null;
        }
        if ((n & 0x10) != 0) {
            notificationApplication = null;
        }
        this(notificationChannel, string, string2, notificationSeverity, notificationApplication);
    }

    @NotNull
    public final NotificationChannel getChannel() {
        return this.channel;
    }

    @Nullable
    public final String getTenantId() {
        return this.tenantId;
    }

    public final void setTenantId(@Nullable String string) {
        this.tenantId = string;
    }

    @Nullable
    public final String getSubjectId() {
        return this.subjectId;
    }

    @Nullable
    public final NotificationSeverity getSeverity() {
        return this.severity;
    }

    @Nullable
    public final NotificationApplication getApp() {
        return this.app;
    }

    @NotNull
    public final NotificationChannel component1() {
        return this.channel;
    }

    @Nullable
    public final String component2() {
        return this.tenantId;
    }

    @Nullable
    public final String component3() {
        return this.subjectId;
    }

    @Nullable
    public final NotificationSeverity component4() {
        return this.severity;
    }

    @Nullable
    public final NotificationApplication component5() {
        return this.app;
    }

    @NotNull
    public final NotificationFilter copy(@NotNull NotificationChannel channel, @Nullable String tenantId, @Nullable String subjectId, @Nullable NotificationSeverity severity, @Nullable NotificationApplication app) {
        Intrinsics.checkNotNullParameter((Object)channel, (String)"channel");
        return new NotificationFilter(channel, tenantId, subjectId, severity, app);
    }

    public static /* synthetic */ NotificationFilter copy$default(NotificationFilter notificationFilter, NotificationChannel notificationChannel, String string, String string2, NotificationSeverity notificationSeverity, NotificationApplication notificationApplication, int n, Object object) {
        if ((n & 1) != 0) {
            notificationChannel = notificationFilter.channel;
        }
        if ((n & 2) != 0) {
            string = notificationFilter.tenantId;
        }
        if ((n & 4) != 0) {
            string2 = notificationFilter.subjectId;
        }
        if ((n & 8) != 0) {
            notificationSeverity = notificationFilter.severity;
        }
        if ((n & 0x10) != 0) {
            notificationApplication = notificationFilter.app;
        }
        return notificationFilter.copy(notificationChannel, string, string2, notificationSeverity, notificationApplication);
    }

    @NotNull
    public String toString() {
        return "NotificationFilter(channel=" + this.channel + ", tenantId=" + this.tenantId + ", subjectId=" + this.subjectId + ", severity=" + this.severity + ", app=" + this.app + ")";
    }

    public int hashCode() {
        int result = this.channel.hashCode();
        result = result * 31 + (this.tenantId == null ? 0 : this.tenantId.hashCode());
        result = result * 31 + (this.subjectId == null ? 0 : this.subjectId.hashCode());
        result = result * 31 + (this.severity == null ? 0 : this.severity.hashCode());
        result = result * 31 + (this.app == null ? 0 : this.app.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationFilter)) {
            return false;
        }
        NotificationFilter notificationFilter = (NotificationFilter)other;
        if (this.channel != notificationFilter.channel) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)notificationFilter.tenantId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.subjectId, (Object)notificationFilter.subjectId)) {
            return false;
        }
        if (this.severity != notificationFilter.severity) {
            return false;
        }
        return this.app == notificationFilter.app;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\nH\u00c6\u0003JC\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u00c6\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010)\u001a\u00020*H\u00d6\u0001J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\t\u0010+\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001b\u00a8\u0006,"}, d2={"Lcom/facebook/business/cloudbridge/notification/NotificationFilter$Builder;", "", "tenantId", "", "subjectId", "channel", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationChannel;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "app", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationChannel;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;)V", "getApp", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "setApp", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;)V", "getChannel", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationChannel;", "setChannel", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationChannel;)V", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "setSeverity", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;)V", "getSubjectId", "()Ljava/lang/String;", "setSubjectId", "(Ljava/lang/String;)V", "getTenantId", "setTenantId", "build", "Lcom/facebook/business/cloudbridge/notification/NotificationFilter;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-notification-api.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nNotificationFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationFilter.kt\ncom/facebook/business/cloudbridge/notification/NotificationFilter$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
    public static final class Builder {
        @Nullable
        private String tenantId;
        @Nullable
        private String subjectId;
        @NotNull
        private NotificationChannel channel;
        @Nullable
        private NotificationSeverity severity;
        @Nullable
        private NotificationApplication app;

        public Builder(@Nullable String tenantId, @Nullable String subjectId, @NotNull NotificationChannel channel, @Nullable NotificationSeverity severity, @Nullable NotificationApplication app) {
            Intrinsics.checkNotNullParameter((Object)channel, (String)"channel");
            this.tenantId = tenantId;
            this.subjectId = subjectId;
            this.channel = channel;
            this.severity = severity;
            this.app = app;
        }

        public /* synthetic */ Builder(String string, String string2, NotificationChannel notificationChannel, NotificationSeverity notificationSeverity, NotificationApplication notificationApplication, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                string = null;
            }
            if ((n & 2) != 0) {
                string2 = null;
            }
            if ((n & 8) != 0) {
                notificationSeverity = null;
            }
            if ((n & 0x10) != 0) {
                notificationApplication = null;
            }
            this(string, string2, notificationChannel, notificationSeverity, notificationApplication);
        }

        @Nullable
        public final String getTenantId() {
            return this.tenantId;
        }

        public final void setTenantId(@Nullable String string) {
            this.tenantId = string;
        }

        @Nullable
        public final String getSubjectId() {
            return this.subjectId;
        }

        public final void setSubjectId(@Nullable String string) {
            this.subjectId = string;
        }

        @NotNull
        public final NotificationChannel getChannel() {
            return this.channel;
        }

        public final void setChannel(@NotNull NotificationChannel notificationChannel) {
            Intrinsics.checkNotNullParameter((Object)notificationChannel, (String)"<set-?>");
            this.channel = notificationChannel;
        }

        @Nullable
        public final NotificationSeverity getSeverity() {
            return this.severity;
        }

        public final void setSeverity(@Nullable NotificationSeverity notificationSeverity) {
            this.severity = notificationSeverity;
        }

        @Nullable
        public final NotificationApplication getApp() {
            return this.app;
        }

        public final void setApp(@Nullable NotificationApplication notificationApplication) {
            this.app = notificationApplication;
        }

        @NotNull
        public final Builder tenantId(@NotNull String tenantId) {
            Builder builder;
            Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
            Builder $this$tenantId_u24lambda_u240 = builder = this;
            boolean bl = false;
            $this$tenantId_u24lambda_u240.tenantId = tenantId;
            return builder;
        }

        @NotNull
        public final Builder subjectId(@NotNull String subjectId) {
            Builder builder;
            Intrinsics.checkNotNullParameter((Object)subjectId, (String)"subjectId");
            Builder $this$subjectId_u24lambda_u241 = builder = this;
            boolean bl = false;
            $this$subjectId_u24lambda_u241.subjectId = subjectId;
            return builder;
        }

        @NotNull
        public final Builder channel(@NotNull NotificationChannel channel) {
            Builder builder;
            Intrinsics.checkNotNullParameter((Object)channel, (String)"channel");
            Builder $this$channel_u24lambda_u242 = builder = this;
            boolean bl = false;
            $this$channel_u24lambda_u242.channel = channel;
            return builder;
        }

        @NotNull
        public final Builder severity(@NotNull NotificationSeverity severity) {
            Builder builder;
            Intrinsics.checkNotNullParameter((Object)severity, (String)"severity");
            Builder $this$severity_u24lambda_u243 = builder = this;
            boolean bl = false;
            $this$severity_u24lambda_u243.severity = severity;
            return builder;
        }

        @NotNull
        public final Builder app(@NotNull NotificationApplication app) {
            Builder builder;
            Intrinsics.checkNotNullParameter((Object)app, (String)"app");
            Builder $this$app_u24lambda_u244 = builder = this;
            boolean bl = false;
            $this$app_u24lambda_u244.app = app;
            return builder;
        }

        @NotNull
        public final NotificationFilter build() {
            return new NotificationFilter(this.channel, this.tenantId, this.subjectId, this.severity, this.app);
        }

        @Nullable
        public final String component1() {
            return this.tenantId;
        }

        @Nullable
        public final String component2() {
            return this.subjectId;
        }

        @NotNull
        public final NotificationChannel component3() {
            return this.channel;
        }

        @Nullable
        public final NotificationSeverity component4() {
            return this.severity;
        }

        @Nullable
        public final NotificationApplication component5() {
            return this.app;
        }

        @NotNull
        public final Builder copy(@Nullable String tenantId, @Nullable String subjectId, @NotNull NotificationChannel channel, @Nullable NotificationSeverity severity, @Nullable NotificationApplication app) {
            Intrinsics.checkNotNullParameter((Object)channel, (String)"channel");
            return new Builder(tenantId, subjectId, channel, severity, app);
        }

        public static /* synthetic */ Builder copy$default(Builder builder, String string, String string2, NotificationChannel notificationChannel, NotificationSeverity notificationSeverity, NotificationApplication notificationApplication, int n, Object object) {
            if ((n & 1) != 0) {
                string = builder.tenantId;
            }
            if ((n & 2) != 0) {
                string2 = builder.subjectId;
            }
            if ((n & 4) != 0) {
                notificationChannel = builder.channel;
            }
            if ((n & 8) != 0) {
                notificationSeverity = builder.severity;
            }
            if ((n & 0x10) != 0) {
                notificationApplication = builder.app;
            }
            return builder.copy(string, string2, notificationChannel, notificationSeverity, notificationApplication);
        }

        @NotNull
        public String toString() {
            return "Builder(tenantId=" + this.tenantId + ", subjectId=" + this.subjectId + ", channel=" + this.channel + ", severity=" + this.severity + ", app=" + this.app + ")";
        }

        public int hashCode() {
            int result = this.tenantId == null ? 0 : this.tenantId.hashCode();
            result = result * 31 + (this.subjectId == null ? 0 : this.subjectId.hashCode());
            result = result * 31 + this.channel.hashCode();
            result = result * 31 + (this.severity == null ? 0 : this.severity.hashCode());
            result = result * 31 + (this.app == null ? 0 : this.app.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder)other;
            if (!Intrinsics.areEqual((Object)this.tenantId, (Object)builder.tenantId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.subjectId, (Object)builder.subjectId)) {
                return false;
            }
            if (this.channel != builder.channel) {
                return false;
            }
            if (this.severity != builder.severity) {
                return false;
            }
            return this.app == builder.app;
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/notification/NotificationFilter$Companion;", "", "()V", "fromMap", "Lcom/facebook/business/cloudbridge/notification/NotificationFilter;", "map", "", "", "signals.cloudbridge.v2.services.cb-notification-api.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final NotificationFilter fromMap(@NotNull Map<String, ? extends Object> map) {
            NotificationApplication notificationApplication;
            NotificationSeverity notificationSeverity;
            Intrinsics.checkNotNullParameter(map, (String)"map");
            Map tenantFilter = (Map)map.get("tenantFilter");
            String tenantId = null;
            String subjectId = null;
            if (tenantFilter != null) {
                Object v = tenantFilter.get("tenantId");
                Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                tenantId = (String)v;
                subjectId = (String)tenantFilter.get("subjectId");
            }
            Object object = map.get("channel");
            Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type kotlin.String");
            NotificationChannel notificationChannel = NotificationChannel.valueOf((String)((String)object));
            if ((String)map.get("severity") != null) {
                Object object2 = map.get("severity");
                Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type kotlin.String");
                notificationSeverity = NotificationSeverity.valueOf((String)((String)object2));
            } else {
                notificationSeverity = null;
            }
            if ((String)map.get("app") != null) {
                Object object3 = map.get("app");
                Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
                notificationApplication = NotificationApplication.valueOf((String)((String)object3));
            } else {
                notificationApplication = null;
            }
            return new NotificationFilter(notificationChannel, tenantId, subjectId, notificationSeverity, notificationApplication);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

