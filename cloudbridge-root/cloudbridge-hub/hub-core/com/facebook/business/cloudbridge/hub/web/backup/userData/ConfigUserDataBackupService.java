/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns
 *  com.facebook.business.cloudbridge.controlplane.account.auth.UserAuthHelper
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantId
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.datamodel.user.UserCreationResult
 *  com.facebook.business.cloudbridge.datamodel.user.UserStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserData
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.backup.userData;

import com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns;
import com.facebook.business.cloudbridge.controlplane.account.auth.UserAuthHelper;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantId;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.datamodel.user.UserCreationResult;
import com.facebook.business.cloudbridge.datamodel.user.UserStatus;
import com.facebook.business.cloudbridge.hub.web.backup.userData.ConfigUserDataBackupService;
import com.facebook.business.cloudbridge.hub.web.backup.userData.UserDataBackupService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096@\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\bH\u0002J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tH\u0082@\u00a2\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096@\u00a2\u0006\u0002\u0010\u0018J,\u0010\u0019\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/userData/ConfigUserDataBackupService;", "Lcom/facebook/business/cloudbridge/hub/web/backup/userData/UserDataBackupService;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "userAuthAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/user/UserAuthAccessPatterns;", "(Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/config/access/user/UserAuthAccessPatterns;)V", "getUserDataForPartner", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserDataForTenant", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserDataForUsers", "users", "Lcom/facebook/business/cloudbridge/datamodel/user/User;", "putDataForUser", "", "userDatum", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putUserDataForPartner", "userData", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putUserDataForTenant", "tenantIdFromBackup", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nConfigUserDataBackupService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigUserDataBackupService.kt\ncom/facebook/business/cloudbridge/hub/web/backup/userData/ConfigUserDataBackupService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1863#2:114\n774#2:115\n865#2,2:116\n1864#2:118\n1863#2:119\n1557#2:120\n1628#2,3:121\n808#2,11:124\n774#2:135\n865#2,2:136\n1557#2:138\n1628#2,3:139\n1864#2:142\n774#2:143\n865#2,2:144\n1557#2:146\n1628#2,3:147\n1863#2,2:151\n1#3:150\n*S KotlinDebug\n*F\n+ 1 ConfigUserDataBackupService.kt\ncom/facebook/business/cloudbridge/hub/web/backup/userData/ConfigUserDataBackupService\n*L\n32#1:114\n34#1:115\n34#1:116,2\n32#1:118\n50#1:119\n53#1:120\n53#1:121,3\n54#1:124,11\n55#1:135\n55#1:136,2\n59#1:138\n59#1:139,3\n50#1:142\n71#1:143\n71#1:144,2\n72#1:146\n72#1:147,3\n110#1:151,2\n*E\n"})
public final class ConfigUserDataBackupService
implements UserDataBackupService {
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final UserAuthAccessPatterns userAuthAccessPatterns;

    @Inject
    public ConfigUserDataBackupService(@NotNull UserManager userManager, @NotNull UserAuthAccessPatterns userAuthAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)userAuthAccessPatterns, (String)"userAuthAccessPatterns");
        this.userManager = userManager;
        this.userAuthAccessPatterns = userAuthAccessPatterns;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getUserDataForPartner(@NotNull Continuation<? super List<UserData>> $completion) {
        if (!($completion instanceof getUserDataForPartner.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigUserDataBackupService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getUserDataForPartner((Continuation<? super List<UserData>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.userManager.getUsersForPartner((Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (ConfigUserDataBackupService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                users = (List)v0;
                return this.getUserDataForUsers(users);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getUserDataForTenant(@NotNull String var1_1, @NotNull Continuation<? super List<UserData>> $completion) {
        if (!($completion instanceof getUserDataForTenant.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigUserDataBackupService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getUserDataForTenant(null, (Continuation<? super List<UserData>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.userManager.getUsersForTenant((String)tenantId, (Continuation)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (ConfigUserDataBackupService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                users = (List)v0;
                return this.getUserDataForUsers(users);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object putUserDataForPartner(@NotNull List<UserData> var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof putUserDataForPartner.1)) ** GOTO lbl-1000
        var20_3 = $completion;
        if ((var20_3.label & -2147483648) != 0) {
            var20_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigUserDataBackupService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.putUserDataForPartner(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var21_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$forEach$iv = (Iterable)userData;
                $i$f$forEach = false;
                var5_8 = $this$forEach$iv.iterator();
lbl15:
                // 4 sources

                while (var5_8.hasNext()) {
                    element$iv = var5_8.next();
                    it = (UserData)element$iv;
                    $i$a$-forEach-ConfigUserDataBackupService$putUserDataForPartner$2 = false;
                    $this$filter$iv = it.getUser().getRoles();
                    $i$f$filter = false;
                    var11_15 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        role = (Role)element$iv$iv;
                        $i$a$-filter-ConfigUserDataBackupService$putUserDataForPartner$2$partnerRoles$1 = false;
                        if (!role.isAgencyRole()) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    partnerRoles = (List)destination$iv$iv;
                    if (partnerRoles.isEmpty()) continue;
                    userWithoutTenantRoles = User.copy$default((User)it.getUser(), null, null, null, (List)partnerRoles, (boolean)false, (int)23, null);
                    userDatum = UserData.copy$default((UserData)it, (User)userWithoutTenantRoles, null, null, null, (int)14, null);
                    $continuation.L$0 = this;
                    $continuation.L$1 = var5_8;
                    $continuation.label = 1;
                    v0 = this.putDataForUser(userDatum, (Continuation<? super Unit>)$continuation);
                    if (v0 != var21_5) continue;
                    return var21_5;
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-ConfigUserDataBackupService$putUserDataForPartner$2 = false;
                var5_8 = (Iterator<T>)$continuation.L$1;
                this = (ConfigUserDataBackupService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
                ** GOTO lbl15
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object putUserDataForTenant(@NotNull List<UserData> var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof putUserDataForTenant.1)) ** GOTO lbl-1000
        var24_5 = $completion;
        if ((var24_5.label & -2147483648) != 0) {
            var24_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigUserDataBackupService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.putUserDataForTenant(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var25_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$forEach$iv = (Iterable)userData;
                $i$f$forEach = false;
                var7_10 = $this$forEach$iv.iterator();
lbl15:
                // 3 sources

                while (var7_10.hasNext()) {
                    element$iv = var7_10.next();
                    it = (UserData)element$iv;
                    $i$a$-forEach-ConfigUserDataBackupService$putUserDataForTenant$2 = false;
                    $this$map$iv = it.getUser().getRoles();
                    $i$f$map = false;
                    var13_17 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        var18_25 = (Role)item$iv$iv;
                        var19_26 = destination$iv$iv;
                        $i$a$-map-ConfigUserDataBackupService$putUserDataForTenant$2$tenantRolesFromBackup$1 = false;
                        var19_26.add(Role.Companion.convert((Role)role));
                    }
                    $this$filterIsInstance$iv = (List)destination$iv$iv;
                    $i$f$filterIsInstance = false;
                    $this$mapTo$iv$iv = $this$filterIsInstance$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterIsInstanceTo = false;
                    for (T element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                        if (!(element$iv$iv instanceof AdvertiserRole)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$filter$iv = (List)destination$iv$iv;
                    $i$f$filter = false;
                    $this$filterIsInstanceTo$iv$iv = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        role = (AdvertiserRole)element$iv$iv;
                        $i$a$-filter-ConfigUserDataBackupService$putUserDataForTenant$2$tenantRolesFromBackup$2 = false;
                        if (!Intrinsics.areEqual((Object)role.getTenantId().getId(), (Object)tenantIdFromBackup)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    tenantRolesFromBackup = (List)destination$iv$iv;
                    $this$map$iv = tenantRolesFromBackup;
                    $i$f$map = false;
                    destination$iv$iv = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        $i$a$-filter-ConfigUserDataBackupService$putUserDataForTenant$2$tenantRolesFromBackup$2 = (AdvertiserRole)item$iv$iv;
                        var19_26 = destination$iv$iv;
                        $i$a$-map-ConfigUserDataBackupService$putUserDataForTenant$2$newTenantRoles$1 = false;
                        var19_26.add(AdvertiserRole.Companion.fromRoleAction(role.getAction(), new TenantId(tenantId)));
                    }
                    newTenantRoles = (List)destination$iv$iv;
                    userWithNewTenantRoles = User.copy$default((User)it.getUser(), null, null, null, (List)newTenantRoles, (boolean)false, (int)23, null);
                    userDatum = UserData.copy$default((UserData)it, (User)userWithNewTenantRoles, null, null, null, (int)14, null);
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantIdFromBackup;
                    $continuation.L$2 = tenantId;
                    $continuation.L$3 = var7_10;
                    $continuation.label = 1;
                    v0 = this.putDataForUser(userDatum, (Continuation<? super Unit>)$continuation);
                    if (v0 != var25_7) continue;
                    return var25_7;
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-ConfigUserDataBackupService$putUserDataForTenant$2 = false;
                var7_10 = (Iterator<T>)$continuation.L$3;
                tenantId = (String)$continuation.L$2;
                tenantIdFromBackup = (String)$continuation.L$1;
                this = (ConfigUserDataBackupService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
                ** GOTO lbl15
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final List<UserData> getUserDataForUsers(List<User> users) {
        void $this$mapTo$iv$iv;
        User it;
        Iterable $this$filterTo$iv$iv;
        Iterable $this$filter$iv = users;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            it = (User)element$iv$iv;
            boolean bl = false;
            if (!(it.getStatus() == UserStatus.ACTIVATED)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$map$iv = (List)destination$iv$iv;
        boolean $i$f$map = false;
        $this$filterTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            it = (User)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            UserAuth userAuth = this.userAuthAccessPatterns.getById(it.getId());
            collection.add(new UserData(it, userAuth, null, null));
        }
        return (List)destination$iv$iv;
    }

    /*
     * Unable to fully structure code
     */
    private final Object putDataForUser(UserData var1_1, Continuation<? super Unit> $completion) {
        block15: {
            block13: {
                block14: {
                    if (!($completion instanceof putDataForUser.1)) ** GOTO lbl-1000
                    var12_3 = $completion;
                    if ((var12_3.label & -2147483648) != 0) {
                        var12_3.label -= -2147483648;
                    } else lbl-1000:
                    // 2 sources

                    {
                        $continuation = new ContinuationImpl(this, $completion){
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            /* synthetic */ Object result;
                            final /* synthetic */ ConfigUserDataBackupService this$0;
                            int label;
                            {
                                this.this$0 = this$0;
                                super($completion);
                            }

                            @Nullable
                            public final Object invokeSuspend(@NotNull Object $result) {
                                this.result = $result;
                                this.label |= Integer.MIN_VALUE;
                                return ConfigUserDataBackupService.access$putDataForUser(this.this$0, null, (Continuation)this);
                            }
                        };
                    }
                    $result = $continuation.result;
                    var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch ($continuation.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            if (userDatum.getUserAuth() == null) break;
                            v0 = userDatum.getUserAuth();
                            Intrinsics.checkNotNull((Object)v0);
                            $continuation.L$0 = this;
                            $continuation.L$1 = userDatum;
                            $continuation.label = 1;
                            v1 = this.userManager.createUserFromAuthBackup(v0, (Continuation)$continuation);
                            if (v1 == var13_5) {
                                return var13_5;
                            }
                            ** GOTO lbl27
                        }
                        case 1: {
                            userDatum = (UserData)$continuation.L$1;
                            this = (ConfigUserDataBackupService)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v1 = $result;
lbl27:
                            // 2 sources

                            v2 = (UserCreationResult)v1;
                            ** GOTO lbl71
                        }
                    }
                    var5_6 = userDatum.getSecretData();
                    if (var5_6 == null || var5_6.length() == 0 || (var5_6 = (CharSequence)userDatum.getCredentialData()) == null || var5_6.length() == 0) break block13;
                    v3 = userAuth = UserAuthHelper.INSTANCE.convertKeycloakCredentialsToUserAuth(userDatum.getUser().getId(), userDatum.getUser().getEmail(), userDatum.getSecretData(), userDatum.getCredentialData());
                    if (v3 == null) break block14;
                    it = v3;
                    $i$a$-let-ConfigUserDataBackupService$putDataForUser$creationResult$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = userDatum;
                    $continuation.label = 2;
                    v4 = this.userManager.createUserFromAuthBackup(it, (Continuation)$continuation);
                    if (v4 == var13_5) {
                        return var13_5;
                    }
                    ** GOTO lbl48
                    {
                        case 2: {
                            $i$a$-let-ConfigUserDataBackupService$putDataForUser$creationResult$1 = false;
                            userDatum = (UserData)$continuation.L$1;
                            this = (ConfigUserDataBackupService)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v4 = $result;
lbl48:
                            // 2 sources

                            v5 = (UserCreationResult)v4;
                            break block15;
                        }
                    }
                }
                v5 = null;
                break block15;
            }
            v5 = v2 = null;
        }
        if (v5 != null) ** GOTO lbl71
        $continuation.L$0 = this;
        $continuation.L$1 = userDatum;
        $continuation.label = 3;
        v6 = this.userManager.createUser(userDatum.getUser().getEmail(), (Continuation)$continuation);
        if (v6 == var13_5) {
            return var13_5;
        }
        ** GOTO lbl70
        {
            case 3: {
                userDatum = (UserData)$continuation.L$1;
                this = (ConfigUserDataBackupService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl70:
                // 2 sources

                v2 = (UserCreationResult)v6;
lbl71:
                // 3 sources

                creationResult = v2;
                userId = creationResult.getUserId();
                $this$forEach$iv = userDatum.getUser().getRoles();
                $i$f$forEach = false;
                var7_7 = $this$forEach$iv.iterator();
lbl76:
                // 3 sources

                while (var7_7.hasNext()) {
                    element$iv = var7_7.next();
                    role = (Role)element$iv;
                    $i$a$-forEach-ConfigUserDataBackupService$putDataForUser$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = userId;
                    $continuation.L$2 = var7_7;
                    $continuation.label = 4;
                    v7 = this.userManager.changeRoleForUser(userId, null, role.getName(), (Continuation)$continuation);
                    if (v7 != var13_5) continue;
                    return var13_5;
                }
                break;
            }
            case 4: {
                $i$f$forEach = false;
                $i$a$-forEach-ConfigUserDataBackupService$putDataForUser$2 = false;
                var7_7 = (Iterator<T>)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (ConfigUserDataBackupService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
                ** GOTO lbl76
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$putDataForUser(ConfigUserDataBackupService $this, UserData userDatum, Continuation $completion) {
        return $this.putDataForUser(userDatum, (Continuation<? super Unit>)$completion);
    }
}

