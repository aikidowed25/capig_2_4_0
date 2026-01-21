/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.datamodel.role.RoleKt
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantEntityUtilKt
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantId
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.AwaitKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.tenant;

import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoAccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleCreater;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodel.role.RoleKt;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantEntityUtilKt;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantId;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ6\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0016J&\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u0018\u0010\u001d\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u001bJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0 H\u0086@\u00a2\u0006\u0002\u0010!J\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0 H\u0086@\u00a2\u0006\u0002\u0010!J\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0 H\u0086@\u00a2\u0006\u0002\u0010!J\u0016\u0010%\u001a\u00020$2\u0006\u0010\r\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010&\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010'\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u001bJF\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0 2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010.J8\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0/2\u0006\u0010+\u001a\u00020*2\b\u00100\u001a\u0004\u0018\u00010\u00102\b\u00101\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u00102J\u0018\u00103\u001a\u00020*2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0010H\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00100 2\f\u00105\u001a\b\u0012\u0004\u0012\u0002060 J&\u00107\u001a\b\u0012\u0004\u0012\u00020\f0 2\u0006\u00108\u001a\u00020\u00102\b\b\u0002\u00109\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010:J\u0016\u0010;\u001a\u00020\u00192\u0006\u0010<\u001a\u00020$H\u0086@\u00a2\u0006\u0002\u0010=J>\u0010>\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\u0010?\u001a\u0004\u0018\u00010*2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0086@\u00a2\u0006\u0002\u0010@R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006A"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "", "accountManager", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "(Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;)V", "createTenant", "Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "tenantId", "Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantId;", "tenantName", "", "canPartnerManage", "", "tenantStatus", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantStatus;", "isSGWTermsAccepted", "(Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantId;Ljava/lang/String;ZLcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantStatus;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteEmptyTenant", "", "name", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTenant", "findTenantsByPixelId", "filter", "getAllPartnerAllowedTenant", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllTenant", "getRawAllTenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "getRawTenant", "getTenant", "getTenantByName", "getTenantByPage", "offset", "", "limit", "order", "sort", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "lastEvaluatedKey", "datasetOrNameFilter", "(ILjava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantCount", "getTenantIdsForUserRoles", "roles", "Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "getTenantsForUser", "userId", "filterWhereUserIsAdmin", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRawTenant", "tenant", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTenant", "status", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTenantManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TenantManager.kt\ncom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1557#2:241\n1628#2,3:242\n774#2:245\n865#2,2:246\n1557#2:248\n1628#2,3:249\n1557#2:252\n1628#2,3:253\n1863#2,2:257\n1557#2:259\n1628#2,3:260\n1#3:256\n*S KotlinDebug\n*F\n+ 1 TenantManager.kt\ncom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager\n*L\n36#1:241\n36#1:242,3\n40#1:245\n40#1:246,2\n46#1:248\n46#1:249,3\n52#1:252\n52#1:253,3\n216#1:257,2\n224#1:259\n224#1:260,3\n*E\n"})
public class TenantManager {
    @NotNull
    private final AccountManagementService accountManager;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;

    @Inject
    public TenantManager(@NotNull AccountManagementService accountManager, @NotNull TenantDbDao tenantDbDao, @NotNull UserManager userManager, @NotNull DataSourceDbDao dataSourceDbDao) {
        Intrinsics.checkNotNullParameter((Object)accountManager, (String)"accountManager");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        this.accountManager = accountManager;
        this.tenantDbDao = tenantDbDao;
        this.userManager = userManager;
        this.dataSourceDbDao = dataSourceDbDao;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getTenantsForUser(@NotNull String var1_1, boolean var2_2, @NotNull Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>> $completion) {
        if (!($completion instanceof getTenantsForUser.1)) ** GOTO lbl-1000
        var17_4 = $completion;
        if ((var17_4.label & -2147483648) != 0) {
            var17_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ TenantManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenantsForUser(null, false, (Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var18_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.Z$0 = filterWhereUserIsAdmin;
                $continuation.label = 1;
                v0 = this.accountManager.getAllRolesForUser((String)userId, (Continuation<? super List<? extends Role>>)$continuation);
                if (v0 == var18_6) {
                    return var18_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                filterWhereUserIsAdmin = $continuation.Z$0;
                this = (TenantManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                $this$map$iv = (Iterable)v0;
                $i$f$map = false;
                var7_10 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var12_18 = (Role)item$iv$iv;
                    var15_21 = destination$iv$iv;
                    $i$a$-map-TenantManager$getTenantsForUser$userRoles$1 = false;
                    var15_21.add(Role.Companion.convert((Role)r));
                }
                userRoles = (List)destination$iv$iv;
                if (!filterWhereUserIsAdmin) ** GOTO lbl57
                $this$filter$iv = userRoles;
                $i$f$filter = false;
                $this$mapTo$iv$iv = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (Role)element$iv$iv;
                    $i$a$-filter-TenantManager$getTenantsForUser$2 = false;
                    if (!it.isAdvertiserRole()) ** GOTO lbl-1000
                    Intrinsics.checkNotNull((Object)it, (String)"null cannot be cast to non-null type com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole");
                    if (((AdvertiserRole)it).getAction() == RoleAction.ADMIN) {
                        v1 = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v1 = false;
                    }
                    if (!v1) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                userRoles = (List)destination$iv$iv;
lbl57:
                // 2 sources

                tenantIds = this.getTenantIdsForUserRoles(userRoles);
                $continuation.L$0 = null;
                $continuation.label = 2;
                v2 = this.tenantDbDao.getByIds((Collection)CollectionsKt.toSet((Iterable)tenantIds), (Continuation)$continuation);
                if (v2 == var18_6) {
                    return var18_6;
                }
                ** GOTO lbl67
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl67:
                // 2 sources

                $this$map$iv = (Iterable)v2;
                $i$f$map = false;
                destination$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    $i$a$-filter-TenantManager$getTenantsForUser$2 = (Tenant)item$iv$iv;
                    var15_21 = destination$iv$iv;
                    $i$a$-map-TenantManager$getTenantsForUser$3 = false;
                    var15_21.add(TenantEntityUtilKt.toTenant((Tenant)it));
                }
                return (List)destination$iv$iv;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getTenantsForUser$default(TenantManager tenantManager, String string, boolean bl, Continuation continuation, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTenantsForUser");
        }
        if ((n & 2) != 0) {
            bl = false;
        }
        return tenantManager.getTenantsForUser(string, bl, (Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>>)continuation);
    }

    @NotNull
    public final List<String> getTenantIdsForUserRoles(@NotNull List<? extends Role> roles) {
        Intrinsics.checkNotNullParameter(roles, (String)"roles");
        return RoleKt.getTenantIdsForUserRoles(roles);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getAllTenant(@NotNull Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>> $completion) {
        if (!($completion instanceof getAllTenant.1)) ** GOTO lbl-1000
        var13_2 = $completion;
        if ((var13_2.label & -2147483648) != 0) {
            var13_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAllTenant((Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAll((Continuation)$continuation);
                if (v0 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                $this$map$iv = (Iterable)v0;
                $i$f$map = false;
                var4_7 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var9_12 = (Tenant)item$iv$iv;
                    var11_14 = destination$iv$iv;
                    $i$a$-map-TenantManager$getAllTenant$2 = false;
                    var11_14.add(TenantEntityUtilKt.toTenant((Tenant)it));
                }
                return (List)destination$iv$iv;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object getRawAllTenant(@NotNull Continuation<? super List<? extends Tenant>> $completion) {
        return this.tenantDbDao.getAll($completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getTenantCount(@Nullable String var1_1, @NotNull Continuation<? super Integer> $completion) {
        if (!($completion instanceof getTenantCount.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenantCount(null, (Continuation<? super Integer>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.tenantDbDao.getTotalCount((String)filter, (Continuation)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return Boxing.boxInt((int)((int)((Number)v0).longValue()));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object findTenantsByPixelId(String var1_1, Continuation<? super com.facebook.business.cloudbridge.datamodel.tenant.Tenant> $completion) {
        block9: {
            if (!($completion instanceof findTenantsByPixelId.1)) ** GOTO lbl-1000
            var7_3 = $completion;
            if ((var7_3.label & -2147483648) != 0) {
                var7_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ TenantManager this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return TenantManager.access$findTenantsByPixelId(this.this$0, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.label = 1;
                    v0 = this.dataSourceDbDao.getTenantId((String)filter, (Continuation)$continuation);
                    if (v0 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl22
                }
                case 1: {
                    this = (TenantManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl22:
                    // 2 sources

                    v1 = tenantId = (String)v0;
                    if (v1 == null) break;
                    it = v1;
                    $i$a$-let-TenantManager$findTenantsByPixelId$2 = false;
                    $continuation.L$0 = null;
                    $continuation.label = 2;
                    v2 = this.getTenant(it, (Continuation<? super com.facebook.business.cloudbridge.datamodel.tenant.Tenant>)$continuation);
                    if (v2 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl36
                }
                case 2: {
                    $i$a$-let-TenantManager$findTenantsByPixelId$2 = false;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl36:
                    // 2 sources

                    v3 = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)v2;
                    break block9;
                }
            }
            v3 = null;
        }
        return v3;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getTenantByPage(int var1_1, int var2_2, @NotNull String var3_3, @NotNull String var4_4, @Nullable String var5_5, boolean var6_6, @NotNull Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>> $completion) {
        if (!($completion instanceof getTenantByPage.1)) ** GOTO lbl-1000
        var10_8 = $completion;
        if ((var10_8.label & -2147483648) != 0) {
            var10_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int I$0;
                int I$1;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ TenantManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenantByPage(0, 0, null, null, null, false, (Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var8_11 = filter;
                if (var8_11 == null || var8_11.length() == 0) ** GOTO lbl38
                $continuation.L$0 = this;
                $continuation.L$1 = order;
                $continuation.L$2 = sort;
                $continuation.L$3 = filter;
                $continuation.I$0 = offset;
                $continuation.I$1 = limit;
                $continuation.Z$0 = canPartnerManage;
                $continuation.label = 1;
                v0 = this.findTenantsByPixelId(filter, (Continuation<? super com.facebook.business.cloudbridge.datamodel.tenant.Tenant>)$continuation);
                if (v0 == var11_10) {
                    return var11_10;
                }
                ** GOTO lbl36
            }
            case 1: {
                canPartnerManage = $continuation.Z$0;
                limit = $continuation.I$1;
                offset = $continuation.I$0;
                filter = (String)$continuation.L$3;
                sort = (String)$continuation.L$2;
                order = (String)$continuation.L$1;
                this = (TenantManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl36:
                // 2 sources

                if ((tenantResult = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)v0) != null) {
                    return CollectionsKt.listOf((Object)tenantResult);
                }
lbl38:
                // 3 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.tenantDbDao.getAfterCursor(offset, limit, order, sort, filter, canPartnerManage != false, (Continuation)$continuation);
                if (v1 == var11_10) {
                    return var11_10;
                }
                ** GOTO lbl50
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl50:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getTenantByPage(int var1_1, @Nullable String var2_2, @Nullable String var3_3, boolean var4_4, @NotNull Continuation<? super EntityPage<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>> $completion) {
        if (!($completion instanceof getTenantByPage.2)) ** GOTO lbl-1000
        var8_6 = $completion;
        if ((var8_6.label & -2147483648) != 0) {
            var8_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                int I$0;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ TenantManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenantByPage(0, null, null, false, (Continuation<? super EntityPage<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var6_9 = datasetOrNameFilter;
                if (var6_9 == null || var6_9.length() == 0) ** GOTO lbl34
                $continuation.L$0 = this;
                $continuation.L$1 = lastEvaluatedKey;
                $continuation.L$2 = datasetOrNameFilter;
                $continuation.I$0 = limit;
                $continuation.Z$0 = canPartnerManage;
                $continuation.label = 1;
                v0 = this.findTenantsByPixelId(datasetOrNameFilter, (Continuation<? super com.facebook.business.cloudbridge.datamodel.tenant.Tenant>)$continuation);
                if (v0 == var9_8) {
                    return var9_8;
                }
                ** GOTO lbl32
            }
            case 1: {
                canPartnerManage = $continuation.Z$0;
                limit = $continuation.I$0;
                datasetOrNameFilter = (String)$continuation.L$2;
                lastEvaluatedKey = (String)$continuation.L$1;
                this = (TenantManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                if ((tenantResult = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)v0) != null) {
                    return new EntityPage(CollectionsKt.listOf((Object)tenantResult), null);
                }
lbl34:
                // 3 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.tenantDbDao.getAfterCursor(limit, lastEvaluatedKey, datasetOrNameFilter, canPartnerManage != false, (Continuation)$continuation);
                if (v1 == var9_8) {
                    return var9_8;
                }
                ** GOTO lbl45
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl45:
                // 2 sources

                tenantPaginated = (EntityPage)v1;
                return tenantPaginated;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getTenant(@NotNull String var1_1, @NotNull Continuation<? super com.facebook.business.cloudbridge.datamodel.tenant.Tenant> $completion) {
        if (!($completion instanceof getTenant.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenant(null, (Continuation<? super com.facebook.business.cloudbridge.datamodel.tenant.Tenant>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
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

                if ((v1 = (Tenant)v0) == null || (v1 = TenantEntityUtilKt.toTenant((Tenant)v1)) == null) {
                    throw new NoSuchElementException("Cannot find tenant based on tenantId");
                }
                tenant = v1;
                return tenant;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getTenantByName(@NotNull String var1_1, @NotNull Continuation<? super com.facebook.business.cloudbridge.datamodel.tenant.Tenant> $completion) {
        if (!($completion instanceof getTenantByName.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenantByName(null, (Continuation<? super com.facebook.business.cloudbridge.datamodel.tenant.Tenant>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.tenantDbDao.getTenantsByName((String)tenantName, (Continuation)$continuation);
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

                if ((tenantList = (List)v0).isEmpty()) {
                    throw new NoSuchElementException("Cannot find tenant based on tenantName");
                }
                return TenantEntityUtilKt.toTenant((Tenant)((Tenant)CollectionsKt.first((List)tenantList)));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getRawTenant(@NotNull String var1_1, @NotNull Continuation<? super Tenant> $completion) {
        if (!($completion instanceof getRawTenant.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ TenantManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getRawTenant(null, (Continuation<? super Tenant>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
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

                v1 = tenant = (Tenant)v0;
                if (v1 == null) {
                    throw new NoSuchElementException("Cannot find tenant based on tenantId");
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object getAllPartnerAllowedTenant(@NotNull Continuation<? super List<com.facebook.business.cloudbridge.datamodel.tenant.Tenant>> $completion) {
        return this.tenantDbDao.getAllPartnerAllowedTenants($completion);
    }

    @Nullable
    public final Object createTenant(@NotNull String tenantName, boolean canPartnerManage, boolean isSGWTermsAccepted, @NotNull Continuation<? super com.facebook.business.cloudbridge.datamodel.tenant.Tenant> $completion) {
        TenantId tenantId = new TenantId();
        TenantStatus tenantStatus = canPartnerManage ? TenantStatus.ACTIVE : TenantStatus.PENDING_CONFIGURATION;
        return this.createTenant(tenantId, tenantName, canPartnerManage, tenantStatus, isSGWTermsAccepted, $completion);
    }

    /*
     * Unable to fully structure code
     */
    private final Object createTenant(TenantId var1_1, String var2_2, boolean var3_3, TenantStatus var4_4, boolean var5_5, Continuation<? super com.facebook.business.cloudbridge.datamodel.tenant.Tenant> $completion) {
        if (!($completion instanceof createTenant.2)) ** GOTO lbl-1000
        var10_7 = $completion;
        if ((var10_7.label & -2147483648) != 0) {
            var10_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                boolean Z$0;
                boolean Z$1;
                /* synthetic */ Object result;
                final /* synthetic */ TenantManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantManager.access$createTenant(this.this$0, null, null, false, null, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = tenantName;
                $continuation.L$3 = tenantStatus;
                $continuation.Z$0 = canPartnerManage;
                $continuation.Z$1 = isSGWTermsAccepted;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getTenantsByName(tenantName, (Continuation)$continuation);
                if (v0 == var11_9) {
                    return var11_9;
                }
                ** GOTO lbl32
            }
            case 1: {
                isSGWTermsAccepted = $continuation.Z$1;
                canPartnerManage = $continuation.Z$0;
                tenantStatus = (TenantStatus)$continuation.L$3;
                tenantName = (String)$continuation.L$2;
                tenantId = (TenantId)$continuation.L$1;
                this = (TenantManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                if (((Collection)v0).isEmpty() == false) {
                    throw new IllegalAccessException("This tenant name already exists! Please choose another name! ");
                }
                roleCreater = new RoleCreater(this.accountManager);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = tenantName;
                $continuation.L$3 = tenantStatus;
                $continuation.Z$0 = canPartnerManage;
                $continuation.Z$1 = isSGWTermsAccepted;
                $continuation.label = 2;
                v1 = roleCreater.getOrCreateAdvertiserRoles(tenantId, (Continuation<? super Map<RoleAction, AdvertiserRole>>)$continuation);
                if (v1 == var11_9) {
                    return var11_9;
                }
                ** GOTO lbl55
            }
            case 2: {
                isSGWTermsAccepted = $continuation.Z$1;
                canPartnerManage = $continuation.Z$0;
                tenantStatus = (TenantStatus)$continuation.L$3;
                tenantName = (String)$continuation.L$2;
                tenantId = (TenantId)$continuation.L$1;
                this = (TenantManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl55:
                // 2 sources

                tenant = new Tenant(tenantId.getId(), var2_2, tenantStatus.status, canPartnerManage != false, isSGWTermsAccepted != false);
                $continuation.L$0 = tenant;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v2 = this.tenantDbDao.saveOrUpdate((Object)tenant, (Continuation)$continuation);
                if (v2 == var11_9) {
                    return var11_9;
                }
                ** GOTO lbl69
            }
            case 3: {
                tenant = (Tenant)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl69:
                // 2 sources

                return TenantEntityUtilKt.toTenant((Tenant)tenant);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateTenant(@NotNull String var1_1, @Nullable String var2_2, @Nullable Integer var3_3, @Nullable Boolean var4_4, @Nullable Boolean var5_5, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateTenant.1)) ** GOTO lbl-1000
        var9_7 = $completion;
        if ((var9_7.label & -2147483648) != 0) {
            var9_7.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ TenantManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateTenant(null, null, null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = name;
                $continuation.L$2 = status;
                $continuation.L$3 = canPartnerManage;
                $continuation.L$4 = isSGWTermsAccepted;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
                if (v0 == var10_9) {
                    return var10_9;
                }
                ** GOTO lbl30
            }
            case 1: {
                isSGWTermsAccepted = (Boolean)$continuation.L$4;
                canPartnerManage = (Boolean)$continuation.L$3;
                status = (Integer)$continuation.L$2;
                name = (String)$continuation.L$1;
                this = (TenantManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                Intrinsics.checkNotNull((Object)v0);
                tenant = (Tenant)v0;
                if (name == null || Intrinsics.areEqual((Object)tenant.getName(), (Object)name)) ** GOTO lbl56
                $continuation.L$0 = this;
                $continuation.L$1 = name;
                $continuation.L$2 = status;
                $continuation.L$3 = canPartnerManage;
                $continuation.L$4 = isSGWTermsAccepted;
                $continuation.L$5 = tenant;
                $continuation.label = 2;
                v1 = this.tenantDbDao.getTenantsByName(name, (Continuation)$continuation);
                if (v1 == var10_9) {
                    return var10_9;
                }
                ** GOTO lbl53
            }
            case 2: {
                tenant = (Tenant)$continuation.L$5;
                isSGWTermsAccepted = (Boolean)$continuation.L$4;
                canPartnerManage = (Boolean)$continuation.L$3;
                status = (Integer)$continuation.L$2;
                name = (String)$continuation.L$1;
                this = (TenantManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl53:
                // 2 sources

                if (((Collection)v1).isEmpty() == false) {
                    throw new IllegalAccessException("This tenant name already exists! Please choose another name! ");
                }
                tenant.setName(name);
lbl56:
                // 2 sources

                if (status != null) {
                    tenant.setStatus(status.intValue());
                }
                if (canPartnerManage != null) {
                    tenant.setCanPartnerManage(canPartnerManage.booleanValue());
                }
                if (isSGWTermsAccepted != null) {
                    tenant.setIsSGWTermsAccepted(isSGWTermsAccepted.booleanValue());
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 3;
                v2 = this.tenantDbDao.update((Object)tenant, (Continuation)$continuation);
                if (v2 == var10_9) {
                    return var10_9;
                }
                ** GOTO lbl76
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl76:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object updateRawTenant(@NotNull Tenant tenant, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.tenantDbDao.saveOrUpdate((Object)tenant, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object deleteTenant(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof deleteTenant.1)) ** GOTO lbl-1000
        var18_3 = $completion;
        if ((var18_3.label & -2147483648) != 0) {
            var18_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ TenantManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteTenant(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var19_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.userManager.getUsersForTenant(tenantId, (Continuation<? super List<User>>)$continuation);
                if (v0 == var19_5) {
                    return var19_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (TenantManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                tenantUsers = (List)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = tenantUsers;
                $continuation.label = 2;
                v1 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
                if (v1 == var19_5) {
                    return var19_5;
                }
                ** GOTO lbl39
            }
            case 2: {
                tenantUsers = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                Intrinsics.checkNotNull((Object)v1);
                tenant = (Tenant)v1;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = tenantUsers;
                $continuation.label = 3;
                v2 = this.tenantDbDao.delete((Object)tenant, (Continuation)$continuation);
                if (v2 == var19_5) {
                    return var19_5;
                }
                ** GOTO lbl55
            }
            case 3: {
                tenantUsers = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl55:
                // 2 sources

                var6_8 = new String[]{AdvertiserRole.Companion.buildAdvertiserRoleName(RoleAction.ADMIN, new TenantId(tenantId)), AdvertiserRole.Companion.buildAdvertiserRoleName(RoleAction.MANAGE, new TenantId(tenantId)), AdvertiserRole.Companion.buildAdvertiserRoleName(RoleAction.VIEW, new TenantId(tenantId))};
                roles = CollectionsKt.listOf((Object[])var6_8);
                $this$forEach$iv = roles;
                $i$f$forEach = false;
                var8_12 = $this$forEach$iv.iterator();
lbl60:
                // 3 sources

                while (var8_12.hasNext()) {
                    element$iv /* !! */  = var8_12.next();
                    role = (String)element$iv /* !! */ ;
                    $i$a$-forEach-TenantManager$deleteTenant$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = tenantUsers;
                    $continuation.L$3 = var8_12;
                    $continuation.label = 4;
                    v3 = this.accountManager.deleteRole(role, (Continuation<? super Unit>)$continuation);
                    if (v3 != var19_5) continue;
                    return var19_5;
                }
                break;
            }
            case 4: {
                $i$f$forEach = false;
                $i$a$-forEach-TenantManager$deleteTenant$2 = false;
                var8_12 = (Iterator<T>)$continuation.L$3;
                tenantUsers = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
                ** GOTO lbl60
            }
        }
        if (this.accountManager instanceof CognitoAccountManagementService) {
            $continuation.L$0 = this;
            $continuation.L$1 = tenantUsers;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.label = 5;
            v4 = ((CognitoAccountManagementService)this.accountManager).deleteTenantGroup(new TenantId(tenantId), (Continuation<? super Unit>)$continuation);
            if (v4 == var19_5) {
                return var19_5;
            }
        }
        ** GOTO lbl98
        {
            case 5: {
                tenantUsers = (List)$continuation.L$1;
                this = (TenantManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl98:
                // 2 sources

                $this$map$iv = tenantUsers;
                $i$f$map = false;
                element$iv /* !! */  = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var14_19 = (User)item$iv$iv;
                    var16_21 = destination$iv$iv;
                    $i$a$-map-TenantManager$deleteTenant$jobs$1 = false;
                    var16_21.add(BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getDefault())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (User)u, null){
                        int label;
                        final /* synthetic */ TenantManager this$0;
                        final /* synthetic */ User $u;
                        {
                            this.this$0 = $receiver;
                            this.$u = $u;
                            super(2, $completion);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object var1_1) {
                            var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    this.label = 1;
                                    v0 = TenantManager.access$getUserManager$p(this.this$0).getUserDirectRoles(this.$u.getId(), (Continuation<? super List<? extends Role>>)((Continuation)this));
                                    if (v0 == var3_2) {
                                        return var3_2;
                                    }
                                    ** GOTO lbl13
                                }
                                case 1: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = $result;
lbl13:
                                    // 2 sources

                                    if (needDelete = ((List)v0).isEmpty()) {
                                        this.label = 2;
                                        v1 = TenantManager.access$getUserManager$p(this.this$0).deleteUser(this.$u.getId(), (Continuation<? super Unit>)((Continuation)this));
                                        if (v1 == var3_2) {
                                            return var3_2;
                                        }
                                    }
                                    ** GOTO lbl22
                                }
                                case 2: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v1 = $result;
lbl22:
                                    // 2 sources

                                    return Unit.INSTANCE;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (int)3, null));
                }
                jobs = (List)destination$iv$iv;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 6;
                v5 = AwaitKt.joinAll((Collection)jobs, (Continuation)$continuation);
                if (v5 == var19_5) {
                    return var19_5;
                }
                ** GOTO lbl124
            }
            case 6: {
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl124:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object deleteEmptyTenant(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof deleteEmptyTenant.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ TenantManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteEmptyTenant(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getTenantsByName((String)name, (Continuation)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (TenantManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                tenantList = (List)v0;
                v1 = (Tenant)CollectionsKt.firstOrNull((List)tenantList);
                if (v1 == null) break;
                it = v1;
                $i$a$-let-TenantManager$deleteEmptyTenant$2 = false;
                var6_10 = it.getId();
                Intrinsics.checkNotNullExpressionValue((Object)var6_10, (String)"getId(...)");
                $continuation.L$0 = null;
                $continuation.label = 2;
                v2 = this.deleteTenant(var6_10, (Continuation<? super Unit>)$continuation);
                if (v2 == var9_5) {
                    return var9_5;
                }
                break;
            }
            case 2: {
                $i$a$-let-TenantManager$deleteEmptyTenant$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
                break;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$findTenantsByPixelId(TenantManager $this, String filter, Continuation $completion) {
        return $this.findTenantsByPixelId(filter, (Continuation<? super com.facebook.business.cloudbridge.datamodel.tenant.Tenant>)$completion);
    }

    public static final /* synthetic */ Object access$createTenant(TenantManager $this, TenantId tenantId, String tenantName, boolean canPartnerManage, TenantStatus tenantStatus, boolean isSGWTermsAccepted, Continuation $completion) {
        return $this.createTenant(tenantId, tenantName, canPartnerManage, tenantStatus, isSGWTermsAccepted, (Continuation<? super com.facebook.business.cloudbridge.datamodel.tenant.Tenant>)$completion);
    }

    public static final /* synthetic */ UserManager access$getUserManager$p(TenantManager $this) {
        return $this.userManager;
    }
}

