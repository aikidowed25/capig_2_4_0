/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao
 *  com.facebook.business.cloudbridge.datamodel.role.AgencyRole
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSMTPConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.execution.DataFetcherResult
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao;
import com.facebook.business.cloudbridge.datamodel.role.AgencyRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.graphql.data.account.PartnerDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.PartnerSMTPDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.RoleDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.SMTPStatusDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.SignalsGatewayPluginDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TwoFactorAuthenticationDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.PartnerQuery;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSMTPConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.execution.DataFetcherResult;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ,2\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001:\u0001,BW\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u00a2\u0006\u0002\u0010\u0019J\u001f\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0002J\u000e\u0010!\u001a\u00020\"H\u0082@\u00a2\u0006\u0002\u0010#J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010%\u001a\u00020 H\u0082@\u00a2\u0006\u0002\u0010&J\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0082@\u00a2\u0006\u0002\u0010#J\u000e\u0010*\u001a\u00020+H\u0082@\u00a2\u0006\u0002\u0010#R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/PartnerQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerDTO;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "smtpEmailService", "Lcom/facebook/business/cloudbridge/email/SMTPEmailService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "partnerUsageDbDao", "Lcom/facebook/business/cloudbridge/dao/partner/PartnerUsageDbDao;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/email/SMTPEmailService;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/dao/partner/PartnerUsageDbDao;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "PARTNER_INTEGRATION_PLUGIN", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SignalsGatewayPluginDTO;", "UNCONFIGURED_GATEWAY_PLUGIN", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "get2FAConfiguration", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TwoFactorAuthenticationDTO;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPartnerDTO", "env", "(Lgraphql/schema/DataFetchingEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRoles", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/RoleDTO;", "getSMTPConfiguration", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerSMTPDTO;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPartnerQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/PartnerQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,279:1\n1557#2:280\n1628#2,2:281\n1557#2:283\n1628#2,3:284\n774#2:287\n865#2,2:288\n1557#2:290\n1628#2,3:291\n1630#2:294\n1755#2,3:298\n1755#2,3:301\n1557#2:304\n1628#2,3:305\n216#3,2:295\n1#4:297\n*S KotlinDebug\n*F\n+ 1 PartnerQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/account/PartnerQuery\n*L\n91#1:280\n91#1:281,2\n95#1:283\n95#1:284,3\n96#1:287\n96#1:288,2\n108#1:290\n108#1:291,3\n91#1:294\n171#1:298,3\n180#1:301,3\n221#1:304\n221#1:305,3\n148#1:295,2\n*E\n"})
public final class PartnerQuery
implements DataFetcher<CompletionStage<DataFetcherResult<PartnerDTO>>> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final SMTPEmailService smtpEmailService;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final PartnerUsageDbDao partnerUsageDbDao;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final SignalsGatewayPluginDTO UNCONFIGURED_GATEWAY_PLUGIN;
    @NotNull
    private final SignalsGatewayPluginDTO PARTNER_INTEGRATION_PLUGIN;
    @NotNull
    private final DataFetcher<CompletionStage<DataFetcherResult<PartnerDTO>>> fetcher;
    @NotNull
    public static final String PARTNER_ID = "capig-partner-id";

    @Inject
    public PartnerQuery(@NotNull TenantManager tenantManager, @NotNull UserManager userManager, @NotNull AuthzEngine authzEngine, @NotNull ConfigDao configDao, @NotNull SMTPEmailService smtpEmailService, @NotNull ClusterMetadata clusterMetadata, @NotNull PartnerUsageDbDao partnerUsageDbDao, @NotNull CloudBridgeScopes scopes, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)smtpEmailService, (String)"smtpEmailService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)partnerUsageDbDao, (String)"partnerUsageDbDao");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        this.tenantManager = tenantManager;
        this.userManager = userManager;
        this.authzEngine = authzEngine;
        this.configDao = configDao;
        this.smtpEmailService = smtpEmailService;
        this.clusterMetadata = clusterMetadata;
        this.partnerUsageDbDao = partnerUsageDbDao;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.flags = flags;
        this.UNCONFIGURED_GATEWAY_PLUGIN = new SignalsGatewayPluginDTO("META_CAPI_PLUGIN", false, null, 4, null);
        this.PARTNER_INTEGRATION_PLUGIN = new SignalsGatewayPluginDTO("PARTNER_INTEGRATION_PLUGIN", true, null, 4, null);
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<PartnerDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerQuery this$0;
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
                        Object object3 = PartnerQuery.access$getPartnerDTO(this.this$0, env, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<PartnerDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Exception decompiling
     */
    private final Object getPartnerDTO(DataFetchingEnvironment var1_1, Continuation<? super DataFetcherResult<PartnerDTO>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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
    private final Object getRoles(Continuation<? super List<RoleDTO>> $completion) {
        if (!($completion instanceof getRoles.1)) ** GOTO lbl-1000
        var22_2 = $completion;
        if ((var22_2.label & -2147483648) != 0) {
            var22_2.label -= -2147483648;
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
                final /* synthetic */ PartnerQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerQuery.access$getRoles(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var26_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                viewRoleName = AgencyRole.Companion.buildAgencyRoleName(RoleAction.VIEW);
                manageRoleName = AgencyRole.Companion.buildAgencyRoleName(RoleAction.MANAGE);
                adminRoleName = AgencyRole.Companion.buildAgencyRoleName(RoleAction.ADMIN);
                var5_8 = new String[]{viewRoleName, manageRoleName, adminRoleName};
                $this$map$iv = CollectionsKt.listOf((Object[])var5_8);
                $i$f$map = false;
                var7_10 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var10_13 = $this$mapTo$iv$iv.iterator();
lbl22:
                // 2 sources

                while (var10_13.hasNext()) {
                    item$iv$iv = var10_13.next();
                    var12_15 = (String)item$iv$iv;
                    var20_23 = destination$iv$iv;
                    $i$a$-map-PartnerQuery$getRoles$2 = false;
                    var14_17 = Role.Companion.convert(new Role((String)name));
                    Intrinsics.checkNotNull((Object)var14_17, (String)"null cannot be cast to non-null type com.facebook.business.cloudbridge.datamodel.role.AgencyRole");
                    role = (AgencyRole)var14_17;
                    tenantId = role.getTenantId();
                    var16_19 = tenantId;
                    if (!(var16_19 == null || StringsKt.isBlank((CharSequence)var16_19) != false)) ** GOTO lbl35
                    v0 = new RoleDTO(role.getName(), role.getDisplayName(), "Host");
                    ** GOTO lbl67
lbl35:
                    // 1 sources

                    var17_20 = role.getDisplayName();
                    var18_21 = role.getName();
                    $continuation.L$0 = this;
                    $continuation.L$1 = destination$iv$iv;
                    $continuation.L$2 = var10_13;
                    $continuation.L$3 = var17_20;
                    $continuation.L$4 = var18_21;
                    $continuation.L$5 = var20_23;
                    $continuation.label = 1;
                    v1 = this.tenantManager.getTenant(tenantId, (Continuation)$continuation);
                    if (v1 == var26_4) {
                        return var26_4;
                    }
                    ** GOTO lbl61
                }
                break;
            }
            case 1: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-PartnerQuery$getRoles$2 = false;
                var20_23 = (Collection)$continuation.L$5;
                var18_21 = (String)$continuation.L$4;
                var17_20 = (String)$continuation.L$3;
                var10_13 = (Iterator<T>)$continuation.L$2;
                destination$iv$iv = (Collection)$continuation.L$1;
                this = (PartnerQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl61:
                // 2 sources

                var19_22 = v1;
                var23_24 = ((Tenant)var19_22).getName();
                var24_25 = var17_20;
                var25_26 = var18_21;
                v0 = new RoleDTO(var25_26, var24_25, var23_24);
lbl67:
                // 2 sources

                var20_23.add(v0);
                ** GOTO lbl22
            }
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getSMTPConfiguration(Continuation<? super PartnerSMTPDTO> $completion) {
        if (!($completion instanceof getSMTPConfiguration.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ PartnerQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerQuery.access$getSMTPConfiguration(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (PartnerQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                partnerConfig = (PartnerConfig)v0;
                $continuation.L$0 = partnerConfig;
                $continuation.label = 2;
                v1 = this.smtpEmailService.getSMTPConfiguration((Continuation)$continuation);
                if (v1 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl33
            }
            case 2: {
                partnerConfig = (PartnerConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                v2 = smtpConfig = (PartnerSMTPConfig)v1;
                v3 = smtpConfig;
                v4 = smtpConfig;
                v5 = smtpConfig;
                v6 = smtpConfig;
                v7 = smtpConfig;
                v8 = smtpConfig;
                v9 = smtpConfig;
                v10 = smtpConfig;
                return new PartnerSMTPDTO("SMTPConfigurationID", v2 != null ? v2.getHost() : null, v3 != null ? v3.getPort() : null, v4 != null ? v4.getFromDisplayName() : null, v5 != null ? v5.getFrom() : null, v6 != null ? v6.getSsl() : false, v7 != null ? v7.getStarttls() : false, v8 != null ? v8.getAuth() : false, v9 != null ? v9.getUser() : null, v10 != null ? v10.getPassword() : null, new SMTPStatusDTO("SMTPEnableStatus", partnerConfig.getSmtpEnabled()));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object get2FAConfiguration(Continuation<? super TwoFactorAuthenticationDTO> $completion) {
        if (!($completion instanceof get2FAConfiguration.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ PartnerQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerQuery.access$get2FAConfiguration(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                partnerConfig = (PartnerConfig)v0;
                return new TwoFactorAuthenticationDTO("TwoFactorAuthenticationConfigurationID", partnerConfig.getTwoFactorAuthenticationEnabled());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<DataFetcherResult<PartnerDTO>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$getPartnerDTO(PartnerQuery $this, DataFetchingEnvironment env, Continuation $completion) {
        return $this.getPartnerDTO(env, (Continuation<? super DataFetcherResult<PartnerDTO>>)$completion);
    }

    public static final /* synthetic */ Object access$getRoles(PartnerQuery $this, Continuation $completion) {
        return $this.getRoles((Continuation<? super List<RoleDTO>>)$completion);
    }

    public static final /* synthetic */ Object access$getSMTPConfiguration(PartnerQuery $this, Continuation $completion) {
        return $this.getSMTPConfiguration((Continuation<? super PartnerSMTPDTO>)$completion);
    }

    public static final /* synthetic */ Object access$get2FAConfiguration(PartnerQuery $this, Continuation $completion) {
        return $this.get2FAConfiguration((Continuation<? super TwoFactorAuthenticationDTO>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/PartnerQuery$Companion;", "", "()V", "PARTNER_ID", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

