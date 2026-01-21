/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.notification.Notification
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.diagnostic;

import com.facebook.business.cloudbridge.notification.Notification;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0006R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticNotificationResult;", "", "notificationsToTrigger", "", "Lcom/facebook/business/cloudbridge/notification/Notification;", "notificationsToDismiss", "(Ljava/util/List;Ljava/util/List;)V", "getNotificationsToDismiss", "()Ljava/util/List;", "getNotificationsToTrigger", "signals.cloudbridge.v2.services.cb-diagnostic-api.jar-java17"})
public final class DiagnosticNotificationResult {
    @NotNull
    private final List<Notification> notificationsToTrigger;
    @NotNull
    private final List<Notification> notificationsToDismiss;

    public DiagnosticNotificationResult(@NotNull List<Notification> notificationsToTrigger, @NotNull List<Notification> notificationsToDismiss) {
        Intrinsics.checkNotNullParameter(notificationsToTrigger, (String)"notificationsToTrigger");
        Intrinsics.checkNotNullParameter(notificationsToDismiss, (String)"notificationsToDismiss");
        this.notificationsToTrigger = notificationsToTrigger;
        this.notificationsToDismiss = notificationsToDismiss;
    }

    public /* synthetic */ DiagnosticNotificationResult(List list, List list2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        this(list, list2);
    }

    @NotNull
    public final List<Notification> getNotificationsToTrigger() {
        return this.notificationsToTrigger;
    }

    @NotNull
    public final List<Notification> getNotificationsToDismiss() {
        return this.notificationsToDismiss;
    }

    public DiagnosticNotificationResult() {
        this(null, null, 3, null);
    }
}

