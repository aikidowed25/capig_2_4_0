/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.exceptions.GraphAPIException
 *  com.facebook.business.cloudbridge.commons.web.WebUtils
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.fasterxml.jackson.core.JsonParser$Feature
 *  com.fasterxml.jackson.core.type.TypeReference
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  com.meta.business.cloudbridge.util.GraphVersionKt
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.openbridge;

import com.facebook.business.cloudbridge.commons.exceptions.GraphAPIException;
import com.facebook.business.cloudbridge.commons.web.WebUtils;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientImpl;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientImplKt;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeConfig;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeUtil;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.meta.business.cloudbridge.util.GraphVersionKt;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 X2\u00020\u0001:\u0001XB9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u009c\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001b\u001a\u00020\u00102\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0096@\u00a2\u0006\u0002\u0010 J\u00ae\u0001\u0010!\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\u0010%\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001b\u001a\u00020\u00102\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u0082@\u00a2\u0006\u0002\u0010'J.\u0010(\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0082@\u00a2\u0006\u0002\u0010*J.\u0010+\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0082@\u00a2\u0006\u0002\u0010*J\u0012\u0010-\u001a\u0004\u0018\u00010\u00072\u0006\u0010.\u001a\u00020\u0007H\u0002J,\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u00132\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u0013H\u0002J$\u00102\u001a\b\u0012\u0004\u0012\u0002000\u00132\u0006\u0010\"\u001a\u00020\u00072\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u0013H\u0002J(\u00103\u001a\u00020\u00072\f\u00104\u001a\b\u0012\u0004\u0012\u000206052\u0006\u0010\"\u001a\u00020\u00072\b\b\u0002\u00107\u001a\u00020\u0007H\u0002JD\u00108\u001a\b\u0012\u0004\u0012\u0002000\u00132\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u000e\b\u0002\u00109\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0082@\u00a2\u0006\u0002\u0010:J,\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070<2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H\u0082@\u00a2\u0006\u0002\u0010=J\u0014\u0010>\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u0002J(\u0010?\u001a\u0004\u0018\u0001002\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010@J8\u0010A\u001a\u0004\u0018\u0001002\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\b\u0010B\u001a\u0004\u0018\u00010C2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0096@\u00a2\u0006\u0002\u0010DJ\u001e\u0010E\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010=J.\u0010G\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010*J&\u0010H\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010@J^\u0010I\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0096@\u00a2\u0006\u0002\u0010JJL\u0010K\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u0007H\u0096@\u00a2\u0006\u0002\u0010LJt\u0010M\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010NJ\u0088\u0001\u0010O\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\u0010%\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001b\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010PJD\u0010Q\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\b\u0010&\u001a\u0004\u0018\u00010\u0007H\u0096@\u00a2\u0006\u0002\u0010RJ\"\u0010S\u001a\u0002HT\"\u0006\b\u0000\u0010T\u0018\u0001*\u00020U2\u0006\u0010V\u001a\u00020\u0007H\u0082\b\u00a2\u0006\u0002\u0010WR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006Y"}, d2={"Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientImpl;", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "graphApiBaseUrl", "", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;Ljava/lang/String;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "bulkOnboardOrUpdateOpenBridge", "", "tenantId", "pixelIds", "", "businessId", "apiVersion", "accessToken", "endpoint", "owningInstanceId", "instanceVersion", "instanceType", "isSgw", "destinationIds", "sgwPixelId", "cdnDomain", "fromMeta", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOpenBridge", "pixelId", "destinationId", "hostBusinessId", "partnerName", "fallbackDomain", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMbeForPixel", "fbeExternalId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteOpenBridge", "openBridgeId", "extractVersion", "versionString", "findConfigForDestination", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeConfig;", "openBridgeConfigs", "findConfigForPixel", "generateMessageInTelemetry", "response", "Lio/vertx/ext/web/client/HttpResponse;", "Lio/vertx/core/buffer/Buffer;", "requestPayload", "getAllOpenBridgeForBusiness", "additionalFields", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCapiConfig", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstanceVersionNum", "getOpenBridgeForDestination", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOpenBridgeForPixel", "metaCAPIConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offboardAllOpenBridgeForTenant", "matchingInstanceId", "offboardOpenBridgeForDestination", "offboardOpenBridgeForPixel", "onboardOpenBridgeForDestination", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onboardOpenBridgeForPixel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onboardOpenBridgeForSGWPixel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOpenBridgeById", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOpenBridgeForPixel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readValue", "T", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "s", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/lang/String;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.common.openbridge-client.jar-java17"})
@SourceDebugExtension(value={"SMAP\nOpenBridgeClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenBridgeClientImpl.kt\ncom/facebook/business/cloudbridge/openbridge/OpenBridgeClientImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 json.kt\nio/vertx/kotlin/core/json/JsonKt\n*L\n1#1,1093:1\n673#1:1102\n1863#2,2:1094\n1863#2,2:1096\n774#2:1103\n865#2,2:1104\n774#2:1106\n865#2,2:1107\n774#2:1109\n865#2,2:1110\n1863#2,2:1112\n1863#2,2:1114\n1863#2,2:1116\n1863#2,2:1118\n62#3:1098\n62#3:1099\n62#3:1100\n62#3:1101\n*S KotlinDebug\n*F\n+ 1 OpenBridgeClientImpl.kt\ncom/facebook/business/cloudbridge/openbridge/OpenBridgeClientImpl\n*L\n786#1:1102\n84#1:1094,2\n148#1:1096,2\n816#1:1103\n816#1:1104,2\n824#1:1106\n824#1:1107,2\n833#1:1109\n833#1:1110,2\n836#1:1112,2\n929#1:1114,2\n987#1:1116,2\n1051#1:1118,2\n309#1:1098\n414#1:1099\n511#1:1100\n634#1:1101\n*E\n"})
public final class OpenBridgeClientImpl
implements OpenBridgeClient {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final TenantAwareConfigDao configDao;
    @NotNull
    private final String graphApiBaseUrl;
    @NotNull
    private final DataDestinationDbDao dataDestinationDbDao;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    public static final String BUSINESS_ID = "businessId";
    @NotNull
    public static final String API_VERSION = "apiVersion";
    @NotNull
    public static final String ACCESS_TOKEN = "accessToken";
    @NotNull
    public static final String FBE_EXTERNAL_ID = "fbeExternalId";
    public static final int DEFAULT_PAGE_SIZE = 1000;
    @NotNull
    public static final String GRAPH_API_RESPONSE_DATA_KEY = "data";
    @NotNull
    public static final String GRAPH_API_RESPONSE_PAGING_KEY = "paging";
    @NotNull
    public static final String GRAPH_API_RESPONSE_NEXT_KEY = "next";
    @NotNull
    public static final String GRAPH_API_REQUEST_FIELDS_KEY = "fields";
    @NotNull
    public static final String GRAPH_API_REQUEST_ACCESS_TOKEN_KEY = "access_token";
    @NotNull
    public static final String GRAPH_API_REQUEST_LIMIT_KEY = "limit";
    @NotNull
    public static final String GRAPH_API_RESPONSE_ERROR_KEY = "error";
    @NotNull
    public static final String GRAPH_API_RESPONSE_FBTRACE_ID_KEY = "fbtrace_id";

    @Inject
    public OpenBridgeClientImpl(@NotNull WebClient webClient, @NotNull TenantAwareConfigDao configDao, @Named(value="graph api base url") @NotNull String graphApiBaseUrl, @NotNull DataDestinationDbDao dataDestinationDbDao, @NotNull InfraTelemetryPublisher telemetryLogger, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)graphApiBaseUrl, (String)"graphApiBaseUrl");
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.webClient = webClient;
        this.configDao = configDao;
        this.graphApiBaseUrl = graphApiBaseUrl;
        this.dataDestinationDbDao = dataDestinationDbDao;
        this.telemetryLogger = telemetryLogger;
        this.clusterMetadata = clusterMetadata;
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object onboardOpenBridgeForSGWPixel(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @Nullable String var5_5, @Nullable String var6_6, @Nullable String var7_7, @NotNull String var8_8, @NotNull String var9_9, @NotNull String var10_10, @NotNull String var11_11, boolean var12_12, @NotNull Continuation<? super Boolean> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 11[WHILELOOP]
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
    @Override
    @Nullable
    public Object onboardOpenBridgeForPixel(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @Nullable String var5_5, @Nullable String var6_6, @Nullable String var7_7, @NotNull Continuation<? super Boolean> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 12[WHILELOOP]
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
    @Override
    @Nullable
    public Object onboardOpenBridgeForDestination(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull String var5_5, @Nullable String var6_6, @Nullable String var7_7, @Nullable String var8_8, @Nullable String var9_9, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof onboardOpenBridgeForDestination.1)) ** GOTO lbl-1000
        var22_11 = $completion;
        if ((var22_11.label & -2147483648) != 0) {
            var22_11.label -= -2147483648;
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
                final /* synthetic */ OpenBridgeClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.onboardOpenBridgeForDestination(null, null, null, null, null, null, null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var23_13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = destinationId;
                $continuation.L$4 = endpoint;
                $continuation.L$5 = owningInstanceId;
                $continuation.L$6 = instanceVersion;
                $continuation.L$7 = instanceType;
                $continuation.L$8 = fallbackDomain;
                $continuation.L$9 = sgwPixelId;
                $continuation.label = 1;
                v0 = this.getCapiConfig(tenantId, pixelId, (Continuation<? super Map<String, String>>)$continuation);
                if (v0 == var23_13) {
                    return var23_13;
                }
                ** GOTO lbl40
            }
            case 1: {
                sgwPixelId = (String)$continuation.L$9;
                fallbackDomain = (String)$continuation.L$8;
                instanceType = (String)$continuation.L$7;
                instanceVersion = (String)$continuation.L$6;
                owningInstanceId = (String)$continuation.L$5;
                endpoint = (String)$continuation.L$4;
                destinationId = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl40:
                // 2 sources

                capiConfig = (Map)v0;
                v1 = capiConfig.get("businessId");
                Intrinsics.checkNotNull(v1);
                businessId = (String)v1;
                v2 = capiConfig.get("apiVersion");
                Intrinsics.checkNotNull(v2);
                apiVersion = (String)v2;
                v3 = capiConfig.get("accessToken");
                Intrinsics.checkNotNull(v3);
                accessToken = (String)v3;
                existingOpenBridge = null;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = destinationId;
                $continuation.L$4 = endpoint;
                $continuation.L$5 = owningInstanceId;
                $continuation.L$6 = instanceVersion;
                $continuation.L$7 = instanceType;
                $continuation.L$8 = fallbackDomain;
                $continuation.L$9 = sgwPixelId;
                $continuation.L$10 = businessId;
                $continuation.L$11 = apiVersion;
                $continuation.L$12 = accessToken;
                $continuation.label = 2;
                v4 = this.getOpenBridgeForDestination(tenantId, pixelId, destinationId, (Continuation<? super OpenBridgeConfig>)$continuation);
                ** if (v4 != var23_13) goto lbl70
lbl69:
                // 1 sources

                return var23_13;
lbl70:
                // 1 sources

                ** GOTO lbl90
            }
            case 2: {
                existingOpenBridge = null;
                accessToken = (String)$continuation.L$12;
                apiVersion = (String)$continuation.L$11;
                businessId = (String)$continuation.L$10;
                sgwPixelId = (String)$continuation.L$9;
                fallbackDomain = (String)$continuation.L$8;
                instanceType = (String)$continuation.L$7;
                instanceVersion = (String)$continuation.L$6;
                owningInstanceId = (String)$continuation.L$5;
                endpoint = (String)$continuation.L$4;
                destinationId = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl90:
                    // 2 sources

                    existingOpenBridge = (OpenBridgeConfig)v4;
                }
                catch (Exception e) {
                    OpenBridgeClientImplKt.access$getLogger$p().error((Throwable)e, (Function0)new Function0<Object>(tenantId, pixelId){
                        final /* synthetic */ String $tenantId;
                        final /* synthetic */ String $pixelId;
                        {
                            this.$tenantId = $tenantId;
                            this.$pixelId = $pixelId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to get existing openbridge when create for destination for tenant " + this.$tenantId + ", pixel " + this.$pixelId + ".";
                        }
                    });
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = destinationId;
                $continuation.L$4 = endpoint;
                $continuation.L$5 = owningInstanceId;
                $continuation.L$6 = instanceVersion;
                $continuation.L$7 = instanceType;
                $continuation.L$8 = fallbackDomain;
                $continuation.L$9 = sgwPixelId;
                $continuation.L$10 = businessId;
                $continuation.L$11 = apiVersion;
                $continuation.L$12 = accessToken;
                $continuation.L$13 = existingOpenBridge;
                $continuation.label = 3;
                v5 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v5 == var23_13) {
                    return var23_13;
                }
                ** GOTO lbl130
            }
            case 3: {
                existingOpenBridge = (OpenBridgeConfig)$continuation.L$13;
                accessToken = (String)$continuation.L$12;
                apiVersion = (String)$continuation.L$11;
                businessId = (String)$continuation.L$10;
                sgwPixelId = (String)$continuation.L$9;
                fallbackDomain = (String)$continuation.L$8;
                instanceType = (String)$continuation.L$7;
                instanceVersion = (String)$continuation.L$6;
                owningInstanceId = (String)$continuation.L$5;
                endpoint = (String)$continuation.L$4;
                destinationId = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl130:
                // 2 sources

                partnerData = (PartnerConfig)v5;
                if (existingOpenBridge != null) break;
                var17_21 = partnerData.getMetaBusinessId();
                var18_23 = partnerData.getPartnerName();
                var19_25 = partnerData.getSignalsGatewayTermsAccepted();
                v6 = var19_25 != false;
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
                $continuation.label = 4;
                v7 = OpenBridgeClientImpl.createOpenBridge$default(this, tenantId, businessId, pixelId, destinationId, apiVersion, accessToken, endpoint, var17_21, owningInstanceId, instanceVersion, instanceType, var18_23, fallbackDomain, v6, sgwPixelId, null, null, (Continuation)$continuation, 98304, null);
                if (v7 == var23_13) {
                    return var23_13;
                }
                ** GOTO lbl186
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
                ** GOTO lbl186
            }
        }
        var17_22 = existingOpenBridge.getId();
        var18_24 = partnerData.getMetaBusinessId();
        var19_26 = partnerData.getPartnerName();
        var20_27 = partnerData.getSignalsGatewayTermsAccepted();
        v8 = var20_27 != false;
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
        $continuation.label = 5;
        v9 = this.updateOpenBridgeById(var1_1, var17_22, var2_2, var3_3, apiVersion, accessToken, endpoint, var18_24, owningInstanceId, instanceVersion, instanceType, var19_26, fallbackDomain, v8, (Continuation<? super Boolean>)$continuation);
        if (v9 == var23_13) {
            return var23_13;
        }
        ** GOTO lbl186
        {
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl186:
                // 4 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object bulkOnboardOrUpdateOpenBridge(@NotNull String var1_1, @NotNull List<String> var2_2, @Nullable String var3_3, @Nullable String var4_4, @Nullable String var5_5, @NotNull String var6_6, @NotNull String var7_7, @Nullable String var8_8, @Nullable String var9_9, boolean var10_10, @Nullable List<String> var11_11, @Nullable String var12_12, @Nullable String var13_13, @Nullable Boolean var14_14, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof bulkOnboardOrUpdateOpenBridge.1)) ** GOTO lbl-1000
        var27_16 = $completion;
        if ((var27_16.label & -2147483648) != 0) {
            var27_16.label -= -2147483648;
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
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ OpenBridgeClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.bulkOnboardOrUpdateOpenBridge(null, null, null, null, null, null, null, null, null, false, null, null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var28_18 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (StringsKt.isBlank((CharSequence)endpoint) || StringsKt.isBlank((CharSequence)owningInstanceId)) {
                    throw new IllegalArgumentException("endpoint and owningInstanceId can't be null or blank.");
                }
                apiVersionVar = apiVersion;
                accessTokenVar = accessToken;
                businessIdVar = businessId;
                if (apiVersion != null && accessToken != null && businessId != null) ** GOTO lbl60
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelIds;
                $continuation.L$3 = endpoint;
                $continuation.L$4 = owningInstanceId;
                $continuation.L$5 = instanceVersion;
                $continuation.L$6 = instanceType;
                $continuation.L$7 = destinationIds;
                $continuation.L$8 = sgwPixelId;
                $continuation.L$9 = cdnDomain;
                $continuation.L$10 = fromMeta;
                $continuation.Z$0 = isSgw;
                $continuation.label = 1;
                v0 = this.getCapiConfig(tenantId, (String)pixelIds.get(0), (Continuation<? super Map<String, String>>)$continuation);
                if (v0 == var28_18) {
                    return var28_18;
                }
                ** GOTO lbl50
            }
            case 1: {
                isSgw = $continuation.Z$0;
                fromMeta = (Boolean)$continuation.L$10;
                cdnDomain = (String)$continuation.L$9;
                sgwPixelId = (String)$continuation.L$8;
                destinationIds = (List)$continuation.L$7;
                instanceType = (String)$continuation.L$6;
                instanceVersion = (String)$continuation.L$5;
                owningInstanceId = (String)$continuation.L$4;
                endpoint = (String)$continuation.L$3;
                pixelIds = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl50:
                // 2 sources

                capiConfig = (Map)v0;
                v1 = capiConfig.get("apiVersion");
                Intrinsics.checkNotNull(v1);
                apiVersionVar = (String)v1;
                v2 = capiConfig.get("accessToken");
                Intrinsics.checkNotNull(v2);
                accessTokenVar = (String)v2;
                v3 = capiConfig.get("businessId");
                Intrinsics.checkNotNull(v3);
                businessIdVar = (String)v3;
lbl60:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelIds;
                $continuation.L$3 = endpoint;
                $continuation.L$4 = owningInstanceId;
                $continuation.L$5 = instanceVersion;
                $continuation.L$6 = instanceType;
                $continuation.L$7 = destinationIds;
                $continuation.L$8 = sgwPixelId;
                $continuation.L$9 = cdnDomain;
                $continuation.L$10 = fromMeta;
                $continuation.L$11 = apiVersionVar;
                $continuation.L$12 = accessTokenVar;
                $continuation.L$13 = businessIdVar;
                $continuation.Z$0 = isSgw;
                $continuation.label = 2;
                v4 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v4 == var28_18) {
                    return var28_18;
                }
                ** GOTO lbl98
            }
            case 2: {
                isSgw = $continuation.Z$0;
                businessIdVar = (String)$continuation.L$13;
                accessTokenVar = (String)$continuation.L$12;
                apiVersionVar = (String)$continuation.L$11;
                fromMeta = (Boolean)$continuation.L$10;
                cdnDomain = (String)$continuation.L$9;
                sgwPixelId = (String)$continuation.L$8;
                destinationIds = (List)$continuation.L$7;
                instanceType = (String)$continuation.L$6;
                instanceVersion = (String)$continuation.L$5;
                owningInstanceId = (String)$continuation.L$4;
                endpoint = (String)$continuation.L$3;
                pixelIds = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl98:
                // 2 sources

                partnerData = (PartnerConfig)v4;
                instanceVersionNum = this.getInstanceVersionNum(instanceVersion);
                var22_24 = new Pair[]{TuplesKt.to((Object)"access_token", (Object)accessTokenVar), TuplesKt.to((Object)"pixel_ids", (Object)pixelIds), TuplesKt.to((Object)"endpoint", (Object)(StringsKt.startsWith$default((String)endpoint, (String)"https://", (boolean)false, (int)2, null) != false ? endpoint : "https://" + endpoint)), TuplesKt.to((Object)"active", (Object)Boxing.boxBoolean((boolean)true)), TuplesKt.to((Object)"instance_id", (Object)owningInstanceId), TuplesKt.to((Object)"business_id", (Object)businessIdVar), TuplesKt.to((Object)"instance_version", (Object)instanceVersionNum), TuplesKt.to((Object)"cloud_provider", (Object)instanceType), TuplesKt.to((Object)"partner_name", (Object)partnerData.getPartnerName()), TuplesKt.to((Object)"is_sgw_instance", (Object)Boxing.boxBoolean((boolean)(isSgw != false))), TuplesKt.to((Object)"is_sgw_pixel_from_meta_pixel", (Object)fromMeta), TuplesKt.to((Object)"sgw_instance_url", (Object)OpenBridgeUtil.INSTANCE.formatURL(cdnDomain)), TuplesKt.to((Object)"sgw_pixel_id", (Object)sgwPixelId), TuplesKt.to((Object)"sgw_account_id", (Object)tenantId)};
                parameters = MapsKt.mutableMapOf((Pair[])var22_24);
                if (destinationIds != null) {
                    parameters.put("destination_ids", destinationIds);
                }
                $i$f$json = false;
                $i$a$-json-OpenBridgeClientImpl$bulkOnboardOrUpdateOpenBridge$body$1 = false;
                body = parameters;
                var24_30 = this.webClient.postAbs(this.graphApiBaseUrl + "/" + apiVersionVar + "/openbridge_configurations_bulk_creation").sendJson((Object)body);
                Intrinsics.checkNotNullExpressionValue((Object)var24_30, (String)"sendJson(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = pixelIds;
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
                v5 = VertxCoroutineKt.coAwait((Future)var24_30, (Continuation)$continuation);
                if (v5 == var28_18) {
                    return var28_18;
                }
                ** GOTO lbl136
            }
            case 3: {
                pixelIds = (List)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl136:
                // 2 sources

                response = (HttpResponse)v5;
                sessionId = String.valueOf(Clock.systemUTC().millis());
                pixelIdsString = CollectionsKt.joinToString$default((Iterable)pixelIds, (CharSequence)", ", null, null, (int)0, null, null, (int)62, null);
                $continuation.L$0 = response;
                $continuation.L$1 = null;
                $continuation.label = 4;
                v6 = this.telemetryLogger.log(new InfraEvent(sessionId, "bulkCreateOpenBridge", String.valueOf(response.statusCode()), "PixelIdList: " + pixelIdsString), (Continuation)$continuation);
                if (v6 == var28_18) {
                    return var28_18;
                }
                ** GOTO lbl150
            }
            case 4: {
                response = (HttpResponse)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl150:
                // 2 sources

                if (!WebUtils.INSTANCE.isSuccessResponse(response.statusCode())) {
                    throw new GraphAPIException(StringsKt.trimIndent((String)("\n          Failed to make request to bulk create openbridge.\n          Status code: " + response.statusCode() + " .\n          Status message: " + response.statusMessage() + " .\n          Error message: " + response.body() + " .\n          ")));
                }
                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String extractVersion(String versionString) {
        Regex regex = new Regex("^(\\d+\\.\\d+\\.\\d+)");
        MatchResult matchResult = Regex.find$default((Regex)regex, (CharSequence)versionString, (int)0, (int)2, null);
        return matchResult != null ? matchResult.getValue() : null;
    }

    /*
     * Unable to fully structure code
     */
    private final Object createOpenBridge(String var1_1, String var2_2, String var3_3, String var4_4, String var5_5, String var6_6, String var7_7, String var8_8, String var9_9, String var10_10, String var11_11, String var12_12, String var13_13, boolean var14_14, String var15_15, Boolean var16_16, String var17_17, Continuation<? super Boolean> $completion) {
        block17: {
            if (!($completion instanceof createOpenBridge.1)) ** GOTO lbl-1000
            var28_19 = $completion;
            if ((var28_19.label & -2147483648) != 0) {
                var28_19.label -= -2147483648;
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
                    final /* synthetic */ OpenBridgeClientImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return OpenBridgeClientImpl.access$createOpenBridge(this.this$0, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var29_21 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    if (StringsKt.isBlank((CharSequence)endpoint) || StringsKt.isBlank((CharSequence)((CharSequence)owningInstanceId))) {
                        throw new IllegalArgumentException("endpoint and owningInstanceId can't be null or blank.");
                    }
                    instanceVersionNum = this.getInstanceVersionNum((String)instanceVersion);
                    var21_23 = new Pair[14];
                    var21_23[0] = TuplesKt.to((Object)"access_token", (Object)accessToken);
                    var21_23[1] = TuplesKt.to((Object)"pixel_id", (Object)pixelId);
                    v0 = OpenBridgeUtil.INSTANCE.formatURL(endpoint);
                    Intrinsics.checkNotNull((Object)v0);
                    var21_23[2] = TuplesKt.to((Object)"endpoint", (Object)v0);
                    var21_23[3] = TuplesKt.to((Object)"active", (Object)Boxing.boxBoolean((boolean)true));
                    var21_23[4] = TuplesKt.to((Object)"host_business_id", (Object)hostBusinessId);
                    var21_23[5] = TuplesKt.to((Object)"instance_id", (Object)owningInstanceId);
                    var21_23[6] = TuplesKt.to((Object)"instance_version", (Object)instanceVersionNum);
                    var21_23[7] = TuplesKt.to((Object)"cloud_provider", (Object)instanceType);
                    var21_23[8] = TuplesKt.to((Object)"is_sgw_instance", (Object)Boxing.boxBoolean((boolean)(isSgw != false)));
                    var21_23[9] = TuplesKt.to((Object)"partner_name", (Object)partnerName);
                    var21_23[10] = TuplesKt.to((Object)"is_sgw_pixel_from_meta_pixel", (Object)fromMeta);
                    var21_23[11] = TuplesKt.to((Object)"sgw_instance_url", (Object)OpenBridgeUtil.INSTANCE.formatURL((String)cdnDomain));
                    var21_23[12] = TuplesKt.to((Object)"sgw_pixel_id", (Object)sgwPixelId);
                    var21_23[13] = TuplesKt.to((Object)"sgw_account_id", (Object)tenantId);
                    parameters = MapsKt.mutableMapOf((Pair[])var21_23);
                    fallbackEndpoint = OpenBridgeUtil.INSTANCE.formatURL((String)fallbackDomain);
                    if (fallbackEndpoint == null) break block17;
                    if (!(((CharSequence)fallbackEndpoint).length() == 0)) break;
                    sessionId = String.valueOf(Clock.systemUTC().millis());
                    $continuation.L$0 = this;
                    $continuation.L$1 = businessId;
                    $continuation.L$2 = pixelId;
                    $continuation.L$3 = destinationId;
                    $continuation.L$4 = apiVersion;
                    $continuation.L$5 = endpoint;
                    $continuation.L$6 = parameters;
                    $continuation.label = 1;
                    v1 = this.telemetryLogger.log(new InfraEvent((String)sessionId, "createOpenBridge", "error", "FallbackDomain is empty for pixel " + pixelId + " on instance " + (String)owningInstanceId), (Continuation)$continuation);
                    if (v1 == var29_21) {
                        return var29_21;
                    }
                    ** GOTO lbl59
                }
                case 1: {
                    parameters = (Map)$continuation.L$6;
                    endpoint = (String)$continuation.L$5;
                    apiVersion = (String)$continuation.L$4;
                    destinationId = (String)$continuation.L$3;
                    pixelId = (String)$continuation.L$2;
                    businessId = (String)$continuation.L$1;
                    this = (OpenBridgeClientImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl59:
                    // 2 sources

                    parameters.put("fallback_domain", OpenBridgeUtil.INSTANCE.formatURL(endpoint));
                    break block17;
                }
            }
            parameters.put("fallback_domain", fallbackEndpoint);
        }
        if (!((sessionId = (CharSequence)destinationId) == null || sessionId.length() == 0)) {
            parameters.put("destination_id", destinationId);
        }
        $i$f$json = false;
        $i$a$-json-OpenBridgeClientImpl$createOpenBridge$body$1 = false;
        body = parameters;
        var24_30 = this.webClient.postAbs(this.graphApiBaseUrl + "/" + apiVersion + "/" + businessId + "/openbridge_configurations").sendJson((Object)body);
        Intrinsics.checkNotNullExpressionValue((Object)var24_30, (String)"sendJson(...)");
        $continuation.L$0 = this;
        $continuation.L$1 = businessId;
        $continuation.L$2 = pixelId;
        $continuation.L$3 = parameters;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.label = 2;
        v2 = VertxCoroutineKt.coAwait((Future)var24_30, (Continuation)$continuation);
        if (v2 == var29_21) {
            return var29_21;
        }
        ** GOTO lbl94
        {
            case 2: {
                parameters = (Map)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                businessId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl94:
                // 2 sources

                response = (HttpResponse)v2;
                parametersForTelemetry = MapsKt.toMutableMap((Map)parameters);
                parametersForTelemetry.remove("access_token");
                Intrinsics.checkNotNull((Object)response);
                message = this.generateMessageInTelemetry((HttpResponse<Buffer>)response, pixelId, parametersForTelemetry.toString());
                sessionId = String.valueOf(Clock.systemUTC().millis());
                $continuation.L$0 = businessId;
                $continuation.L$1 = pixelId;
                $continuation.L$2 = response;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v3 = this.telemetryLogger.log(new InfraEvent(sessionId, "createOpenBridge", String.valueOf(response.statusCode()), message), (Continuation)$continuation);
                ** if (v3 != var29_21) goto lbl111
lbl110:
                // 1 sources

                return var29_21;
lbl111:
                // 1 sources

                ** GOTO lbl123
            }
            case 3: {
                response = (HttpResponse)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                businessId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
                }
                catch (Exception e) {
                    OpenBridgeClientImplKt.access$getLogger$p().error((Throwable)e, (Function0)createOpenBridge.2.INSTANCE);
                }
lbl123:
                // 3 sources

                if (!WebUtils.INSTANCE.isSuccessResponse(response.statusCode())) {
                    throw new GraphAPIException(StringsKt.trimIndent((String)("\n          Failed to create openbridge for business " + businessId + " and pixel " + pixelId + ".\n          Status code: " + response.statusCode() + " .\n          Status message: " + response.statusMessage() + " .\n          Error message: " + response.body() + " .\n          ")));
                }
                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object createOpenBridge$default(OpenBridgeClientImpl openBridgeClientImpl, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, boolean bl, String string14, Boolean bl2, String string15, Continuation continuation, int n, Object object) {
        if ((n & 0x4000) != 0) {
            string14 = null;
        }
        if ((n & 0x8000) != 0) {
            bl2 = null;
        }
        if ((n & 0x10000) != 0) {
            string15 = null;
        }
        return openBridgeClientImpl.createOpenBridge(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, bl, string14, bl2, string15, (Continuation<? super Boolean>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateOpenBridgeById(String var1_1, String var2_2, String var3_3, String var4_4, String var5_5, String var6_6, String var7_7, String var8_8, String var9_9, String var10_10, String var11_11, String var12_12, String var13_13, boolean var14_14, Continuation<? super Boolean> $completion) {
        block16: {
            if (!($completion instanceof updateOpenBridgeById.1)) ** GOTO lbl-1000
            var25_16 = $completion;
            if ((var25_16.label & -2147483648) != 0) {
                var25_16.label -= -2147483648;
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
                    final /* synthetic */ OpenBridgeClientImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return OpenBridgeClientImpl.access$updateOpenBridgeById(this.this$0, null, null, null, null, null, null, null, null, null, null, null, null, null, false, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var26_18 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    if (StringsKt.isBlank((CharSequence)endpoint) || StringsKt.isBlank((CharSequence)((CharSequence)owningInstanceId))) {
                        throw new IllegalArgumentException("endpoint and owningInstanceId can't be null or blank.");
                    }
                    instanceVersionNum = this.getInstanceVersionNum((String)instanceVersion);
                    var18_20 = new Pair[10];
                    var18_20[0] = TuplesKt.to((Object)"access_token", (Object)accessToken);
                    var18_20[1] = TuplesKt.to((Object)"pixel_id", (Object)pixelId);
                    v0 = OpenBridgeUtil.INSTANCE.formatURL(endpoint);
                    Intrinsics.checkNotNull((Object)v0);
                    var18_20[2] = TuplesKt.to((Object)"endpoint", (Object)v0);
                    var18_20[3] = TuplesKt.to((Object)"host_business_id", (Object)hostBusinessId);
                    var18_20[4] = TuplesKt.to((Object)"instance_id", (Object)owningInstanceId);
                    var18_20[5] = TuplesKt.to((Object)"instance_version", (Object)instanceVersionNum);
                    var18_20[6] = TuplesKt.to((Object)"cloud_provider", (Object)instanceType);
                    var18_20[7] = TuplesKt.to((Object)"is_sgw_instance", (Object)Boxing.boxBoolean((boolean)(isSgw != false)));
                    var18_20[8] = TuplesKt.to((Object)"partner_name", (Object)partnerName);
                    var18_20[9] = TuplesKt.to((Object)"sgw_account_id", (Object)tenantId);
                    parameters = MapsKt.mutableMapOf((Pair[])var18_20);
                    fallbackEndpoint = OpenBridgeUtil.INSTANCE.formatURL((String)fallbackDomain);
                    if (fallbackEndpoint == null) break block16;
                    if (!(((CharSequence)fallbackEndpoint).length() == 0)) break;
                    sessionId = String.valueOf(Clock.systemUTC().millis());
                    $continuation.L$0 = this;
                    $continuation.L$1 = openBridgeId;
                    $continuation.L$2 = pixelId;
                    $continuation.L$3 = destinationId;
                    $continuation.L$4 = apiVersion;
                    $continuation.L$5 = endpoint;
                    $continuation.L$6 = parameters;
                    $continuation.label = 1;
                    v1 = this.telemetryLogger.log(new InfraEvent(sessionId, "updateOpenBridge", "error", "FallbackDomain is empty for pixel " + pixelId + " on instance " + (String)owningInstanceId), (Continuation)$continuation);
                    if (v1 == var26_18) {
                        return var26_18;
                    }
                    ** GOTO lbl55
                }
                case 1: {
                    parameters = (Map)$continuation.L$6;
                    endpoint = (String)$continuation.L$5;
                    apiVersion = (String)$continuation.L$4;
                    destinationId = (String)$continuation.L$3;
                    pixelId = (String)$continuation.L$2;
                    openBridgeId = (String)$continuation.L$1;
                    this = (OpenBridgeClientImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl55:
                    // 2 sources

                    parameters.put("fallback_domain", OpenBridgeUtil.INSTANCE.formatURL(endpoint));
                    break block16;
                }
            }
            parameters.put("fallback_domain", fallbackEndpoint);
        }
        $i$f$json = false;
        $i$a$-json-OpenBridgeClientImpl$updateOpenBridgeById$body$1 = false;
        body = parameters;
        var21_27 = this.webClient.postAbs(this.graphApiBaseUrl + "/" + apiVersion + "/" + openBridgeId).sendJson((Object)body);
        Intrinsics.checkNotNullExpressionValue((Object)var21_27, (String)"sendJson(...)");
        $continuation.L$0 = this;
        $continuation.L$1 = pixelId;
        $continuation.L$2 = destinationId;
        $continuation.L$3 = parameters;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.label = 2;
        v2 = VertxCoroutineKt.coAwait((Future)var21_27, (Continuation)$continuation);
        if (v2 == var26_18) {
            return var26_18;
        }
        ** GOTO lbl87
        {
            case 2: {
                parameters = (Map)$continuation.L$3;
                destinationId = (String)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl87:
                // 2 sources

                response = (HttpResponse)v2;
                parametersForTelemetry = MapsKt.toMutableMap((Map)parameters);
                parametersForTelemetry.remove("access_token");
                Intrinsics.checkNotNull((Object)response);
                message = this.generateMessageInTelemetry((HttpResponse<Buffer>)response, pixelId, parametersForTelemetry.toString());
                sessionId = String.valueOf(Clock.systemUTC().millis());
                $continuation.L$0 = pixelId;
                $continuation.L$1 = destinationId;
                $continuation.L$2 = response;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v3 = this.telemetryLogger.log(new InfraEvent(sessionId, "updateOpenBridge", String.valueOf(response.statusCode()), message), (Continuation)$continuation);
                ** if (v3 != var26_18) goto lbl104
lbl103:
                // 1 sources

                return var26_18;
lbl104:
                // 1 sources

                ** GOTO lbl116
            }
            case 3: {
                response = (HttpResponse)$continuation.L$2;
                destinationId = (String)$continuation.L$1;
                pixelId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
                }
                catch (Exception e) {
                    OpenBridgeClientImplKt.access$getLogger$p().error((Throwable)e, (Function0)updateOpenBridgeById.2.INSTANCE);
                }
lbl116:
                // 3 sources

                if (!WebUtils.INSTANCE.isSuccessResponse(response.statusCode())) {
                    throw new GraphAPIException(StringsKt.trimIndent((String)("\n          Failed to update openbridge for pixel " + pixelId + ", destinationId " + destinationId + ".\n          Status code: " + response.statusCode() + " .\n          Status message: " + response.statusMessage() + " .\n          Error message: " + response.body() + " .\n          ")));
                }
                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String getInstanceVersionNum(String instanceVersion) {
        CharSequence charSequence = instanceVersion;
        return charSequence == null || charSequence.length() == 0 ? this.extractVersion(this.clusterMetadata.getAppVersion()) : this.extractVersion(instanceVersion);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object updateOpenBridgeForPixel(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @Nullable String var4_4, @Nullable String var5_5, @Nullable String var6_6, @NotNull Continuation<? super Boolean> $completion) {
        block30: {
            block31: {
                block29: {
                    if (!($completion instanceof updateOpenBridgeForPixel.1)) ** GOTO lbl-1000
                    var22_8 = $completion;
                    if ((var22_8.label & -2147483648) != 0) {
                        var22_8.label -= -2147483648;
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
                            /* synthetic */ Object result;
                            final /* synthetic */ OpenBridgeClientImpl this$0;
                            int label;
                            {
                                this.this$0 = this$0;
                                super($completion);
                            }

                            @Nullable
                            public final Object invokeSuspend(@NotNull Object $result) {
                                this.result = $result;
                                this.label |= Integer.MIN_VALUE;
                                return this.this$0.updateOpenBridgeForPixel(null, null, null, null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                            }
                        };
                    }
                    $result = $continuation.result;
                    var23_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch ($continuation.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            if (StringsKt.isBlank((CharSequence)matchingInstanceId)) {
                                throw new IllegalArgumentException("matchingInstanceId can't be blank.");
                            }
                            $continuation.L$0 = this;
                            $continuation.L$1 = tenantId;
                            $continuation.L$2 = pixelId;
                            $continuation.L$3 = matchingInstanceId;
                            $continuation.L$4 = owningInstanceId;
                            $continuation.L$5 = endpoint;
                            $continuation.L$6 = fallbackDomain;
                            $continuation.label = 1;
                            v0 = this.getCapiConfig(tenantId, pixelId, (Continuation<? super Map<String, String>>)$continuation);
                            if (v0 == var23_10) {
                                return var23_10;
                            }
                            ** GOTO lbl36
                        }
                        case 1: {
                            fallbackDomain = (String)$continuation.L$6;
                            endpoint = (String)$continuation.L$5;
                            owningInstanceId = (String)$continuation.L$4;
                            matchingInstanceId = (String)$continuation.L$3;
                            pixelId = (String)$continuation.L$2;
                            tenantId = (String)$continuation.L$1;
                            this = (OpenBridgeClientImpl)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl36:
                            // 2 sources

                            capiConfig = (Map)v0;
                            v1 = capiConfig.get("apiVersion");
                            Intrinsics.checkNotNull(v1);
                            apiVersion = (String)v1;
                            v2 = capiConfig.get("accessToken");
                            Intrinsics.checkNotNull(v2);
                            accessToken = (String)v2;
                            $continuation.L$0 = this;
                            $continuation.L$1 = tenantId;
                            $continuation.L$2 = pixelId;
                            $continuation.L$3 = matchingInstanceId;
                            $continuation.L$4 = owningInstanceId;
                            $continuation.L$5 = endpoint;
                            $continuation.L$6 = fallbackDomain;
                            $continuation.L$7 = apiVersion;
                            $continuation.L$8 = accessToken;
                            $continuation.label = 2;
                            v3 = OpenBridgeClient.DefaultImpls.getOpenBridgeForPixel$default(this, tenantId, pixelId, null, null, (Continuation)$continuation, 12, null);
                            if (v3 == var23_10) {
                                return var23_10;
                            }
                            ** GOTO lbl69
                        }
                        case 2: {
                            accessToken = (String)$continuation.L$8;
                            apiVersion = (String)$continuation.L$7;
                            fallbackDomain = (String)$continuation.L$6;
                            endpoint = (String)$continuation.L$5;
                            owningInstanceId = (String)$continuation.L$4;
                            matchingInstanceId = (String)$continuation.L$3;
                            pixelId = (String)$continuation.L$2;
                            tenantId = (String)$continuation.L$1;
                            this = (OpenBridgeClientImpl)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v3 = $result;
lbl69:
                            // 2 sources

                            v4 = (OpenBridgeConfig)v3;
                            if (v4 == null) {
                                throw new NotFoundSGException("No openbridge found for tenant " + tenantId + " and pixel " + pixelId + ".", null, 2, null);
                            }
                            currentOB = v4;
                            currentInstanceId = currentOB.getInstanceId();
                            if (!Intrinsics.areEqual((Object)currentInstanceId, (Object)matchingInstanceId)) {
                                throw new IllegalArgumentException("Instance " + matchingInstanceId + " is not allowed to update the openbridge with instance_id " + currentInstanceId + " for tenant " + tenantId + " and pixel " + pixelId + ".");
                            }
                            var14_16 = new Pair[]{TuplesKt.to((Object)"access_token", (Object)accessToken), TuplesKt.to((Object)"pixel_id", (Object)pixelId), TuplesKt.to((Object)"instance_version", (Object)this.getInstanceVersionNum(null))};
                            parameters = MapsKt.mutableMapOf((Pair[])var14_16);
                            if (owningInstanceId != null) {
                                parameters.put("instance_id", owningInstanceId);
                            }
                            if ((formattedEndpoint = OpenBridgeUtil.INSTANCE.formatURL(endpoint)) != null) {
                                if (!(((CharSequence)formattedEndpoint).length() == 0)) break;
                                sessionId = String.valueOf(Clock.systemUTC().millis());
                                v5 = owningInstanceId;
                                if (v5 == null) {
                                    v5 = matchingInstanceId;
                                }
                                $continuation.L$0 = this;
                                $continuation.L$1 = tenantId;
                                $continuation.L$2 = pixelId;
                                $continuation.L$3 = matchingInstanceId;
                                $continuation.L$4 = owningInstanceId;
                                $continuation.L$5 = fallbackDomain;
                                $continuation.L$6 = apiVersion;
                                $continuation.L$7 = currentOB;
                                $continuation.L$8 = parameters;
                                $continuation.L$9 = formattedEndpoint;
                                $continuation.label = 3;
                                v6 = this.telemetryLogger.log(new InfraEvent(sessionId, "updateOpenBridge", "error", "Endpoint is empty for pixel " + pixelId + " on instance " + v5), (Continuation)$continuation);
                                if (v6 == var23_10) {
                                    return var23_10;
                                }
                            }
                            break block29;
                        }
                        case 3: {
                            formattedEndpoint = (String)$continuation.L$9;
                            parameters = (Map)$continuation.L$8;
                            currentOB = (OpenBridgeConfig)$continuation.L$7;
                            apiVersion = (String)$continuation.L$6;
                            fallbackDomain = (String)$continuation.L$5;
                            owningInstanceId = (String)$continuation.L$4;
                            matchingInstanceId = (String)$continuation.L$3;
                            pixelId = (String)$continuation.L$2;
                            tenantId = (String)$continuation.L$1;
                            this = (OpenBridgeClientImpl)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v6 = $result;
                            break block29;
                        }
                    }
                    parameters.put("endpoint", formattedEndpoint);
                }
                if ((fallbackEndpoint = OpenBridgeUtil.INSTANCE.formatURL(fallbackDomain)) == null) break block30;
                if (!(((CharSequence)fallbackEndpoint).length() == 0)) break block31;
                sessionId = String.valueOf(Clock.systemUTC().millis());
                v7 = owningInstanceId;
                if (v7 == null) {
                    v7 = var3_3;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = apiVersion;
                $continuation.L$4 = currentOB;
                $continuation.L$5 = parameters;
                $continuation.L$6 = formattedEndpoint;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.L$9 = null;
                $continuation.label = 4;
                v8 = this.telemetryLogger.log(new InfraEvent(sessionId, "updateOpenBridge", "error", "FallbackDomain is empty for pixel " + pixelId + " on instance " + v7), (Continuation)$continuation);
                if (v8 == var23_10) {
                    return var23_10;
                }
                ** GOTO lbl150
                {
                    case 4: {
                        formattedEndpoint = (String)$continuation.L$6;
                        parameters = (Map)$continuation.L$5;
                        currentOB = (OpenBridgeConfig)$continuation.L$4;
                        apiVersion = (String)$continuation.L$3;
                        pixelId = (String)$continuation.L$2;
                        tenantId = (String)$continuation.L$1;
                        this = (OpenBridgeClientImpl)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v8 = $result;
lbl150:
                        // 2 sources

                        if ((v9 = formattedEndpoint) == null) {
                            v9 = "";
                        }
                        parameters.put("fallback_domain", v9);
                        break block30;
                    }
                }
            }
            parameters.put("fallback_domain", fallbackEndpoint);
        }
        $i$f$json = false;
        $i$a$-json-OpenBridgeClientImpl$updateOpenBridgeForPixel$body$1 = false;
        body = parameters;
        var18_24 = this.webClient.postAbs(this.graphApiBaseUrl + "/" + apiVersion + "/" + currentOB.getId()).sendJson((Object)body);
        Intrinsics.checkNotNullExpressionValue((Object)var18_24, (String)"sendJson(...)");
        $continuation.L$0 = this;
        $continuation.L$1 = tenantId;
        $continuation.L$2 = pixelId;
        $continuation.L$3 = parameters;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.L$7 = null;
        $continuation.L$8 = null;
        $continuation.L$9 = null;
        $continuation.label = 5;
        v10 = VertxCoroutineKt.coAwait((Future)var18_24, (Continuation)$continuation);
        if (v10 == var23_10) {
            return var23_10;
        }
        ** GOTO lbl188
        {
            case 5: {
                parameters = (Map)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl188:
                // 2 sources

                response = (HttpResponse)v10;
                parametersForTelemetry = MapsKt.toMutableMap((Map)parameters);
                parametersForTelemetry.remove("access_token");
                Intrinsics.checkNotNull((Object)response);
                message = this.generateMessageInTelemetry((HttpResponse<Buffer>)response, pixelId, parametersForTelemetry.toString());
                sessionId = String.valueOf(Clock.systemUTC().millis());
                $continuation.L$0 = tenantId;
                $continuation.L$1 = pixelId;
                $continuation.L$2 = response;
                $continuation.L$3 = null;
                $continuation.label = 6;
                v11 = this.telemetryLogger.log(new InfraEvent(sessionId, "updateOpenBridge", String.valueOf(response.statusCode()), message), (Continuation)$continuation);
                ** if (v11 != var23_10) goto lbl205
lbl204:
                // 1 sources

                return var23_10;
lbl205:
                // 1 sources

                ** GOTO lbl217
            }
            case 6: {
                response = (HttpResponse)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                tenantId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v11 = $result;
                }
                catch (Exception e) {
                    OpenBridgeClientImplKt.access$getLogger$p().error((Throwable)e, (Function0)updateOpenBridgeForPixel.2.INSTANCE);
                }
lbl217:
                // 3 sources

                if (!WebUtils.INSTANCE.isSuccessResponse(response.statusCode())) {
                    throw new GraphAPIException(StringsKt.trimIndent((String)("\n          Failed to update openbridge for tenant " + tenantId + " and pixel " + pixelId + ".\n          Status code: " + response.statusCode() + " .\n          Status message: " + response.statusMessage() + " .\n          Error message: " + response.body() + " .\n          ")));
                }
                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final /* synthetic */ <T> T readValue(ObjectMapper $this$readValue, String s) {
        boolean $i$f$readValue = false;
        Intrinsics.needClassReification();
        return (T)$this$readValue.readValue(s, new TypeReference<T>(){});
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getOpenBridgeForPixel(@NotNull String var1_1, @NotNull String var2_2, @Nullable MetaCAPIConfig var3_3, @NotNull List<String> var4_4, @NotNull Continuation<? super OpenBridgeConfig> $completion) {
        if (!($completion instanceof getOpenBridgeForPixel.1)) ** GOTO lbl-1000
        var13_6 = $completion;
        if ((var13_6.label & -2147483648) != 0) {
            var13_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ OpenBridgeClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getOpenBridgeForPixel(null, null, null, null, (Continuation<? super OpenBridgeConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var6_9 = null;
                if (metaCAPIConfig == null) ** GOTO lbl17
                var7_10 = new Pair[]{TuplesKt.to((Object)"businessId", (Object)metaCAPIConfig.getBusinessId()), TuplesKt.to((Object)"apiVersion", (Object)metaCAPIConfig.getApiVersion()), TuplesKt.to((Object)"accessToken", (Object)metaCAPIConfig.getAccessToken()), TuplesKt.to((Object)"fbeExternalId", (Object)metaCAPIConfig.getFbeExternalId())};
                var6_9 = MapsKt.mapOf((Pair[])var7_10);
                ** GOTO lbl32
lbl17:
                // 1 sources

                $continuation.L$0 = this;
                $continuation.L$1 = pixelId;
                $continuation.L$2 = additionalFields;
                $continuation.label = 1;
                v0 = this.getCapiConfig((String)tenantId, pixelId, (Continuation<? super Map<String, String>>)$continuation);
                if (v0 == var14_8) {
                    return var14_8;
                }
                ** GOTO lbl31
            }
            case 1: {
                additionalFields = (List)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                capiConfig = (Map)v0;
lbl32:
                // 2 sources

                v1 = capiConfig.get("businessId");
                Intrinsics.checkNotNull(v1);
                businessId = (String)v1;
                v2 = capiConfig.get("apiVersion");
                Intrinsics.checkNotNull(v2);
                apiVersion = (String)v2;
                v3 = capiConfig.get("accessToken");
                Intrinsics.checkNotNull(v3);
                accessToken = (String)v3;
                $continuation.L$0 = this;
                $continuation.L$1 = pixelId;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v4 = this.getAllOpenBridgeForBusiness(businessId, pixelId, apiVersion, accessToken, additionalFields, (Continuation<? super List<OpenBridgeConfig>>)$continuation);
                if (v4 == var14_8) {
                    return var14_8;
                }
                ** GOTO lbl54
            }
            case 2: {
                pixelId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl54:
                // 2 sources

                it = (List)v4;
                $i$a$-let-OpenBridgeClientImpl$getOpenBridgeForPixel$2 = false;
                return CollectionsKt.firstOrNull(this.findConfigForPixel(pixelId, it));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getOpenBridgeForDestination(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super OpenBridgeConfig> $completion) {
        if (!($completion instanceof getOpenBridgeForDestination.1)) ** GOTO lbl-1000
        var12_5 = $completion;
        if ((var12_5.label & -2147483648) != 0) {
            var12_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ OpenBridgeClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getOpenBridgeForDestination(null, null, null, (Continuation<? super OpenBridgeConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = pixelId;
                $continuation.L$2 = destinationId;
                $continuation.label = 1;
                v0 = this.getCapiConfig((String)tenantId, pixelId, (Continuation<? super Map<String, String>>)$continuation);
                if (v0 == var13_7) {
                    return var13_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                destinationId = (String)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                capiConfig = (Map)v0;
                v1 = capiConfig.get("businessId");
                Intrinsics.checkNotNull(v1);
                businessId = (String)v1;
                v2 = capiConfig.get("apiVersion");
                Intrinsics.checkNotNull(v2);
                apiVersion = (String)v2;
                v3 = capiConfig.get("accessToken");
                Intrinsics.checkNotNull(v3);
                accessToken = (String)v3;
                $continuation.L$0 = this;
                $continuation.L$1 = pixelId;
                $continuation.L$2 = destinationId;
                $continuation.label = 2;
                v4 = OpenBridgeClientImpl.getAllOpenBridgeForBusiness$default(this, businessId, pixelId, apiVersion, accessToken, null, (Continuation)$continuation, 16, null);
                if (v4 == var13_7) {
                    return var13_7;
                }
                ** GOTO lbl50
            }
            case 2: {
                destinationId = (String)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl50:
                // 2 sources

                it = (List)v4;
                $i$a$-let-OpenBridgeClientImpl$getOpenBridgeForDestination$2 = false;
                return CollectionsKt.firstOrNull(this.findConfigForDestination(pixelId, destinationId, it));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getAllOpenBridgeForBusiness(String var1_1, String var2_2, String var3_3, String var4_4, List<String> var5_5, Continuation<? super List<OpenBridgeConfig>> $completion) {
        if (!($completion instanceof getAllOpenBridgeForBusiness.1)) ** GOTO lbl-1000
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
                /* synthetic */ Object result;
                final /* synthetic */ OpenBridgeClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return OpenBridgeClientImpl.access$getAllOpenBridgeForBusiness(this.this$0, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var18_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var8_10 = new String[]{"id", "pixel_id", "endpoint", "active", "fallback_domain", "instance_id", "destination_id", "is_sgw_pixel_from_meta_pixel"};
                baseFields = CollectionsKt.listOf((Object[])var8_10);
                allFields = CollectionsKt.plus((Collection)baseFields, (Iterable)((Iterable)additionalFields));
                v0 = this.webClient.getAbs(this.graphApiBaseUrl + "/" + (String)apiVersion + "/" + businessId + "/openbridge_configurations").addQueryParam("access_token", (String)accessToken).addQueryParam("limit", "1000").addQueryParam("fields", CollectionsKt.joinToString$default((Iterable)allFields, (CharSequence)",", null, null, (int)0, null, null, (int)62, null)).send();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"send(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = businessId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = allFields;
                $continuation.label = 1;
                v1 = VertxCoroutineKt.coAwait((Future)v0, (Continuation)$continuation);
                if (v1 == var18_9) {
                    return var18_9;
                }
                ** GOTO lbl33
            }
            case 1: {
                allFields = (List)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                businessId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                response = (HttpResponse)v1;
                var11_13 = response;
                Intrinsics.checkNotNull((Object)var11_13);
                message = this.generateMessageInTelemetry((HttpResponse<Buffer>)var11_13, pixelId, CollectionsKt.joinToString$default((Iterable)allFields, (CharSequence)",", null, null, (int)0, null, null, (int)62, null));
                sessionId = String.valueOf(Clock.systemUTC().millis());
                $continuation.L$0 = this;
                $continuation.L$1 = businessId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = response;
                $continuation.label = 2;
                v2 = this.telemetryLogger.log(new InfraEvent(sessionId, "getOpenBridge", String.valueOf(response.statusCode()), message), (Continuation)$continuation);
                ** if (v2 != var18_9) goto lbl48
lbl47:
                // 1 sources

                return var18_9;
lbl48:
                // 1 sources

                ** GOTO lbl61
            }
            case 2: {
                response = (HttpResponse)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                businessId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
                }
                catch (Exception e) {
                    OpenBridgeClientImplKt.access$getLogger$p().error((Throwable)e, (Function0)getAllOpenBridgeForBusiness.2.INSTANCE);
                }
lbl61:
                // 3 sources

                if (!WebUtils.INSTANCE.isSuccessResponse(response.statusCode())) break;
                result = new ArrayList<E>();
                v3 = response.bodyAsJsonObject().getJsonArray("data").toString();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"toString(...)");
                data = v3;
                paging = response.bodyAsJsonObject().getJsonObject("paging");
                while (true) {
                    Intrinsics.checkNotNullExpressionValue((Object)new ObjectMapper().configure(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES, true), (String)"configure(...)");
                    $i$f$readValue = false;
                    result.addAll((Collection)$this$readValue$iv.readValue(data, (TypeReference)new TypeReference<Collection<? extends OpenBridgeConfig>>(){}));
                    if (paging == null || !paging.containsKey("next")) continue;
                    nextURI = paging.getString("next");
                    var14_18 = this.webClient.getAbs(nextURI).send();
                    Intrinsics.checkNotNullExpressionValue((Object)var14_18, (String)"send(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = result;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.label = 3;
                    v4 = VertxCoroutineKt.coAwait((Future)var14_18, (Continuation)$continuation);
                    if (v4 == var18_9) {
                        return var18_9;
                    }
                    ** GOTO lbl91
                    break;
                }
            }
            case 3: {
                result = (List)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl91:
                // 2 sources

                response = (HttpResponse)v4;
                Intrinsics.checkNotNullExpressionValue((Object)response.bodyAsJsonObject().getJsonArray("data").toString(), (String)"toString(...)");
                paging = response.bodyAsJsonObject().getJsonObject("paging");
                if (paging != null && paging.containsKey("next")) ** continue;
                return result;
            }
        }
        throw new GraphAPIException(StringsKt.trimIndent((String)("\n        Failed to read openbridge for pixel " + pixelId + " from business " + businessId + ".\n        Status code: " + response.statusCode() + " .\n        Status message: " + response.statusMessage() + " .\n        Response details: " + response.body() + " .\n        ")));
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object getAllOpenBridgeForBusiness$default(OpenBridgeClientImpl openBridgeClientImpl, String string, String string2, String string3, String string4, List list, Continuation continuation, int n, Object object) {
        if ((n & 0x10) != 0) {
            list = CollectionsKt.emptyList();
        }
        return openBridgeClientImpl.getAllOpenBridgeForBusiness(string, string2, string3, string4, list, (Continuation<? super List<OpenBridgeConfig>>)continuation);
    }

    /*
     * WARNING - void declaration
     */
    private final List<OpenBridgeConfig> findConfigForPixel(String pixelId, List<OpenBridgeConfig> openBridgeConfigs) {
        void $this$filterTo$iv$iv;
        Iterable $this$filter$iv = openBridgeConfigs;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            CharSequence charSequence;
            OpenBridgeConfig it = (OpenBridgeConfig)element$iv$iv;
            boolean bl = false;
            if (!(Intrinsics.areEqual((Object)it.getPixelId(), (Object)pixelId) && ((charSequence = (CharSequence)it.getDestinationId()) == null || charSequence.length() == 0))) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    private final List<OpenBridgeConfig> findConfigForDestination(String pixelId, String destinationId, List<OpenBridgeConfig> openBridgeConfigs) {
        void $this$filterTo$iv$iv;
        Iterable $this$filter$iv = openBridgeConfigs;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            OpenBridgeConfig it = (OpenBridgeConfig)element$iv$iv;
            boolean bl = false;
            if (!(Intrinsics.areEqual((Object)it.getPixelId(), (Object)pixelId) && Intrinsics.areEqual((Object)it.getDestinationId(), (Object)destinationId))) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        return (List)destination$iv$iv;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object offboardAllOpenBridgeForTenant(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof offboardAllOpenBridgeForTenant.1)) ** GOTO lbl-1000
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
                final /* synthetic */ OpenBridgeClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.offboardAllOpenBridgeForTenant(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = matchingInstanceId;
                $continuation.label = 1;
                v0 = this.dataDestinationDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                if (v0 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                matchingInstanceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                $this$filter$iv = (Iterable)v0;
                $i$f$filter = false;
                var6_9 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    dataDestination = (DataDestinationConfig)element$iv$iv;
                    $i$a$-filter-OpenBridgeClientImpl$offboardAllOpenBridgeForTenant$2 = false;
                    if (!Intrinsics.areEqual((Object)dataDestination.getType(), (Object)DataDestinationType.META_CONVERSIONS_API.toString())) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$forEach$iv = (List)destination$iv$iv;
                $i$f$forEach = false;
                var6_9 = $this$forEach$iv.iterator();
lbl41:
                // 5 sources

                while (var6_9.hasNext()) {
                    element$iv = var6_9.next();
                    dataDestination = (DataDestinationConfig)element$iv;
                    $i$a$-forEach-OpenBridgeClientImpl$offboardAllOpenBridgeForTenant$3 = false;
                    $this$offboardAllOpenBridgeForTenant_u24lambda_u2414_u24lambda_u2413 = this;
                    $i$a$-run-OpenBridgeClientImpl$offboardAllOpenBridgeForTenant$3$1 = false;
                    var13_18 = (MetaCAPIConfig)ConversionKt.readConfig((Map)dataDestination.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                    pixelId = var13_18 != null ? var13_18.getDestinationId() : null;
                    if (pixelId == null) continue;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = matchingInstanceId;
                    $continuation.L$3 = var6_9;
                    $continuation.L$4 = dataDestination;
                    $continuation.L$5 = $this$offboardAllOpenBridgeForTenant_u24lambda_u2414_u24lambda_u2413;
                    $continuation.L$6 = pixelId;
                    $continuation.label = 2;
                    v1 = $this$offboardAllOpenBridgeForTenant_u24lambda_u2414_u24lambda_u2413.offboardOpenBridgeForPixel(tenantId, pixelId, matchingInstanceId, (Continuation<? super Boolean>)$continuation);
                    ** if (v1 != var17_6) goto lbl63
lbl62:
                    // 1 sources

                    return var17_6;
lbl63:
                    // 1 sources

                    ** GOTO lbl80
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-OpenBridgeClientImpl$offboardAllOpenBridgeForTenant$3 = false;
                $i$a$-run-OpenBridgeClientImpl$offboardAllOpenBridgeForTenant$3$1 = false;
                pixelId = (String)$continuation.L$6;
                $this$offboardAllOpenBridgeForTenant_u24lambda_u2414_u24lambda_u2413 = (OpenBridgeClientImpl)$continuation.L$5;
                dataDestination = (DataDestinationConfig)$continuation.L$4;
                var6_9 = (Iterator)$continuation.L$3;
                matchingInstanceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl80:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = matchingInstanceId;
                $continuation.L$3 = var6_9;
                $continuation.L$4 = pixelId;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.label = 3;
                v2 = $this$offboardAllOpenBridgeForTenant_u24lambda_u2414_u24lambda_u2413.offboardOpenBridgeForDestination(tenantId, pixelId, dataDestination.getId(), matchingInstanceId, (Continuation<? super Boolean>)$continuation);
                if (v2 != var17_6) ** GOTO lbl41
                return var17_6;
            }
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-OpenBridgeClientImpl$offboardAllOpenBridgeForTenant$3 = false;
                $i$a$-run-OpenBridgeClientImpl$offboardAllOpenBridgeForTenant$3$1 = false;
                pixelId = (String)$continuation.L$4;
                var6_9 = (Iterator)$continuation.L$3;
                matchingInstanceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
                }
                catch (Exception e) {
                    OpenBridgeClientImplKt.access$getLogger$p().error((Throwable)e, (Function0)new Function0<Object>(pixelId, tenantId, e){
                        final /* synthetic */ String $pixelId;
                        final /* synthetic */ String $tenantId;
                        final /* synthetic */ Exception $e;
                        {
                            this.$pixelId = $pixelId;
                            this.$tenantId = $tenantId;
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to off board pixel " + this.$pixelId + " for tenant " + this.$tenantId + " : " + this.$e.getMessage();
                        }
                    });
                }
                ** GOTO lbl41
            }
        }
        return Boxing.boxBoolean((boolean)true);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object deleteMbeForPixel(String var1_1, String var2_2, String var3_3, String var4_4, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof deleteMbeForPixel.1)) ** GOTO lbl-1000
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
                /* synthetic */ Object result;
                final /* synthetic */ OpenBridgeClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return OpenBridgeClientImpl.access$deleteMbeForPixel(this.this$0, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.webClient.deleteAbs(this.graphApiBaseUrl + "/" + (String)apiVersion + "/fbe_business/fbe_installs").addQueryParam("fbe_external_business_id", fbeExternalId).addQueryParam("access_token", (String)accessToken).send();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"send(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = pixelId;
                $continuation.L$2 = fbeExternalId;
                $continuation.label = 1;
                v1 = VertxCoroutineKt.coAwait((Future)v0, (Continuation)$continuation);
                if (v1 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl28
            }
            case 1: {
                fbeExternalId = (String)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl28:
                // 2 sources

                response = (HttpResponse)v1;
                Intrinsics.checkNotNull((Object)response);
                message = OpenBridgeClientImpl.generateMessageInTelemetry$default(this, response, pixelId, null, 4, null);
                sessionId = String.valueOf(Clock.systemUTC().millis());
                $continuation.L$0 = pixelId;
                $continuation.L$1 = fbeExternalId;
                $continuation.L$2 = response;
                $continuation.label = 2;
                v2 = this.telemetryLogger.log(new InfraEvent(sessionId, "uninstallMBE", String.valueOf(response.statusCode()), message), (Continuation)$continuation);
                if (v2 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl46
            }
            case 2: {
                response = (HttpResponse)$continuation.L$2;
                fbeExternalId = (String)$continuation.L$1;
                pixelId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl46:
                // 2 sources

                if (!WebUtils.INSTANCE.isSuccessResponse(response.statusCode())) {
                    throw new GraphAPIException(StringsKt.trimIndent((String)("\n          Failed to delete MBE integration " + fbeExternalId + " for pixel " + pixelId + ".\n          Status code: " + response.statusCode() + " .\n          Status message: " + response.statusMessage() + " .\n          Response details: " + response.body() + " .\n          ")));
                }
                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object offboardOpenBridgeForPixel(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof offboardOpenBridgeForPixel.1)) ** GOTO lbl-1000
        var21_5 = $completion;
        if ((var21_5.label & -2147483648) != 0) {
            var21_5.label -= -2147483648;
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
                final /* synthetic */ OpenBridgeClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.offboardOpenBridgeForPixel(null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var22_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (StringsKt.isBlank((CharSequence)matchingInstanceId)) {
                    throw new IllegalArgumentException("matchingInstanceId can't be blank.");
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = matchingInstanceId;
                $continuation.label = 1;
                v0 = this.getCapiConfig(tenantId, pixelId, (Continuation<? super Map<String, String>>)$continuation);
                if (v0 == var22_7) {
                    return var22_7;
                }
                ** GOTO lbl30
            }
            case 1: {
                matchingInstanceId = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                capiConfig = (Map)v0;
                v1 = capiConfig.get("businessId");
                Intrinsics.checkNotNull(v1);
                businessId = (String)v1;
                v2 = capiConfig.get("apiVersion");
                Intrinsics.checkNotNull(v2);
                apiVersion = (String)v2;
                v3 = capiConfig.get("accessToken");
                Intrinsics.checkNotNull(v3);
                accessToken = (String)v3;
                fbeExternalId = (String)capiConfig.get("fbeExternalId");
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = matchingInstanceId;
                $continuation.L$4 = apiVersion;
                $continuation.L$5 = accessToken;
                $continuation.L$6 = fbeExternalId;
                $continuation.label = 2;
                v4 = OpenBridgeClientImpl.getAllOpenBridgeForBusiness$default(this, businessId, pixelId, apiVersion, accessToken, null, (Continuation)$continuation, 16, null);
                if (v4 == var22_7) {
                    return var22_7;
                }
                ** GOTO lbl63
            }
            case 2: {
                fbeExternalId = (String)$continuation.L$6;
                accessToken = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                matchingInstanceId = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl63:
                // 2 sources

                it = (List)v4;
                $i$a$-let-OpenBridgeClientImpl$offboardOpenBridgeForPixel$2 = false;
                $this$forEach$iv = this.findConfigForPixel(pixelId, it);
                $i$f$forEach = false;
                var15_17 = $this$forEach$iv.iterator();
lbl68:
                // 3 sources

                while (var15_17.hasNext()) {
                    element$iv = var15_17.next();
                    config = (OpenBridgeConfig)element$iv;
                    $i$a$-forEach-OpenBridgeClientImpl$offboardOpenBridgeForPixel$2$1 = false;
                    if (!Intrinsics.areEqual((Object)config.getInstanceId(), (Object)matchingInstanceId)) {
                        throw new IllegalArgumentException("Instance " + matchingInstanceId + " is not allowed to offboard the openbridge with instance_id " + config.getInstanceId() + " for tenant " + tenantId + " and pixel " + pixelId + ".");
                    }
                    openBridgeId = config.getId();
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = pixelId;
                    $continuation.L$3 = matchingInstanceId;
                    $continuation.L$4 = apiVersion;
                    $continuation.L$5 = accessToken;
                    $continuation.L$6 = fbeExternalId;
                    $continuation.L$7 = var15_17;
                    $continuation.label = 3;
                    v5 = this.deleteOpenBridge(pixelId, openBridgeId, apiVersion, accessToken, (Continuation<? super Boolean>)$continuation);
                    if (v5 != var22_7) continue;
                    return var22_7;
                }
                break;
            }
            case 3: {
                $i$a$-let-OpenBridgeClientImpl$offboardOpenBridgeForPixel$2 = false;
                $i$f$forEach = false;
                $i$a$-forEach-OpenBridgeClientImpl$offboardOpenBridgeForPixel$2$1 = false;
                var15_17 = (Iterator<T>)$continuation.L$7;
                fbeExternalId = (String)$continuation.L$6;
                accessToken = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                matchingInstanceId = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
                ** GOTO lbl68
            }
        }
        if (fbeExternalId != null) {
            $continuation.L$0 = pixelId;
            $continuation.L$1 = fbeExternalId;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.L$4 = null;
            $continuation.L$5 = null;
            $continuation.L$6 = null;
            $continuation.L$7 = null;
            $continuation.label = 4;
            v6 = this.deleteMbeForPixel(pixelId, fbeExternalId, apiVersion, accessToken, (Continuation<? super Boolean>)$continuation);
            ** if (v6 != var22_7) goto lbl118
lbl117:
            // 1 sources

            return var22_7;
        }
lbl118:
        // 3 sources

        ** GOTO lbl129
        {
            case 4: {
                fbeExternalId = (String)$continuation.L$1;
                pixelId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v6 = $result;
                }
                catch (Exception e) {
                    OpenBridgeClientImplKt.access$getLogger$p().error((Throwable)e, (Function0)new Function0<Object>(fbeExternalId, pixelId, e){
                        final /* synthetic */ String $fbeExternalId;
                        final /* synthetic */ String $pixelId;
                        final /* synthetic */ Exception $e;
                        {
                            this.$fbeExternalId = $fbeExternalId;
                            this.$pixelId = $pixelId;
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to delete MBE " + this.$fbeExternalId + " for pixel " + this.$pixelId + " : " + this.$e.getMessage();
                        }
                    });
                }
lbl129:
                // 3 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object offboardOpenBridgeForDestination(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof offboardOpenBridgeForDestination.1)) ** GOTO lbl-1000
        var20_6 = $completion;
        if ((var20_6.label & -2147483648) != 0) {
            var20_6.label -= -2147483648;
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
                final /* synthetic */ OpenBridgeClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.offboardOpenBridgeForDestination(null, null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var21_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (StringsKt.isBlank((CharSequence)matchingInstanceId)) {
                    throw new IllegalArgumentException("matchingInstanceId can't be blank.");
                }
                $continuation.L$0 = this;
                $continuation.L$1 = pixelId;
                $continuation.L$2 = destinationId;
                $continuation.L$3 = matchingInstanceId;
                $continuation.label = 1;
                v0 = this.getCapiConfig((String)tenantId, pixelId, (Continuation<? super Map<String, String>>)$continuation);
                if (v0 == var21_8) {
                    return var21_8;
                }
                ** GOTO lbl30
            }
            case 1: {
                matchingInstanceId = (String)$continuation.L$3;
                destinationId = (String)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                capiConfig = (Map)v0;
                v1 = capiConfig.get("businessId");
                Intrinsics.checkNotNull(v1);
                businessId = (String)v1;
                v2 = capiConfig.get("apiVersion");
                Intrinsics.checkNotNull(v2);
                apiVersion = (String)v2;
                v3 = capiConfig.get("accessToken");
                Intrinsics.checkNotNull(v3);
                accessToken = (String)v3;
                $continuation.L$0 = this;
                $continuation.L$1 = pixelId;
                $continuation.L$2 = destinationId;
                $continuation.L$3 = matchingInstanceId;
                $continuation.L$4 = apiVersion;
                $continuation.L$5 = accessToken;
                $continuation.label = 2;
                v4 = OpenBridgeClientImpl.getAllOpenBridgeForBusiness$default(this, businessId, pixelId, apiVersion, accessToken, null, (Continuation)$continuation, 16, null);
                if (v4 == var21_8) {
                    return var21_8;
                }
                ** GOTO lbl60
            }
            case 2: {
                accessToken = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                matchingInstanceId = (String)$continuation.L$3;
                destinationId = (String)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl60:
                // 2 sources

                it = (List)v4;
                $i$a$-let-OpenBridgeClientImpl$offboardOpenBridgeForDestination$2 = false;
                $this$forEach$iv = this.findConfigForDestination(pixelId, destinationId, it);
                $i$f$forEach = false;
                var14_17 = $this$forEach$iv.iterator();
lbl65:
                // 4 sources

                while (var14_17.hasNext()) {
                    element$iv = var14_17.next();
                    config = (OpenBridgeConfig)element$iv;
                    $i$a$-forEach-OpenBridgeClientImpl$offboardOpenBridgeForDestination$2$1 = false;
                    if (!Intrinsics.areEqual((Object)config.getInstanceId(), (Object)matchingInstanceId)) continue;
                    openBridgeId = config.getId();
                    $continuation.L$0 = this;
                    $continuation.L$1 = pixelId;
                    $continuation.L$2 = matchingInstanceId;
                    $continuation.L$3 = apiVersion;
                    $continuation.L$4 = accessToken;
                    $continuation.L$5 = var14_17;
                    $continuation.label = 3;
                    v5 = this.deleteOpenBridge(pixelId, openBridgeId, apiVersion, accessToken, (Continuation<? super Boolean>)$continuation);
                    if (v5 != var21_8) continue;
                    return var21_8;
                }
                break;
            }
            case 3: {
                $i$a$-let-OpenBridgeClientImpl$offboardOpenBridgeForDestination$2 = false;
                $i$f$forEach = false;
                $i$a$-forEach-OpenBridgeClientImpl$offboardOpenBridgeForDestination$2$1 = false;
                var14_17 = (Iterator<T>)$continuation.L$5;
                accessToken = (String)$continuation.L$4;
                apiVersion = (String)$continuation.L$3;
                matchingInstanceId = (String)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
                ** GOTO lbl65
            }
        }
        return Boxing.boxBoolean((boolean)true);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object deleteOpenBridge(String var1_1, String var2_2, String var3_3, String var4_4, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof deleteOpenBridge.1)) ** GOTO lbl-1000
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
                /* synthetic */ Object result;
                final /* synthetic */ OpenBridgeClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return OpenBridgeClientImpl.access$deleteOpenBridge(this.this$0, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.webClient.deleteAbs(this.graphApiBaseUrl + "/" + (String)apiVersion + "/" + openBridgeId).addQueryParam("access_token", (String)accessToken).send();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"send(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = pixelId;
                $continuation.L$2 = openBridgeId;
                $continuation.label = 1;
                v1 = VertxCoroutineKt.coAwait((Future)v0, (Continuation)$continuation);
                if (v1 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl28
            }
            case 1: {
                openBridgeId = (String)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                this = (OpenBridgeClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl28:
                // 2 sources

                response = (HttpResponse)v1;
                Intrinsics.checkNotNull((Object)response);
                message = OpenBridgeClientImpl.generateMessageInTelemetry$default(this, response, pixelId, null, 4, null);
                sessionId = String.valueOf(Clock.systemUTC().millis());
                $continuation.L$0 = pixelId;
                $continuation.L$1 = openBridgeId;
                $continuation.L$2 = response;
                $continuation.label = 2;
                v2 = this.telemetryLogger.log(new InfraEvent(sessionId, "deleteOpenBridge", String.valueOf(response.statusCode()), message), (Continuation)$continuation);
                ** if (v2 != var11_8) goto lbl41
lbl40:
                // 1 sources

                return var11_8;
lbl41:
                // 1 sources

                ** GOTO lbl53
            }
            case 2: {
                response = (HttpResponse)$continuation.L$2;
                openBridgeId = (String)$continuation.L$1;
                pixelId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
                }
                catch (Exception e) {
                    OpenBridgeClientImplKt.access$getLogger$p().error((Throwable)e, (Function0)deleteOpenBridge.2.INSTANCE);
                }
lbl53:
                // 3 sources

                if (!WebUtils.INSTANCE.isSuccessResponse(response.statusCode())) {
                    throw new GraphAPIException(StringsKt.trimIndent((String)("\n          Failed to delete openbridge " + openBridgeId + " for pixel " + pixelId + ".\n          Status code: " + response.statusCode() + " .\n          Status message: " + response.statusMessage() + " .\n          Response details: " + response.body() + " .\n          ")));
                }
                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getCapiConfig(String var1_1, String var2_2, Continuation<? super Map<String, String>> $completion) {
        if (!($completion instanceof getCapiConfig.1)) ** GOTO lbl-1000
        var19_4 = $completion;
        if ((var19_4.label & -2147483648) != 0) {
            var19_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ OpenBridgeClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return OpenBridgeClientImpl.access$getCapiConfig(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var20_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = tenantId;
                $continuation.L$1 = pixelId;
                $continuation.label = 1;
                v0 = this.dataDestinationDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                if (v0 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                pixelId = (String)$continuation.L$1;
                tenantId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                $this$forEach$iv = (Iterable)v0;
                $i$f$forEach = false;
                for (T element$iv : $this$forEach$iv) {
                    destConfig = (DataDestinationConfig)element$iv;
                    $i$a$-forEach-OpenBridgeClientImpl$getCapiConfig$2 = false;
                    var10_13 = (MetaCAPIConfig)ConversionKt.readConfig((Map)destConfig.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                    if (var10_13 == null) continue;
                    capiConfig = var10_13;
                    $i$a$-let-OpenBridgeClientImpl$getCapiConfig$2$1 = false;
                    if (!Intrinsics.areEqual((Object)capiConfig.getDestinationId(), (Object)pixelId)) continue;
                    apiVersion = GraphVersionKt.getSupportedGraphVersion((String)capiConfig.getApiVersion());
                    v1 = capiConfig.getAccessToken();
                    Intrinsics.checkNotNull((Object)v1);
                    accessToken = v1;
                    v2 = capiConfig.getBusinessId();
                    Intrinsics.checkNotNull((Object)v2);
                    businessId = v2;
                    fbeExternalId = capiConfig.getFbeExternalId();
                    var17_20 = new Pair[]{TuplesKt.to((Object)"businessId", (Object)businessId), TuplesKt.to((Object)"apiVersion", (Object)apiVersion), TuplesKt.to((Object)"accessToken", (Object)accessToken), TuplesKt.to((Object)"fbeExternalId", (Object)fbeExternalId)};
                    return MapsKt.mapOf((Pair[])var17_20);
                }
                throw new IllegalArgumentException("No CAPI config found for tenant " + tenantId + " and pixel " + pixelId + " in the new schema.");
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String generateMessageInTelemetry(HttpResponse<Buffer> response, String pixelId, String requestPayload) {
        JsonObject error;
        JsonObject jsonObject = response.bodyAsJsonObject();
        JsonObject jsonObject2 = error = jsonObject != null ? jsonObject.getJsonObject(GRAPH_API_RESPONSE_ERROR_KEY, null) : null;
        String fbtraceId = jsonObject2 != null ? jsonObject2.getString(GRAPH_API_RESPONSE_FBTRACE_ID_KEY, null) : null;
        CharSequence charSequence = fbtraceId;
        return charSequence == null || StringsKt.isBlank((CharSequence)charSequence) ? "PixelId: " + pixelId + ", requestPayload: " + requestPayload : "PixelId: " + pixelId + ", FbtraceId: " + fbtraceId + ", requestPayload: " + requestPayload;
    }

    static /* synthetic */ String generateMessageInTelemetry$default(OpenBridgeClientImpl openBridgeClientImpl, HttpResponse httpResponse, String string, String string2, int n, Object object) {
        if ((n & 4) != 0) {
            string2 = "";
        }
        return openBridgeClientImpl.generateMessageInTelemetry((HttpResponse<Buffer>)httpResponse, string, string2);
    }

    public static final /* synthetic */ Object access$createOpenBridge(OpenBridgeClientImpl $this, String tenantId, String businessId, String pixelId, String destinationId, String apiVersion, String accessToken, String endpoint, String hostBusinessId, String owningInstanceId, String instanceVersion, String instanceType, String partnerName, String fallbackDomain, boolean isSgw, String sgwPixelId, Boolean fromMeta, String cdnDomain, Continuation $completion) {
        return $this.createOpenBridge(tenantId, businessId, pixelId, destinationId, apiVersion, accessToken, endpoint, hostBusinessId, owningInstanceId, instanceVersion, instanceType, partnerName, fallbackDomain, isSgw, sgwPixelId, fromMeta, cdnDomain, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$updateOpenBridgeById(OpenBridgeClientImpl $this, String tenantId, String openBridgeId, String pixelId, String destinationId, String apiVersion, String accessToken, String endpoint, String hostBusinessId, String owningInstanceId, String instanceVersion, String instanceType, String partnerName, String fallbackDomain, boolean isSgw, Continuation $completion) {
        return $this.updateOpenBridgeById(tenantId, openBridgeId, pixelId, destinationId, apiVersion, accessToken, endpoint, hostBusinessId, owningInstanceId, instanceVersion, instanceType, partnerName, fallbackDomain, isSgw, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$getAllOpenBridgeForBusiness(OpenBridgeClientImpl $this, String businessId, String pixelId, String apiVersion, String accessToken, List additionalFields, Continuation $completion) {
        return $this.getAllOpenBridgeForBusiness(businessId, pixelId, apiVersion, accessToken, additionalFields, (Continuation<? super List<OpenBridgeConfig>>)$completion);
    }

    public static final /* synthetic */ Object access$deleteMbeForPixel(OpenBridgeClientImpl $this, String pixelId, String fbeExternalId, String apiVersion, String accessToken, Continuation $completion) {
        return $this.deleteMbeForPixel(pixelId, fbeExternalId, apiVersion, accessToken, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$deleteOpenBridge(OpenBridgeClientImpl $this, String pixelId, String openBridgeId, String apiVersion, String accessToken, Continuation $completion) {
        return $this.deleteOpenBridge(pixelId, openBridgeId, apiVersion, accessToken, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$getCapiConfig(OpenBridgeClientImpl $this, String tenantId, String pixelId, Continuation $completion) {
        return $this.getCapiConfig(tenantId, pixelId, (Continuation<? super Map<String, String>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientImpl$Companion;", "", "()V", "ACCESS_TOKEN", "", "API_VERSION", "BUSINESS_ID", "DEFAULT_PAGE_SIZE", "", "FBE_EXTERNAL_ID", "GRAPH_API_REQUEST_ACCESS_TOKEN_KEY", "GRAPH_API_REQUEST_FIELDS_KEY", "GRAPH_API_REQUEST_LIMIT_KEY", "GRAPH_API_RESPONSE_DATA_KEY", "GRAPH_API_RESPONSE_ERROR_KEY", "GRAPH_API_RESPONSE_FBTRACE_ID_KEY", "GRAPH_API_RESPONSE_NEXT_KEY", "GRAPH_API_RESPONSE_PAGING_KEY", "signals.cloudbridge.v2.libs.common.openbridge-client.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

