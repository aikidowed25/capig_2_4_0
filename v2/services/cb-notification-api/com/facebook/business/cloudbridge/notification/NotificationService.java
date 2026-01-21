/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.common.PaginationInput
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.notification;

import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.common.PaginationInput;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.notification.NotificationFilter;
import com.facebook.business.cloudbridge.notification.NotificationResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u000bJ(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00a6@\u00a2\u0006\u0002\u0010\u0012J6\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00a6@\u00a2\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/notification/NotificationService;", "", "batchDismissNotifications", "", "Lcom/facebook/business/cloudbridge/notification/NotificationResult;", "notifications", "Lcom/facebook/business/cloudbridge/notification/Notification;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "batchTriggerNotifications", "dismissNotification", "notification", "(Lcom/facebook/business/cloudbridge/notification/Notification;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNotificationsForTenant", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "filter", "Lcom/facebook/business/cloudbridge/notification/NotificationFilter;", "paginationInput", "Lcom/facebook/business/cloudbridge/common/PaginationInput;", "(Lcom/facebook/business/cloudbridge/notification/NotificationFilter;Lcom/facebook/business/cloudbridge/common/PaginationInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNotificationsForUser", "roles", "Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "(Ljava/util/List;Lcom/facebook/business/cloudbridge/notification/NotificationFilter;Lcom/facebook/business/cloudbridge/common/PaginationInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "triggerNotification", "signals.cloudbridge.v2.services.cb-notification-api.jar-java17"})
public interface NotificationService {
    @Nullable
    public Object triggerNotification(@NotNull Notification var1, @NotNull Continuation<? super List<NotificationResult>> var2);

    @Nullable
    public Object batchTriggerNotifications(@NotNull List<Notification> var1, @NotNull Continuation<? super List<NotificationResult>> var2);

    @Nullable
    public Object getNotificationsForTenant(@NotNull NotificationFilter var1, @Nullable PaginationInput var2, @NotNull Continuation<? super EntityPage<Notification>> var3);

    @Nullable
    public Object getNotificationsForUser(@NotNull List<? extends Role> var1, @NotNull NotificationFilter var2, @Nullable PaginationInput var3, @NotNull Continuation<? super EntityPage<Notification>> var4);

    @Nullable
    public Object dismissNotification(@NotNull Notification var1, @NotNull Continuation<? super List<NotificationResult>> var2);

    @Nullable
    public Object batchDismissNotifications(@NotNull List<Notification> var1, @NotNull Continuation<? super List<NotificationResult>> var2);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getNotificationsForTenant$default(NotificationService notificationService, NotificationFilter notificationFilter, PaginationInput paginationInput, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNotificationsForTenant");
            }
            if ((n & 2) != 0) {
                paginationInput = null;
            }
            return notificationService.getNotificationsForTenant(notificationFilter, paginationInput, (Continuation<? super EntityPage<Notification>>)continuation);
        }

        public static /* synthetic */ Object getNotificationsForUser$default(NotificationService notificationService, List list, NotificationFilter notificationFilter, PaginationInput paginationInput, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNotificationsForUser");
            }
            if ((n & 4) != 0) {
                paginationInput = null;
            }
            return notificationService.getNotificationsForUser(list, notificationFilter, paginationInput, (Continuation<? super EntityPage<Notification>>)continuation);
        }
    }
}

