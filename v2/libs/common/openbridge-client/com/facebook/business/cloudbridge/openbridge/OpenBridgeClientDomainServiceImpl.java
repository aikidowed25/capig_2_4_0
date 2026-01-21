/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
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
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.openbridge;

import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.CreateOBModel;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainServiceImpl;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainServiceImplKt;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeConfig;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeUtil;
import com.facebook.business.cloudbridge.openbridge.UpdateOBModel;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0017J(\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u0010\u001eJ.\u0010\u001f\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u0010\"J\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010&\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@\u00a2\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020,H\u0096@\u00a2\u0006\u0002\u0010-J:\u0010.\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010/\u001a\u0004\u0018\u00010\u001c2\u0006\u00100\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u00010\u001c2\u0006\u00102\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u00103J:\u00104\u001a\u00020 2\u0006\u0010&\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u00010\u001c2\b\u0010/\u001a\u0004\u0018\u00010\u001cH\u0082@\u00a2\u0006\u0002\u00106JD\u00107\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010/\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u00100\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u00010\u001c2\u0006\u00102\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u00108JL\u00109\u001a\u00020 2\u0006\u0010:\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u00010\u001c2\u0006\u00102\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010/\u001a\u0004\u0018\u00010\u001cH\u0082@\u00a2\u0006\u0002\u0010;R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006<"}, d2={"Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainServiceImpl;", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;", "openBridgeClient", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "createOB", "", "createOBModel", "Lcom/facebook/business/cloudbridge/openbridge/CreateOBModel;", "(Lcom/facebook/business/cloudbridge/openbridge/CreateOBModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOBForBootstrap", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "owningInstanceId", "", "domainName", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOBForFirstPartyPipeline", "", "isSideLoading", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDestConfigFromFirstPartyPipeline", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;", "tenantId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getIsTenantHasMultiDataset", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOB", "updateOBModel", "Lcom/facebook/business/cloudbridge/openbridge/UpdateOBModel;", "(Lcom/facebook/business/cloudbridge/openbridge/UpdateOBModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOBForFirstPartyPipeline", "matchingInstanceId", "domain", "fallbackDomain", "isCreate", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOpenBridgeIfDomainChanged", "pixelId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOrCreateOB", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOrCreateOBFromDestination", "dataSourceId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.common.openbridge-client.jar-java17"})
@SourceDebugExtension(value={"SMAP\nOpenBridgeClientDomainServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenBridgeClientDomainServiceImpl.kt\ncom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,492:1\n1611#2,9:493\n1863#2:502\n1864#2:504\n1620#2:505\n1557#2:506\n1628#2,3:507\n1557#2:510\n1628#2,3:511\n1863#2,2:514\n1863#2:516\n774#2:517\n865#2,2:518\n1863#2,2:520\n1864#2:522\n774#2:523\n865#2,2:524\n1611#2,9:526\n1863#2:535\n1864#2:537\n1620#2:538\n774#2:539\n865#2,2:540\n774#2:542\n865#2,2:543\n1863#2,2:545\n1863#2,2:548\n774#2:550\n865#2,2:551\n1#3:503\n1#3:536\n1#3:547\n*S KotlinDebug\n*F\n+ 1 OpenBridgeClientDomainServiceImpl.kt\ncom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainServiceImpl\n*L\n110#1:493,9\n110#1:502\n110#1:504\n110#1:505\n126#1:506\n126#1:507,3\n135#1:510\n135#1:511,3\n140#1:514,2\n185#1:516\n189#1:517\n189#1:518,2\n192#1:520,2\n185#1:522\n249#1:523\n249#1:524,2\n250#1:526,9\n250#1:535\n250#1:537\n250#1:538\n294#1:539\n294#1:540,2\n312#1:542\n312#1:543,2\n315#1:545,2\n435#1:548,2\n486#1:550\n486#1:551,2\n110#1:503\n250#1:536\n*E\n"})
public final class OpenBridgeClientDomainServiceImpl
implements OpenBridgeClientDomainService {
    @NotNull
    private final OpenBridgeClient openBridgeClient;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final DataDestinationDbDao dataDestinationDbDao;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final ClusterMetadata clusterMetadata;

    @Inject
    public OpenBridgeClientDomainServiceImpl(@NotNull OpenBridgeClient openBridgeClient, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull DataSourceDbDao dataSourceDbDao, @NotNull PipelineDbDao pipelineDbDao, @NotNull DataDestinationDbDao dataDestinationDbDao, @NotNull InfraTelemetryPublisher telemetryLogger, @NotNull ConfigDao configDao, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)openBridgeClient, (String)"openBridgeClient");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.openBridgeClient = openBridgeClient;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.dataSourceDbDao = dataSourceDbDao;
        this.pipelineDbDao = pipelineDbDao;
        this.dataDestinationDbDao = dataDestinationDbDao;
        this.telemetryLogger = telemetryLogger;
        this.configDao = configDao;
        this.clusterMetadata = clusterMetadata;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object updateOB(@NotNull UpdateOBModel var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof updateOB.1)) ** GOTO lbl-1000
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
                final /* synthetic */ OpenBridgeClientDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateOB(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = updateOBModel;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                updateOBModel = (UpdateOBModel)$continuation.L$1;
                this = (OpenBridgeClientDomainServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (isSGWInstance = ((SolutionsHubConfig)v0).isSignalsGatewayInstance()) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = updateOBModel;
                    $continuation.label = 2;
                    v1 = this.updateOBForFirstPartyPipeline(updateOBModel.getTenant(), updateOBModel.getMatchingInstanceId(), updateOBModel.getDomain(), updateOBModel.getFallbackDomain(), false, (Continuation<? super Unit>)$continuation);
                    if (v1 == var6_5) {
                        return var6_5;
                    }
                }
                ** GOTO lbl37
            }
            case 2: {
                updateOBModel = (UpdateOBModel)$continuation.L$1;
                this = (OpenBridgeClientDomainServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v2 = this.updateOrCreateOB(updateOBModel.getTenant(), updateOBModel.getMatchingInstanceId(), updateOBModel.getOwningInstanceId(), updateOBModel.getDomain(), updateOBModel.getFallbackDomain(), false, (Continuation<? super Boolean>)$continuation);
                if (v2 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl47
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl47:
                // 2 sources

                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object createOB(@NotNull CreateOBModel var1_1, @NotNull Continuation<? super Boolean> $completion) {
        block17: {
            if (!($completion instanceof createOB.1)) ** GOTO lbl-1000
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
                    boolean Z$1;
                    /* synthetic */ Object result;
                    final /* synthetic */ OpenBridgeClientDomainServiceImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.createOB(null, (Continuation<? super Boolean>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.L$1 = createOBModel;
                    $continuation.label = 1;
                    v0 = this.ahpConfigFeatures.isBulkOpenbridgeOnboardingEnabled((Continuation)$continuation);
                    if (v0 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl24
                }
                case 1: {
                    createOBModel = (CreateOBModel)$continuation.L$1;
                    this = (OpenBridgeClientDomainServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl24:
                    // 2 sources

                    isMultiDatasetOnboardingEnable = (Boolean)v0;
                    $continuation.L$0 = this;
                    $continuation.L$1 = createOBModel;
                    $continuation.Z$0 = isMultiDatasetOnboardingEnable;
                    $continuation.label = 2;
                    v1 = this.getIsTenantHasMultiDataset(createOBModel.getTenant(), (Continuation<? super Boolean>)$continuation);
                    if (v1 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl39
                }
                case 2: {
                    isMultiDatasetOnboardingEnable = $continuation.Z$0;
                    createOBModel = (CreateOBModel)$continuation.L$1;
                    this = (OpenBridgeClientDomainServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl39:
                    // 2 sources

                    isTenantHasMultiDataset = (Boolean)v1;
                    $continuation.L$0 = this;
                    $continuation.L$1 = createOBModel;
                    $continuation.Z$0 = isMultiDatasetOnboardingEnable;
                    $continuation.Z$1 = isTenantHasMultiDataset;
                    $continuation.label = 3;
                    v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                    if (v2 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl56
                }
                case 3: {
                    isTenantHasMultiDataset = $continuation.Z$1;
                    isMultiDatasetOnboardingEnable = $continuation.Z$0;
                    createOBModel = (CreateOBModel)$continuation.L$1;
                    this = (OpenBridgeClientDomainServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl56:
                    // 2 sources

                    if (!(isSGWInstance = ((SolutionsHubConfig)v2).isSignalsGatewayInstance())) break;
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.label = 4;
                    v3 = this.createOBForFirstPartyPipeline(createOBModel.getTenant(), createOBModel.getOwningInstanceId(), createOBModel.getDomain(), createOBModel.isSideLoading(), (Continuation<? super Unit>)$continuation);
                    if (v3 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl67
                }
                case 4: {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl67:
                    // 2 sources

                    return Boxing.boxBoolean((boolean)true);
                }
            }
            if (!isMultiDatasetOnboardingEnable || !isTenantHasMultiDataset) break block17;
            $continuation.L$0 = null;
            $continuation.L$1 = null;
            $continuation.label = 5;
            v4 = this.createOBForBootstrap(createOBModel.getTenant(), createOBModel.getOwningInstanceId(), createOBModel.getDomain(), (Continuation<? super Boolean>)$continuation);
            if (v4 == var8_5) {
                return var8_5;
            }
            ** GOTO lbl79
            {
                case 5: {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl79:
                    // 2 sources

                    return v4;
                }
            }
        }
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.label = 6;
        v5 = this.updateOrCreateOB(createOBModel.getTenant(), null, createOBModel.getOwningInstanceId(), createOBModel.getDomain(), createOBModel.getFallbackDomain(), true, (Continuation<? super Boolean>)$continuation);
        if (v5 == var8_5) {
            return var8_5;
        }
        ** GOTO lbl91
        {
            case 6: {
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl91:
                // 2 sources

                return v5;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object createOBForFirstPartyPipeline(Tenant var1_1, String var2_2, String var3_3, boolean var4_4, Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 15[WHILELOOP]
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
     * Exception decompiling
     */
    private final Object updateOrCreateOBFromDestination(String var1_1, String var2_2, String var3_3, String var4_4, boolean var5_5, String var6_6, String var7_7, Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[CASE], 3[SWITCH]], but top level block is 1[TRYBLOCK]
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
    private final Object createOBForBootstrap(Tenant var1_1, String var2_2, String var3_3, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof createOBForBootstrap.1)) ** GOTO lbl-1000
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
                /* synthetic */ Object result;
                final /* synthetic */ OpenBridgeClientDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return OpenBridgeClientDomainServiceImpl.access$createOBForBootstrap(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var25_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                tenantId = tenant.getId();
                Intrinsics.checkNotNull((Object)tenantId);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = owningInstanceId;
                $continuation.L$3 = domainName;
                $continuation.L$4 = tenantId;
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                ** if (v0 != var25_7) goto lbl25
lbl24:
                // 1 sources

                return var25_7;
lbl25:
                // 1 sources

                ** GOTO lbl36
            }
            case 1: {
                tenantId = (String)$continuation.L$4;
                domainName = (String)$continuation.L$3;
                owningInstanceId = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (OpenBridgeClientDomainServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl36:
                // 2 sources

                $this$filter$iv = (Iterable)v0;
                $i$f$filter = false;
                var9_13 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (DataSourceConfig)element$iv$iv;
                    $i$a$-filter-OpenBridgeClientDomainServiceImpl$createOBForBootstrap$pixelIds$1 = false;
                    if (!(DataSourceType.valueOf((String)it.getType()) == DataSourceType.META_PIXEL)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$mapNotNull$iv = (List)destination$iv$iv;
                $i$f$mapNotNull = false;
                $this$filterTo$iv$iv = $this$mapNotNull$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$mapNotNullTo = false;
                $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                $i$f$forEach = false;
                var14_19 = $this$forEach$iv$iv$iv.iterator();
                while (var14_19.hasNext()) {
                    element$iv$iv = element$iv$iv$iv = var14_19.next();
                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                    it = (DataSourceConfig)element$iv$iv;
                    $i$a$-mapNotNull-OpenBridgeClientDomainServiceImpl$createOBForBootstrap$pixelIds$2 = false;
                    var20_26 = (MetaCAPIConfig)ConversionKt.readConfig((Map)it.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                    if ((var20_26 != null ? var20_26.getDestinationId() : null) == null) continue;
                    it$iv$iv = it$iv$iv;
                    $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                    destination$iv$iv.add(it$iv$iv);
                }
                pixelIds = (List)destination$iv$iv;
                endpoint = "https://" + domainName;
                Intrinsics.checkNotNull((Object)tenantId);
                v1 = owningInstanceId;
                Intrinsics.checkNotNull((Object)v1);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 2;
                v2 = OpenBridgeClient.DefaultImpls.bulkOnboardOrUpdateOpenBridge$default(this.openBridgeClient, tenantId, pixelIds, null, null, null, endpoint, v1, null, null, false, null, null, null, null, (Continuation)$continuation, 14336, null);
                ** if (v2 != var25_7) goto lbl82
lbl81:
                // 1 sources

                return var25_7;
lbl82:
                // 1 sources

                ** GOTO lbl90
            }
            case 2: {
                tenant = (Tenant)$continuation.L$1;
                this = (OpenBridgeClientDomainServiceImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl90:
                    // 2 sources

                    return Boxing.boxBoolean((boolean)true);
                }
                catch (Exception e) {
                    sessionId = String.valueOf(Clock.systemUTC().millis());
                    $continuation.L$0 = tenant;
                    $continuation.L$1 = e;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.label = 3;
                    v3 = this.telemetryLogger.log(new InfraEvent(sessionId, "createOBForBootstrap", String.valueOf(e), "TenantId: " + tenant.getId()), (Continuation)$continuation);
                    if (v3 == var25_7) {
                        return var25_7;
                    }
                    ** GOTO lbl108
                }
            }
            case 3: {
                e = (Exception)$continuation.L$1;
                tenant = (Tenant)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl108:
                // 2 sources

                OpenBridgeClientDomainServiceImplKt.access$getLogger$p().error((Throwable)e, (Function0)new Function0<Object>(tenant){
                    final /* synthetic */ Tenant $tenant;
                    {
                        this.$tenant = $tenant;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Error while bulk creating all OpenBridge configurations for tenant " + this.$tenant.getId() + ".";
                    }
                });
                return Boxing.boxBoolean((boolean)false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getIsTenantHasMultiDataset(Tenant var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof getIsTenantHasMultiDataset.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ OpenBridgeClientDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return OpenBridgeClientDomainServiceImpl.access$getIsTenantHasMultiDataset(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)var4_6, (String)"getId(...)");
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.getAllForTenant(var4_6, (Continuation)$continuation);
                if (v0 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                $this$filter$iv = (Iterable)v0;
                $i$f$filter = false;
                var6_8 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    dataSourceConfig = (DataSourceConfig)element$iv$iv;
                    $i$a$-filter-OpenBridgeClientDomainServiceImpl$getIsTenantHasMultiDataset$allMetaDataSources$1 = false;
                    if (!(DataSourceType.valueOf((String)dataSourceConfig.getType()) == DataSourceType.META_PIXEL)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                allMetaDataSources = (List)destination$iv$iv;
                return Boxing.boxBoolean((boolean)(allMetaDataSources.size() > 1));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object updateOrCreateOB(Tenant var1_1, String var2_2, String var3_3, String var4_4, String var5_5, boolean var6_6, Continuation<? super Boolean> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 20[WHILELOOP]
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
    private final Object updateOpenBridgeIfDomainChanged(String var1_1, String var2_2, String var3_3, String var4_4, String var5_5, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateOpenBridgeIfDomainChanged.1)) ** GOTO lbl-1000
        var16_7 = $completion;
        if ((var16_7.label & -2147483648) != 0) {
            var16_7.label -= -2147483648;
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
                final /* synthetic */ OpenBridgeClientDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return OpenBridgeClientDomainServiceImpl.access$updateOpenBridgeIfDomainChanged(this.this$0, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = domain;
                $continuation.L$4 = fallbackDomain;
                $continuation.L$5 = matchingInstanceId;
                $continuation.label = 1;
                v0 = OpenBridgeClient.DefaultImpls.getOpenBridgeForPixel$default(this.openBridgeClient, tenantId, pixelId, null, null, (Continuation)$continuation, 12, null);
                if (v0 == var17_9) {
                    return var17_9;
                }
                ** GOTO lbl32
            }
            case 1: {
                matchingInstanceId = (String)$continuation.L$5;
                fallbackDomain = (String)$continuation.L$4;
                domain = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (OpenBridgeClientDomainServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                v1 = (OpenBridgeConfig)v0;
                if (v1 == null) {
                    throw new NotFoundSGException("No openbridge found for tenant " + tenantId + " and pixel " + pixelId + ".", null, 2, null);
                }
                openbridge = v1;
                v2 = openbridge.getEndpoint();
                if (v2 != null) {
                    it = v2;
                    $i$a$-let-OpenBridgeClientDomainServiceImpl$updateOpenBridgeIfDomainChanged$formattedDomainInOB$1 = false;
                    v3 = OpenBridgeUtil.INSTANCE.formatDomain(it);
                } else {
                    v3 = null;
                }
                formattedDomainInOB = v3;
                v4 = openbridge.getFallbackDomain();
                if (v4 != null) {
                    it = v4;
                    $i$a$-let-OpenBridgeClientDomainServiceImpl$updateOpenBridgeIfDomainChanged$formattedFallbackDomainInOB$1 = false;
                    v5 = OpenBridgeUtil.INSTANCE.formatDomain(it);
                } else {
                    v5 = null;
                }
                formattedFallbackDomainInOB = v5;
                formattedDomain = OpenBridgeUtil.INSTANCE.formatDomain(domain);
                formattedFallbackDomain = OpenBridgeUtil.INSTANCE.formatDomain(fallbackDomain);
                $i$a$-let-OpenBridgeClientDomainServiceImpl$updateOpenBridgeIfDomainChanged$formattedFallbackDomainInOB$1 = formattedDomain;
                domainChanged = ($i$a$-let-OpenBridgeClientDomainServiceImpl$updateOpenBridgeIfDomainChanged$formattedFallbackDomainInOB$1 == null || $i$a$-let-OpenBridgeClientDomainServiceImpl$updateOpenBridgeIfDomainChanged$formattedFallbackDomainInOB$1.length() == 0) == false && Intrinsics.areEqual((Object)formattedDomain, (Object)formattedDomainInOB) == false;
                var14_21 = formattedFallbackDomain;
                v6 = fallbackDomainChanged = (var14_21 == null || var14_21.length() == 0) == false && Intrinsics.areEqual((Object)formattedFallbackDomain, (Object)formattedFallbackDomainInOB) == false;
                if (!domainChanged && !fallbackDomainChanged) break;
                v7 = matchingInstanceId;
                Intrinsics.checkNotNull((Object)v7);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 2;
                v8 = this.openBridgeClient.updateOpenBridgeForPixel(var1_1, var2_2, v7, null, var3_3, fallbackDomain, (Continuation<? super Boolean>)$continuation);
                if (v8 == var17_9) {
                    return var17_9;
                }
                ** GOTO lbl77
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl77:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object updateOBForFirstPartyPipeline(Tenant var1_1, String var2_2, String var3_3, String var4_4, boolean var5_5, Continuation<? super Unit> $completion) {
        block16: {
            if (!($completion instanceof updateOBForFirstPartyPipeline.1)) ** GOTO lbl-1000
            var17_7 = $completion;
            if ((var17_7.label & -2147483648) != 0) {
                var17_7.label -= -2147483648;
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
                    boolean Z$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ OpenBridgeClientDomainServiceImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return OpenBridgeClientDomainServiceImpl.access$updateOBForFirstPartyPipeline(this.this$0, null, null, null, null, false, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var18_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = tenant.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getId(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = matchingInstanceId;
                    $continuation.L$3 = domain;
                    $continuation.L$4 = fallbackDomain;
                    $continuation.Z$0 = isCreate;
                    $continuation.label = 1;
                    v1 = this.getDestConfigFromFirstPartyPipeline(v0, (Continuation<? super List<DataDestinationConfig>>)$continuation);
                    ** if (v1 != var18_9) goto lbl26
lbl25:
                    // 1 sources

                    return var18_9;
lbl26:
                    // 1 sources

                    ** GOTO lbl38
                }
                case 1: {
                    isCreate = $continuation.Z$0;
                    fallbackDomain = (String)$continuation.L$4;
                    domain = (String)$continuation.L$3;
                    matchingInstanceId = (String)$continuation.L$2;
                    tenant = (Tenant)$continuation.L$1;
                    this = (OpenBridgeClientDomainServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl38:
                    // 2 sources

                    dataDestinationConfigs = (List)v1;
                    $this$forEach$iv = dataDestinationConfigs;
                    $i$f$forEach = false;
                    var10_16 = $this$forEach$iv.iterator();
                    break block16;
                }
                case 2: {
                    $i$f$forEach = false;
                    $i$a$-forEach-OpenBridgeClientDomainServiceImpl$updateOBForFirstPartyPipeline$2 = false;
                    isCreate = $continuation.Z$0;
                    var10_16 = (Iterator<T>)$continuation.L$5;
                    fallbackDomain = (String)$continuation.L$4;
                    domain = (String)$continuation.L$3;
                    matchingInstanceId = (String)$continuation.L$2;
                    tenant = (Tenant)$continuation.L$1;
                    this = (OpenBridgeClientDomainServiceImpl)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
                        break block16;
                    }
                    catch (Exception e) {
                        sessionId = String.valueOf(Clock.systemUTC().millis());
                        $continuation.L$0 = tenant;
                        $continuation.L$1 = e;
                        $continuation.L$2 = null;
                        $continuation.L$3 = null;
                        $continuation.L$4 = null;
                        $continuation.L$5 = null;
                        $continuation.Z$0 = isCreate;
                        $continuation.label = 3;
                        v3 = this.telemetryLogger.log(new InfraEvent(sessionId, "updateOBForFirstPartyPipeline", String.valueOf(e), "TenantId: " + tenant.getId()), (Continuation)$continuation);
                        if (v3 == var18_9) {
                            return var18_9;
                        }
                        ** GOTO lbl78
                    }
                }
                case 3: {
                    isCreate = $continuation.Z$0;
                    e = (Exception)$continuation.L$1;
                    tenant = (Tenant)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl78:
                    // 2 sources

                    OpenBridgeClientDomainServiceImplKt.access$getLogger$p().error((Throwable)e, (Function0)new Function0<Object>(isCreate != false, tenant){
                        final /* synthetic */ boolean $isCreate;
                        final /* synthetic */ Tenant $tenant;
                        {
                            this.$isCreate = $isCreate;
                            this.$tenant = $tenant;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Error while " + (this.$isCreate ? "creating" : "updating") + " all OpenBridge configurations for tenant " + this.$tenant.getId() + " in updateOBForFirstPartyPipeline.";
                        }
                    });
                    return Unit.INSTANCE;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (true) {
            if (!var10_16.hasNext()) ** continue;
            element$iv = var10_16.next();
            it = (DataDestinationConfig)element$iv;
            $i$a$-forEach-OpenBridgeClientDomainServiceImpl$updateOBForFirstPartyPipeline$2 = false;
            var14_20 = (MetaCAPIConfig)ConversionKt.readConfig((Map)it.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
            destinationId = var14_20 != null ? var14_20.getDestinationId() : null;
            if (destinationId == null) ** continue;
            v4 = tenant.getId();
            Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getId(...)");
            $continuation.L$0 = this;
            $continuation.L$1 = tenant;
            $continuation.L$2 = matchingInstanceId;
            $continuation.L$3 = domain;
            $continuation.L$4 = fallbackDomain;
            $continuation.L$5 = var10_16;
            $continuation.Z$0 = isCreate;
            $continuation.label = 2;
            v2 = this.updateOpenBridgeIfDomainChanged(v4, destinationId, domain, fallbackDomain, matchingInstanceId, (Continuation<? super Unit>)$continuation);
            if (v2 == var18_9) break;
        }
        return var18_9;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getDestConfigFromFirstPartyPipeline(String var1_1, Continuation<? super List<DataDestinationConfig>> $completion) {
        if (!($completion instanceof getDestConfigFromFirstPartyPipeline.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ OpenBridgeClientDomainServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return OpenBridgeClientDomainServiceImpl.access$getDestConfigFromFirstPartyPipeline(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.pipelineDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                if (v0 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (OpenBridgeClientDomainServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                allPipelines = (List)v0;
                firstPartyDestinationIds = SequencesKt.toSet((Sequence)SequencesKt.map((Sequence)SequencesKt.filter((Sequence)SequencesKt.flatMapIterable((Sequence)SequencesKt.filter((Sequence)CollectionsKt.asSequence((Iterable)allPipelines), (Function1)getDestConfigFromFirstPartyPipeline.firstPartyDestinationIds.1.INSTANCE), (Function1)getDestConfigFromFirstPartyPipeline.firstPartyDestinationIds.2.INSTANCE), (Function1)getDestConfigFromFirstPartyPipeline.firstPartyDestinationIds.3.INSTANCE), (Function1)getDestConfigFromFirstPartyPipeline.firstPartyDestinationIds.4.INSTANCE));
                $continuation.L$0 = firstPartyDestinationIds;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.dataDestinationDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                if (v1 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl37
            }
            case 2: {
                firstPartyDestinationIds = (Set)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                $this$filter$iv = (Iterable)v1;
                $i$f$filter = false;
                var8_10 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (DataDestinationConfig)element$iv$iv;
                    $i$a$-filter-OpenBridgeClientDomainServiceImpl$getDestConfigFromFirstPartyPipeline$dataDestinationConfigs$1 = false;
                    if (!firstPartyDestinationIds.contains(it.getId())) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                dataDestinationConfigs = (List)destination$iv$iv;
                return dataDestinationConfigs;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$createOBForFirstPartyPipeline(OpenBridgeClientDomainServiceImpl $this, Tenant tenant, String owningInstanceId, String domainName, boolean isSideLoading, Continuation $completion) {
        return $this.createOBForFirstPartyPipeline(tenant, owningInstanceId, domainName, isSideLoading, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$updateOrCreateOBFromDestination(OpenBridgeClientDomainServiceImpl $this, String dataSourceId, String tenantId, String domain, String fallbackDomain, boolean isCreate, String owningInstanceId, String matchingInstanceId, Continuation $completion) {
        return $this.updateOrCreateOBFromDestination(dataSourceId, tenantId, domain, fallbackDomain, isCreate, owningInstanceId, matchingInstanceId, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$createOBForBootstrap(OpenBridgeClientDomainServiceImpl $this, Tenant tenant, String owningInstanceId, String domainName, Continuation $completion) {
        return $this.createOBForBootstrap(tenant, owningInstanceId, domainName, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$getIsTenantHasMultiDataset(OpenBridgeClientDomainServiceImpl $this, Tenant tenant, Continuation $completion) {
        return $this.getIsTenantHasMultiDataset(tenant, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$updateOrCreateOB(OpenBridgeClientDomainServiceImpl $this, Tenant tenant, String matchingInstanceId, String owningInstanceId, String domain, String fallbackDomain, boolean isCreate, Continuation $completion) {
        return $this.updateOrCreateOB(tenant, matchingInstanceId, owningInstanceId, domain, fallbackDomain, isCreate, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$updateOpenBridgeIfDomainChanged(OpenBridgeClientDomainServiceImpl $this, String tenantId, String pixelId, String domain, String fallbackDomain, String matchingInstanceId, Continuation $completion) {
        return $this.updateOpenBridgeIfDomainChanged(tenantId, pixelId, domain, fallbackDomain, matchingInstanceId, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$updateOBForFirstPartyPipeline(OpenBridgeClientDomainServiceImpl $this, Tenant tenant, String matchingInstanceId, String domain, String fallbackDomain, boolean isCreate, Continuation $completion) {
        return $this.updateOBForFirstPartyPipeline(tenant, matchingInstanceId, domain, fallbackDomain, isCreate, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getDestConfigFromFirstPartyPipeline(OpenBridgeClientDomainServiceImpl $this, String tenantId, Continuation $completion) {
        return $this.getDestConfigFromFirstPartyPipeline(tenantId, (Continuation<? super List<DataDestinationConfig>>)$completion);
    }
}

