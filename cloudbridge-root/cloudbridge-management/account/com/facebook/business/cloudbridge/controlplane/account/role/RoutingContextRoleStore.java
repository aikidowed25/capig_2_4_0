/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodel.role.AgencyRole
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.role;

import com.facebook.business.cloudbridge.controlplane.account.client.CbRole;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt;
import com.facebook.business.cloudbridge.datamodel.role.AgencyRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import io.vertx.ext.web.RoutingContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J,\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/role/RoutingContextRoleStore;", "Lcom/facebook/business/cloudbridge/controlplane/account/role/RoleStore;", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;)V", "getRoles", "", "", "accountManager", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "headlessClientManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;", "allowMetaAccess", "", "(Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@SourceDebugExtension(value={"SMAP\nRoutingContextRoleStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoutingContextRoleStore.kt\ncom/facebook/business/cloudbridge/controlplane/account/role/RoutingContextRoleStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n1#2:52\n1557#3:53\n1628#3,3:54\n*S KotlinDebug\n*F\n+ 1 RoutingContextRoleStore.kt\ncom/facebook/business/cloudbridge/controlplane/account/role/RoutingContextRoleStore\n*L\n43#1:53\n43#1:54,3\n*E\n"})
public final class RoutingContextRoleStore
implements RoleStore {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final RoutingContext ctx;
    @NotNull
    private static final String AUTHORIZATION_HEADER = "Authorization";

    public RoutingContextRoleStore(@NotNull RoutingContext ctx) {
        Intrinsics.checkNotNullParameter((Object)ctx, (String)"ctx");
        this.ctx = ctx;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getRoles(@NotNull AccountManagementService var1_1, @NotNull HeadlessClientManagementService var2_2, boolean var3_3, @NotNull Continuation<? super Set<String>> $completion) {
        block17: {
            block18: {
                if (!($completion instanceof getRoles.1)) ** GOTO lbl-1000
                var19_5 = $completion;
                if ((var19_5.label & -2147483648) != 0) {
                    var19_5.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        Object L$0;
                        boolean Z$0;
                        /* synthetic */ Object result;
                        final /* synthetic */ RoutingContextRoleStore this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.getRoles(null, null, false, (Continuation<? super Set<String>>)((Continuation)this));
                        }
                    };
                }
                $result = $continuation.result;
                var20_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        roleSet = (Set)this.ctx.get("role_list_key", null);
                        if (this.ctx.user() != null) break;
                        v0 = authorizationHeader = this.ctx.request().getHeader("Authorization");
                        if (v0 != null) {
                            v1 = v0.substring(7);
                            v2 = v1;
                            Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"substring(...)");
                        } else {
                            v2 = null;
                        }
                        if ((v3 = (accessToken = v2)) == null) ** GOTO lbl41
                        it = v3;
                        $i$a$-let-RoutingContextRoleStore$getRoles$roles$1 = false;
                        $continuation.L$0 = this;
                        $continuation.Z$0 = allowMetaAccess;
                        $continuation.label = 1;
                        v4 = headlessClientManagementService.getRolesFromToken((String)it, (Continuation<? super Set<String>>)$continuation);
                        if (v4 == var20_7) {
                            return var20_7;
                        }
                        ** GOTO lbl37
                    }
                    case 1: {
                        $i$a$-let-RoutingContextRoleStore$getRoles$roles$1 = false;
                        allowMetaAccess = $continuation.Z$0;
                        this = (RoutingContextRoleStore)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl37:
                        // 2 sources

                        v5 = (Set)v4;
                        v3 = v5;
                        if (v5 != null) ** GOTO lbl42
lbl41:
                        // 2 sources

                        v3 = roles = SetsKt.emptySet();
lbl42:
                        // 2 sources

                        if (allowMetaAccess && roles.contains(CbRole.META_HEADLESS_CLIENT.getRoleName())) {
                            var9_20 = new String[]{AgencyRole.Companion.buildAgencyRoleName(RoleAction.VIEW), AgencyRole.Companion.buildAgencyRoleName(RoleAction.MANAGE), AgencyRole.Companion.buildAgencyRoleName(RoleAction.ADMIN)};
                            roles = SetsKt.plus((Set)roles, (Iterable)SetsKt.setOf((Object[])var9_20));
                        }
                        this.ctx.put("role_list_key", (Object)roles);
                        v6 = roles;
                        break block17;
                    }
                }
                if (roleSet != null) break block18;
                userId = UserUtilKt.getUserAccountId(this.ctx.user());
                $continuation.L$0 = this;
                $continuation.label = 2;
                v7 = accountManager.getAllRolesForUser(userId, (Continuation<? super List<? extends Role>>)$continuation);
                if (v7 == var20_7) {
                    return var20_7;
                }
                ** GOTO lbl61
                {
                    case 2: {
                        this = (RoutingContextRoleStore)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl61:
                        // 2 sources

                        $this$map$iv = (Iterable)v7;
                        $i$f$map = false;
                        var10_22 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            var15_25 = (Role)item$iv$iv;
                            var17_27 = destination$iv$iv;
                            $i$a$-map-RoutingContextRoleStore$getRoles$roles$2 = false;
                            var17_27.add(r.getName());
                        }
                        roles = CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
                        this.ctx.put("role_list_key", (Object)roles);
                        v6 = roles;
                        break block17;
                    }
                }
            }
            v6 = roleSet;
        }
        return v6;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/role/RoutingContextRoleStore$Companion;", "", "()V", "AUTHORIZATION_HEADER", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

