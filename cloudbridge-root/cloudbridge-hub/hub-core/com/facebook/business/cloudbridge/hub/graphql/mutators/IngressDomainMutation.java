/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.ConversionKt
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.RequestType
 *  com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.ESTUtils
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper$OptimalAndFallbackDomain
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService
 *  com.facebook.business.cloudbridge.openbridge.UpdateOBModel
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  graphql.execution.DataFetcherResult
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient;
import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.ConversionKt;
import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.RequestType;
import com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.ESTUtils;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.graphql.data.IngressDomainDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CloudflareSnippetCreationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.model.CloudflareCustomHostnameRecordsResponse;
import com.facebook.business.cloudbridge.hub.graphql.data.model.CloudflareCustomHostnameResponse;
import com.facebook.business.cloudbridge.hub.graphql.data.model.CustomHostnameRecord;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareSnippetCreator;
import com.facebook.business.cloudbridge.hub.graphql.mutators.IngressDomainMutation;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.openbridge.UpdateOBModel;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.fasterxml.jackson.databind.ObjectMapper;
import graphql.execution.DataFetcherResult;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00020\u0001Ba\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0082@\u00a2\u0006\u0002\u0010!J \u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020 H\u0002J\u0018\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010'\u001a\u00020(H\u0002J \u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010*\u001a\u00020 2\u0006\u0010'\u001a\u00020(H\u0002J!\u0010+\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00022\b\u0010,\u001a\u0004\u0018\u00010-H\u0096\u0002J&\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010'\u001a\u00020(2\u0006\u0010\u001f\u001a\u00020 H\u0082@\u00a2\u0006\u0002\u0010/J\u0016\u00100\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0082@\u00a2\u0006\u0002\u0010!R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00061"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/IngressDomainMutation;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/IngressDomainDTO;", "dnsValidator", "Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "ingressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "openBridgeClientDomainService", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;", "cloudflareClient", "Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareClient;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "cloudflareSnippetCreator", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareSnippetCreator;", "(Lcom/facebook/business/cloudbridge/commons/web/DNSValidator;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareClient;Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareSnippetCreator;)V", "fetcher", "createCustomHostnameIfNeeded", "", "ingressDomain", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "customHostnameExists", "token", "zoneId", "domain", "failedToResolveIngress", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "failedWithErrorMessages", "error", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "updateIngressInternal", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSnippetRules", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class IngressDomainMutation
implements DataFetcher<CompletionStage<DataFetcherResult<IngressDomainDTO>>> {
    @NotNull
    private final DNSValidator dnsValidator;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final IngressDomainService ingressDomainService;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final OpenBridgeClientDomainService openBridgeClientDomainService;
    @NotNull
    private final CloudflareClient cloudflareClient;
    @NotNull
    private final ObjectMapper objectMapper;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final CloudflareSnippetCreator cloudflareSnippetCreator;
    @NotNull
    private final DataFetcher<CompletionStage<DataFetcherResult<IngressDomainDTO>>> fetcher;

    @Inject
    public IngressDomainMutation(@NotNull DNSValidator dnsValidator, @NotNull CloudBridgeScopes scopes, @NotNull TenantDbDao tenantDbDao, @NotNull IngressDomainService ingressDomainService, @NotNull ConfigDao configDao, @NotNull OpenBridgeClientDomainService openBridgeClientDomainService, @NotNull CloudflareClient cloudflareClient, @Named(value="ConfiguredObjectMapper") @NotNull ObjectMapper objectMapper, @NotNull ClusterMetadata clusterMetadata, @NotNull DomainHelper domainHelper, @NotNull CloudflareSnippetCreator cloudflareSnippetCreator) {
        Intrinsics.checkNotNullParameter((Object)dnsValidator, (String)"dnsValidator");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)ingressDomainService, (String)"ingressDomainService");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)openBridgeClientDomainService, (String)"openBridgeClientDomainService");
        Intrinsics.checkNotNullParameter((Object)cloudflareClient, (String)"cloudflareClient");
        Intrinsics.checkNotNullParameter((Object)objectMapper, (String)"objectMapper");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)cloudflareSnippetCreator, (String)"cloudflareSnippetCreator");
        this.dnsValidator = dnsValidator;
        this.tenantDbDao = tenantDbDao;
        this.ingressDomainService = ingressDomainService;
        this.configDao = configDao;
        this.openBridgeClientDomainService = openBridgeClientDomainService;
        this.cloudflareClient = cloudflareClient;
        this.objectMapper = objectMapper;
        this.clusterMetadata = clusterMetadata;
        this.domainHelper = domainHelper;
        this.cloudflareSnippetCreator = cloudflareSnippetCreator;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<IngressDomainDTO>>, Object>(this, null){
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ IngressDomainMutation this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var11_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        this.L$0 = env;
                        this.label = 1;
                        v0 = TenantHelper.INSTANCE.getActiveTenantFromDB((String)env.getArgument("tenantId"), IngressDomainMutation.access$getTenantDbDao$p(this.this$0), (Continuation)this);
                        if (v0 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        tenant = (Tenant)v0;
                        v1 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v1);
                        inputAsMap = (Map)v1;
                        v2 = inputAsMap.get("ingress");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        ingressDomain = (String)v2;
                        var7_7 = inputAsMap.get("targetDomain");
                        Intrinsics.checkNotNull(var7_7, (String)"null cannot be cast to non-null type kotlin.String");
                        targetDomain = (String)var7_7;
                        this.L$0 = tenant;
                        this.L$1 = ingressDomain;
                        this.L$2 = targetDomain;
                        this.label = 2;
                        v3 = IngressDomainMutation.access$getConfigDao$p(this.this$0).readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)this);
                        if (v3 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl40
                    }
                    case 2: {
                        targetDomain = (String)this.L$2;
                        ingressDomain = (String)this.L$1;
                        tenant = (Tenant)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl40:
                        // 2 sources

                        domainOption = ((DomainConfig)v3).getDomainSetUpOption();
                        if (!ESTUtils.Companion.isValidHostName(ingressDomain) || !ESTUtils.Companion.isValidHostName(targetDomain)) {
                            invalidDomain = ESTUtils.Companion.isValidHostName(ingressDomain) == false ? "ingress" : "target";
                            throw new BadRequestSGException("Invalid " + invalidDomain + " domain format. Please provide a valid domain.", null, 2, null);
                        }
                        if (DomainSetupTypeDTO.Companion.from(domainOption) != DomainSetupTypeDTO.ACM) ** GOTO lbl50
                        errorMessage = "Agency domain is set up by AWS Certificate Manager, please set up tenant domain with requestTenantNativeCertificate";
                        v4 = IngressDomainMutation.access$failedWithErrorMessages(this.this$0, errorMessage, tenant);
                        ** GOTO lbl82
lbl50:
                        // 1 sources

                        this.L$0 = tenant;
                        this.L$1 = ingressDomain;
                        this.L$2 = null;
                        this.label = 3;
                        v5 = IngressDomainMutation.access$getDnsValidator$p(this.this$0).isCnameValid(ingressDomain, targetDomain, (Continuation)this);
                        ** if (v5 != var11_2) goto lbl57
lbl56:
                        // 1 sources

                        return var11_2;
lbl57:
                        // 1 sources

                        ** GOTO lbl65
                    }
                    case 3: {
                        ingressDomain = (String)this.L$1;
                        tenant = (Tenant)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl65:
                        // 2 sources

                        if (((Boolean)v5).booleanValue()) ** GOTO lbl68
                        v4 = IngressDomainMutation.access$failedToResolveIngress(this.this$0, tenant);
                        ** GOTO lbl82
lbl68:
                        // 1 sources

                        this.L$0 = tenant;
                        this.L$1 = null;
                        this.label = 4;
                        v6 = IngressDomainMutation.access$updateIngressInternal(this.this$0, tenant, ingressDomain, (Continuation)this);
                        ** if (v6 != var11_2) goto lbl74
lbl73:
                        // 1 sources

                        return var11_2;
lbl74:
                        // 1 sources

                        ** GOTO lbl81
                    }
                    case 4: {
                        tenant = (Tenant)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v6 = $result;
lbl81:
                            // 2 sources

                            v4 = (DataFetcherResult)v6;
lbl82:
                            // 3 sources

                            var9_11 = v4;
                        }
                        catch (Exception var10_12) {
                            var9_11 = IngressDomainMutation.access$failedToResolveIngress(this.this$0, tenant);
                        }
                        result = var9_11;
                        return result;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<IngressDomainDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final DataFetcherResult<IngressDomainDTO> failedToResolveIngress(Tenant tenant) {
        String error = "Unable to verify your domain. Please confirm that you have followed all steps listed below.";
        return this.failedWithErrorMessages(error, tenant);
    }

    private final DataFetcherResult<IngressDomainDTO> failedWithErrorMessages(String error, Tenant tenant) {
        List errors = new ArrayList();
        errors.add(new InternalServerSGException(error, null, 2, null));
        String string = tenant.getId() + ":ingress";
        String string2 = tenant.getName();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getName(...)");
        IngressDomainDTO updatedIngress = new IngressDomainDTO(string, string2, "", false, null, null, null, 112, null);
        DataFetcherResult dataFetcherResult = DataFetcherResult.newResult().data((Object)updatedIngress).errors(errors).build();
        Intrinsics.checkNotNullExpressionValue((Object)dataFetcherResult, (String)"build(...)");
        return dataFetcherResult;
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateIngressInternal(Tenant var1_1, String var2_2, Continuation<? super DataFetcherResult<IngressDomainDTO>> $completion) {
        block29: {
            block28: {
                block27: {
                    block25: {
                        block26: {
                            block23: {
                                block24: {
                                    if (!($completion instanceof updateIngressInternal.1)) ** GOTO lbl-1000
                                    var14_4 = $completion;
                                    if ((var14_4.label & -2147483648) != 0) {
                                        var14_4.label -= -2147483648;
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
                                            final /* synthetic */ IngressDomainMutation this$0;
                                            int label;
                                            {
                                                this.this$0 = this$0;
                                                super($completion);
                                            }

                                            @Nullable
                                            public final Object invokeSuspend(@NotNull Object $result) {
                                                this.result = $result;
                                                this.label |= Integer.MIN_VALUE;
                                                return IngressDomainMutation.access$updateIngressInternal(this.this$0, null, null, (Continuation)this);
                                            }
                                        };
                                    }
                                    $result = $continuation.result;
                                    var15_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch ($continuation.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            v0 = tenant.getIngressDomains();
                                            Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getIngressDomains(...)");
                                            existingIngress = (TenantIngressDomain)CollectionsKt.firstOrNull((List)v0);
                                            errors = new ArrayList<E>();
                                            if (this.clusterMetadata.getClusterType() != ClusterType.AWS_APPRUNNER) break block23;
                                            $continuation.L$0 = this;
                                            $continuation.L$1 = tenant;
                                            $continuation.L$2 = ingressDomain;
                                            $continuation.L$3 = existingIngress;
                                            $continuation.L$4 = errors;
                                            $continuation.label = 1;
                                            v1 = this.updateSnippetRules(ingressDomain, (Continuation<? super Boolean>)$continuation);
                                            if (v1 == var15_6) {
                                                return var15_6;
                                            }
                                            ** GOTO lbl35
                                        }
                                        case 1: {
                                            errors = (List)$continuation.L$4;
                                            existingIngress = (TenantIngressDomain)$continuation.L$3;
                                            ingressDomain = (String)$continuation.L$2;
                                            tenant = (Tenant)$continuation.L$1;
                                            this = (IngressDomainMutation)$continuation.L$0;
                                            ResultKt.throwOnFailure((Object)$result);
                                            v1 = $result;
lbl35:
                                            // 2 sources

                                            if (!(updateSnippetRuleResponse = ((Boolean)v1).booleanValue())) break block24;
                                            if (existingIngress == null) break;
                                            v2 = existingIngress.getIngressDomain();
                                            Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"getIngressDomain(...)");
                                            $continuation.L$0 = this;
                                            $continuation.L$1 = tenant;
                                            $continuation.L$2 = ingressDomain;
                                            $continuation.L$3 = existingIngress;
                                            $continuation.L$4 = errors;
                                            $continuation.label = 2;
                                            v3 = this.ingressDomainService.deleteIngressDomain(v2, (Continuation)$continuation);
                                            if (v3 == var15_6) {
                                                return var15_6;
                                            }
                                            ** GOTO lbl57
                                        }
                                        case 2: {
                                            errors = (List)$continuation.L$4;
                                            existingIngress = (TenantIngressDomain)$continuation.L$3;
                                            ingressDomain = (String)$continuation.L$2;
                                            tenant = (Tenant)$continuation.L$1;
                                            this = (IngressDomainMutation)$continuation.L$0;
                                            ResultKt.throwOnFailure((Object)$result);
                                            v3 = $result;
lbl57:
                                            // 2 sources

                                            existingIngress.setIngressDomain(ingressDomain);
                                            existingIngress.setDomainManageStatus("DNS_VALIDATED");
                                            break block25;
                                        }
                                    }
                                    tenantIngressDomain = new TenantIngressDomain(ingressDomain, tenant, "", "DNS_VALIDATED");
                                    tenant.getIngressDomains().add(tenantIngressDomain);
                                    break block25;
                                }
                                errors.add(new InternalServerSGException("Cannot associate tenant domain to the snippet rules. Please check your snippet code still exists", null, 2, null));
                                break block25;
                            }
                            if (existingIngress == null) break block26;
                            v4 = existingIngress.getIngressDomain();
                            Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getIngressDomain(...)");
                            $continuation.L$0 = this;
                            $continuation.L$1 = tenant;
                            $continuation.L$2 = ingressDomain;
                            $continuation.L$3 = existingIngress;
                            $continuation.L$4 = errors;
                            $continuation.label = 3;
                            v5 = this.ingressDomainService.deleteIngressDomain(v4, (Continuation)$continuation);
                            if (v5 == var15_6) {
                                return var15_6;
                            }
                            ** GOTO lbl90
                            {
                                case 3: {
                                    errors = (List)$continuation.L$4;
                                    existingIngress = (TenantIngressDomain)$continuation.L$3;
                                    ingressDomain = (String)$continuation.L$2;
                                    tenant = (Tenant)$continuation.L$1;
                                    this = (IngressDomainMutation)$continuation.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v5 = $result;
lbl90:
                                    // 2 sources

                                    existingIngress.setIngressDomain(ingressDomain);
                                    break block25;
                                }
                            }
                        }
                        tenant.getIngressDomains().add(new TenantIngressDomain(ingressDomain, tenant));
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = errors;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.label = 4;
                    v6 = this.createCustomHostnameIfNeeded(ingressDomain, (Continuation<? super Boolean>)$continuation);
                    if (v6 == var15_6) {
                        return var15_6;
                    }
                    ** GOTO lbl112
                    {
                        case 4: {
                            errors = (List)$continuation.L$2;
                            tenant = (Tenant)$continuation.L$1;
                            this = (IngressDomainMutation)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v6 = $result;
lbl112:
                            // 2 sources

                            if (!(createdCustomHostname = ((Boolean)v6).booleanValue())) break;
                            v7 = tenant.getIngressDomains();
                            Intrinsics.checkNotNullExpressionValue((Object)v7, (String)"getIngressDomains(...)");
                            ((TenantIngressDomain)CollectionsKt.first((List)v7)).setDomainManageStatus("CERTIFICATE_BOUND_TO_LB");
                            $continuation.L$0 = this;
                            $continuation.L$1 = tenant;
                            $continuation.L$2 = errors;
                            $continuation.label = 5;
                            v8 = this.tenantDbDao.saveOrUpdate((Object)tenant, (Continuation)$continuation);
                            if (v8 == var15_6) {
                                return var15_6;
                            }
                            ** GOTO lbl130
                        }
                        case 5: {
                            errors = (List)$continuation.L$2;
                            tenant = (Tenant)$continuation.L$1;
                            this = (IngressDomainMutation)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v8 = $result;
lbl130:
                            // 2 sources

                            $continuation.L$0 = this;
                            $continuation.L$1 = tenant;
                            $continuation.L$2 = errors;
                            $continuation.label = 6;
                            v9 = this.domainHelper.getOptimalAndFallbackDomain(tenant, (Continuation)$continuation);
                            if (v9 == var15_6) {
                                return var15_6;
                            }
                            ** GOTO lbl144
                        }
                        case 6: {
                            errors = (List)$continuation.L$2;
                            tenant = (Tenant)$continuation.L$1;
                            this = (IngressDomainMutation)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v9 = $result;
lbl144:
                            // 2 sources

                            optimalAndFallbackDomain = (DomainHelper.OptimalAndFallbackDomain)v9;
                            $continuation.L$0 = this;
                            $continuation.L$1 = tenant;
                            $continuation.L$2 = errors;
                            $continuation.label = 7;
                            v10 = this.openBridgeClientDomainService.updateOB(new UpdateOBModel(tenant, this.clusterMetadata.getInstanceId(), optimalAndFallbackDomain.getOptimalDomain()).setFallbackDomain(optimalAndFallbackDomain.getFallbackDomain()), (Continuation)$continuation);
                            if (v10 == var15_6) {
                                return var15_6;
                            }
                            ** GOTO lbl159
                        }
                        case 7: {
                            errors = (List)$continuation.L$2;
                            tenant = (Tenant)$continuation.L$1;
                            this = (IngressDomainMutation)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v10 = $result;
lbl159:
                            // 2 sources

                            if (!(updated = ((Boolean)v10).booleanValue())) {
                                errors.add(new InternalServerSGException("The updates to the data routing configuration could not be completed. Please try again.", null, 2, null));
                            }
                            break block27;
                        }
                    }
                    errors.add(new InternalServerSGException("Could not create custom hostname for tenant's first party domain", null, 2, null));
                }
                v11 = tenant.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)v11, (String)"getIngressDomains(...)");
                v12 = (TenantIngressDomain)CollectionsKt.firstOrNull((List)v11);
                if (v12 == null) break block28;
                it = var9_13 = v12;
                $i$a$-also-IngressDomainMutation$updateIngressInternal$currentIngress$1 = false;
                var12_17 = it.getIngressDomain();
                Intrinsics.checkNotNullExpressionValue((Object)var12_17, (String)"getIngressDomain(...)");
                $continuation.L$0 = tenant;
                $continuation.L$1 = errors;
                $continuation.L$2 = var9_13;
                $continuation.label = 8;
                v13 = this.ingressDomainService.addIngressDomain(var12_17, (Continuation)$continuation);
                if (v13 == var15_6) {
                    return var15_6;
                }
                ** GOTO lbl189
                {
                    case 8: {
                        $i$a$-also-IngressDomainMutation$updateIngressInternal$currentIngress$1 = false;
                        var9_13 = (TenantIngressDomain)$continuation.L$2;
                        errors = (List)$continuation.L$1;
                        tenant = (Tenant)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v13 = $result;
lbl189:
                        // 2 sources

                        v14 = var9_13;
                        break block29;
                    }
                }
            }
            v14 = null;
        }
        currentIngress = v14;
        tenantId = tenant.getId();
        v15 = tenantId + ":ingress";
        var10_14 = tenant.getName();
        Intrinsics.checkNotNullExpressionValue((Object)var10_14, (String)"getName(...)");
        v16 = currentIngress;
        v17 = v16 != null ? v16.getIngressDomain() : null;
        if (v17 == null) {
            v17 = "";
        }
        updatedIngress = new IngressDomainDTO(v15, var10_14, v17, null, null, null, null, 120, null);
        v18 = DataFetcherResult.newResult().data((Object)updatedIngress).errors(errors).build();
        Intrinsics.checkNotNullExpressionValue((Object)v18, (String)"build(...)");
        return v18;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateSnippetRules(String var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof updateSnippetRules.1)) ** GOTO lbl-1000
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
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ IngressDomainMutation this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return IngressDomainMutation.access$updateSnippetRules(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = ingressDomain;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v0 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                ingressDomain = (String)$continuation.L$1;
                this = (IngressDomainMutation)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                cloudflareConfig = (CloudflareConfig)v0;
                token = cloudflareConfig.getToken();
                zoneId = cloudflareConfig.getZoneId();
                hostDomain = cloudflareConfig.getDomain();
                $continuation.L$0 = this;
                $continuation.L$1 = ingressDomain;
                $continuation.L$2 = token;
                $continuation.L$3 = zoneId;
                $continuation.label = 2;
                v1 = this.cloudflareSnippetCreator.hasSnippetOrCreate(token, zoneId, hostDomain, (Continuation<? super CloudflareSnippetCreationResultDTO>)$continuation);
                if (v1 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl44
            }
            case 2: {
                zoneId = (String)$continuation.L$3;
                token = (String)$continuation.L$2;
                ingressDomain = (String)$continuation.L$1;
                this = (IngressDomainMutation)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                checkSnippet = (CloudflareSnippetCreationResultDTO)v1;
                associateSnippetResponse = this.cloudflareSnippetCreator.associateSnippetRule(token, zoneId, ingressDomain);
                return Boxing.boxBoolean((boolean)(checkSnippet.isCreationSuccessful() != false && associateSnippetResponse != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object createCustomHostnameIfNeeded(String var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof createCustomHostnameIfNeeded.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ IngressDomainMutation this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return IngressDomainMutation.access$createCustomHostnameIfNeeded(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = ingressDomain;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v0 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                ingressDomain = (String)$continuation.L$1;
                this = (IngressDomainMutation)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                cloudflareConfig = (CloudflareConfig)v0;
                token = cloudflareConfig.getToken();
                zoneId = cloudflareConfig.getZoneId();
                if (StringsKt.isBlank((CharSequence)zoneId)) {
                    return Boxing.boxBoolean((boolean)true);
                }
                if (this.customHostnameExists(token, zoneId, ingressDomain)) {
                    return Boxing.boxBoolean((boolean)true);
                }
                requestBody = StringsKt.trimIndent((String)("\n        {\n            \"hostname\": \"" + ingressDomain + "\",\n            \"ssl\": {\n                \"method\": \"http\",\n                \"settings\": {\n                    \"min_tls_version\": \"1.2\"\n                },\n                \"type\": \"dv\"\n            }\n        }\n        "));
                cloudflareCustomHostnameResponse = (CloudflareCustomHostnameResponse)ConversionKt.toClass((CloudflareResponse)this.cloudflareClient.executeRequest("/" + zoneId + "/custom_hostnames", token, RequestType.POST, requestBody), (ObjectMapper)this.objectMapper, CloudflareCustomHostnameResponse.class);
                return Boxing.boxBoolean((boolean)cloudflareCustomHostnameResponse.getSuccess());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final boolean customHostnameExists(String token, String zoneId, String domain) {
        CloudflareCustomHostnameRecordsResponse customHostNameResponse = (CloudflareCustomHostnameRecordsResponse)ConversionKt.toClass((CloudflareResponse)CloudflareClient.executeRequest$default((CloudflareClient)this.cloudflareClient, (String)("/" + zoneId + "/custom_hostnames?hostname=" + domain), (String)token, (RequestType)RequestType.GET, null, (int)8, null), (ObjectMapper)this.objectMapper, CloudflareCustomHostnameRecordsResponse.class);
        List<CustomHostnameRecord> list = customHostNameResponse.getResult();
        return list != null ? !((Collection)list).isEmpty() : false;
    }

    @NotNull
    public CompletionStage<DataFetcherResult<IngressDomainDTO>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$updateIngressInternal(IngressDomainMutation $this, Tenant tenant, String ingressDomain, Continuation $completion) {
        return $this.updateIngressInternal(tenant, ingressDomain, (Continuation<? super DataFetcherResult<IngressDomainDTO>>)$completion);
    }

    public static final /* synthetic */ Object access$updateSnippetRules(IngressDomainMutation $this, String ingressDomain, Continuation $completion) {
        return $this.updateSnippetRules(ingressDomain, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$createCustomHostnameIfNeeded(IngressDomainMutation $this, String ingressDomain, Continuation $completion) {
        return $this.createCustomHostnameIfNeeded(ingressDomain, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ TenantDbDao access$getTenantDbDao$p(IngressDomainMutation $this) {
        return $this.tenantDbDao;
    }

    public static final /* synthetic */ ConfigDao access$getConfigDao$p(IngressDomainMutation $this) {
        return $this.configDao;
    }

    public static final /* synthetic */ DataFetcherResult access$failedWithErrorMessages(IngressDomainMutation $this, String error, Tenant tenant) {
        return $this.failedWithErrorMessages(error, tenant);
    }

    public static final /* synthetic */ DNSValidator access$getDnsValidator$p(IngressDomainMutation $this) {
        return $this.dnsValidator;
    }

    public static final /* synthetic */ DataFetcherResult access$failedToResolveIngress(IngressDomainMutation $this, Tenant tenant) {
        return $this.failedToResolveIngress(tenant);
    }
}

