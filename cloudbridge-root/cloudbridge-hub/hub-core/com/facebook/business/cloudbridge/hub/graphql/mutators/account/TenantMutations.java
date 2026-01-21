/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao$DefaultImpls
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantId
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.datamodel.user.UserStatus
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.email.EmailType
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.email.SendEmailResponse
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.execution.DataFetcherResult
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
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  org.apache.commons.codec.binary.Hex
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantId;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.datamodel.user.UserStatus;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.email.EmailType;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.email.SendEmailResponse;
import com.facebook.business.cloudbridge.hub.graphql.data.account.CreateTenantResponseDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.RoleDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantMutationResponse;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantUsageByTrafficDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantUsageDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.AccountUtils;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantQuery;
import com.facebook.business.cloudbridge.hub.graphql.mutators.account.TenantMutations;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.execution.DataFetcherResult;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.vertx.ext.web.RoutingContext;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.codec.binary.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u008f\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u00a2\u0006\u0002\u0010$J\u0018\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'0&J0\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00010,2\u0006\u0010.\u001a\u00020/H\u0082@\u00a2\u0006\u0002\u00100J\u0012\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020'0&J\u0016\u00103\u001a\u0002022\u0006\u00104\u001a\u00020-H\u0082@\u00a2\u0006\u0002\u00105J\u0016\u00106\u001a\u0002072\u0006\u00104\u001a\u00020-H\u0082@\u00a2\u0006\u0002\u00105J\u0016\u00108\u001a\u0002072\u0006\u00104\u001a\u00020-H\u0082@\u00a2\u0006\u0002\u00105J\u0016\u00109\u001a\u0002072\u0006\u00104\u001a\u00020-H\u0082@\u00a2\u0006\u0002\u00105J\u0012\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0'0&J*\u0010<\u001a\u00020;2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00010,2\u0006\u0010>\u001a\u00020?H\u0082@\u00a2\u0006\u0002\u0010@J\u0012\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0'0&J*\u0010B\u001a\u00020;2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00010,2\u0006\u0010>\u001a\u00020?H\u0082@\u00a2\u0006\u0002\u0010@R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006C"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/account/TenantMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "tenantQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantQuery;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "accountUtils", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AccountUtils;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "openBridgeConfigurationClient", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;", "ingressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "smtpEmailService", "Lcom/facebook/business/cloudbridge/email/SMTPEmailService;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/TenantQuery;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AccountUtils;Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/email/SMTPEmailService;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;)V", "createTenant", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/CreateTenantResponseDTO;", "createTenantInternal", "input", "", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Ljava/util/Map;Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTenant", "", "deleteTenantInternal", "tenantId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeTenantPipelines", "", "removeTenantSpecificIngress", "removeTenantSpecificMetrics", "updateTenant", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantMutationResponse;", "updateTenantInternal", "request", "env", "Lgraphql/schema/DataFetchingEnvironment;", "(Ljava/util/Map;Lgraphql/schema/DataFetchingEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTenantStatus", "updateTenantStatusInternal", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTenantMutations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TenantMutations.kt\ncom/facebook/business/cloudbridge/hub/graphql/mutators/account/TenantMutations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,532:1\n1755#2,3:533\n1755#2,3:536\n1863#2,2:539\n1863#2,2:541\n1557#2:543\n1628#2,3:544\n1557#2:547\n1628#2,3:548\n1557#2:551\n1628#2,3:552\n*S KotlinDebug\n*F\n+ 1 TenantMutations.kt\ncom/facebook/business/cloudbridge/hub/graphql/mutators/account/TenantMutations\n*L\n316#1:533,3\n413#1:536,3\n498#1:539,2\n501#1:541,2\n516#1:543\n516#1:544,3\n520#1:547\n520#1:548,3\n524#1:551\n524#1:552,3\n*E\n"})
public final class TenantMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final TenantQuery tenantQuery;
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final AccountUtils accountUtils;
    @NotNull
    private final TenantAwareConfigDao configDao;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final OpenBridgeClient openBridgeConfigurationClient;
    @NotNull
    private final IngressDomainService ingressDomainService;
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final SMTPEmailService smtpEmailService;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    private final DataDestinationDbDao dataDestinationDbDao;

    @Inject
    public TenantMutations(@NotNull CloudBridgeScopes scopes, @NotNull TenantManager tenantManager, @NotNull TenantQuery tenantQuery, @NotNull AuthzEngine authzEngine, @NotNull UserManager userManager, @NotNull AccountUtils accountUtils, @NotNull TenantAwareConfigDao configDao, @NotNull TenantDbDao tenantDbDao, @NotNull OpenBridgeClient openBridgeConfigurationClient, @NotNull IngressDomainService ingressDomainService, @NotNull MetricsAggregator metricsAggregator, @NotNull ClusterMetadata clusterMetadata, @NotNull SMTPEmailService smtpEmailService, @NotNull InfraTelemetryPublisher telemetryLogger, @NotNull PipelineDbDao pipelineDbDao, @NotNull DataSourceDbDao dataSourceDbDao, @NotNull DataDestinationDbDao dataDestinationDbDao) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)tenantQuery, (String)"tenantQuery");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)accountUtils, (String)"accountUtils");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)openBridgeConfigurationClient, (String)"openBridgeConfigurationClient");
        Intrinsics.checkNotNullParameter((Object)ingressDomainService, (String)"ingressDomainService");
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)smtpEmailService, (String)"smtpEmailService");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        this.scopes = scopes;
        this.tenantManager = tenantManager;
        this.tenantQuery = tenantQuery;
        this.authzEngine = authzEngine;
        this.userManager = userManager;
        this.accountUtils = accountUtils;
        this.configDao = configDao;
        this.tenantDbDao = tenantDbDao;
        this.openBridgeConfigurationClient = openBridgeConfigurationClient;
        this.ingressDomainService = ingressDomainService;
        this.metricsAggregator = metricsAggregator;
        this.clusterMetadata = clusterMetadata;
        this.smtpEmailService = smtpEmailService;
        this.telemetryLogger = telemetryLogger;
        this.pipelineDbDao = pipelineDbDao;
        this.dataSourceDbDao = dataSourceDbDao;
        this.dataDestinationDbDao = dataDestinationDbDao;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    private final Object createTenantInternal(Map<String, ? extends Object> var1_1, RoutingContext var2_2, Continuation<? super DataFetcherResult<CreateTenantResponseDTO>> $completion) {
        if (!($completion instanceof createTenantInternal.1)) ** GOTO lbl-1000
        var36_4 = $completion;
        if ((var36_4.label & -2147483648) != 0) {
            var36_4.label -= -2147483648;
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
                int I$1;
                int I$2;
                boolean Z$0;
                boolean Z$1;
                boolean Z$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantMutations.access$createTenantInternal(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var52_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                rollbackEmptyUserCreation = 0;
                rollbackTenantCreation = 0;
                adminEmail = (String)input.get("adminEmail");
                var8_10 = input.get("name");
                name = var8_10 instanceof String != false ? (String)var8_10 : null;
                utmSource = (String)input.get("utmSource");
                sessionId = String.valueOf(Clock.systemUTC().millis());
                errors = new ArrayList<E>();
                var12_17 = input.get("canPartnerManage");
                v0 = var12_17 = var12_17 instanceof Boolean != false ? (Boolean)var12_17 : null;
                if (v0 == null) {
                    var13_18 = "Required value was null.";
                    throw new IllegalStateException(var13_18.toString());
                }
                canPartnerManage = v0.booleanValue();
                var12_17 = name;
                if (var12_17 == null || StringsKt.isBlank((CharSequence)var12_17) != false) {
                    throw new BadRequestSGException("Account name is required.", null, 2, null);
                }
                if (!canPartnerManage && ((var12_17 = (CharSequence)adminEmail) == null || StringsKt.isBlank((CharSequence)var12_17) != false)) {
                    throw new BadRequestSGException("There is no admin for the account", null, 2, null);
                }
                var12_17 = adminEmail;
                if (!(var12_17 == null || StringsKt.isBlank((CharSequence)var12_17) != false) && !this.userManager.isValidEmail(adminEmail)) {
                    throw new BadRequestSGException("The email provided is not valid. Please enter a valid email.", null, 2, null);
                }
                digest = MessageDigest.getInstance("SHA-256");
                var13_19 = name;
                var14_22 = Charsets.UTF_8;
                v1 = var13_19.getBytes(var14_22);
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getBytes(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = input;
                $continuation.L$2 = ctx;
                $continuation.L$3 = adminEmail;
                $continuation.L$4 = name;
                $continuation.L$5 = utmSource;
                $continuation.L$6 = sessionId;
                $continuation.L$7 = errors;
                $continuation.L$8 = digest;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.Z$0 = canPartnerManage;
                $continuation.label = 1;
                v2 = this.telemetryLogger.log(new InfraEvent(sessionId, "createTenant", "started", "Name: " + Hex.encodeHexString((byte[])digest.digest(v1))), (Continuation)$continuation);
                ** if (v2 != var52_6) goto lbl57
lbl56:
                // 1 sources

                return var52_6;
lbl57:
                // 1 sources

                ** GOTO lbl75
            }
            case 1: {
                canPartnerManage = $continuation.Z$0;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                digest = (MessageDigest)$continuation.L$8;
                errors = (List)$continuation.L$7;
                sessionId = (String)$continuation.L$6;
                utmSource = (String)$continuation.L$5;
                name = (String)$continuation.L$4;
                adminEmail = (String)$continuation.L$3;
                ctx = (RoutingContext)$continuation.L$2;
                input = (Map)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl75:
                // 2 sources

                roleStore = new RoutingContextRoleStore(ctx);
                $continuation.L$0 = this;
                $continuation.L$1 = input;
                $continuation.L$2 = adminEmail;
                $continuation.L$3 = name;
                $continuation.L$4 = utmSource;
                $continuation.L$5 = sessionId;
                $continuation.L$6 = errors;
                $continuation.L$7 = digest;
                $continuation.L$8 = roleStore;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.Z$0 = canPartnerManage;
                $continuation.label = 2;
                v3 = this.tenantDbDao.getTenantsByName(StringsKt.trim((CharSequence)name).toString(), (Continuation)$continuation);
                ** if (v3 != var52_6) goto lbl92
lbl91:
                // 1 sources

                return var52_6;
lbl92:
                // 1 sources

                ** GOTO lbl110
            }
            case 2: {
                canPartnerManage = $continuation.Z$0;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                roleStore = (RoutingContextRoleStore)$continuation.L$8;
                digest = (MessageDigest)$continuation.L$7;
                errors = (List)$continuation.L$6;
                sessionId = (String)$continuation.L$5;
                utmSource = (String)$continuation.L$4;
                name = (String)$continuation.L$3;
                adminEmail = (String)$continuation.L$2;
                input = (Map)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl110:
                // 2 sources

                if (((Collection)v3).isEmpty() == false) {
                    throw new BadRequestSGException("This account name already exists. Please choose another name.", null, 2, null);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = input;
                $continuation.L$2 = adminEmail;
                $continuation.L$3 = name;
                $continuation.L$4 = utmSource;
                $continuation.L$5 = sessionId;
                $continuation.L$6 = errors;
                $continuation.L$7 = digest;
                $continuation.L$8 = roleStore;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.Z$0 = canPartnerManage;
                $continuation.label = 3;
                v4 = this.tenantManager.createTenant(name, canPartnerManage != false, false, (Continuation)$continuation);
                ** if (v4 != var52_6) goto lbl128
lbl127:
                // 1 sources

                return var52_6;
lbl128:
                // 1 sources

                ** GOTO lbl146
            }
            case 3: {
                canPartnerManage = $continuation.Z$0;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                roleStore = (RoutingContextRoleStore)$continuation.L$8;
                digest = (MessageDigest)$continuation.L$7;
                errors = (List)$continuation.L$6;
                sessionId = (String)$continuation.L$5;
                utmSource = (String)$continuation.L$4;
                name = (String)$continuation.L$3;
                adminEmail = (String)$continuation.L$2;
                input = (Map)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl146:
                // 2 sources

                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)v4;
                rollbackTenantCreation = 1;
                if (utmSource == null) ** GOTO lbl183
                $continuation.L$0 = this;
                $continuation.L$1 = input;
                $continuation.L$2 = adminEmail;
                $continuation.L$3 = name;
                $continuation.L$4 = sessionId;
                $continuation.L$5 = errors;
                $continuation.L$6 = digest;
                $continuation.L$7 = roleStore;
                $continuation.L$8 = tenant;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.Z$0 = canPartnerManage;
                $continuation.label = 4;
                v5 = this.telemetryLogger.log(new InfraEvent(sessionId, "createAccountUtmSource", utmSource, tenant.getId()), (Continuation)$continuation);
                ** if (v5 != var52_6) goto lbl165
lbl164:
                // 1 sources

                return var52_6;
lbl165:
                // 1 sources

                ** GOTO lbl183
            }
            case 4: {
                canPartnerManage = $continuation.Z$0;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$8;
                roleStore = (RoutingContextRoleStore)$continuation.L$7;
                digest = (MessageDigest)$continuation.L$6;
                errors = (List)$continuation.L$5;
                sessionId = (String)$continuation.L$4;
                name = (String)$continuation.L$3;
                adminEmail = (String)$continuation.L$2;
                input = (Map)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl183:
                // 3 sources

                v6 = var16_23 = (var16_23 = input.get("eventEnrichment")) instanceof Boolean != false ? (Boolean)var16_23 : null;
                if (v6 == null) {
                    var17_24 = "Required value was null.";
                    throw new IllegalStateException(var17_24.toString());
                }
                newEventEnrichment = v6.booleanValue();
                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = roleStore;
                $continuation.L$7 = tenant;
                $continuation.L$8 = null;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.Z$0 = canPartnerManage;
                $continuation.Z$1 = newEventEnrichment;
                $continuation.label = 5;
                v7 = this.configDao.forTenant(tenant.getId()).mutateConfig(Reflection.getOrCreateKotlinClass(EventBridgeConfig.class), (Function1)new Function1<EventBridgeConfig, EventBridgeConfig>(newEventEnrichment != false){
                    final /* synthetic */ boolean $newEventEnrichment;
                    {
                        this.$newEventEnrichment = $newEventEnrichment;
                        super(1);
                    }

                    public final EventBridgeConfig invoke(EventBridgeConfig config) {
                        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
                        return EventBridgeConfig.copy$default((EventBridgeConfig)config, null, (boolean)false, (boolean)this.$newEventEnrichment, null, (int)11, null);
                    }
                }, (Continuation)$continuation);
                ** if (v7 != var52_6) goto lbl205
lbl204:
                // 1 sources

                return var52_6;
lbl205:
                // 1 sources

                ** GOTO lbl223
            }
            case 5: {
                newEventEnrichment = $continuation.Z$1;
                canPartnerManage = $continuation.Z$0;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$7;
                roleStore = (RoutingContextRoleStore)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl223:
                // 2 sources

                invitationLink = "";
                if (canPartnerManage) ** GOTO lbl520
                v8 = adminEmail;
                Intrinsics.checkNotNull((Object)v8);
                cleanAdminEmail = StringsKt.trim((CharSequence)v8).toString();
                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = roleStore;
                $continuation.L$7 = tenant;
                $continuation.L$8 = invitationLink;
                $continuation.L$9 = cleanAdminEmail;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.Z$0 = newEventEnrichment;
                $continuation.label = 6;
                v9 = this.userManager.checkIfUserExists(cleanAdminEmail, (Continuation)$continuation);
                ** if (v9 != var52_6) goto lbl245
lbl244:
                // 1 sources

                return var52_6;
lbl245:
                // 1 sources

                ** GOTO lbl264
            }
            case 6: {
                newEventEnrichment = $continuation.Z$0;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                cleanAdminEmail = (String)$continuation.L$9;
                invitationLink = (String)$continuation.L$8;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$7;
                roleStore = (RoutingContextRoleStore)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl264:
                // 2 sources

                if (((Boolean)v9).booleanValue()) ** GOTO lbl302
                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = roleStore;
                $continuation.L$7 = tenant;
                $continuation.L$8 = invitationLink;
                $continuation.L$9 = cleanAdminEmail;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.Z$0 = newEventEnrichment;
                $continuation.label = 7;
                v10 = this.userManager.createUser(cleanAdminEmail, (Continuation)$continuation);
                ** if (v10 != var52_6) goto lbl282
lbl281:
                // 1 sources

                return var52_6;
lbl282:
                // 1 sources

                ** GOTO lbl301
            }
            case 7: {
                newEventEnrichment = $continuation.Z$0;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                cleanAdminEmail = (String)$continuation.L$9;
                invitationLink = (String)$continuation.L$8;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$7;
                roleStore = (RoutingContextRoleStore)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl301:
                // 2 sources

                rollbackEmptyUserCreation = 1;
lbl302:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = roleStore;
                $continuation.L$7 = tenant;
                $continuation.L$8 = invitationLink;
                $continuation.L$9 = null;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.Z$0 = newEventEnrichment;
                $continuation.label = 8;
                v11 = this.userManager.getUser(cleanAdminEmail, (Continuation)$continuation);
                ** if (v11 != var52_6) goto lbl319
lbl318:
                // 1 sources

                return var52_6;
lbl319:
                // 1 sources

                ** GOTO lbl337
            }
            case 8: {
                newEventEnrichment = $continuation.Z$0;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                invitationLink = (String)$continuation.L$8;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$7;
                roleStore = (RoutingContextRoleStore)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v11 = $result;
lbl337:
                // 2 sources

                userResult = (User)v11;
                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = roleStore;
                $continuation.L$7 = tenant;
                $continuation.L$8 = invitationLink;
                $continuation.L$9 = userResult;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.Z$0 = newEventEnrichment;
                $continuation.label = 9;
                v12 = this.smtpEmailService.isSMTPSetupAndEnabled((Continuation)$continuation);
                ** if (v12 != var52_6) goto lbl355
lbl354:
                // 1 sources

                return var52_6;
lbl355:
                // 1 sources

                ** GOTO lbl374
            }
            case 9: {
                newEventEnrichment = $continuation.Z$0;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                userResult = (User)$continuation.L$9;
                invitationLink = (String)$continuation.L$8;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$7;
                roleStore = (RoutingContextRoleStore)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v12 = $result;
lbl374:
                // 2 sources

                if (!((Boolean)v12).booleanValue()) ** GOTO lbl487
                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = roleStore;
                $continuation.L$7 = tenant;
                $continuation.L$8 = userResult;
                $continuation.L$9 = null;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.Z$0 = newEventEnrichment;
                $continuation.label = 10;
                v13 = this.configDao.readConfigFast(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                ** if (v13 != var52_6) goto lbl392
lbl391:
                // 1 sources

                return var52_6;
lbl392:
                // 1 sources

                ** GOTO lbl410
            }
            case 10: {
                newEventEnrichment = $continuation.Z$0;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                userResult = (User)$continuation.L$8;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$7;
                roleStore = (RoutingContextRoleStore)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v13 = $result;
lbl410:
                // 2 sources

                partnerConfig = (PartnerConfig)v13;
                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = roleStore;
                $continuation.L$7 = tenant;
                $continuation.L$8 = userResult;
                $continuation.L$9 = partnerConfig;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.Z$0 = newEventEnrichment;
                $continuation.label = 11;
                v14 = UserManager.sendEmail$default((UserManager)this.userManager, (String)userResult.getId(), (EmailType)EmailType.ACCOUNT_INVITATION, (String)partnerConfig.getPartnerDisplayName(), (String)tenant.getName(), (boolean)true, null, null, (Continuation)$continuation, (int)96, null);
                ** if (v14 != var52_6) goto lbl428
lbl427:
                // 1 sources

                return var52_6;
lbl428:
                // 1 sources

                ** GOTO lbl447
            }
            case 11: {
                newEventEnrichment = $continuation.Z$0;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                partnerConfig = (PartnerConfig)$continuation.L$9;
                userResult = (User)$continuation.L$8;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$7;
                roleStore = (RoutingContextRoleStore)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v14 = $result;
lbl447:
                // 2 sources

                sendEmailResponse = (SendEmailResponse)v14;
                invitationLink = sendEmailResponse.getInvitationLink();
                if (!sendEmailResponse.getSuccess()) {
                    errors.add(new BadRequestSGException("Failed to send the invitation email. Please update your SMTP configuration: " + sendEmailResponse.getStatusMessage() + ".", null, 2, null));
                }
                if (!newEventEnrichment) ** GOTO lbl487
                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = roleStore;
                $continuation.L$7 = tenant;
                $continuation.L$8 = invitationLink;
                $continuation.L$9 = userResult;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.label = 12;
                v15 = UserManager.sendEmail$default((UserManager)this.userManager, (String)userResult.getId(), (EmailType)EmailType.ADVANCED_MATCHING_ENABLED, (String)partnerConfig.getPartnerDisplayName(), (String)tenant.getName(), (boolean)true, (String)tenant.getId(), null, (Continuation)$continuation, (int)64, null);
                ** if (v15 != var52_6) goto lbl469
lbl468:
                // 1 sources

                return var52_6;
lbl469:
                // 1 sources

                ** GOTO lbl487
            }
            case 12: {
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                userResult = (User)$continuation.L$9;
                invitationLink = (String)$continuation.L$8;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$7;
                roleStore = (RoutingContextRoleStore)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v15 = $result;
lbl487:
                // 4 sources

                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = roleStore;
                $continuation.L$7 = tenant;
                $continuation.L$8 = invitationLink;
                $continuation.L$9 = null;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.label = 13;
                v16 = this.userManager.changeRoleForUser(userResult.getId(), null, AdvertiserRole.Companion.buildAdvertiserRoleName(RoleAction.ADMIN, new TenantId(tenant.getId())), (Continuation)$continuation);
                ** if (v16 != var52_6) goto lbl503
lbl502:
                // 1 sources

                return var52_6;
lbl503:
                // 1 sources

                ** GOTO lbl520
            }
            case 13: {
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                invitationLink = (String)$continuation.L$8;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$7;
                roleStore = (RoutingContextRoleStore)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v16 = $result;
lbl520:
                // 3 sources

                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = roleStore;
                $continuation.L$7 = tenant;
                $continuation.L$8 = invitationLink;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.label = 14;
                v17 = this.configDao.forTenant(tenant.getId()).readConfig(Reflection.getOrCreateKotlinClass(EventBridgeConfig.class), (Continuation)$continuation);
                ** if (v17 != var52_6) goto lbl535
lbl534:
                // 1 sources

                return var52_6;
lbl535:
                // 1 sources

                ** GOTO lbl552
            }
            case 14: {
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                invitationLink = (String)$continuation.L$8;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$7;
                roleStore = (RoutingContextRoleStore)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v17 = $result;
lbl552:
                // 2 sources

                eventEnrichmentStatus = (eventEnrichment = (eventBridgeConfig = (EventBridgeConfig)v17).getEventEnrichment()) != false ? "Yes" : "No";
                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = roleStore;
                $continuation.L$7 = tenant;
                $continuation.L$8 = invitationLink;
                $continuation.L$9 = eventEnrichmentStatus;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.label = 15;
                v18 = this.accountUtils.getTenantStatus(tenant, (Continuation<? super TenantStatus>)$continuation);
                ** if (v18 != var52_6) goto lbl569
lbl568:
                // 1 sources

                return var52_6;
lbl569:
                // 1 sources

                ** GOTO lbl587
            }
            case 15: {
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                eventEnrichmentStatus = (String)$continuation.L$9;
                invitationLink = (String)$continuation.L$8;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$7;
                roleStore = (RoutingContextRoleStore)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v18 = $result;
lbl587:
                // 2 sources

                tenantStatus = (TenantStatus)v18;
                tenantUsage = new TenantUsageDTO(0, 0, null, 0, 0, 0, new TenantUsageByTrafficDTO(0, 0L, false, 0, null, 31, null), false, 191, null);
                rollbackEmptyUserCreation = 0;
                rollbackTenantCreation = 0;
                var29_32 = null;
                var28_33 = tenant.getCanPartnerManage();
                var27_34 = tenantStatus.status;
                var26_35 = tenant.getName();
                var25_36 = tenant.getId();
                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = roleStore;
                $continuation.L$7 = tenant;
                $continuation.L$8 = invitationLink;
                $continuation.L$9 = eventEnrichmentStatus;
                $continuation.L$10 = tenantUsage;
                $continuation.L$11 = var25_36;
                $continuation.L$12 = var26_35;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.I$2 = var27_34;
                $continuation.Z$0 = var28_33;
                $continuation.label = 16;
                v19 = this.tenantQuery.getRoles(new TenantId(tenant.getId()), (Continuation<? super List<RoleDTO>>)$continuation);
                ** if (v19 != var52_6) goto lbl617
lbl616:
                // 1 sources

                return var52_6;
lbl617:
                // 1 sources

                ** GOTO lbl641
            }
            case 16: {
                var28_33 = $continuation.Z$0;
                var27_34 = $continuation.I$2;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                var29_32 = null;
                var26_35 = (String)$continuation.L$12;
                var25_36 = (String)$continuation.L$11;
                tenantUsage = (TenantUsageDTO)$continuation.L$10;
                eventEnrichmentStatus = (String)$continuation.L$9;
                invitationLink = (String)$continuation.L$8;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$7;
                roleStore = (RoutingContextRoleStore)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v19 = $result;
lbl641:
                // 2 sources

                var30_37 = v19;
                var31_38 = tenantUsage;
                var30_37 = (List)var30_37;
                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = roleStore;
                $continuation.L$7 = tenant;
                $continuation.L$8 = invitationLink;
                $continuation.L$9 = eventEnrichmentStatus;
                $continuation.L$10 = var25_36;
                $continuation.L$11 = var26_35;
                $continuation.L$12 = var30_37;
                $continuation.L$13 = var31_38;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.I$2 = var27_34;
                $continuation.Z$0 = var28_33;
                $continuation.label = 17;
                v20 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.MANAGE, (String)tenant.getId(), (RoleStore)((RoleStore)roleStore), (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                ** if (v20 != var52_6) goto lbl666
lbl665:
                // 1 sources

                return var52_6;
lbl666:
                // 1 sources

                ** GOTO lbl691
            }
            case 17: {
                var28_33 = $continuation.Z$0;
                var27_34 = $continuation.I$2;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                var31_38 = (TenantUsageDTO)$continuation.L$13;
                var30_37 = (List)$continuation.L$12;
                var29_32 = null;
                var26_35 = (String)$continuation.L$11;
                var25_36 = (String)$continuation.L$10;
                eventEnrichmentStatus = (String)$continuation.L$9;
                invitationLink = (String)$continuation.L$8;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$7;
                roleStore = (RoutingContextRoleStore)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v20 = $result;
lbl691:
                // 2 sources

                var32_39 = v20;
                var32_40 = (Boolean)var32_39;
                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = roleStore;
                $continuation.L$7 = tenant;
                $continuation.L$8 = invitationLink;
                $continuation.L$9 = eventEnrichmentStatus;
                $continuation.L$10 = var25_36;
                $continuation.L$11 = var26_35;
                $continuation.L$12 = var30_37;
                $continuation.L$13 = var31_38;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.I$2 = var27_34;
                $continuation.Z$0 = var28_33;
                $continuation.Z$1 = var32_40;
                $continuation.label = 18;
                v21 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.VIEW, (String)tenant.getId(), (RoleStore)((RoleStore)roleStore), (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                ** if (v21 != var52_6) goto lbl716
lbl715:
                // 1 sources

                return var52_6;
lbl716:
                // 1 sources

                ** GOTO lbl742
            }
            case 18: {
                var32_40 = $continuation.Z$1;
                var28_33 = $continuation.Z$0;
                var27_34 = $continuation.I$2;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                var31_38 = (TenantUsageDTO)$continuation.L$13;
                var30_37 = (List)$continuation.L$12;
                var29_32 = null;
                var26_35 = (String)$continuation.L$11;
                var25_36 = (String)$continuation.L$10;
                eventEnrichmentStatus = (String)$continuation.L$9;
                invitationLink = (String)$continuation.L$8;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$7;
                roleStore = (RoutingContextRoleStore)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v21 = $result;
lbl742:
                // 2 sources

                var33_41 = v21;
                var33_42 = (Boolean)var33_41;
                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = digest;
                $continuation.L$6 = invitationLink;
                $continuation.L$7 = eventEnrichmentStatus;
                $continuation.L$8 = var25_36;
                $continuation.L$9 = var26_35;
                $continuation.L$10 = var30_37;
                $continuation.L$11 = var31_38;
                $continuation.L$12 = null;
                $continuation.L$13 = null;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.I$2 = var27_34;
                $continuation.Z$0 = var28_33;
                $continuation.Z$1 = var32_40;
                $continuation.Z$2 = var33_42;
                $continuation.label = 19;
                v22 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.ADMIN, (String)tenant.getId(), (RoleStore)((RoleStore)roleStore), (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                ** if (v22 != var52_6) goto lbl768
lbl767:
                // 1 sources

                return var52_6;
lbl768:
                // 1 sources

                ** GOTO lbl793
            }
            case 19: {
                var33_42 = $continuation.Z$2;
                var32_40 = $continuation.Z$1;
                var28_33 = $continuation.Z$0;
                var27_34 = $continuation.I$2;
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                var31_38 = (TenantUsageDTO)$continuation.L$11;
                var30_37 = (List)$continuation.L$10;
                var29_32 = null;
                var26_35 = (String)$continuation.L$9;
                var25_36 = (String)$continuation.L$8;
                eventEnrichmentStatus = (String)$continuation.L$7;
                invitationLink = (String)$continuation.L$6;
                digest = (MessageDigest)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v22 = $result;
lbl793:
                // 2 sources

                var34_43 = v22;
                var37_44 = null;
                var38_45 = 16;
                var39_46 = (Boolean)var34_43;
                var40_47 = var33_42;
                var41_48 = var32_40;
                var42_49 = var31_38;
                var43_50 = var30_37;
                var44_51 = var29_32;
                var45_52 = var28_33;
                var46_53 = var27_34;
                var47_54 = var26_35;
                var48_55 = var25_36;
                var49_56 = eventEnrichmentStatus;
                var50_57 = invitationLink;
                var51_58 = new TenantDTO(var48_55, var47_54, var46_53, var45_52 != false, var44_51, (List)var43_50, var42_49, var41_48 != false, var40_47 != false, var39_46 != false, var38_45, var37_44);
                createTenantResponse = new CreateTenantResponseDTO(var51_58, var50_57, var49_56);
                var23_60 = name;
                var24_61 = Charsets.UTF_8;
                v23 = var23_60.getBytes((Charset)var24_61);
                Intrinsics.checkNotNullExpressionValue((Object)v23, (String)"getBytes(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = adminEmail;
                $continuation.L$2 = name;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = errors;
                $continuation.L$5 = createTenantResponse;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.L$9 = null;
                $continuation.L$10 = null;
                $continuation.L$11 = null;
                $continuation.I$0 = rollbackEmptyUserCreation;
                $continuation.I$1 = rollbackTenantCreation;
                $continuation.label = 20;
                v24 = this.telemetryLogger.log(new InfraEvent(sessionId, "createTenant", "finished", "Name: " + Hex.encodeHexString((byte[])digest.digest(v23))), (Continuation)$continuation);
                ** if (v24 != var52_6) goto lbl832
lbl831:
                // 1 sources

                return var52_6;
lbl832:
                // 1 sources

                ** GOTO lbl846
            }
            case 20: {
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                createTenantResponse = (CreateTenantResponseDTO)$continuation.L$5;
                errors = (List)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v24 = $result;
lbl846:
                // 2 sources

                var23_60 = DataFetcherResult.newResult().data((Object)createTenantResponse).errors(errors).build();
                Intrinsics.checkNotNullExpressionValue((Object)var23_60, (String)"build(...)");
                if (rollbackEmptyUserCreation == 0) ** GOTO lbl868
                $continuation.L$0 = this;
                $continuation.L$1 = name;
                $continuation.L$2 = var23_60;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.I$0 = rollbackTenantCreation;
                $continuation.label = 21;
                v25 = this.userManager.deleteEmptyUser(adminEmail, (Continuation)$continuation);
                if (v25 == var52_6) {
                    return var52_6;
                }
                ** GOTO lbl868
            }
            case 21: {
                rollbackTenantCreation = $continuation.I$0;
                var23_60 = (DataFetcherResult)$continuation.L$2;
                name = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v25 = $result;
lbl868:
                // 3 sources

                if (rollbackTenantCreation != 0 && !((var24_61 = (CharSequence)name) == null || StringsKt.isBlank((CharSequence)var24_61) != false)) {
                    $continuation.L$0 = var23_60;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.L$5 = null;
                    $continuation.label = 22;
                    v26 = this.tenantManager.deleteEmptyTenant(name, (Continuation)$continuation);
                    if (v26 == var52_6) {
                        return var52_6;
                    }
                }
                ** GOTO lbl884
            }
            case 22: {
                var23_60 = (DataFetcherResult)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v26 = $result;
lbl884:
                // 2 sources

                return var23_60;
            }
        }
        catch (Exception e) {
            $continuation.L$0 = this;
            $continuation.L$1 = adminEmail;
            $continuation.L$2 = name;
            $continuation.L$3 = e;
            $continuation.L$4 = null;
            $continuation.L$5 = null;
            $continuation.L$6 = null;
            $continuation.L$7 = null;
            $continuation.L$8 = null;
            $continuation.L$9 = null;
            $continuation.L$10 = null;
            $continuation.L$11 = null;
            $continuation.L$12 = null;
            $continuation.L$13 = null;
            $continuation.I$0 = rollbackEmptyUserCreation;
            $continuation.I$1 = rollbackTenantCreation;
            $continuation.label = 23;
            v27 = this.telemetryLogger.log(new InfraEvent(sessionId, "createTenant", "failure", "Not able to create tenant - " + name + ", exception: " + e.getMessage()), (Continuation)$continuation);
            ** if (v27 != var52_6) goto lbl907
lbl906:
            // 1 sources

            return var52_6;
lbl907:
            // 1 sources

            ** GOTO lbl919
        }
        {
            case 23: {
                rollbackTenantCreation = $continuation.I$1;
                rollbackEmptyUserCreation = $continuation.I$0;
                e = (Exception)$continuation.L$3;
                name = (String)$continuation.L$2;
                adminEmail = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v27 = $result;
lbl919:
                // 2 sources

                throw e;
                {
                    catch (Throwable var10_15) {
                        if (rollbackEmptyUserCreation != 0) {
                            $continuation.L$0 = this;
                            $continuation.L$1 = name;
                            $continuation.L$2 = var10_15;
                            $continuation.L$3 = null;
                            $continuation.L$4 = null;
                            $continuation.L$5 = null;
                            $continuation.L$6 = null;
                            $continuation.L$7 = null;
                            $continuation.L$8 = null;
                            $continuation.L$9 = null;
                            $continuation.L$10 = null;
                            $continuation.L$11 = null;
                            $continuation.L$12 = null;
                            $continuation.L$13 = null;
                            $continuation.I$0 = rollbackTenantCreation;
                            $continuation.label = 24;
                            v28 = this.userManager.deleteEmptyUser(adminEmail, (Continuation)$continuation);
                            if (v28 == var52_6) {
                                return var52_6;
                            }
                        }
                        ** GOTO lbl949
                    }
                }
            }
            case 24: {
                rollbackTenantCreation = $continuation.I$0;
                var10_16 = (Throwable)$continuation.L$2;
                name = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v28 = $result;
lbl949:
                // 2 sources

                if (rollbackTenantCreation != 0 && !((var11_21 = (CharSequence)name) == null || StringsKt.isBlank((CharSequence)var11_21) != false)) {
                    $continuation.L$0 = var10_16;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.L$5 = null;
                    $continuation.L$6 = null;
                    $continuation.L$7 = null;
                    $continuation.L$8 = null;
                    $continuation.L$9 = null;
                    $continuation.L$10 = null;
                    $continuation.L$11 = null;
                    $continuation.L$12 = null;
                    $continuation.L$13 = null;
                    $continuation.label = 25;
                    v29 = this.tenantManager.deleteEmptyTenant(name, (Continuation)$continuation);
                    if (v29 == var52_6) {
                        return var52_6;
                    }
                }
                ** GOTO lbl973
            }
            case 25: {
                var10_16 = (Throwable)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v29 = $result;
lbl973:
                // 2 sources

                throw var10_16;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataFetcherResult<CreateTenantResponseDTO>>> createTenant() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<CreateTenantResponseDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ TenantMutations this$0;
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
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = TenantMutations.access$createTenantInternal(this.this$0, (Map)object3, VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<CreateTenantResponseDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Exception decompiling
     */
    private final Object updateTenantInternal(Map<String, ? extends Object> var1_1, DataFetchingEnvironment var2_2, Continuation<? super TenantMutationResponse> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[SWITCH], 19[CASE]], but top level block is 7[TRYBLOCK]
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

    @NotNull
    public final DataFetcher<CompletionStage<TenantMutationResponse>> updateTenant() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super TenantMutationResponse>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ TenantMutations this$0;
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
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = TenantMutations.access$updateTenantInternal(this.this$0, (Map)object3, env, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super TenantMutationResponse> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateTenantStatusInternal(Map<String, ? extends Object> var1_1, DataFetchingEnvironment var2_2, Continuation<? super TenantMutationResponse> $completion) {
        if (!($completion instanceof updateTenantStatusInternal.1)) ** GOTO lbl-1000
        var16_4 = $completion;
        if ((var16_4.label & -2147483648) != 0) {
            var16_4.label -= -2147483648;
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
                final /* synthetic */ TenantMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantMutations.access$updateTenantStatusInternal(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                sessionId = String.valueOf(Clock.systemUTC().millis());
                tenantId = (String)request.get("tenantId");
                $continuation.L$0 = this;
                $continuation.L$1 = request;
                $continuation.L$2 = env;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = tenantId;
                $continuation.label = 1;
                v0 = this.telemetryLogger.log(new InfraEvent(sessionId, "updateTenantStatus", "started", "TenantId: " + tenantId), (Continuation)$continuation);
                ** if (v0 != var17_6) goto lbl25
lbl24:
                // 1 sources

                return var17_6;
lbl25:
                // 1 sources

                ** GOTO lbl36
            }
            case 1: {
                tenantId = (String)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                env = (DataFetchingEnvironment)$continuation.L$2;
                request = (Map)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl36:
                // 2 sources

                if ((var6_11 = (CharSequence)tenantId) == null || StringsKt.isBlank((CharSequence)var6_11) != false) {
                    throw new BadRequestSGException("TenantId cannot be null or empty", null, 2, null);
                }
                status = (Integer)request.get("status");
                if (status == null) {
                    throw new BadRequestSGException("Status is required", null, 2, null);
                }
                if (!TenantStatus.isValidStatus((int)status)) ** GOTO lbl44
                var7_12 = TenantStatus.PENDING_CONFIGURATION.status;
                if (status != var7_12) ** GOTO lbl45
lbl44:
                // 2 sources

                throw new BadRequestSGException("Invalid account status", null, 2, null);
lbl45:
                // 1 sources

                $continuation.L$0 = this;
                $continuation.L$1 = request;
                $continuation.L$2 = env;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = tenantId;
                $continuation.L$5 = status;
                $continuation.label = 2;
                v1 = this.tenantManager.getTenant(tenantId, (Continuation)$continuation);
                ** if (v1 != var17_6) goto lbl55
lbl54:
                // 1 sources

                return var17_6;
lbl55:
                // 1 sources

                ** GOTO lbl67
            }
            case 2: {
                status = (Integer)$continuation.L$5;
                tenantId = (String)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                env = (DataFetchingEnvironment)$continuation.L$2;
                request = (Map)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl67:
                // 2 sources

                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)v1;
                $continuation.L$0 = this;
                $continuation.L$1 = request;
                $continuation.L$2 = env;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = tenantId;
                $continuation.L$5 = status;
                $continuation.L$6 = tenant;
                $continuation.label = 3;
                v2 = this.userManager.getUsersForTenant(tenantId, (Continuation)$continuation);
                ** if (v2 != var17_6) goto lbl79
lbl78:
                // 1 sources

                return var17_6;
lbl79:
                // 1 sources

                ** GOTO lbl92
            }
            case 3: {
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$6;
                status = (Integer)$continuation.L$5;
                tenantId = (String)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                env = (DataFetchingEnvironment)$continuation.L$2;
                request = (Map)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl92:
                // 2 sources

                $this$any$iv = (Iterable)v2;
                $i$f$any = 0;
                if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl97
                v3 = false;
                ** GOTO lbl104
lbl97:
                // 2 sources

                for (T element$iv : $this$any$iv) {
                    it = (User)element$iv;
                    $i$a$-any-TenantMutations$updateTenantStatusInternal$activeUserExist$1 = false;
                    if (!(it.getStatus() == UserStatus.ACTIVATED)) continue;
                    v3 = true;
                    ** GOTO lbl104
                }
                v3 = activeUserExist = false;
lbl104:
                // 3 sources

                if (activeUserExist) ** GOTO lbl-1000
                v4 = status;
                $i$f$any = TenantStatus.ACTIVE.status;
                if (v4 != null && v4 == $i$f$any && !tenant.getCanPartnerManage()) {
                    v5 = TenantStatus.PENDING_CONFIGURATION.status;
                } else lbl-1000:
                // 2 sources

                {
                    v5 = status;
                }
                tenantStatus = v5;
                $continuation.L$0 = this;
                $continuation.L$1 = request;
                $continuation.L$2 = env;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = tenantId;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.label = 4;
                v6 = this.tenantManager.updateTenant(tenantId, tenant.getName(), Boxing.boxInt((int)tenantStatus), Boxing.boxBoolean((boolean)tenant.getCanPartnerManage()), Boxing.boxBoolean((boolean)tenant.isSGWTermsAccepted()), (Continuation)$continuation);
                ** if (v6 != var17_6) goto lbl123
lbl122:
                // 1 sources

                return var17_6;
lbl123:
                // 1 sources

                ** GOTO lbl134
            }
            case 4: {
                tenantId = (String)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                env = (DataFetchingEnvironment)$continuation.L$2;
                request = (Map)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl134:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = request;
                $continuation.L$2 = sessionId;
                $continuation.L$3 = tenantId;
                $continuation.L$4 = null;
                $continuation.label = 5;
                v7 = this.tenantQuery.getTenantDTO(tenantId, true, env, false, (Continuation<? super TenantDTO>)$continuation);
                ** if (v7 != var17_6) goto lbl143
lbl142:
                // 1 sources

                return var17_6;
lbl143:
                // 1 sources

                ** GOTO lbl153
            }
            case 5: {
                tenantId = (String)$continuation.L$3;
                sessionId = (String)$continuation.L$2;
                request = (Map)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl153:
                // 2 sources

                updatedTenant = (TenantDTO)v7;
                $continuation.L$0 = this;
                $continuation.L$1 = request;
                $continuation.L$2 = sessionId;
                $continuation.L$3 = updatedTenant;
                $continuation.label = 6;
                v8 = this.telemetryLogger.log(new InfraEvent(sessionId, "updateTenantStatus", "finished", "TenantId: " + tenantId), (Continuation)$continuation);
                ** if (v8 != var17_6) goto lbl162
lbl161:
                // 1 sources

                return var17_6;
lbl162:
                // 1 sources

                ** GOTO lbl172
            }
            case 6: {
                updatedTenant = (TenantDTO)$continuation.L$3;
                sessionId = (String)$continuation.L$2;
                request = (Map)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v8 = $result;
lbl172:
                    // 2 sources

                    return new TenantMutationResponse(updatedTenant);
                }
                catch (Exception e) {
                    $continuation.L$0 = e;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.L$5 = null;
                    $continuation.L$6 = null;
                    $continuation.label = 7;
                    v9 = this.telemetryLogger.log(new InfraEvent(sessionId, "updateTenantStatus", "failure", "Not able to update tenant status - " + request.get("tenantId") + ", exception: " + e.getMessage()), (Continuation)$continuation);
                    if (v9 == var17_6) {
                        return var17_6;
                    }
                    ** GOTO lbl190
                }
            }
            case 7: {
                e = (Exception)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl190:
                // 2 sources

                throw e;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<TenantMutationResponse>> updateTenantStatus() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super TenantMutationResponse>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ TenantMutations this$0;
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
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = TenantMutations.access$updateTenantStatusInternal(this.this$0, (Map)object3, env, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super TenantMutationResponse> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object deleteTenantInternal(String var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof deleteTenantInternal.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantMutations.access$deleteTenantInternal(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                sessionId = String.valueOf(Clock.systemUTC().millis());
                if (StringsKt.isBlank((CharSequence)tenantId)) {
                    throw new BadRequestSGException("TenantId cannot be null or empty", null, 2, null);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sessionId;
                $continuation.label = 1;
                v0 = this.telemetryLogger.log(new InfraEvent(sessionId, "deleteTenant", "started", "TenantId: " + tenantId), (Continuation)$continuation);
                ** if (v0 != var7_5) goto lbl24
lbl23:
                // 1 sources

                return var7_5;
lbl24:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                sessionId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sessionId;
                $continuation.label = 2;
                v1 = this.openBridgeConfigurationClient.offboardAllOpenBridgeForTenant(tenantId, this.clusterMetadata.getInstanceId(), (Continuation)$continuation);
                ** if (v1 != var7_5) goto lbl40
lbl39:
                // 1 sources

                return var7_5;
lbl40:
                // 1 sources

                ** GOTO lbl49
            }
            case 2: {
                sessionId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl49:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sessionId;
                $continuation.label = 3;
                v2 = this.removeTenantPipelines(tenantId, (Continuation<? super Unit>)$continuation);
                ** if (v2 != var7_5) goto lbl56
lbl55:
                // 1 sources

                return var7_5;
lbl56:
                // 1 sources

                ** GOTO lbl65
            }
            case 3: {
                sessionId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl65:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sessionId;
                $continuation.label = 4;
                v3 = this.removeTenantSpecificIngress(tenantId, (Continuation<? super Unit>)$continuation);
                ** if (v3 != var7_5) goto lbl72
lbl71:
                // 1 sources

                return var7_5;
lbl72:
                // 1 sources

                ** GOTO lbl81
            }
            case 4: {
                sessionId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl81:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sessionId;
                $continuation.label = 5;
                v4 = this.tenantManager.deleteTenant(tenantId, (Continuation)$continuation);
                ** if (v4 != var7_5) goto lbl88
lbl87:
                // 1 sources

                return var7_5;
lbl88:
                // 1 sources

                ** GOTO lbl97
            }
            case 5: {
                sessionId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl97:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sessionId;
                $continuation.label = 6;
                v5 = this.removeTenantSpecificMetrics(tenantId, (Continuation<? super Unit>)$continuation);
                ** if (v5 != var7_5) goto lbl104
lbl103:
                // 1 sources

                return var7_5;
lbl104:
                // 1 sources

                ** GOTO lbl113
            }
            case 6: {
                sessionId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl113:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sessionId;
                $continuation.label = 7;
                v6 = this.telemetryLogger.log(new InfraEvent(sessionId, "deleteTenant", "finished", "TenantId: " + tenantId), (Continuation)$continuation);
                ** if (v6 != var7_5) goto lbl120
lbl119:
                // 1 sources

                return var7_5;
lbl120:
                // 1 sources

                ** GOTO lbl129
            }
            case 7: {
                sessionId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v6 = $result;
lbl129:
                    // 2 sources

                    return Boxing.boxBoolean((boolean)true);
                }
                catch (Exception e) {
                    $continuation.L$0 = e;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.label = 8;
                    v7 = this.telemetryLogger.log(new InfraEvent((String)var3_6, "deleteTenant", "failure", "Not able to delete tenant - " + tenantId + ", exception: " + e.getMessage()), (Continuation)$continuation);
                    if (v7 == var7_5) {
                        return var7_5;
                    }
                    ** GOTO lbl143
                }
            }
            case 8: {
                e = (Exception)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl143:
                // 2 sources

                throw e;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object removeTenantSpecificMetrics(String var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof removeTenantSpecificMetrics.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ TenantMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantMutations.access$removeTenantSpecificMetrics(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                if (v0 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                $this$forEach$iv = (Iterable)v0;
                $i$f$forEach = false;
                var5_8 = $this$forEach$iv.iterator();
lbl27:
                // 3 sources

                while (var5_8.hasNext()) {
                    element$iv = var5_8.next();
                    dataSource = (DataSourceConfig)element$iv;
                    $i$a$-forEach-TenantMutations$removeTenantSpecificMetrics$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = var5_8;
                    $continuation.label = 2;
                    v1 = this.metricsAggregator.removeEvents(dataSource.getId(), (Continuation)$continuation);
                    if (v1 != var11_5) continue;
                    return var11_5;
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-TenantMutations$removeTenantSpecificMetrics$2 = false;
                var5_8 = (Iterator<T>)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
                ** GOTO lbl27
            }
        }
        $continuation.L$0 = this;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.label = 3;
        v2 = this.dataDestinationDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
        if (v2 == var11_5) {
            return var11_5;
        }
        ** GOTO lbl60
        {
            case 3: {
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl60:
                // 2 sources

                $this$forEach$iv = (Iterable)v2;
                $i$f$forEach = false;
                var5_8 = $this$forEach$iv.iterator();
lbl63:
                // 3 sources

                while (var5_8.hasNext()) {
                    element$iv = var5_8.next();
                    dataDestination = (DataDestinationConfig)element$iv;
                    $i$a$-forEach-TenantMutations$removeTenantSpecificMetrics$3 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = var5_8;
                    $continuation.label = 4;
                    v3 = this.metricsAggregator.removeEvents(dataDestination.getId(), (Continuation)$continuation);
                    if (v3 != var11_5) continue;
                    return var11_5;
                }
                break;
            }
            case 4: {
                $i$f$forEach = false;
                $i$a$-forEach-TenantMutations$removeTenantSpecificMetrics$3 = false;
                var5_8 = (Iterator)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
                ** GOTO lbl63
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object removeTenantSpecificIngress(String var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof removeTenantSpecificIngress.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ TenantMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantMutations.access$removeTenantSpecificIngress(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = (v2 /* !! */  = (Tenant)v0) != null && (v2 /* !! */  = v2 /* !! */ .getIngressDomains()) != null ? (TenantIngressDomain)CollectionsKt.firstOrNull((List)v2 /* !! */ ) : (existingIngress = null);
                if (existingIngress == null) break;
                var4_7 = existingIngress.getIngressDomain();
                Intrinsics.checkNotNullExpressionValue((Object)var4_7, (String)"getIngressDomain(...)");
                $continuation.L$0 = null;
                $continuation.label = 2;
                v3 = this.ingressDomainService.deleteIngressDomain(var4_7, (Continuation)$continuation);
                if (v3 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl35
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl35:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object removeTenantPipelines(String var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof removeTenantPipelines.1)) ** GOTO lbl-1000
        var17_3 = $completion;
        if ((var17_3.label & -2147483648) != 0) {
            var17_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ TenantMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantMutations.access$removeTenantPipelines(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var18_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.pipelineDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                if (v0 == var18_5) {
                    return var18_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                pipelines = (List)v0;
                $this$map$iv = pipelines;
                $i$f$map = false;
                var6_10 = $this$map$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var9_17 = $this$mapTo$iv$iv.iterator();
lbl31:
                // 2 sources

                while (var9_17.hasNext()) {
                    item$iv$iv /* !! */  = var9_17.next();
                    var11_22 = (PipelineConfig)item$iv$iv /* !! */ ;
                    var15_27 = destination$iv$iv /* !! */ ;
                    $i$a$-map-TenantMutations$removeTenantPipelines$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = destination$iv$iv /* !! */ ;
                    $continuation.L$3 = var9_17;
                    $continuation.L$4 = var15_27;
                    $continuation.label = 2;
                    v1 = PipelineDbDao.DefaultImpls.delete$default((PipelineDbDao)this.pipelineDbDao, (String)tenantId, (PipelineConfig)pipeline, (boolean)false, (boolean)false, (Continuation)$continuation, (int)12, null);
                    if (v1 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl58
                }
                break;
            }
            case 2: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-TenantMutations$removeTenantPipelines$2 = false;
                var15_27 = (Collection)$continuation.L$4;
                var9_17 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv /* !! */  = (Collection)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl58:
                // 2 sources

                var15_27.add(Unit.INSTANCE);
                ** GOTO lbl31
            }
        }
        (List)destination$iv$iv /* !! */ ;
        $continuation.L$0 = this;
        $continuation.L$1 = tenantId;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.label = 3;
        v2 = this.dataSourceDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
        if (v2 == var18_5) {
            return var18_5;
        }
        ** GOTO lbl79
        {
            case 3: {
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl79:
                // 2 sources

                sources = (List)v2;
                $this$map$iv = sources;
                $i$f$map = false;
                destination$iv$iv /* !! */  = $this$map$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                item$iv$iv /* !! */  = $this$mapTo$iv$iv.iterator();
lbl86:
                // 2 sources

                while (item$iv$iv /* !! */ .hasNext()) {
                    item$iv$iv = item$iv$iv /* !! */ .next();
                    $i$a$-map-TenantMutations$removeTenantPipelines$2 = (DataSourceConfig)item$iv$iv;
                    var15_27 = destination$iv$iv /* !! */ ;
                    $i$a$-map-TenantMutations$removeTenantPipelines$3 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = destination$iv$iv /* !! */ ;
                    $continuation.L$3 = item$iv$iv /* !! */ ;
                    $continuation.L$4 = var15_27;
                    $continuation.label = 4;
                    v3 = this.dataSourceDbDao.delete(tenantId, source.getId(), (Continuation)$continuation);
                    if (v3 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl113
                }
                break;
            }
            case 4: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-TenantMutations$removeTenantPipelines$3 = false;
                var15_27 = (Collection)$continuation.L$4;
                item$iv$iv /* !! */  = (Iterator<T>)$continuation.L$3;
                destination$iv$iv /* !! */  = (Collection)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl113:
                // 2 sources

                var15_27.add(Unit.INSTANCE);
                ** GOTO lbl86
            }
        }
        (List)destination$iv$iv /* !! */ ;
        $continuation.L$0 = this;
        $continuation.L$1 = tenantId;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.label = 5;
        v4 = this.dataDestinationDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
        if (v4 == var18_5) {
            return var18_5;
        }
        ** GOTO lbl134
        {
            case 5: {
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl134:
                // 2 sources

                destinations = (List)v4;
                $this$map$iv = destinations;
                $i$f$map = false;
                destination$iv$iv /* !! */  = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var11_22 = $this$mapTo$iv$iv.iterator();
lbl141:
                // 2 sources

                while (var11_22.hasNext()) {
                    item$iv$iv = var11_22.next();
                    $i$a$-map-TenantMutations$removeTenantPipelines$3 = (DataDestinationConfig)item$iv$iv;
                    var15_27 = destination$iv$iv;
                    $i$a$-map-TenantMutations$removeTenantPipelines$4 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var11_22;
                    $continuation.L$4 = var15_27;
                    $continuation.label = 6;
                    v5 = this.dataDestinationDbDao.delete(tenantId, destination.getId(), (Continuation)$continuation);
                    if (v5 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl168
                }
                break;
            }
            case 6: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-TenantMutations$removeTenantPipelines$4 = false;
                var15_27 = (Collection)$continuation.L$4;
                var11_22 = (PipelineConfig)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl168:
                // 2 sources

                var15_27.add(Unit.INSTANCE);
                ** GOTO lbl141
            }
        }
        (List)destination$iv$iv;
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> deleteTenant() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ TenantMutations this$0;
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
                        Object object3 = env.getArgument("tenantId");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = TenantMutations.access$deleteTenantInternal(this.this$0, (String)object3, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ Object access$createTenantInternal(TenantMutations $this, Map input, RoutingContext ctx, Continuation $completion) {
        return $this.createTenantInternal(input, ctx, (Continuation<? super DataFetcherResult<CreateTenantResponseDTO>>)$completion);
    }

    public static final /* synthetic */ Object access$updateTenantInternal(TenantMutations $this, Map request, DataFetchingEnvironment env, Continuation $completion) {
        return $this.updateTenantInternal(request, env, (Continuation<? super TenantMutationResponse>)$completion);
    }

    public static final /* synthetic */ Object access$updateTenantStatusInternal(TenantMutations $this, Map request, DataFetchingEnvironment env, Continuation $completion) {
        return $this.updateTenantStatusInternal(request, env, (Continuation<? super TenantMutationResponse>)$completion);
    }

    public static final /* synthetic */ Object access$deleteTenantInternal(TenantMutations $this, String tenantId, Continuation $completion) {
        return $this.deleteTenantInternal(tenantId, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$removeTenantSpecificMetrics(TenantMutations $this, String tenantId, Continuation $completion) {
        return $this.removeTenantSpecificMetrics(tenantId, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$removeTenantSpecificIngress(TenantMutations $this, String tenantId, Continuation $completion) {
        return $this.removeTenantSpecificIngress(tenantId, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$removeTenantPipelines(TenantMutations $this, String tenantId, Continuation $completion) {
        return $this.removeTenantPipelines(tenantId, (Continuation<? super Unit>)$completion);
    }
}

