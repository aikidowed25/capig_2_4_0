/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.Platform
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.UserAgentClientHints
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.DynamicProductAdsProduct
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource
 *  com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsCountry
 *  com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsState
 *  com.facebook.business.cloudbridge.service.eventbridge.data.MessagingChannel
 *  com.fasterxml.jackson.annotation.JsonAnyGetter
 *  com.fasterxml.jackson.annotation.JsonAnySetter
 *  com.fasterxml.jackson.annotation.JsonFormat
 *  com.fasterxml.jackson.annotation.JsonFormat$Feature
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.data;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.Platform;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.UserAgentClientHints;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.DynamicProductAdsProduct;
import com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource;
import com.facebook.business.cloudbridge.service.eventbridge.data.ClientEventPropertyKey;
import com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsCountry;
import com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsState;
import com.facebook.business.cloudbridge.service.eventbridge.data.MessagingChannel;
import com.facebook.business.cloudbridge.service.eventbridge.data.annotations.UserDataFieldRule;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextNormalizer;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextValidator;
import com.facebook.business.cloudbridge.service.eventbridge.data.util.ObjectMapConversionKt;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\t\n\u0002\bB\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\b\t\b\u0087\b\u0018\u0000 \u00a4\u00012\u00020\u0001:\u000e\u00a2\u0001\u00a3\u0001\u00a4\u0001\u00a5\u0001\u00a6\u0001\u00a7\u0001\u00a8\u0001B\u00af\u0002\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0003\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0010\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0003\u0010#\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u000b\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010(J\u000b\u0010}\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0014H\u00c6\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0016H\u00c6\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0019H\u00c6\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0012\u0010\u0086\u0001\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0010H\u00c6\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010 H\u00c6\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\"H\u00c2\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010$H\u00c6\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0003H\u00c2\u0003J\n\u0010\u008c\u0001\u001a\u00020\u000bH\u00c2\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0003H\u00c2\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010_J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\u0012\u0010\u0094\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010H\u00c6\u0003J\u00ba\u0002\u0010\u0095\u0001\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0003\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00102\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0003\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010&\u001a\u00020\u000b2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0003\u0010\u0096\u0001J\u0015\u0010\u0097\u0001\u001a\u00020\u000b2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0099\u0001\u001a\u00020\u000bH\u0007J\u000b\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0003H\u0007J\n\u0010\u009b\u0001\u001a\u00030\u009c\u0001H\u0002J\u000b\u0010\u009d\u0001\u001a\u00030\u009e\u0001H\u00d6\u0001J\u0016\u0010\u009f\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00a0\u0001J\t\u0010\u00a1\u0001\u001a\u00020\u0003H\u0016R\u0010\u0010%\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b9\u0010.\"\u0004\b:\u00100R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bK\u0010.\"\u0004\bL\u00100R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010.\"\u0004\bR\u00100R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bS\u0010.\"\u0004\bT\u00100R(\u0010V\u001a\u0004\u0018\u00010\u00032\b\u0010U\u001a\u0004\u0018\u00010\u00038G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\bW\u0010.\"\u0004\bX\u00100R(\u0010Z\u001a\u0004\u0018\u00010Y2\b\u0010U\u001a\u0004\u0018\u00010Y8G@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010b\u001a\u0004\b\n\u0010_\"\u0004\b`\u0010aR(\u0010c\u001a\u0004\u0018\u00010\u000b2\b\u0010U\u001a\u0004\u0018\u00010\u000b8G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\bc\u0010_\"\u0004\bd\u0010aR\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR(\u0010i\u001a\u0004\u0018\u00010\"2\b\u0010U\u001a\u0004\u0018\u00010\"8G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR \u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bn\u0010.\"\u0004\bo\u00100R\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bp\u0010@\"\u0004\bq\u0010BR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\br\u0010.\"\u0004\bs\u00100R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bt\u0010.\"\u0004\bu\u00100R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR(\u0010z\u001a\u0004\u0018\u00010\u00032\b\u0010U\u001a\u0004\u0018\u00010\u00038G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b{\u0010.\"\u0004\b|\u00100\u00a8\u0006\u00a9\u0001"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "", "eventName", "", "userData", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData;", "customData", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData;", "eventSourceUrl", "referrerUrl", "isOptOut", "", "eventId", "actionSource", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ActionSource;", "dataProcessingOptions", "", "dataProcessingOptionsCountry", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountry;", "dataProcessingOptionsState", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsState;", "appData", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AppData;", "advancedMeasurementTable", "eventMetaInfoData", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventMetaInfoData;", "originalEventName", "testEventCode", "capigInstanceId", "platforms", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/Platform;", "automaticParameters", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AutomaticParameters;", "_originalEventData", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$OriginalEventData;", "messagingChannel", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/MessagingChannel;", "_eventTime", "_isWeb2app", "_webToAppEventId", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ActionSource;Ljava/util/List;Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountry;Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsState;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AppData;Ljava/lang/String;Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventMetaInfoData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AutomaticParameters;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$OriginalEventData;Lcom/facebook/business/cloudbridge/service/eventbridge/data/MessagingChannel;Ljava/lang/String;ZLjava/lang/String;)V", "getActionSource", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/ActionSource;", "setActionSource", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ActionSource;)V", "getAdvancedMeasurementTable", "()Ljava/lang/String;", "setAdvancedMeasurementTable", "(Ljava/lang/String;)V", "getAppData", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AppData;", "setAppData", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AppData;)V", "getAutomaticParameters", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AutomaticParameters;", "setAutomaticParameters", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AutomaticParameters;)V", "getCapigInstanceId", "setCapigInstanceId", "getCustomData", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData;", "setCustomData", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData;)V", "getDataProcessingOptions", "()Ljava/util/List;", "setDataProcessingOptions", "(Ljava/util/List;)V", "getDataProcessingOptionsCountry", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountry;", "setDataProcessingOptionsCountry", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountry;)V", "getDataProcessingOptionsState", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsState;", "setDataProcessingOptionsState", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsState;)V", "getEventId", "setEventId", "getEventMetaInfoData", "()Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventMetaInfoData;", "setEventMetaInfoData", "(Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventMetaInfoData;)V", "getEventName", "setEventName", "getEventSourceUrl", "setEventSourceUrl", "value", "eventTime", "getEventTime", "setEventTime", "", "eventTimeMillis", "getEventTimeMillis", "()Ljava/lang/Long;", "setEventTimeMillis", "(Ljava/lang/Long;)V", "()Ljava/lang/Boolean;", "setOptOut", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "isWeb2app", "setWeb2app", "getMessagingChannel", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/MessagingChannel;", "setMessagingChannel", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/MessagingChannel;)V", "originalEventData", "getOriginalEventData", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$OriginalEventData;", "setOriginalEventData", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$OriginalEventData;)V", "getOriginalEventName", "setOriginalEventName", "getPlatforms", "setPlatforms", "getReferrerUrl", "setReferrerUrl", "getTestEventCode", "setTestEventCode", "getUserData", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData;", "setUserData", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData;)V", "webToAppEventId", "getWebToAppEventId", "setWebToAppEventId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ActionSource;Ljava/util/List;Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountry;Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsState;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AppData;Ljava/lang/String;Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventMetaInfoData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AutomaticParameters;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$OriginalEventData;Lcom/facebook/business/cloudbridge/service/eventbridge/data/MessagingChannel;Ljava/lang/String;ZLjava/lang/String;)Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "equals", "other", "getIsWeb2appValue", "getWebToAppEventIdValue", "handleSpecialFields", "", "hashCode", "", "toMap", "", "toString", "AppData", "AutomaticParameters", "Companion", "CustomData", "OriginalEventData", "StoreData", "UserData", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
@SourceDebugExtension(value={"SMAP\nServerSideEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerSideEvent.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,507:1\n1#2:508\n*E\n"})
public final class ServerSideEvent {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private String eventName;
    @Nullable
    private UserData userData;
    @Nullable
    private CustomData customData;
    @Nullable
    private String eventSourceUrl;
    @Nullable
    private String referrerUrl;
    @Nullable
    private Boolean isOptOut;
    @Nullable
    private String eventId;
    @Nullable
    private ActionSource actionSource;
    @Nullable
    private List<String> dataProcessingOptions;
    @Nullable
    private DataProcessingOptionsCountry dataProcessingOptionsCountry;
    @Nullable
    private DataProcessingOptionsState dataProcessingOptionsState;
    @Nullable
    private AppData appData;
    @Nullable
    private String advancedMeasurementTable;
    @Nullable
    private EventMetaInfoData eventMetaInfoData;
    @JsonIgnore
    @Nullable
    private String originalEventName;
    @Nullable
    private String testEventCode;
    @Nullable
    private String capigInstanceId;
    @Nullable
    private List<Platform> platforms;
    @Nullable
    private AutomaticParameters automaticParameters;
    @Nullable
    private OriginalEventData _originalEventData;
    @Nullable
    private MessagingChannel messagingChannel;
    @Nullable
    private String _eventTime;
    private boolean _isWeb2app;
    @Nullable
    private String _webToAppEventId;
    public static final long MILLIS_PER_SECOND = 1000L;

    public ServerSideEvent(@JsonProperty(value="event_name") @Nullable String eventName, @JsonProperty(value="user_data") @Nullable UserData userData, @JsonProperty(value="custom_data") @Nullable CustomData customData, @JsonProperty(value="event_source_url") @Nullable String eventSourceUrl, @JsonProperty(value="referrer_url") @Nullable String referrerUrl, @JsonProperty(value="opt_out") @Nullable Boolean isOptOut, @JsonProperty(value="event_id") @Nullable String eventId, @JsonProperty(value="action_source") @Nullable ActionSource actionSource, @JsonProperty(value="data_processing_options") @Nullable List<String> dataProcessingOptions, @JsonProperty(value="data_processing_options_country") @Nullable DataProcessingOptionsCountry dataProcessingOptionsCountry, @JsonProperty(value="data_processing_options_state") @Nullable DataProcessingOptionsState dataProcessingOptionsState, @JsonProperty(value="app_data") @Nullable AppData appData, @JsonProperty(value="advanced_measurement_table") @Nullable String advancedMeasurementTable, @JsonProperty(value="event_meta_info") @Nullable EventMetaInfoData eventMetaInfoData, @Nullable String originalEventName, @JsonProperty(value="test_event_code") @Nullable String testEventCode, @JsonProperty(value="capig_instance_id") @Nullable String capigInstanceId, @JsonProperty(value="platforms") @Nullable List<Platform> platforms, @JsonProperty(value="automatic_parameters") @Nullable AutomaticParameters automaticParameters, @Nullable OriginalEventData _originalEventData, @JsonProperty(value="messaging_channel") @Nullable MessagingChannel messagingChannel, @Nullable String _eventTime, boolean _isWeb2app, @Nullable String _webToAppEventId) {
        this.eventName = eventName;
        this.userData = userData;
        this.customData = customData;
        this.eventSourceUrl = eventSourceUrl;
        this.referrerUrl = referrerUrl;
        this.isOptOut = isOptOut;
        this.eventId = eventId;
        this.actionSource = actionSource;
        this.dataProcessingOptions = dataProcessingOptions;
        this.dataProcessingOptionsCountry = dataProcessingOptionsCountry;
        this.dataProcessingOptionsState = dataProcessingOptionsState;
        this.appData = appData;
        this.advancedMeasurementTable = advancedMeasurementTable;
        this.eventMetaInfoData = eventMetaInfoData;
        this.originalEventName = originalEventName;
        this.testEventCode = testEventCode;
        this.capigInstanceId = capigInstanceId;
        this.platforms = platforms;
        this.automaticParameters = automaticParameters;
        this._originalEventData = _originalEventData;
        this.messagingChannel = messagingChannel;
        this._eventTime = _eventTime;
        this._isWeb2app = _isWeb2app;
        this._webToAppEventId = _webToAppEventId;
    }

    public /* synthetic */ ServerSideEvent(String string, UserData userData, CustomData customData, String string2, String string3, Boolean bl, String string4, ActionSource actionSource, List list, DataProcessingOptionsCountry dataProcessingOptionsCountry, DataProcessingOptionsState dataProcessingOptionsState, AppData appData, String string5, EventMetaInfoData eventMetaInfoData, String string6, String string7, String string8, List list2, AutomaticParameters automaticParameters, OriginalEventData originalEventData, MessagingChannel messagingChannel, String string9, boolean bl2, String string10, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            userData = null;
        }
        if ((n & 4) != 0) {
            customData = null;
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        if ((n & 0x10) != 0) {
            string3 = null;
        }
        if ((n & 0x20) != 0) {
            bl = null;
        }
        if ((n & 0x40) != 0) {
            string4 = null;
        }
        if ((n & 0x80) != 0) {
            actionSource = null;
        }
        if ((n & 0x100) != 0) {
            list = null;
        }
        if ((n & 0x200) != 0) {
            dataProcessingOptionsCountry = null;
        }
        if ((n & 0x400) != 0) {
            dataProcessingOptionsState = null;
        }
        if ((n & 0x800) != 0) {
            appData = null;
        }
        if ((n & 0x1000) != 0) {
            string5 = null;
        }
        if ((n & 0x2000) != 0) {
            eventMetaInfoData = null;
        }
        if ((n & 0x4000) != 0) {
            string6 = null;
        }
        if ((n & 0x8000) != 0) {
            string7 = null;
        }
        if ((n & 0x10000) != 0) {
            string8 = null;
        }
        if ((n & 0x20000) != 0) {
            list2 = null;
        }
        if ((n & 0x40000) != 0) {
            automaticParameters = null;
        }
        if ((n & 0x80000) != 0) {
            originalEventData = null;
        }
        if ((n & 0x100000) != 0) {
            messagingChannel = null;
        }
        if ((n & 0x200000) != 0) {
            string9 = null;
        }
        if ((n & 0x400000) != 0) {
            bl2 = false;
        }
        if ((n & 0x800000) != 0) {
            string10 = null;
        }
        this(string, userData, customData, string2, string3, bl, string4, actionSource, list, dataProcessingOptionsCountry, dataProcessingOptionsState, appData, string5, eventMetaInfoData, string6, string7, string8, list2, automaticParameters, originalEventData, messagingChannel, string9, bl2, string10);
    }

    @Nullable
    public final String getEventName() {
        return this.eventName;
    }

    public final void setEventName(@Nullable String string) {
        this.eventName = string;
    }

    @Nullable
    public final UserData getUserData() {
        return this.userData;
    }

    public final void setUserData(@Nullable UserData userData) {
        this.userData = userData;
    }

    @Nullable
    public final CustomData getCustomData() {
        return this.customData;
    }

    public final void setCustomData(@Nullable CustomData customData) {
        this.customData = customData;
    }

    @Nullable
    public final String getEventSourceUrl() {
        return this.eventSourceUrl;
    }

    public final void setEventSourceUrl(@Nullable String string) {
        this.eventSourceUrl = string;
    }

    @Nullable
    public final String getReferrerUrl() {
        return this.referrerUrl;
    }

    public final void setReferrerUrl(@Nullable String string) {
        this.referrerUrl = string;
    }

    @Nullable
    public final Boolean isOptOut() {
        return this.isOptOut;
    }

    public final void setOptOut(@Nullable Boolean bl) {
        this.isOptOut = bl;
    }

    @Nullable
    public final String getEventId() {
        return this.eventId;
    }

    public final void setEventId(@Nullable String string) {
        this.eventId = string;
    }

    @Nullable
    public final ActionSource getActionSource() {
        return this.actionSource;
    }

    public final void setActionSource(@Nullable ActionSource actionSource) {
        this.actionSource = actionSource;
    }

    @Nullable
    public final List<String> getDataProcessingOptions() {
        return this.dataProcessingOptions;
    }

    public final void setDataProcessingOptions(@Nullable List<String> list) {
        this.dataProcessingOptions = list;
    }

    @Nullable
    public final DataProcessingOptionsCountry getDataProcessingOptionsCountry() {
        return this.dataProcessingOptionsCountry;
    }

    public final void setDataProcessingOptionsCountry(@Nullable DataProcessingOptionsCountry dataProcessingOptionsCountry) {
        this.dataProcessingOptionsCountry = dataProcessingOptionsCountry;
    }

    @Nullable
    public final DataProcessingOptionsState getDataProcessingOptionsState() {
        return this.dataProcessingOptionsState;
    }

    public final void setDataProcessingOptionsState(@Nullable DataProcessingOptionsState dataProcessingOptionsState) {
        this.dataProcessingOptionsState = dataProcessingOptionsState;
    }

    @Nullable
    public final AppData getAppData() {
        return this.appData;
    }

    public final void setAppData(@Nullable AppData appData) {
        this.appData = appData;
    }

    @Nullable
    public final String getAdvancedMeasurementTable() {
        return this.advancedMeasurementTable;
    }

    public final void setAdvancedMeasurementTable(@Nullable String string) {
        this.advancedMeasurementTable = string;
    }

    @Nullable
    public final EventMetaInfoData getEventMetaInfoData() {
        return this.eventMetaInfoData;
    }

    public final void setEventMetaInfoData(@Nullable EventMetaInfoData eventMetaInfoData) {
        this.eventMetaInfoData = eventMetaInfoData;
    }

    @Nullable
    public final String getOriginalEventName() {
        return this.originalEventName;
    }

    public final void setOriginalEventName(@Nullable String string) {
        this.originalEventName = string;
    }

    @Nullable
    public final String getTestEventCode() {
        return this.testEventCode;
    }

    public final void setTestEventCode(@Nullable String string) {
        this.testEventCode = string;
    }

    @Nullable
    public final String getCapigInstanceId() {
        return this.capigInstanceId;
    }

    public final void setCapigInstanceId(@Nullable String string) {
        this.capigInstanceId = string;
    }

    @Nullable
    public final List<Platform> getPlatforms() {
        return this.platforms;
    }

    public final void setPlatforms(@Nullable List<Platform> list) {
        this.platforms = list;
    }

    @Nullable
    public final AutomaticParameters getAutomaticParameters() {
        return this.automaticParameters;
    }

    public final void setAutomaticParameters(@Nullable AutomaticParameters automaticParameters) {
        this.automaticParameters = automaticParameters;
    }

    @Nullable
    public final MessagingChannel getMessagingChannel() {
        return this.messagingChannel;
    }

    public final void setMessagingChannel(@Nullable MessagingChannel messagingChannel) {
        this.messagingChannel = messagingChannel;
    }

    @JsonProperty(value="event_time")
    @Nullable
    public final String getEventTime() {
        String string = this._eventTime;
        if (string == null) {
            string = String.valueOf(System.currentTimeMillis() / 1000L);
        }
        return string;
    }

    @JsonProperty(value="event_time")
    public final void setEventTime(@Nullable String value) {
        this._eventTime = value;
    }

    @JsonIgnore
    @Nullable
    public final Long getEventTimeMillis() {
        String string = this.getEventTime();
        if (string != null) {
            String it = string;
            boolean bl = false;
            return Long.parseLong(it) * 1000L;
        }
        return null;
    }

    public final void setEventTimeMillis(@Nullable Long value) {
        block1: {
            Long l = value;
            if (l == null) break block1;
            Long l2 = l;
            long it = ((Number)l2).longValue();
            boolean bl = false;
            String string = this.getEventTime();
            if (string == null) {
                string = String.valueOf(it / 1000L);
            }
            this.setEventTime(string);
        }
    }

    @JsonProperty(value="original_event_data")
    @Nullable
    public final OriginalEventData getOriginalEventData() {
        OriginalEventData originalEventData = this._originalEventData;
        return (originalEventData != null ? originalEventData.isEmpty() : false) ? null : this._originalEventData;
    }

    @JsonProperty(value="original_event_data")
    public final void setOriginalEventData(@Nullable OriginalEventData value) {
        this._originalEventData = value;
    }

    @JsonProperty(value="is_web2app")
    @Nullable
    public final Boolean isWeb2app() {
        return null;
    }

    @JsonProperty(value="is_web2app")
    public final void setWeb2app(@Nullable Boolean value) {
        this._isWeb2app = Intrinsics.areEqual((Object)value, (Object)true);
    }

    @JsonProperty(value="web2app_event_id")
    @Nullable
    public final String getWebToAppEventId() {
        return null;
    }

    @JsonProperty(value="web2app_event_id")
    public final void setWebToAppEventId(@Nullable String value) {
        this._webToAppEventId = value;
    }

    @JsonIgnore
    public final boolean getIsWeb2appValue() {
        return this._isWeb2app;
    }

    @JsonIgnore
    @Nullable
    public final String getWebToAppEventIdValue() {
        return this._webToAppEventId;
    }

    @NotNull
    public String toString() {
        return "*Masked ServerSideEvent*";
    }

    @NotNull
    public final Map<String, Object> toMap() {
        Map map = new LinkedHashMap();
        map.put("event_name", this.eventName);
        Map map2 = map;
        Object object = "action_source";
        ActionSource actionSource = this.actionSource;
        Object object2 = actionSource != null ? actionSource.getActionSource() : null;
        map2.put(object, object2);
        map.put("event_source_url", this.eventSourceUrl);
        map.put("event_time", this.getEventTime());
        map.put("event_id", this.eventId);
        map.put("referrer_url", this.referrerUrl);
        map.put("data_processing_options", this.dataProcessingOptions);
        map2 = map;
        object = "data_processing_options_country";
        DataProcessingOptionsCountry dataProcessingOptionsCountry = this.dataProcessingOptionsCountry;
        object2 = dataProcessingOptionsCountry != null ? Integer.valueOf(dataProcessingOptionsCountry.getCountryCode()) : null;
        map2.put(object, object2);
        map2 = map;
        object = "data_processing_options_state";
        DataProcessingOptionsState dataProcessingOptionsState = this.dataProcessingOptionsState;
        object2 = dataProcessingOptionsState != null ? Integer.valueOf(dataProcessingOptionsState.getStateCode()) : null;
        map2.put(object, object2);
        map.put("advanced_measurement_table", this.advancedMeasurementTable);
        map.put("capig_instance_id", this.capigInstanceId);
        map.put("platforms", this.platforms);
        if (this.isOptOut != null) {
            map.put("opt_out", this.isOptOut);
        }
        this.handleSpecialFields();
        object = new Pair[5];
        UserData userData = this.userData;
        if (userData == null) {
            userData = new UserData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0xFFFFFFF, null);
        }
        object[0] = new Pair((Object)"user_data", (Object)userData);
        CustomData customData = this.customData;
        if (customData == null) {
            customData = new CustomData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
        }
        object[1] = new Pair((Object)"custom_data", (Object)customData);
        AppData appData = this.appData;
        if (appData == null) {
            appData = new AppData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }
        object[2] = new Pair((Object)"app_data", (Object)appData);
        AutomaticParameters automaticParameters = this.automaticParameters;
        if (automaticParameters == null) {
            automaticParameters = new AutomaticParameters(null, null, 3, null);
        }
        object[3] = new Pair((Object)"automatic_parameters", (Object)automaticParameters);
        EventMetaInfoData eventMetaInfoData = this.eventMetaInfoData;
        if (eventMetaInfoData == null) {
            eventMetaInfoData = new EventMetaInfoData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
        }
        object[4] = new Pair((Object)"event_meta_info", (Object)eventMetaInfoData);
        List objects = CollectionsKt.mutableListOf((Object[])object);
        for (Pair objPair : objects) {
            String jsonName = (String)objPair.getFirst();
            Object obj = objPair.getSecond();
            map.put(jsonName, ObjectMapConversionKt.objectToMap(obj));
        }
        return map;
    }

    private final void handleSpecialFields() {
        CustomData customData = this.customData;
        if ((customData != null ? customData.getValue() : null) == null) {
            CustomData customData2 = this.customData;
            if (customData2 != null) {
                customData2.setValue("");
            }
        }
        CustomData customData3 = this.customData;
        if ((customData3 != null ? customData3.getNumItems() : null) == null) {
            CustomData customData4 = this.customData;
            if (customData4 != null) {
                customData4.setNumItems("");
            }
        }
    }

    @Nullable
    public final String component1() {
        return this.eventName;
    }

    @Nullable
    public final UserData component2() {
        return this.userData;
    }

    @Nullable
    public final CustomData component3() {
        return this.customData;
    }

    @Nullable
    public final String component4() {
        return this.eventSourceUrl;
    }

    @Nullable
    public final String component5() {
        return this.referrerUrl;
    }

    @Nullable
    public final Boolean component6() {
        return this.isOptOut;
    }

    @Nullable
    public final String component7() {
        return this.eventId;
    }

    @Nullable
    public final ActionSource component8() {
        return this.actionSource;
    }

    @Nullable
    public final List<String> component9() {
        return this.dataProcessingOptions;
    }

    @Nullable
    public final DataProcessingOptionsCountry component10() {
        return this.dataProcessingOptionsCountry;
    }

    @Nullable
    public final DataProcessingOptionsState component11() {
        return this.dataProcessingOptionsState;
    }

    @Nullable
    public final AppData component12() {
        return this.appData;
    }

    @Nullable
    public final String component13() {
        return this.advancedMeasurementTable;
    }

    @Nullable
    public final EventMetaInfoData component14() {
        return this.eventMetaInfoData;
    }

    @Nullable
    public final String component15() {
        return this.originalEventName;
    }

    @Nullable
    public final String component16() {
        return this.testEventCode;
    }

    @Nullable
    public final String component17() {
        return this.capigInstanceId;
    }

    @Nullable
    public final List<Platform> component18() {
        return this.platforms;
    }

    @Nullable
    public final AutomaticParameters component19() {
        return this.automaticParameters;
    }

    private final OriginalEventData component20() {
        return this._originalEventData;
    }

    @Nullable
    public final MessagingChannel component21() {
        return this.messagingChannel;
    }

    private final String component22() {
        return this._eventTime;
    }

    private final boolean component23() {
        return this._isWeb2app;
    }

    private final String component24() {
        return this._webToAppEventId;
    }

    @NotNull
    public final ServerSideEvent copy(@JsonProperty(value="event_name") @Nullable String eventName, @JsonProperty(value="user_data") @Nullable UserData userData, @JsonProperty(value="custom_data") @Nullable CustomData customData, @JsonProperty(value="event_source_url") @Nullable String eventSourceUrl, @JsonProperty(value="referrer_url") @Nullable String referrerUrl, @JsonProperty(value="opt_out") @Nullable Boolean isOptOut, @JsonProperty(value="event_id") @Nullable String eventId, @JsonProperty(value="action_source") @Nullable ActionSource actionSource, @JsonProperty(value="data_processing_options") @Nullable List<String> dataProcessingOptions, @JsonProperty(value="data_processing_options_country") @Nullable DataProcessingOptionsCountry dataProcessingOptionsCountry, @JsonProperty(value="data_processing_options_state") @Nullable DataProcessingOptionsState dataProcessingOptionsState, @JsonProperty(value="app_data") @Nullable AppData appData, @JsonProperty(value="advanced_measurement_table") @Nullable String advancedMeasurementTable, @JsonProperty(value="event_meta_info") @Nullable EventMetaInfoData eventMetaInfoData, @Nullable String originalEventName, @JsonProperty(value="test_event_code") @Nullable String testEventCode, @JsonProperty(value="capig_instance_id") @Nullable String capigInstanceId, @JsonProperty(value="platforms") @Nullable List<Platform> platforms, @JsonProperty(value="automatic_parameters") @Nullable AutomaticParameters automaticParameters, @Nullable OriginalEventData _originalEventData, @JsonProperty(value="messaging_channel") @Nullable MessagingChannel messagingChannel, @Nullable String _eventTime, boolean _isWeb2app, @Nullable String _webToAppEventId) {
        return new ServerSideEvent(eventName, userData, customData, eventSourceUrl, referrerUrl, isOptOut, eventId, actionSource, dataProcessingOptions, dataProcessingOptionsCountry, dataProcessingOptionsState, appData, advancedMeasurementTable, eventMetaInfoData, originalEventName, testEventCode, capigInstanceId, platforms, automaticParameters, _originalEventData, messagingChannel, _eventTime, _isWeb2app, _webToAppEventId);
    }

    public static /* synthetic */ ServerSideEvent copy$default(ServerSideEvent serverSideEvent, String string, UserData userData, CustomData customData, String string2, String string3, Boolean bl, String string4, ActionSource actionSource, List list, DataProcessingOptionsCountry dataProcessingOptionsCountry, DataProcessingOptionsState dataProcessingOptionsState, AppData appData, String string5, EventMetaInfoData eventMetaInfoData, String string6, String string7, String string8, List list2, AutomaticParameters automaticParameters, OriginalEventData originalEventData, MessagingChannel messagingChannel, String string9, boolean bl2, String string10, int n, Object object) {
        if ((n & 1) != 0) {
            string = serverSideEvent.eventName;
        }
        if ((n & 2) != 0) {
            userData = serverSideEvent.userData;
        }
        if ((n & 4) != 0) {
            customData = serverSideEvent.customData;
        }
        if ((n & 8) != 0) {
            string2 = serverSideEvent.eventSourceUrl;
        }
        if ((n & 0x10) != 0) {
            string3 = serverSideEvent.referrerUrl;
        }
        if ((n & 0x20) != 0) {
            bl = serverSideEvent.isOptOut;
        }
        if ((n & 0x40) != 0) {
            string4 = serverSideEvent.eventId;
        }
        if ((n & 0x80) != 0) {
            actionSource = serverSideEvent.actionSource;
        }
        if ((n & 0x100) != 0) {
            list = serverSideEvent.dataProcessingOptions;
        }
        if ((n & 0x200) != 0) {
            dataProcessingOptionsCountry = serverSideEvent.dataProcessingOptionsCountry;
        }
        if ((n & 0x400) != 0) {
            dataProcessingOptionsState = serverSideEvent.dataProcessingOptionsState;
        }
        if ((n & 0x800) != 0) {
            appData = serverSideEvent.appData;
        }
        if ((n & 0x1000) != 0) {
            string5 = serverSideEvent.advancedMeasurementTable;
        }
        if ((n & 0x2000) != 0) {
            eventMetaInfoData = serverSideEvent.eventMetaInfoData;
        }
        if ((n & 0x4000) != 0) {
            string6 = serverSideEvent.originalEventName;
        }
        if ((n & 0x8000) != 0) {
            string7 = serverSideEvent.testEventCode;
        }
        if ((n & 0x10000) != 0) {
            string8 = serverSideEvent.capigInstanceId;
        }
        if ((n & 0x20000) != 0) {
            list2 = serverSideEvent.platforms;
        }
        if ((n & 0x40000) != 0) {
            automaticParameters = serverSideEvent.automaticParameters;
        }
        if ((n & 0x80000) != 0) {
            originalEventData = serverSideEvent._originalEventData;
        }
        if ((n & 0x100000) != 0) {
            messagingChannel = serverSideEvent.messagingChannel;
        }
        if ((n & 0x200000) != 0) {
            string9 = serverSideEvent._eventTime;
        }
        if ((n & 0x400000) != 0) {
            bl2 = serverSideEvent._isWeb2app;
        }
        if ((n & 0x800000) != 0) {
            string10 = serverSideEvent._webToAppEventId;
        }
        return serverSideEvent.copy(string, userData, customData, string2, string3, bl, string4, actionSource, list, dataProcessingOptionsCountry, dataProcessingOptionsState, appData, string5, eventMetaInfoData, string6, string7, string8, list2, automaticParameters, originalEventData, messagingChannel, string9, bl2, string10);
    }

    public int hashCode() {
        int result = this.eventName == null ? 0 : this.eventName.hashCode();
        result = result * 31 + (this.userData == null ? 0 : this.userData.hashCode());
        result = result * 31 + (this.customData == null ? 0 : this.customData.hashCode());
        result = result * 31 + (this.eventSourceUrl == null ? 0 : this.eventSourceUrl.hashCode());
        result = result * 31 + (this.referrerUrl == null ? 0 : this.referrerUrl.hashCode());
        result = result * 31 + (this.isOptOut == null ? 0 : ((Object)this.isOptOut).hashCode());
        result = result * 31 + (this.eventId == null ? 0 : this.eventId.hashCode());
        result = result * 31 + (this.actionSource == null ? 0 : this.actionSource.hashCode());
        result = result * 31 + (this.dataProcessingOptions == null ? 0 : ((Object)this.dataProcessingOptions).hashCode());
        result = result * 31 + (this.dataProcessingOptionsCountry == null ? 0 : this.dataProcessingOptionsCountry.hashCode());
        result = result * 31 + (this.dataProcessingOptionsState == null ? 0 : this.dataProcessingOptionsState.hashCode());
        result = result * 31 + (this.appData == null ? 0 : this.appData.hashCode());
        result = result * 31 + (this.advancedMeasurementTable == null ? 0 : this.advancedMeasurementTable.hashCode());
        result = result * 31 + (this.eventMetaInfoData == null ? 0 : this.eventMetaInfoData.hashCode());
        result = result * 31 + (this.originalEventName == null ? 0 : this.originalEventName.hashCode());
        result = result * 31 + (this.testEventCode == null ? 0 : this.testEventCode.hashCode());
        result = result * 31 + (this.capigInstanceId == null ? 0 : this.capigInstanceId.hashCode());
        result = result * 31 + (this.platforms == null ? 0 : ((Object)this.platforms).hashCode());
        result = result * 31 + (this.automaticParameters == null ? 0 : this.automaticParameters.hashCode());
        result = result * 31 + (this._originalEventData == null ? 0 : this._originalEventData.hashCode());
        result = result * 31 + (this.messagingChannel == null ? 0 : this.messagingChannel.hashCode());
        result = result * 31 + (this._eventTime == null ? 0 : this._eventTime.hashCode());
        result = result * 31 + Boolean.hashCode(this._isWeb2app);
        result = result * 31 + (this._webToAppEventId == null ? 0 : this._webToAppEventId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServerSideEvent)) {
            return false;
        }
        ServerSideEvent serverSideEvent = (ServerSideEvent)other;
        if (!Intrinsics.areEqual((Object)this.eventName, (Object)serverSideEvent.eventName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.userData, (Object)serverSideEvent.userData)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.customData, (Object)serverSideEvent.customData)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventSourceUrl, (Object)serverSideEvent.eventSourceUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.referrerUrl, (Object)serverSideEvent.referrerUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isOptOut, (Object)serverSideEvent.isOptOut)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventId, (Object)serverSideEvent.eventId)) {
            return false;
        }
        if (this.actionSource != serverSideEvent.actionSource) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dataProcessingOptions, serverSideEvent.dataProcessingOptions)) {
            return false;
        }
        if (this.dataProcessingOptionsCountry != serverSideEvent.dataProcessingOptionsCountry) {
            return false;
        }
        if (this.dataProcessingOptionsState != serverSideEvent.dataProcessingOptionsState) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.appData, (Object)serverSideEvent.appData)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.advancedMeasurementTable, (Object)serverSideEvent.advancedMeasurementTable)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventMetaInfoData, (Object)serverSideEvent.eventMetaInfoData)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.originalEventName, (Object)serverSideEvent.originalEventName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.testEventCode, (Object)serverSideEvent.testEventCode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.capigInstanceId, (Object)serverSideEvent.capigInstanceId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.platforms, serverSideEvent.platforms)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.automaticParameters, (Object)serverSideEvent.automaticParameters)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this._originalEventData, (Object)serverSideEvent._originalEventData)) {
            return false;
        }
        if (this.messagingChannel != serverSideEvent.messagingChannel) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this._eventTime, (Object)serverSideEvent._eventTime)) {
            return false;
        }
        if (this._isWeb2app != serverSideEvent._isWeb2app) {
            return false;
        }
        return Intrinsics.areEqual((Object)this._webToAppEventId, (Object)serverSideEvent._webToAppEventId);
    }

    public ServerSideEvent() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 0xFFFFFF, null);
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @JsonInclude(value=JsonInclude.Include.NON_NULL)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bJ\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 b2\u00020\u0001:\u0001bB\u00e3\u0001\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r\u0012\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0003\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012(\b\u0003\u0010\u0013\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0015\u00a2\u0006\u0002\u0010\u0016J\u0010\u0010M\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u0011\u0010N\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rH\u00c6\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u0017\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011H\u00c6\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\tH\u00c6\u0003J)\u0010R\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0015H\u00c6\u0003J\u0010\u0010S\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u0010\u0010T\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u0010\u0010U\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u0010\u0010V\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u000b\u0010W\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u0011\u0010Z\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rH\u00c6\u0003J\u00ec\u0001\u0010[\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0016\b\u0003\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\t2(\b\u0003\u0010\u0013\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0015H\u00c6\u0001\u00a2\u0006\u0002\u0010\\J\u0013\u0010]\u001a\u00020\u00032\b\u0010^\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010_\u001a\u00020`H\u00d6\u0001J\t\u0010a\u001a\u00020\tH\u00d6\u0001R2\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0016\n\u0002\u0010\"\u0012\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0016\n\u0002\u0010\"\u0012\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R&\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0016\n\u0002\u0010\"\u0012\u0004\b+\u0010\u0018\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R,\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b.\u0010\u0018\u001a\u0004\b/\u00100\"\u0004\b1\u00102R(\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0016\n\u0002\u0010\"\u0012\u0004\b3\u0010\u0018\u001a\u0004\b4\u0010\u001f\"\u0004\b5\u0010!R(\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0016\n\u0002\u0010\"\u0012\u0004\b6\u0010\u0018\u001a\u0004\b7\u0010\u001f\"\u0004\b8\u0010!R&\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b9\u0010\u0018\u001a\u0004\b:\u0010(\"\u0004\b;\u0010*R&\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b<\u0010\u0018\u001a\u0004\b=\u0010(\"\u0004\b>\u0010*RD\u0010\u0013\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u00158\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b?\u0010\u0018\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR&\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bD\u0010\u0018\u001a\u0004\bE\u0010(\"\u0004\bF\u0010*R,\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bG\u0010\u0018\u001a\u0004\bH\u00100\"\u0004\bI\u00102R&\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bJ\u0010\u0018\u001a\u0004\bK\u0010(\"\u0004\bL\u0010*\u00a8\u0006c"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AppData;", "", "advertiserTrackingEnabled", "", "applicationTrackingEnabled", "considerViews", "includeDwellData", "includeVideoData", "installReferrer", "", "installerPackage", "receiptData", "urlSchemes", "", "extendedDeviceInfo", "windowsAttributionId", "aamKeys", "", "campaignIds", "operationalParameters", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/HashMap;)V", "getAamKeys$annotations", "()V", "getAamKeys", "()Ljava/util/Map;", "setAamKeys", "(Ljava/util/Map;)V", "getAdvertiserTrackingEnabled$annotations", "getAdvertiserTrackingEnabled", "()Ljava/lang/Boolean;", "setAdvertiserTrackingEnabled", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getApplicationTrackingEnabled$annotations", "getApplicationTrackingEnabled", "setApplicationTrackingEnabled", "getCampaignIds$annotations", "getCampaignIds", "()Ljava/lang/String;", "setCampaignIds", "(Ljava/lang/String;)V", "getConsiderViews$annotations", "getConsiderViews", "setConsiderViews", "getExtendedDeviceInfo$annotations", "getExtendedDeviceInfo", "()Ljava/util/List;", "setExtendedDeviceInfo", "(Ljava/util/List;)V", "getIncludeDwellData$annotations", "getIncludeDwellData", "setIncludeDwellData", "getIncludeVideoData$annotations", "getIncludeVideoData", "setIncludeVideoData", "getInstallReferrer$annotations", "getInstallReferrer", "setInstallReferrer", "getInstallerPackage$annotations", "getInstallerPackage", "setInstallerPackage", "getOperationalParameters$annotations", "getOperationalParameters", "()Ljava/util/HashMap;", "setOperationalParameters", "(Ljava/util/HashMap;)V", "getReceiptData$annotations", "getReceiptData", "setReceiptData", "getUrlSchemes$annotations", "getUrlSchemes", "setUrlSchemes", "getWindowsAttributionId$annotations", "getWindowsAttributionId", "setWindowsAttributionId", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/HashMap;)Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AppData;", "equals", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
    public static final class AppData {
        @NotNull
        public static final Companion Companion = new Companion(null);
        @Nullable
        private Boolean advertiserTrackingEnabled;
        @Nullable
        private Boolean applicationTrackingEnabled;
        @Nullable
        private Boolean considerViews;
        @Nullable
        private Boolean includeDwellData;
        @Nullable
        private Boolean includeVideoData;
        @Nullable
        private String installReferrer;
        @Nullable
        private String installerPackage;
        @Nullable
        private String receiptData;
        @Nullable
        private List<String> urlSchemes;
        @Nullable
        private List<String> extendedDeviceInfo;
        @Nullable
        private String windowsAttributionId;
        @Nullable
        private Map<String, String> aamKeys;
        @Nullable
        private String campaignIds;
        @Nullable
        private HashMap<String, Object> operationalParameters;

        public AppData(@JsonProperty(value="advertiser_tracking_enabled") @Nullable Boolean advertiserTrackingEnabled, @JsonProperty(value="application_tracking_enabled") @Nullable Boolean applicationTrackingEnabled, @JsonProperty(value="consider_views") @Nullable Boolean considerViews, @JsonProperty(value="include_dwell_data") @Nullable Boolean includeDwellData, @JsonProperty(value="include_video_data") @Nullable Boolean includeVideoData, @JsonProperty(value="install_referrer") @Nullable String installReferrer, @JsonProperty(value="installer_package") @Nullable String installerPackage, @JsonProperty(value="receipt_data") @Nullable String receiptData, @JsonProperty(value="url_schemes") @Nullable List<String> urlSchemes, @JsonProperty(value="extinfo") @Nullable List<String> extendedDeviceInfo, @JsonProperty(value="windows_attribution_id") @Nullable String windowsAttributionId, @JsonProperty(value="aam_keys") @Nullable Map<String, String> aamKeys, @JsonProperty(value="campaign_ids") @Nullable String campaignIds, @JsonProperty(value="operational_parameters") @Nullable HashMap<String, Object> operationalParameters) {
            this.advertiserTrackingEnabled = advertiserTrackingEnabled;
            this.applicationTrackingEnabled = applicationTrackingEnabled;
            this.considerViews = considerViews;
            this.includeDwellData = includeDwellData;
            this.includeVideoData = includeVideoData;
            this.installReferrer = installReferrer;
            this.installerPackage = installerPackage;
            this.receiptData = receiptData;
            this.urlSchemes = urlSchemes;
            this.extendedDeviceInfo = extendedDeviceInfo;
            this.windowsAttributionId = windowsAttributionId;
            this.aamKeys = aamKeys;
            this.campaignIds = campaignIds;
            this.operationalParameters = operationalParameters;
        }

        public /* synthetic */ AppData(Boolean bl, Boolean bl2, Boolean bl3, Boolean bl4, Boolean bl5, String string, String string2, String string3, List list, List list2, String string4, Map map, String string5, HashMap hashMap, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                bl = null;
            }
            if ((n & 2) != 0) {
                bl2 = null;
            }
            if ((n & 4) != 0) {
                bl3 = null;
            }
            if ((n & 8) != 0) {
                bl4 = null;
            }
            if ((n & 0x10) != 0) {
                bl5 = null;
            }
            if ((n & 0x20) != 0) {
                string = null;
            }
            if ((n & 0x40) != 0) {
                string2 = null;
            }
            if ((n & 0x80) != 0) {
                string3 = null;
            }
            if ((n & 0x100) != 0) {
                list = null;
            }
            if ((n & 0x200) != 0) {
                list2 = null;
            }
            if ((n & 0x400) != 0) {
                string4 = null;
            }
            if ((n & 0x800) != 0) {
                map = null;
            }
            if ((n & 0x1000) != 0) {
                string5 = null;
            }
            if ((n & 0x2000) != 0) {
                hashMap = null;
            }
            this(bl, bl2, bl3, bl4, bl5, string, string2, string3, list, list2, string4, map, string5, hashMap);
        }

        @Nullable
        public final Boolean getAdvertiserTrackingEnabled() {
            return this.advertiserTrackingEnabled;
        }

        public final void setAdvertiserTrackingEnabled(@Nullable Boolean bl) {
            this.advertiserTrackingEnabled = bl;
        }

        @ClientEventPropertyKey(keys={"advertiser_tracking_enabled"})
        public static /* synthetic */ void getAdvertiserTrackingEnabled$annotations() {
        }

        @Nullable
        public final Boolean getApplicationTrackingEnabled() {
            return this.applicationTrackingEnabled;
        }

        public final void setApplicationTrackingEnabled(@Nullable Boolean bl) {
            this.applicationTrackingEnabled = bl;
        }

        @ClientEventPropertyKey(keys={"application_tracking_enabled"})
        public static /* synthetic */ void getApplicationTrackingEnabled$annotations() {
        }

        @Nullable
        public final Boolean getConsiderViews() {
            return this.considerViews;
        }

        public final void setConsiderViews(@Nullable Boolean bl) {
            this.considerViews = bl;
        }

        @ClientEventPropertyKey(keys={"consider_views"})
        public static /* synthetic */ void getConsiderViews$annotations() {
        }

        @Nullable
        public final Boolean getIncludeDwellData() {
            return this.includeDwellData;
        }

        public final void setIncludeDwellData(@Nullable Boolean bl) {
            this.includeDwellData = bl;
        }

        @ClientEventPropertyKey(keys={"include_dwell_data"})
        public static /* synthetic */ void getIncludeDwellData$annotations() {
        }

        @Nullable
        public final Boolean getIncludeVideoData() {
            return this.includeVideoData;
        }

        public final void setIncludeVideoData(@Nullable Boolean bl) {
            this.includeVideoData = bl;
        }

        @ClientEventPropertyKey(keys={"include_video_data"})
        public static /* synthetic */ void getIncludeVideoData$annotations() {
        }

        @Nullable
        public final String getInstallReferrer() {
            return this.installReferrer;
        }

        public final void setInstallReferrer(@Nullable String string) {
            this.installReferrer = string;
        }

        @ClientEventPropertyKey(keys={"install_referrer"})
        public static /* synthetic */ void getInstallReferrer$annotations() {
        }

        @Nullable
        public final String getInstallerPackage() {
            return this.installerPackage;
        }

        public final void setInstallerPackage(@Nullable String string) {
            this.installerPackage = string;
        }

        @ClientEventPropertyKey(keys={"installer_package"})
        public static /* synthetic */ void getInstallerPackage$annotations() {
        }

        @Nullable
        public final String getReceiptData() {
            return this.receiptData;
        }

        public final void setReceiptData(@Nullable String string) {
            this.receiptData = string;
        }

        @ClientEventPropertyKey(keys={"receipt_data"})
        public static /* synthetic */ void getReceiptData$annotations() {
        }

        @Nullable
        public final List<String> getUrlSchemes() {
            return this.urlSchemes;
        }

        public final void setUrlSchemes(@Nullable List<String> list) {
            this.urlSchemes = list;
        }

        @ClientEventPropertyKey(keys={"url_schemes"})
        public static /* synthetic */ void getUrlSchemes$annotations() {
        }

        @Nullable
        public final List<String> getExtendedDeviceInfo() {
            return this.extendedDeviceInfo;
        }

        public final void setExtendedDeviceInfo(@Nullable List<String> list) {
            this.extendedDeviceInfo = list;
        }

        @ClientEventPropertyKey(keys={"extinfo"})
        public static /* synthetic */ void getExtendedDeviceInfo$annotations() {
        }

        @Nullable
        public final String getWindowsAttributionId() {
            return this.windowsAttributionId;
        }

        public final void setWindowsAttributionId(@Nullable String string) {
            this.windowsAttributionId = string;
        }

        @ClientEventPropertyKey(keys={"windows_attribution_id"})
        public static /* synthetic */ void getWindowsAttributionId$annotations() {
        }

        @Nullable
        public final Map<String, String> getAamKeys() {
            return this.aamKeys;
        }

        public final void setAamKeys(@Nullable Map<String, String> map) {
            this.aamKeys = map;
        }

        @ClientEventPropertyKey(keys={"aam_keys"})
        public static /* synthetic */ void getAamKeys$annotations() {
        }

        @Nullable
        public final String getCampaignIds() {
            return this.campaignIds;
        }

        public final void setCampaignIds(@Nullable String string) {
            this.campaignIds = string;
        }

        @ClientEventPropertyKey(keys={"campaign_ids"})
        public static /* synthetic */ void getCampaignIds$annotations() {
        }

        @Nullable
        public final HashMap<String, Object> getOperationalParameters() {
            return this.operationalParameters;
        }

        public final void setOperationalParameters(@Nullable HashMap<String, Object> hashMap) {
            this.operationalParameters = hashMap;
        }

        @ClientEventPropertyKey(keys={"operational_parameters"})
        public static /* synthetic */ void getOperationalParameters$annotations() {
        }

        @Nullable
        public final Boolean component1() {
            return this.advertiserTrackingEnabled;
        }

        @Nullable
        public final Boolean component2() {
            return this.applicationTrackingEnabled;
        }

        @Nullable
        public final Boolean component3() {
            return this.considerViews;
        }

        @Nullable
        public final Boolean component4() {
            return this.includeDwellData;
        }

        @Nullable
        public final Boolean component5() {
            return this.includeVideoData;
        }

        @Nullable
        public final String component6() {
            return this.installReferrer;
        }

        @Nullable
        public final String component7() {
            return this.installerPackage;
        }

        @Nullable
        public final String component8() {
            return this.receiptData;
        }

        @Nullable
        public final List<String> component9() {
            return this.urlSchemes;
        }

        @Nullable
        public final List<String> component10() {
            return this.extendedDeviceInfo;
        }

        @Nullable
        public final String component11() {
            return this.windowsAttributionId;
        }

        @Nullable
        public final Map<String, String> component12() {
            return this.aamKeys;
        }

        @Nullable
        public final String component13() {
            return this.campaignIds;
        }

        @Nullable
        public final HashMap<String, Object> component14() {
            return this.operationalParameters;
        }

        @NotNull
        public final AppData copy(@JsonProperty(value="advertiser_tracking_enabled") @Nullable Boolean advertiserTrackingEnabled, @JsonProperty(value="application_tracking_enabled") @Nullable Boolean applicationTrackingEnabled, @JsonProperty(value="consider_views") @Nullable Boolean considerViews, @JsonProperty(value="include_dwell_data") @Nullable Boolean includeDwellData, @JsonProperty(value="include_video_data") @Nullable Boolean includeVideoData, @JsonProperty(value="install_referrer") @Nullable String installReferrer, @JsonProperty(value="installer_package") @Nullable String installerPackage, @JsonProperty(value="receipt_data") @Nullable String receiptData, @JsonProperty(value="url_schemes") @Nullable List<String> urlSchemes, @JsonProperty(value="extinfo") @Nullable List<String> extendedDeviceInfo, @JsonProperty(value="windows_attribution_id") @Nullable String windowsAttributionId, @JsonProperty(value="aam_keys") @Nullable Map<String, String> aamKeys, @JsonProperty(value="campaign_ids") @Nullable String campaignIds, @JsonProperty(value="operational_parameters") @Nullable HashMap<String, Object> operationalParameters) {
            return new AppData(advertiserTrackingEnabled, applicationTrackingEnabled, considerViews, includeDwellData, includeVideoData, installReferrer, installerPackage, receiptData, urlSchemes, extendedDeviceInfo, windowsAttributionId, aamKeys, campaignIds, operationalParameters);
        }

        public static /* synthetic */ AppData copy$default(AppData appData, Boolean bl, Boolean bl2, Boolean bl3, Boolean bl4, Boolean bl5, String string, String string2, String string3, List list, List list2, String string4, Map map, String string5, HashMap hashMap, int n, Object object) {
            if ((n & 1) != 0) {
                bl = appData.advertiserTrackingEnabled;
            }
            if ((n & 2) != 0) {
                bl2 = appData.applicationTrackingEnabled;
            }
            if ((n & 4) != 0) {
                bl3 = appData.considerViews;
            }
            if ((n & 8) != 0) {
                bl4 = appData.includeDwellData;
            }
            if ((n & 0x10) != 0) {
                bl5 = appData.includeVideoData;
            }
            if ((n & 0x20) != 0) {
                string = appData.installReferrer;
            }
            if ((n & 0x40) != 0) {
                string2 = appData.installerPackage;
            }
            if ((n & 0x80) != 0) {
                string3 = appData.receiptData;
            }
            if ((n & 0x100) != 0) {
                list = appData.urlSchemes;
            }
            if ((n & 0x200) != 0) {
                list2 = appData.extendedDeviceInfo;
            }
            if ((n & 0x400) != 0) {
                string4 = appData.windowsAttributionId;
            }
            if ((n & 0x800) != 0) {
                map = appData.aamKeys;
            }
            if ((n & 0x1000) != 0) {
                string5 = appData.campaignIds;
            }
            if ((n & 0x2000) != 0) {
                hashMap = appData.operationalParameters;
            }
            return appData.copy(bl, bl2, bl3, bl4, bl5, string, string2, string3, list, list2, string4, map, string5, hashMap);
        }

        @NotNull
        public String toString() {
            return "AppData(advertiserTrackingEnabled=" + this.advertiserTrackingEnabled + ", applicationTrackingEnabled=" + this.applicationTrackingEnabled + ", considerViews=" + this.considerViews + ", includeDwellData=" + this.includeDwellData + ", includeVideoData=" + this.includeVideoData + ", installReferrer=" + this.installReferrer + ", installerPackage=" + this.installerPackage + ", receiptData=" + this.receiptData + ", urlSchemes=" + this.urlSchemes + ", extendedDeviceInfo=" + this.extendedDeviceInfo + ", windowsAttributionId=" + this.windowsAttributionId + ", aamKeys=" + this.aamKeys + ", campaignIds=" + this.campaignIds + ", operationalParameters=" + this.operationalParameters + ")";
        }

        public int hashCode() {
            int result = this.advertiserTrackingEnabled == null ? 0 : ((Object)this.advertiserTrackingEnabled).hashCode();
            result = result * 31 + (this.applicationTrackingEnabled == null ? 0 : ((Object)this.applicationTrackingEnabled).hashCode());
            result = result * 31 + (this.considerViews == null ? 0 : ((Object)this.considerViews).hashCode());
            result = result * 31 + (this.includeDwellData == null ? 0 : ((Object)this.includeDwellData).hashCode());
            result = result * 31 + (this.includeVideoData == null ? 0 : ((Object)this.includeVideoData).hashCode());
            result = result * 31 + (this.installReferrer == null ? 0 : this.installReferrer.hashCode());
            result = result * 31 + (this.installerPackage == null ? 0 : this.installerPackage.hashCode());
            result = result * 31 + (this.receiptData == null ? 0 : this.receiptData.hashCode());
            result = result * 31 + (this.urlSchemes == null ? 0 : ((Object)this.urlSchemes).hashCode());
            result = result * 31 + (this.extendedDeviceInfo == null ? 0 : ((Object)this.extendedDeviceInfo).hashCode());
            result = result * 31 + (this.windowsAttributionId == null ? 0 : this.windowsAttributionId.hashCode());
            result = result * 31 + (this.aamKeys == null ? 0 : ((Object)this.aamKeys).hashCode());
            result = result * 31 + (this.campaignIds == null ? 0 : this.campaignIds.hashCode());
            result = result * 31 + (this.operationalParameters == null ? 0 : this.operationalParameters.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppData)) {
                return false;
            }
            AppData appData = (AppData)other;
            if (!Intrinsics.areEqual((Object)this.advertiserTrackingEnabled, (Object)appData.advertiserTrackingEnabled)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.applicationTrackingEnabled, (Object)appData.applicationTrackingEnabled)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.considerViews, (Object)appData.considerViews)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.includeDwellData, (Object)appData.includeDwellData)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.includeVideoData, (Object)appData.includeVideoData)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.installReferrer, (Object)appData.installReferrer)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.installerPackage, (Object)appData.installerPackage)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.receiptData, (Object)appData.receiptData)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.urlSchemes, appData.urlSchemes)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.extendedDeviceInfo, appData.extendedDeviceInfo)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.windowsAttributionId, (Object)appData.windowsAttributionId)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.aamKeys, appData.aamKeys)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.campaignIds, (Object)appData.campaignIds)) {
                return false;
            }
            return Intrinsics.areEqual(this.operationalParameters, appData.operationalParameters);
        }

        public AppData() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AppData$Companion;", "", "()V", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
                this();
            }
        }
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @JsonInclude(value=JsonInclude.Include.NON_NULL)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AutomaticParameters;", "", "currency", "", "contents", "(Ljava/lang/String;Ljava/lang/String;)V", "getContents", "()Ljava/lang/String;", "setContents", "(Ljava/lang/String;)V", "getCurrency", "setCurrency", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
    public static final class AutomaticParameters {
        @NotNull
        public static final Companion Companion = new Companion(null);
        @Nullable
        private String currency;
        @Nullable
        private String contents;

        public AutomaticParameters(@JsonProperty(value="currency") @Nullable String currency, @JsonProperty(value="contents") @Nullable String contents) {
            this.currency = currency;
            this.contents = contents;
        }

        public /* synthetic */ AutomaticParameters(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                string = null;
            }
            if ((n & 2) != 0) {
                string2 = null;
            }
            this(string, string2);
        }

        @Nullable
        public final String getCurrency() {
            return this.currency;
        }

        public final void setCurrency(@Nullable String string) {
            this.currency = string;
        }

        @Nullable
        public final String getContents() {
            return this.contents;
        }

        public final void setContents(@Nullable String string) {
            this.contents = string;
        }

        @Nullable
        public final String component1() {
            return this.currency;
        }

        @Nullable
        public final String component2() {
            return this.contents;
        }

        @NotNull
        public final AutomaticParameters copy(@JsonProperty(value="currency") @Nullable String currency, @JsonProperty(value="contents") @Nullable String contents) {
            return new AutomaticParameters(currency, contents);
        }

        public static /* synthetic */ AutomaticParameters copy$default(AutomaticParameters automaticParameters, String string, String string2, int n, Object object) {
            if ((n & 1) != 0) {
                string = automaticParameters.currency;
            }
            if ((n & 2) != 0) {
                string2 = automaticParameters.contents;
            }
            return automaticParameters.copy(string, string2);
        }

        @NotNull
        public String toString() {
            return "AutomaticParameters(currency=" + this.currency + ", contents=" + this.contents + ")";
        }

        public int hashCode() {
            int result = this.currency == null ? 0 : this.currency.hashCode();
            result = result * 31 + (this.contents == null ? 0 : this.contents.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AutomaticParameters)) {
                return false;
            }
            AutomaticParameters automaticParameters = (AutomaticParameters)other;
            if (!Intrinsics.areEqual((Object)this.currency, (Object)automaticParameters.currency)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.contents, (Object)automaticParameters.contents);
        }

        public AutomaticParameters() {
            this(null, null, 3, null);
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AutomaticParameters$Companion;", "", "()V", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
                this();
            }
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$Companion;", "", "()V", "MILLIS_PER_SECOND", "", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @JsonInclude(value=JsonInclude.Include.NON_NULL)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 p2\u00020\u0001:\u0001pB\u00dd\u0001\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0016J\u001a\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u00c6\u0003J\u0011\u0010d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u00c6\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00e1\u0001\u0010h\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010i\u001a\u00020j2\b\u0010k\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J(\u0010l\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010-j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`.H\u0007J\t\u0010m\u001a\u00020nH\u00d6\u0001J\t\u0010o\u001a\u00020\u0003H\u00d6\u0001R&\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R&\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001a\"\u0004\b#\u0010\u001cR&\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b$\u0010\u0018\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R&\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b)\u0010\u0018\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR>\u0010,\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010-j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`.8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R&\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b3\u0010\u0018\u001a\u0004\b4\u0010\u001a\"\u0004\b5\u0010\u001cR&\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b6\u0010\u0018\u001a\u0004\b7\u0010\u001a\"\u0004\b8\u0010\u001cR&\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b9\u0010\u0018\u001a\u0004\b:\u0010\u001a\"\u0004\b;\u0010\u001cR&\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b<\u0010\u0018\u001a\u0004\b=\u0010\u001a\"\u0004\b>\u0010\u001cR&\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b?\u0010\u0018\u001a\u0004\b@\u0010\u001a\"\u0004\bA\u0010\u001cR&\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bB\u0010\u0018\u001a\u0004\bC\u0010\u001a\"\u0004\bD\u0010\u001cR&\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bE\u0010\u0018\u001a\u0004\bF\u0010\u001a\"\u0004\bG\u0010\u001cR&\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bH\u0010\u0018\u001a\u0004\bI\u0010\u001a\"\u0004\bJ\u0010\u001cR&\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bK\u0010\u0018\u001a\u0004\bL\u0010\u001a\"\u0004\bM\u0010\u001cR&\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bN\u0010\u0018\u001a\u0004\bO\u0010\u001a\"\u0004\bP\u0010\u001cR&\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bQ\u0010\u0018\u001a\u0004\bR\u0010\u001a\"\u0004\bS\u0010\u001c\u00a8\u0006q"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData;", "", "value", "", "currency", "contentName", "contentCategory", "contentIds", "", "contents", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/DynamicProductAdsProduct;", "contentType", "orderId", "predictedLtv", "numItems", "status", "searchString", "itemNumber", "deliveryCategory", "leadEventSource", "eventSource", "sgwEntityId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContentCategory$annotations", "()V", "getContentCategory", "()Ljava/lang/String;", "setContentCategory", "(Ljava/lang/String;)V", "getContentIds", "()Ljava/util/List;", "setContentIds", "(Ljava/util/List;)V", "getContentName$annotations", "getContentName", "setContentName", "getContentType$annotations", "getContentType", "setContentType", "getContents", "setContents", "getCurrency$annotations", "getCurrency", "setCurrency", "customProperties", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getCustomProperties", "()Ljava/util/HashMap;", "setCustomProperties", "(Ljava/util/HashMap;)V", "getDeliveryCategory$annotations", "getDeliveryCategory", "setDeliveryCategory", "getEventSource$annotations", "getEventSource", "setEventSource", "getItemNumber$annotations", "getItemNumber", "setItemNumber", "getLeadEventSource$annotations", "getLeadEventSource", "setLeadEventSource", "getNumItems$annotations", "getNumItems", "setNumItems", "getOrderId$annotations", "getOrderId", "setOrderId", "getPredictedLtv$annotations", "getPredictedLtv", "setPredictedLtv", "getSearchString$annotations", "getSearchString", "setSearchString", "getSgwEntityId$annotations", "getSgwEntityId", "setSgwEntityId", "getStatus$annotations", "getStatus", "setStatus", "getValue$annotations", "getValue", "setValue", "addProperty", "", "name", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "getProperties", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nServerSideEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerSideEvent.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,507:1\n1#2:508\n*E\n"})
    public static final class CustomData {
        @NotNull
        public static final Companion Companion = new Companion(null);
        @Nullable
        private String value;
        @Nullable
        private String currency;
        @Nullable
        private String contentName;
        @Nullable
        private String contentCategory;
        @Nullable
        private List<String> contentIds;
        @Nullable
        private List<DynamicProductAdsProduct> contents;
        @Nullable
        private String contentType;
        @Nullable
        private String orderId;
        @Nullable
        private String predictedLtv;
        @Nullable
        private String numItems;
        @Nullable
        private String status;
        @Nullable
        private String searchString;
        @Nullable
        private String itemNumber;
        @Nullable
        private String deliveryCategory;
        @Nullable
        private String leadEventSource;
        @Nullable
        private String eventSource;
        @Nullable
        private String sgwEntityId;
        @JsonIgnore
        @Nullable
        private HashMap<String, Object> customProperties;

        public CustomData(@JsonProperty(value="value") @Nullable String value, @JsonProperty(value="currency") @Nullable String currency, @JsonProperty(value="content_name") @Nullable String contentName, @JsonProperty(value="content_category") @Nullable String contentCategory, @JsonProperty(value="content_ids") @Nullable List<String> contentIds, @JsonProperty(value="contents") @Nullable List<DynamicProductAdsProduct> contents, @JsonProperty(value="content_type") @Nullable String contentType, @JsonProperty(value="order_id") @Nullable String orderId, @JsonProperty(value="predicted_ltv") @Nullable String predictedLtv, @JsonProperty(value="num_items") @Nullable String numItems, @JsonProperty(value="status") @Nullable String status, @JsonProperty(value="search_string") @Nullable String searchString, @JsonProperty(value="item_number") @Nullable String itemNumber, @JsonProperty(value="delivery_category") @Nullable String deliveryCategory, @JsonProperty(value="lead_event_source") @Nullable String leadEventSource, @JsonProperty(value="event_source") @Nullable String eventSource, @JsonProperty(value="sgw_entity_id") @Nullable String sgwEntityId) {
            this.value = value;
            this.currency = currency;
            this.contentName = contentName;
            this.contentCategory = contentCategory;
            this.contentIds = contentIds;
            this.contents = contents;
            this.contentType = contentType;
            this.orderId = orderId;
            this.predictedLtv = predictedLtv;
            this.numItems = numItems;
            this.status = status;
            this.searchString = searchString;
            this.itemNumber = itemNumber;
            this.deliveryCategory = deliveryCategory;
            this.leadEventSource = leadEventSource;
            this.eventSource = eventSource;
            this.sgwEntityId = sgwEntityId;
            this.customProperties = new HashMap();
        }

        public /* synthetic */ CustomData(String string, String string2, String string3, String string4, List list, List list2, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                string = null;
            }
            if ((n & 2) != 0) {
                string2 = null;
            }
            if ((n & 4) != 0) {
                string3 = null;
            }
            if ((n & 8) != 0) {
                string4 = null;
            }
            if ((n & 0x10) != 0) {
                list = null;
            }
            if ((n & 0x20) != 0) {
                list2 = null;
            }
            if ((n & 0x40) != 0) {
                string5 = null;
            }
            if ((n & 0x80) != 0) {
                string6 = null;
            }
            if ((n & 0x100) != 0) {
                string7 = null;
            }
            if ((n & 0x200) != 0) {
                string8 = null;
            }
            if ((n & 0x400) != 0) {
                string9 = null;
            }
            if ((n & 0x800) != 0) {
                string10 = null;
            }
            if ((n & 0x1000) != 0) {
                string11 = null;
            }
            if ((n & 0x2000) != 0) {
                string12 = null;
            }
            if ((n & 0x4000) != 0) {
                string13 = null;
            }
            if ((n & 0x8000) != 0) {
                string14 = null;
            }
            if ((n & 0x10000) != 0) {
                string15 = null;
            }
            this(string, string2, string3, string4, list, list2, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15);
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }

        public final void setValue(@Nullable String string) {
            this.value = string;
        }

        @ClientEventPropertyKey(keys={"value"})
        public static /* synthetic */ void getValue$annotations() {
        }

        @Nullable
        public final String getCurrency() {
            return this.currency;
        }

        public final void setCurrency(@Nullable String string) {
            this.currency = string;
        }

        @ClientEventPropertyKey(keys={"currency"})
        public static /* synthetic */ void getCurrency$annotations() {
        }

        @Nullable
        public final String getContentName() {
            return this.contentName;
        }

        public final void setContentName(@Nullable String string) {
            this.contentName = string;
        }

        @ClientEventPropertyKey(keys={"content_name"})
        public static /* synthetic */ void getContentName$annotations() {
        }

        @Nullable
        public final String getContentCategory() {
            return this.contentCategory;
        }

        public final void setContentCategory(@Nullable String string) {
            this.contentCategory = string;
        }

        @ClientEventPropertyKey(keys={"content_category"})
        public static /* synthetic */ void getContentCategory$annotations() {
        }

        @Nullable
        public final List<String> getContentIds() {
            return this.contentIds;
        }

        public final void setContentIds(@Nullable List<String> list) {
            this.contentIds = list;
        }

        @Nullable
        public final List<DynamicProductAdsProduct> getContents() {
            return this.contents;
        }

        public final void setContents(@Nullable List<DynamicProductAdsProduct> list) {
            this.contents = list;
        }

        @Nullable
        public final String getContentType() {
            return this.contentType;
        }

        public final void setContentType(@Nullable String string) {
            this.contentType = string;
        }

        @ClientEventPropertyKey(keys={"content_type"})
        public static /* synthetic */ void getContentType$annotations() {
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        public final void setOrderId(@Nullable String string) {
            this.orderId = string;
        }

        @ClientEventPropertyKey(keys={"order_id"})
        public static /* synthetic */ void getOrderId$annotations() {
        }

        @Nullable
        public final String getPredictedLtv() {
            return this.predictedLtv;
        }

        public final void setPredictedLtv(@Nullable String string) {
            this.predictedLtv = string;
        }

        @ClientEventPropertyKey(keys={"predicted_ltv"})
        public static /* synthetic */ void getPredictedLtv$annotations() {
        }

        @Nullable
        public final String getNumItems() {
            return this.numItems;
        }

        public final void setNumItems(@Nullable String string) {
            this.numItems = string;
        }

        @ClientEventPropertyKey(keys={"num_items"})
        public static /* synthetic */ void getNumItems$annotations() {
        }

        @Nullable
        public final String getStatus() {
            return this.status;
        }

        public final void setStatus(@Nullable String string) {
            this.status = string;
        }

        @ClientEventPropertyKey(keys={"status"})
        public static /* synthetic */ void getStatus$annotations() {
        }

        @Nullable
        public final String getSearchString() {
            return this.searchString;
        }

        public final void setSearchString(@Nullable String string) {
            this.searchString = string;
        }

        @ClientEventPropertyKey(keys={"search_string"})
        public static /* synthetic */ void getSearchString$annotations() {
        }

        @Nullable
        public final String getItemNumber() {
            return this.itemNumber;
        }

        public final void setItemNumber(@Nullable String string) {
            this.itemNumber = string;
        }

        @ClientEventPropertyKey(keys={"item_number"})
        public static /* synthetic */ void getItemNumber$annotations() {
        }

        @Nullable
        public final String getDeliveryCategory() {
            return this.deliveryCategory;
        }

        public final void setDeliveryCategory(@Nullable String string) {
            this.deliveryCategory = string;
        }

        @ClientEventPropertyKey(keys={"delivery_category"})
        public static /* synthetic */ void getDeliveryCategory$annotations() {
        }

        @Nullable
        public final String getLeadEventSource() {
            return this.leadEventSource;
        }

        public final void setLeadEventSource(@Nullable String string) {
            this.leadEventSource = string;
        }

        @ClientEventPropertyKey(keys={"lead_event_source"})
        public static /* synthetic */ void getLeadEventSource$annotations() {
        }

        @Nullable
        public final String getEventSource() {
            return this.eventSource;
        }

        public final void setEventSource(@Nullable String string) {
            this.eventSource = string;
        }

        @ClientEventPropertyKey(keys={"event_source"})
        public static /* synthetic */ void getEventSource$annotations() {
        }

        @Nullable
        public final String getSgwEntityId() {
            return this.sgwEntityId;
        }

        public final void setSgwEntityId(@Nullable String string) {
            this.sgwEntityId = string;
        }

        @ClientEventPropertyKey(keys={"sgw_entity_id"})
        public static /* synthetic */ void getSgwEntityId$annotations() {
        }

        @Nullable
        public final HashMap<String, Object> getCustomProperties() {
            return this.customProperties;
        }

        public final void setCustomProperties(@Nullable HashMap<String, Object> hashMap) {
            this.customProperties = hashMap;
        }

        @JsonAnyGetter
        @Nullable
        public final HashMap<String, Object> getProperties() {
            return this.customProperties;
        }

        @JsonAnySetter
        public final void addProperty(@NotNull String name, @Nullable Object value) {
            block1: {
                Intrinsics.checkNotNullParameter((Object)name, (String)"name");
                Object object = value;
                if (object == null) break block1;
                Object it = object;
                boolean bl = false;
                HashMap<String, Object> hashMap = this.customProperties;
                if (hashMap != null) {
                    hashMap.put(name, value);
                }
            }
        }

        @Nullable
        public final String component1() {
            return this.value;
        }

        @Nullable
        public final String component2() {
            return this.currency;
        }

        @Nullable
        public final String component3() {
            return this.contentName;
        }

        @Nullable
        public final String component4() {
            return this.contentCategory;
        }

        @Nullable
        public final List<String> component5() {
            return this.contentIds;
        }

        @Nullable
        public final List<DynamicProductAdsProduct> component6() {
            return this.contents;
        }

        @Nullable
        public final String component7() {
            return this.contentType;
        }

        @Nullable
        public final String component8() {
            return this.orderId;
        }

        @Nullable
        public final String component9() {
            return this.predictedLtv;
        }

        @Nullable
        public final String component10() {
            return this.numItems;
        }

        @Nullable
        public final String component11() {
            return this.status;
        }

        @Nullable
        public final String component12() {
            return this.searchString;
        }

        @Nullable
        public final String component13() {
            return this.itemNumber;
        }

        @Nullable
        public final String component14() {
            return this.deliveryCategory;
        }

        @Nullable
        public final String component15() {
            return this.leadEventSource;
        }

        @Nullable
        public final String component16() {
            return this.eventSource;
        }

        @Nullable
        public final String component17() {
            return this.sgwEntityId;
        }

        @NotNull
        public final CustomData copy(@JsonProperty(value="value") @Nullable String value, @JsonProperty(value="currency") @Nullable String currency, @JsonProperty(value="content_name") @Nullable String contentName, @JsonProperty(value="content_category") @Nullable String contentCategory, @JsonProperty(value="content_ids") @Nullable List<String> contentIds, @JsonProperty(value="contents") @Nullable List<DynamicProductAdsProduct> contents, @JsonProperty(value="content_type") @Nullable String contentType, @JsonProperty(value="order_id") @Nullable String orderId, @JsonProperty(value="predicted_ltv") @Nullable String predictedLtv, @JsonProperty(value="num_items") @Nullable String numItems, @JsonProperty(value="status") @Nullable String status, @JsonProperty(value="search_string") @Nullable String searchString, @JsonProperty(value="item_number") @Nullable String itemNumber, @JsonProperty(value="delivery_category") @Nullable String deliveryCategory, @JsonProperty(value="lead_event_source") @Nullable String leadEventSource, @JsonProperty(value="event_source") @Nullable String eventSource, @JsonProperty(value="sgw_entity_id") @Nullable String sgwEntityId) {
            return new CustomData(value, currency, contentName, contentCategory, contentIds, contents, contentType, orderId, predictedLtv, numItems, status, searchString, itemNumber, deliveryCategory, leadEventSource, eventSource, sgwEntityId);
        }

        public static /* synthetic */ CustomData copy$default(CustomData customData, String string, String string2, String string3, String string4, List list, List list2, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, int n, Object object) {
            if ((n & 1) != 0) {
                string = customData.value;
            }
            if ((n & 2) != 0) {
                string2 = customData.currency;
            }
            if ((n & 4) != 0) {
                string3 = customData.contentName;
            }
            if ((n & 8) != 0) {
                string4 = customData.contentCategory;
            }
            if ((n & 0x10) != 0) {
                list = customData.contentIds;
            }
            if ((n & 0x20) != 0) {
                list2 = customData.contents;
            }
            if ((n & 0x40) != 0) {
                string5 = customData.contentType;
            }
            if ((n & 0x80) != 0) {
                string6 = customData.orderId;
            }
            if ((n & 0x100) != 0) {
                string7 = customData.predictedLtv;
            }
            if ((n & 0x200) != 0) {
                string8 = customData.numItems;
            }
            if ((n & 0x400) != 0) {
                string9 = customData.status;
            }
            if ((n & 0x800) != 0) {
                string10 = customData.searchString;
            }
            if ((n & 0x1000) != 0) {
                string11 = customData.itemNumber;
            }
            if ((n & 0x2000) != 0) {
                string12 = customData.deliveryCategory;
            }
            if ((n & 0x4000) != 0) {
                string13 = customData.leadEventSource;
            }
            if ((n & 0x8000) != 0) {
                string14 = customData.eventSource;
            }
            if ((n & 0x10000) != 0) {
                string15 = customData.sgwEntityId;
            }
            return customData.copy(string, string2, string3, string4, list, list2, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15);
        }

        @NotNull
        public String toString() {
            return "CustomData(value=" + this.value + ", currency=" + this.currency + ", contentName=" + this.contentName + ", contentCategory=" + this.contentCategory + ", contentIds=" + this.contentIds + ", contents=" + this.contents + ", contentType=" + this.contentType + ", orderId=" + this.orderId + ", predictedLtv=" + this.predictedLtv + ", numItems=" + this.numItems + ", status=" + this.status + ", searchString=" + this.searchString + ", itemNumber=" + this.itemNumber + ", deliveryCategory=" + this.deliveryCategory + ", leadEventSource=" + this.leadEventSource + ", eventSource=" + this.eventSource + ", sgwEntityId=" + this.sgwEntityId + ")";
        }

        public int hashCode() {
            int result = this.value == null ? 0 : this.value.hashCode();
            result = result * 31 + (this.currency == null ? 0 : this.currency.hashCode());
            result = result * 31 + (this.contentName == null ? 0 : this.contentName.hashCode());
            result = result * 31 + (this.contentCategory == null ? 0 : this.contentCategory.hashCode());
            result = result * 31 + (this.contentIds == null ? 0 : ((Object)this.contentIds).hashCode());
            result = result * 31 + (this.contents == null ? 0 : ((Object)this.contents).hashCode());
            result = result * 31 + (this.contentType == null ? 0 : this.contentType.hashCode());
            result = result * 31 + (this.orderId == null ? 0 : this.orderId.hashCode());
            result = result * 31 + (this.predictedLtv == null ? 0 : this.predictedLtv.hashCode());
            result = result * 31 + (this.numItems == null ? 0 : this.numItems.hashCode());
            result = result * 31 + (this.status == null ? 0 : this.status.hashCode());
            result = result * 31 + (this.searchString == null ? 0 : this.searchString.hashCode());
            result = result * 31 + (this.itemNumber == null ? 0 : this.itemNumber.hashCode());
            result = result * 31 + (this.deliveryCategory == null ? 0 : this.deliveryCategory.hashCode());
            result = result * 31 + (this.leadEventSource == null ? 0 : this.leadEventSource.hashCode());
            result = result * 31 + (this.eventSource == null ? 0 : this.eventSource.hashCode());
            result = result * 31 + (this.sgwEntityId == null ? 0 : this.sgwEntityId.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomData)) {
                return false;
            }
            CustomData customData = (CustomData)other;
            if (!Intrinsics.areEqual((Object)this.value, (Object)customData.value)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.currency, (Object)customData.currency)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.contentName, (Object)customData.contentName)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.contentCategory, (Object)customData.contentCategory)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.contentIds, customData.contentIds)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.contents, customData.contents)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.contentType, (Object)customData.contentType)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.orderId, (Object)customData.orderId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.predictedLtv, (Object)customData.predictedLtv)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.numItems, (Object)customData.numItems)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.status, (Object)customData.status)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.searchString, (Object)customData.searchString)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.itemNumber, (Object)customData.itemNumber)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.deliveryCategory, (Object)customData.deliveryCategory)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.leadEventSource, (Object)customData.leadEventSource)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.eventSource, (Object)customData.eventSource)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.sgwEntityId, (Object)customData.sgwEntityId);
        }

        public CustomData() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData$Companion;", "", "()V", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
                this();
            }
        }
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @JsonInclude(value=JsonInclude.Include.NON_NULL)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001#B5\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J>\u0010\u001a\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\u0006\u0010!\u001a\u00020\u001dJ\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\f\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$OriginalEventData;", "", "eventName", "", "eventTime", "", "orderId", "eventId", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getEventId", "()Ljava/lang/String;", "setEventId", "(Ljava/lang/String;)V", "getEventName", "setEventName", "getEventTime", "()Ljava/lang/Long;", "setEventTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getOrderId", "setOrderId", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$OriginalEventData;", "equals", "", "other", "hashCode", "", "isEmpty", "toString", "Companion", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
    public static final class OriginalEventData {
        @NotNull
        public static final Companion Companion = new Companion(null);
        @Nullable
        private String eventName;
        @Nullable
        private Long eventTime;
        @Nullable
        private String orderId;
        @Nullable
        private String eventId;

        public OriginalEventData(@JsonProperty(value="event_name") @Nullable String eventName, @JsonProperty(value="event_time") @Nullable Long eventTime, @JsonProperty(value="order_id") @Nullable String orderId, @JsonProperty(value="event_id") @Nullable String eventId) {
            this.eventName = eventName;
            this.eventTime = eventTime;
            this.orderId = orderId;
            this.eventId = eventId;
        }

        public /* synthetic */ OriginalEventData(String string, Long l, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                string = null;
            }
            if ((n & 2) != 0) {
                l = null;
            }
            this(string, l, string2, string3);
        }

        @Nullable
        public final String getEventName() {
            return this.eventName;
        }

        public final void setEventName(@Nullable String string) {
            this.eventName = string;
        }

        @Nullable
        public final Long getEventTime() {
            return this.eventTime;
        }

        public final void setEventTime(@Nullable Long l) {
            this.eventTime = l;
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        public final void setOrderId(@Nullable String string) {
            this.orderId = string;
        }

        @Nullable
        public final String getEventId() {
            return this.eventId;
        }

        public final void setEventId(@Nullable String string) {
            this.eventId = string;
        }

        public final boolean isEmpty() {
            return this.eventName == null && this.eventTime == null && this.orderId == null && this.eventId == null;
        }

        @Nullable
        public final String component1() {
            return this.eventName;
        }

        @Nullable
        public final Long component2() {
            return this.eventTime;
        }

        @Nullable
        public final String component3() {
            return this.orderId;
        }

        @Nullable
        public final String component4() {
            return this.eventId;
        }

        @NotNull
        public final OriginalEventData copy(@JsonProperty(value="event_name") @Nullable String eventName, @JsonProperty(value="event_time") @Nullable Long eventTime, @JsonProperty(value="order_id") @Nullable String orderId, @JsonProperty(value="event_id") @Nullable String eventId) {
            return new OriginalEventData(eventName, eventTime, orderId, eventId);
        }

        public static /* synthetic */ OriginalEventData copy$default(OriginalEventData originalEventData, String string, Long l, String string2, String string3, int n, Object object) {
            if ((n & 1) != 0) {
                string = originalEventData.eventName;
            }
            if ((n & 2) != 0) {
                l = originalEventData.eventTime;
            }
            if ((n & 4) != 0) {
                string2 = originalEventData.orderId;
            }
            if ((n & 8) != 0) {
                string3 = originalEventData.eventId;
            }
            return originalEventData.copy(string, l, string2, string3);
        }

        @NotNull
        public String toString() {
            return "OriginalEventData(eventName=" + this.eventName + ", eventTime=" + this.eventTime + ", orderId=" + this.orderId + ", eventId=" + this.eventId + ")";
        }

        public int hashCode() {
            int result = this.eventName == null ? 0 : this.eventName.hashCode();
            result = result * 31 + (this.eventTime == null ? 0 : ((Object)this.eventTime).hashCode());
            result = result * 31 + (this.orderId == null ? 0 : this.orderId.hashCode());
            result = result * 31 + (this.eventId == null ? 0 : this.eventId.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OriginalEventData)) {
                return false;
            }
            OriginalEventData originalEventData = (OriginalEventData)other;
            if (!Intrinsics.areEqual((Object)this.eventName, (Object)originalEventData.eventName)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.eventTime, (Object)originalEventData.eventTime)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.orderId, (Object)originalEventData.orderId)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.eventId, (Object)originalEventData.eventId);
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$OriginalEventData$Companion;", "", "()V", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
                this();
            }
        }
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @JsonInclude(value=JsonInclude.Include.NON_NULL)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ2\u0010\u0016\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0005H\u00d6\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u0012\u0010\u000b\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$StoreData;", "", "brandPageId", "", "storeCode", "", "storePageId", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;)V", "getBrandPageId", "()Ljava/lang/Long;", "setBrandPageId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getStoreCode", "()Ljava/lang/String;", "setStoreCode", "(Ljava/lang/String;)V", "getStorePageId", "setStorePageId", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;)Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$StoreData;", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
    public static final class StoreData {
        @Nullable
        private Long brandPageId;
        @Nullable
        private String storeCode;
        @Nullable
        private Long storePageId;

        public StoreData(@JsonProperty(value="brand_page_id") @Nullable Long brandPageId, @JsonProperty(value="store_code") @Nullable String storeCode, @JsonProperty(value="store_page_id") @Nullable Long storePageId) {
            this.brandPageId = brandPageId;
            this.storeCode = storeCode;
            this.storePageId = storePageId;
        }

        public /* synthetic */ StoreData(Long l, String string, Long l2, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                l = null;
            }
            if ((n & 2) != 0) {
                string = null;
            }
            if ((n & 4) != 0) {
                l2 = null;
            }
            this(l, string, l2);
        }

        @Nullable
        public final Long getBrandPageId() {
            return this.brandPageId;
        }

        public final void setBrandPageId(@Nullable Long l) {
            this.brandPageId = l;
        }

        @Nullable
        public final String getStoreCode() {
            return this.storeCode;
        }

        public final void setStoreCode(@Nullable String string) {
            this.storeCode = string;
        }

        @Nullable
        public final Long getStorePageId() {
            return this.storePageId;
        }

        public final void setStorePageId(@Nullable Long l) {
            this.storePageId = l;
        }

        @Nullable
        public final Long component1() {
            return this.brandPageId;
        }

        @Nullable
        public final String component2() {
            return this.storeCode;
        }

        @Nullable
        public final Long component3() {
            return this.storePageId;
        }

        @NotNull
        public final StoreData copy(@JsonProperty(value="brand_page_id") @Nullable Long brandPageId, @JsonProperty(value="store_code") @Nullable String storeCode, @JsonProperty(value="store_page_id") @Nullable Long storePageId) {
            return new StoreData(brandPageId, storeCode, storePageId);
        }

        public static /* synthetic */ StoreData copy$default(StoreData storeData, Long l, String string, Long l2, int n, Object object) {
            if ((n & 1) != 0) {
                l = storeData.brandPageId;
            }
            if ((n & 2) != 0) {
                string = storeData.storeCode;
            }
            if ((n & 4) != 0) {
                l2 = storeData.storePageId;
            }
            return storeData.copy(l, string, l2);
        }

        @NotNull
        public String toString() {
            return "StoreData(brandPageId=" + this.brandPageId + ", storeCode=" + this.storeCode + ", storePageId=" + this.storePageId + ")";
        }

        public int hashCode() {
            int result = this.brandPageId == null ? 0 : ((Object)this.brandPageId).hashCode();
            result = result * 31 + (this.storeCode == null ? 0 : this.storeCode.hashCode());
            result = result * 31 + (this.storePageId == null ? 0 : ((Object)this.storePageId).hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoreData)) {
                return false;
            }
            StoreData storeData = (StoreData)other;
            if (!Intrinsics.areEqual((Object)this.brandPageId, (Object)storeData.brandPageId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.storeCode, (Object)storeData.storeCode)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.storePageId, (Object)storeData.storePageId);
        }

        public StoreData() {
            this(null, null, null, 7, null);
        }
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @JsonInclude(value=JsonInclude.Include.NON_EMPTY)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\br\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u0096\u00012\u00020\u0001:\u0002\u0096\u0001B\u0089\u0003\u0012\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0003\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0003\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0003\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0003\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0003\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0003\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010!J\u000f\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000f\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000f\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u001eH\u00c6\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u0010\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0010\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0010\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0010\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0010\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0010\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0010\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u008e\u0003\u0010\u008f\u0001\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u000e\b\u0003\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u0004H\u00c6\u0001J\u0016\u0010\u0090\u0001\u001a\u00030\u0091\u00012\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u000b\u0010\u0093\u0001\u001a\u00030\u0094\u0001H\u00d6\u0001J\n\u0010\u0095\u0001\u001a\u00020\u0004H\u00d6\u0001R&\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R&\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010%\"\u0004\b,\u0010'R*\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b-\u0010#\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b2\u0010%\"\u0004\b3\u0010'R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b4\u0010%\"\u0004\b5\u0010'R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b6\u0010%\"\u0004\b7\u0010'R*\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b8\u0010#\u001a\u0004\b9\u0010/\"\u0004\b:\u00101R\u001c\u0010 \u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b;\u0010%\"\u0004\b<\u0010'R*\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b=\u0010#\u001a\u0004\b>\u0010/\"\u0004\b?\u00101R*\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b@\u0010#\u001a\u0004\bA\u0010/\"\u0004\bB\u00101R*\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bC\u0010#\u001a\u0004\bD\u0010/\"\u0004\bE\u00101R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bF\u0010%\"\u0004\bG\u0010'R*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bH\u0010#\u001a\u0004\bI\u0010/\"\u0004\bJ\u00101R*\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bK\u0010#\u001a\u0004\bL\u0010/\"\u0004\bM\u00101R*\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bN\u0010#\u001a\u0004\bO\u0010/\"\u0004\bP\u00101R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010%\"\u0004\bR\u0010'R*\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bS\u0010#\u001a\u0004\bT\u0010/\"\u0004\bU\u00101R*\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bV\u0010#\u001a\u0004\bW\u0010/\"\u0004\bX\u00101R&\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bY\u0010#\u001a\u0004\bZ\u0010%\"\u0004\b[\u0010'R&\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b\\\u0010#\u001a\u0004\b]\u0010%\"\u0004\b^\u0010'R&\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b_\u0010#\u001a\u0004\b`\u0010%\"\u0004\ba\u0010'R*\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bb\u0010#\u001a\u0004\bc\u0010/\"\u0004\bd\u00101R*\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\be\u0010#\u001a\u0004\bf\u0010/\"\u0004\bg\u00101R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bh\u0010%\"\u0004\bi\u0010'R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bn\u0010%\"\u0004\bo\u0010'R*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bp\u0010#\u001a\u0004\bq\u0010/\"\u0004\br\u00101\u00a8\u0006\u0097\u0001"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData;", "", "email", "", "", "phone", "gender", "lastName", "firstName", "city", "state", "zip", "country", "dateOfBirth", "madId", "mobileCookie", "appUserId", "anonid", "pageScopedUserid", "partnerName", "partnerId", "externalId", "clientIpAddress", "clientUserAgent", "clickId", "browserId", "subscriptionId", "leadId", "fbLoginId", "userAgentClientHints", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/UserAgentClientHints;", "whatsAppBusinessAccountId", "ctwaClid", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/UserAgentClientHints;Ljava/lang/String;Ljava/lang/String;)V", "getAnonid$annotations", "()V", "getAnonid", "()Ljava/lang/String;", "setAnonid", "(Ljava/lang/String;)V", "getAppUserId$annotations", "getAppUserId", "setAppUserId", "getBrowserId", "setBrowserId", "getCity$annotations", "getCity", "()Ljava/util/List;", "setCity", "(Ljava/util/List;)V", "getClickId", "setClickId", "getClientIpAddress", "setClientIpAddress", "getClientUserAgent", "setClientUserAgent", "getCountry$annotations", "getCountry", "setCountry", "getCtwaClid", "setCtwaClid", "getDateOfBirth$annotations", "getDateOfBirth", "setDateOfBirth", "getEmail$annotations", "getEmail", "setEmail", "getExternalId$annotations", "getExternalId", "setExternalId", "getFbLoginId", "setFbLoginId", "getFirstName$annotations", "getFirstName", "setFirstName", "getGender$annotations", "getGender", "setGender", "getLastName$annotations", "getLastName", "setLastName", "getLeadId", "setLeadId", "getMadId$annotations", "getMadId", "setMadId", "getMobileCookie$annotations", "getMobileCookie", "setMobileCookie", "getPageScopedUserid$annotations", "getPageScopedUserid", "setPageScopedUserid", "getPartnerId$annotations", "getPartnerId", "setPartnerId", "getPartnerName$annotations", "getPartnerName", "setPartnerName", "getPhone$annotations", "getPhone", "setPhone", "getState$annotations", "getState", "setState", "getSubscriptionId", "setSubscriptionId", "getUserAgentClientHints", "()Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/UserAgentClientHints;", "setUserAgentClientHints", "(Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/UserAgentClientHints;)V", "getWhatsAppBusinessAccountId", "setWhatsAppBusinessAccountId", "getZip$annotations", "getZip", "setZip", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
    public static final class UserData {
        @NotNull
        public static final Companion Companion = new Companion(null);
        @NotNull
        private List<String> email;
        @NotNull
        private List<String> phone;
        @NotNull
        private List<String> gender;
        @NotNull
        private List<String> lastName;
        @NotNull
        private List<String> firstName;
        @NotNull
        private List<String> city;
        @NotNull
        private List<String> state;
        @NotNull
        private List<String> zip;
        @NotNull
        private List<String> country;
        @NotNull
        private List<String> dateOfBirth;
        @NotNull
        private List<String> madId;
        @NotNull
        private List<String> mobileCookie;
        @Nullable
        private String appUserId;
        @Nullable
        private String anonid;
        @Nullable
        private String pageScopedUserid;
        @Nullable
        private String partnerName;
        @Nullable
        private String partnerId;
        @NotNull
        private List<String> externalId;
        @Nullable
        private String clientIpAddress;
        @Nullable
        private String clientUserAgent;
        @Nullable
        private String clickId;
        @Nullable
        private String browserId;
        @Nullable
        private String subscriptionId;
        @Nullable
        private String leadId;
        @Nullable
        private String fbLoginId;
        @Nullable
        private UserAgentClientHints userAgentClientHints;
        @Nullable
        private String whatsAppBusinessAccountId;
        @Nullable
        private String ctwaClid;

        public UserData(@JsonProperty(value="em") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> email, @JsonProperty(value="ph") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> phone, @JsonProperty(value="ge") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> gender, @JsonProperty(value="ln") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> lastName, @JsonProperty(value="fn") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> firstName, @JsonProperty(value="ct") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> city, @JsonProperty(value="st") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> state, @JsonProperty(value="zp") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> zip, @JsonProperty(value="country") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> country, @JsonProperty(value="db") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> dateOfBirth, @JsonProperty(value="madid") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> madId, @JsonProperty(value="mobile_cookie") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> mobileCookie, @JsonProperty(value="app_user_id") @Nullable String appUserId, @JsonProperty(value="anon_id") @Nullable String anonid, @JsonProperty(value="page_scoped_user_id") @Nullable String pageScopedUserid, @JsonProperty(value="partner_name") @Nullable String partnerName, @JsonProperty(value="partner_id") @Nullable String partnerId, @JsonProperty(value="external_id") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> externalId, @JsonProperty(value="client_ip_address") @Nullable String clientIpAddress, @JsonProperty(value="client_user_agent") @Nullable String clientUserAgent, @JsonProperty(value="fbc") @Nullable String clickId, @JsonProperty(value="fbp") @Nullable String browserId, @JsonProperty(value="subscription_id") @Nullable String subscriptionId, @JsonProperty(value="lead_id") @Nullable String leadId, @JsonProperty(value="fb_login_id") @Nullable String fbLoginId, @JsonProperty(value="user_agent_client_hints") @Nullable UserAgentClientHints userAgentClientHints, @JsonProperty(value="whatsapp_business_account_id") @Nullable String whatsAppBusinessAccountId, @JsonProperty(value="ctwa_clid") @Nullable String ctwaClid) {
            Intrinsics.checkNotNullParameter(email, (String)"email");
            Intrinsics.checkNotNullParameter(phone, (String)"phone");
            Intrinsics.checkNotNullParameter(gender, (String)"gender");
            Intrinsics.checkNotNullParameter(lastName, (String)"lastName");
            Intrinsics.checkNotNullParameter(firstName, (String)"firstName");
            Intrinsics.checkNotNullParameter(city, (String)"city");
            Intrinsics.checkNotNullParameter(state, (String)"state");
            Intrinsics.checkNotNullParameter(zip, (String)"zip");
            Intrinsics.checkNotNullParameter(country, (String)"country");
            Intrinsics.checkNotNullParameter(dateOfBirth, (String)"dateOfBirth");
            Intrinsics.checkNotNullParameter(madId, (String)"madId");
            Intrinsics.checkNotNullParameter(mobileCookie, (String)"mobileCookie");
            Intrinsics.checkNotNullParameter(externalId, (String)"externalId");
            this.email = email;
            this.phone = phone;
            this.gender = gender;
            this.lastName = lastName;
            this.firstName = firstName;
            this.city = city;
            this.state = state;
            this.zip = zip;
            this.country = country;
            this.dateOfBirth = dateOfBirth;
            this.madId = madId;
            this.mobileCookie = mobileCookie;
            this.appUserId = appUserId;
            this.anonid = anonid;
            this.pageScopedUserid = pageScopedUserid;
            this.partnerName = partnerName;
            this.partnerId = partnerId;
            this.externalId = externalId;
            this.clientIpAddress = clientIpAddress;
            this.clientUserAgent = clientUserAgent;
            this.clickId = clickId;
            this.browserId = browserId;
            this.subscriptionId = subscriptionId;
            this.leadId = leadId;
            this.fbLoginId = fbLoginId;
            this.userAgentClientHints = userAgentClientHints;
            this.whatsAppBusinessAccountId = whatsAppBusinessAccountId;
            this.ctwaClid = ctwaClid;
        }

        public /* synthetic */ UserData(List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11, List list12, String string, String string2, String string3, String string4, String string5, List list13, String string6, String string7, String string8, String string9, String string10, String string11, String string12, UserAgentClientHints userAgentClientHints, String string13, String string14, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                list = CollectionsKt.emptyList();
            }
            if ((n & 2) != 0) {
                list2 = CollectionsKt.emptyList();
            }
            if ((n & 4) != 0) {
                list3 = CollectionsKt.emptyList();
            }
            if ((n & 8) != 0) {
                list4 = CollectionsKt.emptyList();
            }
            if ((n & 0x10) != 0) {
                list5 = CollectionsKt.emptyList();
            }
            if ((n & 0x20) != 0) {
                list6 = CollectionsKt.emptyList();
            }
            if ((n & 0x40) != 0) {
                list7 = CollectionsKt.emptyList();
            }
            if ((n & 0x80) != 0) {
                list8 = CollectionsKt.emptyList();
            }
            if ((n & 0x100) != 0) {
                list9 = CollectionsKt.emptyList();
            }
            if ((n & 0x200) != 0) {
                list10 = CollectionsKt.emptyList();
            }
            if ((n & 0x400) != 0) {
                list11 = CollectionsKt.emptyList();
            }
            if ((n & 0x800) != 0) {
                list12 = CollectionsKt.emptyList();
            }
            if ((n & 0x1000) != 0) {
                string = null;
            }
            if ((n & 0x2000) != 0) {
                string2 = null;
            }
            if ((n & 0x4000) != 0) {
                string3 = null;
            }
            if ((n & 0x8000) != 0) {
                string4 = null;
            }
            if ((n & 0x10000) != 0) {
                string5 = null;
            }
            if ((n & 0x20000) != 0) {
                list13 = CollectionsKt.emptyList();
            }
            if ((n & 0x40000) != 0) {
                string6 = null;
            }
            if ((n & 0x80000) != 0) {
                string7 = null;
            }
            if ((n & 0x100000) != 0) {
                string8 = null;
            }
            if ((n & 0x200000) != 0) {
                string9 = null;
            }
            if ((n & 0x400000) != 0) {
                string10 = null;
            }
            if ((n & 0x800000) != 0) {
                string11 = null;
            }
            if ((n & 0x1000000) != 0) {
                string12 = null;
            }
            if ((n & 0x2000000) != 0) {
                userAgentClientHints = null;
            }
            if ((n & 0x4000000) != 0) {
                string13 = null;
            }
            if ((n & 0x8000000) != 0) {
                string14 = null;
            }
            this(list, list2, list3, list4, list5, list6, list7, list8, list9, list10, list11, list12, string, string2, string3, string4, string5, list13, string6, string7, string8, string9, string10, string11, string12, userAgentClientHints, string13, string14);
        }

        @NotNull
        public final List<String> getEmail() {
            return this.email;
        }

        public final void setEmail(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
            this.email = list;
        }

        @ClientEventPropertyKey(keys={"em", "email"})
        @UserDataFieldRule(normalizers={TextNormalizer.TRIM, TextNormalizer.TO_LOWERCASE}, validator=TextValidator.VALID_EMAIL, hashBeforeSendingMeta=true)
        public static /* synthetic */ void getEmail$annotations() {
        }

        @NotNull
        public final List<String> getPhone() {
            return this.phone;
        }

        public final void setPhone(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
            this.phone = list;
        }

        @ClientEventPropertyKey(keys={"ph", "phone"})
        @UserDataFieldRule(normalizers={TextNormalizer.RETAIN_NUMERIC, TextNormalizer.REMOVE_LEADING_ZEROS}, validator=TextValidator.NON_EMPTY, hashBeforeSendingMeta=true)
        public static /* synthetic */ void getPhone$annotations() {
        }

        @NotNull
        public final List<String> getGender() {
            return this.gender;
        }

        public final void setGender(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
            this.gender = list;
        }

        @ClientEventPropertyKey(keys={"ge", "gender"})
        @UserDataFieldRule(normalizers={TextNormalizer.TRIM, TextNormalizer.TO_LOWERCASE}, validator=TextValidator.GENDER, hashBeforeSendingMeta=true)
        public static /* synthetic */ void getGender$annotations() {
        }

        @NotNull
        public final List<String> getLastName() {
            return this.lastName;
        }

        public final void setLastName(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
            this.lastName = list;
        }

        @ClientEventPropertyKey(keys={"ln", "lastname"})
        @UserDataFieldRule(normalizers={TextNormalizer.TRIM, TextNormalizer.TO_LOWERCASE}, validator=TextValidator.NON_EMPTY, hashBeforeSendingMeta=true)
        public static /* synthetic */ void getLastName$annotations() {
        }

        @NotNull
        public final List<String> getFirstName() {
            return this.firstName;
        }

        public final void setFirstName(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
            this.firstName = list;
        }

        @ClientEventPropertyKey(keys={"fn", "firstname"})
        @UserDataFieldRule(normalizers={TextNormalizer.TRIM, TextNormalizer.TO_LOWERCASE}, validator=TextValidator.NON_EMPTY, hashBeforeSendingMeta=true)
        public static /* synthetic */ void getFirstName$annotations() {
        }

        @NotNull
        public final List<String> getCity() {
            return this.city;
        }

        public final void setCity(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
            this.city = list;
        }

        @ClientEventPropertyKey(keys={"ct", "city"})
        @UserDataFieldRule(normalizers={TextNormalizer.TRIM, TextNormalizer.TO_LOWERCASE, TextNormalizer.RETAIN_ALPHABETIC}, validator=TextValidator.NON_EMPTY, hashBeforeSendingMeta=true)
        public static /* synthetic */ void getCity$annotations() {
        }

        @NotNull
        public final List<String> getState() {
            return this.state;
        }

        public final void setState(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
            this.state = list;
        }

        @ClientEventPropertyKey(keys={"st", "state"})
        @UserDataFieldRule(normalizers={TextNormalizer.TRIM, TextNormalizer.TO_LOWERCASE, TextNormalizer.RETAIN_ALPHABETIC}, validator=TextValidator.NON_EMPTY, hashBeforeSendingMeta=true)
        public static /* synthetic */ void getState$annotations() {
        }

        @NotNull
        public final List<String> getZip() {
            return this.zip;
        }

        public final void setZip(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
            this.zip = list;
        }

        @ClientEventPropertyKey(keys={"zp", "zip", "postal"})
        @UserDataFieldRule(normalizers={TextNormalizer.STANDARDIZE_ZIP_CODE}, validator=TextValidator.NON_EMPTY, hashBeforeSendingMeta=true)
        public static /* synthetic */ void getZip$annotations() {
        }

        @NotNull
        public final List<String> getCountry() {
            return this.country;
        }

        public final void setCountry(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
            this.country = list;
        }

        @ClientEventPropertyKey(keys={"country"})
        @UserDataFieldRule(normalizers={TextNormalizer.TRIM, TextNormalizer.TO_LOWERCASE}, validator=TextValidator.TWO_LETTER_COUNTRY_CODE, hashBeforeSendingMeta=true)
        public static /* synthetic */ void getCountry$annotations() {
        }

        @NotNull
        public final List<String> getDateOfBirth() {
            return this.dateOfBirth;
        }

        public final void setDateOfBirth(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
            this.dateOfBirth = list;
        }

        @UserDataFieldRule(normalizers={TextNormalizer.TRIM}, validator=TextValidator.DATE_YYYYMMDD, hashBeforeSendingMeta=true)
        @ClientEventPropertyKey(keys={"db", "dob", "dateofbirth"})
        public static /* synthetic */ void getDateOfBirth$annotations() {
        }

        @NotNull
        public final List<String> getMadId() {
            return this.madId;
        }

        public final void setMadId(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
            this.madId = list;
        }

        @ClientEventPropertyKey(keys={"madid", "mad_id"})
        @UserDataFieldRule(normalizers={TextNormalizer.TRIM}, validator=TextValidator.NON_EMPTY, hashBeforeSendingMeta=false)
        public static /* synthetic */ void getMadId$annotations() {
        }

        @NotNull
        public final List<String> getMobileCookie() {
            return this.mobileCookie;
        }

        public final void setMobileCookie(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
            this.mobileCookie = list;
        }

        @ClientEventPropertyKey(keys={"mobile_cookie"})
        @UserDataFieldRule(normalizers={TextNormalizer.TRIM}, validator=TextValidator.NON_EMPTY, hashBeforeSendingMeta=false)
        public static /* synthetic */ void getMobileCookie$annotations() {
        }

        @Nullable
        public final String getAppUserId() {
            return this.appUserId;
        }

        public final void setAppUserId(@Nullable String string) {
            this.appUserId = string;
        }

        @UserDataFieldRule(normalizers={TextNormalizer.TRIM, TextNormalizer.TO_LOWERCASE}, validator=TextValidator.NON_EMPTY, hashBeforeSendingMeta=false)
        public static /* synthetic */ void getAppUserId$annotations() {
        }

        @Nullable
        public final String getAnonid() {
            return this.anonid;
        }

        public final void setAnonid(@Nullable String string) {
            this.anonid = string;
        }

        @UserDataFieldRule(normalizers={TextNormalizer.TRIM}, validator=TextValidator.NON_EMPTY, hashBeforeSendingMeta=false)
        public static /* synthetic */ void getAnonid$annotations() {
        }

        @Nullable
        public final String getPageScopedUserid() {
            return this.pageScopedUserid;
        }

        public final void setPageScopedUserid(@Nullable String string) {
            this.pageScopedUserid = string;
        }

        @UserDataFieldRule(normalizers={TextNormalizer.TRIM}, validator=TextValidator.NON_EMPTY_DIGITS, hashBeforeSendingMeta=false)
        public static /* synthetic */ void getPageScopedUserid$annotations() {
        }

        @Nullable
        public final String getPartnerName() {
            return this.partnerName;
        }

        public final void setPartnerName(@Nullable String string) {
            this.partnerName = string;
        }

        @UserDataFieldRule(normalizers={TextNormalizer.TRIM, TextNormalizer.TO_LOWERCASE}, validator=TextValidator.NON_EMPTY, hashBeforeSendingMeta=false)
        public static /* synthetic */ void getPartnerName$annotations() {
        }

        @Nullable
        public final String getPartnerId() {
            return this.partnerId;
        }

        public final void setPartnerId(@Nullable String string) {
            this.partnerId = string;
        }

        @UserDataFieldRule(normalizers={TextNormalizer.TRIM, TextNormalizer.TO_LOWERCASE}, validator=TextValidator.NON_EMPTY, hashBeforeSendingMeta=false)
        public static /* synthetic */ void getPartnerId$annotations() {
        }

        @NotNull
        public final List<String> getExternalId() {
            return this.externalId;
        }

        public final void setExternalId(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
            this.externalId = list;
        }

        @ClientEventPropertyKey(keys={"external_id", "extern_id"})
        public static /* synthetic */ void getExternalId$annotations() {
        }

        @Nullable
        public final String getClientIpAddress() {
            return this.clientIpAddress;
        }

        public final void setClientIpAddress(@Nullable String string) {
            this.clientIpAddress = string;
        }

        @Nullable
        public final String getClientUserAgent() {
            return this.clientUserAgent;
        }

        public final void setClientUserAgent(@Nullable String string) {
            this.clientUserAgent = string;
        }

        @Nullable
        public final String getClickId() {
            return this.clickId;
        }

        public final void setClickId(@Nullable String string) {
            this.clickId = string;
        }

        @Nullable
        public final String getBrowserId() {
            return this.browserId;
        }

        public final void setBrowserId(@Nullable String string) {
            this.browserId = string;
        }

        @Nullable
        public final String getSubscriptionId() {
            return this.subscriptionId;
        }

        public final void setSubscriptionId(@Nullable String string) {
            this.subscriptionId = string;
        }

        @Nullable
        public final String getLeadId() {
            return this.leadId;
        }

        public final void setLeadId(@Nullable String string) {
            this.leadId = string;
        }

        @Nullable
        public final String getFbLoginId() {
            return this.fbLoginId;
        }

        public final void setFbLoginId(@Nullable String string) {
            this.fbLoginId = string;
        }

        @Nullable
        public final UserAgentClientHints getUserAgentClientHints() {
            return this.userAgentClientHints;
        }

        public final void setUserAgentClientHints(@Nullable UserAgentClientHints userAgentClientHints) {
            this.userAgentClientHints = userAgentClientHints;
        }

        @Nullable
        public final String getWhatsAppBusinessAccountId() {
            return this.whatsAppBusinessAccountId;
        }

        public final void setWhatsAppBusinessAccountId(@Nullable String string) {
            this.whatsAppBusinessAccountId = string;
        }

        @Nullable
        public final String getCtwaClid() {
            return this.ctwaClid;
        }

        public final void setCtwaClid(@Nullable String string) {
            this.ctwaClid = string;
        }

        @NotNull
        public final List<String> component1() {
            return this.email;
        }

        @NotNull
        public final List<String> component2() {
            return this.phone;
        }

        @NotNull
        public final List<String> component3() {
            return this.gender;
        }

        @NotNull
        public final List<String> component4() {
            return this.lastName;
        }

        @NotNull
        public final List<String> component5() {
            return this.firstName;
        }

        @NotNull
        public final List<String> component6() {
            return this.city;
        }

        @NotNull
        public final List<String> component7() {
            return this.state;
        }

        @NotNull
        public final List<String> component8() {
            return this.zip;
        }

        @NotNull
        public final List<String> component9() {
            return this.country;
        }

        @NotNull
        public final List<String> component10() {
            return this.dateOfBirth;
        }

        @NotNull
        public final List<String> component11() {
            return this.madId;
        }

        @NotNull
        public final List<String> component12() {
            return this.mobileCookie;
        }

        @Nullable
        public final String component13() {
            return this.appUserId;
        }

        @Nullable
        public final String component14() {
            return this.anonid;
        }

        @Nullable
        public final String component15() {
            return this.pageScopedUserid;
        }

        @Nullable
        public final String component16() {
            return this.partnerName;
        }

        @Nullable
        public final String component17() {
            return this.partnerId;
        }

        @NotNull
        public final List<String> component18() {
            return this.externalId;
        }

        @Nullable
        public final String component19() {
            return this.clientIpAddress;
        }

        @Nullable
        public final String component20() {
            return this.clientUserAgent;
        }

        @Nullable
        public final String component21() {
            return this.clickId;
        }

        @Nullable
        public final String component22() {
            return this.browserId;
        }

        @Nullable
        public final String component23() {
            return this.subscriptionId;
        }

        @Nullable
        public final String component24() {
            return this.leadId;
        }

        @Nullable
        public final String component25() {
            return this.fbLoginId;
        }

        @Nullable
        public final UserAgentClientHints component26() {
            return this.userAgentClientHints;
        }

        @Nullable
        public final String component27() {
            return this.whatsAppBusinessAccountId;
        }

        @Nullable
        public final String component28() {
            return this.ctwaClid;
        }

        @NotNull
        public final UserData copy(@JsonProperty(value="em") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> email, @JsonProperty(value="ph") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> phone, @JsonProperty(value="ge") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> gender, @JsonProperty(value="ln") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> lastName, @JsonProperty(value="fn") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> firstName, @JsonProperty(value="ct") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> city, @JsonProperty(value="st") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> state, @JsonProperty(value="zp") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> zip, @JsonProperty(value="country") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> country, @JsonProperty(value="db") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> dateOfBirth, @JsonProperty(value="madid") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> madId, @JsonProperty(value="mobile_cookie") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> mobileCookie, @JsonProperty(value="app_user_id") @Nullable String appUserId, @JsonProperty(value="anon_id") @Nullable String anonid, @JsonProperty(value="page_scoped_user_id") @Nullable String pageScopedUserid, @JsonProperty(value="partner_name") @Nullable String partnerName, @JsonProperty(value="partner_id") @Nullable String partnerId, @JsonProperty(value="external_id") @JsonFormat(with={JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY}) @NotNull List<String> externalId, @JsonProperty(value="client_ip_address") @Nullable String clientIpAddress, @JsonProperty(value="client_user_agent") @Nullable String clientUserAgent, @JsonProperty(value="fbc") @Nullable String clickId, @JsonProperty(value="fbp") @Nullable String browserId, @JsonProperty(value="subscription_id") @Nullable String subscriptionId, @JsonProperty(value="lead_id") @Nullable String leadId, @JsonProperty(value="fb_login_id") @Nullable String fbLoginId, @JsonProperty(value="user_agent_client_hints") @Nullable UserAgentClientHints userAgentClientHints, @JsonProperty(value="whatsapp_business_account_id") @Nullable String whatsAppBusinessAccountId, @JsonProperty(value="ctwa_clid") @Nullable String ctwaClid) {
            Intrinsics.checkNotNullParameter(email, (String)"email");
            Intrinsics.checkNotNullParameter(phone, (String)"phone");
            Intrinsics.checkNotNullParameter(gender, (String)"gender");
            Intrinsics.checkNotNullParameter(lastName, (String)"lastName");
            Intrinsics.checkNotNullParameter(firstName, (String)"firstName");
            Intrinsics.checkNotNullParameter(city, (String)"city");
            Intrinsics.checkNotNullParameter(state, (String)"state");
            Intrinsics.checkNotNullParameter(zip, (String)"zip");
            Intrinsics.checkNotNullParameter(country, (String)"country");
            Intrinsics.checkNotNullParameter(dateOfBirth, (String)"dateOfBirth");
            Intrinsics.checkNotNullParameter(madId, (String)"madId");
            Intrinsics.checkNotNullParameter(mobileCookie, (String)"mobileCookie");
            Intrinsics.checkNotNullParameter(externalId, (String)"externalId");
            return new UserData(email, phone, gender, lastName, firstName, city, state, zip, country, dateOfBirth, madId, mobileCookie, appUserId, anonid, pageScopedUserid, partnerName, partnerId, externalId, clientIpAddress, clientUserAgent, clickId, browserId, subscriptionId, leadId, fbLoginId, userAgentClientHints, whatsAppBusinessAccountId, ctwaClid);
        }

        public static /* synthetic */ UserData copy$default(UserData userData, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11, List list12, String string, String string2, String string3, String string4, String string5, List list13, String string6, String string7, String string8, String string9, String string10, String string11, String string12, UserAgentClientHints userAgentClientHints, String string13, String string14, int n, Object object) {
            if ((n & 1) != 0) {
                list = userData.email;
            }
            if ((n & 2) != 0) {
                list2 = userData.phone;
            }
            if ((n & 4) != 0) {
                list3 = userData.gender;
            }
            if ((n & 8) != 0) {
                list4 = userData.lastName;
            }
            if ((n & 0x10) != 0) {
                list5 = userData.firstName;
            }
            if ((n & 0x20) != 0) {
                list6 = userData.city;
            }
            if ((n & 0x40) != 0) {
                list7 = userData.state;
            }
            if ((n & 0x80) != 0) {
                list8 = userData.zip;
            }
            if ((n & 0x100) != 0) {
                list9 = userData.country;
            }
            if ((n & 0x200) != 0) {
                list10 = userData.dateOfBirth;
            }
            if ((n & 0x400) != 0) {
                list11 = userData.madId;
            }
            if ((n & 0x800) != 0) {
                list12 = userData.mobileCookie;
            }
            if ((n & 0x1000) != 0) {
                string = userData.appUserId;
            }
            if ((n & 0x2000) != 0) {
                string2 = userData.anonid;
            }
            if ((n & 0x4000) != 0) {
                string3 = userData.pageScopedUserid;
            }
            if ((n & 0x8000) != 0) {
                string4 = userData.partnerName;
            }
            if ((n & 0x10000) != 0) {
                string5 = userData.partnerId;
            }
            if ((n & 0x20000) != 0) {
                list13 = userData.externalId;
            }
            if ((n & 0x40000) != 0) {
                string6 = userData.clientIpAddress;
            }
            if ((n & 0x80000) != 0) {
                string7 = userData.clientUserAgent;
            }
            if ((n & 0x100000) != 0) {
                string8 = userData.clickId;
            }
            if ((n & 0x200000) != 0) {
                string9 = userData.browserId;
            }
            if ((n & 0x400000) != 0) {
                string10 = userData.subscriptionId;
            }
            if ((n & 0x800000) != 0) {
                string11 = userData.leadId;
            }
            if ((n & 0x1000000) != 0) {
                string12 = userData.fbLoginId;
            }
            if ((n & 0x2000000) != 0) {
                userAgentClientHints = userData.userAgentClientHints;
            }
            if ((n & 0x4000000) != 0) {
                string13 = userData.whatsAppBusinessAccountId;
            }
            if ((n & 0x8000000) != 0) {
                string14 = userData.ctwaClid;
            }
            return userData.copy(list, list2, list3, list4, list5, list6, list7, list8, list9, list10, list11, list12, string, string2, string3, string4, string5, list13, string6, string7, string8, string9, string10, string11, string12, userAgentClientHints, string13, string14);
        }

        @NotNull
        public String toString() {
            return "UserData(email=" + this.email + ", phone=" + this.phone + ", gender=" + this.gender + ", lastName=" + this.lastName + ", firstName=" + this.firstName + ", city=" + this.city + ", state=" + this.state + ", zip=" + this.zip + ", country=" + this.country + ", dateOfBirth=" + this.dateOfBirth + ", madId=" + this.madId + ", mobileCookie=" + this.mobileCookie + ", appUserId=" + this.appUserId + ", anonid=" + this.anonid + ", pageScopedUserid=" + this.pageScopedUserid + ", partnerName=" + this.partnerName + ", partnerId=" + this.partnerId + ", externalId=" + this.externalId + ", clientIpAddress=" + this.clientIpAddress + ", clientUserAgent=" + this.clientUserAgent + ", clickId=" + this.clickId + ", browserId=" + this.browserId + ", subscriptionId=" + this.subscriptionId + ", leadId=" + this.leadId + ", fbLoginId=" + this.fbLoginId + ", userAgentClientHints=" + this.userAgentClientHints + ", whatsAppBusinessAccountId=" + this.whatsAppBusinessAccountId + ", ctwaClid=" + this.ctwaClid + ")";
        }

        public int hashCode() {
            int result = ((Object)this.email).hashCode();
            result = result * 31 + ((Object)this.phone).hashCode();
            result = result * 31 + ((Object)this.gender).hashCode();
            result = result * 31 + ((Object)this.lastName).hashCode();
            result = result * 31 + ((Object)this.firstName).hashCode();
            result = result * 31 + ((Object)this.city).hashCode();
            result = result * 31 + ((Object)this.state).hashCode();
            result = result * 31 + ((Object)this.zip).hashCode();
            result = result * 31 + ((Object)this.country).hashCode();
            result = result * 31 + ((Object)this.dateOfBirth).hashCode();
            result = result * 31 + ((Object)this.madId).hashCode();
            result = result * 31 + ((Object)this.mobileCookie).hashCode();
            result = result * 31 + (this.appUserId == null ? 0 : this.appUserId.hashCode());
            result = result * 31 + (this.anonid == null ? 0 : this.anonid.hashCode());
            result = result * 31 + (this.pageScopedUserid == null ? 0 : this.pageScopedUserid.hashCode());
            result = result * 31 + (this.partnerName == null ? 0 : this.partnerName.hashCode());
            result = result * 31 + (this.partnerId == null ? 0 : this.partnerId.hashCode());
            result = result * 31 + ((Object)this.externalId).hashCode();
            result = result * 31 + (this.clientIpAddress == null ? 0 : this.clientIpAddress.hashCode());
            result = result * 31 + (this.clientUserAgent == null ? 0 : this.clientUserAgent.hashCode());
            result = result * 31 + (this.clickId == null ? 0 : this.clickId.hashCode());
            result = result * 31 + (this.browserId == null ? 0 : this.browserId.hashCode());
            result = result * 31 + (this.subscriptionId == null ? 0 : this.subscriptionId.hashCode());
            result = result * 31 + (this.leadId == null ? 0 : this.leadId.hashCode());
            result = result * 31 + (this.fbLoginId == null ? 0 : this.fbLoginId.hashCode());
            result = result * 31 + (this.userAgentClientHints == null ? 0 : this.userAgentClientHints.hashCode());
            result = result * 31 + (this.whatsAppBusinessAccountId == null ? 0 : this.whatsAppBusinessAccountId.hashCode());
            result = result * 31 + (this.ctwaClid == null ? 0 : this.ctwaClid.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserData)) {
                return false;
            }
            UserData userData = (UserData)other;
            if (!Intrinsics.areEqual(this.email, userData.email)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.phone, userData.phone)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.gender, userData.gender)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.lastName, userData.lastName)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.firstName, userData.firstName)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.city, userData.city)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.state, userData.state)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.zip, userData.zip)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.country, userData.country)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.dateOfBirth, userData.dateOfBirth)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.madId, userData.madId)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.mobileCookie, userData.mobileCookie)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.appUserId, (Object)userData.appUserId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.anonid, (Object)userData.anonid)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.pageScopedUserid, (Object)userData.pageScopedUserid)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.partnerName, (Object)userData.partnerName)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.partnerId, (Object)userData.partnerId)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.externalId, userData.externalId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.clientIpAddress, (Object)userData.clientIpAddress)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.clientUserAgent, (Object)userData.clientUserAgent)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.clickId, (Object)userData.clickId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.browserId, (Object)userData.browserId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.subscriptionId, (Object)userData.subscriptionId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.leadId, (Object)userData.leadId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.fbLoginId, (Object)userData.fbLoginId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.userAgentClientHints, (Object)userData.userAgentClientHints)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.whatsAppBusinessAccountId, (Object)userData.whatsAppBusinessAccountId)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.ctwaClid, (Object)userData.ctwaClid);
        }

        public UserData() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0xFFFFFFF, null);
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData$Companion;", "", "()V", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
                this();
            }
        }
    }
}

