/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EdgeDTO
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns
 *  com.facebook.business.cloudbridge.dao.user.UserDbDao
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.datamodel.user.UserStatus
 *  com.facebook.business.cloudbridge.datamodels.user.User
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.AwaitKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.auth;

import com.facebook.business.cloudbridge.common.EdgeDTO;
import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns;
import com.facebook.business.cloudbridge.controlplane.account.auth.ConfigAccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.auth.UserAuthHelper;
import com.facebook.business.cloudbridge.controlplane.account.error.ElementNotFoundException;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountConfig;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.management.UserAttributes;
import com.facebook.business.cloudbridge.dao.user.UserDbDao;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.datamodel.user.UserStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 =2\u00020\u0001:\u0001=B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nH\u0097@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH\u0082@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u001e\u0010 \u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0011J4\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\"2\u0006\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010\n2\u0006\u0010'\u001a\u00020(H\u0096@\u00a2\u0006\u0002\u0010)J,\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\"2\b\u0010&\u001a\u0004\u0018\u00010\n2\u0006\u0010'\u001a\u00020(H\u0082@\u00a2\u0006\u0002\u0010+J$\u0010,\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\"H\u0096@\u00a2\u0006\u0002\u0010.J\u001c\u0010/\u001a\b\u0012\u0004\u0012\u0002000\"2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u0016\u00101\u001a\u0002002\u0006\u0010\u0010\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u0016\u00102\u001a\u0002032\u0006\u0010\t\u001a\u00020\nH\u0082@\u00a2\u0006\u0002\u0010\u0016J\u0016\u00104\u001a\u0002052\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u001c\u00106\u001a\b\u0012\u0004\u0012\u0002050\"2\u0006\u0010\u0013\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u001c\u00107\u001a\b\u0012\u0004\u0012\u0002050\"2\u0006\u0010\u0010\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u0016\u00108\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0097@\u00a2\u0006\u0002\u0010\u0016J$\u00109\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\"H\u0096@\u00a2\u0006\u0002\u0010.J\u001e\u0010:\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010;\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0011J\f\u0010<\u001a\u000205*\u00020\u001bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006>"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/auth/ConfigAccountManagementService;", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "userAuthAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/user/UserAuthAccessPatterns;", "userDbDao", "Lcom/facebook/business/cloudbridge/dao/user/UserDbDao;", "(Lcom/facebook/business/cloudbridge/config/access/user/UserAuthAccessPatterns;Lcom/facebook/business/cloudbridge/dao/user/UserDbDao;)V", "addAttributesToUser", "", "userId", "", "attributes", "Lcom/facebook/business/cloudbridge/controlplane/account/management/UserAttributes;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/controlplane/account/management/UserAttributes;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attachRoleToUser", "", "roleName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkAccountPassword", "userName", "userPassword", "createRole", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createUser", "email", "createUserFromAuthBackup", "userAuth", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserAuth;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserAuth;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createUserHelper", "deleteRole", "deleteUser", "detachRoleToUser", "getAllAccounts", "", "Lcom/facebook/business/cloudbridge/common/EdgeDTO;", "Lcom/facebook/business/cloudbridge/datamodel/user/User;", "filterText", "exclusiveCursor", "limit", "", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllAccountsHelper", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAttributesForUser", "attributeFilterList", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDirectlyAppliedRolesForUser", "Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "getRoleByName", "getUser", "Lcom/facebook/business/cloudbridge/datamodels/user/User;", "getUserById", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountConfig;", "getUserByUserName", "getUsersForRole", "invalidateCacheForUser", "removeAttributesFromUser", "updateAccountPassword", "newPassword", "toAccountConfig", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@SourceDebugExtension(value={"SMAP\nConfigAccountManagementService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigAccountManagementService.kt\ncom/facebook/business/cloudbridge/controlplane/account/auth/ConfigAccountManagementService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,220:1\n774#2:221\n865#2,2:222\n1863#2,2:224\n774#2:226\n865#2,2:227\n1557#2:229\n1628#2,3:230\n1557#2:233\n1628#2,3:234\n774#2:237\n865#2,2:238\n1#3:240\n487#4,7:241\n*S KotlinDebug\n*F\n+ 1 ConfigAccountManagementService.kt\ncom/facebook/business/cloudbridge/controlplane/account/auth/ConfigAccountManagementService\n*L\n46#1:221\n46#1:222,2\n133#1:224,2\n142#1:226\n142#1:227,2\n143#1:229\n143#1:230,3\n148#1:233\n148#1:234,3\n153#1:237\n153#1:238,2\n202#1:241,7\n*E\n"})
public final class ConfigAccountManagementService
implements AccountManagementService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final UserAuthAccessPatterns userAuthAccessPatterns;
    @NotNull
    private final UserDbDao userDbDao;
    public static final int USERS_SEARCH_CHUNK_SIZE = 100;

    @Inject
    public ConfigAccountManagementService(@NotNull UserAuthAccessPatterns userAuthAccessPatterns, @NotNull UserDbDao userDbDao) {
        Intrinsics.checkNotNullParameter((Object)userAuthAccessPatterns, (String)"userAuthAccessPatterns");
        Intrinsics.checkNotNullParameter((Object)userDbDao, (String)"userDbDao");
        this.userAuthAccessPatterns = userAuthAccessPatterns;
        this.userDbDao = userDbDao;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getAllAccounts(@NotNull String var1_1, @Nullable String var2_2, int var3_3, @NotNull Continuation<? super List<EdgeDTO<User>>> $completion) {
        if (!($completion instanceof getAllAccounts.1)) ** GOTO lbl-1000
        var19_5 = $completion;
        if ((var19_5.label & -2147483648) != 0) {
            var19_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAllAccounts(null, null, 0, (Continuation<? super List<EdgeDTO<User>>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var20_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!(((CharSequence)filterText).length() == 0)) break;
                $continuation.label = 1;
                v0 = this.getAllAccountsHelper((String)exclusiveCursor, limit, (Continuation<? super List<EdgeDTO<User>>>)$continuation);
                if (v0 == var20_7) {
                    return var20_7;
                }
                ** GOTO lbl21
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl21:
                // 2 sources

                return v0;
            }
        }
        cursor = exclusiveCursor;
        users = new ArrayList<E>();
lbl24:
        // 2 sources

        while (users.size() < limit) {
            $continuation.L$0 = this;
            $continuation.L$1 = filterText;
            $continuation.L$2 = users;
            $continuation.I$0 = limit;
            $continuation.label = 2;
            v1 = this.getAllAccountsHelper(cursor, 100, (Continuation<? super List<EdgeDTO<User>>>)$continuation);
            if (v1 == var20_7) {
                return var20_7;
            }
            ** GOTO lbl42
        }
        {
            ** break;
            case 2: {
                limit = $continuation.I$0;
                users = (List)$continuation.L$2;
                filterText = (String)$continuation.L$1;
                this = (ConfigAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl42:
                // 2 sources

                page = (List)v1;
                var8_11 = page;
                var17_20 = users;
                $i$f$filter = false;
                var10_13 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (EdgeDTO)element$iv$iv;
                    $i$a$-filter-ConfigAccountManagementService$getAllAccounts$2 = false;
                    if (!StringsKt.startsWith((String)((User)it.getNode()).getEmail(), (String)filterText, (boolean)true)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                var17_20.addAll((List)destination$iv$iv);
                if (page.size() < 100) ** GOTO lbl62
                v2 = (EdgeDTO)CollectionsKt.lastOrNull((List)page);
                cursor = v2 != null ? v2.getCursor() : null;
                ** GOTO lbl24
lbl62:
                // 2 sources

                return CollectionsKt.take((Iterable)users, (int)limit);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object getAllAccountsHelper(String exclusiveCursor, int limit, Continuation<? super List<EdgeDTO<User>>> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends EdgeDTO<User>>>, Object>(this, limit, exclusiveCursor, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ ConfigAccountManagementService this$0;
            final /* synthetic */ int $limit;
            final /* synthetic */ String $exclusiveCursor;
            {
                this.this$0 = $receiver;
                this.$limit = $limit;
                this.$exclusiveCursor = $exclusiveCursor;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var14_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        this.L$0 = $this$coroutineScope;
                        this.label = 1;
                        v0 = ConfigAccountManagementService.access$getUserDbDao$p(this.this$0).getByPage(this.$limit, this.$exclusiveCursor, (Continuation)this);
                        if (v0 == var14_2) {
                            return var14_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        $this$map$iv = (Iterable)v0;
                        var4_5 = this.this$0;
                        $i$f$map = false;
                        var6_7 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            var11_12 = (com.facebook.business.cloudbridge.datamodels.user.User)item$iv$iv;
                            var13_14 = destination$iv$iv;
                            $i$a$-map-ConfigAccountManagementService$getAllAccountsHelper$2$1 = false;
                            var13_14.add(BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super EdgeDTO<User>>, Object>(var4_5, (com.facebook.business.cloudbridge.datamodels.user.User)user, null){
                                int label;
                                final /* synthetic */ ConfigAccountManagementService this$0;
                                final /* synthetic */ com.facebook.business.cloudbridge.datamodels.user.User $user;
                                {
                                    this.this$0 = $receiver;
                                    this.$user = $user;
                                    super(2, $completion);
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                public final Object invokeSuspend(Object object) {
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            EdgeDTO edgeDTO;
                                            UserAuth userAuth;
                                            ResultKt.throwOnFailure((Object)object);
                                            UserAuthAccessPatterns userAuthAccessPatterns = ConfigAccountManagementService.access$getUserAuthAccessPatterns$p(this.this$0);
                                            String string = this.$user.getId();
                                            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getId(...)");
                                            UserAuth userAuth2 = userAuth = userAuthAccessPatterns.getById(string);
                                            if (userAuth2 != null) {
                                                Collection<Role> collection;
                                                void $this$mapTo$iv$iv;
                                                void $this$map$iv;
                                                UserAuth userAuth3 = userAuth2;
                                                com.facebook.business.cloudbridge.datamodels.user.User user = this.$user;
                                                UserAuth it = userAuth3;
                                                boolean bl = false;
                                                String string2 = it.getId();
                                                String string3 = it.getEmail();
                                                UserStatus userStatus = UserStatus.Companion.fromInt(it.getStatus());
                                                List list = user.getRoles();
                                                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getRoles(...)");
                                                Iterable iterable = list;
                                                UserStatus userStatus2 = userStatus;
                                                String string4 = string3;
                                                String string5 = string2;
                                                boolean $i$f$map = false;
                                                void var12_12 = $this$map$iv;
                                                Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                                boolean $i$f$mapTo = false;
                                                for (T item$iv$iv : $this$mapTo$iv$iv) {
                                                    void role;
                                                    String string6 = (String)item$iv$iv;
                                                    collection = destination$iv$iv;
                                                    boolean bl2 = false;
                                                    Intrinsics.checkNotNull((Object)role);
                                                    collection.add(new Role((String)role));
                                                }
                                                collection = (List)destination$iv$iv;
                                                Collection<Role> collection2 = collection;
                                                UserStatus userStatus3 = userStatus2;
                                                String string7 = string4;
                                                String string8 = string5;
                                                String string9 = it.getId();
                                                User user2 = new User(string8, string7, userStatus3, collection2, false);
                                                edgeDTO = new EdgeDTO((Object)user2, string9);
                                            } else {
                                                edgeDTO = null;
                                            }
                                            return edgeDTO;
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }

                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                }

                                public final Object invoke(CoroutineScope p1, Continuation<? super EdgeDTO<User>> p2) {
                                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }), (int)3, null));
                        }
                        this.L$0 = null;
                        this.label = 2;
                        v1 = AwaitKt.awaitAll((Collection)((List)destination$iv$iv), (Continuation)((Continuation)this));
                        if (v1 == var14_2) {
                            return var14_2;
                        }
                        ** GOTO lbl39
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl39:
                        // 2 sources

                        return CollectionsKt.filterNotNull((Iterable)((Iterable)v1));
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super List<EdgeDTO<User>>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Override
    @Nullable
    public Object updateAccountPassword(@NotNull String userName, @NotNull String newPassword, @NotNull Continuation<? super Unit> $completion) {
        UserAuth userAuth = this.userAuthAccessPatterns.getByEmail(userName);
        if (userAuth == null) {
            throw new ElementNotFoundException("Could not find user with given email " + userName);
        }
        UserAuth existingUserAuth = userAuth;
        UserAuth newUserAuth = UserAuthHelper.INSTANCE.createAuthConfigFromPassword(existingUserAuth.getId(), existingUserAuth.getEmail(), newPassword);
        this.userAuthAccessPatterns.store(newUserAuth);
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object checkAccountPassword(@NotNull String userName, @NotNull String userPassword, @NotNull Continuation<? super Boolean> $completion) {
        UserAuth userAuth = this.userAuthAccessPatterns.getByEmail(userName);
        if (userAuth == null) {
            throw new ElementNotFoundException("Could not find user with given email " + userName);
        }
        UserAuth userAuth2 = userAuth;
        return Boxing.boxBoolean((boolean)UserAuthHelper.INSTANCE.checkPasswordAgainstAuthConfig(userPassword, userAuth2));
    }

    @Override
    @Nullable
    public Object getUserByUserName(@NotNull String userName, @NotNull Continuation<? super List<AccountConfig>> $completion) {
        UserAuth it = this.userAuthAccessPatterns.getByEmail(userName);
        boolean bl = false;
        if (it == null) {
            throw new ElementNotFoundException("Could not find user with given email " + userName);
        }
        return CollectionsKt.listOf((Object)this.toAccountConfig(it));
    }

    @Override
    @Nullable
    public Object getUserById(@NotNull String userId, @NotNull Continuation<? super AccountConfig> $completion) {
        Object object = this.userAuthAccessPatterns.getById(userId);
        if (object == null || (object = this.toAccountConfig((UserAuth)object)) == null) {
            throw new ElementNotFoundException("Could not find user with given ID " + userId);
        }
        return object;
    }

    @Override
    @CoverageIgnore(reason="Unused")
    @Nullable
    public Object createRole(@NotNull String roleName, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object getRoleByName(@NotNull String roleName, @NotNull Continuation<? super Role> $completion) {
        return new Role(roleName);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object attachRoleToUser(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof attachRoleToUser.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.attachRoleToUser(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = roleName;
                $continuation.label = 1;
                v0 = this.getUser((String)userId, (Continuation<? super com.facebook.business.cloudbridge.datamodels.user.User>)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                roleName = (String)$continuation.L$1;
                this = (ConfigAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if ((user = (com.facebook.business.cloudbridge.datamodels.user.User)v0).getRoles().contains(roleName)) {
                    return Unit.INSTANCE;
                }
                user.getRoles().add(roleName);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.userDbDao.saveOrUpdate((Object)user, (Continuation)$continuation);
                if (v1 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl38
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl38:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object deleteRole(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof deleteRole.1)) ** GOTO lbl-1000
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
                final /* synthetic */ ConfigAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteRole(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = roleName;
                $continuation.label = 1;
                v0 = this.getUsersForRole(roleName, (Continuation<? super List<AccountConfig>>)$continuation);
                if (v0 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                roleName = (String)$continuation.L$1;
                this = (ConfigAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                usersForRole = (List)v0;
                $this$forEach$iv = usersForRole;
                $i$f$forEach = false;
                var6_9 = $this$forEach$iv.iterator();
lbl28:
                // 3 sources

                while (var6_9.hasNext()) {
                    element$iv = var6_9.next();
                    user = (AccountConfig)element$iv;
                    $i$a$-forEach-ConfigAccountManagementService$deleteRole$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = roleName;
                    $continuation.L$2 = var6_9;
                    $continuation.label = 2;
                    v1 = this.detachRoleToUser(user.getAccountId(), roleName, (Continuation<? super Unit>)$continuation);
                    if (v1 != var12_5) continue;
                    return var12_5;
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-ConfigAccountManagementService$deleteRole$2 = false;
                var6_9 = (Iterator<T>)$continuation.L$2;
                roleName = (String)$continuation.L$1;
                this = (ConfigAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
                ** GOTO lbl28
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @CoverageIgnore(reason="Unused")
    @Nullable
    public Object invalidateCacheForUser(@NotNull String userId, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getUsersForRole(@NotNull String var1_1, @NotNull Continuation<? super List<AccountConfig>> $completion) {
        if (!($completion instanceof getUsersForRole.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getUsersForRole(null, (Continuation<? super List<AccountConfig>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = roleName;
                $continuation.label = 1;
                v0 = this.userDbDao.getAll((Continuation)$continuation);
                if (v0 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                roleName = (String)$continuation.L$1;
                this = (ConfigAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                $this$filter$iv = (Iterable)v0;
                $i$f$filter = false;
                var6_8 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (com.facebook.business.cloudbridge.datamodels.user.User)element$iv$iv;
                    $i$a$-filter-ConfigAccountManagementService$getUsersForRole$usersWithRole$1 = false;
                    if (!it.getRoles().contains(roleName)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                usersWithRole = (List)destination$iv$iv;
                $this$map$iv = usersWithRole;
                $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var9_11 = $this$mapTo$iv$iv.iterator();
lbl43:
                // 2 sources

                while (var9_11.hasNext()) {
                    item$iv$iv = var9_11.next();
                    it = (com.facebook.business.cloudbridge.datamodels.user.User)item$iv$iv;
                    var14_17 = destination$iv$iv;
                    $i$a$-map-ConfigAccountManagementService$getUsersForRole$2 = false;
                    var13_16 = it.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)var13_16, (String)"getId(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = destination$iv$iv;
                    $continuation.L$2 = var9_11;
                    $continuation.L$3 = var14_17;
                    $continuation.label = 2;
                    v1 = this.getUserById(var13_16, (Continuation<? super AccountConfig>)$continuation);
                    if (v1 == var17_5) {
                        return var17_5;
                    }
                    ** GOTO lbl70
                }
                break;
            }
            case 2: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-ConfigAccountManagementService$getUsersForRole$2 = false;
                var14_17 = (Collection)$continuation.L$3;
                var9_11 = (Iterator<T>)$continuation.L$2;
                destination$iv$iv = (Collection)$continuation.L$1;
                this = (ConfigAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl70:
                // 2 sources

                var14_17.add((AccountConfig)v1);
                ** GOTO lbl43
            }
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getDirectlyAppliedRolesForUser(@NotNull String var1_1, @NotNull Continuation<? super List<? extends Role>> $completion) {
        if (!($completion instanceof getDirectlyAppliedRolesForUser.1)) ** GOTO lbl-1000
        var15_3 = $completion;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ ConfigAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDirectlyAppliedRolesForUser(null, (Continuation<? super List<? extends Role>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.getUser((String)userId, (Continuation<? super com.facebook.business.cloudbridge.datamodels.user.User>)$continuation);
                if (v0 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                user = (com.facebook.business.cloudbridge.datamodels.user.User)v0;
                var4_7 = user.getRoles();
                Intrinsics.checkNotNullExpressionValue((Object)var4_7, (String)"getRoles(...)");
                $this$map$iv = var4_7;
                $i$f$map = false;
                var6_9 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var11_14 = (String)item$iv$iv;
                    var13_16 = destination$iv$iv;
                    $i$a$-map-ConfigAccountManagementService$getDirectlyAppliedRolesForUser$2 = false;
                    Intrinsics.checkNotNull((Object)it);
                    var13_16.add(new Role((String)it));
                }
                return (List)destination$iv$iv;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object detachRoleToUser(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof detachRoleToUser.1)) ** GOTO lbl-1000
        var16_4 = $completion;
        if ((var16_4.label & -2147483648) != 0) {
            var16_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.detachRoleToUser(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = roleName;
                $continuation.label = 1;
                v0 = this.getUser((String)userId, (Continuation<? super com.facebook.business.cloudbridge.datamodels.user.User>)$continuation);
                if (v0 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                roleName = (String)$continuation.L$1;
                this = (ConfigAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                user = (com.facebook.business.cloudbridge.datamodels.user.User)v0;
                v1 = user.getRoles();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getRoles(...)");
                $this$filter$iv = v1;
                $i$f$filter = false;
                var8_10 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (String)element$iv$iv;
                    $i$a$-filter-ConfigAccountManagementService$detachRoleToUser$filteredRoles$1 = false;
                    if (!(Intrinsics.areEqual((Object)it, (Object)roleName) == false)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                filteredRoles = (List)destination$iv$iv;
                user.setRoles(filteredRoles);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v2 = this.userDbDao.saveOrUpdate((Object)user, (Continuation)$continuation);
                if (v2 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl51
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl51:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object createUser(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof createUser.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createUser(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.label = 1;
                v0 = this.createUserHelper(email, (Continuation<? super String>)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                email = (String)$continuation.L$1;
                this = (ConfigAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                userId = (String)v0;
                userAuth = new UserAuth(userId, email, UserStatus.PENDING.getType(), null, null, 0, 56, null);
                this.userAuthAccessPatterns.store(userAuth);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object createUserFromAuthBackup(@NotNull UserAuth var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof createUserFromAuthBackup.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createUserFromAuthBackup(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = userAuth;
                $continuation.label = 1;
                v0 = this.createUserHelper(userAuth.getEmail(), (Continuation<? super String>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                userAuth = (UserAuth)$continuation.L$1;
                this = (ConfigAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                userId = (String)v0;
                this.userAuthAccessPatterns.store(UserAuth.copy$default((UserAuth)userAuth, (String)userId, null, (int)0, null, null, (int)0, (int)62, null));
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object createUserHelper(String var1_1, Continuation<? super String> $completion) {
        if (!($completion instanceof createUserHelper.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ConfigAccountManagementService.access$createUserHelper(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                maybeExistingUser = this.userAuthAccessPatterns.getByEmail((String)email);
                if (maybeExistingUser != null) {
                    return maybeExistingUser.getId();
                }
                v0 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"toString(...)");
                uuid = v0;
                user = new com.facebook.business.cloudbridge.datamodels.user.User(uuid);
                $continuation.L$0 = uuid;
                $continuation.label = 1;
                v1 = this.userDbDao.saveOrUpdate((Object)user, (Continuation)$continuation);
                if (v1 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl29
            }
            case 1: {
                uuid = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl29:
                // 2 sources

                return uuid;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getAttributesForUser(@NotNull String var1_1, @NotNull List<String> var2_2, @NotNull Continuation<? super UserAttributes> $completion) {
        if (!($completion instanceof getAttributesForUser.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ ConfigAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAttributesForUser(null, null, (Continuation<? super UserAttributes>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.getUser((String)userId, (Continuation<? super com.facebook.business.cloudbridge.datamodels.user.User>)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                user = (com.facebook.business.cloudbridge.datamodels.user.User)v0;
                v1 = user.getAttributes();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getAttributes(...)");
                return new UserAttributes(v1);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object addAttributesToUser(@NotNull String var1_1, @NotNull UserAttributes var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof addAttributesToUser.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.addAttributesToUser(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = this;
                $this$addAttributesToUser_u24lambda_u247 = var4_7;
                $i$a$-runCatching-ConfigAccountManagementService$addAttributesToUser$2 = false;
                $continuation.L$0 = attributes;
                $continuation.L$1 = $this$addAttributesToUser_u24lambda_u247;
                $continuation.label = 1;
                v0 = $this$addAttributesToUser_u24lambda_u247.getUser((String)userId, (Continuation<? super com.facebook.business.cloudbridge.datamodels.user.User>)$continuation);
                ** if (v0 != var10_6) goto lbl24
lbl23:
                // 1 sources

                return var10_6;
lbl24:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                $i$a$-runCatching-ConfigAccountManagementService$addAttributesToUser$2 = false;
                $this$addAttributesToUser_u24lambda_u247 = (ConfigAccountManagementService)$continuation.L$1;
                attributes = (UserAttributes)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                user = (com.facebook.business.cloudbridge.datamodels.user.User)v0;
                user.getAttributes().putAll(attributes.getMap());
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = $this$addAttributesToUser_u24lambda_u247.userDbDao.saveOrUpdate((Object)user, (Continuation)$continuation);
                ** if (v1 != var10_6) goto lbl41
lbl40:
                // 1 sources

                return var10_6;
lbl41:
                // 1 sources

                ** GOTO lbl48
            }
            case 2: {
                $i$a$-runCatching-ConfigAccountManagementService$addAttributesToUser$2 = false;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl48:
                    // 2 sources

                    var5_8 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)true));
                }
                catch (Throwable $i$a$-runCatching-ConfigAccountManagementService$addAttributesToUser$2) {
                    var5_8 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-ConfigAccountManagementService$addAttributesToUser$2));
                }
                var4_7 = var5_8;
                if (Result.exceptionOrNull-impl((Object)var4_7) == null) {
                    v2 = var4_7;
                } else {
                    $i$a$-getOrElse-ConfigAccountManagementService$addAttributesToUser$3 = false;
                    v2 = Boxing.boxBoolean((boolean)false);
                }
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object removeAttributesFromUser(@NotNull String var1_1, @NotNull List<String> var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof removeAttributesFromUser.1)) ** GOTO lbl-1000
        var17_4 = $completion;
        if ((var17_4.label & -2147483648) != 0) {
            var17_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.removeAttributesFromUser(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var18_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = this;
                $this$removeAttributesFromUser_u24lambda_u2410 = var4_7;
                $i$a$-runCatching-ConfigAccountManagementService$removeAttributesFromUser$2 = false;
                $continuation.L$0 = attributes;
                $continuation.L$1 = $this$removeAttributesFromUser_u24lambda_u2410;
                $continuation.label = 1;
                v0 = $this$removeAttributesFromUser_u24lambda_u2410.getUser((String)userId, (Continuation<? super com.facebook.business.cloudbridge.datamodels.user.User>)$continuation);
                ** if (v0 != var18_6) goto lbl24
lbl23:
                // 1 sources

                return var18_6;
lbl24:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                $i$a$-runCatching-ConfigAccountManagementService$removeAttributesFromUser$2 = false;
                $this$removeAttributesFromUser_u24lambda_u2410 = (ConfigAccountManagementService)$continuation.L$1;
                attributes = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                user = (com.facebook.business.cloudbridge.datamodels.user.User)v0;
                v1 = user.getAttributes();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getAttributes(...)");
                var8_12 = v1;
                var9_13 = user;
                $i$f$filterKeys = false;
                result$iv = new LinkedHashMap<K, V>();
                for (Map.Entry<K, V> entry$iv : $this$filterKeys$iv.entrySet()) {
                    it = (String)entry$iv.getKey();
                    $i$a$-filterKeys-ConfigAccountManagementService$removeAttributesFromUser$2$1 = false;
                    if (!(attributes.contains(it) == false)) continue;
                    result$iv.put(entry$iv.getKey(), entry$iv.getValue());
                }
                var9_13.setAttributes((Map)result$iv);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v2 = $this$removeAttributesFromUser_u24lambda_u2410.userDbDao.saveOrUpdate((Object)user, (Continuation)$continuation);
                ** if (v2 != var18_6) goto lbl54
lbl53:
                // 1 sources

                return var18_6;
lbl54:
                // 1 sources

                ** GOTO lbl61
            }
            case 2: {
                $i$a$-runCatching-ConfigAccountManagementService$removeAttributesFromUser$2 = false;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl61:
                    // 2 sources

                    var5_8 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)true));
                }
                catch (Throwable $i$a$-runCatching-ConfigAccountManagementService$removeAttributesFromUser$2) {
                    var5_8 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-ConfigAccountManagementService$removeAttributesFromUser$2));
                }
                var4_7 = var5_8;
                if (Result.exceptionOrNull-impl((Object)var4_7) == null) {
                    v3 = var4_7;
                } else {
                    $i$a$-getOrElse-ConfigAccountManagementService$removeAttributesFromUser$3 = false;
                    v3 = Boxing.boxBoolean((boolean)false);
                }
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object deleteUser(@NotNull String userId, @NotNull Continuation<? super Unit> $completion) {
        this.userAuthAccessPatterns.delete(userId);
        Object object = this.userDbDao.delete((Object)new com.facebook.business.cloudbridge.datamodels.user.User(userId), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getUser(String var1_1, Continuation<? super com.facebook.business.cloudbridge.datamodels.user.User> $completion) {
        if (!($completion instanceof getUser.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ConfigAccountManagementService.access$getUser(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = userId;
                $continuation.label = 1;
                v0 = this.userDbDao.getById((Serializable)userId, (Continuation)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                userId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = (com.facebook.business.cloudbridge.datamodels.user.User)v0;
                if (v1 == null) {
                    throw new ElementNotFoundException("Could not find user with given ID " + userId);
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final AccountConfig toAccountConfig(UserAuth $this$toAccountConfig) {
        return new AccountConfig($this$toAccountConfig.getId(), $this$toAccountConfig.getEmail(), UserStatus.Companion.fromInt($this$toAccountConfig.getStatus()), false);
    }

    @Override
    @Nullable
    public Object getAllRolesForUser(@NotNull String userId, @NotNull Continuation<? super List<? extends Role>> $completion) {
        return AccountManagementService.DefaultImpls.getAllRolesForUser(this, userId, $completion);
    }

    public static final /* synthetic */ Object access$getAllAccountsHelper(ConfigAccountManagementService $this, String exclusiveCursor, int limit, Continuation $completion) {
        return $this.getAllAccountsHelper(exclusiveCursor, limit, (Continuation<? super List<EdgeDTO<User>>>)$completion);
    }

    public static final /* synthetic */ UserDbDao access$getUserDbDao$p(ConfigAccountManagementService $this) {
        return $this.userDbDao;
    }

    public static final /* synthetic */ UserAuthAccessPatterns access$getUserAuthAccessPatterns$p(ConfigAccountManagementService $this) {
        return $this.userAuthAccessPatterns;
    }

    public static final /* synthetic */ Object access$createUserHelper(ConfigAccountManagementService $this, String email, Continuation $completion) {
        return $this.createUserHelper(email, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$getUser(ConfigAccountManagementService $this, String userId, Continuation $completion) {
        return $this.getUser(userId, (Continuation<? super com.facebook.business.cloudbridge.datamodels.user.User>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/auth/ConfigAccountManagementService$Companion;", "", "()V", "USERS_SEARCH_CHUNK_SIZE", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

