/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.ConnectionDTO
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.common.PaginationInput
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.notification.Notification
 *  com.facebook.business.cloudbridge.notification.NotificationDTO
 *  com.facebook.business.cloudbridge.notification.NotificationFilter
 *  com.facebook.business.cloudbridge.notification.NotificationService
 *  io.vertx.ext.auth.User
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.NotificationQueryEngine;
import com.facebook.business.cloudbridge.common.ConnectionDTO;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.common.PaginationInput;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.notification.NotificationDTO;
import com.facebook.business.cloudbridge.notification.NotificationFilter;
import com.facebook.business.cloudbridge.notification.NotificationService;
import io.vertx.ext.auth.User;
import io.vertx.ext.web.RoutingContext;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0013J,\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0019R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/NotificationQueryEngine;", "", "authEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "accountManager", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "notificationService", "Lcom/facebook/business/cloudbridge/notification/NotificationService;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;Lcom/facebook/business/cloudbridge/notification/NotificationService;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "canGetTenant", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "filter", "Lcom/facebook/business/cloudbridge/notification/NotificationFilter;", "(Lio/vertx/ext/web/RoutingContext;Lcom/facebook/business/cloudbridge/notification/NotificationFilter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNotifications", "Lcom/facebook/business/cloudbridge/common/ConnectionDTO;", "Lcom/facebook/business/cloudbridge/notification/NotificationDTO;", "paginationInput", "Lcom/facebook/business/cloudbridge/common/PaginationInput;", "(Lcom/facebook/business/cloudbridge/notification/NotificationFilter;Lcom/facebook/business/cloudbridge/common/PaginationInput;Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-notifications.jar-java17"})
@SourceDebugExtension(value={"SMAP\nNotificationQueryEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationQueryEngine.kt\ncom/facebook/business/cloudbridge/NotificationQueryEngine\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1557#2:109\n1628#2,3:110\n1557#2:113\n1628#2,3:114\n*S KotlinDebug\n*F\n+ 1 NotificationQueryEngine.kt\ncom/facebook/business/cloudbridge/NotificationQueryEngine\n*L\n67#1:109\n67#1:110,3\n75#1:113\n75#1:114,3\n*E\n"})
public final class NotificationQueryEngine {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AuthzEngine authEngine;
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final AccountManagementService accountManager;
    @NotNull
    private final NotificationService notificationService;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public NotificationQueryEngine(@NotNull AuthzEngine authEngine, @NotNull TenantManager tenantManager, @NotNull AccountManagementService accountManager, @NotNull NotificationService notificationService, @NotNull AHPConfigFeatures ahpConfigFeatures) {
        Intrinsics.checkNotNullParameter((Object)authEngine, (String)"authEngine");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)accountManager, (String)"accountManager");
        Intrinsics.checkNotNullParameter((Object)notificationService, (String)"notificationService");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        this.authEngine = authEngine;
        this.tenantManager = tenantManager;
        this.accountManager = accountManager;
        this.notificationService = notificationService;
        this.ahpConfigFeatures = ahpConfigFeatures;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getNotifications(@NotNull NotificationFilter var1_1, @NotNull PaginationInput var2_2, @NotNull RoutingContext var3_3, @NotNull Continuation<? super ConnectionDTO<NotificationDTO>> $completion) {
        if (!($completion instanceof getNotifications.1)) ** GOTO lbl-1000
        var21_5 = $completion;
        if ((var21_5.label & -2147483648) != 0) {
            var21_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ NotificationQueryEngine this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getNotifications(null, null, null, (Continuation<? super ConnectionDTO<NotificationDTO>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var24_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = filter;
                $continuation.L$2 = paginationInput;
                $continuation.L$3 = ctx;
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v0 == var24_7) {
                    return var24_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                ctx = (RoutingContext)$continuation.L$3;
                paginationInput = (PaginationInput)$continuation.L$2;
                filter = (NotificationFilter)$continuation.L$1;
                this = (NotificationQueryEngine)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    return ConnectionDTO.Companion.fromEntityPage(new EntityPage(CollectionsKt.emptyList(), null), (Function1)getNotifications.2.INSTANCE, paginationInput.getAfter());
                }
                userId = UserUtilKt.getUserAccountId((User)ctx.user());
                if (filter.getTenantId() == null) break;
                $continuation.L$0 = this;
                $continuation.L$1 = filter;
                $continuation.L$2 = paginationInput;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.canGetTenant(ctx, filter, (Continuation<? super Boolean>)$continuation);
                if (v1 == var24_7) {
                    return var24_7;
                }
                ** GOTO lbl47
            }
            case 2: {
                paginationInput = (PaginationInput)$continuation.L$2;
                filter = (NotificationFilter)$continuation.L$1;
                this = (NotificationQueryEngine)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl47:
                // 2 sources

                if (!((Boolean)v1).booleanValue()) {
                    return ConnectionDTO.Companion.fromEntityPage(new EntityPage(CollectionsKt.emptyList(), null), (Function1)getNotifications.page.1.INSTANCE, paginationInput.getAfter());
                }
                $continuation.L$0 = paginationInput;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v2 = this.notificationService.getNotificationsForTenant(filter, paginationInput, (Continuation)$continuation);
                if (v2 == var24_7) {
                    return var24_7;
                }
                ** GOTO lbl61
            }
            case 3: {
                paginationInput = (PaginationInput)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl61:
                // 2 sources

                v3 = (EntityPage)v2;
                ** GOTO lbl105
            }
        }
        var17_9 = this.notificationService;
        $continuation.L$0 = filter;
        $continuation.L$1 = paginationInput;
        $continuation.L$2 = var17_9;
        $continuation.L$3 = null;
        $continuation.label = 4;
        v4 = this.accountManager.getAllRolesForUser(userId, (Continuation)$continuation);
        if (v4 == var24_7) {
            return var24_7;
        }
        ** GOTO lbl79
        {
            case 4: {
                var17_9 = (NotificationService)$continuation.L$2;
                paginationInput = (PaginationInput)$continuation.L$1;
                filter = (NotificationFilter)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl79:
                // 2 sources

                var7_10 = (Iterable)v4;
                var8_11 = Role.Companion;
                $i$f$map = false;
                var10_13 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var15_18 = (Role)item$iv$iv;
                    var18_20 = destination$iv$iv;
                    $i$a$-map-NotificationQueryEngine$getNotifications$page$2 = false;
                    var18_20.add(var8_11.convert((Role)p0));
                }
                $continuation.L$0 = paginationInput;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 5;
                v5 = var17_9.getNotificationsForUser((List)destination$iv$iv, var1_1, paginationInput, (Continuation)$continuation);
                if (v5 == var24_7) {
                    return var24_7;
                }
                ** GOTO lbl104
            }
            case 5: {
                paginationInput = (PaginationInput)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl104:
                // 2 sources

                v3 = (EntityPage)v5;
lbl105:
                // 2 sources

                page = v3;
                $this$map$iv = page.getItems();
                $i$f$map = false;
                $this$mapTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    p0 = (Notification)item$iv$iv;
                    var19_22 = destination$iv$iv;
                    $i$a$-map-NotificationQueryEngine$getNotifications$notificationPage$1 = false;
                    var19_22.add(NotificationDTO.Companion.fromNotification((Notification)it));
                }
                var22_23 = page.getLastEvaluatedKey();
                var23_24 = (List)destination$iv$iv;
                notificationPage = new EntityPage(var23_24, var22_23);
                return ConnectionDTO.Companion.fromEntityPage(notificationPage, (Function1)getNotifications.3.INSTANCE, paginationInput.getAfter());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object canGetTenant(RoutingContext var1_1, NotificationFilter var2_2, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof canGetTenant.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ NotificationQueryEngine this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return NotificationQueryEngine.access$canGetTenant(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = this;
                $this$canGetTenant_u24lambda_u241 = var4_7;
                $i$a$-runCatching-NotificationQueryEngine$canGetTenant$2 = false;
                v0 = $this$canGetTenant_u24lambda_u241.tenantManager;
                v1 = filter.getTenantId();
                Intrinsics.checkNotNull((Object)v1);
                $continuation.L$0 = ctx;
                $continuation.L$1 = filter;
                $continuation.L$2 = $this$canGetTenant_u24lambda_u241;
                $continuation.label = 1;
                v2 = v0.getTenant(v1, (Continuation)$continuation);
                ** if (v2 != var10_6) goto lbl28
lbl27:
                // 1 sources

                return var10_6;
lbl28:
                // 1 sources

                ** GOTO lbl38
            }
            case 1: {
                $i$a$-runCatching-NotificationQueryEngine$canGetTenant$2 = false;
                $this$canGetTenant_u24lambda_u241 = (NotificationQueryEngine)$continuation.L$2;
                filter = (NotificationFilter)$continuation.L$1;
                ctx = (RoutingContext)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl38:
                // 2 sources

                tenant = (Tenant)v2;
                v3 = $this$canGetTenant_u24lambda_u241.authEngine;
                v4 = filter.getTenantId();
                Intrinsics.checkNotNull((Object)v4);
                $continuation.L$0 = filter;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v5 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)v3, (RoleAction)RoleAction.VIEW, (String)v4, (RoleStore)((RoleStore)new RoutingContextRoleStore(ctx)), (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                ** if (v5 != var10_6) goto lbl49
lbl48:
                // 1 sources

                return var10_6;
lbl49:
                // 1 sources

                ** GOTO lbl57
            }
            case 2: {
                $i$a$-runCatching-NotificationQueryEngine$canGetTenant$2 = false;
                filter = (NotificationFilter)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl57:
                    // 2 sources

                    if (!((Boolean)v5).booleanValue()) {
                        NotificationQueryEngine.logger.error((Function0)new Function0<Object>(filter){
                            final /* synthetic */ NotificationFilter $filter;
                            {
                                this.$filter = $filter;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Failed to get notification for tenant " + this.$filter.getTenantId() + ". User is not authorized to VIEW this tenant.";
                            }
                        });
                        return Boxing.boxBoolean((boolean)false);
                    }
                    return Boxing.boxBoolean((boolean)true);
                }
                catch (Throwable $i$a$-runCatching-NotificationQueryEngine$canGetTenant$2) {
                    var4_7 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-NotificationQueryEngine$canGetTenant$2));
                    if (Result.exceptionOrNull-impl((Object)var4_7) != null) {
                        $i$a$-getOrElse-NotificationQueryEngine$canGetTenant$3 = false;
                        NotificationQueryEngine.logger.error((Function0)new Function0<Object>(filter){
                            final /* synthetic */ NotificationFilter $filter;
                            {
                                this.$filter = $filter;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Failed to get tenant for tenantId " + this.$filter.getTenantId() + ".";
                            }
                        });
                        return Boxing.boxBoolean((boolean)false);
                    }
                    throw new KotlinNothingValueException();
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$canGetTenant(NotificationQueryEngine $this, RoutingContext ctx, NotificationFilter filter, Continuation $completion) {
        return $this.canGetTenant(ctx, filter, (Continuation<? super Boolean>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/NotificationQueryEngine$Companion;", "", "()V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-notifications.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final KLogger getLogger() {
            return logger;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

