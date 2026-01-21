/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.notification.Notification
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.diagnostic;

import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.hub.web.diagnostic.HubDiagnosticRule;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u00a6@\u00a2\u0006\u0002\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/diagnostic/HubTenantDiagnosticRule;", "Lcom/facebook/business/cloudbridge/hub/web/diagnostic/HubDiagnosticRule;", "()V", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getNotification", "Lcom/facebook/business/cloudbridge/notification/Notification;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "run", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public abstract class HubTenantDiagnosticRule
extends HubDiagnosticRule {
    @Override
    @NotNull
    public NotificationSubjectType getSubjectType() {
        return NotificationSubjectType.TENANT;
    }

    @NotNull
    public Notification getNotification(@NotNull Tenant tenant) {
        Intrinsics.checkNotNullParameter((Object)tenant, (String)"tenant");
        String string = tenant.getId();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getId(...)");
        NotificationApplication notificationApplication = this.getNotificationApplication();
        String string2 = this.getSubjectId();
        String string3 = Reflection.getOrCreateKotlinClass(this.getClass()).getSimpleName();
        Intrinsics.checkNotNull((Object)string3);
        return new Notification(string, notificationApplication, string2, string3, this.getNotificationChannels(), this.getSeverity(), this.getSubjectType(), null, null, 0L, 0L, 1920, null);
    }

    @Nullable
    public abstract Object run(@NotNull Tenant var1, @NotNull Continuation<? super DiagnosticResultStatus> var2);
}

