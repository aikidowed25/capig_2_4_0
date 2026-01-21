/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole
 *  com.facebook.business.cloudbridge.datamodel.role.AgencyRole
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantId
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.AgencyRole;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantId;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010J(\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u0015J8\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "", "accountManager", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "headlessClientManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;", "(Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;)V", "invalidateCacheForUser", "", "userId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAuthorizedOnHeadless", "", "roleStore", "Lcom/facebook/business/cloudbridge/controlplane/account/role/RoleStore;", "(Lcom/facebook/business/cloudbridge/controlplane/account/role/RoleStore;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAuthorizedOnPartner", "action", "Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;", "allowMetaAccess", "(Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;Lcom/facebook/business/cloudbridge/controlplane/account/role/RoleStore;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAuthorizedOnTenant", "tenantId", "canPartnerManaged", "(Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;Ljava/lang/String;Lcom/facebook/business/cloudbridge/controlplane/account/role/RoleStore;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public class AuthzEngine {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AccountManagementService accountManager;
    @NotNull
    private final HeadlessClientManagementService headlessClientManagementService;
    @NotNull
    public static final String ROLE_LIST_KEY = "role_list_key";

    @Inject
    public AuthzEngine(@NotNull AccountManagementService accountManager, @NotNull HeadlessClientManagementService headlessClientManagementService) {
        Intrinsics.checkNotNullParameter((Object)accountManager, (String)"accountManager");
        Intrinsics.checkNotNullParameter((Object)headlessClientManagementService, (String)"headlessClientManagementService");
        this.accountManager = accountManager;
        this.headlessClientManagementService = headlessClientManagementService;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object isAuthorizedOnPartner(@NotNull RoleAction var1_1, @NotNull RoleStore var2_2, boolean var3_3, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isAuthorizedOnPartner.1)) ** GOTO lbl-1000
        var8_5 = $completion;
        if ((var8_5.label & -2147483648) != 0) {
            var8_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AuthzEngine this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isAuthorizedOnPartner(null, null, false, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                minPartnerRole = AgencyRole.Companion.buildAgencyRoleName((RoleAction)action);
                $continuation.L$0 = minPartnerRole;
                $continuation.label = 1;
                v0 = roleStore.getRoles(this.accountManager, this.headlessClientManagementService, allowMetaAccess != false, (Continuation<? super Set<String>>)$continuation);
                if (v0 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl23
            }
            case 1: {
                minPartnerRole = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                roles = (Set)v0;
                return Boxing.boxBoolean((boolean)roles.contains(minPartnerRole));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object isAuthorizedOnPartner$default(AuthzEngine authzEngine, RoleAction roleAction, RoleStore roleStore, boolean bl, Continuation continuation, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isAuthorizedOnPartner");
        }
        if ((n & 4) != 0) {
            bl = false;
        }
        return authzEngine.isAuthorizedOnPartner(roleAction, roleStore, bl, (Continuation<? super Boolean>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object isAuthorizedOnHeadless(@NotNull RoleStore var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isAuthorizedOnHeadless.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AuthzEngine this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isAuthorizedOnHeadless(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = RoleStore.DefaultImpls.getRoles$default((RoleStore)roleStore, this.accountManager, this.headlessClientManagementService, false, (Continuation)$continuation, 4, null);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                roles = (Set)v0;
                return Boxing.boxBoolean((boolean)roles.contains("cloudbridge-headless"));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object isAuthorizedOnTenant(@NotNull RoleAction var1_1, @NotNull String var2_2, @NotNull RoleStore var3_3, boolean var4_4, boolean var5_5, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isAuthorizedOnTenant.1)) ** GOTO lbl-1000
        var11_7 = $completion;
        if ((var11_7.label & -2147483648) != 0) {
            var11_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                boolean Z$0;
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AuthzEngine this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isAuthorizedOnTenant(null, null, null, false, false, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                minTenantRole = AdvertiserRole.Companion.buildAdvertiserRoleName((RoleAction)action, new TenantId((String)tenantId));
                minPartnerRole = action == RoleAction.VIEW ? AgencyRole.Companion.buildAgencyRoleName(RoleAction.VIEW) : AgencyRole.Companion.buildAgencyRoleName(RoleAction.MANAGE);
                $continuation.L$0 = minTenantRole;
                $continuation.L$1 = minPartnerRole;
                $continuation.Z$0 = canPartnerManaged;
                $continuation.label = 1;
                v0 = roleStore.getRoles(this.accountManager, this.headlessClientManagementService, allowMetaAccess != false, (Continuation<? super Set<String>>)$continuation);
                if (v0 == var12_9) {
                    return var12_9;
                }
                ** GOTO lbl28
            }
            case 1: {
                canPartnerManaged = $continuation.Z$0;
                minPartnerRole = (String)$continuation.L$1;
                minTenantRole = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                return Boxing.boxBoolean((boolean)((roles = (Set)v0).contains(minTenantRole) != false || canPartnerManaged != false && roles.contains(minPartnerRole) != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object isAuthorizedOnTenant$default(AuthzEngine authzEngine, RoleAction roleAction, String string, RoleStore roleStore, boolean bl, boolean bl2, Continuation continuation, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isAuthorizedOnTenant");
        }
        if ((n & 0x10) != 0) {
            bl2 = false;
        }
        return authzEngine.isAuthorizedOnTenant(roleAction, string, roleStore, bl, bl2, (Continuation<? super Boolean>)continuation);
    }

    @Nullable
    public final Object invalidateCacheForUser(@NotNull String userId, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.accountManager.invalidateCacheForUser(userId, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine$Companion;", "", "()V", "ROLE_LIST_KEY", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

