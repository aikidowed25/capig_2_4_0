/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.inframigration;

import io.vertx.ext.web.RoutingContext;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ\u001e\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ\u001e\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u000e\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthService;", "", "canUserAccess", "", "tenantId", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Ljava/lang/String;Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canUserAccessTenant", "canUserAdminMigration", "migrationId", "(Lio/vertx/ext/web/RoutingContext;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAgencyUser", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public interface DataMigrationAuthService {
    @Nullable
    public Object canUserAccessTenant(@NotNull String var1, @NotNull RoutingContext var2, @NotNull Continuation<? super Boolean> var3);

    @Nullable
    public Object canUserAccess(@NotNull String var1, @NotNull RoutingContext var2, @NotNull Continuation<? super Boolean> var3);

    @Nullable
    public Object isAgencyUser(@NotNull RoutingContext var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object canUserAdminMigration(@NotNull RoutingContext var1, @NotNull String var2, @NotNull Continuation<? super Boolean> var3);
}

