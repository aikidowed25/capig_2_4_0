/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper$OptimalAndFallbackDomain
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelConfigVO
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.EventRuleGroupVO
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.IwlParametersVO
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  com.google.gson.Gson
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
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventRuleGroupDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.GatewayFirstPartyPixelConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.IWLParametersDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineBasicInfoDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.EventRuleGroupVO;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.IwlParametersVO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import com.google.gson.Gson;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00b6\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u001e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020$H\u0086@\u00a2\u0006\u0002\u0010'J.\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020&H\u0086@\u00a2\u0006\u0002\u0010+J\u001e\u0010,\u001a\u00020&2\u0006\u0010%\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0086@\u00a2\u0006\u0002\u0010-J\u001e\u0010.\u001a\u00020/2\u0006\u0010%\u001a\u00020&2\u0006\u00100\u001a\u00020&H\u0086@\u00a2\u0006\u0002\u0010-J\u001e\u00101\u001a\u0002022\u0006\u0010%\u001a\u00020&2\u0006\u00100\u001a\u00020&H\u0086@\u00a2\u0006\u0002\u0010-J8\u00103\u001a\b\u0012\u0004\u0012\u00020$042\u0006\u0010%\u001a\u00020&2\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010&2\b\u00108\u001a\u0004\u0018\u00010&H\u0086@\u00a2\u0006\u0002\u00109J\u001e\u0010:\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0086@\u00a2\u0006\u0002\u0010-J\u001c\u0010;\u001a\b\u0012\u0004\u0012\u00020$0<2\u0006\u0010%\u001a\u00020&H\u0086@\u00a2\u0006\u0002\u0010=J.\u0010>\u001a\b\u0012\u0004\u0012\u0002020<2\u0006\u0010%\u001a\u00020&2\u0010\b\u0002\u0010?\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010<H\u0086@\u00a2\u0006\u0002\u0010AJ\u0018\u0010B\u001a\u0004\u0018\u00010&2\u0006\u0010(\u001a\u00020&H\u0086@\u00a2\u0006\u0002\u0010=J0\u0010C\u001a\u0002022\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020$2\u0010\b\u0002\u0010?\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010<H\u0086@\u00a2\u0006\u0002\u0010DJ6\u0010E\u001a\u0002022\u0006\u0010%\u001a\u00020&2\u0006\u00100\u001a\u00020&2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010HH\u0086@\u00a2\u0006\u0002\u0010IJ\u001e\u0010J\u001a\u00020/2\u0006\u0010%\u001a\u00020&2\u0006\u0010K\u001a\u00020$H\u0086@\u00a2\u0006\u0002\u0010'J@\u0010L\u001a\u00020/2\u0006\u0010M\u001a\u00020&2\u0006\u0010N\u001a\u00020&2\u0006\u0010%\u001a\u00020&2\u0006\u0010O\u001a\u00020&2\u0006\u0010P\u001a\u00020&2\b\b\u0002\u0010Q\u001a\u00020HH\u0086@\u00a2\u0006\u0002\u0010RJ.\u0010S\u001a\u00020/2\u0006\u0010M\u001a\u00020&2\u0006\u0010%\u001a\u00020&2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020HH\u0086@\u00a2\u0006\u0002\u0010WR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006X"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;", "", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "openBridgeClient", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;", "ahPixelService", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "DATA_SOURCE_ID_PATTERN", "Lkotlin/text/Regex;", "logger", "Lmu/KLogger;", "convertToESTRuleGroupsDTO", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventRuleGroupDTO;", "rule", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/EventRuleGroupVO;", "convertToGatewayPixelConfigDTO", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GatewayFirstPartyPixelConfigDTO;", "config", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/AhPixelConfigVO;", "convertToIWLParametersDTO", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/IWLParametersDTO;", "parameters", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/IwlParametersVO;", "createDataSource", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "tenantId", "", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dataSourceId", "dataSourceName", "dataSourceType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createGatewayPixelHeaderCode", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteDataSource", "", "id", "getDataSource", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "getDataSourceByPage", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "limit", "", "lastEvaluatedKey", "idFilter", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataSourceConfig", "getDataSourceConfigsForTenant", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataSourcesForTenant", "loadedPipelines", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantIdFromDataSourceId", "toDTO", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDataSource", "name", "active", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDataSourceByConfig", "dataSourceConfig", "updateOBForSGWPixel", "sgwPixelSourceId", "accessToken", "pixelId", "businessId", "fromMeta", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOBSideLoading", "metaConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;", "isSideLoadingEnabled", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataSourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSourceManager.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,421:1\n1557#2:422\n1628#2,3:423\n774#2:426\n865#2:427\n1755#2,3:428\n866#2:431\n1557#2:432\n1628#2,3:433\n1557#2:436\n1628#2,3:437\n1557#2:440\n1628#2,3:441\n*S KotlinDebug\n*F\n+ 1 DataSourceManager.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager\n*L\n83#1:422\n83#1:423,3\n331#1:426\n331#1:427\n331#1:428,3\n331#1:431\n332#1:432\n332#1:433,3\n375#1:436\n375#1:437,3\n376#1:440\n376#1:441,3\n*E\n"})
public final class DataSourceManager {
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final OpenBridgeClient openBridgeClient;
    @NotNull
    private final AhPixelService ahPixelService;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final KLogger logger;
    @NotNull
    private final Regex DATA_SOURCE_ID_PATTERN;

    @Inject
    public DataSourceManager(@NotNull DataSourceDbDao dataSourceDbDao, @NotNull PipelineDbDao pipelineDbDao, @NotNull TenantDbDao tenantDbDao, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull DomainHelper domainHelper, @NotNull OpenBridgeClient openBridgeClient, @NotNull AhPixelService ahPixelService, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)openBridgeClient, (String)"openBridgeClient");
        Intrinsics.checkNotNullParameter((Object)ahPixelService, (String)"ahPixelService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.dataSourceDbDao = dataSourceDbDao;
        this.pipelineDbDao = pipelineDbDao;
        this.tenantDbDao = tenantDbDao;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.domainHelper = domainHelper;
        this.openBridgeClient = openBridgeClient;
        this.ahPixelService = ahPixelService;
        this.clusterMetadata = clusterMetadata;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        this.DATA_SOURCE_ID_PATTERN = new Regex("^\\d{1,19}$");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getDataSource(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super DataSourceDTO> $completion) {
        if (!($completion instanceof getDataSource.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataSource(null, null, (Continuation<? super DataSourceDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.getDataSourceConfig(tenantId, (String)id, (Continuation<? super DataSourceConfig>)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                dataSourceConfig = (DataSourceConfig)v0;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = DataSourceManager.toDTO$default(this, tenantId, dataSourceConfig, null, (Continuation)$continuation, 4, null);
                if (v1 == var7_6) {
                    return var7_6;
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

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getDataSourceConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super DataSourceConfig> $completion) {
        if (!($completion instanceof getDataSourceConfig.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataSourceConfig(null, null, (Continuation<? super DataSourceConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.getById((String)tenantId, (String)dataSourceId, (Continuation)$continuation);
                if (v0 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                Intrinsics.checkNotNull((Object)v0);
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object createDataSource(@NotNull String tenantId, @NotNull String dataSourceId, @NotNull String dataSourceName, @NotNull String dataSourceType, @NotNull Continuation<? super DataSourceConfig> $completion) {
        DataSourceConfig newConfig = new DataSourceConfig(dataSourceId, dataSourceName, dataSourceType, true, (Map)new LinkedHashMap());
        return this.createDataSource(tenantId, newConfig, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createDataSource(@NotNull String var1_1, @NotNull DataSourceConfig var2_2, @NotNull Continuation<? super DataSourceConfig> $completion) {
        if (!($completion instanceof createDataSource.2)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createDataSource(null, null, (Continuation<? super DataSourceConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = config;
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.insert((String)tenantId, config, (Continuation)$continuation);
                if (v0 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                config = (DataSourceConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                return config;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getDataSourcesForTenant(@NotNull String var1_1, @Nullable List<PipelineConfig> var2_2, @NotNull Continuation<? super List<DataSourceDTO>> $completion) {
        if (!($completion instanceof getDataSourcesForTenant.1)) ** GOTO lbl-1000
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
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataSourcesForTenant(null, null, (Continuation<? super List<DataSourceDTO>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = loadedPipelines;
                if (v0 != null) ** GOTO lbl27
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v1 = this.pipelineDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                if (v1 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl26:
                // 2 sources

                v0 = (List)v1;
lbl27:
                // 2 sources

                pipelines = v0;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelines;
                $continuation.label = 2;
                v2 = this.dataSourceDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                if (v2 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl42
            }
            case 2: {
                pipelines = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl42:
                // 2 sources

                $this$map$iv = (Iterable)v2;
                $i$f$map = false;
                var7_10 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var10_13 = $this$mapTo$iv$iv.iterator();
lbl48:
                // 2 sources

                while (var10_13.hasNext()) {
                    item$iv$iv = var10_13.next();
                    var12_15 = (DataSourceConfig)item$iv$iv;
                    var14_17 = destination$iv$iv;
                    $i$a$-map-DataSourceManager$getDataSourcesForTenant$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = pipelines;
                    $continuation.L$3 = destination$iv$iv;
                    $continuation.L$4 = var10_13;
                    $continuation.L$5 = var14_17;
                    $continuation.label = 3;
                    v3 = this.toDTO(tenantId, (DataSourceConfig)it, pipelines, (Continuation<? super DataSourceDTO>)$continuation);
                    if (v3 == var17_6) {
                        return var17_6;
                    }
                    ** GOTO lbl77
                }
                break;
            }
            case 3: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-DataSourceManager$getDataSourcesForTenant$2 = false;
                var14_17 = (Collection)$continuation.L$5;
                var10_13 = (Iterator<T>)$continuation.L$4;
                destination$iv$iv = (Collection)$continuation.L$3;
                pipelines = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl77:
                // 2 sources

                var14_17.add((DataSourceDTO)v3);
                ** GOTO lbl48
            }
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getDataSourcesForTenant$default(DataSourceManager dataSourceManager, String string, List list, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            list = null;
        }
        return dataSourceManager.getDataSourcesForTenant(string, list, (Continuation<? super List<DataSourceDTO>>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getDataSourceByPage(@NotNull String var1_1, int var2_2, @Nullable String var3_3, @Nullable String var4_4, @NotNull Continuation<? super EntityPage<DataSourceConfig>> $completion) {
        if (!($completion instanceof getDataSourceByPage.1)) ** GOTO lbl-1000
        var8_6 = $completion;
        if ((var8_6.label & -2147483648) != 0) {
            var8_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataSourceByPage(null, 0, null, null, (Continuation<? super EntityPage<DataSourceConfig>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.getByPageForTenant((String)tenantId, (int)limit, (String)lastEvaluatedKey, (String)idFilter, (Continuation)$continuation);
                if (v0 == var9_8) {
                    return var9_8;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                dataSourcePaginated = (EntityPage)v0;
                return dataSourcePaginated;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object getDataSourceConfigsForTenant(@NotNull String tenantId, @NotNull Continuation<? super List<DataSourceConfig>> $completion) {
        return this.dataSourceDbDao.getAllForTenant(tenantId, $completion);
    }

    @Nullable
    public final Object getTenantIdFromDataSourceId(@NotNull String dataSourceId, @NotNull Continuation<? super String> $completion) {
        return this.dataSourceDbDao.getTenantId(dataSourceId, $completion);
    }

    @Nullable
    public final Object deleteDataSource(@NotNull String tenantId, @NotNull String id, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.dataSourceDbDao.delete(tenantId, id, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object updateDataSourceByConfig(@NotNull String tenantId, @NotNull DataSourceConfig dataSourceConfig, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.dataSourceDbDao.update(tenantId, dataSourceConfig, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateDataSource(@NotNull String var1_1, @NotNull String var2_2, @Nullable String var3_3, @Nullable Boolean var4_4, @NotNull Continuation<? super DataSourceDTO> $completion) {
        if (!($completion instanceof updateDataSource.1)) ** GOTO lbl-1000
        var9_6 = $completion;
        if ((var9_6.label & -2147483648) != 0) {
            var9_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateDataSource(null, null, null, null, (Continuation<? super DataSourceDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = name;
                $continuation.L$3 = active;
                $continuation.label = 1;
                v0 = this.getDataSourceConfig(tenantId, (String)id, (Continuation<? super DataSourceConfig>)$continuation);
                if (v0 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl28
            }
            case 1: {
                active = (Boolean)$continuation.L$3;
                name = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                dataSourceConfig = (DataSourceConfig)v0;
                var7_10 = name;
                if (!(var7_10 == null || var7_10.length() == 0)) {
                    dataSourceConfig.setName(name);
                }
                if (active != null) {
                    dataSourceConfig.setEnabled(active.booleanValue());
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceConfig;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.dataSourceDbDao.update(tenantId, dataSourceConfig, (Continuation)$continuation);
                if (v1 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl49
            }
            case 2: {
                dataSourceConfig = (DataSourceConfig)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl49:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v2 = DataSourceManager.toDTO$default(this, tenantId, dataSourceConfig, null, (Continuation)$continuation, 4, null);
                if (v2 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl60
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl60:
                // 2 sources

                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object updateDataSource$default(DataSourceManager dataSourceManager, String string, String string2, String string3, Boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 8) != 0) {
            bl = null;
        }
        return dataSourceManager.updateDataSource(string, string2, string3, bl, (Continuation<? super DataSourceDTO>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateOBForSGWPixel(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull String var5_5, boolean var6_6, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateOBForSGWPixel.1)) ** GOTO lbl-1000
        var16_8 = $completion;
        if ((var16_8.label & -2147483648) != 0) {
            var16_8.label -= -2147483648;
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
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateOBForSGWPixel(null, null, null, null, null, false, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = sgwPixelSourceId;
                $continuation.L$2 = accessToken;
                $continuation.L$3 = tenantId;
                $continuation.L$4 = pixelId;
                $continuation.L$5 = businessId;
                $continuation.Z$0 = fromMeta;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getByIdFast((Serializable)tenantId, (Continuation)$continuation);
                ** if (v0 != var17_10) goto lbl25
lbl24:
                // 1 sources

                return var17_10;
lbl25:
                // 1 sources

                ** GOTO lbl38
            }
            case 1: {
                fromMeta = $continuation.Z$0;
                businessId = (String)$continuation.L$5;
                pixelId = (String)$continuation.L$4;
                tenantId = (String)$continuation.L$3;
                accessToken = (String)$continuation.L$2;
                sgwPixelSourceId = (String)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl38:
                // 2 sources

                Intrinsics.checkNotNull((Object)v0);
                tenant = (Tenant)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = sgwPixelSourceId;
                $continuation.L$2 = accessToken;
                $continuation.L$3 = tenantId;
                $continuation.L$4 = pixelId;
                $continuation.L$5 = businessId;
                $continuation.L$6 = tenant;
                $continuation.Z$0 = fromMeta;
                $continuation.label = 2;
                v1 = this.domainHelper.getOptimalAndFallbackDomain(tenant, (Continuation)$continuation);
                ** if (v1 != var17_10) goto lbl52
lbl51:
                // 1 sources

                return var17_10;
lbl52:
                // 1 sources

                ** GOTO lbl66
            }
            case 2: {
                fromMeta = $continuation.Z$0;
                tenant = (Tenant)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                pixelId = (String)$continuation.L$4;
                tenantId = (String)$continuation.L$3;
                accessToken = (String)$continuation.L$2;
                sgwPixelSourceId = (String)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl66:
                // 2 sources

                optimalAndFallbackDomain = (DomainHelper.OptimalAndFallbackDomain)v1;
                endpoint = "https://" + optimalAndFallbackDomain.getOptimalDomain();
                fallbackDomain = "https://" + optimalAndFallbackDomain.getFallbackDomain();
                v2 = tenant.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"getIngressDomains(...)");
                v3 = (TenantIngressDomain)CollectionsKt.firstOrNull((List)v2);
                var13_16 = v3 != null ? v3.getIngressDomain() : null;
                if (var13_16 == null || StringsKt.isBlank((CharSequence)var13_16) != false) {
                    v4 = optimalAndFallbackDomain.getOptimalDomain();
                } else {
                    var14_17 = tenant.getIngressDomains();
                    Intrinsics.checkNotNullExpressionValue((Object)var14_17, (String)"getIngressDomains(...)");
                    v5 = (TenantIngressDomain)CollectionsKt.firstOrNull((List)var14_17);
                    v4 = v5 != null ? v5.getIngressDomain() : null;
                    if (v4 == null) {
                        v4 = "";
                    }
                }
                ingressDomain = v4;
                v6 = new Gson().toJson((Object)new MetaCAPIConfig(accessToken, pixelId, "v21.0", businessId, null, 16, null));
                Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"toJson(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = sgwPixelSourceId;
                $continuation.L$2 = accessToken;
                $continuation.L$3 = tenantId;
                $continuation.L$4 = pixelId;
                $continuation.L$5 = businessId;
                $continuation.L$6 = endpoint;
                $continuation.L$7 = fallbackDomain;
                $continuation.L$8 = ingressDomain;
                $continuation.Z$0 = fromMeta;
                $continuation.label = 3;
                v7 = this.ahPixelService.updateMetaCAPIConfig(tenantId, sgwPixelSourceId, v6, (Continuation)$continuation);
                ** if (v7 != var17_10) goto lbl99
lbl98:
                // 1 sources

                return var17_10;
lbl99:
                // 1 sources

                ** GOTO lbl115
            }
            case 3: {
                fromMeta = $continuation.Z$0;
                ingressDomain = (String)$continuation.L$8;
                fallbackDomain = (String)$continuation.L$7;
                endpoint = (String)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                pixelId = (String)$continuation.L$4;
                tenantId = (String)$continuation.L$3;
                accessToken = (String)$continuation.L$2;
                sgwPixelSourceId = (String)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl115:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = sgwPixelSourceId;
                $continuation.L$2 = accessToken;
                $continuation.L$3 = tenantId;
                $continuation.L$4 = pixelId;
                $continuation.L$5 = businessId;
                $continuation.L$6 = endpoint;
                $continuation.L$7 = fallbackDomain;
                $continuation.L$8 = null;
                $continuation.Z$0 = fromMeta;
                $continuation.label = 4;
                v8 = this.domainHelper.getStaticDomainForTenant(ingressDomain, (Continuation)$continuation);
                ** if (v8 != var17_10) goto lbl129
lbl128:
                // 1 sources

                return var17_10;
lbl129:
                // 1 sources

                ** GOTO lbl144
            }
            case 4: {
                fromMeta = $continuation.Z$0;
                fallbackDomain = (String)$continuation.L$7;
                endpoint = (String)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                pixelId = (String)$continuation.L$4;
                tenantId = (String)$continuation.L$3;
                accessToken = (String)$continuation.L$2;
                sgwPixelSourceId = (String)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl144:
                // 2 sources

                cdnDBasedDomain = (String)v8;
                cdnBaseDomainUrl = "https://" + cdnDBasedDomain;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.label = 5;
                v9 = this.openBridgeClient.onboardOpenBridgeForSGWPixel(var3_3, pixelId, (String)endpoint, this.clusterMetadata.getInstanceId(), this.clusterMetadata.getAppVersion(), this.clusterMetadata.getClusterType().getValue(), (String)fallbackDomain, businessId, var2_2, var1_1, cdnBaseDomainUrl, fromMeta != false, (Continuation)$continuation);
                ** if (v9 != var17_10) goto lbl158
lbl157:
                // 1 sources

                return var17_10;
lbl158:
                // 1 sources

                ** GOTO lbl167
            }
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl167:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object updateOBForSGWPixel$default(DataSourceManager dataSourceManager, String string, String string2, String string3, String string4, String string5, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 0x20) != 0) {
            bl = true;
        }
        return dataSourceManager.updateOBForSGWPixel(string, string2, string3, string4, string5, bl, (Continuation<? super Unit>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateOBSideLoading(@NotNull String var1_1, @NotNull String var2_2, @NotNull MetaCAPIConfig var3_3, boolean var4_4, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateOBSideLoading.1)) ** GOTO lbl-1000
        var21_6 = $completion;
        if ((var21_6.label & -2147483648) != 0) {
            var21_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateOBSideLoading(null, null, null, false, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var22_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = sgwPixelSourceId;
                $continuation.L$2 = tenantId;
                $continuation.L$3 = metaConfig;
                $continuation.Z$0 = isSideLoadingEnabled;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getByIdFast((Serializable)tenantId, (Continuation)$continuation);
                ** if (v0 != var22_8) goto lbl23
lbl22:
                // 1 sources

                return var22_8;
lbl23:
                // 1 sources

                ** GOTO lbl34
            }
            case 1: {
                isSideLoadingEnabled = $continuation.Z$0;
                metaConfig = (MetaCAPIConfig)$continuation.L$3;
                tenantId = (String)$continuation.L$2;
                sgwPixelSourceId = (String)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl34:
                // 2 sources

                Intrinsics.checkNotNull((Object)v0);
                tenant = (Tenant)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = sgwPixelSourceId;
                $continuation.L$2 = tenantId;
                $continuation.L$3 = metaConfig;
                $continuation.L$4 = tenant;
                $continuation.Z$0 = isSideLoadingEnabled;
                $continuation.label = 2;
                v1 = this.domainHelper.getOptimalAndFallbackDomain(tenant, (Continuation)$continuation);
                ** if (v1 != var22_8) goto lbl46
lbl45:
                // 1 sources

                return var22_8;
lbl46:
                // 1 sources

                ** GOTO lbl58
            }
            case 2: {
                isSideLoadingEnabled = $continuation.Z$0;
                tenant = (Tenant)$continuation.L$4;
                metaConfig = (MetaCAPIConfig)$continuation.L$3;
                tenantId = (String)$continuation.L$2;
                sgwPixelSourceId = (String)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl58:
                // 2 sources

                optimalAndFallbackDomain = (DomainHelper.OptimalAndFallbackDomain)v1;
                endpoint = "https://" + optimalAndFallbackDomain.getOptimalDomain();
                v2 = tenant.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"getIngressDomains(...)");
                v3 = (TenantIngressDomain)CollectionsKt.firstOrNull((List)v2);
                var10_13 = v3 != null ? v3.getIngressDomain() : null;
                if (var10_13 == null || StringsKt.isBlank((CharSequence)var10_13) != false) {
                    v4 = optimalAndFallbackDomain.getOptimalDomain();
                } else {
                    var11_14 = tenant.getIngressDomains();
                    Intrinsics.checkNotNullExpressionValue((Object)var11_14, (String)"getIngressDomains(...)");
                    v5 = (TenantIngressDomain)CollectionsKt.firstOrNull((List)var11_14);
                    v4 = v5 != null ? v5.getIngressDomain() : null;
                    if (v4 == null) {
                        v4 = "";
                    }
                }
                ingressDomain = v4;
                $continuation.L$0 = this;
                $continuation.L$1 = sgwPixelSourceId;
                $continuation.L$2 = tenantId;
                $continuation.L$3 = metaConfig;
                $continuation.L$4 = endpoint;
                $continuation.Z$0 = isSideLoadingEnabled;
                $continuation.label = 3;
                v6 = this.domainHelper.getStaticDomainForTenant(ingressDomain, (Continuation)$continuation);
                ** if (v6 != var22_8) goto lbl84
lbl83:
                // 1 sources

                return var22_8;
lbl84:
                // 1 sources

                ** GOTO lbl96
            }
            case 3: {
                isSideLoadingEnabled = $continuation.Z$0;
                endpoint = (String)$continuation.L$4;
                metaConfig = (MetaCAPIConfig)$continuation.L$3;
                tenantId = (String)$continuation.L$2;
                sgwPixelSourceId = (String)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl96:
                // 2 sources

                cdnDBasedDomain = (String)v6;
                cdnBaseDomainUrl = "https://" + cdnDBasedDomain;
                var12_16 = this.openBridgeClient;
                v7 = metaConfig.getDestinationId();
                Intrinsics.checkNotNull((Object)v7);
                var13_17 = CollectionsKt.listOf((Object)v7);
                var14_18 = this.clusterMetadata.getInstanceId();
                var15_19 = this.clusterMetadata.getAppVersion();
                var16_20 = this.clusterMetadata.getClusterType().getValue();
                var17_21 = metaConfig.getBusinessId();
                var18_22 = metaConfig.getAccessToken();
                var19_23 = metaConfig.getApiVersion();
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 4;
                v8 = var12_16.bulkOnboardOrUpdateOpenBridge(var2_2, var13_17, var17_21, var19_23, var18_22, (String)endpoint, var14_18, var15_19, var16_20, true, null, var1_1, cdnBaseDomainUrl, Boxing.boxBoolean((boolean)(isSideLoadingEnabled != false)), (Continuation)$continuation);
                ** if (v8 != var22_8) goto lbl117
lbl116:
                // 1 sources

                return var22_8;
lbl117:
                // 1 sources

                ** GOTO lbl128
            }
            case 4: {
                this = (DataSourceManager)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v8 = $result;
                }
                catch (Exception e) {
                    this.logger.error((Function0)new Function0<Object>(e){
                        final /* synthetic */ Exception $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$e.getMessage();
                        }
                    });
                    throw e;
                }
lbl128:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createGatewayPixelHeaderCode(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super String> $completion) {
        block15: {
            if (!($completion instanceof createGatewayPixelHeaderCode.1)) ** GOTO lbl-1000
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
                    /* synthetic */ Object result;
                    final /* synthetic */ DataSourceManager this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.createGatewayPixelHeaderCode(null, null, (Continuation<? super String>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var17_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    if (!this.DATA_SOURCE_ID_PATTERN.matches((CharSequence)dataSourceId)) {
                        throw new BadRequestSGException("DataSource Id is not valid.", null, 2, null);
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = dataSourceId;
                    $continuation.label = 1;
                    v0 = TenantHelper.INSTANCE.getActiveTenantFromDB((String)tenantId, this.tenantDbDao, (Continuation)$continuation);
                    if (v0 == var17_6) {
                        return var17_6;
                    }
                    ** GOTO lbl26
                }
                case 1: {
                    dataSourceId = (String)$continuation.L$1;
                    this = (DataSourceManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl26:
                    // 2 sources

                    tenant = (Tenant)v0;
                    v1 = tenant.getIngressDomains();
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getIngressDomains(...)");
                    v2 = (TenantIngressDomain)CollectionsKt.firstOrNull((List)v1);
                    var6_8 = v2 != null ? v2.getIngressDomain() : null;
                    if (!(var6_8 == null || StringsKt.isBlank((CharSequence)var6_8) != false)) break;
                    $continuation.L$0 = this;
                    $continuation.L$1 = dataSourceId;
                    $continuation.label = 2;
                    v3 = this.domainHelper.getOptimalAndFallbackDomain(tenant, (Continuation)$continuation);
                    if (v3 == var17_6) {
                        return var17_6;
                    }
                    ** GOTO lbl44
                }
                case 2: {
                    dataSourceId = (String)$continuation.L$1;
                    this = (DataSourceManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl44:
                    // 2 sources

                    v4 = ((DomainHelper.OptimalAndFallbackDomain)v3).getOptimalDomain();
                    break block15;
                }
            }
            var7_9 = tenant.getIngressDomains();
            Intrinsics.checkNotNullExpressionValue((Object)var7_9, (String)"getIngressDomains(...)");
            v5 = (TenantIngressDomain)CollectionsKt.firstOrNull((List)var7_9);
            v4 = v5 != null ? v5.getIngressDomain() : null;
            if (v4 == null) {
                v4 = "";
            }
        }
        ingressDomain = v4;
        $continuation.L$0 = this;
        $continuation.L$1 = dataSourceId;
        $continuation.L$2 = ingressDomain;
        $continuation.label = 3;
        v6 = this.domainHelper.getStaticDomainForTenant(ingressDomain, (Continuation)$continuation);
        if (v6 == var17_6) {
            return var17_6;
        }
        ** GOTO lbl68
        {
            case 3: {
                ingressDomain = (String)$continuation.L$2;
                dataSourceId = (String)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl68:
                // 2 sources

                cdnDBasedDomain = (String)v6;
                currentBaseUrl = "https://" + ingressDomain + "/";
                cdnBaseDomainUrl = "https://" + cdnDBasedDomain + "/";
                sourceCodeUrlWithPixelID = cdnBaseDomainUrl + "sdk/" + dataSourceId + "/events.js";
                cbqCommands = "\n        cbq('setHost', '" + currentBaseUrl + "');\n        cbq('init', '" + dataSourceId + "');\n        cbq('track', 'PageView');\n        ";
                setIntegrationMethod = "\n        cbq('set', 'integrationMethod', 'bundledScript');\n        ";
                headerCode = StringsKt.trimIndent((String)("\n          <!-- Signals Gateway Pixel Code -->\n          <script>\n          !function(a,h,e,v,n,t,s)\n            {if(a.cbq)return;n=a.cbq=function(){n.callMethod?\n            n.callMethod.apply(n,arguments):n.queue.push(arguments)};\n            if(!a._cbq)a._cbq=n;n.push=n;n.loaded=!0;n.version='2.0';\n            n.queue=[];t=h.createElement(e);t.async=!0;\n            t.src=v;s=h.getElementsByTagName(e)[0];\n            s.parentNode.insertBefore(t,s)}(window, document,'script',\n            '" + sourceCodeUrlWithPixelID + "');\n            " + cbqCommands + "\n          </script>\n          <!-- End Signals Gateway Pixel Code -->\n        "));
                headerCodeWithFBQ = StringsKt.trimIndent((String)("\n          <!-- Signals Gateway Pixel Code -->\n          <script>\n          !function(a,h,e,v,n,t,s,f,g,i,j,k,l,m,o) {\n            if (a.cbq) return; n=a.cbq=function() {\n              n.callMethod ?\n                n.callMethod.apply(n,arguments) : n.queue.push(arguments)\n            };\n            if(!a._cbq) a._cbq=n; n.push=n; n.loaded=!0; n.version='2.0';\n            n.queue=[]; t=h.createElement(e); t.async=!0;\n            t.src=v; s=h.getElementsByTagName(e)[0];\n            s.parentNode.insertBefore(t,s);\n            g=a.fbq;\n            m=window.setInterval(()=>{if(g&&!f) { o = g.queue; g.queue = o.filter(cmd => !cmd[0].startsWith('track'));\n                o.forEach((cmd, index) => {[command, ...arg] = cmd;\n                  if (command.startsWith('track')) {i=command.startsWith('trackSingle')?2:1;\n                    j=arg[i]||{}; k=arg[i+1]||(command+Date.now()+Math.random().toString(36));\n                    cmd=[command,arg]; cmd.length===2&&cmd.push(j); cmd.length===3&&cmd.push({k});\n                    a.cbq.apply(a.cbq, [...cmd]); a.fbq.apply(a.fbq, [...cmd]);}});\n                f=a.fbq=function(){if(!g.callMethod&&f.callMethod) g.callMethod=f.callMethod;\n                  i=arguments[0].startsWith('trackSingle')?3:2;\n                  if(arguments[0].startsWith('track')){\n                    j=arguments[i]||{}; k=arguments[i+1]||(arguments[1]+Date.now()+Math.random().toString(36));\n                    l=[...arguments]; l.length===2&&l.push(j); l.length===3&&l.push({k});\n                    g.apply(g,l); a.cbq.apply(a.cbq,[...l,{isFromFBQ:true}])}}; Object.assign(f,g); a._fbq=f.push=f}\n            },1000);\n            window.setTimeout(()=>{window.clearInterval(m)},60000)\n            }(window,document,'script','" + sourceCodeUrlWithPixelID + "');\n            " + cbqCommands + "\n            " + setIntegrationMethod + "\n          </script>\n          <!-- End Signals Gateway Pixel Code -->\n        "));
                $continuation.L$0 = headerCode;
                $continuation.L$1 = headerCodeWithFBQ;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v7 = this.ahpConfigFeatures.isAHPUseSnippetWithFBQ((Continuation)$continuation);
                if (v7 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl89
            }
            case 4: {
                headerCodeWithFBQ = (String)$continuation.L$1;
                headerCode = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl89:
                // 2 sources

                return (isAHPUseSnippetWithFBQEnabled = ((Boolean)v7).booleanValue()) != false ? headerCodeWithFBQ : headerCode;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object toDTO(@NotNull String var1_1, @NotNull DataSourceConfig var2_2, @Nullable List<PipelineConfig> var3_3, @NotNull Continuation<? super DataSourceDTO> $completion) {
        if (!($completion instanceof toDTO.1)) ** GOTO lbl-1000
        var24_5 = $completion;
        if ((var24_5.label & -2147483648) != 0) {
            var24_5.label -= -2147483648;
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
                final /* synthetic */ DataSourceManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.toDTO(null, null, null, (Continuation<? super DataSourceDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var25_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = loadedPipelines;
                if (v0 != null) ** GOTO lbl27
                $continuation.L$0 = this;
                $continuation.L$1 = config;
                $continuation.label = 1;
                v1 = this.pipelineDbDao.getAllForTenant((String)tenantId, (Continuation)$continuation);
                if (v1 == var25_7) {
                    return var25_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                config = (DataSourceConfig)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl26:
                // 2 sources

                v0 = (List)v1;
lbl27:
                // 2 sources

                allPipelines = v0;
                $this$filter$iv = (Iterable)allPipelines;
                $i$f$filter = false;
                var9_12 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (PipelineConfig)element$iv$iv;
                    $i$a$-filter-DataSourceManager$toDTO$associatedPipelines$1 = false;
                    $this$any$iv = it.getSourceConfig();
                    $i$f$any = false;
                    if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl41
                    v2 = false;
                    ** GOTO lbl49
lbl41:
                    // 2 sources

                    for (T element$iv : $this$any$iv) {
                        source = (SourceConfig)element$iv;
                        $i$a$-any-DataSourceManager$toDTO$associatedPipelines$1$1 = false;
                        if (!Intrinsics.areEqual((Object)source.getId(), (Object)config.getId())) continue;
                        v2 = true;
                        ** GOTO lbl49
                    }
                    v2 = false;
lbl49:
                    // 3 sources

                    if (!v2) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$map$iv = (List)destination$iv$iv;
                $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var12_15 = $this$mapTo$iv$iv.iterator();
lbl59:
                // 2 sources

                while (var12_15.hasNext()) {
                    item$iv$iv = var12_15.next();
                    it = (PipelineConfig)item$iv$iv;
                    var22_25 = destination$iv$iv;
                    $i$a$-map-DataSourceManager$toDTO$associatedPipelines$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = config;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var12_15;
                    $continuation.L$4 = pipelineConfig;
                    $continuation.L$5 = var22_25;
                    $continuation.label = 2;
                    v3 = this.ahpConfigFeatures.isCapigDeprecated((Continuation)$continuation);
                    if (v3 == var25_7) {
                        return var25_7;
                    }
                    ** GOTO lbl88
                }
                break;
            }
            case 2: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-DataSourceManager$toDTO$associatedPipelines$2 = false;
                var22_25 = (Collection)$continuation.L$5;
                pipelineConfig = (PipelineConfig)$continuation.L$4;
                var12_15 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                config = (DataSourceConfig)$continuation.L$1;
                this = (DataSourceManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl88:
                // 2 sources

                if (((Boolean)v3).booleanValue()) {
                    v4 = PipelineType.GATEWAY_PIPELINE;
                } else if (pipelineConfig.getType() != null) {
                    v5 = pipelineConfig.getType();
                    Intrinsics.checkNotNull((Object)v5);
                    v4 = PipelineType.valueOf((String)v5);
                } else {
                    v4 = Intrinsics.areEqual((Object)config.getType(), (Object)DataSourceType.META_PIXEL.toString()) != false ? PipelineType.META_CAPI_PIPELINE : PipelineType.GATEWAY_PIPELINE;
                }
                type = v4;
                v6 = pipelineConfig.getId();
                v7 = pipelineConfig.getName();
                if (v7 == null) {
                    v7 = "Pipeline (" + pipelineConfig.getId() + ")";
                }
                var22_25.add(new PipelineBasicInfoDTO(v6, (String)v7, type));
                ** GOTO lbl59
            }
        }
        associatedPipelines = (List)destination$iv$iv;
        updatedType = DataSourceType.valueOf((String)config.getType());
        if (updatedType != DataSourceType.META_PIXEL) ** GOTO lbl128
        $continuation.L$0 = config;
        $continuation.L$1 = associatedPipelines;
        $continuation.L$2 = updatedType;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.label = 3;
        v8 = this.ahpConfigFeatures.isCapigDeprecated((Continuation)$continuation);
        if (v8 == var25_7) {
            return var25_7;
        }
        ** GOTO lbl126
        {
            case 3: {
                updatedType = (DataSourceType)$continuation.L$2;
                associatedPipelines = (List)$continuation.L$1;
                config = (DataSourceConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl126:
                // 2 sources

                if (((Boolean)v8).booleanValue()) {
                    updatedType = DataSourceType.ADVERTISER_HOSTED_PIXEL;
                }
lbl128:
                // 4 sources

                v9 = (String)config.getCustomConfigs().get("rateLimitQps");
                rateLimitQps = v9 != null ? StringsKt.toIntOrNull((String)v9) : null;
                return new DataSourceDTO(config.getId(), config.getName(), updatedType, config.getEnabled(), associatedPipelines, rateLimitQps);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object toDTO$default(DataSourceManager dataSourceManager, String string, DataSourceConfig dataSourceConfig, List list, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            list = null;
        }
        return dataSourceManager.toDTO(string, dataSourceConfig, list, (Continuation<? super DataSourceDTO>)continuation);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final GatewayFirstPartyPixelConfigDTO convertToGatewayPixelConfigDTO(@NotNull AhPixelConfigVO config) {
        List list;
        List list2;
        Iterable iterable;
        Iterable destination$iv$iv;
        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
        List list3 = config.getEstRuleGroups();
        if (list3 != null) {
            void $this$mapTo$iv$iv;
            Iterable $this$map$iv = list3;
            boolean $i$f$map = false;
            Iterable iterable2 = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void e;
                EventRuleGroupVO eventRuleGroupVO = (EventRuleGroupVO)item$iv$iv;
                iterable = destination$iv$iv;
                boolean bl = false;
                iterable.add(this.convertToESTRuleGroupsDTO((EventRuleGroupVO)e));
            }
            list2 = (List)destination$iv$iv;
        } else {
            list2 = null;
        }
        List estRuleDTO = list2;
        List list4 = config.getIwlParameters();
        if (list4 != null) {
            void $this$mapTo$iv$iv;
            Iterable $this$map$iv = list4;
            boolean $i$f$map = false;
            destination$iv$iv = $this$map$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void e;
                IwlParametersVO bl = (IwlParametersVO)item$iv$iv;
                iterable = destination$iv$iv2;
                boolean bl2 = false;
                iterable.add(this.convertToIWLParametersDTO((IwlParametersVO)e));
            }
            list = (List)destination$iv$iv2;
        } else {
            list = null;
        }
        List iwlParametersDTO = list;
        return new GatewayFirstPartyPixelConfigDTO(config.getId(), config.getName(), config.getCreationTime(), config.getEnabledStatus(), config.getPlugins(), config.getAamFields(), estRuleDTO, iwlParametersDTO, config.getCreationSourcePlatform(), config.getCreationSourceId(), config.getCustomIntegrityScript(), null, 2048, null);
    }

    private final EventRuleGroupDTO convertToESTRuleGroupsDTO(EventRuleGroupVO rule) {
        return new EventRuleGroupDTO(rule.getPixelId(), rule.getRuleId(), rule.getDerivedEventName(), rule.getRuleCreationSourceType(), rule.getRuleStatusType(), rule.getRulePurpose(), rule.getTransforms(), rule.getCondition(), rule.getCreationSourcePlatform(), rule.getCreationSourceId());
    }

    private final IWLParametersDTO convertToIWLParametersDTO(IwlParametersVO parameters) {
        return new IWLParametersDTO(parameters.getPixelId(), parameters.getRuleId(), parameters.getIwlParameterId(), parameters.getExtractorType(), parameters.getExtractorConfig(), parameters.getEventType(), parameters.getDomainURI(), parameters.getCreationSourcePlatform(), parameters.getCreationSourceId());
    }
}

