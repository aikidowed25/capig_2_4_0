/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.ConnectionDTO
 *  com.facebook.business.cloudbridge.common.EdgeDTO
 *  com.facebook.business.cloudbridge.common.PageInfoDTO
 *  com.facebook.business.cloudbridge.common.PaginationInput
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt
 *  com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole
 *  com.facebook.business.cloudbridge.datamodel.role.AgencyRole
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  io.vertx.ext.auth.User
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.common.ConnectionDTO;
import com.facebook.business.cloudbridge.common.EdgeDTO;
import com.facebook.business.cloudbridge.common.PageInfoDTO;
import com.facebook.business.cloudbridge.common.PaginationInput;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt;
import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.AgencyRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.graphql.data.account.RoleDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.UserDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.UserQuery;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.vertx.ext.auth.User;
import io.vertx.ext.web.RoutingContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r0\fJ<\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@\u00a2\u0006\u0002\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/UserQuery;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;)V", "getAllUsers", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/common/ConnectionDTO;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;", "getUsersPage", "", "Lcom/facebook/business/cloudbridge/common/EdgeDTO;", "env", "Lgraphql/schema/DataFetchingEnvironment;", "filterText", "", "after", "pageSize", "", "(Lgraphql/schema/DataFetchingEnvironment;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nUserQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/UserQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1619#2:152\n1863#2:153\n1611#2,9:154\n1863#2:163\n1864#2:173\n1620#2:174\n1864#2:176\n1620#2:177\n381#3,3:164\n384#3,4:168\n1#4:167\n1#4:172\n1#4:175\n*S KotlinDebug\n*F\n+ 1 UserQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/UserQuery\n*L\n68#1:152\n68#1:153\n70#1:154,9\n70#1:163\n70#1:173\n70#1:174\n68#1:176\n68#1:177\n79#1:164,3\n79#1:168,4\n70#1:172\n68#1:175\n*E\n"})
public final class UserQuery {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final TenantManager tenantManager;
    public static final int DEFAULT_PAGE_LIMIT = 10;

    @Inject
    public UserQuery(@NotNull CloudBridgeScopes scopes, @NotNull AuthzEngine authzEngine, @NotNull UserManager userManager, @NotNull TenantManager tenantManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        this.scopes = scopes;
        this.authzEngine = authzEngine;
        this.userManager = userManager;
        this.tenantManager = tenantManager;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object getUsersPage(DataFetchingEnvironment var1_1, String var2_2, String var3_3, int var4_4, Continuation<? super List<EdgeDTO<UserDTO>>> $completion) {
        block24: {
            block25: {
                block23: {
                    block22: {
                        block26: {
                            if (!($completion instanceof getUsersPage.1)) ** GOTO lbl-1000
                            var54_6 = $completion;
                            if ((var54_6.label & -2147483648) != 0) {
                                var54_6.label -= -2147483648;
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
                                    int I$0;
                                    boolean Z$0;
                                    /* synthetic */ Object result;
                                    final /* synthetic */ UserQuery this$0;
                                    int label;
                                    {
                                        this.this$0 = this$0;
                                        super($completion);
                                    }

                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object $result) {
                                        this.result = $result;
                                        this.label |= Integer.MIN_VALUE;
                                        return UserQuery.access$getUsersPage(this.this$0, null, null, null, 0, (Continuation)this);
                                    }
                                };
                            }
                            $result = $continuation.result;
                            var55_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            block2 : switch ($continuation.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    ctx = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env);
                                    roleStore = new RoutingContextRoleStore(ctx);
                                    $continuation.L$0 = this;
                                    $continuation.L$1 = filterText;
                                    $continuation.L$2 = after;
                                    $continuation.L$3 = ctx;
                                    $continuation.L$4 = roleStore;
                                    $continuation.I$0 = pageSize;
                                    $continuation.label = 1;
                                    v0 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.VIEW, (RoleStore)((RoleStore)roleStore), (boolean)false, (Continuation)$continuation, (int)4, null);
                                    if (v0 == var55_8) {
                                        return var55_8;
                                    }
                                    ** GOTO lbl34
                                }
                                case 1: {
                                    pageSize = $continuation.I$0;
                                    roleStore = (RoutingContextRoleStore)$continuation.L$4;
                                    ctx = (RoutingContext)$continuation.L$3;
                                    after = (String)$continuation.L$2;
                                    filterText = (String)$continuation.L$1;
                                    this = (UserQuery)$continuation.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = $result;
lbl34:
                                    // 2 sources

                                    currentUserHasPartnerViewPermission = (Boolean)v0;
                                    tenantMap = new LinkedHashMap<K, V>();
                                    userId = UserUtilKt.getUserAccountId((User)ctx.user());
                                    userResults = new ArrayList<E>();
                                    chunkCursor = after;
lbl39:
                                    // 2 sources

                                    while (userResults.size() < pageSize) {
                                        $continuation.L$0 = this;
                                        $continuation.L$1 = filterText;
                                        $continuation.L$2 = roleStore;
                                        $continuation.L$3 = tenantMap;
                                        $continuation.L$4 = userId;
                                        $continuation.L$5 = userResults;
                                        $continuation.L$6 = null;
                                        $continuation.L$7 = null;
                                        $continuation.L$8 = null;
                                        $continuation.L$9 = null;
                                        $continuation.L$10 = null;
                                        $continuation.L$11 = null;
                                        $continuation.L$12 = null;
                                        $continuation.L$13 = null;
                                        $continuation.I$0 = pageSize;
                                        $continuation.Z$0 = currentUserHasPartnerViewPermission;
                                        $continuation.label = 2;
                                        v1 = this.userManager.getAllUsers(filterText, chunkCursor, pageSize, (Continuation)$continuation);
                                        if (v1 == var55_8) {
                                            return var55_8;
                                        }
                                        ** GOTO lbl73
                                    }
                                    break block24;
                                }
                                case 2: {
                                    currentUserHasPartnerViewPermission = $continuation.Z$0;
                                    pageSize = $continuation.I$0;
                                    userResults = (List)$continuation.L$5;
                                    userId = (String)$continuation.L$4;
                                    tenantMap = (Map)$continuation.L$3;
                                    roleStore = (RoutingContextRoleStore)$continuation.L$2;
                                    filterText = (String)$continuation.L$1;
                                    this = (UserQuery)$continuation.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v1 = $result;
lbl73:
                                    // 2 sources

                                    if ((usersChunk = (List)v1).isEmpty()) break block24;
                                    $this$mapNotNullTo$iv = usersChunk;
                                    $i$f$mapNotNullTo = false;
                                    $this$forEach$iv$iv = $this$mapNotNullTo$iv;
                                    $i$f$forEach = false;
                                    var18_21 = $this$forEach$iv$iv.iterator();
lbl79:
                                    // 3 sources

                                    while (var18_21.hasNext()) {
                                        element$iv = element$iv$iv = var18_21.next();
                                        $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv = false;
                                        userEdge = (EdgeDTO)element$iv;
                                        $i$a$-mapNotNullTo-UserQuery$getUsersPage$2 = false;
                                        $this$mapNotNull$iv = ((com.facebook.business.cloudbridge.datamodel.user.User)userEdge.getNode()).getRoles();
                                        $i$f$mapNotNull = false;
                                        var26_29 = $this$mapNotNull$iv;
                                        destination$iv$iv = new ArrayList<E>();
                                        $i$f$mapNotNullTo = false;
                                        $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                                        $i$f$forEach = false;
                                        var31_34 = $this$forEach$iv$iv$iv.iterator();
lbl92:
                                        // 3 sources

                                        while (var31_34.hasNext()) {
                                            element$iv$iv = element$iv$iv$iv = var31_34.next();
                                            $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                                            it = (Role)element$iv$iv;
                                            $i$a$-mapNotNull-UserQuery$getUsersPage$2$visibleRoles$1 = false;
                                            role = Role.Companion.convert(it);
                                            if (role instanceof AgencyRole) {
                                                v2 = currentUserHasPartnerViewPermission ? new RoleDTO(role.getName(), role.getDisplayName(), "Host") : null;
                                                break block22;
                                            }
                                            if (!(role instanceof AdvertiserRole)) break block2;
                                            tenantId = ((AdvertiserRole)role).getTenantId().getId();
                                            $this$getOrPut$iv = tenantMap;
                                            $i$f$getOrPut = false;
                                            value$iv = $this$getOrPut$iv.get(tenantId);
                                            if (value$iv != null) break block2;
                                            $i$a$-getOrPut-UserQuery$getUsersPage$2$visibleRoles$1$tenant$1 = false;
                                            var43_46 = this;
                                            $this$getUsersPage_u24lambda_u243_u24lambda_u242_u24lambda_u241_u24lambda_u240 = (UserQuery)var43_46;
                                            $i$a$-runCatching-UserQuery$getUsersPage$2$visibleRoles$1$tenant$1$1 = false;
                                            $continuation.L$0 = this;
                                            $continuation.L$1 = filterText;
                                            $continuation.L$2 = roleStore;
                                            $continuation.L$3 = tenantMap;
                                            $continuation.L$4 = userId;
                                            $continuation.L$5 = userResults;
                                            $continuation.L$6 = usersChunk;
                                            $continuation.L$7 = var18_21;
                                            $continuation.L$8 = userEdge;
                                            $continuation.L$9 = destination$iv$iv;
                                            $continuation.L$10 = var31_34;
                                            $continuation.L$11 = role;
                                            $continuation.L$12 = tenantId;
                                            $continuation.L$13 = $this$getOrPut$iv;
                                            $continuation.I$0 = pageSize;
                                            $continuation.Z$0 = currentUserHasPartnerViewPermission;
                                            $continuation.label = 3;
                                            v3 = $this$getUsersPage_u24lambda_u243_u24lambda_u242_u24lambda_u241_u24lambda_u240.tenantManager.getTenant(tenantId, (Continuation)$continuation);
                                            ** if (v3 != var55_8) goto lbl134
lbl133:
                                            // 1 sources

                                            return var55_8;
lbl134:
                                            // 1 sources

                                            ** GOTO lbl170
                                        }
                                        break block23;
                                    }
                                    break block25;
                                }
                                case 3: {
                                    $i$f$mapNotNullTo = false;
                                    $i$f$forEach = false;
                                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv = false;
                                    $i$a$-mapNotNullTo-UserQuery$getUsersPage$2 = false;
                                    $i$f$mapNotNull = false;
                                    $i$f$mapNotNullTo = false;
                                    $i$f$forEach = false;
                                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                                    $i$a$-mapNotNull-UserQuery$getUsersPage$2$visibleRoles$1 = false;
                                    $i$f$getOrPut = false;
                                    $i$a$-getOrPut-UserQuery$getUsersPage$2$visibleRoles$1$tenant$1 = false;
                                    $i$a$-runCatching-UserQuery$getUsersPage$2$visibleRoles$1$tenant$1$1 = false;
                                    currentUserHasPartnerViewPermission = $continuation.Z$0;
                                    pageSize = $continuation.I$0;
                                    $this$getOrPut$iv = (Map)$continuation.L$13;
                                    tenantId = (String)$continuation.L$12;
                                    role = (Role)$continuation.L$11;
                                    var31_34 = (Iterator)$continuation.L$10;
                                    destination$iv$iv = (Collection)$continuation.L$9;
                                    userEdge = (EdgeDTO)$continuation.L$8;
                                    var18_21 = (Iterator)$continuation.L$7;
                                    usersChunk = (List)$continuation.L$6;
                                    userResults = (List)$continuation.L$5;
                                    userId = (String)$continuation.L$4;
                                    tenantMap = (Map)$continuation.L$3;
                                    roleStore = (RoutingContextRoleStore)$continuation.L$2;
                                    filterText = (String)$continuation.L$1;
                                    this = (UserQuery)$continuation.L$0;
                                    try {
                                        ResultKt.throwOnFailure((Object)$result);
                                        v3 = $result;
lbl170:
                                        // 2 sources

                                        var44_47 = Result.constructor-impl((Object)((Tenant)v3));
                                    }
                                    catch (Throwable var45_49) {
                                        var44_47 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var45_49));
                                    }
                                    var43_46 = var44_47;
                                    answer$iv = (Tenant)(Result.isFailure-impl((Object)var43_46) ? null : var43_46);
                                    $this$getOrPut$iv.put(tenantId, answer$iv);
                                    v4 /* !! */  = answer$iv;
                                    break block26;
                                }
                            }
                            v4 /* !! */  = value$iv;
                        }
                        if ((tenant = v4 /* !! */ ) == null) ** GOTO lbl-1000
                        $continuation.L$0 = this;
                        $continuation.L$1 = filterText;
                        $continuation.L$2 = roleStore;
                        $continuation.L$3 = tenantMap;
                        $continuation.L$4 = userId;
                        $continuation.L$5 = userResults;
                        $continuation.L$6 = usersChunk;
                        $continuation.L$7 = var18_21;
                        $continuation.L$8 = userEdge;
                        $continuation.L$9 = destination$iv$iv;
                        $continuation.L$10 = var31_34;
                        $continuation.L$11 = role;
                        $continuation.L$12 = tenant;
                        $continuation.L$13 = null;
                        $continuation.I$0 = pageSize;
                        $continuation.Z$0 = currentUserHasPartnerViewPermission;
                        $continuation.label = 4;
                        v5 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.VIEW, (String)tenantId, (RoleStore)((RoleStore)roleStore), (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                        if (v5 == var55_8) {
                            return var55_8;
                        }
                        ** GOTO lbl233
                        {
                            case 4: {
                                $i$f$mapNotNullTo = false;
                                $i$f$forEach = false;
                                $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv = false;
                                $i$a$-mapNotNullTo-UserQuery$getUsersPage$2 = false;
                                $i$f$mapNotNull = false;
                                $i$f$mapNotNullTo = false;
                                $i$f$forEach = false;
                                $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                                $i$a$-mapNotNull-UserQuery$getUsersPage$2$visibleRoles$1 = false;
                                currentUserHasPartnerViewPermission = $continuation.Z$0;
                                pageSize = $continuation.I$0;
                                tenant = (Tenant)$continuation.L$12;
                                role = (Role)$continuation.L$11;
                                var31_34 = (Iterator<T>)$continuation.L$10;
                                destination$iv$iv = (Collection)$continuation.L$9;
                                userEdge = (EdgeDTO)$continuation.L$8;
                                var18_21 = (Iterator)$continuation.L$7;
                                usersChunk = (List)$continuation.L$6;
                                userResults = (List)$continuation.L$5;
                                userId = (String)$continuation.L$4;
                                tenantMap = (Map)$continuation.L$3;
                                roleStore = (RoutingContextRoleStore)$continuation.L$2;
                                filterText = (String)$continuation.L$1;
                                this = (UserQuery)$continuation.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v5 = $result;
lbl233:
                                // 2 sources

                                if (((Boolean)v5).booleanValue()) {
                                    v2 = new RoleDTO(role.getName(), role.getDisplayName(), tenant.getName());
                                } else lbl-1000:
                                // 2 sources

                                {
                                    v2 = null;
                                }
                                break block22;
                            }
                        }
                        v2 = null;
                    }
                    if (v2 == null) ** GOTO lbl92
                    it$iv$iv = v2;
                    $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                    destination$iv$iv.add(it$iv$iv);
                    ** GOTO lbl92
                }
                visibleRoles = (List)destination$iv$iv;
                if ((visibleRoles.isEmpty() ? null : new EdgeDTO((Object)new UserDTO(((com.facebook.business.cloudbridge.datamodel.user.User)userEdge.getNode()).getId(), ((com.facebook.business.cloudbridge.datamodel.user.User)userEdge.getNode()).getEmail(), ((com.facebook.business.cloudbridge.datamodel.user.User)userEdge.getNode()).getStatus().getType(), visibleRoles, null, Intrinsics.areEqual((Object)userId, (Object)((com.facebook.business.cloudbridge.datamodel.user.User)userEdge.getNode()).getId()), true), userEdge.getCursor())) == null) ** GOTO lbl79
                it$iv = it$iv;
                $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv = false;
                ((Collection)userResults).add(it$iv);
                ** GOTO lbl79
            }
            (Collection)userResults;
            if (usersChunk.size() < pageSize) break block24;
            v6 = (EdgeDTO)CollectionsKt.lastOrNull((List)usersChunk);
            chunkCursor = v6 != null ? v6.getCursor() : null;
            ** GOTO lbl39
        }
        return CollectionsKt.take((Iterable)userResults, (int)pageSize);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<ConnectionDTO<UserDTO>>> getAllUsers() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super ConnectionDTO<UserDTO>>, Object>(this, null){
            int I$0;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UserQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                var11_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputMap = (Map)v0;
                        v1 /* !! */  = inputMap.get("filterText");
                        if (v1 /* !! */  == null) {
                            v1 /* !! */  = "";
                        }
                        filterText = (String)v1 /* !! */ ;
                        v2 = env.getArguments();
                        Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"getArguments(...)");
                        paginationInput = PaginationInput.Companion.fromMap(v2);
                        after = paginationInput.getAfter();
                        v3 = paginationInput.getFirst();
                        pageSize = v3 != null ? v3 : 10;
                        this.L$0 = after;
                        this.I$0 = pageSize;
                        this.label = 1;
                        v4 = UserQuery.access$getUsersPage(this.this$0, env, filterText, after, pageSize + 1, (Continuation)this);
                        if (v4 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl31
                    }
                    case 1: {
                        pageSize = this.I$0;
                        after = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl31:
                        // 2 sources

                        page = (List)v4;
                        pageToReturn = CollectionsKt.take((Iterable)page, (int)pageSize);
                        v5 = (EdgeDTO)CollectionsKt.firstOrNull((List)pageToReturn);
                        v6 = (EdgeDTO)CollectionsKt.lastOrNull((List)pageToReturn);
                        pageInfo = new PageInfoDTO(after != null, page.size() == pageSize + 1, v5 != null ? v5.getCursor() : null, v6 != null ? v6.getCursor() : null);
                        return new ConnectionDTO(pageToReturn, pageInfo);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super ConnectionDTO<UserDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ Object access$getUsersPage(UserQuery $this, DataFetchingEnvironment env, String filterText, String after, int pageSize, Continuation $completion) {
        return $this.getUsersPage(env, filterText, after, pageSize, (Continuation<? super List<EdgeDTO<UserDTO>>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/UserQuery$Companion;", "", "()V", "DEFAULT_PAGE_LIMIT", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

