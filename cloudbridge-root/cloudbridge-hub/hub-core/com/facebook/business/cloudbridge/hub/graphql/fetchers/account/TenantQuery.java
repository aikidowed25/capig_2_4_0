/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole
 *  com.facebook.business.cloudbridge.datamodel.role.AgencyRole
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantId
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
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
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.AgencyRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantId;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.hub.graphql.data.account.RoleDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.UserDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.AccountUtils;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantQuery;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.vertx.ext.web.RoutingContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010\u0018J.\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010\u001fR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "accountUtils", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AccountUtils;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AccountUtils;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getRoles", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/RoleDTO;", "tenantId", "Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantId;", "(Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantId;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantDTO", "", "includeUsers", "", "env", "requireAuthZ", "(Ljava/lang/String;ZLgraphql/schema/DataFetchingEnvironment;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTenantQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TenantQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n1557#2:162\n1628#2,2:163\n1557#2:165\n1628#2,3:166\n774#2:169\n865#2,2:170\n1557#2:172\n1628#2,3:173\n1630#2:176\n1557#2:177\n1628#2,3:178\n*S KotlinDebug\n*F\n+ 1 TenantQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantQuery\n*L\n66#1:162\n66#1:163,2\n70#1:165\n70#1:166,3\n71#1:169\n71#1:170,2\n84#1:172\n84#1:173,3\n66#1:176\n138#1:177\n138#1:178,3\n*E\n"})
public final class TenantQuery
implements DataFetcher<CompletionStage<TenantDTO>> {
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final AccountUtils accountUtils;
    @NotNull
    private final DataFetcher<CompletionStage<TenantDTO>> fetcher;

    @Inject
    public TenantQuery(@NotNull CloudBridgeScopes scopes, @NotNull TenantManager tenantManager, @NotNull UserManager userManager, @NotNull AuthzEngine authzEngine, @NotNull AccountUtils accountUtils) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)accountUtils, (String)"accountUtils");
        this.tenantManager = tenantManager;
        this.userManager = userManager;
        this.authzEngine = authzEngine;
        this.accountUtils = accountUtils;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super TenantDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ TenantQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void var2_3;
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object3 = env.getArgument("tenantId");
                        Intrinsics.checkNotNull((Object)object3);
                        String string = (String)object3;
                        Boolean bl = (Boolean)env.getArgument("includeUsers");
                        if (bl == null) {
                            bl = Boxing.boxBoolean((boolean)true);
                        }
                        this.label = 1;
                        Object object4 = this.this$0.getTenantDTO(string, bl, (DataFetchingEnvironment)var2_3, true, (Continuation<? super TenantDTO>)((Continuation)this));
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super TenantDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getTenantDTO(@NotNull String var1_1, boolean var2_2, @NotNull DataFetchingEnvironment var3_3, boolean var4_4, @NotNull Continuation<? super TenantDTO> $completion) {
        block50: {
            block49: {
                if (!($completion instanceof getTenantDTO.1)) ** GOTO lbl-1000
                var56_6 = $completion;
                if ((var56_6.label & -2147483648) != 0) {
                    var56_6.label -= -2147483648;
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
                        Object L$12;
                        Object L$13;
                        Object L$14;
                        Object L$15;
                        Object L$16;
                        boolean Z$0;
                        boolean Z$1;
                        boolean Z$2;
                        int I$0;
                        int I$1;
                        /* synthetic */ Object result;
                        final /* synthetic */ TenantQuery this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.getTenantDTO(null, false, null, false, (Continuation<? super TenantDTO>)((Continuation)this));
                        }
                    };
                }
                $result = $continuation.result;
                var77_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                block2 : switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        ctx = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env);
                        var7_10 = null;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = ctx;
                        $continuation.Z$0 = includeUsers;
                        $continuation.Z$1 = requireAuthZ;
                        $continuation.label = 1;
                        v0 = this.tenantManager.getTenant(tenantId, (Continuation)$continuation);
                        ** if (v0 != var77_8) goto lbl25
lbl24:
                        // 1 sources

                        return var77_8;
lbl25:
                        // 1 sources

                        ** GOTO lbl36
                    }
                    case 1: {
                        requireAuthZ = $continuation.Z$1;
                        includeUsers = $continuation.Z$0;
                        ctx = (RoutingContext)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (TenantQuery)$continuation.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl36:
                            // 2 sources

                            tenant = (Tenant)v0;
                        }
                        catch (NoSuchElementException var8_11) {
                            throw new NotFoundSGException("Account not found", null, 2, null);
                        }
                        roleStore = new RoutingContextRoleStore(ctx);
                        if (!requireAuthZ) ** GOTO lbl64
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = ctx;
                        $continuation.L$3 = tenant;
                        $continuation.L$4 = roleStore;
                        $continuation.Z$0 = includeUsers;
                        $continuation.label = 2;
                        v1 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.VIEW, (String)tenantId, (RoleStore)((RoleStore)roleStore), (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                        if (v1 == var77_8) {
                            return var77_8;
                        }
                        ** GOTO lbl62
                    }
                    case 2: {
                        includeUsers = $continuation.Z$0;
                        roleStore = (RoutingContextRoleStore)$continuation.L$4;
                        tenant = (Tenant)$continuation.L$3;
                        ctx = (RoutingContext)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (TenantQuery)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl62:
                        // 2 sources

                        if (!((Boolean)v1).booleanValue()) {
                            throw new ForbiddenSGException("You do not have the correct permissions to view this account\u2019s information.", null, 2, null);
                        }
lbl64:
                        // 3 sources

                        if (!includeUsers) break block49;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = ctx;
                        $continuation.L$3 = tenant;
                        $continuation.L$4 = roleStore;
                        $continuation.label = 3;
                        v2 = this.userManager.getUsersForTenant(tenantId, (Continuation)$continuation);
                        if (v2 == var77_8) {
                            return var77_8;
                        }
                        ** GOTO lbl83
                    }
                    case 3: {
                        roleStore = (RoutingContextRoleStore)$continuation.L$4;
                        tenant = (Tenant)$continuation.L$3;
                        ctx = (RoutingContext)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (TenantQuery)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl83:
                        // 2 sources

                        $this$map$iv = (Iterable)v2;
                        $i$f$map = false;
                        var12_15 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        var15_18 = $this$mapTo$iv$iv.iterator();
lbl89:
                        // 2 sources

                        while (var15_18.hasNext()) {
                            item$iv$iv = var15_18.next();
                            var17_20 = (User)item$iv$iv;
                            var43_47 = destination$iv$iv;
                            $i$a$-map-TenantQuery$getTenantDTO$tenantUsers$1 = false;
                            $this$map$iv = user.getRoles();
                            $i$f$map = false;
                            var21_24 = $this$map$iv;
                            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                            $i$f$mapTo = false;
                            for (T item$iv$iv : $this$mapTo$iv$iv) {
                                var26_29 = (Role)item$iv$iv;
                                var27_30 = destination$iv$iv;
                                $i$a$-map-TenantQuery$getTenantDTO$tenantUsers$1$roles$1 = false;
                                var29_32 = Role.Companion.convert(role);
                                var27_30.add(var29_32);
                            }
                            $this$filter$iv = (List)destination$iv$iv;
                            $i$f$filter = false;
                            $this$mapTo$iv$iv = $this$filter$iv;
                            destination$iv$iv = new ArrayList<E>();
                            $i$f$filterTo = false;
                            var24_27 = $this$filterTo$iv$iv.iterator();
lbl113:
                            // 3 sources

                            while (var24_27.hasNext()) {
                                element$iv$iv = var24_27.next();
                                role = (Role)element$iv$iv;
                                $i$a$-filter-TenantQuery$getTenantDTO$tenantUsers$1$roles$2 = false;
                                $continuation.L$0 = this;
                                $continuation.L$1 = tenantId;
                                $continuation.L$2 = ctx;
                                $continuation.L$3 = tenant;
                                $continuation.L$4 = roleStore;
                                $continuation.L$5 = destination$iv$iv;
                                $continuation.L$6 = var15_18;
                                $continuation.L$7 = user;
                                $continuation.L$8 = destination$iv$iv;
                                $continuation.L$9 = var24_27;
                                $continuation.L$10 = element$iv$iv;
                                $continuation.L$11 = role;
                                $continuation.L$12 = var43_47;
                                $continuation.label = 4;
                                v3 = this.accountUtils.isHeadlessUser(ctx, (Continuation<? super Boolean>)$continuation);
                                if (v3 == var77_8) {
                                    return var77_8;
                                }
                                ** GOTO lbl159
                            }
                            break block2;
                        }
                        break;
                    }
                    case 4: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-TenantQuery$getTenantDTO$tenantUsers$1 = false;
                        $i$f$filter = false;
                        $i$f$filterTo = false;
                        $i$a$-filter-TenantQuery$getTenantDTO$tenantUsers$1$roles$2 = false;
                        var43_47 = (Collection)$continuation.L$12;
                        role = (Role)$continuation.L$11;
                        element$iv$iv = $continuation.L$10;
                        var24_27 = (Iterator)$continuation.L$9;
                        destination$iv$iv = (Collection)$continuation.L$8;
                        user = (User)$continuation.L$7;
                        var15_18 = (Iterator)$continuation.L$6;
                        destination$iv$iv = (Collection)$continuation.L$5;
                        roleStore = (RoutingContextRoleStore)$continuation.L$4;
                        tenant = (Tenant)$continuation.L$3;
                        ctx = (RoutingContext)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (TenantQuery)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl159:
                        // 2 sources

                        if (((Boolean)v3).booleanValue()) ** GOTO lbl201
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = ctx;
                        $continuation.L$3 = tenant;
                        $continuation.L$4 = roleStore;
                        $continuation.L$5 = destination$iv$iv;
                        $continuation.L$6 = var15_18;
                        $continuation.L$7 = user;
                        $continuation.L$8 = destination$iv$iv;
                        $continuation.L$9 = var24_27;
                        $continuation.L$10 = element$iv$iv;
                        $continuation.L$11 = role;
                        $continuation.L$12 = var43_47;
                        $continuation.label = 5;
                        v4 = this.accountUtils.isSelfUser(ctx, user.getId(), (Continuation<? super Boolean>)$continuation);
                        if (v4 == var77_8) {
                            return var77_8;
                        }
                        ** GOTO lbl200
                    }
                    case 5: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-TenantQuery$getTenantDTO$tenantUsers$1 = false;
                        $i$f$filter = false;
                        $i$f$filterTo = false;
                        $i$a$-filter-TenantQuery$getTenantDTO$tenantUsers$1$roles$2 = false;
                        var43_47 = (Collection)$continuation.L$12;
                        role = (Role)$continuation.L$11;
                        element$iv$iv = $continuation.L$10;
                        var24_27 = (Iterator)$continuation.L$9;
                        destination$iv$iv = (Collection)$continuation.L$8;
                        user = (User)$continuation.L$7;
                        var15_18 = (Iterator)$continuation.L$6;
                        destination$iv$iv = (Collection)$continuation.L$5;
                        roleStore = (RoutingContextRoleStore)$continuation.L$4;
                        tenant = (Tenant)$continuation.L$3;
                        ctx = (RoutingContext)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (TenantQuery)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl200:
                        // 2 sources

                        if (((Boolean)v4).booleanValue()) ** GOTO lbl-1000
lbl201:
                        // 2 sources

                        if (!(role instanceof AdvertiserRole)) ** GOTO lbl300
                        var30_33 = (RoleStore)roleStore;
                        var31_34 = ((AdvertiserRole)role).getTenantId().getId();
                        var32_35 = RoleAction.VIEW;
                        var33_36 = this.authzEngine;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = ctx;
                        $continuation.L$3 = tenant;
                        $continuation.L$4 = roleStore;
                        $continuation.L$5 = destination$iv$iv;
                        $continuation.L$6 = var15_18;
                        $continuation.L$7 = user;
                        $continuation.L$8 = destination$iv$iv;
                        $continuation.L$9 = var24_27;
                        $continuation.L$10 = element$iv$iv;
                        $continuation.L$11 = role;
                        $continuation.L$12 = var30_33;
                        $continuation.L$13 = var31_34;
                        $continuation.L$14 = var32_35;
                        $continuation.L$15 = var33_36;
                        $continuation.L$16 = var43_47;
                        $continuation.label = 6;
                        v5 = this.tenantManager.getTenant(((AdvertiserRole)role).getTenantId().getId(), (Continuation)$continuation);
                        if (v5 == var77_8) {
                            return var77_8;
                        }
                        ** GOTO lbl254
                    }
                    case 6: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-TenantQuery$getTenantDTO$tenantUsers$1 = false;
                        $i$f$filter = false;
                        $i$f$filterTo = false;
                        $i$a$-filter-TenantQuery$getTenantDTO$tenantUsers$1$roles$2 = false;
                        var43_47 = (Collection)$continuation.L$16;
                        var33_36 = (AuthzEngine)$continuation.L$15;
                        var32_35 = (RoleAction)$continuation.L$14;
                        var31_34 = (String)$continuation.L$13;
                        var30_33 = (RoleStore)$continuation.L$12;
                        role = (Role)$continuation.L$11;
                        element$iv$iv = $continuation.L$10;
                        var24_27 = (Iterator)$continuation.L$9;
                        destination$iv$iv = (Collection)$continuation.L$8;
                        user = (User)$continuation.L$7;
                        var15_18 = (Iterator)$continuation.L$6;
                        destination$iv$iv = (Collection)$continuation.L$5;
                        roleStore = (RoutingContextRoleStore)$continuation.L$4;
                        tenant = (Tenant)$continuation.L$3;
                        ctx = (RoutingContext)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (TenantQuery)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl254:
                        // 2 sources

                        var34_37 = v5;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = ctx;
                        $continuation.L$3 = tenant;
                        $continuation.L$4 = roleStore;
                        $continuation.L$5 = destination$iv$iv;
                        $continuation.L$6 = var15_18;
                        $continuation.L$7 = user;
                        $continuation.L$8 = destination$iv$iv;
                        $continuation.L$9 = var24_27;
                        $continuation.L$10 = element$iv$iv;
                        $continuation.L$11 = role;
                        $continuation.L$12 = var43_47;
                        $continuation.L$13 = null;
                        $continuation.L$14 = null;
                        $continuation.L$15 = null;
                        $continuation.L$16 = null;
                        $continuation.label = 7;
                        v6 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)var33_36, (RoleAction)var32_35, (String)var31_34, (RoleStore)var30_33, (boolean)((Tenant)var34_37).getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                        if (v6 == var77_8) {
                            return var77_8;
                        }
                        ** GOTO lbl299
                    }
                    case 7: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-TenantQuery$getTenantDTO$tenantUsers$1 = false;
                        $i$f$filter = false;
                        $i$f$filterTo = false;
                        $i$a$-filter-TenantQuery$getTenantDTO$tenantUsers$1$roles$2 = false;
                        var43_47 = (Collection)$continuation.L$12;
                        role = (Role)$continuation.L$11;
                        element$iv$iv = $continuation.L$10;
                        var24_27 = (Iterator)$continuation.L$9;
                        destination$iv$iv = (Collection)$continuation.L$8;
                        user = (User)$continuation.L$7;
                        var15_18 = (Iterator)$continuation.L$6;
                        destination$iv$iv = (Collection)$continuation.L$5;
                        roleStore = (RoutingContextRoleStore)$continuation.L$4;
                        tenant = (Tenant)$continuation.L$3;
                        ctx = (RoutingContext)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (TenantQuery)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl299:
                        // 2 sources

                        if (((Boolean)v6).booleanValue()) ** GOTO lbl-1000
lbl300:
                        // 2 sources

                        if (!(role instanceof AgencyRole)) ** GOTO lbl-1000
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = ctx;
                        $continuation.L$3 = tenant;
                        $continuation.L$4 = roleStore;
                        $continuation.L$5 = destination$iv$iv;
                        $continuation.L$6 = var15_18;
                        $continuation.L$7 = user;
                        $continuation.L$8 = destination$iv$iv;
                        $continuation.L$9 = var24_27;
                        $continuation.L$10 = element$iv$iv;
                        $continuation.L$11 = var43_47;
                        $continuation.L$12 = null;
                        $continuation.label = 8;
                        v7 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.VIEW, (RoleStore)((RoleStore)roleStore), (boolean)false, (Continuation)$continuation, (int)4, null);
                        if (v7 == var77_8) {
                            return var77_8;
                        }
                        ** GOTO lbl340
                    }
                    case 8: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-TenantQuery$getTenantDTO$tenantUsers$1 = false;
                        $i$f$filter = false;
                        $i$f$filterTo = false;
                        $i$a$-filter-TenantQuery$getTenantDTO$tenantUsers$1$roles$2 = false;
                        var43_47 = (Collection)$continuation.L$11;
                        element$iv$iv = $continuation.L$10;
                        var24_27 = (Iterator<T>)$continuation.L$9;
                        destination$iv$iv = (Collection)$continuation.L$8;
                        user = (User)$continuation.L$7;
                        var15_18 = (Iterator)$continuation.L$6;
                        destination$iv$iv = (Collection)$continuation.L$5;
                        roleStore = (RoutingContextRoleStore)$continuation.L$4;
                        tenant = (Tenant)$continuation.L$3;
                        ctx = (RoutingContext)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (TenantQuery)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl340:
                        // 2 sources

                        if (((Boolean)v7).booleanValue()) lbl-1000:
                        // 3 sources

                        {
                            v8 = true;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v8 = false;
                        }
                        if (!v8) ** GOTO lbl113
                        destination$iv$iv.add(element$iv$iv);
                        ** GOTO lbl113
                    }
                }
                $this$map$iv = (List)destination$iv$iv;
                $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var24_27 = $this$mapTo$iv$iv.iterator();
lbl354:
                // 2 sources

                while (var24_27.hasNext()) {
                    item$iv$iv = var24_27.next();
                    role = (Role)item$iv$iv;
                    var27_30 = destination$iv$iv;
                    $i$a$-map-TenantQuery$getTenantDTO$tenantUsers$1$roles$3 = false;
                    var30_33 = role.getDisplayName();
                    var31_34 = role.getName();
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = ctx;
                    $continuation.L$3 = tenant;
                    $continuation.L$4 = roleStore;
                    $continuation.L$5 = destination$iv$iv;
                    $continuation.L$6 = var15_18;
                    $continuation.L$7 = user;
                    $continuation.L$8 = destination$iv$iv;
                    $continuation.L$9 = var24_27;
                    $continuation.L$10 = var27_30;
                    $continuation.L$11 = var30_33;
                    $continuation.L$12 = var31_34;
                    $continuation.L$13 = var43_47;
                    $continuation.label = 9;
                    v9 = this.tenantManager.getTenant(tenantId, (Continuation)$continuation);
                    if (v9 == var77_8) {
                        return var77_8;
                    }
                    ** GOTO lbl404
                }
                {
                    break;
                    case 9: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-TenantQuery$getTenantDTO$tenantUsers$1 = false;
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-TenantQuery$getTenantDTO$tenantUsers$1$roles$3 = false;
                        var43_47 = (Collection)$continuation.L$13;
                        var31_34 = (String)$continuation.L$12;
                        var30_33 = (String)$continuation.L$11;
                        var27_30 = (Collection)$continuation.L$10;
                        var24_27 = (Iterator)$continuation.L$9;
                        destination$iv$iv = (Collection)$continuation.L$8;
                        user = (User)$continuation.L$7;
                        var15_18 = (Iterator)$continuation.L$6;
                        destination$iv$iv = (Collection)$continuation.L$5;
                        roleStore = (RoutingContextRoleStore)$continuation.L$4;
                        tenant = (Tenant)$continuation.L$3;
                        ctx = (RoutingContext)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (TenantQuery)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v9 = $result;
lbl404:
                        // 2 sources

                        var34_37 = v9;
                        var57_49 = ((Tenant)var34_37).getName();
                        var58_50 = var30_33;
                        var59_51 = var31_34;
                        var29_32 = new RoleDTO(var59_51, var58_50, var57_49);
                        var27_30.add(var29_32);
                        ** GOTO lbl354
                    }
                }
                roles = (List)destination$iv$iv;
                var36_39 = null;
                var37_40 = roles;
                var38_41 = user.getStatus().getType();
                var39_42 = user.getEmail();
                var40_43 = user.getId();
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = ctx;
                $continuation.L$3 = tenant;
                $continuation.L$4 = roleStore;
                $continuation.L$5 = destination$iv$iv;
                $continuation.L$6 = var15_18;
                $continuation.L$7 = user;
                $continuation.L$8 = var37_40;
                $continuation.L$9 = var39_42;
                $continuation.L$10 = var40_43;
                $continuation.L$11 = var43_47;
                $continuation.L$12 = null;
                $continuation.L$13 = null;
                $continuation.I$0 = var38_41;
                $continuation.label = 10;
                v10 = this.accountUtils.isHeadlessUser(ctx, (Continuation<? super Boolean>)$continuation);
                if (v10 == var77_8) {
                    return var77_8;
                }
                ** GOTO lbl459
                {
                    case 10: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-TenantQuery$getTenantDTO$tenantUsers$1 = false;
                        var38_41 = $continuation.I$0;
                        var43_47 = (Collection)$continuation.L$11;
                        var40_43 = (String)$continuation.L$10;
                        var39_42 = (String)$continuation.L$9;
                        var37_40 = (List)$continuation.L$8;
                        var36_39 = null;
                        user = (User)$continuation.L$7;
                        var15_18 = (Iterator)$continuation.L$6;
                        destination$iv$iv = (Collection)$continuation.L$5;
                        roleStore = (RoutingContextRoleStore)$continuation.L$4;
                        tenant = (Tenant)$continuation.L$3;
                        ctx = (RoutingContext)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (TenantQuery)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
lbl459:
                        // 2 sources

                        var41_45 = v10;
                        v11 = var40_43;
                        v12 = var39_42;
                        v13 = var38_41;
                        v14 = var37_40;
                        v15 = var36_39;
                        if (((Boolean)var41_45).booleanValue()) ** GOTO lbl-1000
                        var36_39 = v15;
                        var37_40 = v14;
                        var38_41 = v13;
                        var39_42 = v12;
                        var40_43 = v11;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = ctx;
                        $continuation.L$3 = tenant;
                        $continuation.L$4 = roleStore;
                        $continuation.L$5 = destination$iv$iv;
                        $continuation.L$6 = var15_18;
                        $continuation.L$7 = user;
                        $continuation.L$8 = var37_40;
                        $continuation.L$9 = var39_42;
                        $continuation.L$10 = var40_43;
                        $continuation.L$11 = var43_47;
                        $continuation.I$0 = var38_41;
                        $continuation.label = 11;
                        v16 = this.accountUtils.isSelfUser(ctx, user.getId(), (Continuation<? super Boolean>)$continuation);
                        if (v16 == var77_8) {
                            return var77_8;
                        }
                        ** GOTO lbl509
                    }
                    case 11: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-TenantQuery$getTenantDTO$tenantUsers$1 = false;
                        var38_41 = $continuation.I$0;
                        var43_47 = (Collection)$continuation.L$11;
                        var40_43 = (String)$continuation.L$10;
                        var39_42 = (String)$continuation.L$9;
                        var37_40 = (List)$continuation.L$8;
                        var36_39 = null;
                        user = (User)$continuation.L$7;
                        var15_18 = (Iterator)$continuation.L$6;
                        destination$iv$iv = (Collection)$continuation.L$5;
                        roleStore = (RoutingContextRoleStore)$continuation.L$4;
                        tenant = (Tenant)$continuation.L$3;
                        ctx = (RoutingContext)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (TenantQuery)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v16 = $result;
lbl509:
                        // 2 sources

                        var41_45 = v16;
                        v11 = var40_43;
                        v12 = var39_42;
                        v13 = var38_41;
                        v14 = var37_40;
                        v15 = var36_39;
                        if (((Boolean)var41_45).booleanValue()) {
                            v17 = 1;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v17 = 0;
                        }
                        var41_44 = v17;
                        var36_39 = v15;
                        var37_40 = v14;
                        var38_41 = v13;
                        var39_42 = v12;
                        var40_43 = v11;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = ctx;
                        $continuation.L$3 = tenant;
                        $continuation.L$4 = roleStore;
                        $continuation.L$5 = destination$iv$iv;
                        $continuation.L$6 = var15_18;
                        $continuation.L$7 = var37_40;
                        $continuation.L$8 = var39_42;
                        $continuation.L$9 = var40_43;
                        $continuation.L$10 = var43_47;
                        $continuation.L$11 = null;
                        $continuation.I$0 = var38_41;
                        $continuation.I$1 = var41_44;
                        $continuation.label = 12;
                        v18 = this.accountUtils.isOnlyAdmin(user.getId(), (Continuation<? super Boolean>)$continuation);
                        if (v18 == var77_8) {
                            return var77_8;
                        }
                        ** GOTO lbl564
                    }
                    case 12: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-TenantQuery$getTenantDTO$tenantUsers$1 = false;
                        var41_44 = $continuation.I$1;
                        var38_41 = $continuation.I$0;
                        var43_47 = (Collection)$continuation.L$10;
                        var40_43 = (String)$continuation.L$9;
                        var39_42 = (String)$continuation.L$8;
                        var37_40 = (List)$continuation.L$7;
                        var36_39 = null;
                        var15_18 = (Iterator)$continuation.L$6;
                        destination$iv$iv = (Collection)$continuation.L$5;
                        roleStore = (RoutingContextRoleStore)$continuation.L$4;
                        tenant = (Tenant)$continuation.L$3;
                        ctx = (RoutingContext)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (TenantQuery)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v18 = $result;
lbl564:
                        // 2 sources

                        var60_52 = (Boolean)(var42_46 = v18) == false;
                        var61_53 = var41_44;
                        var62_54 = var36_39;
                        var63_55 = var37_40;
                        var64_56 = var38_41;
                        var65_57 = var39_42;
                        var66_58 = var40_43;
                        var44_48 = new UserDTO(var66_58, var65_57, var64_56, var63_55, var62_54, var61_53 != 0, var60_52 != false);
                        var43_47.add(var44_48);
                        ** GOTO lbl89
                    }
                }
                v19 = (List)destination$iv$iv;
                break block50;
            }
            v19 = null;
        }
        var49_60 = tenantUsers = v19;
        var48_61 = tenant.getCanPartnerManage();
        var47_62 = tenant.getStatus().status;
        var46_63 = tenant.getName();
        var45_64 = tenant.getId();
        $continuation.L$0 = this;
        $continuation.L$1 = tenantId;
        $continuation.L$2 = tenant;
        $continuation.L$3 = roleStore;
        $continuation.L$4 = var45_64;
        $continuation.L$5 = var46_63;
        $continuation.L$6 = var49_60;
        $continuation.L$7 = null;
        $continuation.L$8 = null;
        $continuation.L$9 = null;
        $continuation.L$10 = null;
        $continuation.I$0 = var47_62;
        $continuation.Z$0 = var48_61;
        $continuation.label = 13;
        v20 = this.getRoles(new TenantId(tenantId), (Continuation<? super List<RoleDTO>>)$continuation);
        if (v20 == var77_8) {
            return var77_8;
        }
        ** GOTO lbl617
        {
            case 13: {
                var48_61 = $continuation.Z$0;
                var47_62 = $continuation.I$0;
                var49_60 = (List)$continuation.L$6;
                var46_63 = (String)$continuation.L$5;
                var45_64 = (String)$continuation.L$4;
                roleStore = (RoutingContextRoleStore)$continuation.L$3;
                tenant = (Tenant)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v20 = $result;
lbl617:
                // 2 sources

                var50_65 = v20;
                var51_66 = null;
                var50_65 = (List)var50_65;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = tenant;
                $continuation.L$3 = roleStore;
                $continuation.L$4 = var45_64;
                $continuation.L$5 = var46_63;
                $continuation.L$6 = var49_60;
                $continuation.L$7 = var50_65;
                $continuation.I$0 = var47_62;
                $continuation.Z$0 = var48_61;
                $continuation.label = 14;
                v21 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.MANAGE, (String)tenantId, (RoleStore)((RoleStore)roleStore), (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                if (v21 == var77_8) {
                    return var77_8;
                }
                ** GOTO lbl649
            }
            case 14: {
                var48_61 = $continuation.Z$0;
                var47_62 = $continuation.I$0;
                var51_66 = null;
                var50_65 = (List)$continuation.L$7;
                var49_60 = (List)$continuation.L$6;
                var46_63 = (String)$continuation.L$5;
                var45_64 = (String)$continuation.L$4;
                roleStore = (RoutingContextRoleStore)$continuation.L$3;
                tenant = (Tenant)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v21 = $result;
lbl649:
                // 2 sources

                var52_67 = v21;
                var52_68 = (Boolean)var52_67;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = tenant;
                $continuation.L$3 = roleStore;
                $continuation.L$4 = var45_64;
                $continuation.L$5 = var46_63;
                $continuation.L$6 = var49_60;
                $continuation.L$7 = var50_65;
                $continuation.I$0 = var47_62;
                $continuation.Z$0 = var48_61;
                $continuation.Z$1 = var52_68;
                $continuation.label = 15;
                v22 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.VIEW, (String)tenantId, (RoleStore)((RoleStore)roleStore), (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                if (v22 == var77_8) {
                    return var77_8;
                }
                ** GOTO lbl682
            }
            case 15: {
                var52_68 = $continuation.Z$1;
                var48_61 = $continuation.Z$0;
                var47_62 = $continuation.I$0;
                var51_66 = null;
                var50_65 = (List)$continuation.L$7;
                var49_60 = (List)$continuation.L$6;
                var46_63 = (String)$continuation.L$5;
                var45_64 = (String)$continuation.L$4;
                roleStore = (RoutingContextRoleStore)$continuation.L$3;
                tenant = (Tenant)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v22 = $result;
lbl682:
                // 2 sources

                var53_69 = v22;
                var53_70 = (Boolean)var53_69;
                $continuation.L$0 = var45_64;
                $continuation.L$1 = var46_63;
                $continuation.L$2 = var49_60;
                $continuation.L$3 = var50_65;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.I$0 = var47_62;
                $continuation.Z$0 = var48_61;
                $continuation.Z$1 = var52_68;
                $continuation.Z$2 = var53_70;
                $continuation.label = 16;
                v23 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.ADMIN, (String)var1_1, (RoleStore)((RoleStore)roleStore), (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                if (v23 == var77_8) {
                    return var77_8;
                }
                ** GOTO lbl713
            }
            case 16: {
                var53_70 = $continuation.Z$2;
                var52_68 = $continuation.Z$1;
                var48_61 = $continuation.Z$0;
                var47_62 = $continuation.I$0;
                var51_66 = null;
                var50_65 = (List)$continuation.L$3;
                var49_60 = (List)$continuation.L$2;
                var46_63 = (String)$continuation.L$1;
                var45_64 = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v23 = $result;
lbl713:
                // 2 sources

                var54_71 = v23;
                var67_72 = (Boolean)var54_71;
                var68_73 = var53_70;
                var69_74 = var52_68;
                var70_75 = var51_66;
                var71_76 = var50_65;
                var72_77 = var49_60;
                var73_78 = var48_61;
                var74_79 = var47_62;
                var75_80 = var46_63;
                var76_81 = var45_64;
                return new TenantDTO(var76_81, var75_80, var74_79, var73_78 != false, var72_77, (List<RoleDTO>)var71_76, var70_75, var69_74 != false, var68_73 != false, var67_72 != false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getRoles(@NotNull TenantId var1_1, @NotNull Continuation<? super List<RoleDTO>> $completion) {
        if (!($completion instanceof getRoles.1)) ** GOTO lbl-1000
        var21_3 = $completion;
        if ((var21_3.label & -2147483648) != 0) {
            var21_3.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ TenantQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getRoles(null, (Continuation<? super List<RoleDTO>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var25_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                viewRoleName = AdvertiserRole.Companion.buildAdvertiserRoleName(RoleAction.VIEW, tenantId);
                manageRoleName = AdvertiserRole.Companion.buildAdvertiserRoleName(RoleAction.MANAGE, tenantId);
                adminRoleName = AdvertiserRole.Companion.buildAdvertiserRoleName(RoleAction.ADMIN, tenantId);
                var6_9 = new String[]{viewRoleName, manageRoleName, adminRoleName};
                $this$map$iv = CollectionsKt.listOf((Object[])var6_9);
                $i$f$map = false;
                var8_11 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var11_14 = $this$mapTo$iv$iv.iterator();
lbl22:
                // 2 sources

                while (var11_14.hasNext()) {
                    item$iv$iv = var11_14.next();
                    var13_16 = (String)item$iv$iv;
                    var19_22 = destination$iv$iv;
                    $i$a$-map-TenantQuery$getRoles$2 = false;
                    v0 = Role.Companion.convert(new Role((String)name));
                    Intrinsics.checkNotNull((Object)v0, (String)"null cannot be cast to non-null type com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole");
                    role = (AdvertiserRole)v0;
                    var16_19 = Role.Companion.convert((Role)role).getDisplayName();
                    var17_20 = name;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var11_14;
                    $continuation.L$4 = var16_19;
                    $continuation.L$5 = var17_20;
                    $continuation.L$6 = var19_22;
                    $continuation.label = 1;
                    v1 = this.tenantManager.getTenant(tenantId.getId(), (Continuation)$continuation);
                    if (v1 == var25_5) {
                        return var25_5;
                    }
                    ** GOTO lbl58
                }
                break;
            }
            case 1: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-TenantQuery$getRoles$2 = false;
                var19_22 = (Collection)$continuation.L$6;
                var17_20 = (String)$continuation.L$5;
                var16_19 = (String)$continuation.L$4;
                var11_14 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                tenantId = (TenantId)$continuation.L$1;
                this = (TenantQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl58:
                // 2 sources

                var18_21 = v1;
                var22_23 = ((Tenant)var18_21).getName();
                var23_24 = var16_19;
                var24_25 = var17_20;
                var19_22.add(new RoleDTO(var24_25, var23_24, var22_23));
                ** GOTO lbl22
            }
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<TenantDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }
}

