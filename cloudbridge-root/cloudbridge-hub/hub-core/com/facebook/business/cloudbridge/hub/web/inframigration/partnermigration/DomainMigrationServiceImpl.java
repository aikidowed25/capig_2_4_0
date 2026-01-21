/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse
 *  com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerFeatureMigrationStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerFeatures
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.PartnerMigrationData
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.Json
 *  io.vertx.ext.web.client.HttpResponse
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.DelayKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration;

import com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse;
import com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateStatusTypeDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.StopDomainManagementCronJobsResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareFallbackDomainCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.DomainProperties;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.DomainMigrationConfigDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.DomainMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.DomainMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.TenantDomainMigrationService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerFeatureMigrationStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerFeatures;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.PartnerMigrationData;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.Json;
import io.vertx.ext.web.client.HttpResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DelayKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 :2\u00020\u0001:\u0001:BO\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0082@\u00a2\u0006\u0002\u0010#J&\u0010$\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0082@\u00a2\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020*2\u0006\u0010!\u001a\u00020\"H\u0096@\u00a2\u0006\u0002\u0010#J\u0016\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020&H\u0096@\u00a2\u0006\u0002\u0010-J\u000e\u0010.\u001a\u00020 H\u0082@\u00a2\u0006\u0002\u0010/J\u001e\u00100\u001a\u00020 2\u0006\u00101\u001a\u00020&2\u0006\u00102\u001a\u00020&H\u0082@\u00a2\u0006\u0002\u00103J(\u00104\u001a\u00020\"2\u0006\u0010!\u001a\u00020\"2\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010&H\u0082@\u00a2\u0006\u0002\u00108J\u0016\u00109\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0082@\u00a2\u0006\u0002\u0010#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006;"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/DomainMigrationServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/DomainMigrationService;", "remoteInstanceClient", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;", "cloudflareDnsRecordsCreator", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsCreator;", "cloudflareFallbackDomainCreator", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareFallbackDomainCreator;", "tenantDomainMigrationServiceImpl", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/TenantDomainMigrationService;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "domainHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;", "infraMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;", "(Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsCreator;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareFallbackDomainCreator;Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/TenantDomainMigrationService;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;)V", "logger", "Lmu/KLogger;", "deleteARecord", "", "cloudflareConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CloudflareConfig;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CloudflareConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCNameRecords", "deleteCloudflareAgencyRecordAndFallbackDomain", "deleteFallbackOriginAndPollForDeletion", "deleteRemoteInstanceAppRunnerCertificateAndCheckForSuccess", "", "infraMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchRecordAndDelete", "recordType", "", "recordName", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CloudflareConfig;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchRemoteInstanceDomainConfiguration", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/DomainMigrationConfigDTO;", "migrate", "migrationId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pollCloudflareSetupCompletion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pollFallbackDomainIsPresent", "token", "zoneId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setDomainMigrationStatus", "status", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;", "errorMessage", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopSourceInstanceDomainManagementCronJobs", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDomainMigrationServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DomainMigrationServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/DomainMigrationServiceImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,470:1\n216#2,2:471\n*S KotlinDebug\n*F\n+ 1 DomainMigrationServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/DomainMigrationServiceImpl\n*L\n201#1:471,2\n*E\n"})
public final class DomainMigrationServiceImpl
implements DomainMigrationService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final RemoteInstanceClient remoteInstanceClient;
    @NotNull
    private final CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator;
    @NotNull
    private final CloudflareFallbackDomainCreator cloudflareFallbackDomainCreator;
    @NotNull
    private final TenantDomainMigrationService tenantDomainMigrationServiceImpl;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final DomainHandler domainHandler;
    @NotNull
    private final InfraMigrationConfigDbDao infraMigrationConfigDbDao;
    @NotNull
    private final KLogger logger;
    @NotNull
    public static final String DOMAIN_MIGRATION_QUERY = "\n        query {\n          infraMigrationQueries {\n            domainMigrationConfig {\n              cloudflareMigrationConfig {\n                token\n                zoneId\n                isSetupComplete\n                domain\n                hubDomain\n              }\n            }\n          }\n        }\n        ";
    @NotNull
    public static final String STOP_DOMAIN_MANAGEMENT_CRONJOB_MUTATION = "\n        mutation {\n          infraMigrationMutations {\n            stopDomainManagementCronJobs {\n              isSuccess\n            }\n          }\n        }\n        ";
    @NotNull
    public static final String DELETE_CERTIFICATE_MUTATION = "\n        mutation{\n          certificateMutations{\n            deletePartnerCertificate()\n          }\n        }\n        ";
    @NotNull
    private static String infraMigrationId = "";
    private static final long FALLBACK_DOMAIN_DELETION_POLLING_TIME_INTERNAL_MS = 5000L;
    private static final long MAX_FALLBACK_DELETION_RETRY_COUNT = 10L;
    private static final long CLOUDFLARE_SETUP_POLLING_TIME_INTERVAL_MS = 30000L;
    private static final int CLOUDFLARE_SETUP_POLLING_MAX_RETRY_DURATION_MS = 3600000;
    private static final int MAX_RETRY_COUNT = 120;

    @Inject
    public DomainMigrationServiceImpl(@NotNull RemoteInstanceClient remoteInstanceClient, @NotNull CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator, @NotNull CloudflareFallbackDomainCreator cloudflareFallbackDomainCreator, @NotNull TenantDomainMigrationService tenantDomainMigrationServiceImpl, @NotNull ConfigDao configDao, @NotNull InfraTelemetryPublisher telemetryLogger, @NotNull ClusterMetadata clusterMetadata, @NotNull DomainHandler domainHandler, @NotNull InfraMigrationConfigDbDao infraMigrationConfigDbDao) {
        Intrinsics.checkNotNullParameter((Object)remoteInstanceClient, (String)"remoteInstanceClient");
        Intrinsics.checkNotNullParameter((Object)cloudflareDnsRecordsCreator, (String)"cloudflareDnsRecordsCreator");
        Intrinsics.checkNotNullParameter((Object)cloudflareFallbackDomainCreator, (String)"cloudflareFallbackDomainCreator");
        Intrinsics.checkNotNullParameter((Object)tenantDomainMigrationServiceImpl, (String)"tenantDomainMigrationServiceImpl");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)domainHandler, (String)"domainHandler");
        Intrinsics.checkNotNullParameter((Object)infraMigrationConfigDbDao, (String)"infraMigrationConfigDbDao");
        this.remoteInstanceClient = remoteInstanceClient;
        this.cloudflareDnsRecordsCreator = cloudflareDnsRecordsCreator;
        this.cloudflareFallbackDomainCreator = cloudflareFallbackDomainCreator;
        this.tenantDomainMigrationServiceImpl = tenantDomainMigrationServiceImpl;
        this.configDao = configDao;
        this.telemetryLogger = telemetryLogger;
        this.clusterMetadata = clusterMetadata;
        this.domainHandler = domainHandler;
        this.infraMigrationConfigDbDao = infraMigrationConfigDbDao;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object fetchRemoteInstanceDomainConfiguration(@NotNull InfraMigrationConfig var1_1, @NotNull Continuation<? super DomainMigrationConfigDTO> $completion) {
        if (!($completion instanceof fetchRemoteInstanceDomainConfiguration.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DomainMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchRemoteInstanceDomainConfiguration(null, (Continuation<? super DomainMigrationConfigDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.remoteInstanceClient.executeGraphQLCall((InfraMigrationConfig)infraMigrationConfig, "\n        query {\n          infraMigrationQueries {\n            domainMigrationConfig {\n              cloudflareMigrationConfig {\n                token\n                zoneId\n                isSetupComplete\n                domain\n                hubDomain\n              }\n            }\n          }\n        }\n        ", (Continuation<? super HttpResponse<Buffer>>)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                domainMigrationQueryResponse = (HttpResponse)v0;
                v1 = domainMigrationQueryResponse.bodyAsJsonObject().getJsonObject("data").getJsonObject("infraMigrationQueries").getJsonObject("domainMigrationConfig").toString();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"toString(...)");
                domainMigrationConfig = v1;
                v2 = Json.CODEC.fromString(domainMigrationConfig, DomainMigrationConfigDTO.class);
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"fromString(...)");
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object migrate(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [19[CASE], 13[SWITCH]], but top level block is 4[TRYBLOCK]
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
    private final Object deleteCloudflareAgencyRecordAndFallbackDomain(CloudflareConfig var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof deleteCloudflareAgencyRecordAndFallbackDomain.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ DomainMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DomainMigrationServiceImpl.access$deleteCloudflareAgencyRecordAndFallbackDomain(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = cloudflareConfig;
                $continuation.label = 1;
                v0 = this.deleteFallbackOriginAndPollForDeletion(cloudflareConfig, (Continuation<? super Unit>)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                cloudflareConfig = (CloudflareConfig)$continuation.L$1;
                this = (DomainMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = cloudflareConfig;
                $continuation.label = 2;
                v1 = this.deleteCNameRecords(cloudflareConfig, (Continuation<? super Unit>)$continuation);
                if (v1 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl36
            }
            case 2: {
                cloudflareConfig = (CloudflareConfig)$continuation.L$1;
                this = (DomainMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v2 = this.deleteARecord(cloudflareConfig, (Continuation<? super Unit>)$continuation);
                if (v2 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl46
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl46:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object deleteFallbackOriginAndPollForDeletion(CloudflareConfig var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof deleteFallbackOriginAndPollForDeletion.1)) ** GOTO lbl-1000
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
                final /* synthetic */ DomainMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DomainMigrationServiceImpl.access$deleteFallbackOriginAndPollForDeletion(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                fallbackDeleteResponse = this.cloudflareFallbackDomainCreator.deleteFallbackOrigin(cloudflareConfig.getToken(), cloudflareConfig.getZoneId());
                $continuation.L$0 = this;
                $continuation.L$1 = fallbackDeleteResponse;
                $continuation.label = 1;
                v0 = this.pollFallbackDomainIsPresent(cloudflareConfig.getToken(), cloudflareConfig.getZoneId(), (Continuation<? super Boolean>)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                fallbackDeleteResponse = (CloudflareResponse)$continuation.L$1;
                this = (DomainMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                if (!(isFallbackOriginPresent = ((Boolean)v0).booleanValue())) break;
                $continuation.L$0 = fallbackDeleteResponse;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.telemetryLogger.log(new InfraEvent("InfraMigrationId:" + DomainMigrationServiceImpl.infraMigrationId, "DeletedFallbackOrigin", "Failed", "Migration " + DomainMigrationServiceImpl.infraMigrationId + " failed to delete the Fallback domain"), (Continuation)$continuation);
                if (v1 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl37
            }
            case 2: {
                fallbackDeleteResponse = (CloudflareResponse)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                throw new InternalServerSGException("Failed to delete fallback domain: status code " + fallbackDeleteResponse.getStatusCode(), null, 2, null);
            }
        }
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.label = 3;
        v2 = this.telemetryLogger.log(new InfraEvent("InfraMigrationId:" + DomainMigrationServiceImpl.infraMigrationId, "DeletedFallbackOrigin", "Success", "Migration " + DomainMigrationServiceImpl.infraMigrationId + " deleted the Fallback domain"), (Continuation)$continuation);
        if (v2 == var7_5) {
            return var7_5;
        }
        ** GOTO lbl48
        {
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl48:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object deleteCNameRecords(CloudflareConfig var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof deleteCNameRecords.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ DomainMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DomainMigrationServiceImpl.access$deleteCNameRecords(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = cloudflareConfig;
                $continuation.label = 1;
                v0 = this.fetchRecordAndDelete(cloudflareConfig, "CNAME", cloudflareConfig.getDomain(), (Continuation<? super Unit>)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                cloudflareConfig = (CloudflareConfig)$continuation.L$1;
                this = (DomainMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (this.clusterMetadata.getClusterType() != ClusterType.AWS_APPRUNNER) break;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.fetchRecordAndDelete(cloudflareConfig, "CNAME", cloudflareConfig.getHubDomain(), (Continuation<? super Unit>)$continuation);
                if (v1 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl35
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object deleteARecord(CloudflareConfig cloudflareConfig, Continuation<? super Unit> $completion) {
        String recordName = "cf-" + cloudflareConfig.getDomain();
        Object object = this.fetchRecordAndDelete(cloudflareConfig, "A", recordName, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private final Object fetchRecordAndDelete(CloudflareConfig var1_1, String var2_2, String var3_3, Continuation<? super Unit> $completion) {
        if (!($completion instanceof fetchRecordAndDelete.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ DomainMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DomainMigrationServiceImpl.access$fetchRecordAndDelete(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var6_8 = this.cloudflareDnsRecordsCreator.getDomainRecordsResponse(cloudflareConfig.getToken(), cloudflareConfig.getZoneId(), (String)recordType, recordName).getResult();
                v0 = domainRecordsName = var6_8 != null && (var7_9 = (DomainProperties)CollectionsKt.firstOrNull(var6_8)) != null ? var7_9.getName() : null;
                if (domainRecordsName == null) break;
                dnsRecordDeleteResponse = this.cloudflareDnsRecordsCreator.deleteRecord(cloudflareConfig.getToken(), cloudflareConfig.getZoneId(), (String)recordType, recordName);
                if (dnsRecordDeleteResponse.getStatusCode() == 200) break;
                $continuation.L$0 = recordName;
                $continuation.L$1 = dnsRecordDeleteResponse;
                $continuation.label = 1;
                v1 = this.telemetryLogger.log(new InfraEvent("InfraMigrationId:" + DomainMigrationServiceImpl.infraMigrationId, "DeletedFallbackOrigin", "Failed", "Migration " + DomainMigrationServiceImpl.infraMigrationId + " failed to delete the " + (String)recordType + " record with the value " + recordName), (Continuation)$continuation);
                if (v1 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl29
            }
            case 1: {
                dnsRecordDeleteResponse = (CloudflareResponse)$continuation.L$1;
                recordName = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl29:
                // 2 sources

                throw new InternalServerSGException("Failed to delete DNS record " + recordName + " : status code " + dnsRecordDeleteResponse.getStatusCode(), null, 2, null);
            }
        }
        $continuation.label = 2;
        v2 = this.telemetryLogger.log(new InfraEvent("InfraMigrationId:" + DomainMigrationServiceImpl.infraMigrationId, "DeletedFallbackOrigin", "Success", "Migration " + DomainMigrationServiceImpl.infraMigrationId + " deleted the " + (String)recordType + " record with the value " + recordName), (Continuation)$continuation);
        if (v2 == var10_7) {
            return var10_7;
        }
        ** GOTO lbl38
        {
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl38:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object deleteRemoteInstanceAppRunnerCertificateAndCheckForSuccess(InfraMigrationConfig var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof deleteRemoteInstanceAppRunnerCertificateAndCheckForSuccess.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DomainMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DomainMigrationServiceImpl.access$deleteRemoteInstanceAppRunnerCertificateAndCheckForSuccess(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!Intrinsics.areEqual((Object)infraMigrationConfig.getMigratingCluster(), (Object)ClusterType.AWS_APPRUNNER.toString())) {
                    return Boxing.boxBoolean((boolean)true);
                }
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.remoteInstanceClient.executeGraphQLCall(var1_1, "\n        mutation{\n          certificateMutations{\n            deletePartnerCertificate()\n          }\n        }\n        ", (Continuation<? super HttpResponse<Buffer>>)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                this = (DomainMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                deleteRemoteInstanceCertificate = (HttpResponse)v0;
                this.logger.error((Function0)new Function0<Object>((HttpResponse<Buffer>)deleteRemoteInstanceCertificate){
                    final /* synthetic */ HttpResponse<Buffer> $deleteRemoteInstanceCertificate;
                    {
                        this.$deleteRemoteInstanceCertificate = $deleteRemoteInstanceCertificate;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Error the certificate is " + this.$deleteRemoteInstanceCertificate.bodyAsJsonObject() + " and the returned object was " + this.$deleteRemoteInstanceCertificate;
                    }
                });
                deleteRemoteInstanceCertificateResult = deleteRemoteInstanceCertificate.bodyAsJsonObject().getJsonObject("data").getJsonObject("certificateMutations").getString("deletePartnerCertificate").toString();
                statusType = CertificateStatusTypeDTO.Companion.from(deleteRemoteInstanceCertificateResult);
                this.logger.error((Function0)new Function0<Object>(deleteRemoteInstanceCertificateResult, (HttpResponse<Buffer>)deleteRemoteInstanceCertificate){
                    final /* synthetic */ String $deleteRemoteInstanceCertificateResult;
                    final /* synthetic */ HttpResponse<Buffer> $deleteRemoteInstanceCertificate;
                    {
                        this.$deleteRemoteInstanceCertificateResult = $deleteRemoteInstanceCertificateResult;
                        this.$deleteRemoteInstanceCertificate = $deleteRemoteInstanceCertificate;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Error the certificate is " + this.$deleteRemoteInstanceCertificateResult + " and the returned object was " + this.$deleteRemoteInstanceCertificate;
                    }
                });
                return Boxing.boxBoolean((boolean)(statusType == CertificateStatusTypeDTO.DELETED));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object stopSourceInstanceDomainManagementCronJobs(InfraMigrationConfig var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof stopSourceInstanceDomainManagementCronJobs.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ DomainMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DomainMigrationServiceImpl.access$stopSourceInstanceDomainManagementCronJobs(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.label = 1;
                v0 = this.remoteInstanceClient.executeGraphQLCall(infraMigrationConfig, "\n        mutation {\n          infraMigrationMutations {\n            stopDomainManagementCronJobs {\n              isSuccess\n            }\n          }\n        }\n        ", (Continuation<? super HttpResponse<Buffer>>)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (DomainMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                stopDomainManagementCronJobsResult = (HttpResponse)v0;
                v1 = var3_6.bodyAsJsonObject().getJsonObject("data").getJsonObject("infraMigrationMutations").getJsonObject("stopDomainManagementCronJobs").toString();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"toString(...)");
                stopDomainManagementCronJobs = v1;
                isSuccess = ((StopDomainManagementCronJobsResultDTO)Json.CODEC.fromString(stopDomainManagementCronJobs, StopDomainManagementCronJobsResultDTO.class)).isSuccess();
                if (!isSuccess) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = infraMigrationConfig;
                    $continuation.Z$0 = isSuccess;
                    $continuation.label = 2;
                    v2 = this.telemetryLogger.log(new InfraEvent("InfraMigrationId:" + DomainMigrationServiceImpl.infraMigrationId, "StoppedSourceInstanceDomainManagementCronJob", "Failed", "Migration " + infraMigrationConfig.getId() + " stopped the Source instance's domain management cronjob"), (Continuation)$continuation);
                    if (v2 == var8_5) {
                        return var8_5;
                    }
                }
                ** GOTO lbl44
            }
            case 2: {
                isSuccess = $continuation.Z$0;
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (DomainMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl44:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.Z$0 = isSuccess;
                $continuation.label = 3;
                v3 = this.telemetryLogger.log(new InfraEvent("InfraMigration:" + infraMigrationConfig.getId(), "StoppedSourceInstanceDomainManagementCronJob", "Success", "Migration " + infraMigrationConfig.getId() + " stopped the Source instance's domain management cronjob"), (Continuation)$continuation);
                if (v3 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl56
            }
            case 3: {
                isSuccess = $continuation.Z$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl56:
                // 2 sources

                return Boxing.boxBoolean((boolean)(isSuccess != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object pollFallbackDomainIsPresent(String var1_1, String var2_2, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof pollFallbackDomainIsPresent.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ DomainMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DomainMigrationServiceImpl.access$pollFallbackDomainIsPresent(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this.cloudflareFallbackDomainCreator.fallbackDomainPresent(token, zoneId);
                retryCount = 0;
                while (true) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = token;
                    $continuation.L$2 = zoneId;
                    $continuation.I$0 = retryCount;
                    $continuation.label = 1;
                    v0 = DelayKt.delay((long)5000L, (Continuation)$continuation);
                    if (v0 != var8_6) continue;
                    return var8_6;
                }
            }
            case 1: {
                retryCount = $continuation.I$0;
                zoneId = (String)$continuation.L$2;
                token = (String)$continuation.L$1;
                this = (DomainMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
                if ((isFallbackDomainPresent = this.cloudflareFallbackDomainCreator.fallbackDomainPresent(token, zoneId)) && (long)(++retryCount) < 10L) ** continue;
                return Boxing.boxBoolean((boolean)(isFallbackDomainPresent != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object pollCloudflareSetupCompletion(Continuation<? super Boolean> $completion) {
        if (!($completion instanceof pollCloudflareSetupCompletion.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ DomainMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DomainMigrationServiceImpl.access$pollCloudflareSetupCompletion(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                retryCount = 0;
                while (true) {
                    $continuation.L$0 = this;
                    $continuation.I$0 = retryCount;
                    $continuation.label = 1;
                    v0 = DelayKt.delay((long)30000L, (Continuation)$continuation);
                    if (v0 == var6_4) {
                        return var6_4;
                    }
                    ** GOTO lbl27
                    break;
                }
            }
            case 1: {
                retryCount = $continuation.I$0;
                this = (DomainMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.I$0 = retryCount;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v1 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl39
            }
            case 2: {
                retryCount = $continuation.I$0;
                this = (DomainMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                if (!(isSetupComplete = ((CloudflareConfig)v1).isSetupComplete()) && ++retryCount < 120) ** continue;
                return Boxing.boxBoolean((boolean)(isSetupComplete != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object setDomainMigrationStatus(InfraMigrationConfig var1_1, EntityMigrationStatus var2_2, String var3_3, Continuation<? super InfraMigrationConfig> $completion) {
        if (!($completion instanceof setDomainMigrationStatus.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DomainMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DomainMigrationServiceImpl.access$setDomainMigrationStatus(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var6_8 = infraMigrationConfig.getPartnerMigrationData();
                updatedPartnerFeatures = var6_8 != null && (var7_9 = var6_8.getPartnerFeatures()) != null ? PartnerFeatures.copy$default((PartnerFeatures)var7_9, null, (PartnerFeatureMigrationStatus)new PartnerFeatureMigrationStatus(new EntityMigrationResult((EntityMigrationStatus)status, null, (String)errorMessage, 2, null)), (int)1, null) : null;
                v0 = infraMigrationConfig.getPartnerMigrationData();
                updatedInfraMigrationConfig = InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigrationConfig, null, null, null, (PartnerMigrationData)(v0 != null ? PartnerMigrationData.copy$default((PartnerMigrationData)v0, null, (boolean)false, null, null, updatedPartnerFeatures, (int)15, null) : null), null, null, (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)false, null, (int)65527, null);
                $continuation.L$0 = updatedInfraMigrationConfig;
                $continuation.label = 1;
                v1 = this.infraMigrationConfigDbDao.saveOrUpdate(updatedInfraMigrationConfig, (Continuation)$continuation);
                if (v1 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                updatedInfraMigrationConfig = (InfraMigrationConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl26:
                // 2 sources

                return updatedInfraMigrationConfig;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$deleteCloudflareAgencyRecordAndFallbackDomain(DomainMigrationServiceImpl $this, CloudflareConfig cloudflareConfig, Continuation $completion) {
        return $this.deleteCloudflareAgencyRecordAndFallbackDomain(cloudflareConfig, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$deleteFallbackOriginAndPollForDeletion(DomainMigrationServiceImpl $this, CloudflareConfig cloudflareConfig, Continuation $completion) {
        return $this.deleteFallbackOriginAndPollForDeletion(cloudflareConfig, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$deleteCNameRecords(DomainMigrationServiceImpl $this, CloudflareConfig cloudflareConfig, Continuation $completion) {
        return $this.deleteCNameRecords(cloudflareConfig, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$deleteARecord(DomainMigrationServiceImpl $this, CloudflareConfig cloudflareConfig, Continuation $completion) {
        return $this.deleteARecord(cloudflareConfig, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$fetchRecordAndDelete(DomainMigrationServiceImpl $this, CloudflareConfig cloudflareConfig, String recordType, String recordName, Continuation $completion) {
        return $this.fetchRecordAndDelete(cloudflareConfig, recordType, recordName, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$deleteRemoteInstanceAppRunnerCertificateAndCheckForSuccess(DomainMigrationServiceImpl $this, InfraMigrationConfig infraMigrationConfig, Continuation $completion) {
        return $this.deleteRemoteInstanceAppRunnerCertificateAndCheckForSuccess(infraMigrationConfig, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$stopSourceInstanceDomainManagementCronJobs(DomainMigrationServiceImpl $this, InfraMigrationConfig infraMigrationConfig, Continuation $completion) {
        return $this.stopSourceInstanceDomainManagementCronJobs(infraMigrationConfig, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$pollFallbackDomainIsPresent(DomainMigrationServiceImpl $this, String token, String zoneId, Continuation $completion) {
        return $this.pollFallbackDomainIsPresent(token, zoneId, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$pollCloudflareSetupCompletion(DomainMigrationServiceImpl $this, Continuation $completion) {
        return $this.pollCloudflareSetupCompletion((Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$setDomainMigrationStatus(DomainMigrationServiceImpl $this, InfraMigrationConfig infraMigrationConfig, EntityMigrationStatus status2, String errorMessage, Continuation $completion) {
        return $this.setDomainMigrationStatus(infraMigrationConfig, status2, errorMessage, (Continuation<? super InfraMigrationConfig>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/DomainMigrationServiceImpl$Companion;", "", "()V", "CLOUDFLARE_SETUP_POLLING_MAX_RETRY_DURATION_MS", "", "CLOUDFLARE_SETUP_POLLING_TIME_INTERVAL_MS", "", "DELETE_CERTIFICATE_MUTATION", "", "DOMAIN_MIGRATION_QUERY", "FALLBACK_DOMAIN_DELETION_POLLING_TIME_INTERNAL_MS", "MAX_FALLBACK_DELETION_RETRY_COUNT", "MAX_RETRY_COUNT", "STOP_DOMAIN_MANAGEMENT_CRONJOB_MUTATION", "infraMigrationId", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

