/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper$OptimalAndFallbackDomain
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService
 *  com.facebook.business.cloudbridge.openbridge.UpdateOBModel
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration;

import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.TenantDomainMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.TenantDomainMigrationServiceImpl;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.openbridge.UpdateOBModel;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0096@\u00a2\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0082@\u00a2\u0006\u0002\u0010)R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e\u00a8\u0006*"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/TenantDomainMigrationServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/TenantDomainMigrationService;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "openBridgeClientDomainService", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "ingressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "tenantMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "(Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;)V", "getClusterMetadata", "()Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "getDomainHelper", "()Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "getIngressDomainService", "()Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "logger", "Lmu/KLogger;", "getOpenBridgeClientDomainService", "()Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;", "getTenantDbDao", "()Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "getTenantMigrationConfigDbDao", "()Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;", "handleMigration", "", "tenantId", "", "migrationId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOpenBridgeConfig", "", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantDomainMigrationServiceImpl
implements TenantDomainMigrationService {
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final OpenBridgeClientDomainService openBridgeClientDomainService;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final IngressDomainService ingressDomainService;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final TenantMigrationConfigDbDao tenantMigrationConfigDbDao;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final KLogger logger;

    @Inject
    public TenantDomainMigrationServiceImpl(@NotNull TenantDbDao tenantDbDao, @NotNull OpenBridgeClientDomainService openBridgeClientDomainService, @NotNull DomainHelper domainHelper, @NotNull IngressDomainService ingressDomainService, @NotNull ClusterMetadata clusterMetadata, @NotNull TenantMigrationConfigDbDao tenantMigrationConfigDbDao, @NotNull InfraTelemetryPublisher telemetryLogger) {
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)openBridgeClientDomainService, (String)"openBridgeClientDomainService");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)ingressDomainService, (String)"ingressDomainService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)tenantMigrationConfigDbDao, (String)"tenantMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        this.tenantDbDao = tenantDbDao;
        this.openBridgeClientDomainService = openBridgeClientDomainService;
        this.domainHelper = domainHelper;
        this.ingressDomainService = ingressDomainService;
        this.clusterMetadata = clusterMetadata;
        this.tenantMigrationConfigDbDao = tenantMigrationConfigDbDao;
        this.telemetryLogger = telemetryLogger;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    @NotNull
    public final TenantDbDao getTenantDbDao() {
        return this.tenantDbDao;
    }

    @NotNull
    public final OpenBridgeClientDomainService getOpenBridgeClientDomainService() {
        return this.openBridgeClientDomainService;
    }

    @NotNull
    public final DomainHelper getDomainHelper() {
        return this.domainHelper;
    }

    @NotNull
    public final IngressDomainService getIngressDomainService() {
        return this.ingressDomainService;
    }

    @NotNull
    public final ClusterMetadata getClusterMetadata() {
        return this.clusterMetadata;
    }

    @NotNull
    public final TenantMigrationConfigDbDao getTenantMigrationConfigDbDao() {
        return this.tenantMigrationConfigDbDao;
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object handleMigration(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[SWITCH], 12[CASE]], but top level block is 3[TRYBLOCK]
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
    private final Object updateOpenBridgeConfig(Tenant var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof updateOpenBridgeConfig.1)) ** GOTO lbl-1000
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
                final /* synthetic */ TenantDomainMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantDomainMigrationServiceImpl.access$updateOpenBridgeConfig(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.label = 1;
                v0 = this.domainHelper.getOptimalAndFallbackDomain(tenant, (Continuation)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenant = (Tenant)$continuation.L$1;
                this = (TenantDomainMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                optimalAndFallbackDomain = (DomainHelper.OptimalAndFallbackDomain)v0;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.openBridgeClientDomainService.updateOB(new UpdateOBModel(var1_1, this.clusterMetadata.getInstanceId(), optimalAndFallbackDomain.getOptimalDomain()).setFallbackDomain(optimalAndFallbackDomain.getFallbackDomain()), (Continuation)$continuation);
                if (v1 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl35
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$updateOpenBridgeConfig(TenantDomainMigrationServiceImpl $this, Tenant tenant, Continuation $completion) {
        return $this.updateOpenBridgeConfig(tenant, (Continuation<? super Boolean>)$completion);
    }
}

