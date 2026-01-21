/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient$DefaultImpls
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineDestinationEventFilterConfigs
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PluginProcessorInfo
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  com.facebook.business.cloudbridge.telemetry.FunnelEvent
 *  com.facebook.business.cloudbridge.telemetry.FunnelEventError
 *  com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.google.gson.Gson
 *  com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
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
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.DataFilterDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineBasicInfoDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineDestinationFilterDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.utils.PipelineFilterUtilKt;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineDestinationEventFilterConfigs;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PluginProcessorInfo;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import com.facebook.business.cloudbridge.telemetry.FunnelEvent;
import com.facebook.business.cloudbridge.telemetry.FunnelEventError;
import com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.google.gson.Gson;
import com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Predicate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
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
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00b6\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BW\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0002\u0010\u0016J.\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010 J.\u0010!\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010 J`\u0010$\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0'2\u0006\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u001c2\b\b\u0002\u0010,\u001a\u00020%2\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010'H\u0086@\u00a2\u0006\u0002\u0010.J0\u0010/\u001a\u0002002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\u001c2\b\b\u0002\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u00105JT\u00106\u001a\u00020\u001c2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c2\b\u0010(\u001a\u0004\u0018\u00010\u001c2\b\u0010:\u001a\u0004\u0018\u00010\u001c2\b\u0010;\u001a\u0004\u0018\u00010%2\u0006\u00104\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010<J~\u0010=\u001a\u0002002\u0006\u00107\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u00010\u001c2\u0006\u0010?\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c2\b\u0010(\u001a\u0004\u0018\u00010\u001c2\b\u0010:\u001a\u0004\u0018\u00010\u001c2\b\u0010;\u001a\u0004\u0018\u00010%2\u0006\u00104\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010CJd\u0010D\u001a\u0002002\u0006\u00107\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u00010\u001c2\u0006\u0010?\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u001c2\b\u0010(\u001a\u0004\u0018\u00010\u001c2\u0006\u0010)\u001a\u00020\u001c2\b\u0010;\u001a\u0004\u0018\u00010%2\u0006\u00104\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010EJ~\u0010F\u001a\u00020\u001a2\u0006\u00107\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u00010\u001c2\u0006\u00109\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c2\b\u0010(\u001a\u0004\u0018\u00010\u001c2\b\u0010:\u001a\u0004\u0018\u00010\u001c2\b\u0010;\u001a\u0004\u0018\u00010%2\u0006\u00104\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010CJ&\u0010G\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\u001c2\u0006\u00104\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010IJ.\u0010J\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010K\u001a\u000203H\u0086@\u00a2\u0006\u0002\u0010LJ \u0010M\u001a\u0004\u0018\u00010N2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010O\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010PJ \u0010Q\u001a\u0004\u0018\u00010N2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010R\u001a\u00020SH\u0086@\u00a2\u0006\u0002\u0010TJ^\u0010U\u001a\u0002002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\u001c2\u0010\b\u0002\u0010V\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010'2\u0010\b\u0002\u0010X\u001a\n\u0012\u0004\u0012\u00020Y\u0018\u00010'2\u0010\b\u0002\u0010Z\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010'2\b\b\u0002\u0010[\u001a\u00020%H\u0086@\u00a2\u0006\u0002\u0010\\J\u001e\u0010]\u001a\u00020S2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010PJ\u001c\u0010^\u001a\b\u0012\u0004\u0012\u00020S0'2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010_J$\u0010`\u001a\b\u0012\u0004\u0012\u00020\u001c0'2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010O\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010PJ\u0016\u0010a\u001a\u0002032\u0006\u0010b\u001a\u00020SH\u0082@\u00a2\u0006\u0002\u0010cJ\u001c\u0010d\u001a\b\u0012\u0004\u0012\u0002000'2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010_JD\u0010e\u001a\b\u0012\u0004\u0012\u00020S0f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010g\u001a\u00020h2\b\u0010i\u001a\u0004\u0018\u00010\u001c2\b\u0010j\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u001cH\u0086@\u00a2\u0006\u0002\u0010kJ2\u0010l\u001a\u0002002\u0006\u0010b\u001a\u00020S2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020W0'2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020Y0'H\u0082@\u00a2\u0006\u0002\u0010mJF\u0010n\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\u001c2\u0006\u0010o\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\u001c2\u0006\u0010p\u001a\u00020YH\u0082@\u00a2\u0006\u0002\u0010qJ8\u0010r\u001a\u00020\u001a2\u0006\u00107\u001a\u0002082\u0006\u0010?\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c2\b\u0010(\u001a\u0004\u0018\u00010\u001cH\u0082@\u00a2\u0006\u0002\u0010sJ.\u0010t\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\u001c2\u0006\u0010u\u001a\u00020%H\u0086@\u00a2\u0006\u0002\u0010vJ,\u0010w\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\u001c2\f\u0010x\u001a\b\u0012\u0004\u0012\u00020y0'H\u0086@\u00a2\u0006\u0002\u0010zR\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006{"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "dataSourceManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;", "dataDestinationManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;", "idGenerator", "Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;", "openBridgeClient", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "ahPixelService", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;", "(Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;)V", "logger", "Lmu/KLogger;", "addDataDestination", "", "tenantId", "", "pipelineId", "destinationId", "destinationType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addDataSource", "sourceId", "sourceType", "bulkCreateOpenbridgeForDataPipelines", "", "pixelIdList", "", "businessId", "apiVersion", "accessToken", "endpoint", "isSgw", "destinationIds", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDataPipeline", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;", "name", "type", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineType;", "sessionId", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDataPipelineWithMetaDestination", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "pixelId", "externalId", "createOB", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createMetaCAPIDataPipeline", "dataPipelineName", "metaPixelIdParam", "dataSourceName", "dataSourceType", "dataDestinationName", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createMetaCAPIDataPipelineWithSGWPixel", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOrUpdateMetaCapiDataPipeline", "deletePipeline", "id", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disconnectOrDeleteDataDestination", "pipelineType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCAPIConfigFromDataSource", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;", "dataSourceId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCAPIConfigFromPipelineConfig", "pipelineConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPipeline", "dataSources", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "dataDestinations", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "tenantPipelineConfigs", "includeHttpDestConfig", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPipelineConfig", "getPipelineConfigs", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPipelineIdsFromDataSource", "getPipelineType", "config", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPipelines", "getPipelinesByPage", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "limit", "", "lastEvaluatedKey", "filter", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapConfigToDTO", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCapiDestination", "metaDatasetId", "destination", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCapiDestinationIfExist", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePipeline", "active", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePipelineProcessor", "processors", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PluginProcessorInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPipelineManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineManager.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1021:1\n1557#2:1022\n1628#2,3:1023\n1557#2:1026\n1628#2,2:1027\n295#2,2:1029\n1630#2:1031\n1557#2:1032\n1628#2,3:1033\n230#2,2:1036\n1611#2,9:1038\n1863#2:1047\n230#2,2:1048\n1864#2:1051\n1620#2:1052\n1611#2,9:1053\n1863#2:1062\n230#2,2:1063\n1864#2:1066\n1620#2:1067\n1863#2,2:1068\n1755#2,3:1070\n774#2:1073\n865#2,2:1074\n295#2,2:1076\n1611#2,9:1079\n1863#2:1088\n1864#2:1090\n1620#2:1091\n1#3:1050\n1#3:1065\n1#3:1078\n1#3:1089\n*S KotlinDebug\n*F\n+ 1 PipelineManager.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager\n*L\n234#1:1022\n234#1:1023,3\n288#1:1026\n288#1:1027,2\n294#1:1029,2\n288#1:1031\n613#1:1032\n613#1:1033,3\n641#1:1036,2\n644#1:1038,9\n644#1:1047\n646#1:1048,2\n644#1:1051\n644#1:1052\n659#1:1053,9\n659#1:1062\n661#1:1063,2\n659#1:1066\n659#1:1067\n747#1:1068,2\n877#1:1070,3\n916#1:1073\n916#1:1074,2\n965#1:1076,2\n988#1:1079,9\n988#1:1088\n988#1:1090\n988#1:1091\n644#1:1050\n659#1:1065\n988#1:1089\n*E\n"})
public final class PipelineManager {
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final DataSourceManager dataSourceManager;
    @NotNull
    private final DataDestinationManager dataDestinationManager;
    @NotNull
    private final PipelineServiceIdGenerator idGenerator;
    @NotNull
    private final OpenBridgeClient openBridgeClient;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final AhPixelService ahPixelService;
    @NotNull
    private final KLogger logger;

    @Inject
    public PipelineManager(@NotNull PipelineDbDao pipelineDbDao, @NotNull DataSourceManager dataSourceManager, @NotNull DataDestinationManager dataDestinationManager, @NotNull PipelineServiceIdGenerator idGenerator, @NotNull OpenBridgeClient openBridgeClient, @NotNull InfraTelemetryPublisher telemetryLogger, @NotNull ClusterMetadata clusterMetadata, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull AhPixelService ahPixelService) {
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceManager, (String)"dataSourceManager");
        Intrinsics.checkNotNullParameter((Object)dataDestinationManager, (String)"dataDestinationManager");
        Intrinsics.checkNotNullParameter((Object)idGenerator, (String)"idGenerator");
        Intrinsics.checkNotNullParameter((Object)openBridgeClient, (String)"openBridgeClient");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)ahPixelService, (String)"ahPixelService");
        this.pipelineDbDao = pipelineDbDao;
        this.dataSourceManager = dataSourceManager;
        this.dataDestinationManager = dataDestinationManager;
        this.idGenerator = idGenerator;
        this.openBridgeClient = openBridgeClient;
        this.telemetryLogger = telemetryLogger;
        this.clusterMetadata = clusterMetadata;
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.ahPixelService = ahPixelService;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createDataPipeline(@NotNull String var1_1, @NotNull String var2_2, @NotNull PipelineType var3_3, @NotNull String var4_4, @NotNull Continuation<? super PipelineDTO> $completion) {
        if (!($completion instanceof createDataPipeline.1)) ** GOTO lbl-1000
        var15_6 = $completion;
        if ((var15_6.label & -2147483648) != 0) {
            var15_6.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ PipelineManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createDataPipeline(null, null, null, null, (Continuation<? super PipelineDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = name;
                $continuation.L$3 = type;
                $continuation.L$4 = sessionId;
                $continuation.label = 1;
                v0 = this.getPipelineConfigs(tenantId, (Continuation<? super List<PipelineConfig>>)$continuation);
                if (v0 == var16_8) {
                    return var16_8;
                }
                ** GOTO lbl30
            }
            case 1: {
                sessionId = (String)$continuation.L$4;
                type = (PipelineType)$continuation.L$3;
                name = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                pipelineConfigs = (List)v0;
                blockedDomains = PipelineFilterUtilKt.getBlockedDomainsForAllPipelines(pipelineConfigs);
                eventFilterProcessorConfigId = this.idGenerator.generateIdForProcessorConfig();
                eventFilterProcessorConfig = new ProcessorConfig(eventFilterProcessorConfigId, "P-PipelineServiceEventFilterProcessor", null, 4, null);
                ConversionKt.writeConfig((Map)eventFilterProcessorConfig.getCustomConfigs(), (String)EventFilterProcessorConfig.Companion.getKey(), (Object)new EventFilterProcessorConfig(null, blockedDomains, 1, null));
                pipelineId = this.idGenerator.generateIdForPipeline();
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = name;
                $continuation.L$3 = type;
                $continuation.L$4 = sessionId;
                $continuation.L$5 = eventFilterProcessorConfig;
                $continuation.L$6 = pipelineId;
                $continuation.label = 2;
                v1 = this.ahpConfigFeatures.isCapigDeprecated((Continuation)$continuation);
                if (v1 == var16_8) {
                    return var16_8;
                }
                ** GOTO lbl58
            }
            case 2: {
                pipelineId = (String)$continuation.L$6;
                eventFilterProcessorConfig = (ProcessorConfig)$continuation.L$5;
                sessionId = (String)$continuation.L$4;
                type = (PipelineType)$continuation.L$3;
                name = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl58:
                // 2 sources

                updatedType = (Boolean)v1 != false ? PipelineType.GATEWAY_PIPELINE : type;
                pipelineConfig = new PipelineConfig(pipelineId, null, name, updatedType.toString(), CollectionsKt.listOf((Object)eventFilterProcessorConfig), null, null, null, null, 482, null);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = name;
                $continuation.L$3 = type;
                $continuation.L$4 = sessionId;
                $continuation.L$5 = pipelineId;
                $continuation.L$6 = updatedType;
                $continuation.L$7 = pipelineConfig;
                $continuation.label = 3;
                v2 = this.pipelineDbDao.insert(tenantId, pipelineConfig, (Continuation)$continuation);
                if (v2 == var16_8) {
                    return var16_8;
                }
                ** GOTO lbl84
            }
            case 3: {
                pipelineConfig = (PipelineConfig)$continuation.L$7;
                updatedType = (PipelineType)$continuation.L$6;
                pipelineId = (String)$continuation.L$5;
                sessionId = (String)$continuation.L$4;
                type = (PipelineType)$continuation.L$3;
                name = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl84:
                // 2 sources

                var13_16 = new FunnelEventPipelineData(null, null, null, null, pipelineId, type.toString(), null, null, 207, null);
                $continuation.L$0 = name;
                $continuation.L$1 = pipelineId;
                $continuation.L$2 = updatedType;
                $continuation.L$3 = pipelineConfig;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.label = 4;
                v3 = this.telemetryLogger.logFunnelEvent(new FunnelEvent("pipeline_create", sessionId, var1_1, null, var13_16, null, 40, null), (Continuation)$continuation);
                if (v3 == var16_8) {
                    return var16_8;
                }
                ** GOTO lbl105
            }
            case 4: {
                pipelineConfig = (PipelineConfig)$continuation.L$3;
                updatedType = (PipelineType)$continuation.L$2;
                pipelineId = (String)$continuation.L$1;
                name = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl105:
                // 2 sources

                return new PipelineDTO(pipelineId, name, Intrinsics.areEqual((Object)pipelineConfig.getStatus(), (Object)PipelineStatus.ACTIVE.toString()), updatedType, null, null, null, null, 240, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object createDataPipeline$default(PipelineManager pipelineManager, String string, String string2, PipelineType pipelineType, String string3, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            pipelineType = PipelineType.GATEWAY_PIPELINE;
        }
        return pipelineManager.createDataPipeline(string, string2, pipelineType, string3, (Continuation<? super PipelineDTO>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createDataPipelineWithMetaDestination(@NotNull Tenant var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @Nullable String var5_5, @Nullable String var6_6, @Nullable Boolean var7_7, @NotNull String var8_8, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof createDataPipelineWithMetaDestination.1)) ** GOTO lbl-1000
        var14_10 = $completion;
        if ((var14_10.label & -2147483648) != 0) {
            var14_10.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ PipelineManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createDataPipelineWithMetaDestination(null, null, null, null, null, null, null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getId(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = accessToken;
                $continuation.L$4 = apiVersion;
                $continuation.L$5 = businessId;
                $continuation.L$6 = externalId;
                $continuation.L$7 = createOB;
                $continuation.label = 1;
                v1 = PipelineManager.createDataPipeline$default(this, v0, "Signals Gateway(" + pixelId + ")", null, (String)sessionId, (Continuation)$continuation, 4, null);
                if (v1 == var15_12) {
                    return var15_12;
                }
                ** GOTO lbl38
            }
            case 1: {
                createOB = (Boolean)$continuation.L$7;
                externalId = (String)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                accessToken = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl38:
                // 2 sources

                pipeline = (PipelineDTO)v1;
                destinationId = this.idGenerator.generateIdForDataDestination();
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = pipeline;
                $continuation.L$3 = destinationId;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.label = 2;
                v2 = this.dataDestinationManager.createMetaCAPIDataDestination(destinationId, tenant, pixelId, "Meta Dataset (" + pixelId + ")", DataDestinationType.META_CONVERSIONS_API.toString(), var3_3, apiVersion, businessId, externalId, createOB, true, (Continuation<? super DataDestinationDTO>)$continuation);
                if (v2 == var15_12) {
                    return var15_12;
                }
                ** GOTO lbl60
            }
            case 2: {
                destinationId = (String)$continuation.L$3;
                pipeline = (PipelineDTO)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl60:
                // 2 sources

                var12_15 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)var12_15, (String)"getId(...)");
                $continuation.L$0 = destinationId;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v3 = this.addDataDestination(var12_15, pipeline.getId(), destinationId, DataDestinationType.META_CONVERSIONS_API.toString(), (Continuation<? super Unit>)$continuation);
                if (v3 == var15_12) {
                    return var15_12;
                }
                ** GOTO lbl75
            }
            case 3: {
                destinationId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl75:
                // 2 sources

                return destinationId;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object bulkCreateOpenbridgeForDataPipelines(@NotNull String tenantId, @NotNull List<String> pixelIdList, @NotNull String businessId, @NotNull String apiVersion, @NotNull String accessToken, @NotNull String endpoint, boolean isSgw, @Nullable List<String> destinationIds, @NotNull Continuation<? super Boolean> $completion) {
        return OpenBridgeClient.DefaultImpls.bulkOnboardOrUpdateOpenBridge$default((OpenBridgeClient)this.openBridgeClient, (String)tenantId, pixelIdList, (String)businessId, (String)apiVersion, (String)accessToken, (String)endpoint, (String)this.clusterMetadata.getInstanceId(), (String)this.clusterMetadata.getAppVersion(), (String)this.clusterMetadata.getClusterType().getValue(), (boolean)isSgw, destinationIds, null, null, null, $completion, (int)14336, null);
    }

    public static /* synthetic */ Object bulkCreateOpenbridgeForDataPipelines$default(PipelineManager pipelineManager, String string, List list, String string2, String string3, String string4, String string5, boolean bl, List list2, Continuation continuation, int n, Object object) {
        if ((n & 0x40) != 0) {
            bl = false;
        }
        if ((n & 0x80) != 0) {
            list2 = null;
        }
        return pipelineManager.bulkCreateOpenbridgeForDataPipelines(string, list, string2, string3, string4, string5, bl, list2, (Continuation<? super Boolean>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createOrUpdateMetaCapiDataPipeline(@NotNull Tenant var1_1, @Nullable String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull String var5_5, @NotNull String var6_6, @NotNull String var7_7, @NotNull String var8_8, @NotNull String var9_9, @Nullable String var10_10, @Nullable String var11_11, @Nullable Boolean var12_12, @NotNull String var13_13, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof createOrUpdateMetaCapiDataPipeline.1)) ** GOTO lbl-1000
        var17_15 = $completion;
        if ((var17_15.label & -2147483648) != 0) {
            var17_15.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ PipelineManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createOrUpdateMetaCapiDataPipeline(null, null, null, null, null, null, null, null, null, null, null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var18_17 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = dataPipelineName;
                $continuation.L$3 = pixelId;
                $continuation.L$4 = dataSourceName;
                $continuation.L$5 = dataSourceType;
                $continuation.L$6 = dataDestinationName;
                $continuation.L$7 = destinationType;
                $continuation.L$8 = accessToken;
                $continuation.L$9 = apiVersion;
                $continuation.L$10 = businessId;
                $continuation.L$11 = externalId;
                $continuation.L$12 = createOB;
                $continuation.L$13 = sessionId;
                $continuation.label = 1;
                v0 = this.dataSourceManager.getTenantIdFromDataSourceId(pixelId, (Continuation<? super String>)$continuation);
                if (v0 == var18_17) {
                    return var18_17;
                }
                ** GOTO lbl48
            }
            case 1: {
                sessionId = (String)$continuation.L$13;
                createOB = (Boolean)$continuation.L$12;
                externalId = (String)$continuation.L$11;
                businessId = (String)$continuation.L$10;
                apiVersion = (String)$continuation.L$9;
                accessToken = (String)$continuation.L$8;
                destinationType = (String)$continuation.L$7;
                dataDestinationName = (String)$continuation.L$6;
                dataSourceType = (String)$continuation.L$5;
                dataSourceName = (String)$continuation.L$4;
                pixelId = (String)$continuation.L$3;
                dataPipelineName = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl48:
                // 2 sources

                if ((existTenantId = (String)v0) == null) break;
                if (!Intrinsics.areEqual((Object)existTenantId, (Object)tenant.getId())) {
                    throw new BadRequestSGException("This Meta dataset (" + pixelId + ") is already connected to a different account. Try adding a different dataset.", null, 2, null);
                }
                $continuation.L$0 = null;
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
                $continuation.label = 2;
                v1 = this.updateCapiDestinationIfExist(tenant, pixelId, accessToken, apiVersion, businessId, (Continuation<? super Unit>)$continuation);
                if (v1 == var18_17) {
                    return var18_17;
                }
                ** GOTO lbl73
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl73:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        $continuation.L$0 = null;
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
        $continuation.label = 3;
        v2 = this.createMetaCAPIDataPipeline(var1_1, var2_2, var3_3, dataSourceName, dataSourceType, dataDestinationName, destinationType, accessToken, apiVersion, businessId, externalId, createOB, sessionId, (Continuation<? super PipelineDTO>)$continuation);
        if (v2 == var18_17) {
            return var18_17;
        }
        ** GOTO lbl96
        {
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl96:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object updateCapiDestinationIfExist(Tenant var1_1, String var2_2, String var3_3, String var4_4, String var5_5, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateCapiDestinationIfExist.1)) ** GOTO lbl-1000
        var21_7 = $completion;
        if ((var21_7.label & -2147483648) != 0) {
            var21_7.label -= -2147483648;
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
                final /* synthetic */ PipelineManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineManager.access$updateCapiDestinationIfExist(this.this$0, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var22_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                tenantId = tenant.getId();
                Intrinsics.checkNotNull((Object)tenantId);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = metaPixelIdParam;
                $continuation.L$3 = accessToken;
                $continuation.L$4 = apiVersion;
                $continuation.L$5 = businessId;
                $continuation.L$6 = tenantId;
                $continuation.label = 1;
                v0 = this.dataSourceManager.getDataSource(tenantId, metaPixelIdParam, (Continuation<? super DataSourceDTO>)$continuation);
                if (v0 == var22_9) {
                    return var22_9;
                }
                ** GOTO lbl36
            }
            case 1: {
                tenantId = (String)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                accessToken = (String)$continuation.L$3;
                metaPixelIdParam = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl36:
                // 2 sources

                existingDataSourceDTO = (DataSourceDTO)v0;
                $this$map$iv = existingDataSourceDTO.getAssociatedPipelines();
                $i$f$map = false;
                var12_15 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var17_21 = (PipelineBasicInfoDTO)item$iv$iv;
                    var19_23 = destination$iv$iv;
                    $i$a$-map-PipelineManager$updateCapiDestinationIfExist$associatedPipelineIds$1 = false;
                    var19_23.add(it.getId());
                }
                associatedPipelineIds = (List)destination$iv$iv;
                if (associatedPipelineIds.size() != 1) {
                    throw new BadRequestSGException("Duplicate data pipeline for datasetId = " + metaPixelIdParam + " found in tenant " + tenantId, null, 2, null);
                }
                Intrinsics.checkNotNull((Object)tenantId);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = metaPixelIdParam;
                $continuation.L$3 = accessToken;
                $continuation.L$4 = apiVersion;
                $continuation.L$5 = businessId;
                $continuation.L$6 = tenantId;
                $continuation.label = 2;
                v1 = PipelineManager.getPipeline$default(this, tenantId, (String)associatedPipelineIds.get(0), null, null, null, false, (Continuation)$continuation, 60, null);
                if (v1 == var22_9) {
                    return var22_9;
                }
                ** GOTO lbl75
            }
            case 2: {
                tenantId = (String)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                accessToken = (String)$continuation.L$3;
                metaPixelIdParam = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl75:
                // 2 sources

                if ((existingPipeline = (PipelineDTO)v1).getDataDestinations().size() != 1) {
                    throw new BadRequestSGException("The existing data destination should be exactly 1 for datasetId = " + metaPixelIdParam + " in tenant " + tenantId, null, 2, null);
                }
                destinationDTO = existingPipeline.getDataDestinations().get(0);
                Intrinsics.checkNotNull((Object)tenantId);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = accessToken;
                $continuation.L$3 = apiVersion;
                $continuation.L$4 = businessId;
                $continuation.L$5 = destinationDTO;
                $continuation.L$6 = null;
                $continuation.label = 3;
                v2 = this.dataDestinationManager.getDataDestinationConfig(tenantId, destinationDTO.getId(), (Continuation<? super DataDestinationConfig>)$continuation);
                if (v2 == var22_9) {
                    return var22_9;
                }
                ** GOTO lbl100
            }
            case 3: {
                destinationDTO = (DataDestinationDTO)$continuation.L$5;
                businessId = (String)$continuation.L$4;
                apiVersion = (String)$continuation.L$3;
                accessToken = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl100:
                // 2 sources

                metaDestinationId = (var14_18 /* !! */  = (MetaCAPIConfig)ConversionKt.readConfig((Map)(existingDataDestination = (DataDestinationConfig)v2).getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class))) != null ? var14_18 /* !! */ .getDestinationId() : null;
                var14_18 /* !! */  = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)var14_18 /* !! */ , (String)"getId(...)");
                v3 = destinationDTO.getId();
                v4 = metaDestinationId;
                Intrinsics.checkNotNull((Object)v4);
                v5 = businessId;
                Intrinsics.checkNotNull((Object)v5);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 4;
                v6 = this.updateCapiDestination((String)var14_18 /* !! */ , v3, v4, var3_3, apiVersion, v5, destinationDTO, (Continuation<? super Unit>)$continuation);
                if (v6 == var22_9) {
                    return var22_9;
                }
                ** GOTO lbl122
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl122:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateCapiDestination(String var1_1, String var2_2, String var3_3, String var4_4, String var5_5, String var6_6, DataDestinationDTO var7_7, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateCapiDestination.1)) ** GOTO lbl-1000
        var29_9 = $completion;
        if ((var29_9.label & -2147483648) != 0) {
            var29_9.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ PipelineManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineManager.access$updateCapiDestination(this.this$0, null, null, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var30_11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = metaDatasetId;
                $continuation.L$3 = accessToken;
                $continuation.L$4 = apiVersion;
                $continuation.L$5 = businessId;
                $continuation.L$6 = destination;
                $continuation.label = 1;
                v0 = DataDestinationManager.updateDataDestinationCapiConfig$default(this.dataDestinationManager, tenantId, var2_2, metaDatasetId, accessToken, apiVersion, businessId, false, null, (Continuation)$continuation, 192, null);
                if (v0 == var30_11) {
                    return var30_11;
                }
                ** GOTO lbl34
            }
            case 1: {
                destination = (DataDestinationDTO)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                accessToken = (String)$continuation.L$3;
                metaDatasetId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl34:
                // 2 sources

                $this$map$iv = destination.getAssociatedPipelines();
                $i$f$map = false;
                var11_14 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var14_17 = $this$mapTo$iv$iv.iterator();
lbl40:
                // 2 sources

                while (var14_17.hasNext()) {
                    item$iv$iv = var14_17.next();
                    var16_19 = (PipelineBasicInfoDTO)item$iv$iv;
                    var27_30 = destination$iv$iv;
                    $i$a$-map-PipelineManager$updateCapiDestination$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = metaDatasetId;
                    $continuation.L$3 = accessToken;
                    $continuation.L$4 = apiVersion;
                    $continuation.L$5 = businessId;
                    $continuation.L$6 = destination$iv$iv;
                    $continuation.L$7 = var14_17;
                    $continuation.L$8 = var27_30;
                    $continuation.label = 2;
                    v1 = this.getPipelineConfig(tenantId, it.getId(), (Continuation<? super PipelineConfig>)$continuation);
                    if (v1 == var30_11) {
                        return var30_11;
                    }
                    ** GOTO lbl75
                }
                break;
            }
            case 2: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-PipelineManager$updateCapiDestination$2 = false;
                var27_30 = (Collection)$continuation.L$8;
                var14_17 = (Iterator<T>)$continuation.L$7;
                destination$iv$iv = (Collection)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                accessToken = (String)$continuation.L$3;
                metaDatasetId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl75:
                // 2 sources

                pipelineConfig = (PipelineConfig)v1;
                $this$firstOrNull$iv = pipelineConfig.getSourceConfig();
                $i$f$firstOrNull = false;
                for (T element$iv : $this$firstOrNull$iv) {
                    source = (SourceConfig)element$iv;
                    $i$a$-firstOrNull-PipelineManager$updateCapiDestination$2$sourceId$1 = false;
                    if (!Intrinsics.areEqual((Object)source.getType(), (Object)DataSourceType.META_PIXEL.toString())) continue;
                    v2 = element$iv;
                    ** GOTO lbl85
                }
                v2 = null;
lbl85:
                // 2 sources

                var25_28 = v2;
                v3 = sourceId = var25_28 != null ? var25_28.getId() : null;
                if (sourceId == null) ** GOTO lbl148
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = metaDatasetId;
                $continuation.L$3 = accessToken;
                $continuation.L$4 = apiVersion;
                $continuation.L$5 = businessId;
                $continuation.L$6 = destination$iv$iv;
                $continuation.L$7 = var14_17;
                $continuation.L$8 = var27_30;
                $continuation.label = 3;
                v4 = this.dataSourceManager.getDataSourceConfig(tenantId, sourceId, (Continuation<? super DataSourceConfig>)$continuation);
                if (v4 == var30_11) {
                    return var30_11;
                }
                ** GOTO lbl117
            }
            case 3: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-PipelineManager$updateCapiDestination$2 = false;
                var27_30 = (Collection)$continuation.L$8;
                var14_17 = (Iterator)$continuation.L$7;
                destination$iv$iv = (Collection)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                accessToken = (String)$continuation.L$3;
                metaDatasetId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl117:
                // 2 sources

                source = (DataSourceConfig)v4;
                ConversionKt.writeConfig((Map)source.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (Object)new MetaCAPIConfig(accessToken, metaDatasetId, apiVersion, businessId, null, 16, null));
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = metaDatasetId;
                $continuation.L$3 = accessToken;
                $continuation.L$4 = apiVersion;
                $continuation.L$5 = businessId;
                $continuation.L$6 = destination$iv$iv;
                $continuation.L$7 = var14_17;
                $continuation.L$8 = var27_30;
                $continuation.label = 4;
                v5 = this.dataSourceManager.updateDataSourceByConfig(tenantId, source, (Continuation<? super Unit>)$continuation);
                if (v5 == var30_11) {
                    return var30_11;
                }
                ** GOTO lbl148
            }
            case 4: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-PipelineManager$updateCapiDestination$2 = false;
                var27_30 = (Collection)$continuation.L$8;
                var14_17 = (Iterator)$continuation.L$7;
                destination$iv$iv = (Collection)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                accessToken = (String)$continuation.L$3;
                metaDatasetId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl148:
                // 3 sources

                var27_30.add(Unit.INSTANCE);
                ** GOTO lbl40
            }
        }
        (List)destination$iv$iv;
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Object createMetaCAPIDataPipelineWithSGWPixel(@NotNull Tenant var1_1, @Nullable String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull String var5_5, @NotNull String var6_6, @Nullable String var7_7, @NotNull String var8_8, @Nullable Boolean var9_9, @NotNull String var10_10, @NotNull Continuation<? super PipelineDTO> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [10[SWITCH], 16[CASE]], but top level block is 6[TRYBLOCK]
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
    @Nullable
    public final Object createMetaCAPIDataPipeline(@NotNull Tenant var1_1, @Nullable String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull String var5_5, @NotNull String var6_6, @NotNull String var7_7, @NotNull String var8_8, @NotNull String var9_9, @Nullable String var10_10, @Nullable String var11_11, @Nullable Boolean var12_12, @NotNull String var13_13, @NotNull Continuation<? super PipelineDTO> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[SWITCH], 17[CASE]], but top level block is 5[TRYBLOCK]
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
    @Nullable
    public final Object getPipelines(@NotNull String var1_1, @NotNull Continuation<? super List<PipelineDTO>> $completion) {
        if (!($completion instanceof getPipelines.1)) ** GOTO lbl-1000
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
                Object L$5;
                Object L$6;
                Object L$7;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPipelines(null, (Continuation<? super List<PipelineDTO>>)((Continuation)this));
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
                v0 = this.getPipelineConfigs(tenantId, (Continuation<? super List<PipelineConfig>>)$continuation);
                if (v0 == var18_5) {
                    return var18_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                pipelineConfigs = (List)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelineConfigs;
                $continuation.label = 2;
                v1 = this.dataSourceManager.getDataSourcesForTenant(tenantId, pipelineConfigs, (Continuation<? super List<DataSourceDTO>>)$continuation);
                if (v1 == var18_5) {
                    return var18_5;
                }
                ** GOTO lbl39
            }
            case 2: {
                pipelineConfigs = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                dataSources = (List)v1;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelineConfigs;
                $continuation.L$3 = dataSources;
                $continuation.label = 3;
                v2 = this.dataDestinationManager.getDataDestinationsForTenant(tenantId, null, pipelineConfigs, (Continuation<? super List<DataDestinationDTO>>)$continuation);
                if (v2 == var18_5) {
                    return var18_5;
                }
                ** GOTO lbl56
            }
            case 3: {
                dataSources = (List)$continuation.L$3;
                pipelineConfigs = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl56:
                // 2 sources

                dataDestinations = (List)v2;
                $this$map$iv = pipelineConfigs;
                $i$f$map = false;
                var8_11 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var11_14 = $this$mapTo$iv$iv.iterator();
lbl63:
                // 2 sources

                while (var11_14.hasNext()) {
                    item$iv$iv = var11_14.next();
                    var13_16 = (PipelineConfig)item$iv$iv;
                    var15_18 = destination$iv$iv;
                    $i$a$-map-PipelineManager$getPipelines$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = pipelineConfigs;
                    $continuation.L$3 = dataSources;
                    $continuation.L$4 = dataDestinations;
                    $continuation.L$5 = destination$iv$iv;
                    $continuation.L$6 = var11_14;
                    $continuation.L$7 = var15_18;
                    $continuation.label = 4;
                    v3 = this.getPipeline(tenantId, it.getId(), dataSources, dataDestinations, pipelineConfigs, true, (Continuation<? super PipelineDTO>)$continuation);
                    if (v3 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl96
                }
                break;
            }
            case 4: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-PipelineManager$getPipelines$2 = false;
                var15_18 = (Collection)$continuation.L$7;
                var11_14 = (Iterator<T>)$continuation.L$6;
                destination$iv$iv = (Collection)$continuation.L$5;
                dataDestinations = (List)$continuation.L$4;
                dataSources = (List)$continuation.L$3;
                pipelineConfigs = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl96:
                // 2 sources

                var15_18.add((PipelineDTO)v3);
                ** GOTO lbl63
            }
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object getPipelinesByPage(@NotNull String tenantId, int limit, @Nullable String lastEvaluatedKey, @Nullable String filter, @Nullable String pipelineType, @NotNull Continuation<? super EntityPage<PipelineConfig>> $completion) {
        return this.pipelineDbDao.getByPageForTenant(tenantId, limit, lastEvaluatedKey, filter, pipelineType, $completion);
    }

    public static /* synthetic */ Object getPipelinesByPage$default(PipelineManager pipelineManager, String string, int n, String string2, String string3, String string4, Continuation continuation, int n2, Object object) {
        if ((n2 & 0x10) != 0) {
            string4 = null;
        }
        return pipelineManager.getPipelinesByPage(string, n, string2, string3, string4, (Continuation<? super EntityPage<PipelineConfig>>)continuation);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object getPipeline(@NotNull String var1_1, @NotNull String var2_2, @Nullable List<DataSourceDTO> var3_3, @Nullable List<DataDestinationDTO> var4_4, @Nullable List<PipelineConfig> var5_5, boolean var6_6, @NotNull Continuation<? super PipelineDTO> $completion) {
        block27: {
            block24: {
                if (!($completion instanceof getPipeline.1)) ** GOTO lbl-1000
                var34_8 = $completion;
                if ((var34_8.label & -2147483648) != 0) {
                    var34_8.label -= -2147483648;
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
                        final /* synthetic */ PipelineManager this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.getPipeline(null, null, null, null, null, false, (Continuation<? super PipelineDTO>)((Continuation)this));
                        }
                    };
                }
                $result = $continuation.result;
                var35_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var9_11 = tenantPipelineConfigs;
                        if (!(var9_11 == null || var9_11.isEmpty() != false)) break;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = dataSources;
                        $continuation.L$3 = dataDestinations;
                        $continuation.L$4 = tenantPipelineConfigs;
                        $continuation.Z$0 = includeHttpDestConfig;
                        $continuation.label = 1;
                        v0 = this.getPipelineConfig(tenantId, (String)id, (Continuation<? super PipelineConfig>)$continuation);
                        if (v0 == var35_10) {
                            return var35_10;
                        }
                        ** GOTO lbl34
                    }
                    case 1: {
                        includeHttpDestConfig = $continuation.Z$0;
                        tenantPipelineConfigs = (List)$continuation.L$4;
                        dataDestinations = (List)$continuation.L$3;
                        dataSources = (List)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl34:
                        // 2 sources

                        v1 = (PipelineConfig)v0;
                        break block27;
                    }
                }
                $this$first$iv = tenantPipelineConfigs;
                $i$f$first = false;
                for (T element$iv : $this$first$iv) {
                    it = (PipelineConfig)element$iv /* !! */ ;
                    $i$a$-first-PipelineManager$getPipeline$pipelineConfig$1 = false;
                    if (!Intrinsics.areEqual((Object)it.getId(), (Object)id)) continue;
                    break block24;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            v1 = (PipelineConfig)element$iv /* !! */ ;
        }
        pipelineConfig = v1;
        $this$mapNotNull$iv = pipelineConfig.getSourceConfig();
        $i$f$mapNotNull = false;
        element$iv /* !! */  = $this$mapNotNull$iv;
        destination$iv$iv /* !! */  = new ArrayList<E>();
        $i$f$mapNotNullTo = false;
        $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        $i$f$forEach = false;
        var17_27 = $this$forEach$iv$iv$iv.iterator();
lbl56:
        // 3 sources

        while (var17_27.hasNext()) {
            block28: {
                block25: {
                    element$iv$iv = element$iv$iv$iv = var17_27.next();
                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                    it = (SourceConfig)element$iv$iv;
                    $i$a$-mapNotNull-PipelineManager$getPipeline$dataSourceDTOs$1 = false;
                    v2 = dataSources;
                    if (v2 == null) break block28;
                    $this$first$iv = (Iterable)v2;
                    $i$f$first = false;
                    for (T element$iv : $this$first$iv) {
                        ds = (DataSourceDTO)element$iv;
                        $i$a$-first-PipelineManager$getPipeline$dataSourceDTOs$1$1 = false;
                        if (!Intrinsics.areEqual((Object)ds.getId(), (Object)it.getId())) continue;
                        break block25;
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                v2 = (DataSourceDTO)element$iv;
                if (v2 != null) ** GOTO lbl114
            }
            $continuation.L$0 = this;
            $continuation.L$1 = tenantId;
            $continuation.L$2 = dataSources;
            $continuation.L$3 = dataDestinations;
            $continuation.L$4 = tenantPipelineConfigs;
            $continuation.L$5 = pipelineConfig;
            $continuation.L$6 = destination$iv$iv /* !! */ ;
            $continuation.L$7 = var17_27;
            $continuation.L$8 = it;
            $continuation.Z$0 = includeHttpDestConfig;
            $continuation.label = 2;
            v3 = this.dataSourceManager.getDataSource(tenantId, it.getId(), (Continuation<? super DataSourceDTO>)$continuation);
            ** if (v3 != var35_10) goto lbl91
lbl90:
            // 1 sources

            return var35_10;
lbl91:
            // 1 sources

            ** GOTO lbl113
        }
        {
            break;
            case 2: {
                $i$f$mapNotNull = false;
                $i$f$mapNotNullTo = false;
                $i$f$forEach = false;
                $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                $i$a$-mapNotNull-PipelineManager$getPipeline$dataSourceDTOs$1 = false;
                includeHttpDestConfig = $continuation.Z$0;
                it = (SourceConfig)$continuation.L$8;
                var17_27 = (Iterator<T>)$continuation.L$7;
                destination$iv$iv /* !! */  = (Collection)$continuation.L$6;
                pipelineConfig = (PipelineConfig)$continuation.L$5;
                tenantPipelineConfigs = (List)$continuation.L$4;
                dataDestinations = (List)$continuation.L$3;
                dataSources = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl113:
                    // 2 sources

                    v2 = (DataSourceDTO)v3;
lbl114:
                    // 2 sources

                    var29_53 = v2;
                }
                catch (Exception $this$first$iv) {
                    this.logger.error((Function0)new Function0<Object>(it){
                        final /* synthetic */ SourceConfig $it;
                        {
                            this.$it = $it;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Data source id " + this.$it.getId() + " not found when pipeline source is still referencing it";
                        }
                    });
                    var29_53 = null;
                }
                if (var29_53 == null) ** GOTO lbl56
                $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                destination$iv$iv /* !! */ .add(it$iv$iv);
                ** GOTO lbl56
            }
        }
        dataSourceDTOs = (List)destination$iv$iv /* !! */ ;
        $this$mapNotNull$iv = pipelineConfig.getDestinationConfig();
        $i$f$mapNotNull = false;
        destination$iv$iv /* !! */  = $this$mapNotNull$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$mapNotNullTo = false;
        $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        $i$f$forEach = false;
        var18_29 = $this$forEach$iv$iv$iv.iterator();
lbl134:
        // 3 sources

        while (var18_29.hasNext()) {
            block29: {
                block26: {
                    element$iv$iv = element$iv$iv$iv = var18_29.next();
                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                    it = (DestinationConfig)element$iv$iv;
                    $i$a$-mapNotNull-PipelineManager$getPipeline$dataDestinationDTOs$1 = false;
                    v4 = dataDestinations;
                    if (v4 == null) break block29;
                    $this$first$iv = (Iterable)v4;
                    $i$f$first = false;
                    for (T element$iv : $this$first$iv) {
                        ds = (DataDestinationDTO)element$iv;
                        $i$a$-first-PipelineManager$getPipeline$dataDestinationDTOs$1$1 = false;
                        if (!Intrinsics.areEqual((Object)ds.getId(), (Object)it.getId())) continue;
                        break block26;
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                v4 = (DataDestinationDTO)element$iv;
                if (v4 != null) ** GOTO lbl192
            }
            $continuation.L$0 = this;
            $continuation.L$1 = tenantId;
            $continuation.L$2 = dataDestinations;
            $continuation.L$3 = tenantPipelineConfigs;
            $continuation.L$4 = pipelineConfig;
            $continuation.L$5 = dataSourceDTOs;
            $continuation.L$6 = destination$iv$iv;
            $continuation.L$7 = var18_29;
            $continuation.L$8 = it;
            $continuation.Z$0 = includeHttpDestConfig;
            $continuation.label = 3;
            v5 = this.dataDestinationManager.getDataDestination(tenantId, it.getId(), includeHttpDestConfig != false, tenantPipelineConfigs, (Continuation<? super DataDestinationDTO>)$continuation);
            ** if (v5 != var35_10) goto lbl169
lbl168:
            // 1 sources

            return var35_10;
lbl169:
            // 1 sources

            ** GOTO lbl191
        }
        {
            break;
            case 3: {
                $i$f$mapNotNull = false;
                $i$f$mapNotNullTo = false;
                $i$f$forEach = false;
                $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                $i$a$-mapNotNull-PipelineManager$getPipeline$dataDestinationDTOs$1 = false;
                includeHttpDestConfig = $continuation.Z$0;
                it = (DestinationConfig)$continuation.L$8;
                var18_29 = (Iterator<T>)$continuation.L$7;
                destination$iv$iv = (Collection)$continuation.L$6;
                dataSourceDTOs = (List)$continuation.L$5;
                pipelineConfig = (PipelineConfig)$continuation.L$4;
                tenantPipelineConfigs = (List)$continuation.L$3;
                dataDestinations = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl191:
                    // 2 sources

                    v4 = (DataDestinationDTO)v5;
lbl192:
                    // 2 sources

                    var30_56 = v4;
                }
                catch (Exception var24_46) {
                    this.logger.error((Function0)new Function0<Object>(it){
                        final /* synthetic */ DestinationConfig $it;
                        {
                            this.$it = $it;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Data destination id " + this.$it.getId() + " not found when pipeline destination is still referencing it";
                        }
                    });
                    var30_56 = null;
                }
                if (var30_56 == null) ** GOTO lbl134
                $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                destination$iv$iv.add(it$iv$iv);
                ** GOTO lbl134
            }
        }
        dataDestinationDTOs = (List)destination$iv$iv;
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.L$7 = null;
        $continuation.L$8 = null;
        $continuation.label = 4;
        v6 = this.mapConfigToDTO(pipelineConfig, dataSourceDTOs, dataDestinationDTOs, (Continuation<? super PipelineDTO>)$continuation);
        if (v6 == var35_10) {
            return var35_10;
        }
        ** GOTO lbl221
        {
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl221:
                // 2 sources

                return v6;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getPipeline$default(PipelineManager pipelineManager, String string, String string2, List list, List list2, List list3, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            list = null;
        }
        if ((n & 8) != 0) {
            list2 = null;
        }
        if ((n & 0x10) != 0) {
            list3 = null;
        }
        if ((n & 0x20) != 0) {
            bl = false;
        }
        return pipelineManager.getPipeline(string, string2, list, list2, list3, bl, (Continuation<? super PipelineDTO>)continuation);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    public final Object deletePipeline(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super Unit> $completion) {
        block27: {
            block26: {
                if (!($completion instanceof deletePipeline.1)) ** GOTO lbl-1000
                var20_5 = $completion;
                if ((var20_5.label & -2147483648) != 0) {
                    var20_5.label -= -2147483648;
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
                        /* synthetic */ Object result;
                        final /* synthetic */ PipelineManager this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.deletePipeline(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                        }
                    };
                }
                $result = $continuation.result;
                var21_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = id;
                        $continuation.L$3 = sessionId;
                        $continuation.label = 1;
                        v0 = this.getPipelineConfig(tenantId, id, (Continuation<? super PipelineConfig>)$continuation);
                        if (v0 == var21_7) {
                            return var21_7;
                        }
                        ** GOTO lbl28
                    }
                    case 1: {
                        sessionId = (String)$continuation.L$3;
                        id = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl28:
                        // 2 sources

                        pipelineConfig = (PipelineConfig)v0;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = id;
                        $continuation.L$3 = sessionId;
                        $continuation.L$4 = pipelineConfig;
                        $continuation.label = 2;
                        v1 = this.getPipelineType(pipelineConfig, (Continuation<? super PipelineType>)$continuation);
                        if (v1 == var21_7) {
                            return var21_7;
                        }
                        ** GOTO lbl47
                    }
                    case 2: {
                        pipelineConfig = (PipelineConfig)$continuation.L$4;
                        sessionId = (String)$continuation.L$3;
                        id = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl47:
                        // 2 sources

                        pipelineType = (PipelineType)v1;
                        dataSources = pipelineConfig.getSourceConfig();
                        dataDestinations = pipelineConfig.getDestinationConfig();
                        metaPixelIds = new ArrayList<E>();
                        var10_13 = dataSources.iterator();
                        break block26;
                    }
                    case 3: {
                        dataSource = (SourceConfig)$continuation.L$10;
                        var10_13 = (Iterator)$continuation.L$9;
                        metaPixelIds = (List)$continuation.L$8;
                        dataDestinations = (List)$continuation.L$7;
                        dataSources = (List)$continuation.L$6;
                        pipelineType = (PipelineType)$continuation.L$5;
                        pipelineConfig = (PipelineConfig)$continuation.L$4;
                        sessionId = (String)$continuation.L$3;
                        id = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
                        while (true) {
                            v3 = ahpConfig = (AHPixelStorageConfig)v2;
                            metaCAPIConfigJson = v3 != null ? v3.getMetaCAPIConfig() : null;
                            metaConfig = metaCAPIConfigJson != null ? (MetaCAPIConfig)new Gson().fromJson(metaCAPIConfigJson, MetaCAPIConfig.class) : null;
                            v4 = metaConfig;
                            if (v4 == null || (v4 = v4.getDestinationId()) == null) {
                                v4 = "";
                            }
                            ** GOTO lbl181
                            break;
                        }
                    }
                    case 4: {
                        pixelId = (String)$continuation.L$11;
                        dataSource = (SourceConfig)$continuation.L$10;
                        var10_13 = (Iterator)$continuation.L$9;
                        metaPixelIds = (List)$continuation.L$8;
                        dataDestinations = (List)$continuation.L$7;
                        dataSources = (List)$continuation.L$6;
                        pipelineType = (PipelineType)$continuation.L$5;
                        pipelineConfig = (PipelineConfig)$continuation.L$4;
                        sessionId = (String)$continuation.L$3;
                        id = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
                        while (true) {
                            metaPixelIds.add(pixelId);
                            break block26;
                            break;
                        }
                    }
                    case 5: {
                        var10_13 = (FunnelEventPipelineData)$continuation.L$9;
                        metaPixelIds = (List)$continuation.L$8;
                        dataDestinations = (List)$continuation.L$7;
                        dataSources = (List)$continuation.L$6;
                        pipelineType = (PipelineType)$continuation.L$5;
                        pipelineConfig = (PipelineConfig)$continuation.L$4;
                        sessionId = (String)$continuation.L$3;
                        id = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
                        break block26;
                    }
                    case 6: {
                        $i$f$forEach = false;
                        $i$a$-forEach-PipelineManager$deletePipeline$3 = false;
                        var12_17 = (Iterator<T>)$continuation.L$9;
                        metaPixelIds = (List)$continuation.L$8;
                        dataDestinations = (List)$continuation.L$7;
                        dataSources = (List)$continuation.L$6;
                        pipelineType = (PipelineType)$continuation.L$5;
                        pipelineConfig = (PipelineConfig)$continuation.L$4;
                        sessionId = (String)$continuation.L$3;
                        id = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
                        break block27;
                    }
                    case 7: {
                        metaPixelIds = (List)$continuation.L$7;
                        dataDestinations = (List)$continuation.L$6;
                        dataSources = (List)$continuation.L$5;
                        pipelineType = (PipelineType)$continuation.L$4;
                        sessionId = (String)$continuation.L$3;
                        id = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v8 = $result;
lbl137:
                        // 2 sources

                        while (true) {
                            var11_16 = pipelineType.toString();
                            var12_17 = CollectionsKt.joinToString$default((Iterable)metaPixelIds, (CharSequence)",", null, null, (int)0, null, null, (int)62, null);
                            var13_18 = CollectionsKt.joinToString$default((Iterable)dataSources, (CharSequence)",", null, null, (int)0, null, (Function1)deletePipeline.4.INSTANCE, (int)30, null);
                            var14_20 = CollectionsKt.joinToString$default((Iterable)dataDestinations, (CharSequence)",", null, null, (int)0, null, (Function1)deletePipeline.5.INSTANCE, (int)30, null);
                            var10_13 = new FunnelEventPipelineData(var13_18, null, var14_20, null, var2_2, var11_16, (String)var12_17, null, 138, null);
                            $continuation.L$0 = null;
                            $continuation.L$1 = null;
                            $continuation.L$2 = null;
                            $continuation.L$3 = null;
                            $continuation.L$4 = null;
                            $continuation.L$5 = null;
                            $continuation.L$6 = null;
                            $continuation.L$7 = null;
                            $continuation.label = 8;
                            v9 = this.telemetryLogger.logFunnelEvent(new FunnelEvent("pipeline_delete", var3_3, var1_1, null, var10_13, null, 40, null), (Continuation)$continuation);
                            if (v9 != var21_7) return Unit.INSTANCE;
                            return var21_7;
                        }
                    }
                    case 8: {
                        ResultKt.throwOnFailure((Object)$result);
                        v9 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (var10_13.hasNext()) {
                dataSource = (SourceConfig)var10_13.next();
                if (!Intrinsics.areEqual((Object)dataSource.getType(), (Object)DataSourceType.META_PIXEL.toString()) && !Intrinsics.areEqual((Object)dataSource.getType(), (Object)DataSourceType.ADVERTISER_HOSTED_PIXEL.toString())) continue;
                if (Intrinsics.areEqual((Object)dataSource.getType(), (Object)DataSourceType.ADVERTISER_HOSTED_PIXEL.toString())) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = id;
                    $continuation.L$3 = sessionId;
                    $continuation.L$4 = pipelineConfig;
                    $continuation.L$5 = pipelineType;
                    $continuation.L$6 = dataSources;
                    $continuation.L$7 = dataDestinations;
                    $continuation.L$8 = metaPixelIds;
                    $continuation.L$9 = var10_13;
                    $continuation.L$10 = dataSource;
                    $continuation.L$11 = null;
                    $continuation.label = 3;
                    if ((v2 = this.ahPixelService.getStorageConfig(tenantId, dataSource.getId(), (Continuation)$continuation)) != var21_7) ** continue;
                    return var21_7;
                }
                v4 = dataSource.getId();
lbl181:
                // 2 sources

                if (((CharSequence)(pixelId = v4)).length() == 0) continue;
                try {
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = id;
                    $continuation.L$3 = sessionId;
                    $continuation.L$4 = pipelineConfig;
                    $continuation.L$5 = pipelineType;
                    $continuation.L$6 = dataSources;
                    $continuation.L$7 = dataDestinations;
                    $continuation.L$8 = metaPixelIds;
                    $continuation.L$9 = var10_13;
                    $continuation.L$10 = dataSource;
                    $continuation.L$11 = pixelId;
                    $continuation.label = 4;
                    if ((v5 = this.openBridgeClient.offboardOpenBridgeForPixel(tenantId, pixelId, this.clusterMetadata.getInstanceId(), (Continuation)$continuation)) != var21_7) ** continue;
                }
                catch (Exception e) {
                    this.logger.error((Throwable)e, (Function0)new Function0<Object>(dataSource){
                        final /* synthetic */ SourceConfig $dataSource;
                        {
                            this.$dataSource = $dataSource;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Unable to offboard openbridge for pixel " + this.$dataSource.getId();
                        }
                    });
                    metaCAPIConfigJson = new FunnelEventError(e);
                    var16_24 = pipelineType.toString();
                    var17_25 = dataSource.getId();
                    var18_26 = dataSource.getType();
                    metaConfig = new FunnelEventPipelineData(var17_25, var18_26, null, null, id, var16_24, pixelId, null, 140, null);
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = id;
                    $continuation.L$3 = sessionId;
                    $continuation.L$4 = pipelineConfig;
                    $continuation.L$5 = pipelineType;
                    $continuation.L$6 = dataSources;
                    $continuation.L$7 = dataDestinations;
                    $continuation.L$8 = metaPixelIds;
                    $continuation.L$9 = var10_13;
                    $continuation.L$10 = null;
                    $continuation.L$11 = null;
                    $continuation.label = 5;
                    v6 = this.telemetryLogger.logFunnelEvent(new FunnelEvent("pipeline_delete", sessionId, tenantId, (FunnelEventError)metaCAPIConfigJson, (FunnelEventPipelineData)metaConfig, null, 32, null), (Continuation)$continuation);
                    if (v6 != var21_7) continue;
                    return var21_7;
                }
                return var21_7;
            }
            $this$forEach$iv = dataDestinations;
            $i$f$forEach = false;
            var12_17 = $this$forEach$iv.iterator();
        }
        while (var12_17.hasNext()) {
            element$iv = var12_17.next();
            d = (DestinationConfig)element$iv;
            $i$a$-forEach-PipelineManager$deletePipeline$3 = false;
            $continuation.L$0 = this;
            $continuation.L$1 = tenantId;
            $continuation.L$2 = id;
            $continuation.L$3 = sessionId;
            $continuation.L$4 = pipelineConfig;
            $continuation.L$5 = pipelineType;
            $continuation.L$6 = dataSources;
            $continuation.L$7 = dataDestinations;
            $continuation.L$8 = metaPixelIds;
            $continuation.L$9 = var12_17;
            $continuation.L$10 = null;
            $continuation.L$11 = null;
            $continuation.label = 6;
            v7 = this.disconnectOrDeleteDataDestination(tenantId, id, d.getId(), pipelineType, (Continuation<? super Unit>)$continuation);
            if (v7 != var21_7) continue;
            return var21_7;
        }
        $continuation.L$0 = this;
        $continuation.L$1 = tenantId;
        $continuation.L$2 = id;
        $continuation.L$3 = sessionId;
        $continuation.L$4 = pipelineType;
        $continuation.L$5 = dataSources;
        $continuation.L$6 = dataDestinations;
        $continuation.L$7 = metaPixelIds;
        $continuation.L$8 = null;
        $continuation.L$9 = null;
        $continuation.L$10 = null;
        $continuation.L$11 = null;
        $continuation.label = 7;
        ** while ((v8 = this.pipelineDbDao.delete((String)tenantId, (PipelineConfig)pipelineConfig, (boolean)true, (boolean)false, (Continuation)$continuation)) != var21_7)
lbl260:
        // 1 sources

        return var21_7;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updatePipeline(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, boolean var4_4, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updatePipeline.1)) ** GOTO lbl-1000
        var8_6 = $completion;
        if ((var8_6.label & -2147483648) != 0) {
            var8_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updatePipeline(null, null, null, false, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = name;
                $continuation.Z$0 = active;
                $continuation.label = 1;
                v0 = this.getPipelineConfig(tenantId, (String)id, (Continuation<? super PipelineConfig>)$continuation);
                if (v0 == var9_8) {
                    return var9_8;
                }
                ** GOTO lbl28
            }
            case 1: {
                active = $continuation.Z$0;
                name = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                pipelineConfig = (PipelineConfig)v0;
                pipelineConfig.setName(name);
                pipelineConfig.setStatus(active != false ? "ACTIVE" : "DEACTIVATED");
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.pipelineDbDao.update(tenantId, pipelineConfig, (Continuation)$continuation);
                if (v1 == var9_8) {
                    return var9_8;
                }
                ** GOTO lbl42
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl42:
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
    public final Object updatePipelineProcessor(@NotNull String var1_1, @NotNull String var2_2, @NotNull List<PluginProcessorInfo> var3_3, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updatePipelineProcessor.1)) ** GOTO lbl-1000
        var7_5 = $completion;
        if ((var7_5.label & -2147483648) != 0) {
            var7_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updatePipelineProcessor(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = processors;
                $continuation.label = 1;
                v0 = this.getPipelineConfig(tenantId, (String)id, (Continuation<? super PipelineConfig>)$continuation);
                if (v0 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                processors = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                pipelineConfig = (PipelineConfig)v0;
                pipelineConfig.setPluginProcessorConfig(processors);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.pipelineDbDao.update(tenantId, pipelineConfig, (Continuation)$continuation);
                if (v1 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl39
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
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
    public final Object addDataSource(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof addDataSource.1)) ** GOTO lbl-1000
        var10_6 = $completion;
        if ((var10_6.label & -2147483648) != 0) {
            var10_6.label -= -2147483648;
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
                final /* synthetic */ PipelineManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.addDataSource(null, null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelineId;
                $continuation.L$3 = sourceId;
                $continuation.L$4 = sourceType;
                $continuation.label = 1;
                v0 = this.getPipelineConfig(tenantId, pipelineId, (Continuation<? super PipelineConfig>)$continuation);
                if (v0 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl30
            }
            case 1: {
                sourceType = (String)$continuation.L$4;
                sourceId = (String)$continuation.L$3;
                pipelineId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                pipelineConfig = (PipelineConfig)v0;
                sources = pipelineConfig.getSourceConfig();
                newSources = new ArrayList<E>();
                newSources.addAll(sources);
                newSources.add(new SourceConfig(sourceId, sourceType));
                pipelineConfig.setSourceConfig(newSources);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelineId;
                $continuation.L$3 = sourceId;
                $continuation.L$4 = null;
                $continuation.label = 2;
                v1 = this.pipelineDbDao.update(tenantId, pipelineConfig, (Continuation)$continuation);
                if (v1 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl55
            }
            case 2: {
                sourceId = (String)$continuation.L$3;
                pipelineId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl55:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v2 = this.pipelineDbDao.createPipelineDataSourceEdge(tenantId, pipelineId, sourceId, (Continuation)$continuation);
                if (v2 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl67
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl67:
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
    public final Object addDataDestination(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof addDataDestination.1)) ** GOTO lbl-1000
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
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.addDataDestination(null, null, null, null, (Continuation<? super Unit>)((Continuation)this));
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
                $continuation.L$2 = pipelineId;
                $continuation.L$3 = destinationId;
                $continuation.L$4 = destinationType;
                $continuation.label = 1;
                v0 = this.getPipelineConfig(tenantId, pipelineId, (Continuation<? super PipelineConfig>)$continuation);
                if (v0 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl30
            }
            case 1: {
                destinationType = (String)$continuation.L$4;
                destinationId = (String)$continuation.L$3;
                pipelineId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                pipelineConfig = (PipelineConfig)v0;
                destinations = CollectionsKt.toMutableList((Collection)pipelineConfig.getDestinationConfig());
                destinations.add(new DestinationConfig(destinationId, destinationType, null, 4, null));
                pipelineConfig.setDestinationConfig(destinations);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelineId;
                $continuation.L$3 = destinationId;
                $continuation.L$4 = null;
                $continuation.label = 2;
                v1 = this.pipelineDbDao.update(tenantId, pipelineConfig, (Continuation)$continuation);
                if (v1 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl52
            }
            case 2: {
                destinationId = (String)$continuation.L$3;
                pipelineId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl52:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v2 = this.pipelineDbDao.createPipelineDataDestinationEdge(tenantId, pipelineId, destinationId, (Continuation)$continuation);
                if (v2 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl64
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl64:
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
    public final Object disconnectOrDeleteDataDestination(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull PipelineType var4_4, @NotNull Continuation<? super Unit> $completion) {
        block32: {
            block31: {
                if (!($completion instanceof disconnectOrDeleteDataDestination.1)) ** GOTO lbl-1000
                var18_6 = $completion;
                if ((var18_6.label & -2147483648) != 0) {
                    var18_6.label -= -2147483648;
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
                        final /* synthetic */ PipelineManager this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.disconnectOrDeleteDataDestination(null, null, null, null, (Continuation<? super Unit>)((Continuation)this));
                        }
                    };
                }
                $result = $continuation.result;
                var19_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = pipelineId;
                        $continuation.L$3 = destinationId;
                        $continuation.L$4 = pipelineType;
                        $continuation.label = 1;
                        v0 = this.getPipelineConfig(tenantId, pipelineId, (Continuation<? super PipelineConfig>)$continuation);
                        if (v0 == var19_8) {
                            return var19_8;
                        }
                        ** GOTO lbl30
                    }
                    case 1: {
                        pipelineType = (PipelineType)$continuation.L$4;
                        destinationId = (String)$continuation.L$3;
                        pipelineId = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl30:
                        // 2 sources

                        if (!(destinations = CollectionsKt.toMutableList((Collection)(pipelineConfig = (PipelineConfig)v0).getDestinationConfig())).removeIf((Predicate<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, disconnectOrDeleteDataDestination$lambda$13(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Z)((Function1)((Function1)new Function1<DestinationConfig, Boolean>(destinationId){
                            final /* synthetic */ String $destinationId;
                            {
                                this.$destinationId = $destinationId;
                                super(1);
                            }

                            public final Boolean invoke(DestinationConfig it) {
                                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                                return Intrinsics.areEqual((Object)it.getId(), (Object)this.$destinationId);
                            }
                        })))) break;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = pipelineId;
                        $continuation.L$3 = destinationId;
                        $continuation.L$4 = pipelineType;
                        $continuation.L$5 = pipelineConfig;
                        $continuation.L$6 = destinations;
                        $continuation.label = 2;
                        v1 = this.dataDestinationManager.getDataDestinationConfig(tenantId, destinationId, (Continuation<? super DataDestinationConfig>)$continuation);
                        if (v1 == var19_8) {
                            return var19_8;
                        }
                        ** GOTO lbl53
                    }
                    case 2: {
                        destinations = (List)$continuation.L$6;
                        pipelineConfig = (PipelineConfig)$continuation.L$5;
                        pipelineType = (PipelineType)$continuation.L$4;
                        destinationId = (String)$continuation.L$3;
                        pipelineId = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl53:
                        // 2 sources

                        dataSetId = (var9_11 = (MetaCAPIConfig)ConversionKt.readConfig((Map)((DataDestinationConfig)v1).getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class))) != null ? var9_11.getDestinationId() : null;
                        pipelineConfig.setDestinationConfig(destinations);
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = pipelineId;
                        $continuation.L$3 = destinationId;
                        $continuation.L$4 = pipelineType;
                        $continuation.L$5 = dataSetId;
                        $continuation.L$6 = null;
                        $continuation.label = 3;
                        v2 = this.pipelineDbDao.update(tenantId, pipelineConfig, (Continuation)$continuation);
                        if (v2 == var19_8) {
                            return var19_8;
                        }
                        ** GOTO lbl76
                    }
                    case 3: {
                        dataSetId = (String)$continuation.L$5;
                        pipelineType = (PipelineType)$continuation.L$4;
                        destinationId = (String)$continuation.L$3;
                        pipelineId = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl76:
                        // 2 sources

                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = pipelineId;
                        $continuation.L$3 = destinationId;
                        $continuation.L$4 = pipelineType;
                        $continuation.L$5 = dataSetId;
                        $continuation.label = 4;
                        v3 = this.pipelineDbDao.getPipelineIdsForDataDestination(tenantId, destinationId, (Continuation)$continuation);
                        if (v3 == var19_8) {
                            return var19_8;
                        }
                        ** GOTO lbl96
                    }
                    case 4: {
                        dataSetId = (String)$continuation.L$5;
                        pipelineType = (PipelineType)$continuation.L$4;
                        destinationId = (String)$continuation.L$3;
                        pipelineId = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl96:
                        // 2 sources

                        if (((Collection)(relatedPipelines = (List)v3)).size() <= 1) break;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = destinationId;
                        $continuation.L$3 = pipelineType;
                        $continuation.L$4 = dataSetId;
                        $continuation.L$5 = relatedPipelines;
                        $continuation.label = 5;
                        v4 = this.pipelineDbDao.deletePipelineDataDestinationEdge(tenantId, pipelineId, destinationId, (Continuation)$continuation);
                        if (v4 == var19_8) {
                            return var19_8;
                        }
                        ** GOTO lbl117
                    }
                    case 5: {
                        relatedPipelines = (List)$continuation.L$5;
                        dataSetId = (String)$continuation.L$4;
                        pipelineType = (PipelineType)$continuation.L$3;
                        destinationId = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl117:
                        // 2 sources

                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = destinationId;
                        $continuation.L$3 = pipelineType;
                        $continuation.L$4 = dataSetId;
                        $continuation.L$5 = relatedPipelines;
                        $continuation.label = 6;
                        v5 = this.ahpConfigFeatures.isCapigDeprecated((Continuation)$continuation);
                        if (v5 == var19_8) {
                            return var19_8;
                        }
                        ** GOTO lbl137
                    }
                    case 6: {
                        relatedPipelines = (List)$continuation.L$5;
                        dataSetId = (String)$continuation.L$4;
                        pipelineType = (PipelineType)$continuation.L$3;
                        destinationId = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl137:
                        // 2 sources

                        v6 = needDestinationOBDeletion = (Boolean)v5 != false && ((Collection)relatedPipelines).size() == 1;
                        if (needDestinationOBDeletion) ** GOTO lbl-1000
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = destinationId;
                        $continuation.L$3 = pipelineType;
                        $continuation.L$4 = dataSetId;
                        $continuation.L$5 = relatedPipelines;
                        $continuation.label = 7;
                        v7 = this.ahpConfigFeatures.isCapigDeprecated((Continuation)$continuation);
                        if (v7 == var19_8) {
                            return var19_8;
                        }
                        ** GOTO lbl159
                    }
                    case 7: {
                        relatedPipelines = (List)$continuation.L$5;
                        dataSetId = (String)$continuation.L$4;
                        pipelineType = (PipelineType)$continuation.L$3;
                        destinationId = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl159:
                        // 2 sources

                        if (((Boolean)v7).booleanValue() || pipelineType != PipelineType.GATEWAY_PIPELINE || dataSetId == null) ** GOTO lbl-1000
                        if (((Collection)relatedPipelines).size() == 1) ** GOTO lbl-1000
                        if (((Collection)relatedPipelines).size() != 2) ** GOTO lbl-1000
                        $this$any$iv = relatedPipelines;
                        $i$f$any = false;
                        if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl167
                        v8 = false;
                        break block31;
lbl167:
                        // 1 sources

                        var13_18 = $this$any$iv.iterator();
lbl168:
                        // 2 sources

                        while (var13_18.hasNext()) {
                            element$iv = var13_18.next();
                            id = (String)element$iv;
                            $i$a$-any-PipelineManager$disconnectOrDeleteDataDestination$3 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = tenantId;
                            $continuation.L$2 = destinationId;
                            $continuation.L$3 = dataSetId;
                            $continuation.L$4 = var13_18;
                            $continuation.L$5 = null;
                            $continuation.label = 8;
                            v9 = this.getPipelineConfig(tenantId, id, (Continuation<? super PipelineConfig>)$continuation);
                            if (v9 == var19_8) {
                                return var19_8;
                            }
                            ** GOTO lbl195
                        }
                        break;
                    }
                    case 8: {
                        $i$f$any = false;
                        $i$a$-any-PipelineManager$disconnectOrDeleteDataDestination$3 = false;
                        var13_18 = (Iterator<T>)$continuation.L$4;
                        dataSetId = (String)$continuation.L$3;
                        destinationId = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (PipelineManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v9 = $result;
lbl195:
                        // 2 sources

                        if (!Intrinsics.areEqual((Object)((PipelineConfig)v9).getType(), (Object)PipelineType.META_CAPI_PIPELINE.toString())) ** GOTO lbl168
                        v8 = true;
                        break block31;
                    }
                }
                v8 = false;
            }
            if (v8) lbl-1000:
            // 3 sources

            {
                v10 = true;
            } else lbl-1000:
            // 3 sources

            {
                v10 = needDestinationOBDeletion = false;
            }
            if (dataSetId == null || !needDestinationOBDeletion) break block32;
            var11_14 = this;
            $this$disconnectOrDeleteDataDestination_u24lambda_u2415 = var11_14;
            $i$a$-runCatching-PipelineManager$disconnectOrDeleteDataDestination$4 = false;
            $continuation.L$0 = null;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.L$4 = null;
            $continuation.L$5 = null;
            $continuation.label = 9;
            v11 = $this$disconnectOrDeleteDataDestination_u24lambda_u2415.openBridgeClient.offboardOpenBridgeForDestination(tenantId, dataSetId, destinationId, $this$disconnectOrDeleteDataDestination_u24lambda_u2415.clusterMetadata.getInstanceId(), (Continuation)$continuation);
            ** if (v11 != var19_8) goto lbl221
lbl220:
            // 1 sources

            return var19_8;
lbl221:
            // 1 sources

            ** GOTO lbl229
            {
                case 9: {
                    $i$a$-runCatching-PipelineManager$disconnectOrDeleteDataDestination$4 = false;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v11 = $result;
lbl229:
                        // 2 sources

                        var12_16 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)((Boolean)v11)));
                    }
                    catch (Throwable var13_21) {
                        var12_17 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var13_21));
                    }
                    break;
                }
            }
            $continuation.L$0 = null;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.L$4 = null;
            $continuation.L$5 = null;
            $continuation.label = 10;
            v12 = this.dataDestinationManager.deleteDataDestination(tenantId, destinationId, (Continuation<? super Unit>)$continuation);
            if (v12 == var19_8) {
                return var19_8;
            }
            ** GOTO lbl249
            {
                case 10: {
                    ResultKt.throwOnFailure((Object)$result);
                    v12 = $result;
lbl249:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getPipelineConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super PipelineConfig> $completion) {
        if (!($completion instanceof getPipelineConfig.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ PipelineManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPipelineConfig(null, null, (Continuation<? super PipelineConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.pipelineDbDao.getById((String)tenantId, (String)id, (Continuation)$continuation);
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
    public final Object getPipelineConfigs(@NotNull String tenantId, @NotNull Continuation<? super List<PipelineConfig>> $completion) {
        return this.pipelineDbDao.getAllForTenant(tenantId, $completion);
    }

    /*
     * Unable to fully structure code
     */
    private final Object getPipelineType(PipelineConfig var1_1, Continuation<? super PipelineType> $completion) {
        if (!($completion instanceof getPipelineType.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ PipelineManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineManager.access$getPipelineType(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (config.getType() != null) {
                    config.getType();
                }
                $this$filter$iv = config.getSourceConfig();
                $i$f$filter = false;
                var6_8 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    source = (SourceConfig)element$iv$iv;
                    $i$a$-filter-PipelineManager$getPipelineType$metaDataSources$1 = false;
                    if (!Intrinsics.areEqual((Object)source.getType(), (Object)DataSourceType.META_PIXEL.toString())) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                metaDataSources = (List)destination$iv$iv;
                if (!(((Collection)metaDataSources).isEmpty() == false)) ** GOTO lbl-1000
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isCapigDeprecated((Continuation)$continuation);
                if (v0 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl37
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl37:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    v1 = PipelineType.META_CAPI_PIPELINE;
                } else lbl-1000:
                // 2 sources

                {
                    v1 = PipelineType.GATEWAY_PIPELINE;
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object getPipelineIdsFromDataSource(@NotNull String tenantId, @NotNull String dataSourceId, @NotNull Continuation<? super List<String>> $completion) {
        return this.pipelineDbDao.getPipelineIdsForDataSource(tenantId, dataSourceId, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getCAPIConfigFromDataSource(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super MetaCAPIConfig> $completion) {
        if (!($completion instanceof getCAPIConfigFromDataSource.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCAPIConfigFromDataSource(null, null, (Continuation<? super MetaCAPIConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.label = 1;
                v0 = this.pipelineDbDao.getPipelineIdsForDataSource(tenantId, dataSourceId, (Continuation)$continuation);
                if (v0 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                pipelineIds = (List)v0;
                if (pipelineIds.isEmpty()) {
                    throw new NotFoundSGException("No pipeline associated with dataSourceId: " + dataSourceId, null, 2, null);
                }
                if (pipelineIds.size() != 1) {
                    this.logger.error((Function0)new Function0<Object>(dataSourceId){
                        final /* synthetic */ String $dataSourceId;
                        {
                            this.$dataSourceId = $dataSourceId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Data source " + this.$dataSourceId + " associated with multiple pipelines. Not able to determine how to get destination id ";
                        }
                    });
                    return null;
                }
                pipelineId = (String)CollectionsKt.first((List)pipelineIds);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelineId;
                $continuation.label = 2;
                v1 = this.pipelineDbDao.getById(tenantId, pipelineId, (Continuation)$continuation);
                if (v1 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl48
            }
            case 2: {
                pipelineId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl48:
                // 2 sources

                if ((pipelineConfig = (PipelineConfig)v1) == null) {
                    this.logger.error((Function0)new Function0<Object>(pipelineId){
                        final /* synthetic */ String $pipelineId;
                        {
                            this.$pipelineId = $pipelineId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Not able to find pipeline config for id " + this.$pipelineId;
                        }
                    });
                    return null;
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v2 = this.getCAPIConfigFromPipelineConfig(tenantId, pipelineConfig, (Continuation<? super MetaCAPIConfig>)$continuation);
                if (v2 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl62
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl62:
                // 2 sources

                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object getCAPIConfigFromPipelineConfig(@NotNull String var1_1, @NotNull PipelineConfig var2_2, @NotNull Continuation<? super MetaCAPIConfig> $completion) {
        block8: {
            if (!($completion instanceof getCAPIConfigFromPipelineConfig.1)) ** GOTO lbl-1000
            var13_4 = $completion;
            if ((var13_4.label & -2147483648) != 0) {
                var13_4.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    /* synthetic */ Object result;
                    final /* synthetic */ PipelineManager this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.getCAPIConfigFromPipelineConfig(null, null, (Continuation<? super MetaCAPIConfig>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var14_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $this$firstOrNull$iv = pipelineConfig.getDestinationConfig();
                    $i$f$firstOrNull = false;
                    for (T element$iv : $this$firstOrNull$iv) {
                        it = (DestinationConfig)element$iv;
                        $i$a$-firstOrNull-PipelineManager$getCAPIConfigFromPipelineConfig$destConfig$1 = false;
                        if (!Intrinsics.areEqual((Object)it.getType(), (Object)DataDestinationType.META_CONVERSIONS_API.toString())) continue;
                        v0 = element$iv;
                        ** GOTO lbl21
                    }
                    v0 = null;
lbl21:
                    // 2 sources

                    var5_16 = v0;
                    if (var5_16 == null) break;
                    it = var5_16;
                    $i$a$-let-PipelineManager$getCAPIConfigFromPipelineConfig$destConfig$2 = false;
                    $continuation.label = 1;
                    v1 = this.dataDestinationManager.getDataDestinationConfig((String)tenantId, it.getId(), (Continuation<? super DataDestinationConfig>)$continuation);
                    if (v1 == var14_6) {
                        return var14_6;
                    }
                    ** GOTO lbl34
                }
                case 1: {
                    $i$a$-let-PipelineManager$getCAPIConfigFromPipelineConfig$destConfig$2 = false;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl34:
                    // 2 sources

                    v2 = (DataDestinationConfig)v1;
                    break block8;
                }
            }
            v2 = null;
        }
        return (v3 /* !! */  = (destConfig = v2)) != null && (v3 /* !! */  = v3 /* !! */ .getCustomConfigs()) != null ? (MetaCAPIConfig)ConversionKt.readConfig((Map)v3 /* !! */ , (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class)) : null;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object mapConfigToDTO(PipelineConfig var1_1, List<DataSourceDTO> var2_2, List<DataDestinationDTO> var3_3, Continuation<? super PipelineDTO> $completion) {
        if (!($completion instanceof mapConfigToDTO.1)) ** GOTO lbl-1000
        var31_5 = $completion;
        if ((var31_5.label & -2147483648) != 0) {
            var31_5.label -= -2147483648;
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
                final /* synthetic */ PipelineManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineManager.access$mapConfigToDTO(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var40_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var7_8 = config.getProcessorConfig();
                var8_9 = var7_8.iterator();
                while (var8_9.hasNext()) {
                    var9_10 = var8_9.next();
                    it = (ProcessorConfig)var9_10;
                    $i$a$-find-PipelineManager$mapConfigToDTO$eventFilterProcessorConfig$1 = false;
                    if (!Intrinsics.areEqual((Object)it.getName(), (Object)"P-PipelineServiceEventFilterProcessor")) continue;
                    v0 = var9_10;
                    ** GOTO lbl22
                }
                v0 = null;
lbl22:
                // 2 sources

                eventFilterProcessorConfig = v0;
                blockedEventTypes = eventFilterProcessorConfig != null && (var7_8 = eventFilterProcessorConfig.getCustomConfigs()) != null && (var8_9 = (EventFilterProcessorConfig)ConversionKt.readConfig((Map)var7_8, (String)EventFilterProcessorConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(EventFilterProcessorConfig.class))) != null ? var8_9.getBlockedEventTypes() : null;
                dataFilterDTO = blockedEventTypes == null ? new DataFilterDTO(false, CollectionsKt.emptyList()) : new DataFilterDTO(false, blockedEventTypes);
                $this$mapNotNull$iv = config.getDestinationConfig();
                $i$f$mapNotNull = false;
                $i$a$-find-PipelineManager$mapConfigToDTO$eventFilterProcessorConfig$1 = $this$mapNotNull$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$mapNotNullTo = false;
                $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                $i$f$forEach = false;
                var16_21 = $this$forEach$iv$iv$iv.iterator();
                while (var16_21.hasNext()) {
                    element$iv$iv = element$iv$iv$iv = var16_21.next();
                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                    destConfig = (DestinationConfig)element$iv$iv;
                    $i$a$-mapNotNull-PipelineManager$mapConfigToDTO$pipelineDestinationFilterDTOs$1 = false;
                    filter = (PipelineDestinationEventFilterConfigs)ConversionKt.readConfig((Map)destConfig.getCustomConfigs(), (String)PipelineDestinationEventFilterConfigs.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(PipelineDestinationEventFilterConfigs.class));
                    pipelineDestinationFilterId = "pipelineDestinationFilter:" + config.getId() + ":" + destConfig.getId();
                    if ((filter != null ? new PipelineDestinationFilterDTO(pipelineDestinationFilterId, destConfig.getId(), ((Collection)filter.getPipelineDestinationBlockedEvents()).isEmpty() == false, filter.getPipelineDestinationBlockedEvents()) : null) == null) continue;
                    it$iv$iv = it$iv$iv;
                    $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                    destination$iv$iv.add(it$iv$iv);
                }
                pipelineDestinationFilterDTOs = CollectionsKt.toMutableList((Collection)((List)destination$iv$iv));
                v1 = config.getId();
                v2 = config.getName();
                if (v2 == null) {
                    v2 = "";
                }
                var28_31 = Intrinsics.areEqual((Object)config.getStatus(), (Object)PipelineStatus.ACTIVE.toString());
                var27_32 = v2;
                var26_33 = v1;
                $continuation.L$0 = dataSources;
                $continuation.L$1 = dataDestinations;
                $continuation.L$2 = dataFilterDTO;
                $continuation.L$3 = pipelineDestinationFilterDTOs;
                $continuation.L$4 = var26_33;
                $continuation.L$5 = var27_32;
                $continuation.Z$0 = var28_31;
                $continuation.label = 1;
                v3 = this.getPipelineType((PipelineConfig)config, (Continuation<? super PipelineType>)$continuation);
                if (v3 == var40_7) {
                    return var40_7;
                }
                ** GOTO lbl76
            }
            case 1: {
                var28_31 = $continuation.Z$0;
                var27_32 = (String)$continuation.L$5;
                var26_33 = (String)$continuation.L$4;
                pipelineDestinationFilterDTOs = (List)$continuation.L$3;
                dataFilterDTO = (DataFilterDTO)$continuation.L$2;
                dataDestinations = (List)$continuation.L$1;
                dataSources = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl76:
                // 2 sources

                var29_34 = v3;
                var32_35 = pipelineDestinationFilterDTOs;
                var33_36 = dataFilterDTO;
                var34_37 = var3_3;
                var35_38 = var2_2;
                var36_39 = (PipelineType)var29_34;
                var37_40 = var28_31;
                var38_41 = var27_32;
                var39_42 = var26_33;
                return new PipelineDTO(var39_42, var38_41, var37_40 != false, var36_39, var35_38, var34_37, var33_36, var32_35);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final boolean disconnectOrDeleteDataDestination$lambda$13(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    public static final /* synthetic */ Object access$updateCapiDestinationIfExist(PipelineManager $this, Tenant tenant, String metaPixelIdParam, String accessToken, String apiVersion, String businessId, Continuation $completion) {
        return $this.updateCapiDestinationIfExist(tenant, metaPixelIdParam, accessToken, apiVersion, businessId, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$updateCapiDestination(PipelineManager $this, String tenantId, String id, String metaDatasetId, String accessToken, String apiVersion, String businessId, DataDestinationDTO destination, Continuation $completion) {
        return $this.updateCapiDestination(tenantId, id, metaDatasetId, accessToken, apiVersion, businessId, destination, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getPipelineType(PipelineManager $this, PipelineConfig config, Continuation $completion) {
        return $this.getPipelineType(config, (Continuation<? super PipelineType>)$completion);
    }

    public static final /* synthetic */ Object access$mapConfigToDTO(PipelineManager $this, PipelineConfig config, List dataSources, List dataDestinations, Continuation $completion) {
        return $this.mapConfigToDTO(config, dataSources, dataDestinations, (Continuation<? super PipelineDTO>)$completion);
    }
}

