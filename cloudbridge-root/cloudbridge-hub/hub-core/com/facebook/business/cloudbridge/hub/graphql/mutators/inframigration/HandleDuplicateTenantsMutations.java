/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.AccountMigrationAction
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.HandleDuplicateTenantsResultDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantDuplicateMigrationAction;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.AccountMigrationAction;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\nH\u0002J\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/HandleDuplicateTenantsMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "authManager", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;", "infraTenantPreMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;)V", "getDuplicateTenantMigrationStatusList", "", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantDuplicateMigrationAction;", "tenantsDuplicateHandleRawList", "handleDuplicateTenants", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/HandleDuplicateTenantsResultDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nHandleDuplicateTenantsMutations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandleDuplicateTenantsMutations.kt\ncom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/HandleDuplicateTenantsMutations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n1557#2:52\n1628#2,3:53\n*S KotlinDebug\n*F\n+ 1 HandleDuplicateTenantsMutations.kt\ncom/facebook/business/cloudbridge/hub/graphql/mutators/inframigration/HandleDuplicateTenantsMutations\n*L\n42#1:52\n42#1:53,3\n*E\n"})
public final class HandleDuplicateTenantsMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AuthManager authManager;
    @NotNull
    private final InfraTenantPreMigrationService infraTenantPreMigrationService;

    @Inject
    public HandleDuplicateTenantsMutations(@NotNull CloudBridgeScopes scopes, @NotNull AuthManager authManager, @NotNull InfraTenantPreMigrationService infraTenantPreMigrationService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)authManager, (String)"authManager");
        Intrinsics.checkNotNullParameter((Object)infraTenantPreMigrationService, (String)"infraTenantPreMigrationService");
        this.scopes = scopes;
        this.authManager = authManager;
        this.infraTenantPreMigrationService = infraTenantPreMigrationService;
    }

    @NotNull
    public final DataFetcher<CompletionStage<HandleDuplicateTenantsResultDTO>> handleDuplicateTenants() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super HandleDuplicateTenantsResultDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ HandleDuplicateTenantsMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        this.L$0 = env;
                        this.label = 1;
                        v0 = AuthManager.isAuthOnPartner$default((AuthManager)HandleDuplicateTenantsMutations.access$getAuthManager$p(this.this$0), (RoleAction)RoleAction.ADMIN, (DataFetchingEnvironment)env, (boolean)false, (Continuation)((Continuation)this), (int)4, null);
                        if (v0 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl17
                    }
                    case 1: {
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl17:
                        // 3 sources

                        v1 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v1);
                        inputMap = (Map)v1;
                        v2 = inputMap.get("migrationId");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        migrationId = (String)v2;
                        var6_7 = inputMap.get("tenantsDuplicateMigrationAction");
                        Intrinsics.checkNotNull(var6_7, (String)"null cannot be cast to non-null type kotlin.collections.List<*>");
                        tenantsDuplicateMigrationActionRawList = (List)var6_7;
                        this.L$0 = null;
                        this.label = 2;
                        v3 = HandleDuplicateTenantsMutations.access$getInfraTenantPreMigrationService$p(this.this$0).handleUserSelectedDuplicateTenants(migrationId, HandleDuplicateTenantsMutations.access$getDuplicateTenantMigrationStatusList(this.this$0, tenantsDuplicateMigrationActionRawList), (Continuation<? super Unit>)((Continuation)this));
                        ** if (v3 != var7_2) goto lbl32
lbl31:
                        // 1 sources

                        return var7_2;
lbl32:
                        // 1 sources

                        ** GOTO lbl38
                    }
                    case 2: {
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v3 = $result;
lbl38:
                            // 2 sources

                            var3_4 = new HandleDuplicateTenantsResultDTO(true);
                        }
                        catch (Exception var4_6) {
                            var3_4 = new HandleDuplicateTenantsResultDTO(false);
                        }
                        return var3_4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super HandleDuplicateTenantsResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * WARNING - void declaration
     */
    private final List<TenantDuplicateMigrationAction> getDuplicateTenantMigrationStatusList(List<?> tenantsDuplicateHandleRawList) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = tenantsDuplicateHandleRawList;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        Iterator iterator = $this$mapTo$iv$iv.iterator();
        while (iterator.hasNext()) {
            AccountMigrationAction accountMigrationStatus;
            void it;
            Object item$iv$iv;
            Object t = item$iv$iv = iterator.next();
            Collection collection = destination$iv$iv;
            boolean bl = false;
            Intrinsics.checkNotNull((Object)it, (String)"null cannot be cast to non-null type java.util.HashMap<*, *>{ kotlin.collections.TypeAliasesKt.HashMap<*, *> }");
            HashMap data2 = (HashMap)it;
            Object v = ((Map)data2).get("tenantId");
            Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
            String tenantId = (String)v;
            Object v2 = ((Map)data2).get("accountMigrationAction");
            Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
            AccountMigrationAction accountMigrationAction = accountMigrationStatus = AccountMigrationAction.Companion.from((String)v2);
            Intrinsics.checkNotNull((Object)accountMigrationAction);
            collection.add(new TenantDuplicateMigrationAction(tenantId, accountMigrationAction));
        }
        return (List)destination$iv$iv;
    }

    public static final /* synthetic */ AuthManager access$getAuthManager$p(HandleDuplicateTenantsMutations $this) {
        return $this.authManager;
    }

    public static final /* synthetic */ InfraTenantPreMigrationService access$getInfraTenantPreMigrationService$p(HandleDuplicateTenantsMutations $this) {
        return $this.infraTenantPreMigrationService;
    }

    public static final /* synthetic */ List access$getDuplicateTenantMigrationStatusList(HandleDuplicateTenantsMutations $this, List tenantsDuplicateHandleRawList) {
        return $this.getDuplicateTenantMigrationStatusList(tenantsDuplicateHandleRawList);
    }
}

