/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole
 *  com.facebook.business.cloudbridge.datamodel.role.AgencyRole
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantId
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.role;

import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.role.NoSuchRoleException;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleCreater;
import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.AgencyRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantId;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\"\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\bH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/role/RoleCreater;", "", "accountManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "(Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;)V", "getAccountManagementService", "()Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "getOrCreateAdvertiserRoles", "", "Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;", "Lcom/facebook/business/cloudbridge/datamodel/role/AdvertiserRole;", "tenantId", "Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantId;", "(Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantId;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrCreateAgencyRoles", "Lcom/facebook/business/cloudbridge/datamodel/role/AgencyRole;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrCreateRole", "Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "roleName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class RoleCreater {
    @NotNull
    private final AccountManagementService accountManagementService;

    public RoleCreater(@NotNull AccountManagementService accountManagementService) {
        Intrinsics.checkNotNullParameter((Object)accountManagementService, (String)"accountManagementService");
        this.accountManagementService = accountManagementService;
    }

    @NotNull
    public final AccountManagementService getAccountManagementService() {
        return this.accountManagementService;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getOrCreateAgencyRoles(@NotNull Continuation<? super Map<RoleAction, AgencyRole>> $completion) {
        if (!($completion instanceof getOrCreateAgencyRoles.1)) ** GOTO lbl-1000
        var10_2 = $completion;
        if ((var10_2.label & -2147483648) != 0) {
            var10_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ RoleCreater this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getOrCreateAgencyRoles((Continuation<? super Map<RoleAction, AgencyRole>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                viewRoleName = AgencyRole.Companion.buildAgencyRoleName(RoleAction.VIEW);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getOrCreateRole(viewRoleName, (Continuation<? super Role>)$continuation);
                if (v0 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                this = (RoleCreater)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                var11_6 = (Role)v0;
                viewRole = new AgencyRole(var11_6);
                manageRoleName = AgencyRole.Companion.buildAgencyRoleName(RoleAction.MANAGE);
                $continuation.L$0 = this;
                $continuation.L$1 = viewRole;
                $continuation.label = 2;
                v1 = this.getOrCreateRole(manageRoleName, (Continuation<? super Role>)$continuation);
                if (v1 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl38
            }
            case 2: {
                viewRole = (AgencyRole)$continuation.L$1;
                this = (RoleCreater)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl38:
                // 2 sources

                var12_9 = (Role)v1;
                manageRole = new AgencyRole(var12_9);
                adminRoleName = AgencyRole.Companion.buildAgencyRoleName(RoleAction.ADMIN);
                $continuation.L$0 = viewRole;
                $continuation.L$1 = manageRole;
                $continuation.label = 3;
                v2 = this.getOrCreateRole(adminRoleName, (Continuation<? super Role>)$continuation);
                if (v2 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl53
            }
            case 3: {
                manageRole = (AgencyRole)$continuation.L$1;
                viewRole = (AgencyRole)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl53:
                // 2 sources

                var13_12 = (Role)v2;
                adminRole = new AgencyRole(var13_12);
                var8_14 = new Pair[]{TuplesKt.to((Object)RoleAction.VIEW, (Object)viewRole), TuplesKt.to((Object)RoleAction.MANAGE, (Object)manageRole), TuplesKt.to((Object)RoleAction.ADMIN, (Object)adminRole)};
                return MapsKt.mapOf((Pair[])var8_14);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getOrCreateAdvertiserRoles(@NotNull TenantId var1_1, @NotNull Continuation<? super Map<RoleAction, AdvertiserRole>> $completion) {
        if (!($completion instanceof getOrCreateAdvertiserRoles.1)) ** GOTO lbl-1000
        var11_3 = $completion;
        if ((var11_3.label & -2147483648) != 0) {
            var11_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ RoleCreater this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getOrCreateAdvertiserRoles(null, (Continuation<? super Map<RoleAction, AdvertiserRole>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                viewRoleName = AdvertiserRole.Companion.buildAdvertiserRoleName(RoleAction.VIEW, tenantId);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.getOrCreateRole(viewRoleName, (Continuation<? super Role>)$continuation);
                if (v0 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                tenantId = (TenantId)$continuation.L$1;
                this = (RoleCreater)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                var12_7 = (Role)v0;
                viewRole = new AdvertiserRole(var12_7);
                manageRoleName = AdvertiserRole.Companion.buildAdvertiserRoleName(RoleAction.MANAGE, tenantId);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = viewRole;
                $continuation.label = 2;
                v1 = this.getOrCreateRole(manageRoleName, (Continuation<? super Role>)$continuation);
                if (v1 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl42
            }
            case 2: {
                viewRole = (AdvertiserRole)$continuation.L$2;
                tenantId = (TenantId)$continuation.L$1;
                this = (RoleCreater)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl42:
                // 2 sources

                var13_10 = (Role)v1;
                manageRole = new AdvertiserRole(var13_10);
                adminRoleName = AdvertiserRole.Companion.buildAdvertiserRoleName(RoleAction.ADMIN, tenantId);
                $continuation.L$0 = viewRole;
                $continuation.L$1 = manageRole;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v2 = this.getOrCreateRole(adminRoleName, (Continuation<? super Role>)$continuation);
                if (v2 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl58
            }
            case 3: {
                manageRole = (AdvertiserRole)$continuation.L$1;
                viewRole = (AdvertiserRole)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl58:
                // 2 sources

                var14_13 = (Role)v2;
                adminRole = new AdvertiserRole(var14_13);
                var9_15 = new Pair[]{TuplesKt.to((Object)RoleAction.VIEW, (Object)viewRole), TuplesKt.to((Object)RoleAction.MANAGE, (Object)manageRole), TuplesKt.to((Object)RoleAction.ADMIN, (Object)adminRole)};
                return MapsKt.mapOf((Pair[])var9_15);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getOrCreateRole(String var1_1, Continuation<? super Role> $completion) {
        if (!($completion instanceof getOrCreateRole.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ RoleCreater this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return RoleCreater.access$getOrCreateRole(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = roleName;
                $continuation.label = 1;
                v0 = this.accountManagementService.getRoleByName(roleName, (Continuation<? super Role>)$continuation);
                ** if (v0 != var8_5) goto lbl20
lbl19:
                // 1 sources

                return var8_5;
lbl20:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                roleName = (String)$continuation.L$1;
                this = (RoleCreater)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl28:
                    // 2 sources

                    var3_6 = (Role)v0;
                    ** GOTO lbl54
                }
                catch (NoSuchRoleException var4_7) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = roleName;
                    $continuation.label = 2;
                    v1 = this.accountManagementService.createRole(roleName, (Continuation<? super Unit>)$continuation);
                    if (v1 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl43
                }
            }
            case 2: {
                roleName = (String)$continuation.L$1;
                this = (RoleCreater)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl43:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v2 = this.accountManagementService.getRoleByName(roleName, (Continuation<? super Role>)$continuation);
                if (v2 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl53
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl53:
                // 2 sources

                var3_6 = role = (Role)v2;
lbl54:
                // 2 sources

                return var3_6;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getOrCreateRole(RoleCreater $this, String roleName, Continuation $completion) {
        return $this.getOrCreateRole(roleName, (Continuation<? super Role>)$completion);
    }
}

