/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.IllegalArgumentSGException
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.dataset.DataSetType
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.service.jwt.JWTProvider
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType
 *  com.facebook.business.cloudbridge.telemetry.FunnelEvent
 *  com.facebook.business.cloudbridge.telemetry.FunnelEventError
 *  com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.AutoConfigPayloadDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.ConnectionStatusDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineBasicInfoDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.SignalConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.UpdateSignalConfigStatusPayloadDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.SignalConfigMutations;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.SignalStatusManager;
import com.facebook.business.cloudbridge.capig.controlplane.utils.AutoConfigurationPayload;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.IllegalArgumentSGException;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.dataset.DataSetType;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.service.jwt.JWTProvider;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType;
import com.facebook.business.cloudbridge.telemetry.FunnelEvent;
import com.facebook.business.cloudbridge.telemetry.FunnelEventError;
import com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00a8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 >2\u00020\u0001:\u0001>BW\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0002\u0010\u0016J\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0018JB\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001f2\u0006\u0010#\u001a\u00020$H\u0082@\u00a2\u0006\u0002\u0010%J\u001a\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001f2\b\u0010)\u001a\u0004\u0018\u00010\u001fH\u0002J>\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020,2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001f0!2\b\u0010\"\u001a\u0004\u0018\u00010\u001f2\u0006\u0010#\u001a\u00020$H\u0082@\u00a2\u0006\u0002\u0010.J\u0012\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00190\u0018J.\u00101\u001a\u0002022\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u001f2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0082@\u00a2\u0006\u0002\u00108J\u0018\u00109\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0!0\u00190\u0018J\u0012\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00190\u0018J\u0012\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00190\u0018J\u0012\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00190\u0018R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006?"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/SignalConfigMutations;", "", "jwtProvider", "Lcom/facebook/business/cloudbridge/service/jwt/JWTProvider;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "signalStatusManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/SignalStatusManager;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "dataSourceManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;", "dataDestinationManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lcom/facebook/business/cloudbridge/service/jwt/JWTProvider;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/SignalStatusManager;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "applyAutoConfigHandler", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/AutoConfigPayloadDTO;", "applyAutoConfigHandlerInternal", "payload", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/AutoConfigurationPayload;", "tenantId", "", "pixelBatch", "", "creationType", "env", "Lgraphql/schema/DataFetchingEnvironment;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/utils/AutoConfigurationPayload;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lgraphql/schema/DataFetchingEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "computeSignalStatusPerPixel", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/SignalConfigDTO;", "pixelID", "dataSetType", "createPipelineForMultiplePixel", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "pixelIdList", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lcom/facebook/business/cloudbridge/capig/controlplane/utils/AutoConfigurationPayload;Ljava/util/List;Ljava/lang/String;Lgraphql/schema/DataFetchingEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteDataSource", "", "getConnectionStatusForPixel", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConnectionStatusDTO;", "pixelId", "timeWindowMin", "", "queryTimestamp", "", "(Ljava/lang/String;Ljava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setupMultiplePixels", "setupPixelSignalConfig", "updateSignalConfigCapiPublishHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/UpdateSignalConfigStatusPayloadDTO;", "updateSignalConfigEventsStatusHandler", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nSignalConfigMutations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignalConfigMutations.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/SignalConfigMutations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,749:1\n1863#2,2:750\n1863#2,2:752\n1863#2,2:754\n1863#2,2:756\n*S KotlinDebug\n*F\n+ 1 SignalConfigMutations.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/SignalConfigMutations\n*L\n410#1:750,2\n450#1:752,2\n500#1:754,2\n537#1:756,2\n*E\n"})
public final class SignalConfigMutations {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final JWTProvider jwtProvider;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final SignalStatusManager signalStatusManager;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final DataSourceManager dataSourceManager;
    @NotNull
    private final DataDestinationManager dataDestinationManager;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    public static final String CAPIG = "capig";
    @NotNull
    public static final String SGW = "sgw";

    @Inject
    public SignalConfigMutations(@NotNull JWTProvider jwtProvider, @NotNull TenantDbDao tenantDbDao, @NotNull DomainHelper domainHelper, @NotNull CloudBridgeScopes scopes, @NotNull SignalStatusManager signalStatusManager, @NotNull InfraTelemetryPublisher telemetryLogger, @NotNull PipelineManager pipelineManager, @NotNull DataSourceManager dataSourceManager, @NotNull DataDestinationManager dataDestinationManager, @NotNull AHPConfigFeatures ahpConfigFeatures) {
        Intrinsics.checkNotNullParameter((Object)jwtProvider, (String)"jwtProvider");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)signalStatusManager, (String)"signalStatusManager");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        Intrinsics.checkNotNullParameter((Object)dataSourceManager, (String)"dataSourceManager");
        Intrinsics.checkNotNullParameter((Object)dataDestinationManager, (String)"dataDestinationManager");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        this.jwtProvider = jwtProvider;
        this.tenantDbDao = tenantDbDao;
        this.domainHelper = domainHelper;
        this.scopes = scopes;
        this.signalStatusManager = signalStatusManager;
        this.telemetryLogger = telemetryLogger;
        this.pipelineManager = pipelineManager;
        this.dataSourceManager = dataSourceManager;
        this.dataDestinationManager = dataDestinationManager;
        this.ahpConfigFeatures = ahpConfigFeatures;
    }

    @NotNull
    public final DataFetcher<CompletionStage<UpdateSignalConfigStatusPayloadDTO>> updateSignalConfigEventsStatusHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super UpdateSignalConfigStatusPayloadDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            int I$0;
            int I$1;
            int I$2;
            long J$0;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ SignalConfigMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var20_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputAsMap = (Map)v0;
                        v1 = env.getArgument("id");
                        Intrinsics.checkNotNull((Object)v1);
                        pixelId = (String)v1;
                        var6_6 = inputAsMap.get("status");
                        Intrinsics.checkNotNull(var6_6, (String)"null cannot be cast to non-null type kotlin.Int");
                        status = (Integer)var6_6;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        vertxSessionId = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                        v2 = (Integer)env.getArgument("timeWindowMin");
                        if (v2 == null) {
                            v2 = Boxing.boxInt((int)60);
                        }
                        timeWindowMin = ((Number)v2).intValue();
                        v3 = (Long)env.getGraphQlContext().get((Object)"queryTimestamp");
                        queryTimestamp = v3 == null ? Instant.now().getEpochSecond() : v3.longValue();
                        var11_11 = tenantId;
                        if (!((var11_11 == null || var11_11.length() == 0) == false)) {
                            $i$a$-require-SignalConfigMutations$updateSignalConfigEventsStatusHandler$1$1 = false;
                            $i$a$-require-SignalConfigMutations$updateSignalConfigEventsStatusHandler$1$1 = "Null or blank tenantId passed.";
                            throw new IllegalArgumentException($i$a$-require-SignalConfigMutations$updateSignalConfigEventsStatusHandler$1$1.toString());
                        }
                        shouldBeActive = status > 0 ? 1 : 0;
                        v4 = SignalConfigMutations.access$getDataSourceManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = pixelId;
                        this.L$1 = tenantId;
                        this.L$2 = vertxSessionId;
                        this.I$0 = timeWindowMin;
                        this.J$0 = queryTimestamp;
                        this.I$1 = shouldBeActive;
                        this.label = 1;
                        v5 = v4.updateDataSource(tenantId, pixelId, "", Boxing.boxBoolean((boolean)(shouldBeActive != 0)), (Continuation<? super DataSourceDTO>)((Continuation)this));
                        ** if (v5 != var20_2) goto lbl43
lbl42:
                        // 1 sources

                        return var20_2;
lbl43:
                        // 1 sources

                        ** GOTO lbl55
                    }
                    case 1: {
                        shouldBeActive = this.I$1;
                        queryTimestamp = this.J$0;
                        timeWindowMin = this.I$0;
                        vertxSessionId = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        pixelId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl55:
                        // 2 sources

                        var14_16 = 1;
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = pixelId;
                        this.L$1 = tenantId;
                        this.L$2 = vertxSessionId;
                        this.I$0 = timeWindowMin;
                        this.J$0 = queryTimestamp;
                        this.I$1 = shouldBeActive;
                        this.I$2 = var14_16;
                        this.label = 2;
                        v6 = SignalConfigMutations.access$getConnectionStatusForPixel(this.this$0, tenantId, pixelId, timeWindowMin, queryTimestamp, (Continuation)this);
                        ** if (v6 != var20_2) goto lbl68
lbl67:
                        // 1 sources

                        return var20_2;
lbl68:
                        // 1 sources

                        ** GOTO lbl81
                    }
                    case 2: {
                        var14_16 = this.I$2;
                        shouldBeActive = this.I$1;
                        queryTimestamp = this.J$0;
                        timeWindowMin = this.I$0;
                        vertxSessionId = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        pixelId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl81:
                        // 2 sources

                        var15_17 = v6;
                        var16_19 = (ConnectionStatusDTO)var15_17;
                        var17_20 = var14_16;
                        result = new UpdateSignalConfigStatusPayloadDTO(var17_20 != 0, var16_19);
                        v7 = SignalConfigMutations.access$getTelemetryLogger$p(this.this$0);
                        Intrinsics.checkNotNull((Object)vertxSessionId);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = pixelId;
                        this.L$1 = tenantId;
                        this.L$2 = vertxSessionId;
                        this.L$3 = result;
                        this.I$0 = timeWindowMin;
                        this.J$0 = queryTimestamp;
                        this.I$1 = shouldBeActive;
                        this.label = 3;
                        v8 = v7.logFunnelEvent(new FunnelEvent("signal_config_eventbridge_update", vertxSessionId, tenantId, null, new FunnelEventPipelineData(null, null, null, null, null, null, pixelId, null, 191, null), MapsKt.mapOf((Pair)TuplesKt.to((Object)"should_be_active", (Object)String.valueOf(shouldBeActive != 0))), 8, null), (Continuation)this);
                        ** if (v8 != var20_2) goto lbl99
lbl98:
                        // 1 sources

                        return var20_2;
lbl99:
                        // 1 sources

                        ** GOTO lbl112
                    }
                    case 3: {
                        shouldBeActive = this.I$1;
                        queryTimestamp = this.J$0;
                        timeWindowMin = this.I$0;
                        result = (UpdateSignalConfigStatusPayloadDTO)this.L$3;
                        vertxSessionId = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        pixelId = (String)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v8 = $result;
lbl112:
                            // 2 sources

                            var12_15 = result;
                            ** GOTO lbl154
                        }
                        catch (Exception e) {
                            v9 = SignalConfigMutations.access$getTelemetryLogger$p(this.this$0);
                            Intrinsics.checkNotNull((Object)vertxSessionId);
                            Intrinsics.checkNotNull((Object)tenantId);
                            this.L$0 = pixelId;
                            this.L$1 = tenantId;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.I$0 = timeWindowMin;
                            this.J$0 = queryTimestamp;
                            this.label = 4;
                            v10 = v9.logFunnelEvent(new FunnelEvent("signal_config_eventbridge_update", vertxSessionId, tenantId, new FunnelEventError(e), new FunnelEventPipelineData(null, null, null, null, null, null, pixelId, null, 191, null), MapsKt.mapOf((Pair)TuplesKt.to((Object)"should_be_active", (Object)String.valueOf(shouldBeActive != 0)))), (Continuation)this);
                            if (v10 == var20_2) {
                                return var20_2;
                            }
                            ** GOTO lbl136
                        }
                    }
                    case 4: {
                        queryTimestamp = this.J$0;
                        timeWindowMin = this.I$0;
                        tenantId = (String)this.L$1;
                        pixelId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
lbl136:
                        // 2 sources

                        var14_16 = 0;
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.I$0 = var14_16;
                        this.label = 5;
                        v11 = SignalConfigMutations.access$getConnectionStatusForPixel(this.this$0, tenantId, pixelId, timeWindowMin, queryTimestamp, (Continuation)this);
                        if (v11 == var20_2) {
                            return var20_2;
                        }
                        ** GOTO lbl150
                    }
                    case 5: {
                        var14_16 = this.I$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v11 = $result;
lbl150:
                        // 2 sources

                        var15_18 = v11;
                        var18_22 = (ConnectionStatusDTO)var15_18;
                        var19_23 = var14_16;
                        var12_15 = new UpdateSignalConfigStatusPayloadDTO(var19_23 != 0, var18_22);
lbl154:
                        // 2 sources

                        return var12_15;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super UpdateSignalConfigStatusPayloadDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<UpdateSignalConfigStatusPayloadDTO>> updateSignalConfigCapiPublishHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super UpdateSignalConfigStatusPayloadDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            int I$0;
            int I$1;
            int I$2;
            long J$0;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ SignalConfigMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var23_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputAsMap = (Map)v0;
                        v1 = env.getArgument("id");
                        Intrinsics.checkNotNull((Object)v1);
                        pixelId = (String)v1;
                        var6_6 = inputAsMap.get("status");
                        Intrinsics.checkNotNull(var6_6, (String)"null cannot be cast to non-null type kotlin.Int");
                        status = (Integer)var6_6;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        vertxSessionId = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                        v2 = (Integer)env.getArgument("timeWindowMin");
                        if (v2 == null) {
                            v2 = Boxing.boxInt((int)60);
                        }
                        timeWindowMin = ((Number)v2).intValue();
                        v3 = (Long)env.getGraphQlContext().get((Object)"queryTimestamp");
                        queryTimestamp = v3 == null ? Instant.now().getEpochSecond() : v3.longValue();
                        var11_11 = tenantId;
                        if (!((var11_11 == null || var11_11.length() == 0) == false)) {
                            $i$a$-require-SignalConfigMutations$updateSignalConfigCapiPublishHandler$1$1 = false;
                            $i$a$-require-SignalConfigMutations$updateSignalConfigCapiPublishHandler$1$1 = "Null or blank tenantId passed.";
                            throw new IllegalArgumentException($i$a$-require-SignalConfigMutations$updateSignalConfigCapiPublishHandler$1$1.toString());
                        }
                        shouldBeActive = status > 0 ? 1 : 0;
                        v4 = SignalConfigMutations.access$getDataSourceManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = pixelId;
                        this.L$1 = tenantId;
                        this.L$2 = vertxSessionId;
                        this.I$0 = timeWindowMin;
                        this.J$0 = queryTimestamp;
                        this.I$1 = shouldBeActive;
                        this.label = 1;
                        v5 = v4.getDataSource(tenantId, pixelId, (Continuation<? super DataSourceDTO>)((Continuation)this));
                        ** if (v5 != var23_2) goto lbl43
lbl42:
                        // 1 sources

                        return var23_2;
lbl43:
                        // 1 sources

                        ** GOTO lbl55
                    }
                    case 1: {
                        shouldBeActive = this.I$1;
                        queryTimestamp = this.J$0;
                        timeWindowMin = this.I$0;
                        vertxSessionId = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        pixelId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl55:
                        // 2 sources

                        dataSource = (DataSourceDTO)v5;
                        pipelineId = dataSource.getAssociatedPipelines().get(0).getId();
                        v6 = SignalConfigMutations.access$getPipelineManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = pixelId;
                        this.L$1 = tenantId;
                        this.L$2 = vertxSessionId;
                        this.I$0 = timeWindowMin;
                        this.J$0 = queryTimestamp;
                        this.I$1 = shouldBeActive;
                        this.label = 2;
                        v7 = PipelineManager.getPipeline$default(v6, tenantId, pipelineId, null, null, null, false, (Continuation)this, 60, null);
                        ** if (v7 != var23_2) goto lbl69
lbl68:
                        // 1 sources

                        return var23_2;
lbl69:
                        // 1 sources

                        ** GOTO lbl81
                    }
                    case 2: {
                        shouldBeActive = this.I$1;
                        queryTimestamp = this.J$0;
                        timeWindowMin = this.I$0;
                        vertxSessionId = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        pixelId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl81:
                        // 2 sources

                        pipeline = (PipelineDTO)v7;
                        v8 = SignalConfigMutations.access$getDataDestinationManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = pixelId;
                        this.L$1 = tenantId;
                        this.L$2 = vertxSessionId;
                        this.I$0 = timeWindowMin;
                        this.J$0 = queryTimestamp;
                        this.I$1 = shouldBeActive;
                        this.label = 3;
                        v9 = DataDestinationManager.getDataDestination$default(v8, tenantId, pipeline.getDataDestinations().get(0).getId(), false, null, (Continuation)this, 12, null);
                        ** if (v9 != var23_2) goto lbl94
lbl93:
                        // 1 sources

                        return var23_2;
lbl94:
                        // 1 sources

                        ** GOTO lbl106
                    }
                    case 3: {
                        shouldBeActive = this.I$1;
                        queryTimestamp = this.J$0;
                        timeWindowMin = this.I$0;
                        vertxSessionId = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        pixelId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v9 = $result;
lbl106:
                        // 2 sources

                        dataDestination = (DataDestinationDTO)v9;
                        v10 = SignalConfigMutations.access$getDataDestinationManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = pixelId;
                        this.L$1 = tenantId;
                        this.L$2 = vertxSessionId;
                        this.I$0 = timeWindowMin;
                        this.J$0 = queryTimestamp;
                        this.I$1 = shouldBeActive;
                        this.label = 4;
                        v11 = v10.updateDataDestination(tenantId, dataDestination.getId(), "", Boxing.boxBoolean((boolean)(shouldBeActive != 0)), (Continuation<? super DataDestinationDTO>)((Continuation)this));
                        ** if (v11 != var23_2) goto lbl119
lbl118:
                        // 1 sources

                        return var23_2;
lbl119:
                        // 1 sources

                        ** GOTO lbl131
                    }
                    case 4: {
                        shouldBeActive = this.I$1;
                        queryTimestamp = this.J$0;
                        timeWindowMin = this.I$0;
                        vertxSessionId = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        pixelId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v11 = $result;
lbl131:
                        // 2 sources

                        var17_20 = 1;
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = pixelId;
                        this.L$1 = tenantId;
                        this.L$2 = vertxSessionId;
                        this.I$0 = timeWindowMin;
                        this.J$0 = queryTimestamp;
                        this.I$1 = shouldBeActive;
                        this.I$2 = var17_20;
                        this.label = 5;
                        v12 = SignalConfigMutations.access$getConnectionStatusForPixel(this.this$0, tenantId, pixelId, timeWindowMin, queryTimestamp, (Continuation)this);
                        ** if (v12 != var23_2) goto lbl144
lbl143:
                        // 1 sources

                        return var23_2;
lbl144:
                        // 1 sources

                        ** GOTO lbl157
                    }
                    case 5: {
                        var17_20 = this.I$2;
                        shouldBeActive = this.I$1;
                        queryTimestamp = this.J$0;
                        timeWindowMin = this.I$0;
                        vertxSessionId = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        pixelId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v12 = $result;
lbl157:
                        // 2 sources

                        var18_21 = v12;
                        var19_23 = (ConnectionStatusDTO)var18_21;
                        var20_24 = var17_20;
                        result = new UpdateSignalConfigStatusPayloadDTO(var20_24 != 0, var19_23);
                        v13 = SignalConfigMutations.access$getTelemetryLogger$p(this.this$0);
                        Intrinsics.checkNotNull((Object)vertxSessionId);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = pixelId;
                        this.L$1 = tenantId;
                        this.L$2 = vertxSessionId;
                        this.L$3 = result;
                        this.I$0 = timeWindowMin;
                        this.J$0 = queryTimestamp;
                        this.I$1 = shouldBeActive;
                        this.label = 6;
                        v14 = v13.logFunnelEvent(new FunnelEvent("signal_config_capi_publish_update", vertxSessionId, tenantId, null, new FunnelEventPipelineData(null, null, null, null, null, null, pixelId, null, 191, null), MapsKt.mapOf((Pair)TuplesKt.to((Object)"should_be_active", (Object)String.valueOf(shouldBeActive != 0))), 8, null), (Continuation)this);
                        ** if (v14 != var23_2) goto lbl175
lbl174:
                        // 1 sources

                        return var23_2;
lbl175:
                        // 1 sources

                        ** GOTO lbl188
                    }
                    case 6: {
                        shouldBeActive = this.I$1;
                        queryTimestamp = this.J$0;
                        timeWindowMin = this.I$0;
                        result = (UpdateSignalConfigStatusPayloadDTO)this.L$3;
                        vertxSessionId = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        pixelId = (String)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v14 = $result;
lbl188:
                            // 2 sources

                            var12_15 = result;
                            ** GOTO lbl230
                        }
                        catch (Exception e) {
                            v15 = SignalConfigMutations.access$getTelemetryLogger$p(this.this$0);
                            Intrinsics.checkNotNull((Object)vertxSessionId);
                            Intrinsics.checkNotNull((Object)tenantId);
                            this.L$0 = pixelId;
                            this.L$1 = tenantId;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.I$0 = timeWindowMin;
                            this.J$0 = queryTimestamp;
                            this.label = 7;
                            v16 = v15.logFunnelEvent(new FunnelEvent("signal_config_capi_publish_update", vertxSessionId, tenantId, new FunnelEventError(e), new FunnelEventPipelineData(null, null, null, null, null, null, pixelId, null, 191, null), MapsKt.mapOf((Pair)TuplesKt.to((Object)"should_be_active", (Object)String.valueOf(shouldBeActive != 0)))), (Continuation)this);
                            if (v16 == var23_2) {
                                return var23_2;
                            }
                            ** GOTO lbl212
                        }
                    }
                    case 7: {
                        queryTimestamp = this.J$0;
                        timeWindowMin = this.I$0;
                        tenantId = (String)this.L$1;
                        pixelId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v16 = $result;
lbl212:
                        // 2 sources

                        var17_20 = 0;
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.I$0 = var17_20;
                        this.label = 8;
                        v17 = SignalConfigMutations.access$getConnectionStatusForPixel(this.this$0, tenantId, pixelId, timeWindowMin, queryTimestamp, (Continuation)this);
                        if (v17 == var23_2) {
                            return var23_2;
                        }
                        ** GOTO lbl226
                    }
                    case 8: {
                        var17_20 = this.I$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v17 = $result;
lbl226:
                        // 2 sources

                        var18_22 = v17;
                        var21_26 = (ConnectionStatusDTO)var18_22;
                        var22_27 = var17_20;
                        var12_15 = new UpdateSignalConfigStatusPayloadDTO(var22_27 != 0, var21_26);
lbl230:
                        // 2 sources

                        return var12_15;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super UpdateSignalConfigStatusPayloadDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object getConnectionStatusForPixel(String var1_1, String var2_2, int var3_3, long var4_4, Continuation<? super ConnectionStatusDTO> $completion) {
        if (!($completion instanceof getConnectionStatusForPixel.1)) ** GOTO lbl-1000
        var9_6 = $completion;
        if ((var9_6.label & -2147483648) != 0) {
            var9_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ SignalConfigMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return SignalConfigMutations.access$getConnectionStatusForPixel(this.this$0, null, null, 0, 0L, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.signalStatusManager.computeStatusForPixelID(var1_1, var2_2, var3_3, (long)queryTimestamp, (Continuation<? super ConnectionStatusDTO>)$continuation);
                if (v0 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                result = (ConnectionStatusDTO)v0;
                return result;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<AutoConfigPayloadDTO>> applyAutoConfigHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super AutoConfigPayloadDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ SignalConfigMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                var23_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputAsMap = (Map)v0;
                        tenantId = inputAsMap.get("tenantId");
                        var6_6 = inputAsMap.get("pixelBatch");
                        v1 = pixelBatchAny = var6_6 instanceof List != false ? (List)var6_6 : null;
                        if (v1 != null) {
                            $this$mapNotNull$iv /* !! */  = v1;
                            $i$f$mapNotNull = false;
                            var10_11 = $this$mapNotNull$iv /* !! */ ;
                            destination$iv$iv = new ArrayList<E>();
                            $i$f$mapNotNullTo = false;
                            $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                            $i$f$forEach = false;
                            var15_20 = $this$forEach$iv$iv$iv.iterator();
                            while (var15_20.hasNext()) {
                                element$iv$iv = element$iv$iv$iv = var15_20.next();
                                $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                                it = element$iv$iv;
                                $i$a$-mapNotNull-SignalConfigMutations$applyAutoConfigHandler$1$pixelBatch$1 = false;
                                if ((it instanceof String != false ? (String)it : null) == null) continue;
                                it$iv$iv = it$iv$iv;
                                $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                                destination$iv$iv.add(it$iv$iv);
                            }
                            v2 = (List)destination$iv$iv;
                        } else {
                            v2 = CollectionsKt.emptyList();
                        }
                        pixelBatch = v2;
                        $this$mapNotNull$iv /* !! */  = inputAsMap.get("creationType");
                        creationType = $this$mapNotNull$iv /* !! */  instanceof String != false ? (String)$this$mapNotNull$iv /* !! */  : null;
                        tenantId = tenantId != null ? tenantId : "";
                        $i$f$mapNotNull = inputAsMap.get("metadataPayload");
                        Intrinsics.checkNotNull($i$f$mapNotNull, (String)"null cannot be cast to non-null type kotlin.String");
                        metadataPayload = (String)$i$f$mapNotNull;
                        token = SignalConfigMutations.access$getJwtProvider$p(this.this$0).extractToken(metadataPayload);
                        try {
                            payload = AutoConfigurationPayload.Companion.fromJWTToken(token);
                            break;
                        }
                        catch (Exception e) {
                            v3 = SignalConfigMutations.access$getTelemetryLogger$p(this.this$0);
                            var12_16 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                            Intrinsics.checkNotNullExpressionValue((Object)var12_16, (String)"id(...)");
                            this.L$0 = e;
                            this.label = 1;
                            v4 = v3.logFunnelEvent(new FunnelEvent("auto_config_apply", var12_16, tenantId, new FunnelEventError(e), new FunnelEventPipelineData(null, null, null, null, null, null, CollectionsKt.joinToString$default((Iterable)pixelBatch, (CharSequence)",", null, null, (int)0, null, null, (int)62, null), null, 191, null), null, 32, null), (Continuation)this);
                            if (v4 == var23_2) {
                                return var23_2;
                            }
                            ** GOTO lbl63
                        }
                    }
                    case 1: {
                        e = (Exception)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl63:
                        // 2 sources

                        throw new IllegalArgumentSGException("Error - required field is missing in the JWT payload: " + e, null, 2, null);
                    }
                }
                this.L$0 = env;
                this.L$1 = tenantId;
                this.L$2 = pixelBatch;
                this.label = 2;
                v5 = SignalConfigMutations.access$applyAutoConfigHandlerInternal(this.this$0, payload, tenantId, pixelBatch, creationType, env, (Continuation)this);
                if (v5 == var23_2) {
                    return var23_2;
                }
                ** GOTO lbl78
                {
                    case 2: {
                        pixelBatch = (List)this.L$2;
                        tenantId = (String)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl78:
                        // 2 sources

                        autoConfigPayloadDTO = (AutoConfigPayloadDTO)v5;
                        v6 = SignalConfigMutations.access$getTelemetryLogger$p(this.this$0);
                        var12_17 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                        Intrinsics.checkNotNullExpressionValue((Object)var12_17, (String)"id(...)");
                        this.L$0 = autoConfigPayloadDTO;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        v7 = v6.logFunnelEvent(new FunnelEvent("auto_config_apply", var12_17, tenantId, null, new FunnelEventPipelineData(null, null, null, null, null, null, CollectionsKt.joinToString$default((Iterable)pixelBatch, (CharSequence)",", null, null, (int)0, null, null, (int)62, null), null, 191, null), null, 40, null), (Continuation)this);
                        if (v7 == var23_2) {
                            return var23_2;
                        }
                        ** GOTO lbl94
                    }
                    case 3: {
                        autoConfigPayloadDTO = (AutoConfigPayloadDTO)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl94:
                        // 2 sources

                        return autoConfigPayloadDTO;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super AutoConfigPayloadDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final Object applyAutoConfigHandlerInternal(AutoConfigurationPayload payload, String tenantId, List<String> pixelBatch, String creationType, DataFetchingEnvironment env, Continuation<? super AutoConfigPayloadDTO> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super AutoConfigPayloadDTO>, Object>(tenantId, this, payload, env, pixelBatch, creationType, null){
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            final /* synthetic */ String $tenantId;
            final /* synthetic */ SignalConfigMutations this$0;
            final /* synthetic */ AutoConfigurationPayload $payload;
            final /* synthetic */ DataFetchingEnvironment $env;
            final /* synthetic */ List<String> $pixelBatch;
            final /* synthetic */ String $creationType;
            {
                this.$tenantId = $tenantId;
                this.this$0 = $receiver;
                this.$payload = $payload;
                this.$env = $env;
                this.$pixelBatch = $pixelBatch;
                this.$creationType = $creationType;
                super(2, $completion);
            }

            /*
             * Exception decompiling
             */
            public final Object invokeSuspend(Object var1_1) {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [12[CASE], 7[SWITCH]], but top level block is 2[TRYBLOCK]
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:139)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredReturn.dump(StructuredReturn.java:60)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                 *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                 *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                 *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                 *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                 *     at org.benf.cfr.reader.Main.main(Main.java:54)
                 */
                throw new IllegalStateException("Decompilation failed");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super AutoConfigPayloadDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    static /* synthetic */ Object applyAutoConfigHandlerInternal$default(SignalConfigMutations signalConfigMutations, AutoConfigurationPayload autoConfigurationPayload, String string, List list, String string2, DataFetchingEnvironment dataFetchingEnvironment, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            string = "";
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        return signalConfigMutations.applyAutoConfigHandlerInternal(autoConfigurationPayload, string, list, string2, dataFetchingEnvironment, (Continuation<? super AutoConfigPayloadDTO>)continuation);
    }

    /*
     * Exception decompiling
     */
    private final Object createPipelineForMultiplePixel(Tenant var1_1, AutoConfigurationPayload var2_2, List<String> var3_3, String var4_4, DataFetchingEnvironment var5_5, Continuation<? super AutoConfigPayloadDTO> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [15[CASE], 10[SWITCH]], but top level block is 1[TRYBLOCK]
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
    public final DataFetcher<CompletionStage<SignalConfigDTO>> setupPixelSignalConfig() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super SignalConfigDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            int I$0;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ SignalConfigMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                var19_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        this.L$0 = env;
                        this.label = 1;
                        v0 = TenantHelper.INSTANCE.getTenantFromEnv(env, SignalConfigMutations.access$getTenantDbDao$p(this.this$0), (Continuation)this);
                        if (v0 == var19_2) {
                            return var19_2;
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
                        v2 = inputAsMap.get("pixelId");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        pixelId = (String)v2;
                        v3 = inputAsMap.get("accessToken");
                        Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.String");
                        accessToken = (String)v3;
                        v4 = inputAsMap.get("businessId");
                        Intrinsics.checkNotNull(v4, (String)"null cannot be cast to non-null type kotlin.String");
                        businessId = (String)v4;
                        v5 = (Boolean)inputAsMap.get("createOB");
                        createOB = (int)(v5 != null ? v5 : true);
                        apiVersion = (String)inputAsMap.get("apiVersion");
                        var10_11 = apiVersion;
                        if (var10_11 == null || var10_11.length() == 0) {
                            apiVersion = "v21.0";
                        }
                        var11_12 /* !! */  = inputAsMap.get("externalId");
                        Intrinsics.checkNotNull((Object)var11_12 /* !! */ , (String)"null cannot be cast to non-null type kotlin.String");
                        externalId = (String)var11_12 /* !! */ ;
                        this.L$0 = env;
                        this.L$1 = tenant;
                        this.L$2 = pixelId;
                        this.L$3 = accessToken;
                        this.L$4 = businessId;
                        this.L$5 = apiVersion;
                        this.L$6 = externalId;
                        this.I$0 = createOB;
                        this.label = 2;
                        v6 = SignalConfigMutations.access$getAhpConfigFeatures$p(this.this$0).isSGWSideLoadingEnabled((Continuation)this);
                        if (v6 == var19_2) {
                            return var19_2;
                        }
                        ** GOTO lbl62
                    }
                    case 2: {
                        createOB = this.I$0;
                        externalId = (String)this.L$6;
                        apiVersion = (String)this.L$5;
                        businessId = (String)this.L$4;
                        accessToken = (String)this.L$3;
                        pixelId = (String)this.L$2;
                        tenant = (Tenant)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl62:
                        // 2 sources

                        if (((Boolean)v6).booleanValue()) {
                            v7 = SignalConfigMutations.access$getPipelineManager$p(this.this$0);
                            v8 = "Pipeline (" + pixelId + ")";
                            v9 = "Signals Gateway Pixel (" + pixelId + ")";
                            v10 = DataSourceType.ADVERTISER_HOSTED_PIXEL.toString();
                            v11 = Boxing.boxBoolean((boolean)(createOB != 0));
                            v12 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                            Intrinsics.checkNotNullExpressionValue((Object)v12, (String)"id(...)");
                            this.L$0 = env;
                            this.L$1 = tenant;
                            this.L$2 = pixelId;
                            this.L$3 = accessToken;
                            this.L$4 = businessId;
                            this.L$5 = apiVersion;
                            this.L$6 = externalId;
                            this.I$0 = createOB;
                            this.label = 3;
                            v13 = v7.createMetaCAPIDataPipelineWithSGWPixel(tenant, v8, pixelId, v9, v10, accessToken, businessId, apiVersion, v11, v12, (Continuation<? super PipelineDTO>)((Continuation)this));
                            if (v13 == var19_2) {
                                return var19_2;
                            }
                        }
                        ** GOTO lbl94
                    }
                    case 3: {
                        createOB = this.I$0;
                        externalId = (String)this.L$6;
                        apiVersion = (String)this.L$5;
                        businessId = (String)this.L$4;
                        accessToken = (String)this.L$3;
                        pixelId = (String)this.L$2;
                        tenant = (Tenant)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v13 = $result;
lbl94:
                        // 2 sources

                        var11_12 /* !! */  = SignalConfigMutations.access$getPipelineManager$p(this.this$0);
                        var12_13 = "Conversions API Gateway(" + pixelId + ")";
                        var13_14 = "Meta Pixel (" + pixelId + ")";
                        var14_15 = DataSourceType.META_PIXEL.toString();
                        var15_16 = "Meta Dataset (" + pixelId + ")";
                        var16_17 = DataDestinationType.META_CONVERSIONS_API.toString();
                        var17_18 = apiVersion;
                        var18_19 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                        v14 = Boxing.boxBoolean((boolean)(createOB != 0));
                        Intrinsics.checkNotNull((Object)var18_19);
                        this.L$0 = pixelId;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.label = 4;
                        v15 = var11_12 /* !! */ .createOrUpdateMetaCapiDataPipeline((Tenant)var3_4, var12_13, pixelId, var13_14, var14_15, var15_16, var16_17, accessToken, var17_18, businessId, externalId, v14, var18_19, (Continuation<? super Unit>)((Continuation)this));
                        if (v15 == var19_2) {
                            return var19_2;
                        }
                        ** GOTO lbl120
                    }
                    case 4: {
                        pixelId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v15 = $result;
lbl120:
                        // 2 sources

                        return SignalConfigMutations.access$computeSignalStatusPerPixel(this.this$0, pixelId, DataSetType.PIXEL.toString());
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super SignalConfigDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final SignalConfigDTO computeSignalStatusPerPixel(String pixelID, String dataSetType) {
        String id = "SignalConfig:" + pixelID;
        ConnectionStatusDTO connectionStatus = new ConnectionStatusDTO("ConnectionStatus:" + pixelID, true, true, true, true, null, false, pixelID, null, false, null, 0L, 0L, 0L, 0L);
        List list = CollectionsKt.emptyList();
        String string = dataSetType;
        if (string == null) {
            string = DataSetType.PIXEL.toString();
        }
        return new SignalConfigDTO(id, pixelID, list, connectionStatus, string);
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> deleteDataSource() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ SignalConfigMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var14_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        this.L$0 = env;
                        this.label = 1;
                        v0 = TenantHelper.INSTANCE.getTenantFromEnv(env, SignalConfigMutations.access$getTenantDbDao$p(this.this$0), (Continuation)this);
                        if (v0 == var14_2) {
                            return var14_2;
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
                        v1 = env.getArgument("id");
                        Intrinsics.checkNotNull((Object)v1);
                        dataSourceId = (String)v1;
                        v2 = SignalConfigMutations.access$getDataSourceManager$p(this.this$0);
                        v3 = tenant.getId();
                        Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getId(...)");
                        this.L$0 = env;
                        this.L$1 = tenant;
                        this.L$2 = dataSourceId;
                        this.label = 2;
                        v4 = v2.getDataSource(v3, dataSourceId, (Continuation<? super DataSourceDTO>)((Continuation)this));
                        if (v4 == var14_2) {
                            return var14_2;
                        }
                        ** GOTO lbl37
                    }
                    case 2: {
                        dataSourceId = (String)this.L$2;
                        tenant = (Tenant)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl37:
                        // 2 sources

                        dataSource = (DataSourceDTO)v4;
                        vertxSessionId = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                        var7_8 = dataSource.getAssociatedPipelines();
                        var8_9 = this.this$0;
                        $i$f$forEach = false;
                        var10_11 = $this$forEach$iv.iterator();
lbl43:
                        // 3 sources

                        while (var10_11.hasNext()) {
                            element$iv = var10_11.next();
                            pipeline = (PipelineBasicInfoDTO)element$iv;
                            $i$a$-forEach-SignalConfigMutations$deleteDataSource$1$1 = false;
                            v5 = SignalConfigMutations.access$getPipelineManager$p(var8_9);
                            v6 = tenant.getId();
                            Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"getId(...)");
                            v7 = pipeline.getId();
                            Intrinsics.checkNotNull((Object)vertxSessionId);
                            this.L$0 = tenant;
                            this.L$1 = dataSourceId;
                            this.L$2 = dataSource;
                            this.L$3 = vertxSessionId;
                            this.L$4 = var8_9;
                            this.L$5 = var10_11;
                            this.label = 3;
                            v8 = v5.deletePipeline(v6, v7, vertxSessionId, (Continuation<? super Unit>)this);
                            if (v8 != var14_2) continue;
                            return var14_2;
                        }
                        break;
                    }
                    case 3: {
                        $i$f$forEach = false;
                        $i$a$-forEach-SignalConfigMutations$deleteDataSource$1$1 = false;
                        var10_11 = (Iterator<T>)this.L$5;
                        var8_9 = (SignalConfigMutations)this.L$4;
                        vertxSessionId = (String)this.L$3;
                        dataSource = (DataSourceDTO)this.L$2;
                        dataSourceId = (String)this.L$1;
                        tenant = (Tenant)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v8 = $result;
                        ** GOTO lbl43
                    }
                }
                v9 = SignalConfigMutations.access$getTelemetryLogger$p(this.this$0);
                var7_8 = tenant.getId();
                var8_9 = new FunnelEventPipelineData(dataSourceId, dataSource.getType().toString(), null, null, null, null, null, null, 252, null);
                Intrinsics.checkNotNull((Object)vertxSessionId);
                Intrinsics.checkNotNull((Object)var7_8);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = null;
                this.label = 4;
                v10 = v9.logFunnelEvent(new FunnelEvent("source_delete", vertxSessionId, (String)var7_8, null, (FunnelEventPipelineData)var8_9, null, 40, null), (Continuation)this);
                if (v10 == var14_2) {
                    return var14_2;
                }
                ** GOTO lbl94
                {
                    case 4: {
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
lbl94:
                        // 2 sources

                        return Boxing.boxBoolean((boolean)true);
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
    public final DataFetcher<CompletionStage<List<SignalConfigDTO>>> setupMultiplePixels() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super List<? extends SignalConfigDTO>>, Object>(this, null){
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
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ SignalConfigMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var30_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        var6_5 = inputAsMap = (Map)v0;
                        key$iv = "dataSets";
                        $i$f$getListOfType = false;
                        v1 = $this$getListOfType$iv.get(key$iv);
                        if (v1 == null) ** GOTO lbl32
                        it$iv = v1;
                        $i$a$-let-AsListOfTypeKt$getListOfType$1$iv = false;
                        $this$asListOfType$iv$iv = (List)it$iv;
                        $i$f$asListOfType = false;
                        $this$all$iv$iv$iv = $this$asListOfType$iv$iv;
                        $i$f$all = false;
                        if (!($this$all$iv$iv$iv instanceof Collection) || !((Collection)$this$all$iv$iv$iv).isEmpty()) ** GOTO lbl22
                        v2 = true;
                        ** GOTO lbl30
lbl22:
                        // 1 sources

                        var15_19 = $this$all$iv$iv$iv.iterator();
                        while (var15_19.hasNext()) {
                            it$iv$iv = element$iv$iv$iv = var15_19.next();
                            $i$a$-all-AsListOfTypeKt$asListOfType$1$iv$iv = false;
                            if (it$iv$iv instanceof Map) continue;
                            v2 = false;
                            ** GOTO lbl30
                        }
                        v2 = true;
lbl30:
                        // 3 sources

                        v3 = v2 ? $this$asListOfType$iv$iv : null;
                        ** GOTO lbl33
lbl32:
                        // 1 sources

                        v3 = v4 = null;
lbl33:
                        // 2 sources

                        if (v3 == null) {
                            v4 = CollectionsKt.emptyList();
                        }
                        pixels = v4;
                        v5 = inputAsMap.get("accessToken");
                        Intrinsics.checkNotNull(v5, (String)"null cannot be cast to non-null type kotlin.String");
                        accessToken = (String)v5;
                        v6 = inputAsMap.get("businessId");
                        Intrinsics.checkNotNull(v6, (String)"null cannot be cast to non-null type kotlin.String");
                        businessId = (String)v6;
                        v7 = inputAsMap.get("externalId");
                        Intrinsics.checkNotNull(v7, (String)"null cannot be cast to non-null type kotlin.String");
                        externalId = (String)v7;
                        apiVersion = new Ref.ObjectRef();
                        apiVersion.element = (String)inputAsMap.get("apiVersion");
                        this.L$0 = env;
                        this.L$1 = pixels;
                        this.L$2 = accessToken;
                        this.L$3 = businessId;
                        this.L$4 = externalId;
                        this.L$5 = apiVersion;
                        this.label = 1;
                        v8 = TenantHelper.INSTANCE.getTenantFromEnv(env, SignalConfigMutations.access$getTenantDbDao$p(this.this$0), (Continuation)this);
                        if (v8 == var30_2) {
                            return var30_2;
                        }
                        ** GOTO lbl67
                    }
                    case 1: {
                        apiVersion = (Ref.ObjectRef)this.L$5;
                        externalId = (String)this.L$4;
                        businessId = (String)this.L$3;
                        accessToken = (String)this.L$2;
                        pixels = (List)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v8 = $result;
lbl67:
                        // 2 sources

                        tenant = (Tenant)v8;
                        $i$a$-let-AsListOfTypeKt$getListOfType$1$iv = (CharSequence)apiVersion.element;
                        if ($i$a$-let-AsListOfTypeKt$getListOfType$1$iv == null || $i$a$-let-AsListOfTypeKt$getListOfType$1$iv.length() == 0) {
                            apiVersion.element = "v21.0";
                        }
                        $i$a$-let-AsListOfTypeKt$getListOfType$1$iv = pixels;
                        var11_12 = this.this$0;
                        $i$f$map = false;
                        $this$all$iv$iv$iv = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        var16_21 = $this$mapTo$iv$iv.iterator();
lbl78:
                        // 2 sources

                        while (var16_21.hasNext()) {
                            item$iv$iv = var16_21.next();
                            $i$a$-all-AsListOfTypeKt$asListOfType$1$iv$iv = (Map)item$iv$iv;
                            var29_38 = destination$iv$iv;
                            $i$a$-map-SignalConfigMutations$setupMultiplePixels$1$1 = false;
                            v9 = it.get("dataSetId");
                            Intrinsics.checkNotNull(v9);
                            pixelId = (String)v9;
                            this.L$0 = env;
                            this.L$1 = pixels;
                            this.L$2 = accessToken;
                            this.L$3 = businessId;
                            this.L$4 = externalId;
                            this.L$5 = apiVersion;
                            this.L$6 = tenant;
                            this.L$7 = var11_12;
                            this.L$8 = destination$iv$iv;
                            this.L$9 = var16_21;
                            this.L$10 = pixelId;
                            this.L$11 = var29_38;
                            this.label = 2;
                            v10 = SignalConfigMutations.access$getAhpConfigFeatures$p((SignalConfigMutations)var11_12).isSGWSideLoadingEnabled((Continuation)this);
                            if (v10 == var30_2) {
                                return var30_2;
                            }
                            ** GOTO lbl122
                        }
                        break;
                    }
                    case 2: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-SignalConfigMutations$setupMultiplePixels$1$1 = false;
                        var29_38 = (Collection)this.L$11;
                        pixelId = (String)this.L$10;
                        var16_21 = (Iterator)this.L$9;
                        destination$iv$iv = (Collection)this.L$8;
                        var11_12 = (SignalConfigMutations)this.L$7;
                        tenant = (Tenant)this.L$6;
                        apiVersion = (Ref.ObjectRef)this.L$5;
                        externalId = (String)this.L$4;
                        businessId = (String)this.L$3;
                        accessToken = (String)this.L$2;
                        pixels = (List)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
lbl122:
                        // 2 sources

                        if (((Boolean)v10).booleanValue()) {
                            v11 = SignalConfigMutations.access$getPipelineManager$p((SignalConfigMutations)var11_12);
                            v12 = "Pipeline (" + pixelId + ")";
                            v13 = "Signals Gateway Pixel (" + pixelId + ")";
                            v14 = DataSourceType.ADVERTISER_HOSTED_PIXEL.toString();
                            v15 = (String)apiVersion.element;
                            v16 = Boxing.boxBoolean((boolean)true);
                            v17 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                            Intrinsics.checkNotNullExpressionValue((Object)v17, (String)"id(...)");
                            this.L$0 = env;
                            this.L$1 = pixels;
                            this.L$2 = accessToken;
                            this.L$3 = businessId;
                            this.L$4 = externalId;
                            this.L$5 = apiVersion;
                            this.L$6 = tenant;
                            this.L$7 = var11_12;
                            this.L$8 = destination$iv$iv;
                            this.L$9 = var16_21;
                            this.L$10 = pixelId;
                            this.L$11 = var29_38;
                            this.label = 3;
                            v18 = v11.createMetaCAPIDataPipelineWithSGWPixel(tenant, v12, pixelId, v13, v14, accessToken, businessId, v15, v16, v17, (Continuation<? super PipelineDTO>)this);
                            if (v18 == var30_2) {
                                return var30_2;
                            }
                        }
                        ** GOTO lbl166
                    }
                    case 3: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-SignalConfigMutations$setupMultiplePixels$1$1 = false;
                        var29_38 = (Collection)this.L$11;
                        pixelId = (String)this.L$10;
                        var16_21 = (Iterator)this.L$9;
                        destination$iv$iv = (Collection)this.L$8;
                        var11_12 = (SignalConfigMutations)this.L$7;
                        tenant = (Tenant)this.L$6;
                        apiVersion = (Ref.ObjectRef)this.L$5;
                        externalId = (String)this.L$4;
                        businessId = (String)this.L$3;
                        accessToken = (String)this.L$2;
                        pixels = (List)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v18 = $result;
lbl166:
                        // 2 sources

                        var21_30 = SignalConfigMutations.access$getPipelineManager$p((SignalConfigMutations)var11_12);
                        var22_31 = "Conversions API Gateway(" + pixelId + ")";
                        var23_32 = "Meta Pixel (" + pixelId + ")";
                        var24_33 = DataSourceType.META_PIXEL.toString();
                        var25_34 = "Meta Dataset (" + pixelId + ")";
                        var26_35 = DataDestinationType.META_CONVERSIONS_API.toString();
                        var27_36 = (String)apiVersion.element;
                        var28_37 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                        v19 = Boxing.boxBoolean((boolean)true);
                        Intrinsics.checkNotNull((Object)var28_37);
                        this.L$0 = env;
                        this.L$1 = pixels;
                        this.L$2 = accessToken;
                        this.L$3 = businessId;
                        this.L$4 = externalId;
                        this.L$5 = apiVersion;
                        this.L$6 = tenant;
                        this.L$7 = var11_12;
                        this.L$8 = destination$iv$iv;
                        this.L$9 = var16_21;
                        this.L$10 = var29_38;
                        this.L$11 = null;
                        this.label = 4;
                        v20 = var21_30.createMetaCAPIDataPipeline(tenant, var22_31, pixelId, var23_32, var24_33, var25_34, var26_35, accessToken, var27_36, businessId, externalId, v19, var28_37, (Continuation<? super PipelineDTO>)this);
                        if (v20 == var30_2) {
                            return var30_2;
                        }
                        ** GOTO lbl210
                    }
                    case 4: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-SignalConfigMutations$setupMultiplePixels$1$1 = false;
                        var29_38 = (Collection)this.L$10;
                        var16_21 = (Iterator<T>)this.L$9;
                        destination$iv$iv = (Collection)this.L$8;
                        var11_12 = (SignalConfigMutations)this.L$7;
                        tenant = (Tenant)this.L$6;
                        apiVersion = (Ref.ObjectRef)this.L$5;
                        externalId = (String)this.L$4;
                        businessId = (String)this.L$3;
                        accessToken = (String)this.L$2;
                        pixels = (List)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v20 = $result;
lbl210:
                        // 2 sources

                        var29_38.add((PipelineDTO)v20);
                        ** GOTO lbl78
                    }
                }
                (List)destination$iv$iv;
                v21 = SignalConfigMutations.access$getTelemetryLogger$p(this.this$0);
                $this$map$iv = tenant.getId();
                var11_12 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                $this$mapTo$iv$iv = CollectionsKt.joinToString$default((Iterable)pixels, (CharSequence)",", null, null, (int)0, null, (Function1)setupMultiplePixels.2.INSTANCE, (int)30, null);
                destination$iv$iv = PipelineType.META_CAPI_PIPELINE.toString();
                $i$f$map = new FunnelEventPipelineData(null, null, null, null, null, (String)destination$iv$iv, (String)$this$mapTo$iv$iv, businessId, 31, null);
                Intrinsics.checkNotNull((Object)var11_12);
                Intrinsics.checkNotNull((Object)$this$map$iv);
                this.L$0 = pixels;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = null;
                this.L$6 = null;
                this.L$7 = null;
                this.L$8 = null;
                this.L$9 = null;
                this.L$10 = null;
                this.label = 5;
                v22 = v21.logFunnelEvent(new FunnelEvent("pipeline_multiple_create", (String)var11_12, (String)$this$map$iv, null, $i$f$map, null, 40, null), (Continuation)this);
                if (v22 == var30_2) {
                    return var30_2;
                }
                ** GOTO lbl244
                {
                    case 5: {
                        pixels = (List)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v22 = $result;
lbl244:
                        // 2 sources

                        $this$map$iv = pixels;
                        var11_12 = this.this$0;
                        $i$f$map = false;
                        $this$mapTo$iv$iv = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        var16_21 = $this$mapTo$iv$iv.iterator();
                        while (var16_21.hasNext()) {
                            item$iv$iv = var16_21.next();
                            it = (Map)item$iv$iv;
                            var29_38 = destination$iv$iv;
                            $i$a$-map-SignalConfigMutations$setupMultiplePixels$1$3 = false;
                            v23 = it.get("dataSetId");
                            Intrinsics.checkNotNull(v23);
                            var29_38.add(SignalConfigMutations.access$computeSignalStatusPerPixel((SignalConfigMutations)var11_12, (String)v23, DataSetType.PIXEL.toString()));
                        }
                        return (List)destination$iv$iv;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super List<SignalConfigDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ DataSourceManager access$getDataSourceManager$p(SignalConfigMutations $this) {
        return $this.dataSourceManager;
    }

    public static final /* synthetic */ Object access$getConnectionStatusForPixel(SignalConfigMutations $this, String tenantId, String pixelId, int timeWindowMin, long queryTimestamp, Continuation $completion) {
        return $this.getConnectionStatusForPixel(tenantId, pixelId, timeWindowMin, queryTimestamp, (Continuation<? super ConnectionStatusDTO>)$completion);
    }

    public static final /* synthetic */ InfraTelemetryPublisher access$getTelemetryLogger$p(SignalConfigMutations $this) {
        return $this.telemetryLogger;
    }

    public static final /* synthetic */ PipelineManager access$getPipelineManager$p(SignalConfigMutations $this) {
        return $this.pipelineManager;
    }

    public static final /* synthetic */ DataDestinationManager access$getDataDestinationManager$p(SignalConfigMutations $this) {
        return $this.dataDestinationManager;
    }

    public static final /* synthetic */ JWTProvider access$getJwtProvider$p(SignalConfigMutations $this) {
        return $this.jwtProvider;
    }

    public static final /* synthetic */ Object access$applyAutoConfigHandlerInternal(SignalConfigMutations $this, AutoConfigurationPayload payload, String tenantId, List pixelBatch, String creationType, DataFetchingEnvironment env, Continuation $completion) {
        return $this.applyAutoConfigHandlerInternal(payload, tenantId, pixelBatch, creationType, env, (Continuation<? super AutoConfigPayloadDTO>)$completion);
    }

    public static final /* synthetic */ TenantDbDao access$getTenantDbDao$p(SignalConfigMutations $this) {
        return $this.tenantDbDao;
    }

    public static final /* synthetic */ AHPConfigFeatures access$getAhpConfigFeatures$p(SignalConfigMutations $this) {
        return $this.ahpConfigFeatures;
    }

    public static final /* synthetic */ Object access$createPipelineForMultiplePixel(SignalConfigMutations $this, Tenant tenant, AutoConfigurationPayload payload, List pixelIdList, String creationType, DataFetchingEnvironment env, Continuation $completion) {
        return $this.createPipelineForMultiplePixel(tenant, payload, pixelIdList, creationType, env, (Continuation<? super AutoConfigPayloadDTO>)$completion);
    }

    public static final /* synthetic */ SignalConfigDTO access$computeSignalStatusPerPixel(SignalConfigMutations $this, String pixelID, String dataSetType) {
        return $this.computeSignalStatusPerPixel(pixelID, dataSetType);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/SignalConfigMutations$Companion;", "", "()V", "CAPIG", "", "SGW", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

