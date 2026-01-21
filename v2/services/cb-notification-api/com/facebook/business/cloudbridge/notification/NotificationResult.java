/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.notification;

import com.facebook.business.cloudbridge.notification.NotificationResultStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/notification/NotificationResult;", "", "notificationId", "", "status", "Lcom/facebook/business/cloudbridge/notification/NotificationResultStatus;", "errorMessage", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/notification/NotificationResultStatus;Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "getNotificationId", "getStatus", "()Lcom/facebook/business/cloudbridge/notification/NotificationResultStatus;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-notification-api.jar-java17"})
public final class NotificationResult {
    @NotNull
    private final String notificationId;
    @NotNull
    private final NotificationResultStatus status;
    @Nullable
    private final String errorMessage;

    public NotificationResult(@NotNull String notificationId, @NotNull NotificationResultStatus status, @Nullable String errorMessage) {
        Intrinsics.checkNotNullParameter((Object)notificationId, (String)"notificationId");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        this.notificationId = notificationId;
        this.status = status;
        this.errorMessage = errorMessage;
    }

    public /* synthetic */ NotificationResult(String string, NotificationResultStatus notificationResultStatus, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            string2 = null;
        }
        this(string, notificationResultStatus, string2);
    }

    @NotNull
    public final String getNotificationId() {
        return this.notificationId;
    }

    @NotNull
    public final NotificationResultStatus getStatus() {
        return this.status;
    }

    @Nullable
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final String component1() {
        return this.notificationId;
    }

    @NotNull
    public final NotificationResultStatus component2() {
        return this.status;
    }

    @Nullable
    public final String component3() {
        return this.errorMessage;
    }

    @NotNull
    public final NotificationResult copy(@NotNull String notificationId, @NotNull NotificationResultStatus status, @Nullable String errorMessage) {
        Intrinsics.checkNotNullParameter((Object)notificationId, (String)"notificationId");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        return new NotificationResult(notificationId, status, errorMessage);
    }

    public static /* synthetic */ NotificationResult copy$default(NotificationResult notificationResult, String string, NotificationResultStatus notificationResultStatus, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = notificationResult.notificationId;
        }
        if ((n & 2) != 0) {
            notificationResultStatus = notificationResult.status;
        }
        if ((n & 4) != 0) {
            string2 = notificationResult.errorMessage;
        }
        return notificationResult.copy(string, notificationResultStatus, string2);
    }

    @NotNull
    public String toString() {
        return "NotificationResult(notificationId=" + this.notificationId + ", status=" + this.status + ", errorMessage=" + this.errorMessage + ")";
    }

    public int hashCode() {
        int result = this.notificationId.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + (this.errorMessage == null ? 0 : this.errorMessage.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationResult)) {
            return false;
        }
        NotificationResult notificationResult = (NotificationResult)other;
        if (!Intrinsics.areEqual((Object)this.notificationId, (Object)notificationResult.notificationId)) {
            return false;
        }
        if (this.status != notificationResult.status) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.errorMessage, (Object)notificationResult.errorMessage);
    }
}

