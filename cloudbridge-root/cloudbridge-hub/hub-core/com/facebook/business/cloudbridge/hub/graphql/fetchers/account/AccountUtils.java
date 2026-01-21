/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt
 *  com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole
 *  com.facebook.business.cloudbridge.datamodel.role.AgencyRole
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.datamodel.user.UserStatus
 *  io.vertx.ext.auth.User
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt;
import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.AgencyRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodel.user.UserStatus;
import com.facebook.business.cloudbridge.hub.graphql.data.account.RoleDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.UserDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.AccountUtils;
import io.vertx.ext.auth.User;
import io.vertx.ext.web.RoutingContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 !2\u00020\u0001:\u0001!B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ \u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0016J0\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u001a\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0016J\u001e\u0010\u001f\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AccountUtils;", "", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "(Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;)V", "getDefaultTenantAccountId", "", "userId", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Ljava/lang/String;Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantStatus", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantStatus;", "tenant", "Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "(Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUser2FAStatus", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserById", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;", "includeTenants", "forceCanBeDeletedCheck", "(Ljava/lang/String;ZLio/vertx/ext/web/RoutingContext;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isHeadlessUser", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isOnlyAdmin", "isSelfUser", "(Lio/vertx/ext/web/RoutingContext;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAccountUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountUtils.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AccountUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,188:1\n1557#2:189\n1628#2,2:190\n774#2:192\n865#2,2:193\n774#2:195\n865#2,2:196\n1630#2:198\n1755#2,3:199\n808#2,11:202\n1557#2:213\n1628#2,3:214\n1663#2,8:217\n1557#2:225\n1628#2,3:226\n295#2,2:229\n*S KotlinDebug\n*F\n+ 1 AccountUtils.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AccountUtils\n*L\n36#1:189\n36#1:190,2\n39#1:192\n39#1:193,2\n46#1:195\n46#1:196,2\n36#1:198\n59#1:199,3\n97#1:202,11\n103#1:213\n103#1:214,3\n122#1:217,8\n123#1:225\n123#1:226,3\n175#1:229,2\n*E\n"})
public class AccountUtils {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AccountUtils(@NotNull AuthzEngine authzEngine, @NotNull TenantManager tenantManager, @NotNull UserManager userManager) {
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        this.authzEngine = authzEngine;
        this.tenantManager = tenantManager;
        this.userManager = userManager;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object isOnlyAdmin(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isOnlyAdmin.1)) ** GOTO lbl-1000
        var26_3 = $completion;
        if ((var26_3.label & -2147483648) != 0) {
            var26_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ AccountUtils this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isOnlyAdmin(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var27_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        block0 : switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.label = 1;
                v0 = this.userManager.getUserById(userId, (Continuation)$continuation);
                if (v0 == var27_5) {
                    return var27_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                userId = (String)$continuation.L$1;
                this = (AccountUtils)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                userBizObj = (com.facebook.business.cloudbridge.datamodel.user.User)v0;
                $this$map$iv = userBizObj.getRoles();
                $i$f$map = false;
                var6_9 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var9_12 = $this$mapTo$iv$iv.iterator();
lbl31:
                // 2 sources

                while (var9_12.hasNext()) {
                    item$iv$iv = var9_12.next();
                    var11_14 = (Role)item$iv$iv;
                    var24_32 = destination$iv$iv;
                    $i$a$-map-AccountUtils$isOnlyAdmin$2 = false;
                    if (!(r instanceof AgencyRole) || ((AgencyRole)r).getAction() != RoleAction.ADMIN) break block0;
                    $continuation.L$0 = this;
                    $continuation.L$1 = userId;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var9_12;
                    $continuation.L$4 = var24_32;
                    $continuation.label = 2;
                    v1 = this.userManager.getAdminUsersForPartner((Continuation)$continuation);
                    if (v1 == var27_5) {
                        return var27_5;
                    }
                    ** GOTO lbl59
                }
                break;
            }
            case 2: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-AccountUtils$isOnlyAdmin$2 = false;
                var24_32 = (Collection)$continuation.L$4;
                var9_12 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (AccountUtils)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl59:
                // 2 sources

                $this$filter$iv = (Iterable)v1;
                $i$f$filter = false;
                var15_19 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    u = (com.facebook.business.cloudbridge.datamodel.user.User)element$iv$iv;
                    $i$a$-filter-AccountUtils$isOnlyAdmin$2$partnerUsers$1 = false;
                    if (!(u.getStatus() == UserStatus.ACTIVATED)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                partnerUsers = (List)destination$iv$iv;
                if (partnerUsers.isEmpty() || partnerUsers.size() == 1 && Intrinsics.areEqual((Object)((com.facebook.business.cloudbridge.datamodel.user.User)partnerUsers.get(0)).getId(), (Object)userId)) {
                    return Boxing.boxBoolean((boolean)true);
                }
                ** GOTO lbl113
            }
        }
        if (!(r instanceof AdvertiserRole) || ((AdvertiserRole)r).getAction() != RoleAction.ADMIN) ** GOTO lbl113
        tenantId = ((AdvertiserRole)r).getTenantId().getId();
        $continuation.L$0 = this;
        $continuation.L$1 = userId;
        $continuation.L$2 = destination$iv$iv;
        $continuation.L$3 = var9_12;
        $continuation.L$4 = var24_32;
        $continuation.label = 3;
        v2 = this.userManager.getAdminUsersForTenant(tenantId, (Continuation)$continuation);
        if (v2 == var27_5) {
            return var27_5;
        }
        ** GOTO lbl98
        {
            case 3: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-AccountUtils$isOnlyAdmin$2 = false;
                var24_32 = (Collection)$continuation.L$4;
                var9_12 = (Iterator)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (AccountUtils)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl98:
                // 2 sources

                $this$filter$iv = (Iterable)v2;
                $i$f$filter = false;
                destination$iv$iv = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    u = (com.facebook.business.cloudbridge.datamodel.user.User)element$iv$iv;
                    $i$a$-filter-AccountUtils$isOnlyAdmin$2$tenantUsers$1 = false;
                    if (!(u.getStatus() == UserStatus.ACTIVATED)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                tenantUsers = (List)destination$iv$iv;
                if (tenantUsers.isEmpty() || tenantUsers.size() == 1 && Intrinsics.areEqual((Object)((com.facebook.business.cloudbridge.datamodel.user.User)tenantUsers.get(0)).getId(), (Object)userId)) {
                    return Boxing.boxBoolean((boolean)true);
                }
lbl113:
                // 4 sources

                var24_32.add(Unit.INSTANCE);
                ** GOTO lbl31
            }
        }
        (List)destination$iv$iv;
        return Boxing.boxBoolean((boolean)false);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getTenantStatus(@NotNull Tenant var1_1, @NotNull Continuation<? super TenantStatus> $completion) {
        if (!($completion instanceof getTenantStatus.1)) ** GOTO lbl-1000
        var11_3 = $completion;
        if ((var11_3.label & -2147483648) != 0) {
            var11_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AccountUtils this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenantStatus(null, (Continuation<? super TenantStatus>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.label = 1;
                v0 = this.userManager.getUsersForTenant(tenant.getId(), (Continuation)$continuation);
                if (v0 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenant = (Tenant)$continuation.L$1;
                this = (AccountUtils)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                $this$any$iv = (Iterable)v0;
                $i$f$any = false;
                if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl29
                v1 = false;
                ** GOTO lbl36
lbl29:
                // 2 sources

                for (T element$iv : $this$any$iv) {
                    it = (com.facebook.business.cloudbridge.datamodel.user.User)element$iv;
                    $i$a$-any-AccountUtils$getTenantStatus$activeUserExist$1 = false;
                    if (!(it.getStatus() == UserStatus.ACTIVATED)) continue;
                    v1 = true;
                    ** GOTO lbl36
                }
                v1 = activeUserExist = false;
lbl36:
                // 3 sources

                v2 = activeUserExist == false && tenant.getStatus() == TenantStatus.ACTIVE && tenant.getCanPartnerManage() == false ? TenantStatus.PENDING_CONFIGURATION : (tenantStatus = (activeUserExist != false || tenant.getCanPartnerManage() != false) && tenant.getStatus() == TenantStatus.PENDING_CONFIGURATION ? TenantStatus.ACTIVE : tenant.getStatus());
                if (tenantStatus != tenant.getStatus()) {
                    $continuation.L$0 = tenantStatus;
                    $continuation.L$1 = null;
                    $continuation.label = 2;
                    v3 = this.tenantManager.updateTenant(tenant.getId(), null, Boxing.boxInt((int)tenantStatus.status), null, null, (Continuation)$continuation);
                    if (v3 == var12_5) {
                        return var12_5;
                    }
                }
                ** GOTO lbl49
            }
            case 2: {
                tenantStatus = (TenantStatus)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl49:
                // 2 sources

                return tenantStatus;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object getUserById(@NotNull String var1_1, boolean var2_2, @NotNull RoutingContext var3_3, boolean var4_4, @NotNull Continuation<? super UserDTO> $completion) {
        if (!($completion instanceof getUserById.1)) ** GOTO lbl-1000
        var41_6 = $completion;
        if ((var41_6.label & -2147483648) != 0) {
            var41_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                Object L$9;
                Object L$10;
                Object L$11;
                boolean Z$0;
                boolean Z$1;
                boolean Z$2;
                boolean Z$3;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ AccountUtils this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getUserById(null, false, null, false, (Continuation<? super UserDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var62_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                loginUserId = UserUtilKt.getUserAccountId((User)ctx.user());
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = ctx;
                $continuation.L$3 = loginUserId;
                $continuation.Z$0 = includeTenants;
                $continuation.Z$1 = forceCanBeDeletedCheck;
                $continuation.label = 1;
                v0 = this.userManager.getUserById(userId, (Continuation)$continuation);
                if (v0 == var62_8) {
                    return var62_8;
                }
                ** GOTO lbl33
            }
            case 1: {
                forceCanBeDeletedCheck = $continuation.Z$1;
                includeTenants = $continuation.Z$0;
                loginUserId = (String)$continuation.L$3;
                ctx = (RoutingContext)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (AccountUtils)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                userBizObj = (com.facebook.business.cloudbridge.datamodel.user.User)v0;
                tenantList = new ArrayList<E>();
                if (!includeTenants) ** GOTO lbl63
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = ctx;
                $continuation.L$3 = loginUserId;
                $continuation.L$4 = userBizObj;
                $continuation.L$5 = tenantList;
                $continuation.Z$0 = includeTenants;
                $continuation.Z$1 = forceCanBeDeletedCheck;
                $continuation.label = 2;
                v1 = TenantManager.getTenantsForUser$default((TenantManager)this.tenantManager, (String)userBizObj.getId(), (boolean)false, (Continuation)$continuation, (int)2, null);
                if (v1 == var62_8) {
                    return var62_8;
                }
                ** GOTO lbl60
            }
            case 2: {
                forceCanBeDeletedCheck = $continuation.Z$1;
                includeTenants = $continuation.Z$0;
                tenantList = (List)$continuation.L$5;
                userBizObj = (com.facebook.business.cloudbridge.datamodel.user.User)$continuation.L$4;
                loginUserId = (String)$continuation.L$3;
                ctx = (RoutingContext)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (AccountUtils)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl60:
                // 2 sources

                tenantsWithExplicitRolePermission = (List)v1;
                tenantList.addAll(tenantsWithExplicitRolePermission);
lbl63:
                // 2 sources

                $this$filterIsInstance$iv = userBizObj.getRoles();
                $i$f$filterIsInstance = false;
                var12_17 = $this$filterIsInstance$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterIsInstanceTo = false;
                for (Iterator<T> element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                    if (!(element$iv$iv /* !! */  instanceof AgencyRole)) continue;
                    destination$iv$iv.add(element$iv$iv /* !! */ );
                }
                v2 = hasPartnerPermission = ((Collection)((List)destination$iv$iv)).isEmpty() == false;
                if (!hasPartnerPermission || !includeTenants) ** GOTO lbl100
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = ctx;
                $continuation.L$3 = loginUserId;
                $continuation.L$4 = userBizObj;
                $continuation.L$5 = tenantList;
                $continuation.Z$0 = forceCanBeDeletedCheck;
                $continuation.label = 3;
                v3 = this.tenantManager.getAllPartnerAllowedTenant((Continuation)$continuation);
                if (v3 == var62_8) {
                    return var62_8;
                }
                ** GOTO lbl97
            }
            case 3: {
                forceCanBeDeletedCheck = $continuation.Z$0;
                tenantList = (List)$continuation.L$5;
                userBizObj = (com.facebook.business.cloudbridge.datamodel.user.User)$continuation.L$4;
                loginUserId = (String)$continuation.L$3;
                ctx = (RoutingContext)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (AccountUtils)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl97:
                // 2 sources

                partnerManagedTenants = (List)v3;
                tenantList.addAll(partnerManagedTenants);
lbl100:
                // 2 sources

                $this$map$iv = userBizObj.getRoles();
                $i$f$map = false;
                destination$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                element$iv$iv /* !! */  = $this$mapTo$iv$iv.iterator();
lbl106:
                // 2 sources

                while (element$iv$iv /* !! */ .hasNext()) {
                    item$iv$iv = element$iv$iv /* !! */ .next();
                    var18_30 = (Role)item$iv$iv;
                    var32_45 = destination$iv$iv;
                    $i$a$-map-AccountUtils$getUserById$roles$1 = false;
                    tenantId = r.getTenantId();
                    var21_38 = tenantId;
                    if (!(var21_38 == null || StringsKt.isBlank((CharSequence)var21_38) != false)) ** GOTO lbl116
                    v4 = new RoleDTO(r.getName(), r.getDisplayName(), "Host");
                    ** GOTO lbl160
lbl116:
                    // 1 sources

                    var22_40 = r.getDisplayName();
                    var23_41 = r.getName();
                    $continuation.L$0 = this;
                    $continuation.L$1 = userId;
                    $continuation.L$2 = ctx;
                    $continuation.L$3 = loginUserId;
                    $continuation.L$4 = userBizObj;
                    $continuation.L$5 = tenantList;
                    $continuation.L$6 = destination$iv$iv;
                    $continuation.L$7 = element$iv$iv /* !! */ ;
                    $continuation.L$8 = var22_40;
                    $continuation.L$9 = var23_41;
                    $continuation.L$10 = var32_45;
                    $continuation.Z$0 = forceCanBeDeletedCheck;
                    $continuation.label = 4;
                    v5 = this.tenantManager.getTenant(tenantId, (Continuation)$continuation);
                    if (v5 == var62_8) {
                        return var62_8;
                    }
                    ** GOTO lbl154
                }
                break;
            }
            case 4: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-AccountUtils$getUserById$roles$1 = false;
                forceCanBeDeletedCheck = $continuation.Z$0;
                var32_45 = (Collection)$continuation.L$10;
                var23_41 = (String)$continuation.L$9;
                var22_40 = (String)$continuation.L$8;
                element$iv$iv /* !! */  = (Iterator)$continuation.L$7;
                destination$iv$iv = (Collection)$continuation.L$6;
                tenantList = (List)$continuation.L$5;
                userBizObj = (com.facebook.business.cloudbridge.datamodel.user.User)$continuation.L$4;
                loginUserId = (String)$continuation.L$3;
                ctx = (RoutingContext)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (AccountUtils)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl154:
                // 2 sources

                var24_42 = v5;
                var42_46 = ((Tenant)var24_42).getName();
                var43_47 = var22_40;
                var44_48 = var23_41;
                v4 = new RoleDTO(var44_48, var43_47, var42_46);
lbl160:
                // 2 sources

                var32_45.add(v4);
                ** GOTO lbl106
            }
        }
        roles = (List)destination$iv$iv;
        roleStore = new RoutingContextRoleStore(ctx);
        $this$distinctBy$iv = tenantList;
        $i$f$distinctBy = false;
        set$iv = new HashSet<E>();
        list$iv = new ArrayList<E>();
        for (E e$iv : $this$distinctBy$iv) {
            it = (Tenant)e$iv;
            $i$a$-distinctBy-AccountUtils$getUserById$tenantDTOs$1 = false;
            key$iv = it.getId();
            if (!set$iv.add(key$iv)) continue;
            list$iv.add(e$iv);
        }
        $this$map$iv = list$iv;
        $i$f$map = false;
        set$iv = $this$map$iv;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $i$f$mapTo = false;
        var18_30 = $this$mapTo$iv$iv.iterator();
lbl183:
        // 2 sources

        while (var18_30.hasNext()) {
            item$iv$iv = var18_30.next();
            $i$a$-distinctBy-AccountUtils$getUserById$tenantDTOs$1 = (Tenant)item$iv$iv;
            var32_45 = destination$iv$iv;
            $i$a$-map-AccountUtils$getUserById$tenantDTOs$2 = false;
            var22_40 = t.getName();
            var23_41 = t.getId();
            $continuation.L$0 = this;
            $continuation.L$1 = userId;
            $continuation.L$2 = loginUserId;
            $continuation.L$3 = userBizObj;
            $continuation.L$4 = roles;
            $continuation.L$5 = roleStore;
            $continuation.L$6 = destination$iv$iv;
            $continuation.L$7 = var18_30;
            $continuation.L$8 = t;
            $continuation.L$9 = var22_40;
            $continuation.L$10 = var23_41;
            $continuation.L$11 = var32_45;
            $continuation.Z$0 = forceCanBeDeletedCheck;
            $continuation.label = 5;
            v6 = this.getTenantStatus(t, (Continuation<? super TenantStatus>)$continuation);
            if (v6 == var62_8) {
                return var62_8;
            }
            ** GOTO lbl228
        }
        {
            break;
            case 5: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-AccountUtils$getUserById$tenantDTOs$2 = false;
                forceCanBeDeletedCheck = $continuation.Z$0;
                var32_45 = (Collection)$continuation.L$11;
                var23_41 = (String)$continuation.L$10;
                var22_40 = (String)$continuation.L$9;
                t = (Tenant)$continuation.L$8;
                var18_30 = (Iterator<T>)$continuation.L$7;
                destination$iv$iv = (Collection)$continuation.L$6;
                roleStore = (RoutingContextRoleStore)$continuation.L$5;
                roles = (List)$continuation.L$4;
                userBizObj = (com.facebook.business.cloudbridge.datamodel.user.User)$continuation.L$3;
                loginUserId = (String)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (AccountUtils)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl228:
                // 2 sources

                var24_43 = v6;
                var25_49 = null;
                var26_50 = null;
                var27_51 = null;
                var28_52 = t.getCanPartnerManage();
                var24_44 = ((TenantStatus)var24_43).status;
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = loginUserId;
                $continuation.L$3 = userBizObj;
                $continuation.L$4 = roles;
                $continuation.L$5 = roleStore;
                $continuation.L$6 = destination$iv$iv;
                $continuation.L$7 = var18_30;
                $continuation.L$8 = t;
                $continuation.L$9 = var22_40;
                $continuation.L$10 = var23_41;
                $continuation.L$11 = var32_45;
                $continuation.Z$0 = forceCanBeDeletedCheck;
                $continuation.I$0 = var24_44;
                $continuation.Z$1 = var28_52;
                $continuation.label = 6;
                v7 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.MANAGE, (String)t.getId(), (RoleStore)((RoleStore)roleStore), (boolean)t.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                if (v7 == var62_8) {
                    return var62_8;
                }
                ** GOTO lbl278
            }
            case 6: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-AccountUtils$getUserById$tenantDTOs$2 = false;
                var28_52 = $continuation.Z$1;
                var24_44 = $continuation.I$0;
                forceCanBeDeletedCheck = $continuation.Z$0;
                var32_45 = (Collection)$continuation.L$11;
                var27_51 = null;
                var26_50 = null;
                var25_49 = null;
                var23_41 = (String)$continuation.L$10;
                var22_40 = (String)$continuation.L$9;
                t = (Tenant)$continuation.L$8;
                var18_30 = (Iterator)$continuation.L$7;
                destination$iv$iv = (Collection)$continuation.L$6;
                roleStore = (RoutingContextRoleStore)$continuation.L$5;
                roles = (List)$continuation.L$4;
                userBizObj = (com.facebook.business.cloudbridge.datamodel.user.User)$continuation.L$3;
                loginUserId = (String)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (AccountUtils)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl278:
                // 2 sources

                var29_54 = v7;
                var29_53 = (Boolean)var29_54;
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = loginUserId;
                $continuation.L$3 = userBizObj;
                $continuation.L$4 = roles;
                $continuation.L$5 = roleStore;
                $continuation.L$6 = destination$iv$iv;
                $continuation.L$7 = var18_30;
                $continuation.L$8 = t;
                $continuation.L$9 = var22_40;
                $continuation.L$10 = var23_41;
                $continuation.L$11 = var32_45;
                $continuation.Z$0 = forceCanBeDeletedCheck;
                $continuation.I$0 = var24_44;
                $continuation.Z$1 = var28_52;
                $continuation.Z$2 = var29_53;
                $continuation.label = 7;
                v8 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.VIEW, (String)t.getId(), (RoleStore)((RoleStore)roleStore), (boolean)t.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                if (v8 == var62_8) {
                    return var62_8;
                }
                ** GOTO lbl326
            }
            case 7: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-AccountUtils$getUserById$tenantDTOs$2 = false;
                var29_53 = $continuation.Z$2;
                var28_52 = $continuation.Z$1;
                var24_44 = $continuation.I$0;
                forceCanBeDeletedCheck = $continuation.Z$0;
                var32_45 = (Collection)$continuation.L$11;
                var27_51 = null;
                var26_50 = null;
                var25_49 = null;
                var23_41 = (String)$continuation.L$10;
                var22_40 = (String)$continuation.L$9;
                t = (Tenant)$continuation.L$8;
                var18_30 = (Iterator)$continuation.L$7;
                destination$iv$iv = (Collection)$continuation.L$6;
                roleStore = (RoutingContextRoleStore)$continuation.L$5;
                roles = (List)$continuation.L$4;
                userBizObj = (com.facebook.business.cloudbridge.datamodel.user.User)$continuation.L$3;
                loginUserId = (String)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (AccountUtils)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl326:
                // 2 sources

                var30_56 = v8;
                var30_55 = (Boolean)var30_56;
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = loginUserId;
                $continuation.L$3 = userBizObj;
                $continuation.L$4 = roles;
                $continuation.L$5 = roleStore;
                $continuation.L$6 = destination$iv$iv;
                $continuation.L$7 = var18_30;
                $continuation.L$8 = var22_40;
                $continuation.L$9 = var23_41;
                $continuation.L$10 = var32_45;
                $continuation.L$11 = null;
                $continuation.Z$0 = forceCanBeDeletedCheck;
                $continuation.I$0 = var24_44;
                $continuation.Z$1 = var28_52;
                $continuation.Z$2 = var29_53;
                $continuation.Z$3 = var30_55;
                $continuation.label = 8;
                v9 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.ADMIN, (String)t.getId(), (RoleStore)((RoleStore)roleStore), (boolean)t.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                if (v9 == var62_8) {
                    return var62_8;
                }
                ** GOTO lbl375
            }
            case 8: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-AccountUtils$getUserById$tenantDTOs$2 = false;
                var30_55 = $continuation.Z$3;
                var29_53 = $continuation.Z$2;
                var28_52 = $continuation.Z$1;
                var24_44 = $continuation.I$0;
                forceCanBeDeletedCheck = $continuation.Z$0;
                var32_45 = (Collection)$continuation.L$10;
                var27_51 = null;
                var26_50 = null;
                var25_49 = null;
                var23_41 = (String)$continuation.L$9;
                var22_40 = (String)$continuation.L$8;
                var18_30 = (Iterator)$continuation.L$7;
                destination$iv$iv = (Collection)$continuation.L$6;
                roleStore = (RoutingContextRoleStore)$continuation.L$5;
                roles = (List)$continuation.L$4;
                userBizObj = (com.facebook.business.cloudbridge.datamodel.user.User)$continuation.L$3;
                loginUserId = (String)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (AccountUtils)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl375:
                // 2 sources

                var31_57 = v9;
                var45_58 = (Boolean)var31_57;
                var46_59 = var30_55;
                var47_60 = var29_53;
                var48_61 = var25_49;
                var49_62 = var26_50;
                var50_63 = var27_51;
                var51_64 = var28_52;
                var52_65 = var24_44;
                var53_66 = var22_40;
                var54_67 = var23_41;
                var32_45.add(new TenantDTO(var54_67, var53_66, var52_65, var51_64 != false, var50_63, var49_62, var48_61, var47_60 != false, var46_59 != false, var45_58 != false));
                ** GOTO lbl183
            }
        }
        tenantDTOs = (List)destination$iv$iv;
        v10 = userBizObj.getId();
        v11 = userBizObj.getEmail();
        v12 = userBizObj.getStatus().getType();
        v13 = roles;
        v14 = tenantDTOs;
        v15 = Intrinsics.areEqual((Object)loginUserId, (Object)userId);
        if (!forceCanBeDeletedCheck) ** GOTO lbl-1000
        var38_68 = v15;
        var37_69 = v14;
        var36_70 = v13;
        var35_71 = v12;
        var34_72 = v11;
        var33_73 = v10;
        $continuation.L$0 = var33_73;
        $continuation.L$1 = var34_72;
        $continuation.L$2 = var36_70;
        $continuation.L$3 = var37_69;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.L$7 = null;
        $continuation.L$8 = null;
        $continuation.L$9 = null;
        $continuation.L$10 = null;
        $continuation.I$0 = var35_71;
        $continuation.Z$0 = var38_68;
        $continuation.label = 9;
        v16 = this.isOnlyAdmin(userId, (Continuation<? super Boolean>)$continuation);
        if (v16 == var62_8) {
            return var62_8;
        }
        ** GOTO lbl431
        {
            case 9: {
                var38_68 = $continuation.Z$0;
                var35_71 = $continuation.I$0;
                var37_69 = (List)$continuation.L$3;
                var36_70 = (List)$continuation.L$2;
                var34_72 = (String)$continuation.L$1;
                var33_73 = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v16 = $result;
lbl431:
                // 2 sources

                var39_74 = v16;
                v10 = var33_73;
                v11 = var34_72;
                v12 = var35_71;
                v13 = var36_70;
                v14 = var37_69;
                v15 = var38_68;
                if (!((Boolean)var39_74).booleanValue()) {
                    v17 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v17 = false;
                }
                var55_75 = v17;
                var56_76 = v15;
                var57_77 = v14;
                var58_78 = v13;
                var59_79 = v12;
                var60_80 = v11;
                var61_81 = v10;
                return new UserDTO(var61_81, var60_80, var59_79, var58_78, var57_77, var56_76 != false, var55_75 != false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getUserById$default(AccountUtils accountUtils, String string, boolean bl, RoutingContext routingContext, boolean bl2, Continuation continuation, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserById");
        }
        if ((n & 8) != 0) {
            bl2 = false;
        }
        return accountUtils.getUserById(string, bl, routingContext, bl2, (Continuation<? super UserDTO>)continuation);
    }

    @Nullable
    public final Object getUser2FAStatus(@NotNull String userId, @NotNull Continuation<? super Boolean> $completion) {
        return this.userManager.check2FAStatus(userId, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getDefaultTenantAccountId(@NotNull String var1_1, @NotNull RoutingContext var2_2, @NotNull Continuation<? super String> $completion) {
        block16: {
            if (!($completion instanceof getDefaultTenantAccountId.1)) ** GOTO lbl-1000
            var15_4 = $completion;
            if ((var15_4.label & -2147483648) != 0) {
                var15_4.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    /* synthetic */ Object result;
                    final /* synthetic */ AccountUtils this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.getDefaultTenantAccountId(null, null, (Continuation<? super String>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var16_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    roleStore = new RoutingContextRoleStore((RoutingContext)ctx);
                    $continuation.L$0 = this;
                    $continuation.L$1 = roleStore;
                    $continuation.label = 1;
                    v0 = this.userManager.getUserById((String)userId, (Continuation)$continuation);
                    if (v0 == var16_6) {
                        return var16_6;
                    }
                    ** GOTO lbl25
                }
                case 1: {
                    roleStore = (RoutingContextRoleStore)$continuation.L$1;
                    this = (AccountUtils)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl25:
                    // 2 sources

                    userBizObj = (com.facebook.business.cloudbridge.datamodel.user.User)v0;
                    $continuation.L$0 = this;
                    $continuation.L$1 = userBizObj;
                    $continuation.label = 2;
                    v1 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.VIEW, (RoleStore)((RoleStore)roleStore), (boolean)false, (Continuation)$continuation, (int)4, null);
                    if (v1 == var16_6) {
                        return var16_6;
                    }
                    ** GOTO lbl38
                }
                case 2: {
                    userBizObj = (com.facebook.business.cloudbridge.datamodel.user.User)$continuation.L$1;
                    this = (AccountUtils)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl38:
                    // 2 sources

                    if (canPartnerManage = ((Boolean)v1).booleanValue()) break;
                    $continuation.L$0 = this;
                    $continuation.L$1 = null;
                    $continuation.label = 3;
                    v2 = TenantManager.getTenantsForUser$default((TenantManager)this.tenantManager, (String)userBizObj.getId(), (boolean)false, (Continuation)$continuation, (int)2, null);
                    if (v2 == var16_6) {
                        return var16_6;
                    }
                    ** GOTO lbl50
                }
                case 3: {
                    this = (AccountUtils)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl50:
                    // 2 sources

                    v3 = (List)v2;
                    ** GOTO lbl64
                }
            }
            $continuation.L$0 = this;
            $continuation.L$1 = null;
            $continuation.label = 4;
            v4 = this.tenantManager.getTenantByPage(0, 1, "status", "asc", "", true, (Continuation)$continuation);
            if (v4 == var16_6) {
                return var16_6;
            }
            ** GOTO lbl63
            {
                case 4: {
                    this = (AccountUtils)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl63:
                    // 2 sources

                    v3 = (List)v4;
lbl64:
                    // 2 sources

                    tenants = v3;
                    $this$firstOrNull$iv = tenants;
                    $i$f$firstOrNull = false;
                    var10_13 = $this$firstOrNull$iv.iterator();
lbl68:
                    // 2 sources

                    while (var10_13.hasNext()) {
                        element$iv = var10_13.next();
                        it = (Tenant)element$iv;
                        $i$a$-firstOrNull-AccountUtils$getDefaultTenantAccountId$2 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = var10_13;
                        $continuation.L$2 = element$iv;
                        $continuation.label = 5;
                        v5 = this.getTenantStatus(it, (Continuation<? super TenantStatus>)$continuation);
                        if (v5 == var16_6) {
                            return var16_6;
                        }
                        ** GOTO lbl89
                    }
                    break;
                }
                case 5: {
                    $i$f$firstOrNull = false;
                    $i$a$-firstOrNull-AccountUtils$getDefaultTenantAccountId$2 = false;
                    element$iv = $continuation.L$2;
                    var10_13 = (Iterator<T>)$continuation.L$1;
                    this = (AccountUtils)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl89:
                    // 2 sources

                    if (!(v5 == TenantStatus.ACTIVE)) ** GOTO lbl68
                    v6 = element$iv;
                    break block16;
                }
            }
            v6 = null;
        }
        v7 = (Tenant)v6;
        return v7 != null ? v7.getId() : null;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object isSelfUser(@NotNull RoutingContext ctx, @NotNull String userId, @NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)Intrinsics.areEqual((Object)UserUtilKt.getUserAccountId((User)ctx.user()), (Object)userId));
    }

    @Nullable
    public final Object isHeadlessUser(@NotNull RoutingContext ctx, @NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((ctx.user() == null ? 1 : 0) != 0);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AccountUtils$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

