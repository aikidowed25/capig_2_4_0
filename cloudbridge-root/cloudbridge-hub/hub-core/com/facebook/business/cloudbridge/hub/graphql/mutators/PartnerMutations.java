/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException
 *  com.facebook.business.cloudbridge.commons.web.error.SGException
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.ESTUtils
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.email.EmailType
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.email.SendEmailResponse
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSMTPConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SignalsGatewayPluginConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  com.facebook.cloudbridge.plugin.PluginStatusManager
 *  com.facebook.cloudbridge.plugin.dataobjects.UpdatePluginResultDTO
 *  graphql.execution.DataFetcherResult
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  io.netty.handler.codec.http.HttpStatusClass
 *  io.vertx.ext.auth.User
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException;
import com.facebook.business.cloudbridge.commons.web.error.SGException;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.ESTUtils;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.email.EmailType;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.email.SendEmailResponse;
import com.facebook.business.cloudbridge.hub.graphql.data.account.PartnerSMTPDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.SMTPStatusDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TwoFactorAuthenticationDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.autoscalelimits.DataPipelineBasedAutoscaleLimitsDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.autoscalelimits.EventBasedAutoscaleLimitsDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareApiTokenUpdater;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareZoneIdRefresher;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainUpdater;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareTokenAndZoneIdSaveResult;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareZoneIdRefreshResult;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SaveDomainResult;
import com.facebook.business.cloudbridge.hub.graphql.mutators.PartnerMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.dataPipelineBasedScale.DataPipelineBasedAutoscaleLimitsMutator;
import com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.eventBasedScale.EventBasedAutoscaleLimitsMutator;
import com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.nodeBasedScale.NodeBasedAutoscaleLimitsMutator;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSMTPConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SignalsGatewayPluginConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import com.facebook.cloudbridge.plugin.PluginStatusManager;
import com.facebook.cloudbridge.plugin.dataobjects.UpdatePluginResultDTO;
import graphql.execution.DataFetcherResult;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.netty.handler.codec.http.HttpStatusClass;
import io.vertx.ext.auth.User;
import io.vertx.ext.web.RoutingContext;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00da\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u008f\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u00a2\u0006\u0002\u0010$J\u0012\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&J&\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020-H\u0082@\u00a2\u0006\u0002\u0010.J\u0012\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&J&\u00100\u001a\u00020(2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u000202H\u0082@\u00a2\u0006\u0002\u00105J\u0012\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070'0&J\u000e\u00108\u001a\u000207H\u0082@\u00a2\u0006\u0002\u00109J\u0012\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&J\u0016\u0010;\u001a\u00020(2\u0006\u0010<\u001a\u00020(H\u0082@\u00a2\u0006\u0002\u0010=J\u000e\u0010>\u001a\u000207H\u0082@\u00a2\u0006\u0002\u00109J\u0012\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0'0&J\u0012\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0'0&J\u0012\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070'0&J\"\u0010D\u001a\u0002072\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u00010FH\u0082@\u00a2\u0006\u0002\u0010GJ\u0012\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&J.\u0010I\u001a\u00020(2\u0006\u0010,\u001a\u00020-2\u0006\u0010J\u001a\u0002022\u0006\u00101\u001a\u0002022\u0006\u0010K\u001a\u000202H\u0082@\u00a2\u0006\u0002\u0010LJ\u0012\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0'0&J\"\u0010O\u001a\u00020N2\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u00010FH\u0082@\u00a2\u0006\u0002\u0010GJ\u0012\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&J\u0012\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0'0&J\u001a\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010U0T0'0&J\u001a\u0010\f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010V0T0'0&J\u0012\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&J\u0016\u0010X\u001a\u00020(2\u0006\u0010Y\u001a\u000202H\u0082@\u00a2\u0006\u0002\u0010ZJ\u0018\u0010[\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\\0T0'0&J\u0012\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020^0'0&J\u0016\u0010_\u001a\u00020^2\u0006\u0010`\u001a\u00020(H\u0082@\u00a2\u0006\u0002\u0010=R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006a"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/PartnerMutations;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "smtpEmailService", "Lcom/facebook/business/cloudbridge/email/SMTPEmailService;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "nodeBasedAutoscaleLimitsMutator", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/autoscalelimits/nodeBasedScale/NodeBasedAutoscaleLimitsMutator;", "updateEventBasedAutoscaleLimits", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/autoscalelimits/eventBasedScale/EventBasedAutoscaleLimitsMutator;", "updateDataPipelineBasedAutoscaleLimits", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/autoscalelimits/dataPipelineBasedScale/DataPipelineBasedAutoscaleLimitsMutator;", "cloudflareApiTokenUpdater", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareApiTokenUpdater;", "cloudflareZoneIdRefresher", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareZoneIdRefresher;", "domainUpdater", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainUpdater;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "pluginStatusManager", "Lcom/facebook/cloudbridge/plugin/PluginStatusManager;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "openBridgeClient", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/email/SMTPEmailService;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/autoscalelimits/nodeBasedScale/NodeBasedAutoscaleLimitsMutator;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/autoscalelimits/eventBasedScale/EventBasedAutoscaleLimitsMutator;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/autoscalelimits/dataPipelineBasedScale/DataPipelineBasedAutoscaleLimitsMutator;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareApiTokenUpdater;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareZoneIdRefresher;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainUpdater;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/cloudbridge/plugin/PluginStatusManager;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;)V", "acceptSignalsGatewayTerms", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "", "acceptSignalsGatewayTermsInternal", "isUpgrade", "shouldEnableOutBoundPlugins", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(ZZLio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activatePartner", "activatePartnerInternal", "partnerName", "", "partnerBusinessId", "fbeExternalId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanupEmailConfiguration", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerSMTPDTO;", "cleanupEmailConfigurationInternal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPluginState", "confirmPluginStateInternal", "pluginStatus", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSMTPConfiguration", "refreshCloudflareZoneId", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareZoneIdRefreshResult;", "saveDomain", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SaveDomainResult;", "saveSMTPConfiguration", "saveSMTPConfigurationInternal", "request", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEmail", "sendEmailInternal", "emailTypeShorthand", "tenantAccountName", "(Lio/vertx/ext/web/RoutingContext;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update2FAConfiguration", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TwoFactorAuthenticationDTO;", "update2FAConfigurationInternal", "input", "updateAutoscaleLimits", "updateCloudflareApiToken", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareTokenAndZoneIdSaveResult;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/autoscalelimits/DataPipelineBasedAutoscaleLimitsDTO;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/autoscalelimits/EventBasedAutoscaleLimitsDTO;", "updatePartnerName", "updatePartnerNameInternal", "partnerDisplayName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePlugin", "Lcom/facebook/cloudbridge/plugin/dataobjects/UpdatePluginResultDTO;", "updateSMTPEnabled", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SMTPStatusDTO;", "updateSMTPEnabledInternal", "smtpEnabled", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPartnerMutations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerMutations.kt\ncom/facebook/business/cloudbridge/hub/graphql/mutators/PartnerMutations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,406:1\n1863#2,2:407\n*S KotlinDebug\n*F\n+ 1 PartnerMutations.kt\ncom/facebook/business/cloudbridge/hub/graphql/mutators/PartnerMutations\n*L\n112#1:407,2\n*E\n"})
public final class PartnerMutations {
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final SMTPEmailService smtpEmailService;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final NodeBasedAutoscaleLimitsMutator nodeBasedAutoscaleLimitsMutator;
    @NotNull
    private final EventBasedAutoscaleLimitsMutator updateEventBasedAutoscaleLimits;
    @NotNull
    private final DataPipelineBasedAutoscaleLimitsMutator updateDataPipelineBasedAutoscaleLimits;
    @NotNull
    private final CloudflareApiTokenUpdater cloudflareApiTokenUpdater;
    @NotNull
    private final CloudflareZoneIdRefresher cloudflareZoneIdRefresher;
    @NotNull
    private final DomainUpdater domainUpdater;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final PluginStatusManager pluginStatusManager;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final DataDestinationDbDao dataDestinationDbDao;
    @NotNull
    private final OpenBridgeClient openBridgeClient;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final DomainHelper domainHelper;

    @Inject
    public PartnerMutations(@NotNull ConfigDao configDao, @NotNull UserManager userManager, @NotNull SMTPEmailService smtpEmailService, @NotNull CloudBridgeScopes scopes, @NotNull NodeBasedAutoscaleLimitsMutator nodeBasedAutoscaleLimitsMutator, @NotNull EventBasedAutoscaleLimitsMutator updateEventBasedAutoscaleLimits2, @NotNull DataPipelineBasedAutoscaleLimitsMutator updateDataPipelineBasedAutoscaleLimits2, @NotNull CloudflareApiTokenUpdater cloudflareApiTokenUpdater, @NotNull CloudflareZoneIdRefresher cloudflareZoneIdRefresher, @NotNull DomainUpdater domainUpdater, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull PluginStatusManager pluginStatusManager, @NotNull TenantDbDao tenantDbDao, @NotNull DataDestinationDbDao dataDestinationDbDao, @NotNull OpenBridgeClient openBridgeClient, @NotNull ClusterMetadata clusterMetadata, @NotNull DomainHelper domainHelper) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)smtpEmailService, (String)"smtpEmailService");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)nodeBasedAutoscaleLimitsMutator, (String)"nodeBasedAutoscaleLimitsMutator");
        Intrinsics.checkNotNullParameter((Object)updateEventBasedAutoscaleLimits2, (String)"updateEventBasedAutoscaleLimits");
        Intrinsics.checkNotNullParameter((Object)updateDataPipelineBasedAutoscaleLimits2, (String)"updateDataPipelineBasedAutoscaleLimits");
        Intrinsics.checkNotNullParameter((Object)cloudflareApiTokenUpdater, (String)"cloudflareApiTokenUpdater");
        Intrinsics.checkNotNullParameter((Object)cloudflareZoneIdRefresher, (String)"cloudflareZoneIdRefresher");
        Intrinsics.checkNotNullParameter((Object)domainUpdater, (String)"domainUpdater");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)pluginStatusManager, (String)"pluginStatusManager");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        Intrinsics.checkNotNullParameter((Object)openBridgeClient, (String)"openBridgeClient");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        this.configDao = configDao;
        this.userManager = userManager;
        this.smtpEmailService = smtpEmailService;
        this.scopes = scopes;
        this.nodeBasedAutoscaleLimitsMutator = nodeBasedAutoscaleLimitsMutator;
        this.updateEventBasedAutoscaleLimits = updateEventBasedAutoscaleLimits2;
        this.updateDataPipelineBasedAutoscaleLimits = updateDataPipelineBasedAutoscaleLimits2;
        this.cloudflareApiTokenUpdater = cloudflareApiTokenUpdater;
        this.cloudflareZoneIdRefresher = cloudflareZoneIdRefresher;
        this.domainUpdater = domainUpdater;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.pluginStatusManager = pluginStatusManager;
        this.tenantDbDao = tenantDbDao;
        this.dataDestinationDbDao = dataDestinationDbDao;
        this.openBridgeClient = openBridgeClient;
        this.clusterMetadata = clusterMetadata;
        this.domainHelper = domainHelper;
    }

    /*
     * Unable to fully structure code
     */
    private final Object activatePartnerInternal(String var1_1, String var2_2, String var3_3, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof activatePartnerInternal.1)) ** GOTO lbl-1000
        var6_5 = $completion;
        if ((var6_5.label & -2147483648) != 0) {
            var6_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ PartnerMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerMutations.access$activatePartnerInternal(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Function1)new Function1<PartnerConfig, PartnerConfig>((String)partnerName, (String)partnerBusinessId, (String)fbeExternalId){
                    final /* synthetic */ String $partnerName;
                    final /* synthetic */ String $partnerBusinessId;
                    final /* synthetic */ String $fbeExternalId;
                    {
                        this.$partnerName = $partnerName;
                        this.$partnerBusinessId = $partnerBusinessId;
                        this.$fbeExternalId = $fbeExternalId;
                        super(1);
                    }

                    public final PartnerConfig invoke(PartnerConfig config) {
                        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
                        return PartnerConfig.copy$default((PartnerConfig)config, (String)this.$partnerName, (String)this.$partnerName, (String)this.$partnerBusinessId, (String)this.$fbeExternalId, (boolean)false, (boolean)false, (boolean)false, (boolean)false, (boolean)false, null, (boolean)false, null, null, null, (int)16368, null);
                    }
                }, (Continuation)$continuation);
                if (v0 == var7_7) {
                    return var7_7;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> activatePartner() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerMutations this$0;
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
                        Object object3 = env.getArgument("partnerName");
                        Intrinsics.checkNotNull((Object)object3);
                        String string = (String)object3;
                        Object object4 = env.getArgument("businessId");
                        Intrinsics.checkNotNull((Object)object4);
                        String string2 = (String)object4;
                        Object object5 = env.getArgument("externalId");
                        Intrinsics.checkNotNull((Object)object5);
                        this.label = 1;
                        Object object6 = PartnerMutations.access$activatePartnerInternal(this.this$0, string, string2, (String)object5, (Continuation)this);
                        if (object6 != object2) return object6;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object6 = $result;
                        return object6;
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

    /*
     * Exception decompiling
     */
    private final Object acceptSignalsGatewayTermsInternal(boolean var1_1, boolean var2_2, RoutingContext var3_3, Continuation<? super Boolean> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 16[WHILELOOP]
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
    public final DataFetcher<CompletionStage<Boolean>> acceptSignalsGatewayTerms() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerMutations this$0;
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
                        Object object3 = env.getArgument("isUpgrade");
                        Intrinsics.checkNotNull((Object)object3);
                        boolean bl = (Boolean)object3;
                        Object object4 = env.getArgument("shouldEnableOutBoundPlugins");
                        Intrinsics.checkNotNull((Object)object4);
                        this.label = 1;
                        Object object5 = PartnerMutations.access$acceptSignalsGatewayTermsInternal(this.this$0, bl, (Boolean)object4, VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), (Continuation)this);
                        if (object5 != object2) return object5;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object5 = $result;
                        return object5;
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

    @NotNull
    public final DataFetcher<CompletionStage<DataFetcherResult<UpdatePluginResultDTO>>> updatePlugin() {
        return this.pluginStatusManager.updatePlugin();
    }

    /*
     * Unable to fully structure code
     */
    private final Object updatePartnerNameInternal(String var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof updatePartnerNameInternal.1)) ** GOTO lbl-1000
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
                final /* synthetic */ PartnerMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerMutations.access$updatePartnerNameInternal(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = partnerDisplayName;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                partnerDisplayName = (String)$continuation.L$1;
                this = (PartnerMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                partnerConfig = (PartnerConfig)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = partnerDisplayName;
                $continuation.L$2 = partnerConfig;
                $continuation.label = 2;
                v1 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v1 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl39
            }
            case 2: {
                partnerConfig = (PartnerConfig)$continuation.L$2;
                partnerDisplayName = (String)$continuation.L$1;
                this = (PartnerMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                v2 = updatePartnerName = (Boolean)v1 != false && StringsKt.isBlank((CharSequence)partnerConfig.getPartnerName()) != false;
                if (!updatePartnerName) break;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v3 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Function1)new Function1<PartnerConfig, PartnerConfig>(partnerDisplayName){
                    final /* synthetic */ String $partnerDisplayName;
                    {
                        this.$partnerDisplayName = $partnerDisplayName;
                        super(1);
                    }

                    public final PartnerConfig invoke(PartnerConfig config) {
                        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
                        return PartnerConfig.copy$default((PartnerConfig)config, (String)this.$partnerDisplayName, (String)this.$partnerDisplayName, null, null, (boolean)false, (boolean)false, (boolean)false, (boolean)false, (boolean)false, null, (boolean)false, null, null, null, (int)16380, null);
                    }
                }, (Continuation)$continuation);
                if (v3 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl64
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
                ** GOTO lbl64
            }
        }
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.label = 4;
        v4 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Function1)new Function1<PartnerConfig, PartnerConfig>(partnerDisplayName){
            final /* synthetic */ String $partnerDisplayName;
            {
                this.$partnerDisplayName = $partnerDisplayName;
                super(1);
            }

            public final PartnerConfig invoke(PartnerConfig config) {
                Intrinsics.checkNotNullParameter((Object)config, (String)"config");
                return PartnerConfig.copy$default((PartnerConfig)config, null, (String)this.$partnerDisplayName, null, null, (boolean)false, (boolean)false, (boolean)false, (boolean)false, (boolean)false, null, (boolean)false, null, null, null, (int)16381, null);
            }
        }, (Continuation)$continuation);
        if (v4 == var7_5) {
            return var7_5;
        }
        ** GOTO lbl64
        {
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl64:
                // 4 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> updatePartnerName() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerMutations this$0;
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
                        Object object3 = env.getArgument("partnerName");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = PartnerMutations.access$updatePartnerNameInternal(this.this$0, (String)object3, (Continuation)this);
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

    /*
     * Unable to fully structure code
     */
    private final Object saveSMTPConfigurationInternal(Map<String, ? extends Object> var1_1, Continuation<? super PartnerSMTPDTO> $completion) {
        if (!($completion instanceof saveSMTPConfigurationInternal.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ PartnerMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerMutations.access$saveSMTPConfigurationInternal(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                map = new LinkedHashMap<K, V>();
                if (request.get("host") == null) {
                    throw new BadRequestSGException("Host cannot be empty.", null, 2, null);
                }
                if (request.get("fromEmail") == null) {
                    throw new BadRequestSGException("Send from Email cannot be empty.", null, 2, null);
                }
                if (Intrinsics.areEqual(map.get("auth"), (Object)"true") && ((var4_7 = (CharSequence)map.get("user")) == null || StringsKt.isBlank((CharSequence)var4_7) != false || (var4_7 = (CharSequence)map.get("password")) == null || StringsKt.isBlank((CharSequence)var4_7) != false)) {
                    throw new BadRequestSGException("Empty username or password.", null, 2, null);
                }
                v0 = request.get("port");
                v1 = request.get("fromDisplayName");
                v2 = request.get("enableSSL");
                v3 = request.get("enableStartTLS");
                v4 = request.get("enableAuthentication");
                v5 = request.get("username");
                v6 = request.get("password");
                $continuation.L$0 = this;
                $continuation.label = 1;
                v7 = this.smtpEmailService.saveSMTPConfiguration(new PartnerSMTPConfig(String.valueOf(request.get("host")), v0 != null ? v0.toString() : null, String.valueOf(request.get("fromEmail")), v1 != null ? v1.toString() : null, Boolean.parseBoolean(v2 != null ? v2.toString() : null), Boolean.parseBoolean(v3 != null ? v3.toString() : null), Boolean.parseBoolean(v4 != null ? v4.toString() : null), v5 != null ? v5.toString() : null, v6 != null ? v6.toString() : null), (Continuation)$continuation);
                if (v7 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl36
            }
            case 1: {
                this = (PartnerMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl36:
                // 2 sources

                if (!(succeeded = ((Boolean)v7).booleanValue())) {
                    throw new InternalServerSGException("Unable to save SMTP configuration", null, 2, null);
                }
                $continuation.L$0 = null;
                $continuation.label = 2;
                v8 = this.getSMTPConfiguration((Continuation<? super PartnerSMTPDTO>)$continuation);
                if (v8 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl47
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl47:
                // 2 sources

                return v8;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<PartnerSMTPDTO>> saveSMTPConfiguration() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super PartnerSMTPDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerMutations this$0;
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
                        Object object4 = PartnerMutations.access$saveSMTPConfigurationInternal(this.this$0, (Map)object3, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super PartnerSMTPDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateSMTPEnabledInternal(boolean var1_1, Continuation<? super SMTPStatusDTO> $completion) {
        if (!($completion instanceof updateSMTPEnabledInternal.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ PartnerMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerMutations.access$updateSMTPEnabledInternal(this.this$0, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.Z$0 = smtpEnabled;
                $continuation.label = 1;
                v0 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Function1)new Function1<PartnerConfig, PartnerConfig>(smtpEnabled != false){
                    final /* synthetic */ boolean $smtpEnabled;
                    {
                        this.$smtpEnabled = $smtpEnabled;
                        super(1);
                    }

                    public final PartnerConfig invoke(PartnerConfig config) {
                        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
                        return PartnerConfig.copy$default((PartnerConfig)config, null, null, null, null, (boolean)this.$smtpEnabled, (boolean)false, (boolean)false, (boolean)false, (boolean)false, null, (boolean)false, null, null, null, (int)16367, null);
                    }
                }, (Continuation)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                smtpEnabled = $continuation.Z$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                return new SMTPStatusDTO("SMTPEnableStatus", smtpEnabled != false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<SMTPStatusDTO>> updateSMTPEnabled() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super SMTPStatusDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerMutations this$0;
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
                        Object object3 = env.getArgument("smtpEnabled");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = PartnerMutations.access$updateSMTPEnabledInternal(this.this$0, (Boolean)object3, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super SMTPStatusDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object sendEmailInternal(RoutingContext var1_1, String var2_2, String var3_3, String var4_4, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof sendEmailInternal.1)) ** GOTO lbl-1000
        var10_6 = $completion;
        if ((var10_6.label & -2147483648) != 0) {
            var10_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ PartnerMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerMutations.access$sendEmailInternal(this.this$0, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                user = ctx.user();
                userId = UserUtilKt.getUserAccountId((User)user);
                $continuation.label = 1;
                v0 = UserManager.sendEmail$default((UserManager)this.userManager, (String)userId, (EmailType)EmailType.Companion.fromShorthand((String)emailTypeShorthand), (String)var3_3, (String)tenantAccountName, (boolean)false, null, null, (Continuation)$continuation, (int)112, null);
                if (v0 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl22
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((result = (SendEmailResponse)v0).getSuccess() || HttpStatusClass.SUCCESS.contains(result.getStatusCode())) {
                    return Boxing.boxBoolean((boolean)true);
                }
                throw new SGException(result.getStatusMessage(), result.getStatusCode(), "SendEmailException", null, null, 24, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> sendEmail() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerMutations this$0;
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
                        RoutingContext routingContext = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env);
                        Object object3 = env.getArgument("emailType");
                        Intrinsics.checkNotNull((Object)object3);
                        String string = (String)object3;
                        Object object4 = env.getArgument("partnerName");
                        Intrinsics.checkNotNull((Object)object4);
                        String string2 = (String)object4;
                        Object object5 = env.getArgument("tenantAccountName");
                        Intrinsics.checkNotNull((Object)object5);
                        this.label = 1;
                        Object object6 = PartnerMutations.access$sendEmailInternal(this.this$0, routingContext, string, string2, (String)object5, (Continuation)this);
                        if (object6 != object2) return object6;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object6 = $result;
                        return object6;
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

    /*
     * Unable to fully structure code
     */
    private final Object cleanupEmailConfigurationInternal(Continuation<? super PartnerSMTPDTO> $completion) {
        if (!($completion instanceof cleanupEmailConfigurationInternal.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ PartnerMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerMutations.access$cleanupEmailConfigurationInternal(this.this$0, (Continuation)this);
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
                v0 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Function1)cleanupEmailConfigurationInternal.2.INSTANCE, (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (PartnerMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.smtpEmailService.saveSMTPConfiguration(new PartnerSMTPConfig("", "", "", "", false, false, false, "", ""), (Continuation)$continuation);
                if (v1 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl32
            }
            case 2: {
                this = (PartnerMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.label = 3;
                v2 = this.getSMTPConfiguration((Continuation<? super PartnerSMTPDTO>)$continuation);
                if (v2 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl41
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl41:
                // 2 sources

                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<PartnerSMTPDTO>> cleanupEmailConfiguration() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super PartnerSMTPDTO>, Object>(this, null){
            int label;
            final /* synthetic */ PartnerMutations this$0;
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
                        this.label = 1;
                        Object object3 = PartnerMutations.access$cleanupEmailConfigurationInternal(this.this$0, (Continuation)this);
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
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super PartnerSMTPDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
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
                final /* synthetic */ PartnerMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerMutations.access$getSMTPConfiguration(this.this$0, (Continuation)this);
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
                this = (PartnerMutations)$continuation.L$0;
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

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> updateAutoscaleLimits() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerMutations this$0;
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
                        NodeBasedAutoscaleLimitsMutator nodeBasedAutoscaleLimitsMutator = PartnerMutations.access$getNodeBasedAutoscaleLimitsMutator$p(this.this$0);
                        Object object3 = env.getArgument("maximumInstances");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = nodeBasedAutoscaleLimitsMutator.updateAutoscaleLimits(((Number)object3).intValue(), (Continuation<? super Boolean>)((Continuation)this));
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

    @NotNull
    public final DataFetcher<CompletionStage<DataFetcherResult<EventBasedAutoscaleLimitsDTO>>> updateEventBasedAutoscaleLimits() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<EventBasedAutoscaleLimitsDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerMutations this$0;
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
                        Map inputAsMap = (Map)object3;
                        V v = inputAsMap.get("targetEventPerSecond");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.Int");
                        int eventPerSecond = (Integer)v;
                        this.label = 1;
                        Object object4 = PartnerMutations.access$getUpdateEventBasedAutoscaleLimits$p(this.this$0).updateAutoscaleLimits(eventPerSecond, (Continuation<? super DataFetcherResult<EventBasedAutoscaleLimitsDTO>>)((Continuation)this));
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<EventBasedAutoscaleLimitsDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataFetcherResult<DataPipelineBasedAutoscaleLimitsDTO>>> updateDataPipelineBasedAutoscaleLimits() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<DataPipelineBasedAutoscaleLimitsDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerMutations this$0;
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
                        Map inputAsMap = (Map)object3;
                        V v = inputAsMap.get("targetDataPipelineNumber");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.Int");
                        int numberOfDataPipelines = (Integer)v;
                        this.label = 1;
                        Object object4 = PartnerMutations.access$getUpdateDataPipelineBasedAutoscaleLimits$p(this.this$0).updateAutoscaleDataPipelinesLimits(numberOfDataPipelines, (Continuation<? super DataFetcherResult<DataPipelineBasedAutoscaleLimitsDTO>>)((Continuation)this));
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<DataPipelineBasedAutoscaleLimitsDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<CloudflareTokenAndZoneIdSaveResult>> updateCloudflareApiToken() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super CloudflareTokenAndZoneIdSaveResult>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerMutations this$0;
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
                        CloudflareApiTokenUpdater cloudflareApiTokenUpdater = PartnerMutations.access$getCloudflareApiTokenUpdater$p(this.this$0);
                        Object object3 = env.getArgument("token");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = cloudflareApiTokenUpdater.update((String)object3, (Continuation<? super CloudflareTokenAndZoneIdSaveResult>)((Continuation)this));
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super CloudflareTokenAndZoneIdSaveResult> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<CloudflareZoneIdRefreshResult>> refreshCloudflareZoneId() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super CloudflareZoneIdRefreshResult>, Object>(this, null){
            int label;
            final /* synthetic */ PartnerMutations this$0;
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
                        this.label = 1;
                        Object object3 = PartnerMutations.access$getCloudflareZoneIdRefresher$p(this.this$0).refreshZoneId((Continuation<? super CloudflareZoneIdRefreshResult>)((Continuation)this));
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
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super CloudflareZoneIdRefreshResult> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<SaveDomainResult>> saveDomain() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super SaveDomainResult>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("domain");
                        Intrinsics.checkNotNull((Object)v0);
                        domain = (String)v0;
                        if (ESTUtils.Companion.isValidHostName(domain)) ** GOTO lbl12
                        v1 = new SaveDomainResult(false, "Invalid domain");
                        ** GOTO lbl21
lbl12:
                        // 1 sources

                        this.label = 1;
                        v2 = PartnerMutations.access$getDomainUpdater$p(this.this$0).updateDomainAndZoneId(domain, (Continuation<? super SaveDomainResult>)((Continuation)this));
                        if (v2 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl20
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl20:
                        // 2 sources

                        v1 = (SaveDomainResult)v2;
lbl21:
                        // 2 sources

                        return v1;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super SaveDomainResult> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object update2FAConfigurationInternal(Map<String, ? extends Object> var1_1, Continuation<? super TwoFactorAuthenticationDTO> $completion) {
        if (!($completion instanceof update2FAConfigurationInternal.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ PartnerMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerMutations.access$update2FAConfigurationInternal(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (input.get("enabled") == null) break;
                twoFAEnabled = Boolean.parseBoolean(String.valueOf(input.get("enabled")));
                $continuation.Z$0 = twoFAEnabled;
                $continuation.label = 1;
                v0 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Function1)new Function1<PartnerConfig, PartnerConfig>(twoFAEnabled != false){
                    final /* synthetic */ boolean $twoFAEnabled;
                    {
                        this.$twoFAEnabled = $twoFAEnabled;
                        super(1);
                    }

                    public final PartnerConfig invoke(PartnerConfig config) {
                        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
                        return PartnerConfig.copy$default((PartnerConfig)config, null, null, null, null, (boolean)false, (boolean)this.$twoFAEnabled, (boolean)false, (boolean)false, (boolean)false, null, (boolean)false, null, null, null, (int)16351, null);
                    }
                }, (Continuation)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                twoFAEnabled = $continuation.Z$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                return new TwoFactorAuthenticationDTO("TwoFactorAuthenticationConfigurationID", twoFAEnabled != false);
            }
        }
        throw new BadRequestSGException("two factor authentication status cannot be empty.", null, 2, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<TwoFactorAuthenticationDTO>> update2FAConfiguration() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super TwoFactorAuthenticationDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerMutations this$0;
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
                        Object object4 = PartnerMutations.access$update2FAConfigurationInternal(this.this$0, (Map)object3, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super TwoFactorAuthenticationDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object confirmPluginStateInternal(boolean var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof confirmPluginStateInternal.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ PartnerMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerMutations.access$confirmPluginStateInternal(this.this$0, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.Z$0 = pluginStatus;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                pluginStatus = $continuation.Z$0;
                this = (PartnerMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                partnerConfig = (PartnerConfig)v0;
                configPerSGPlugin = partnerConfig.getConfigPerSignalsGatewayPlugin();
                v1 = pluginStatus != false;
                v2 /* !! */  = (SignalsGatewayPluginConfig)configPerSGPlugin.get("META_CAPI_PLUGIN");
                if (v2 /* !! */  == null || (v2 /* !! */  = v2 /* !! */ .getCustomConfig()) == null) {
                    v2 /* !! */  = new LinkedHashMap<K, V>();
                }
                metaPluginConfig = new SignalsGatewayPluginConfig(v1, true, (Map)v2 /* !! */ );
                configPerSGPlugin.put("META_CAPI_PLUGIN", metaPluginConfig);
                $continuation.L$0 = null;
                $continuation.label = 2;
                v3 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Function1)new Function1<PartnerConfig, PartnerConfig>((Map<String, SignalsGatewayPluginConfig>)configPerSGPlugin){
                    final /* synthetic */ Map<String, SignalsGatewayPluginConfig> $configPerSGPlugin;
                    {
                        this.$configPerSGPlugin = $configPerSGPlugin;
                        super(1);
                    }

                    public final PartnerConfig invoke(PartnerConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return PartnerConfig.copy$default((PartnerConfig)it, null, null, null, null, (boolean)false, (boolean)false, (boolean)false, (boolean)false, (boolean)false, null, (boolean)false, this.$configPerSGPlugin, null, null, (int)14335, null);
                    }
                }, (Continuation)$continuation);
                if (v3 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl42
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl42:
                // 2 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> confirmPluginState() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerMutations this$0;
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
                        Object object3 = env.getArgument("pluginStatus");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = PartnerMutations.access$confirmPluginStateInternal(this.this$0, (Boolean)object3, (Continuation)this);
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

    public static final /* synthetic */ Object access$activatePartnerInternal(PartnerMutations $this, String partnerName, String partnerBusinessId, String fbeExternalId, Continuation $completion) {
        return $this.activatePartnerInternal(partnerName, partnerBusinessId, fbeExternalId, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$acceptSignalsGatewayTermsInternal(PartnerMutations $this, boolean isUpgrade, boolean shouldEnableOutBoundPlugins, RoutingContext ctx, Continuation $completion) {
        return $this.acceptSignalsGatewayTermsInternal(isUpgrade, shouldEnableOutBoundPlugins, ctx, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$updatePartnerNameInternal(PartnerMutations $this, String partnerDisplayName, Continuation $completion) {
        return $this.updatePartnerNameInternal(partnerDisplayName, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$saveSMTPConfigurationInternal(PartnerMutations $this, Map request, Continuation $completion) {
        return $this.saveSMTPConfigurationInternal(request, (Continuation<? super PartnerSMTPDTO>)$completion);
    }

    public static final /* synthetic */ Object access$updateSMTPEnabledInternal(PartnerMutations $this, boolean smtpEnabled, Continuation $completion) {
        return $this.updateSMTPEnabledInternal(smtpEnabled, (Continuation<? super SMTPStatusDTO>)$completion);
    }

    public static final /* synthetic */ Object access$sendEmailInternal(PartnerMutations $this, RoutingContext ctx, String emailTypeShorthand, String partnerName, String tenantAccountName, Continuation $completion) {
        return $this.sendEmailInternal(ctx, emailTypeShorthand, partnerName, tenantAccountName, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$cleanupEmailConfigurationInternal(PartnerMutations $this, Continuation $completion) {
        return $this.cleanupEmailConfigurationInternal((Continuation<? super PartnerSMTPDTO>)$completion);
    }

    public static final /* synthetic */ Object access$getSMTPConfiguration(PartnerMutations $this, Continuation $completion) {
        return $this.getSMTPConfiguration((Continuation<? super PartnerSMTPDTO>)$completion);
    }

    public static final /* synthetic */ NodeBasedAutoscaleLimitsMutator access$getNodeBasedAutoscaleLimitsMutator$p(PartnerMutations $this) {
        return $this.nodeBasedAutoscaleLimitsMutator;
    }

    public static final /* synthetic */ EventBasedAutoscaleLimitsMutator access$getUpdateEventBasedAutoscaleLimits$p(PartnerMutations $this) {
        return $this.updateEventBasedAutoscaleLimits;
    }

    public static final /* synthetic */ DataPipelineBasedAutoscaleLimitsMutator access$getUpdateDataPipelineBasedAutoscaleLimits$p(PartnerMutations $this) {
        return $this.updateDataPipelineBasedAutoscaleLimits;
    }

    public static final /* synthetic */ CloudflareApiTokenUpdater access$getCloudflareApiTokenUpdater$p(PartnerMutations $this) {
        return $this.cloudflareApiTokenUpdater;
    }

    public static final /* synthetic */ CloudflareZoneIdRefresher access$getCloudflareZoneIdRefresher$p(PartnerMutations $this) {
        return $this.cloudflareZoneIdRefresher;
    }

    public static final /* synthetic */ DomainUpdater access$getDomainUpdater$p(PartnerMutations $this) {
        return $this.domainUpdater;
    }

    public static final /* synthetic */ Object access$update2FAConfigurationInternal(PartnerMutations $this, Map input, Continuation $completion) {
        return $this.update2FAConfigurationInternal(input, (Continuation<? super TwoFactorAuthenticationDTO>)$completion);
    }

    public static final /* synthetic */ Object access$confirmPluginStateInternal(PartnerMutations $this, boolean pluginStatus, Continuation $completion) {
        return $this.confirmPluginStateInternal(pluginStatus, (Continuation<? super Boolean>)$completion);
    }
}

