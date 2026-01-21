/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.ConnectionDTO
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageUtils
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantUsage
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.execution.DataFetcherResult
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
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
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageUtils;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantUsage;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantUsageByTrafficDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantUsageDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsQuery;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.execution.DataFetcherResult;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00020\u0001:\u0001\u001cB'\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ%\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J0\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0019J\"\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0018\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/common/ConnectionDTO;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantDTO;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "tenantUsageUtils", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantUsageUtils;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantUsageUtils;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getTenantDTO", "tenant", "Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "roleStore", "Lcom/facebook/business/cloudbridge/controlplane/account/role/RoleStore;", "env", "(Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;Lcom/facebook/business/cloudbridge/controlplane/account/role/RoleStore;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lgraphql/schema/DataFetchingEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenants", "(Lgraphql/schema/DataFetchingEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTenantsQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TenantsQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,165:1\n1611#2,9:166\n1863#2:175\n1864#2:177\n1620#2:178\n1#3:176\n*S KotlinDebug\n*F\n+ 1 TenantsQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsQuery\n*L\n58#1:166,9\n58#1:175\n58#1:177\n58#1:178\n58#1:176\n*E\n"})
public final class TenantsQuery
implements DataFetcher<CompletionStage<DataFetcherResult<ConnectionDTO<TenantDTO>>>> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final TenantUsageUtils tenantUsageUtils;
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final DataFetcher<CompletionStage<DataFetcherResult<ConnectionDTO<TenantDTO>>>> fetcher;
    public static final int defaultLimit = 50;

    @Inject
    public TenantsQuery(@NotNull TenantManager tenantManager, @NotNull TenantUsageUtils tenantUsageUtils, @NotNull AuthzEngine authzEngine, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)tenantUsageUtils, (String)"tenantUsageUtils");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.tenantManager = tenantManager;
        this.tenantUsageUtils = tenantUsageUtils;
        this.authzEngine = authzEngine;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<ConnectionDTO<TenantDTO>>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ TenantsQuery this$0;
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
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        this.label = 1;
                        Object object3 = TenantsQuery.access$getTenants(this.this$0, env, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<ConnectionDTO<TenantDTO>>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Exception decompiling
     */
    private final Object getTenants(DataFetchingEnvironment var1_1, Continuation<? super DataFetcherResult<ConnectionDTO<TenantDTO>>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 11[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getTenantDTO(@NotNull Tenant var1_1, @NotNull RoleStore var2_2, @NotNull AuthzEngine var3_3, @NotNull DataFetchingEnvironment var4_4, @NotNull Continuation<? super TenantDTO> $completion) {
        block17: {
            if (!($completion instanceof getTenantDTO.1)) ** GOTO lbl-1000
            var30_6 = $completion;
            if ((var30_6.label & -2147483648) != 0) {
                var30_6.label -= -2147483648;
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
                    int I$0;
                    boolean Z$0;
                    boolean Z$1;
                    boolean Z$2;
                    /* synthetic */ Object result;
                    final /* synthetic */ TenantsQuery this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.getTenantDTO(null, null, null, null, (Continuation<? super TenantDTO>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var49_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    shouldFetchTenantUsage = env.getSelectionSet().contains("edges/node/tenantUsage");
                    if (!shouldFetchTenantUsage) break;
                    $continuation.L$0 = tenant;
                    $continuation.L$1 = roleStore;
                    $continuation.L$2 = authzEngine;
                    $continuation.label = 1;
                    v0 = this.tenantUsageUtils.getTenantUsage(tenant.getId(), (Continuation)$continuation);
                    if (v0 == var49_8) {
                        return var49_8;
                    }
                    ** GOTO lbl28
                }
                case 1: {
                    authzEngine = (AuthzEngine)$continuation.L$2;
                    roleStore = (RoleStore)$continuation.L$1;
                    tenant = (Tenant)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl28:
                    // 2 sources

                    v1 = (TenantUsage)v0;
                    break block17;
                }
            }
            v1 = null;
        }
        tenantUsage = v1;
        v2 = tenant.getId();
        v3 = tenant.getName();
        v4 = tenant.getStatus().status;
        v5 = tenant.getCanPartnerManage();
        v6 = null;
        v7 = null;
        v8 = tenantUsage;
        if (v8 != null) {
            var8_11 = v8;
            var24_12 = v7;
            var23_13 = v6;
            var22_14 = v5;
            var21_15 = v4;
            var20_16 = v3;
            var19_17 = v2;
            $i$a$-let-TenantsQuery$getTenantDTO$2 = false;
            v9 = t.getTotalPixels();
            v10 = t.getTotalPipelines();
            v11 = t.getPixelIds();
            v12 = t.getTotalActivePixels();
            v13 = t.getTotalActivePipelines();
            v14 = t.getTotalInactivePixels();
            v15 = t.getTenantUsageByTraffic();
            if (v15 != null) {
                var10_19 = v15;
                var11_20 = v14;
                var12_21 = v13;
                var13_22 = v12;
                var14_23 = v11;
                var15_24 = v10;
                var16_25 = v9;
                $i$a$-let-TenantsQuery$getTenantDTO$2$1 = false;
                var18_27 = new TenantUsageByTrafficDTO(tt.getTotalPixelsWithTraffic(), tt.getTotalEventsReceived(), tt.getPublishError(), tt.getDurationInHours(), String.valueOf(tt.getLastUpdatedAt()));
                v9 = var16_25;
                v10 = var15_24;
                v11 = var14_23;
                v12 = var13_22;
                v13 = var12_21;
                v14 = var11_20;
                v16 = var18_27;
            } else {
                v16 = null;
            }
            var31_28 = t.isSubdomainSetup();
            var32_29 = v16;
            var33_30 = v14;
            var34_31 = v13;
            var35_32 = v12;
            var36_33 = v11;
            var37_34 = v10;
            var38_35 = v9;
            var25_36 = new TenantUsageDTO(var38_35, var37_34, var36_33, var35_32, var34_31, var33_30, var32_29, var31_28 != false);
            v2 = var19_17;
            v3 = var20_16;
            v4 = var21_15;
            v5 = var22_14;
            v6 = var23_13;
            v7 = var24_12;
            v17 = var25_36;
        } else {
            v17 = null;
        }
        var25_36 = v17;
        var24_12 = v7;
        var23_13 = v6;
        var22_14 = v5;
        var21_15 = v4;
        var20_16 = v3;
        var19_17 = v2;
        $continuation.L$0 = tenant;
        $continuation.L$1 = roleStore;
        $continuation.L$2 = authzEngine;
        $continuation.L$3 = var19_17;
        $continuation.L$4 = var20_16;
        $continuation.L$5 = var25_36;
        $continuation.I$0 = var21_15;
        $continuation.Z$0 = var22_14;
        $continuation.label = 2;
        v18 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)authzEngine, (RoleAction)RoleAction.MANAGE, (String)tenant.getId(), (RoleStore)roleStore, (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
        if (v18 == var49_8) {
            return var49_8;
        }
        ** GOTO lbl129
        {
            case 2: {
                var22_14 = $continuation.Z$0;
                var21_15 = $continuation.I$0;
                var25_36 = (TenantUsageDTO)$continuation.L$5;
                var24_12 = null;
                var23_13 = null;
                var20_16 = (String)$continuation.L$4;
                var19_17 = (String)$continuation.L$3;
                authzEngine = (AuthzEngine)$continuation.L$2;
                roleStore = (RoleStore)$continuation.L$1;
                tenant = (Tenant)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v18 = $result;
lbl129:
                // 2 sources

                var26_37 = v18;
                var26_38 = (Boolean)var26_37;
                $continuation.L$0 = tenant;
                $continuation.L$1 = roleStore;
                $continuation.L$2 = authzEngine;
                $continuation.L$3 = var19_17;
                $continuation.L$4 = var20_16;
                $continuation.L$5 = var25_36;
                $continuation.I$0 = var21_15;
                $continuation.Z$0 = var22_14;
                $continuation.Z$1 = var26_38;
                $continuation.label = 3;
                v19 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)authzEngine, (RoleAction)RoleAction.VIEW, (String)tenant.getId(), (RoleStore)roleStore, (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                if (v19 == var49_8) {
                    return var49_8;
                }
                ** GOTO lbl159
            }
            case 3: {
                var26_38 = $continuation.Z$1;
                var22_14 = $continuation.Z$0;
                var21_15 = $continuation.I$0;
                var25_36 = (TenantUsageDTO)$continuation.L$5;
                var24_12 = null;
                var23_13 = null;
                var20_16 = (String)$continuation.L$4;
                var19_17 = (String)$continuation.L$3;
                authzEngine = (AuthzEngine)$continuation.L$2;
                roleStore = (RoleStore)$continuation.L$1;
                tenant = (Tenant)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v19 = $result;
lbl159:
                // 2 sources

                var27_39 = v19;
                var27_40 = (Boolean)var27_39;
                $continuation.L$0 = var19_17;
                $continuation.L$1 = var20_16;
                $continuation.L$2 = var25_36;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.I$0 = var21_15;
                $continuation.Z$0 = var22_14;
                $continuation.Z$1 = var26_38;
                $continuation.Z$2 = var27_40;
                $continuation.label = 4;
                v20 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)var3_3, (RoleAction)RoleAction.ADMIN, (String)tenant.getId(), (RoleStore)var2_2, (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                if (v20 == var49_8) {
                    return var49_8;
                }
                ** GOTO lbl188
            }
            case 4: {
                var27_40 = $continuation.Z$2;
                var26_38 = $continuation.Z$1;
                var22_14 = $continuation.Z$0;
                var21_15 = $continuation.I$0;
                var25_36 = (TenantUsageDTO)$continuation.L$2;
                var24_12 = null;
                var23_13 = null;
                var20_16 = (String)$continuation.L$1;
                var19_17 = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v20 = $result;
lbl188:
                // 2 sources

                var28_41 = v20;
                var39_42 = (Boolean)var28_41;
                var40_43 = var27_40;
                var41_44 = var26_38;
                var42_45 = var25_36;
                var43_46 = var24_12;
                var44_47 = var23_13;
                var45_48 = var22_14;
                var46_49 = var21_15;
                var47_50 = var20_16;
                var48_51 = var19_17;
                return new TenantDTO(var48_51, var47_50, var46_49, var45_48 != false, var44_47, var43_46, var42_45, var41_44 != false, var40_43 != false, var39_42 != false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<DataFetcherResult<ConnectionDTO<TenantDTO>>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$getTenants(TenantsQuery $this, DataFetchingEnvironment env, Continuation $completion) {
        return $this.getTenants(env, (Continuation<? super DataFetcherResult<ConnectionDTO<TenantDTO>>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantsQuery$Companion;", "", "()V", "defaultLimit", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

