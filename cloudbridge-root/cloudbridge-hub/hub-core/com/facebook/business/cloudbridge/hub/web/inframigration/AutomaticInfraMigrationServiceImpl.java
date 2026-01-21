/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao$DefaultImpls
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.BootstrapInformation
 *  com.facebook.business.cloudbridge.infra.core.BootstrapMigrationInformation
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver
 *  com.facebook.business.cloudbridge.lock.LockService
 *  com.facebook.business.cloudbridge.lock.LockService$DefaultImpls
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.TenantMigrationData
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
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.PartnerFeatureMigrationConsentRequestDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.AutomaticInfraMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.AutomaticInfraMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationCredentialService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.InstallationDetailsDTO;
import com.facebook.business.cloudbridge.infra.core.BootstrapInformation;
import com.facebook.business.cloudbridge.infra.core.BootstrapMigrationInformation;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import com.facebook.business.cloudbridge.lock.LockService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.TenantMigrationData;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0001&BO\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u001dH\u0082@\u00a2\u0006\u0002\u0010\u0017J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0096@\u00a2\u0006\u0002\u0010$J\u000e\u0010%\u001a\u00020!H\u0096@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/AutomaticInfraMigrationServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/AutomaticInfraMigrationService;", "infraMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationService;", "lockService", "Lcom/facebook/business/cloudbridge/lock/LockService;", "infraMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;", "infraMigrationCredentialService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationCredentialService;", "infraTenantPreMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;", "headlessClientManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "solutionVersionsResolver", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationService;Lcom/facebook/business/cloudbridge/lock/LockService;Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationCredentialService;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "checkOnLatestVersion", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchInstallationLink", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/InstallationDetailsDTO;", "clusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "region", "", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAutomaticMigrationLink", "registerBootstrapMigration", "", "bootstrapMigrationInformation", "Lcom/facebook/business/cloudbridge/infra/core/BootstrapMigrationInformation;", "(Lcom/facebook/business/cloudbridge/infra/core/BootstrapMigrationInformation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runBootstrapMigration", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAutomaticInfraMigrationServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutomaticInfraMigrationServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/AutomaticInfraMigrationServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,146:1\n1863#2,2:147\n*S KotlinDebug\n*F\n+ 1 AutomaticInfraMigrationServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/AutomaticInfraMigrationServiceImpl\n*L\n126#1:147,2\n*E\n"})
public final class AutomaticInfraMigrationServiceImpl
implements AutomaticInfraMigrationService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final InfraMigrationService infraMigrationService;
    @NotNull
    private final LockService lockService;
    @NotNull
    private final InfraMigrationConfigDbDao infraMigrationConfigDbDao;
    @NotNull
    private final InfraMigrationCredentialService infraMigrationCredentialService;
    @NotNull
    private final InfraTenantPreMigrationService infraTenantPreMigrationService;
    @NotNull
    private final HeadlessClientManagementService headlessClientManagementService;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final SolutionVersionsResolver solutionVersionsResolver;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private static final String AUTOMATIC_MIGRATION_LOCK_KEY = "automatic_migration_lock";
    @NotNull
    private static final String AWS_APPRUNNER_TEMPLATE_SGW_URL = "https://signals-gateway-release-production.s3.amazonaws.com/signals-gateway.apprunner_sgw.yaml";
    @NotNull
    private static final String AWS_APPRUNNER_TEMPLATE_CAPIG_URL = "https://conversions-api-gateway-release-production.s3.amazonaws.com/conversions-api-gateway.apprunner.yaml";

    @Inject
    public AutomaticInfraMigrationServiceImpl(@NotNull InfraMigrationService infraMigrationService, @NotNull LockService lockService, @NotNull InfraMigrationConfigDbDao infraMigrationConfigDbDao, @NotNull InfraMigrationCredentialService infraMigrationCredentialService, @NotNull InfraTenantPreMigrationService infraTenantPreMigrationService, @NotNull HeadlessClientManagementService headlessClientManagementService, @NotNull DomainHelper domainHelper, @NotNull SolutionVersionsResolver solutionVersionsResolver, @NotNull AHPConfigFeatures ahpConfigFeatures) {
        Intrinsics.checkNotNullParameter((Object)infraMigrationService, (String)"infraMigrationService");
        Intrinsics.checkNotNullParameter((Object)lockService, (String)"lockService");
        Intrinsics.checkNotNullParameter((Object)infraMigrationConfigDbDao, (String)"infraMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)infraMigrationCredentialService, (String)"infraMigrationCredentialService");
        Intrinsics.checkNotNullParameter((Object)infraTenantPreMigrationService, (String)"infraTenantPreMigrationService");
        Intrinsics.checkNotNullParameter((Object)headlessClientManagementService, (String)"headlessClientManagementService");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)solutionVersionsResolver, (String)"solutionVersionsResolver");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        this.infraMigrationService = infraMigrationService;
        this.lockService = lockService;
        this.infraMigrationConfigDbDao = infraMigrationConfigDbDao;
        this.infraMigrationCredentialService = infraMigrationCredentialService;
        this.infraTenantPreMigrationService = infraTenantPreMigrationService;
        this.headlessClientManagementService = headlessClientManagementService;
        this.domainHelper = domainHelper;
        this.solutionVersionsResolver = solutionVersionsResolver;
        this.ahpConfigFeatures = ahpConfigFeatures;
    }

    @Override
    @Nullable
    public Object registerBootstrapMigration(@NotNull BootstrapMigrationInformation bootstrapMigrationInformation, @NotNull Continuation<? super Unit> $completion) {
        if (bootstrapMigrationInformation.getMigratingInstance() && BootstrapMigrationInformation.Companion.bootstrapMigrationInformationValid(bootstrapMigrationInformation)) {
            Object object = LockService.DefaultImpls.withLock-1Y68eR8$default((LockService)this.lockService, (String)AUTOMATIC_MIGRATION_LOCK_KEY, (int)0, (long)0L, (Function1)((Function1)new Function1<Continuation<? super Unit>, Object>(this, bootstrapMigrationInformation, null){
                int label;
                final /* synthetic */ AutomaticInfraMigrationServiceImpl this$0;
                final /* synthetic */ BootstrapMigrationInformation $bootstrapMigrationInformation;
                {
                    this.this$0 = $receiver;
                    this.$bootstrapMigrationInformation = $bootstrapMigrationInformation;
                    super(1, $completion);
                }

                /*
                 * Unable to fully structure code
                 */
                public final Object invokeSuspend(Object var1_1) {
                    var12_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)var1_1);
                            this.label = 1;
                            v0 = InfraMigrationConfigDbDao.DefaultImpls.getAll$default((InfraMigrationConfigDbDao)AutomaticInfraMigrationServiceImpl.access$getInfraMigrationConfigDbDao$p(this.this$0), null, null, (Continuation)((Continuation)this), (int)3, null);
                            if (v0 == var12_2) {
                                return var12_2;
                            }
                            ** GOTO lbl13
                        }
                        case 1: {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl13:
                            // 2 sources

                            migrations = (EntityPage)v0;
                            migrationConfig = new Ref.ObjectRef();
                            var4_5 = migrations.getItems();
                            var5_6 = this.$bootstrapMigrationInformation;
                            $i$f$forEach = false;
                            for (T element$iv : $this$forEach$iv) {
                                it = (InfraMigrationConfig)element$iv;
                                $i$a$-forEach-AutomaticInfraMigrationServiceImpl$registerBootstrapMigration$2$1 = false;
                                var11_12 = it.getBoostrapMigrationCode();
                                if (var11_12 == null || var11_12.length() == 0 || !Intrinsics.areEqual((Object)it.getBoostrapMigrationCode(), (Object)var5_6.getBootstrapMigratingCode())) continue;
                                migrationConfig.element = it;
                            }
                            if (migrationConfig.element != null) ** GOTO lbl51
                            v1 = AutomaticInfraMigrationServiceImpl.access$getInfraMigrationCredentialService$p(this.this$0);
                            v2 = this.$bootstrapMigrationInformation.getMigratingUrl();
                            Intrinsics.checkNotNull((Object)v2);
                            v3 = this.$bootstrapMigrationInformation.getMigratingClientId();
                            Intrinsics.checkNotNull((Object)v3);
                            v4 = this.$bootstrapMigrationInformation.getMigratingClientSecret();
                            Intrinsics.checkNotNull((Object)v4);
                            this.label = 2;
                            v5 = v1.storeClientCredentials(v2, v3, v4, this.$bootstrapMigrationInformation.getBootstrapMigratingCode(), (Continuation<? super String>)((Continuation)this));
                            if (v5 == var12_2) {
                                return var12_2;
                            }
                            ** GOTO lbl42
                        }
                        case 2: {
                            ResultKt.throwOnFailure((Object)$result);
                            v5 = $result;
lbl42:
                            // 2 sources

                            migrationId = (String)v5;
                            this.label = 3;
                            v6 = AutomaticInfraMigrationServiceImpl.access$getInfraTenantPreMigrationService$p(this.this$0).partnerFeatureMigrationConsentRequest(migrationId, (Continuation<? super PartnerFeatureMigrationConsentRequestDTO>)((Continuation)this));
                            if (v6 == var12_2) {
                                return var12_2;
                            }
                            ** GOTO lbl51
                        }
                        case 3: {
                            ResultKt.throwOnFailure((Object)$result);
                            v6 = $result;
lbl51:
                            // 3 sources

                            return Unit.INSTANCE;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Continuation<Unit> create(Continuation<?> $completion) {
                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                }

                public final Object invoke(Continuation<? super Unit> p1) {
                    return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                }
            }), $completion, (int)6, null);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object fetchInstallationLink(@NotNull ClusterType var1_1, @NotNull String var2_2, @NotNull Continuation<? super InstallationDetailsDTO> $completion) {
        if (!($completion instanceof fetchInstallationLink.1)) ** GOTO lbl-1000
        var17_4 = $completion;
        if ((var17_4.label & -2147483648) != 0) {
            var17_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ AutomaticInfraMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchInstallationLink(null, null, (Continuation<? super InstallationDetailsDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var24_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (clusterType != ClusterType.AWS_APPRUNNER) {
                    throw new BadRequestSGException("Automatic migration to the " + clusterType.getValue() + " is not supported", null, 2, null);
                }
                clientId = "Migration-" + UUID.randomUUID();
                $continuation.L$0 = this;
                $continuation.L$1 = region;
                $continuation.L$2 = clientId;
                $continuation.label = 1;
                v0 = this.headlessClientManagementService.createClient((String)clientId, CollectionsKt.listOf((Object)"agency-admin"), (Continuation)$continuation);
                if (v0 == var24_6) {
                    return var24_6;
                }
                ** GOTO lbl29
            }
            case 1: {
                clientId = (String)$continuation.L$2;
                region = (String)$continuation.L$1;
                this = (AutomaticInfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = region;
                $continuation.L$2 = clientId;
                $continuation.label = 2;
                v1 = this.headlessClientManagementService.getNewClientSecret((String)clientId, (Continuation)$continuation);
                if (v1 == var24_6) {
                    return var24_6;
                }
                ** GOTO lbl43
            }
            case 2: {
                clientId = (String)$continuation.L$2;
                region = (String)$continuation.L$1;
                this = (AutomaticInfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl43:
                // 2 sources

                var14_9 = clientSecret = (String)v1;
                var13_10 = clientId;
                var12_11 = 1;
                $continuation.L$0 = this;
                $continuation.L$1 = region;
                $continuation.L$2 = var13_10;
                $continuation.L$3 = var14_9;
                $continuation.I$0 = var12_11;
                $continuation.label = 3;
                v2 = this.domainHelper.getControlPlaneDomain((Continuation)$continuation);
                if (v2 == var24_6) {
                    return var24_6;
                }
                ** GOTO lbl64
            }
            case 3: {
                var12_11 = $continuation.I$0;
                var14_9 = (String)$continuation.L$3;
                var13_10 = (String)$continuation.L$2;
                region = (String)$continuation.L$1;
                this = (AutomaticInfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl64:
                // 2 sources

                var15_12 = v2;
                var18_13 = UUID.randomUUID().toString();
                var19_14 = "https://" + var15_12;
                var20_15 = var14_9;
                var21_16 = var13_10;
                var22_17 = var12_11;
                var23_18 = new BootstrapMigrationInformation(var22_17 != 0, (String)var21_16, var20_15, var19_14, var18_13);
                bootstrapInformation = new BootstrapInformation(var23_18);
                boostrapInformationBase64 = Base64.getEncoder().encodeToString(BootstrapInformation.Companion.toByteArray(bootstrapInformation));
                var10_21 = region;
                var9_22 = region;
                $continuation.L$0 = boostrapInformationBase64;
                $continuation.L$1 = var9_22;
                $continuation.L$2 = var10_21;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v3 = this.getAutomaticMigrationLink((Continuation<? super String>)$continuation);
                if (v3 == var24_6) {
                    return var24_6;
                }
                ** GOTO lbl90
            }
            case 4: {
                var10_21 = (String)$continuation.L$2;
                var9_22 = (String)$continuation.L$1;
                boostrapInformationBase64 = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl90:
                // 2 sources

                var11_23 = v3;
                installationLink = "https://" + var9_22 + ".console.aws.amazon.com/cloudformation/home?region=" + var10_21 + "#/stacks/quickcreate?templateURL=" + var11_23 + "&param_ProvisioningData=DO-NOT-EDIT&param_BootstrapInformation=" + boostrapInformationBase64;
                Intrinsics.checkNotNull((Object)boostrapInformationBase64);
                return new InstallationDetailsDTO(installationLink, boostrapInformationBase64);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object checkOnLatestVersion(@NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof checkOnLatestVersion.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AutomaticInfraMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.checkOnLatestVersion((Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.solutionVersionsResolver.hasPendingUpdateVersion(BuiltinSolution.HUB, (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AutomaticInfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (((Boolean)v0).booleanValue()) ** GOTO lbl-1000
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.solutionVersionsResolver.hasPendingUpdateVersion(BuiltinSolution.CAPIG, (Continuation)$continuation);
                if (v1 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl32
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                if (!((Boolean)v1).booleanValue()) {
                    v2 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v2 = false;
                }
                return Boxing.boxBoolean((boolean)v2);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object runBootstrapMigration(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof runBootstrapMigration.1)) ** GOTO lbl-1000
        var11_2 = $completion;
        if ((var11_2.label & -2147483648) != 0) {
            var11_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AutomaticInfraMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.runBootstrapMigration((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = InfraMigrationConfigDbDao.DefaultImpls.getAll$default((InfraMigrationConfigDbDao)this.infraMigrationConfigDbDao, null, null, (Continuation)$continuation, (int)3, null);
                if (v0 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AutomaticInfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                migrations = (EntityPage)v0;
                $this$forEach$iv = migrations.getItems();
                $i$f$forEach = false;
                var5_8 = $this$forEach$iv.iterator();
lbl26:
                // 3 sources

                while (var5_8.hasNext()) {
                    element$iv = var5_8.next();
                    it = (InfraMigrationConfig)element$iv;
                    $i$a$-forEach-AutomaticInfraMigrationServiceImpl$runBootstrapMigration$2 = false;
                    var9_12 = it.getBoostrapMigrationCode();
                    if (var9_12 == null || var9_12.length() == 0 || it.getStage() != MigrationStage.CLIENT_CREDENTIALS_STORED) continue;
                    $continuation.L$0 = this;
                    $continuation.L$1 = var5_8;
                    $continuation.L$2 = it;
                    $continuation.label = 2;
                    v1 = this.infraTenantPreMigrationService.getAllTenantsFromRemoteHost(it.getId(), (Continuation<? super List<TenantMigrationData>>)$continuation);
                    if (v1 == var12_4) {
                        return var12_4;
                    }
                    ** GOTO lbl49
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-AutomaticInfraMigrationServiceImpl$runBootstrapMigration$2 = false;
                it = (InfraMigrationConfig)$continuation.L$2;
                var5_8 = (Iterator<T>)$continuation.L$1;
                this = (AutomaticInfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl49:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = var5_8;
                $continuation.L$2 = it;
                $continuation.label = 3;
                v2 = this.infraTenantPreMigrationService.partnerFeatureMigrationConsentRequest(it.getId(), (Continuation<? super PartnerFeatureMigrationConsentRequestDTO>)$continuation);
                if (v2 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl65
            }
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-AutomaticInfraMigrationServiceImpl$runBootstrapMigration$2 = false;
                it = (InfraMigrationConfig)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (AutomaticInfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl65:
                // 2 sources

                BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getIO())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, it, null){
                    int label;
                    final /* synthetic */ AutomaticInfraMigrationServiceImpl this$0;
                    final /* synthetic */ InfraMigrationConfig $it;
                    {
                        this.this$0 = $receiver;
                        this.$it = $it;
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
                                this.label = 1;
                                Object object3 = AutomaticInfraMigrationServiceImpl.access$getInfraMigrationService$p(this.this$0).migrateInstance(this.$it.getId(), (Continuation<? super Unit>)((Continuation)this));
                                if (object3 != object2) return Unit.INSTANCE;
                                return object2;
                            }
                            case 1: {
                                void $result;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object3 = $result;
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
                }), (int)3, null);
                ** GOTO lbl26
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getAutomaticMigrationLink(Continuation<? super String> $completion) {
        if (!($completion instanceof getAutomaticMigrationLink.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AutomaticInfraMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AutomaticInfraMigrationServiceImpl.access$getAutomaticMigrationLink(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                if (((Boolean)v0).booleanValue()) {
                    return "https://signals-gateway-release-production.s3.amazonaws.com/signals-gateway.apprunner_sgw.yaml";
                }
                return "https://conversions-api-gateway-release-production.s3.amazonaws.com/conversions-api-gateway.apprunner.yaml";
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ InfraMigrationConfigDbDao access$getInfraMigrationConfigDbDao$p(AutomaticInfraMigrationServiceImpl $this) {
        return $this.infraMigrationConfigDbDao;
    }

    public static final /* synthetic */ InfraMigrationCredentialService access$getInfraMigrationCredentialService$p(AutomaticInfraMigrationServiceImpl $this) {
        return $this.infraMigrationCredentialService;
    }

    public static final /* synthetic */ InfraTenantPreMigrationService access$getInfraTenantPreMigrationService$p(AutomaticInfraMigrationServiceImpl $this) {
        return $this.infraTenantPreMigrationService;
    }

    public static final /* synthetic */ Object access$getAutomaticMigrationLink(AutomaticInfraMigrationServiceImpl $this, Continuation $completion) {
        return $this.getAutomaticMigrationLink((Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ InfraMigrationService access$getInfraMigrationService$p(AutomaticInfraMigrationServiceImpl $this) {
        return $this.infraMigrationService;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/AutomaticInfraMigrationServiceImpl$Companion;", "", "()V", "AUTOMATIC_MIGRATION_LOCK_KEY", "", "AWS_APPRUNNER_TEMPLATE_CAPIG_URL", "AWS_APPRUNNER_TEMPLATE_SGW_URL", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

