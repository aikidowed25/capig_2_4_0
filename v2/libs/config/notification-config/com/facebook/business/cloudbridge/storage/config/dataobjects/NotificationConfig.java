/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0001\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\u0014\b\u0003\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u00d6\u0003J\b\u0010\u001d\u001a\u00020\nH\u0016J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\nH\u00d6\u0001R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "app", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "createTime", "", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "additionalData", "", "", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;JLcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;Ljava/util/Map;)V", "getAdditionalData", "()Ljava/util/Map;", "getApp", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationApplication;", "getCreateTime", "()J", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.notification-config.jar-java17"})
public final class NotificationConfig
extends BaseConfigObject {
    @NotNull
    private final NotificationApplication app;
    private final long createTime;
    @NotNull
    private final NotificationSubjectType subjectType;
    @NotNull
    private final Map<String, String> additionalData;

    public NotificationConfig(@JsonProperty(value="APP") @NotNull NotificationApplication app, @JsonProperty(value="CREATE_TIME") long createTime, @JsonProperty(value="SUBJECT_TYPE") @NotNull NotificationSubjectType subjectType, @JsonProperty(value="ADDITIONAL_DATA") @NotNull Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter((Object)((Object)app), (String)"app");
        Intrinsics.checkNotNullParameter((Object)((Object)subjectType), (String)"subjectType");
        Intrinsics.checkNotNullParameter(additionalData, (String)"additionalData");
        this.app = app;
        this.createTime = createTime;
        this.subjectType = subjectType;
        this.additionalData = additionalData;
    }

    @NotNull
    public final NotificationApplication getApp() {
        return this.app;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    public final NotificationSubjectType getSubjectType() {
        return this.subjectType;
    }

    @NotNull
    public final Map<String, String> getAdditionalData() {
        return this.additionalData;
    }

    @NotNull
    public String getKey() {
        return "NOTIFICATION_CONFIG";
    }

    @NotNull
    public final NotificationApplication component1() {
        return this.app;
    }

    public final long component2() {
        return this.createTime;
    }

    @NotNull
    public final NotificationSubjectType component3() {
        return this.subjectType;
    }

    @NotNull
    public final Map<String, String> component4() {
        return this.additionalData;
    }

    @NotNull
    public final NotificationConfig copy(@JsonProperty(value="APP") @NotNull NotificationApplication app, @JsonProperty(value="CREATE_TIME") long createTime, @JsonProperty(value="SUBJECT_TYPE") @NotNull NotificationSubjectType subjectType, @JsonProperty(value="ADDITIONAL_DATA") @NotNull Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter((Object)((Object)app), (String)"app");
        Intrinsics.checkNotNullParameter((Object)((Object)subjectType), (String)"subjectType");
        Intrinsics.checkNotNullParameter(additionalData, (String)"additionalData");
        return new NotificationConfig(app, createTime, subjectType, additionalData);
    }

    public static /* synthetic */ NotificationConfig copy$default(NotificationConfig notificationConfig, NotificationApplication notificationApplication, long l, NotificationSubjectType notificationSubjectType, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            notificationApplication = notificationConfig.app;
        }
        if ((n & 2) != 0) {
            l = notificationConfig.createTime;
        }
        if ((n & 4) != 0) {
            notificationSubjectType = notificationConfig.subjectType;
        }
        if ((n & 8) != 0) {
            map = notificationConfig.additionalData;
        }
        return notificationConfig.copy(notificationApplication, l, notificationSubjectType, map);
    }

    @NotNull
    public String toString() {
        return "NotificationConfig(app=" + this.app + ", createTime=" + this.createTime + ", subjectType=" + this.subjectType + ", additionalData=" + this.additionalData + ")";
    }

    public int hashCode() {
        int result = this.app.hashCode();
        result = result * 31 + Long.hashCode(this.createTime);
        result = result * 31 + this.subjectType.hashCode();
        result = result * 31 + ((Object)this.additionalData).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationConfig)) {
            return false;
        }
        NotificationConfig notificationConfig = (NotificationConfig)((Object)other);
        if (this.app != notificationConfig.app) {
            return false;
        }
        if (this.createTime != notificationConfig.createTime) {
            return false;
        }
        if (this.subjectType != notificationConfig.subjectType) {
            return false;
        }
        return Intrinsics.areEqual(this.additionalData, notificationConfig.additionalData);
    }
}

