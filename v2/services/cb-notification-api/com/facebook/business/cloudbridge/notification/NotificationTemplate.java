/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.notification;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/notification/NotificationTemplate;", "", "notificationType", "", "getNotificationType", "()Ljava/lang/String;", "getEmailTemplate", "getSignalsGatewayTemplate", "signals.cloudbridge.v2.services.cb-notification-api.jar-java17"})
public interface NotificationTemplate {
    @NotNull
    public String getNotificationType();

    @Nullable
    public String getEmailTemplate();

    @Nullable
    public String getSignalsGatewayTemplate();

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        @Nullable
        public static String getEmailTemplate(@NotNull NotificationTemplate $this) {
            return null;
        }

        @Nullable
        public static String getSignalsGatewayTemplate(@NotNull NotificationTemplate $this) {
            return null;
        }
    }
}

