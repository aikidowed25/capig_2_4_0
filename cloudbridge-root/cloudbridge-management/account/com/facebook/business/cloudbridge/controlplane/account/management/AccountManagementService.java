/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EdgeDTO
 *  com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole
 *  com.facebook.business.cloudbridge.datamodel.role.AgencyRole
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.management;

import com.facebook.business.cloudbridge.common.EdgeDTO;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountConfig;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.management.UserAttributes;
import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.AgencyRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u00a6@\u00a2\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u001e\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\fJ4\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c2\u0006\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\"H\u00a6@\u00a2\u0006\u0002\u0010#J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001c2\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@\u00a2\u0006\u0002\u0010\u0011J$\u0010&\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u001cH\u00a6@\u00a2\u0006\u0002\u0010(J\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020%0\u001c2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010*\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010+\u001a\u00020,2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u001c2\u0006\u0010\u000e\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\u001c2\u0006\u0010\u000b\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010/\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0011J$\u00100\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u001cH\u00a6@\u00a2\u0006\u0002\u0010(J\u001e\u00101\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\f\u00a8\u00063"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "", "addAttributesToUser", "", "userId", "", "attributes", "Lcom/facebook/business/cloudbridge/controlplane/account/management/UserAttributes;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/controlplane/account/management/UserAttributes;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attachRoleToUser", "", "roleName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkAccountPassword", "userName", "userPassword", "createRole", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createUser", "email", "createUserFromAuthBackup", "userAuth", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserAuth;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserAuth;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRole", "deleteUser", "detachRoleToUser", "getAllAccounts", "", "Lcom/facebook/business/cloudbridge/common/EdgeDTO;", "Lcom/facebook/business/cloudbridge/datamodel/user/User;", "filterText", "exclusiveCursor", "limit", "", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllRolesForUser", "Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "getAttributesForUser", "attributeFilterList", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDirectlyAppliedRolesForUser", "getRoleByName", "getUserById", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountConfig;", "getUserByUserName", "getUsersForRole", "invalidateCacheForUser", "removeAttributesFromUser", "updateAccountPassword", "newPassword", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public interface AccountManagementService {
    @Nullable
    public Object getAllAccounts(@NotNull String var1, @Nullable String var2, int var3, @NotNull Continuation<? super List<EdgeDTO<User>>> var4);

    @Nullable
    public Object checkAccountPassword(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Boolean> var3);

    @Nullable
    public Object updateAccountPassword(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Unit> var3);

    @Nullable
    public Object getUserByUserName(@NotNull String var1, @NotNull Continuation<? super List<AccountConfig>> var2);

    @Nullable
    public Object getUserById(@NotNull String var1, @NotNull Continuation<? super AccountConfig> var2);

    @Nullable
    public Object createRole(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object getRoleByName(@NotNull String var1, @NotNull Continuation<? super Role> var2);

    @Nullable
    public Object attachRoleToUser(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Unit> var3);

    @Nullable
    public Object getAllRolesForUser(@NotNull String var1, @NotNull Continuation<? super List<? extends Role>> var2);

    @Nullable
    public Object deleteRole(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object invalidateCacheForUser(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object getUsersForRole(@NotNull String var1, @NotNull Continuation<? super List<AccountConfig>> var2);

    @Nullable
    public Object getDirectlyAppliedRolesForUser(@NotNull String var1, @NotNull Continuation<? super List<? extends Role>> var2);

    @Nullable
    public Object detachRoleToUser(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Unit> var3);

    @Nullable
    public Object createUser(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object createUserFromAuthBackup(@NotNull UserAuth var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object getAttributesForUser(@NotNull String var1, @NotNull List<String> var2, @NotNull Continuation<? super UserAttributes> var3);

    @Nullable
    public Object addAttributesToUser(@NotNull String var1, @NotNull UserAttributes var2, @NotNull Continuation<? super Boolean> var3);

    @Nullable
    public Object removeAttributesFromUser(@NotNull String var1, @NotNull List<String> var2, @NotNull Continuation<? super Boolean> var3);

    @Nullable
    public Object deleteUser(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    @SourceDebugExtension(value={"SMAP\nAccountManagementService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountManagementService.kt\ncom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService$DefaultImpls\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n1368#2:87\n1454#2,5:88\n*S KotlinDebug\n*F\n+ 1 AccountManagementService.kt\ncom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService$DefaultImpls\n*L\n38#1:87\n38#1:88,5\n*E\n"})
    public static final class DefaultImpls {
        /*
         * Unable to fully structure code
         */
        @Nullable
        public static Object getAllRolesForUser(@NotNull AccountManagementService var0, @NotNull String var1_1, @NotNull Continuation<? super List<? extends Role>> $completion) {
            if (!($completion instanceof getAllRolesForUser.1)) ** GOTO lbl-1000
            var16_3 = $completion;
            if ((var16_3.label & -2147483648) != 0) {
                var16_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl($completion){
                    /* synthetic */ Object result;
                    int label;

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return DefaultImpls.getAllRolesForUser(null, null, (Continuation<? super List<? extends Role>>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.label = 1;
                    v0 = $this.getDirectlyAppliedRolesForUser((String)userId, (Continuation<? super List<? extends Role>>)$continuation);
                    if (v0 == var17_5) {
                        return var17_5;
                    }
                    ** GOTO lbl20
                }
                case 1: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl20:
                    // 2 sources

                    directRoles = (List)v0;
                    $this$flatMap$iv = directRoles;
                    $i$f$flatMap = false;
                    var7_9 = $this$flatMap$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$flatMapTo = false;
                    for (T element$iv$iv : $this$flatMapTo$iv$iv) {
                        it = (Role)element$iv$iv;
                        $i$a$-flatMap-AccountManagementService$getAllRolesForUser$childRoles$1 = false;
                        convertedRole = Role.Companion.convert(it);
                        list$iv$iv = convertedRole instanceof AdvertiserRole ? ((AdvertiserRole)convertedRole).getChildRoles() : (convertedRole instanceof AgencyRole ? ((AgencyRole)convertedRole).getChildRoles() : CollectionsKt.emptyList());
                        CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                    }
                    childRoles = (List)destination$iv$iv;
                    return CollectionsKt.distinct((Iterable)CollectionsKt.plus((Collection)directRoles, (Iterable)childRoles));
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

