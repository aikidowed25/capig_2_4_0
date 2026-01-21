/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CreationSourcePlatform
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleCreationSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleGroups
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleStatusType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleTransformType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLExtractorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameter
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterExtractor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLRuleEventType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaPixelConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel;

import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelConfigDbManager;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelConfigSgwDbManager;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.MetaPixelConfigClient;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.SourceAndStorageConfig;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelConfigUpdateVO;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelMigrationResultVO;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.EventRuleGroupVO;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.IwlParametersVO;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelAutomaticForkMetaPixelEventPlugin;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelAutomaticMatchingPlugin;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelAutomaticParametersPlugin;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelConsentStatusPlugin;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelCustomIntegrityScriptPlugin;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelESTRuleEnginePlugin;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelEventFilterPlugin;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelFirstPartyCookiePlugin;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelIWLBootstrapperPlugin;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelIWLParametersPlugin;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelJSTimeProfilingPlugin;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelPluginBase;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelPluginName;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelTestEventSessionPlugin;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelUnhashContactDataPlugin;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.ClientHintsPlugin;
import com.facebook.business.cloudbridge.pipeline.source.util.BlockedEventTypesHelper;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CreationSourcePlatform;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleCreationSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleGroups;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleStatusType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleTransformType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLExtractorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameter;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterExtractor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLRuleEventType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaPixelConfig;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00b6\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010#\n\u0002\b\r\u0018\u0000 o2\u00020\u0001:\u0001oB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJB\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0086@\u00a2\u0006\u0002\u0010\u0013JR\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0086@\u00a2\u0006\u0002\u0010\u001cJ&\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010!J*\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J&\u0010)\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010*\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010!J&\u0010+\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010,\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010!J\u0018\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&H\u0002J(\u00100\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u0001012\u000e\u00102\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001012\u0006\u0010\u001f\u001a\u00020\fH\u0002J\u0018\u00104\u001a\u00020\n2\u0006\u00105\u001a\u0002032\u0006\u0010\u001f\u001a\u00020\fH\u0002J(\u00106\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001012\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001012\u0006\u0010\u001f\u001a\u00020\fH\u0002J \u00109\u001a\u0004\u0018\u00010.2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010:J0\u0010;\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010<\u001a\u00020(2\u0006\u0010'\u001a\u00020(H\u0086@\u00a2\u0006\u0002\u0010=J \u0010>\u001a\u0004\u0018\u00010&2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010:J6\u0010?\u001a\u00020@2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010A\u001a\u00020\f2\u0006\u0010B\u001a\u00020(2\u0006\u0010C\u001a\u00020(H\u0086@\u00a2\u0006\u0002\u0010DJ \u0010E\u001a\u00020(2\u0006\u0010F\u001a\u0002032\u000e\u0010G\u001a\n\u0012\u0004\u0012\u000203\u0018\u000101H\u0002J \u0010H\u001a\u00020(2\u0006\u0010I\u001a\u00020\u00152\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u000101H\u0002J,\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020&0L2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0080@\u00a2\u0006\u0004\bM\u0010:J \u0010N\u001a\u00020O2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0080@\u00a2\u0006\u0004\bP\u0010:J&\u0010Q\u001a\u00020.2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010%\u001a\u00020&H\u0086@\u00a2\u0006\u0002\u0010RJ(\u0010S\u001a\u00020T2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&H\u0080@\u00a2\u0006\u0004\bU\u0010VJ&\u0010W\u001a\u00020.2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010X\u001a\u00020YH\u0086@\u00a2\u0006\u0002\u0010ZJ:\u0010[\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010*\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0086@\u00a2\u0006\u0002\u0010\\JV\u0010]\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010*\u001a\u00020\f2\u0006\u0010,\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0086@\u00a2\u0006\u0002\u0010^J&\u0010_\u001a\u00020T2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010`\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010!J&\u0010a\u001a\u00020T2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\f0c2\u0006\u0010d\u001a\u00020(2\u0006\u0010$\u001a\u00020\fH\u0002J\u0010\u0010e\u001a\u00020T2\u0006\u0010%\u001a\u00020&H\u0002J$\u0010f\u001a\b\u0012\u0004\u0012\u00020\f012\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\f012\u0006\u0010X\u001a\u00020YH\u0002J%\u0010h\u001a\u00020T2\u000e\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f012\u0006\u0010%\u001a\u00020&H\u0000\u00a2\u0006\u0002\bjJ\u0018\u0010k\u001a\u00020T2\u0006\u0010%\u001a\u00020&2\u0006\u0010X\u001a\u00020YH\u0002J%\u0010l\u001a\u00020T2\u0006\u0010m\u001a\u00020(2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020&H\u0000\u00a2\u0006\u0002\bnR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006p"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;", "", "sgwDbManager", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelConfigSgwDbManager;", "metaPixelConfigClient", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/MetaPixelConfigClient;", "blockedEventTypesHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/BlockedEventTypesHelper;", "(Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelConfigSgwDbManager;Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/MetaPixelConfigClient;Lcom/facebook/business/cloudbridge/pipeline/source/util/BlockedEventTypesHelper;)V", "addNewESTRule", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/EventRuleGroupVO;", "tenantId", "", "pixelId", "eventType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType;", "creationSource", "conditionGroup", "creationSourcePlatform", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addNewIWLParam", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameter;", "ruleGroupId", "extractorType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterExtractor;", "extractorConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLExtractorConfig;", "domainURI", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterExtractor;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLExtractorConfig;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDataSource", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "dataSourceId", "dataSourceName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPlugin", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/plugins/AHPixelPluginBase;", "pluginName", "storageConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;", "isAutomaticForkingEnabled", "", "deleteESTRules", "ruleId", "deleteIWLParameter", "parameterId", "fromPersistenceEntity", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/AhPixelConfigVO;", "sourceConfig", "fromPersistenceEstRulesEntity", "", "estRuleGroups", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleGroups;", "fromPersistenceEventRuleEntity", "event", "fromPersistenceIwlsEntity", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/IwlParametersVO;", "iwlParameters", "getAHPixel", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPluginScripts", "isJSProfilingPluginDisabled", "(Ljava/lang/String;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStorageConfig", "importFromMetaPixel", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/AhPixelMigrationResultVO;", "metaPixelId", "enableUseMetaPixelEvents", "enableUnhashedContactData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isDuplicateEstRule", "estRule", "existingEstRuleGroups", "isDuplicateIWLParam", "iwlParameter", "existingIWLParameters", "loadAndValidateSourceAndStorageConfig", "Lkotlin/Pair;", "loadAndValidateSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17", "loadSourceAndStorageConfig", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/SourceAndStorageConfig;", "loadSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17", "saveConfig", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSourceAndStorageConfig", "", "saveSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateConfig", "updateObject", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/AhPixelConfigUpdateVO;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/AhPixelConfigUpdateVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateESTRule", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateIWLParameter", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterExtractor;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLExtractorConfig;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMetaCAPIConfig", "metaConfig", "updatePluginStatus", "plugins", "", "isEnabled", "updatePluginStatusBasedOnRuleGroups", "updatePlugins", "existingPlugins", "updateStorageAAMFields", "newAAMFields", "updateStorageAAMFields$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17", "updateStorageConfig", "updateStoragePluginStatus", "newPluginEnabled", "updateStoragePluginStatus$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17", "Companion", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAhPixelService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AhPixelService.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,692:1\n1611#2,9:693\n1863#2:702\n1864#2:704\n1620#2:705\n1557#2:707\n1628#2,3:708\n1611#2,9:711\n1863#2:720\n1864#2:722\n1620#2:723\n774#2:724\n865#2,2:725\n774#2:727\n865#2,2:728\n1557#2:730\n1628#2,3:731\n774#2:734\n865#2,2:735\n774#2:737\n865#2,2:738\n1557#2:740\n1628#2,3:741\n774#2:744\n865#2,2:745\n774#2:747\n865#2,2:748\n774#2:750\n865#2,2:751\n774#2:753\n865#2,2:754\n774#2:756\n865#2,2:757\n774#2:759\n865#2,2:760\n1557#2:762\n1628#2,3:763\n1557#2:766\n1628#2,3:767\n1#3:703\n1#3:706\n1#3:721\n*S KotlinDebug\n*F\n+ 1 AhPixelService.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService\n*L\n105#1:693,9\n105#1:702\n105#1:704\n105#1:705\n254#1:707\n254#1:708,3\n264#1:711,9\n264#1:720\n264#1:722\n264#1:723\n268#1:724\n268#1:725,2\n338#1:727\n338#1:728,2\n353#1:730\n353#1:731,3\n371#1:734\n371#1:735,2\n377#1:737\n377#1:738,2\n394#1:740\n394#1:741,3\n405#1:744\n405#1:745,2\n410#1:747\n410#1:748,2\n412#1:750\n412#1:751,2\n436#1:753\n436#1:754,2\n442#1:756\n442#1:757,2\n504#1:759\n504#1:760,2\n577#1:762\n577#1:763,3\n614#1:766\n614#1:767,3\n105#1:703\n264#1:721\n*E\n"})
public final class AhPixelService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AhPixelConfigSgwDbManager sgwDbManager;
    @NotNull
    private final MetaPixelConfigClient metaPixelConfigClient;
    @NotNull
    private final BlockedEventTypesHelper blockedEventTypesHelper;
    @NotNull
    private static final String SOURCE_TYPE = DataSourceType.ADVERTISER_HOSTED_PIXEL.toString();

    @Inject
    public AhPixelService(@NotNull AhPixelConfigSgwDbManager sgwDbManager, @NotNull MetaPixelConfigClient metaPixelConfigClient, @NotNull BlockedEventTypesHelper blockedEventTypesHelper) {
        Intrinsics.checkNotNullParameter((Object)sgwDbManager, (String)"sgwDbManager");
        Intrinsics.checkNotNullParameter((Object)metaPixelConfigClient, (String)"metaPixelConfigClient");
        Intrinsics.checkNotNullParameter((Object)blockedEventTypesHelper, (String)"blockedEventTypesHelper");
        this.sgwDbManager = sgwDbManager;
        this.metaPixelConfigClient = metaPixelConfigClient;
        this.blockedEventTypesHelper = blockedEventTypesHelper;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createDataSource(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super DataSourceConfig> $completion) {
        if (!($completion instanceof createDataSource.1)) ** GOTO lbl-1000
        var8_5 = $completion;
        if ((var8_5.label & -2147483648) != 0) {
            var8_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createDataSource(null, null, null, (Continuation<? super DataSourceConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = Instant.now().toString();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"toString(...)");
                pixelConfig = new AHPixelStorageConfig(v0, null, CollectionsKt.listOf((Object)AHPixelPluginName.FIRST_PARTY_COOKIE.toString()), null, null, null, null, null, null, null, 1018, null);
                source = new DataSourceConfig((String)dataSourceId, (String)dataSourceName, AhPixelService.SOURCE_TYPE, true, null, 16, null);
                $continuation.L$0 = source;
                $continuation.label = 1;
                v1 = this.sgwDbManager.persistSourceAndStorageConfig((String)tenantId, source, pixelConfig, (Continuation<? super Unit>)$continuation);
                if (v1 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                source = (DataSourceConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl26:
                // 2 sources

                return source;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getAHPixel(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super AhPixelConfigVO> $completion) {
        if (!($completion instanceof getAHPixel.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAHPixel(null, null, (Continuation<? super AhPixelConfigVO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.loadSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17((String)tenantId, (String)dataSourceId, (Continuation<? super SourceAndStorageConfig>)$continuation);
                if (v0 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                sourceAndStorageConfig = (SourceAndStorageConfig)v0;
                v1 = sourceAndStorageConfig.getSource();
                if (v1 == null) {
                    return null;
                }
                sourceConfig = v1;
                v2 = sourceAndStorageConfig.getConfig();
                if (v2 == null) {
                    return null;
                }
                storageConfig = v2;
                return this.fromPersistenceEntity(sourceConfig, storageConfig);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getStorageConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super AHPixelStorageConfig> $completion) {
        if (!($completion instanceof getStorageConfig.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getStorageConfig(null, null, (Continuation<? super AHPixelStorageConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.loadSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17((String)tenantId, (String)dataSourceId, (Continuation<? super SourceAndStorageConfig>)$continuation);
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

                return ((SourceAndStorageConfig)v0).getConfig();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getPluginScripts(@NotNull String var1_1, @NotNull String var2_2, boolean var3_3, boolean var4_4, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getPluginScripts.1)) ** GOTO lbl-1000
        var27_6 = $completion;
        if ((var27_6.label & -2147483648) != 0) {
            var27_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                boolean Z$0;
                boolean Z$1;
                /* synthetic */ Object result;
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPluginScripts(null, null, false, false, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var28_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.Z$0 = isJSProfilingPluginDisabled;
                $continuation.Z$1 = isAutomaticForkingEnabled;
                $continuation.label = 1;
                v0 = this.loadSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, dataSourceId, (Continuation<? super SourceAndStorageConfig>)$continuation);
                if (v0 == var28_8) {
                    return var28_8;
                }
                ** GOTO lbl30
            }
            case 1: {
                isAutomaticForkingEnabled = $continuation.Z$1;
                isJSProfilingPluginDisabled = $continuation.Z$0;
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                sourceAndStorageConfig = (SourceAndStorageConfig)v0;
                v1 = sourceAndStorageConfig.getConfig();
                if (v1 == null) {
                    return null;
                }
                storageConfig = v1;
                v2 = storageConfig.getPlugins();
                if (v2 == null) {
                    v2 = CollectionsKt.emptyList();
                }
                pluginList = v2;
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceId;
                $continuation.L$2 = storageConfig;
                $continuation.L$3 = pluginList;
                $continuation.Z$0 = isJSProfilingPluginDisabled;
                $continuation.Z$1 = isAutomaticForkingEnabled;
                $continuation.label = 2;
                v3 = this.blockedEventTypesHelper.getBlockedEventTypesForDataSource(var1_1, dataSourceId, (Continuation<? super List<String>>)$continuation);
                if (v3 == var28_8) {
                    return var28_8;
                }
                ** GOTO lbl59
            }
            case 2: {
                isAutomaticForkingEnabled = $continuation.Z$1;
                isJSProfilingPluginDisabled = $continuation.Z$0;
                pluginList = (List)$continuation.L$3;
                storageConfig = (AHPixelStorageConfig)$continuation.L$2;
                dataSourceId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl59:
                // 2 sources

                blockedEventTypes = (List)v3;
                $this$mapNotNull$iv = pluginList;
                $i$f$mapNotNull = false;
                var13_16 = $this$mapNotNull$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$mapNotNullTo = false;
                $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                $i$f$forEach = false;
                var18_22 = $this$forEach$iv$iv$iv.iterator();
                while (var18_22.hasNext()) {
                    element$iv$iv = element$iv$iv$iv = var18_22.next();
                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                    it = (String)element$iv$iv;
                    $i$a$-mapNotNull-AhPixelService$getPluginScripts$plugins$1 = false;
                    if (this.createPlugin(it, dataSourceId, storageConfig, isAutomaticForkingEnabled != false) == null) continue;
                    $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                    destination$iv$iv.add(it$iv$iv);
                }
                plugins = (List)destination$iv$iv;
                clientSideEventFilteringPlugin = CollectionsKt.listOf((Object)new AHPixelEventFilterPlugin(dataSourceId, storageConfig, blockedEventTypes));
                automaticParametersPlugin = CollectionsKt.listOf((Object)new AHPixelAutomaticParametersPlugin(dataSourceId));
                clientHintsPlugin = CollectionsKt.listOf((Object)new ClientHintsPlugin(dataSourceId));
                $i$f$mapNotNullTo = new AHPixelPluginBase[]{new AHPixelIWLBootstrapperPlugin(), new AHPixelTestEventSessionPlugin(), new AHPixelConsentStatusPlugin()};
                defaultPlugins = CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)CollectionsKt.listOf((Object[])$i$f$mapNotNullTo), (Iterable)clientSideEventFilteringPlugin), (Iterable)automaticParametersPlugin), (Iterable)clientHintsPlugin);
                if (!isJSProfilingPluginDisabled) {
                    defaultPlugins = CollectionsKt.plus((Collection)defaultPlugins, (Object)new AHPixelJSTimeProfilingPlugin());
                }
                allPlugins = CollectionsKt.plus((Collection)plugins, (Iterable)defaultPlugins);
                return CollectionsKt.joinToString$default((Iterable)allPlugins, (CharSequence)"", null, null, (int)0, null, (Function1)getPluginScripts.2.INSTANCE, (int)30, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final AHPixelPluginBase createPlugin(String pluginName, String dataSourceId, AHPixelStorageConfig storageConfig, boolean isAutomaticForkingEnabled) {
        AHPixelPluginBase aHPixelPluginBase;
        if (Intrinsics.areEqual((Object)pluginName, (Object)AHPixelPluginName.AUTOMATIC_FORK_META_PIXEL_EVENT.toString()) && isAutomaticForkingEnabled) {
            return new AHPixelAutomaticForkMetaPixelEventPlugin(dataSourceId);
        }
        String string = pluginName;
        if (Intrinsics.areEqual((Object)string, (Object)AHPixelPluginName.AUTOMATIC_ADVANCED_MATCHING.toString())) {
            aHPixelPluginBase = new AHPixelAutomaticMatchingPlugin(dataSourceId, storageConfig);
        } else if (Intrinsics.areEqual((Object)string, (Object)AHPixelPluginName.FIRST_PARTY_COOKIE.toString())) {
            aHPixelPluginBase = new AHPixelFirstPartyCookiePlugin(dataSourceId);
        } else if (Intrinsics.areEqual((Object)string, (Object)AHPixelPluginName.EST_RULE_ENGINE.toString())) {
            aHPixelPluginBase = new AHPixelESTRuleEnginePlugin(dataSourceId, storageConfig);
        } else if (Intrinsics.areEqual((Object)string, (Object)AHPixelPluginName.IWL_PARAMETERS.toString())) {
            aHPixelPluginBase = new AHPixelIWLParametersPlugin(dataSourceId, storageConfig);
        } else if (Intrinsics.areEqual((Object)string, (Object)AHPixelPluginName.UNHASH_CONTACT_DATA.toString())) {
            aHPixelPluginBase = new AHPixelUnhashContactDataPlugin(dataSourceId);
        } else if (Intrinsics.areEqual((Object)string, (Object)AHPixelPluginName.CUSTOM_INTEGRITY_SCRIPT.toString())) {
            String string2 = storageConfig.getCustomIntegrityConfig();
            if (string2 == null) {
                string2 = "";
            }
            aHPixelPluginBase = new AHPixelCustomIntegrityScriptPlugin(dataSourceId, storageConfig, string2);
        } else {
            aHPixelPluginBase = null;
        }
        return aHPixelPluginBase;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull AhPixelConfigUpdateVO var3_3, @NotNull Continuation<? super AhPixelConfigVO> $completion) {
        if (!($completion instanceof updateConfig.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateConfig(null, null, null, (Continuation<? super AhPixelConfigVO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = updateObject;
                $continuation.label = 1;
                v0 = this.loadAndValidateSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, (String)dataSourceId, (Continuation<? super Pair<DataSourceConfig, AHPixelStorageConfig>>)$continuation);
                if (v0 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                updateObject = (AhPixelConfigUpdateVO)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                var5_8 = (Pair)v0;
                dataSourceConfig = (DataSourceConfig)var5_8.component1();
                storageConfig = (AHPixelStorageConfig)var5_8.component2();
                this.updateStorageConfig(storageConfig, updateObject);
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceConfig;
                $continuation.L$2 = storageConfig;
                $continuation.label = 2;
                v1 = this.saveSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, dataSourceConfig, storageConfig, (Continuation<? super Unit>)$continuation);
                if (v1 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl44
            }
            case 2: {
                storageConfig = (AHPixelStorageConfig)$continuation.L$2;
                dataSourceConfig = (DataSourceConfig)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                return this.fromPersistenceEntity(dataSourceConfig, storageConfig);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateMetaCAPIConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateMetaCAPIConfig.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateMetaCAPIConfig(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = metaConfig;
                $continuation.label = 1;
                v0 = this.loadAndValidateSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, (String)dataSourceId, (Continuation<? super Pair<DataSourceConfig, AHPixelStorageConfig>>)$continuation);
                if (v0 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                metaConfig = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                var5_8 = (Pair)v0;
                dataSourceConfig = (DataSourceConfig)var5_8.component1();
                storageConfig = (AHPixelStorageConfig)var5_8.component2();
                storageConfig.setMetaCAPIConfig(metaConfig);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.saveSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, dataSourceConfig, storageConfig, (Continuation<? super Unit>)$continuation);
                if (v1 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl41
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl41:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void updateStorageConfig(AHPixelStorageConfig storageConfig, AhPixelConfigUpdateVO updateObject) {
        List list;
        storageConfig.setAamFields(updateObject.getAamFields());
        String string = updateObject.getCustomIntegrityScript();
        if (string != null) {
            String it = string;
            boolean bl = false;
            storageConfig.setCustomIntegrityConfig(it);
        }
        if ((list = storageConfig.getPlugins()) == null) {
            list = CollectionsKt.emptyList();
        }
        storageConfig.setPlugins(this.updatePlugins(list, updateObject));
    }

    private final List<String> updatePlugins(List<String> existingPlugins, AhPixelConfigUpdateVO updateObject) {
        Set plugins;
        block4: {
            boolean it;
            plugins = CollectionsKt.toMutableSet((Iterable)existingPlugins);
            Boolean bl = updateObject.isAutoMaticForkEnabled();
            if (bl != null) {
                it = bl;
                boolean bl2 = false;
                this.updatePluginStatus(plugins, it, AHPixelPluginName.AUTOMATIC_FORK_META_PIXEL_EVENT.toString());
            }
            Boolean bl3 = updateObject.isFirstPartyCookieEnabled();
            if (bl3 != null) {
                it = bl3;
                boolean bl4 = false;
                this.updatePluginStatus(plugins, it, AHPixelPluginName.FIRST_PARTY_COOKIE.toString());
            }
            Boolean bl5 = updateObject.isAamEnabled();
            if (bl5 != null) {
                it = bl5;
                boolean bl6 = false;
                this.updatePluginStatus(plugins, it, AHPixelPluginName.AUTOMATIC_ADVANCED_MATCHING.toString());
            }
            Boolean bl7 = updateObject.isUnhashedPIIEnabled();
            if (bl7 != null) {
                it = bl7;
                boolean bl8 = false;
                this.updatePluginStatus(plugins, it, AHPixelPluginName.UNHASH_CONTACT_DATA.toString());
            }
            String string = updateObject.getCustomIntegrityScript();
            if (string == null) break block4;
            String it2 = string;
            boolean bl9 = false;
            this.updatePluginStatus(plugins, ((CharSequence)it2).length() > 0, AHPixelPluginName.CUSTOM_INTEGRITY_SCRIPT.toString());
        }
        return CollectionsKt.toList((Iterable)plugins);
    }

    private final void updatePluginStatus(Set<String> plugins, boolean isEnabled, String pluginName) {
        if (isEnabled) {
            plugins.add(pluginName);
        } else {
            plugins.remove(pluginName);
        }
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object saveConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull AHPixelStorageConfig var3_3, @NotNull Continuation<? super AhPixelConfigVO> $completion) {
        if (!($completion instanceof saveConfig.1)) ** GOTO lbl-1000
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
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.saveConfig(null, null, null, (Continuation<? super AhPixelConfigVO>)((Continuation)this));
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
                $continuation.L$2 = storageConfig;
                $continuation.label = 1;
                v0 = this.loadAndValidateSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, (String)dataSourceId, (Continuation<? super Pair<DataSourceConfig, AHPixelStorageConfig>>)$continuation);
                if (v0 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl26
            }
            case 1: {
                storageConfig = (AHPixelStorageConfig)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                dataSourceConfig = (DataSourceConfig)((Pair)v0).component1();
                $continuation.L$0 = this;
                $continuation.L$1 = storageConfig;
                $continuation.L$2 = dataSourceConfig;
                $continuation.label = 2;
                v1 = this.saveSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, dataSourceConfig, storageConfig, (Continuation<? super Unit>)$continuation);
                if (v1 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl41
            }
            case 2: {
                dataSourceConfig = (DataSourceConfig)$continuation.L$2;
                storageConfig = (AHPixelStorageConfig)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl41:
                // 2 sources

                return this.fromPersistenceEntity(dataSourceConfig, storageConfig);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object importFromMetaPixel(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, boolean var4_4, boolean var5_5, @NotNull Continuation<? super AhPixelMigrationResultVO> $completion) {
        if (!($completion instanceof importFromMetaPixel.1)) ** GOTO lbl-1000
        var32_7 = $completion;
        if ((var32_7.label & -2147483648) != 0) {
            var32_7.label -= -2147483648;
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
                boolean Z$0;
                boolean Z$1;
                int I$0;
                int I$1;
                /* synthetic */ Object result;
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.importFromMetaPixel(null, null, null, false, false, (Continuation<? super AhPixelMigrationResultVO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var33_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.L$3 = metaPixelId;
                $continuation.Z$0 = enableUseMetaPixelEvents;
                $continuation.Z$1 = enableUnhashedContactData;
                $continuation.label = 1;
                v0 = this.metaPixelConfigClient.loadEstRules-gIAlu-s(metaPixelId, (Continuation<? super Result<? extends List<EventRuleGroups>>>)$continuation);
                if (v0 == var33_9) {
                    return var33_9;
                }
                ** GOTO lbl32
            }
            case 1: {
                enableUnhashedContactData = $continuation.Z$1;
                enableUseMetaPixelEvents = $continuation.Z$0;
                metaPixelId = (String)$continuation.L$3;
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = ((Result)$result).unbox-impl();
lbl32:
                // 2 sources

                var8_11 = estResult = v0;
                v1 = Result.exceptionOrNull-impl((Object)var8_11);
                if (v1 != null) {
                    e = var9_12 = v1;
                    $i$a$-onFailure-AhPixelService$importFromMetaPixel$2 = false;
                    throw new IllegalStateException("Failed to load event rule for " + metaPixelId, e);
                }
                var9_13 = estResult;
                if (Result.exceptionOrNull-impl((Object)var9_13) == null) {
                    v2 = var9_13;
                } else {
                    $i$a$-getOrElse-AhPixelService$importFromMetaPixel$estRuleGroupsFromMeta$1 = false;
                    v2 = CollectionsKt.emptyList();
                }
                estRuleGroupsFromMeta = (List)v2;
                $this$map$iv = estRuleGroupsFromMeta;
                $i$f$map = false;
                var12_19 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var17_27 = (EventRuleGroups)item$iv$iv;
                    var30_32 = destination$iv$iv;
                    $i$a$-map-AhPixelService$importFromMetaPixel$estRuleGroups$1 = false;
                    var30_32.add(EventRuleGroups.copy$default((EventRuleGroups)it, null, (String)dataSourceId, null, null, null, null, null, null, null, null, null, (int)2045, null));
                }
                estRuleGroups = (List)destination$iv$iv;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.L$3 = metaPixelId;
                $continuation.L$4 = estRuleGroups;
                $continuation.Z$0 = enableUseMetaPixelEvents;
                $continuation.Z$1 = enableUnhashedContactData;
                $continuation.label = 2;
                v3 = this.loadAndValidateSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, dataSourceId, (Continuation<? super Pair<DataSourceConfig, AHPixelStorageConfig>>)$continuation);
                if (v3 == var33_9) {
                    return var33_9;
                }
                ** GOTO lbl81
            }
            case 2: {
                enableUnhashedContactData = $continuation.Z$1;
                enableUseMetaPixelEvents = $continuation.Z$0;
                estRuleGroups = (List)$continuation.L$4;
                metaPixelId = (String)$continuation.L$3;
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl81:
                // 2 sources

                var10_15 = (Pair)v3;
                dataSourceConfig = (DataSourceConfig)var10_15.component1();
                storageConfig = (AHPixelStorageConfig)var10_15.component2();
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.L$3 = metaPixelId;
                $continuation.L$4 = estRuleGroups;
                $continuation.L$5 = dataSourceConfig;
                $continuation.L$6 = storageConfig;
                $continuation.Z$0 = enableUseMetaPixelEvents;
                $continuation.Z$1 = enableUnhashedContactData;
                $continuation.label = 3;
                v4 = this.metaPixelConfigClient.loadMetaPixelConfigs(metaPixelId, (Continuation<? super MetaPixelConfig>)$continuation);
                if (v4 == var33_9) {
                    return var33_9;
                }
                ** GOTO lbl110
            }
            case 3: {
                enableUnhashedContactData = $continuation.Z$1;
                enableUseMetaPixelEvents = $continuation.Z$0;
                storageConfig = (AHPixelStorageConfig)$continuation.L$6;
                dataSourceConfig = (DataSourceConfig)$continuation.L$5;
                estRuleGroups = (List)$continuation.L$4;
                metaPixelId = (String)$continuation.L$3;
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl110:
                // 2 sources

                pixelConfigResult = (MetaPixelConfig)v4;
                v5 = storageConfig.getEstRuleGroups();
                if (v5 == null) {
                    v5 = CollectionsKt.emptyList();
                }
                $this$mapNotNull$iv = v5;
                $i$f$mapNotNull = false;
                it = $this$mapNotNull$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$mapNotNullTo = false;
                $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                $i$f$forEach = false;
                var22_39 = $this$forEach$iv$iv$iv.iterator();
                while (var22_39.hasNext()) {
                    element$iv$iv = element$iv$iv$iv = var22_39.next();
                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                    it = (EventRuleGroups)element$iv$iv;
                    $i$a$-mapNotNull-AhPixelService$importFromMetaPixel$existingCreationSourceIds$1 = false;
                    if (it.getCreationSourceId() == null) continue;
                    $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                    destination$iv$iv.add(it$iv$iv);
                }
                existingCreationSourceIds = CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
                $this$filter$iv = estRuleGroups;
                $i$f$filter = false;
                destination$iv$iv = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (EventRuleGroups)element$iv$iv;
                    $i$a$-filter-AhPixelService$importFromMetaPixel$newEstRuleGroups$1 = false;
                    if (!(it.getCreationSourceId() == null || CollectionsKt.contains((Iterable)existingCreationSourceIds, (Object)it.getCreationSourceId()) == false)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                newEstRuleGroups = (List)destination$iv$iv;
                v6 = storageConfig.getEstRuleGroups();
                if (v6 == null) {
                    v6 = CollectionsKt.emptyList();
                }
                updatedRules = CollectionsKt.plus((Collection)v6, (Iterable)newEstRuleGroups);
                storageConfig.setEstRuleGroups(updatedRules);
                if (((Collection)updatedRules).isEmpty() == false) {
                    this.updateStoragePluginStatus$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(true, AHPixelPluginName.EST_RULE_ENGINE.toString(), storageConfig);
                }
                v7 = pixelConfigResult;
                enableFirstPartyCookie = (int)(v7 != null ? v7.getFirstPartyCookie() : false);
                v8 = pixelConfigResult;
                enableAam = (int)(v8 != null ? v8.getAamEnabled() : false);
                v9 /* !! */  = pixelConfigResult;
                if (v9 /* !! */  == null || (v9 /* !! */  = v9 /* !! */ .getAamFields()) == null) {
                    v9 /* !! */  = aamFields = CollectionsKt.emptyList();
                }
                if (enableUseMetaPixelEvents) {
                    this.updateStoragePluginStatus$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(true, AHPixelPluginName.AUTOMATIC_FORK_META_PIXEL_EVENT.toString(), storageConfig);
                }
                if (enableFirstPartyCookie != 0) {
                    this.updateStoragePluginStatus$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(true, AHPixelPluginName.FIRST_PARTY_COOKIE.toString(), storageConfig);
                }
                if (enableAam != 0) {
                    this.updateStoragePluginStatus$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(true, AHPixelPluginName.AUTOMATIC_ADVANCED_MATCHING.toString(), storageConfig);
                }
                if (enableUnhashedContactData) {
                    this.updateStoragePluginStatus$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(true, AHPixelPluginName.UNHASH_CONTACT_DATA.toString(), storageConfig);
                }
                this.updateStorageAAMFields$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(aamFields, storageConfig);
                $continuation.L$0 = dataSourceId;
                $continuation.L$1 = metaPixelId;
                $continuation.L$2 = storageConfig;
                $continuation.L$3 = newEstRuleGroups;
                $continuation.L$4 = aamFields;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.Z$0 = enableUseMetaPixelEvents;
                $continuation.I$0 = enableFirstPartyCookie;
                $continuation.I$1 = enableAam;
                $continuation.label = 4;
                v10 = this.saveSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, dataSourceConfig, storageConfig, (Continuation<? super Unit>)$continuation);
                if (v10 == var33_9) {
                    return var33_9;
                }
                ** GOTO lbl196
            }
            case 4: {
                enableAam = $continuation.I$1;
                enableFirstPartyCookie = $continuation.I$0;
                enableUseMetaPixelEvents = $continuation.Z$0;
                aamFields = (List)$continuation.L$4;
                newEstRuleGroups = (List)$continuation.L$3;
                storageConfig = (AHPixelStorageConfig)$continuation.L$2;
                metaPixelId = (String)$continuation.L$1;
                dataSourceId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl196:
                // 2 sources

                v11 = storageConfig.getEstRuleGroups();
                return new AhPixelMigrationResultVO(var2_2, var3_3, enableAam != 0, aamFields, enableFirstPartyCookie != 0, enableUseMetaPixelEvents != false, v11 != null ? v11.size() : 0, newEstRuleGroups.size());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateESTRule(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @Nullable IWLRuleEventType var4_4, @Nullable String var5_5, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof updateESTRule.1)) ** GOTO lbl-1000
        var25_7 = $completion;
        if ((var25_7.label & -2147483648) != 0) {
            var25_7.label -= -2147483648;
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
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateESTRule(null, null, null, null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var26_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = ruleId;
                $continuation.L$4 = eventType;
                $continuation.L$5 = conditionGroup;
                $continuation.label = 1;
                v0 = this.loadAndValidateSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, pixelId, (Continuation<? super Pair<DataSourceConfig, AHPixelStorageConfig>>)$continuation);
                if (v0 == var26_9) {
                    return var26_9;
                }
                ** GOTO lbl32
            }
            case 1: {
                conditionGroup = (String)$continuation.L$5;
                eventType = (IWLRuleEventType)$continuation.L$4;
                ruleId = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                var7_10 = (Pair)v0;
                dataSourceConfig = (DataSourceConfig)var7_10.component1();
                storageConfig = (AHPixelStorageConfig)var7_10.component2();
                v1 = storageConfig.getEstRuleGroups();
                if (v1 == null) {
                    throw new NotFoundSGException("Pixel does not have any event rules", null, 2, null);
                }
                existingESTRuleGroups = v1;
                $this$filter$iv = existingESTRuleGroups;
                $i$f$filter = false;
                var14_17 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    event = (EventRuleGroups)element$iv$iv;
                    $i$a$-filter-AhPixelService$updateESTRule$eventRuleToUpdate$1 = false;
                    if (!Intrinsics.areEqual((Object)event.getRuleGroupId(), (Object)ruleId)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                eventRuleToUpdate = (List)destination$iv$iv;
                if (eventRuleToUpdate.size() != 1) {
                    throw new NotFoundSGException("Did not find the EST rule or find more than 1 rule to update, ruleId: " + ruleId + ", pixelId: " + pixelId, null, 2, null);
                }
                v2 = (EventRuleGroups)eventRuleToUpdate.get(0);
                v3 = eventType;
                if (v3 == null) {
                    v3 = ((EventRuleGroups)eventRuleToUpdate.get(0)).getDerivedEventName();
                }
                if ((v4 = conditionGroup) == null) {
                    v4 = ((EventRuleGroups)eventRuleToUpdate.get(0)).getCondition();
                }
                updatedEventRule = EventRuleGroups.copy$default((EventRuleGroups)v2, null, null, (IWLRuleEventType)v3, null, (EventRuleStatusType)EventRuleStatusType.ACTIVE, null, null, null, (String)v4, null, null, (int)1771, null);
                $i$f$filter = existingESTRuleGroups;
                var22_29 = storageConfig;
                $i$f$map = false;
                destination$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    $i$a$-filter-AhPixelService$updateESTRule$eventRuleToUpdate$1 = (EventRuleGroups)item$iv$iv;
                    var23_31 = destination$iv$iv;
                    $i$a$-map-AhPixelService$updateESTRule$2 = false;
                    var23_31.add(Intrinsics.areEqual((Object)it.getRuleGroupId(), (Object)ruleId) != false ? updatedEventRule : it);
                }
                var22_29.setEstRuleGroups((List)destination$iv$iv);
                $continuation.L$0 = ruleId;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 2;
                v5 = this.saveSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, dataSourceConfig, storageConfig, (Continuation<? super Unit>)$continuation);
                if (v5 == var26_9) {
                    return var26_9;
                }
                ** GOTO lbl90
            }
            case 2: {
                ruleId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl90:
                // 2 sources

                return ruleId;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateIWLParameter(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @Nullable IWLParameterExtractor var5_5, @Nullable IWLExtractorConfig var6_6, @Nullable IWLRuleEventType var7_7, @Nullable String var8_8, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof updateIWLParameter.1)) ** GOTO lbl-1000
        var29_10 = $completion;
        if ((var29_10.label & -2147483648) != 0) {
            var29_10.label -= -2147483648;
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
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateIWLParameter(null, null, null, null, null, null, null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var30_12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = ruleId;
                $continuation.L$4 = parameterId;
                $continuation.L$5 = extractorType;
                $continuation.L$6 = extractorConfig;
                $continuation.L$7 = eventType;
                $continuation.L$8 = domainURI;
                $continuation.label = 1;
                v0 = this.loadAndValidateSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, pixelId, (Continuation<? super Pair<DataSourceConfig, AHPixelStorageConfig>>)$continuation);
                if (v0 == var30_12) {
                    return var30_12;
                }
                ** GOTO lbl38
            }
            case 1: {
                domainURI = (String)$continuation.L$8;
                eventType = (IWLRuleEventType)$continuation.L$7;
                extractorConfig = (IWLExtractorConfig)$continuation.L$6;
                extractorType = (IWLParameterExtractor)$continuation.L$5;
                parameterId = (String)$continuation.L$4;
                ruleId = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl38:
                // 2 sources

                var10_13 = (Pair)v0;
                dataSourceConfig = (DataSourceConfig)var10_13.component1();
                storageConfig = (AHPixelStorageConfig)var10_13.component2();
                v1 = storageConfig.getEstRuleGroups();
                if (v1 != null) {
                    $this$filter$iv = v1;
                    $i$f$filter = false;
                    var17_19 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        event = (EventRuleGroups)element$iv$iv;
                        $i$a$-filter-AhPixelService$updateIWLParameter$2 = false;
                        if (!Intrinsics.areEqual((Object)event.getRuleGroupId(), (Object)ruleId)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                } else {
                    throw new NotFoundSGException("Associated EST rule group " + ruleId + " does not exist.", null, 2, null);
                }
                (List)destination$iv$iv;
                v2 = storageConfig.getIwlParameters();
                if (v2 == null) {
                    throw new NotFoundSGException("Pixel does not have any IWL parameters", null, 2, null);
                }
                existingIWLParameters = v2;
                $this$filter$iv = existingIWLParameters;
                $i$f$filter = false;
                $this$filterTo$iv$iv = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    iwl = (IWLParameter)element$iv$iv;
                    $i$a$-filter-AhPixelService$updateIWLParameter$iwlParametersToUpdate$1 = false;
                    if (!Intrinsics.areEqual((Object)iwl.getIwlParameterId(), (Object)parameterId)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                iwlParametersToUpdate = (List)destination$iv$iv;
                if (iwlParametersToUpdate.size() != 1) {
                    throw new NotFoundSGException("Did not find the IWL parameter or find more than 1 parameters to update, parameterId: " + parameterId + ", ruleId: " + ruleId + ", pixelId: " + pixelId, null, 2, null);
                }
                iwlParameterToUpdate = (IWLParameter)iwlParametersToUpdate.get(0);
                v3 = extractorType;
                if (v3 == null) {
                    v3 = iwlParameterToUpdate.getExtractorType();
                }
                if ((v4 = extractorConfig) == null) {
                    v4 = iwlParameterToUpdate.getExtractorConfig();
                }
                if ((v5 = eventType) == null) {
                    v5 = iwlParameterToUpdate.getEventType();
                }
                if ((v6 = domainURI) == null) {
                    v6 = iwlParameterToUpdate.getDomainURI();
                }
                updatedIWLParameter = IWLParameter.copy$default((IWLParameter)iwlParameterToUpdate, null, null, null, (IWLParameterExtractor)v3, (IWLExtractorConfig)v4, (IWLRuleEventType)v5, (String)v6, null, null, null, (int)903, null);
                $this$filterTo$iv$iv = existingIWLParameters;
                var26_32 = storageConfig;
                $i$f$map = false;
                $i$f$filterTo = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var24_33 = (IWLParameter)item$iv$iv;
                    var27_35 = destination$iv$iv;
                    $i$a$-map-AhPixelService$updateIWLParameter$3 = false;
                    var27_35.add(Intrinsics.areEqual((Object)it.getIwlParameterId(), (Object)parameterId) != false ? updatedIWLParameter : it);
                }
                var26_32.setIwlParameters((List)destination$iv$iv);
                $continuation.L$0 = parameterId;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.label = 2;
                v7 = this.saveSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, dataSourceConfig, storageConfig, (Continuation<? super Unit>)$continuation);
                if (v7 == var30_12) {
                    return var30_12;
                }
                ** GOTO lbl121
            }
            case 2: {
                parameterId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl121:
                // 2 sources

                return parameterId;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object deleteESTRules(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof deleteESTRules.1)) ** GOTO lbl-1000
        var22_5 = $completion;
        if ((var22_5.label & -2147483648) != 0) {
            var22_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteESTRules(null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var23_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = ruleId;
                $continuation.label = 1;
                v0 = this.loadAndValidateSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, pixelId, (Continuation<? super Pair<DataSourceConfig, AHPixelStorageConfig>>)$continuation);
                if (v0 == var23_7) {
                    return var23_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                ruleId = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                var5_8 = (Pair)v0;
                dataSourceConfig = (DataSourceConfig)var5_8.component1();
                storageConfig = (AHPixelStorageConfig)var5_8.component2();
                v1 = existingESTRuleGroups = storageConfig.getEstRuleGroups();
                if (v1 != null) {
                    $this$filter$iv = v1;
                    $i$f$filter = false;
                    var12_14 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        event = (EventRuleGroups)element$iv$iv;
                        $i$a$-filter-AhPixelService$deleteESTRules$2 = false;
                        if (!Intrinsics.areEqual((Object)event.getRuleGroupId(), (Object)ruleId)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                } else {
                    throw new NotFoundSGException("Did not find the EST rule to delete, ruleId: " + ruleId + ", pixelId: " + pixelId, null, 2, null);
                }
                (List)destination$iv$iv;
                $this$filter$iv = existingESTRuleGroups;
                $i$f$filter = false;
                $this$filterTo$iv$iv = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    event = (EventRuleGroups)element$iv$iv;
                    $i$a$-filter-AhPixelService$deleteESTRules$updatedESTRules$1 = false;
                    if (!(Intrinsics.areEqual((Object)event.getRuleGroupId(), (Object)ruleId) == false)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                updatedESTRules = (List)destination$iv$iv;
                v2 = storageConfig.getIwlParameters();
                if (v2 != null) {
                    $this$filter$iv = v2;
                    $i$f$filter = false;
                    $i$f$filterTo = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        iwl = (IWLParameter)element$iv$iv;
                        $i$a$-filter-AhPixelService$deleteESTRules$updatedIWLParameters$1 = false;
                        if (!(Intrinsics.areEqual((Object)iwl.getRuleGroupId(), (Object)ruleId) == false)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    v3 = (List)destination$iv$iv;
                } else {
                    v3 = null;
                }
                updatedIWLParameters = v3;
                storageConfig.setEstRuleGroups(updatedESTRules);
                storageConfig.setIwlParameters(updatedIWLParameters);
                this.updatePluginStatusBasedOnRuleGroups(storageConfig);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v4 = this.saveSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, dataSourceConfig, storageConfig, (Continuation<? super Unit>)$continuation);
                if (v4 == var23_7) {
                    return var23_7;
                }
                ** GOTO lbl96
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl96:
                // 2 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void updatePluginStatusBasedOnRuleGroups(AHPixelStorageConfig storageConfig) {
        Collection collection = storageConfig.getEstRuleGroups();
        if (collection == null || collection.isEmpty()) {
            this.updateStoragePluginStatus$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(false, AHPixelPluginName.EST_RULE_ENGINE.toString(), storageConfig);
        }
        if ((collection = (Collection)storageConfig.getIwlParameters()) == null || collection.isEmpty()) {
            this.updateStoragePluginStatus$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(false, AHPixelPluginName.IWL_PARAMETERS.toString(), storageConfig);
        }
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object deleteIWLParameter(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof deleteIWLParameter.1)) ** GOTO lbl-1000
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
                /* synthetic */ Object result;
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteIWLParameter(null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var22_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = parameterId;
                $continuation.label = 1;
                v0 = this.loadAndValidateSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, pixelId, (Continuation<? super Pair<DataSourceConfig, AHPixelStorageConfig>>)$continuation);
                if (v0 == var22_7) {
                    return var22_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                parameterId = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                var5_8 = (Pair)v0;
                dataSourceConfig = (DataSourceConfig)var5_8.component1();
                storageConfig = (AHPixelStorageConfig)var5_8.component2();
                v1 = existingIWLParameters = storageConfig.getIwlParameters();
                if (v1 != null) {
                    $this$filter$iv = v1;
                    $i$f$filter = false;
                    var12_16 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        iwl = (IWLParameter)element$iv$iv;
                        $i$a$-filter-AhPixelService$deleteIWLParameter$2 = false;
                        if (!Intrinsics.areEqual((Object)iwl.getIwlParameterId(), (Object)parameterId)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                } else {
                    throw new NotFoundSGException("Did not find the IWL parameter to delete, parameterId: " + parameterId + ", pixelId: " + pixelId, null, 2, null);
                }
                (List)destination$iv$iv;
                var9_26 = existingIWLParameters;
                var19_27 = storageConfig;
                $i$f$filter = false;
                $i$f$filter = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    iwl = (IWLParameter)element$iv$iv;
                    $i$a$-filter-AhPixelService$deleteIWLParameter$3 = false;
                    if (!(Intrinsics.areEqual((Object)iwl.getIwlParameterId(), (Object)parameterId) == false)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                var19_27.setIwlParameters((List)destination$iv$iv);
                var9_26 = storageConfig.getIwlParameters();
                if (var9_26 == null || var9_26.isEmpty() != false) {
                    this.updateStoragePluginStatus$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(false, AHPixelPluginName.IWL_PARAMETERS.toString(), storageConfig);
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v2 = this.saveSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, dataSourceConfig, storageConfig, (Continuation<? super Unit>)$continuation);
                if (v2 == var22_7) {
                    return var22_7;
                }
                ** GOTO lbl78
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl78:
                // 2 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object addNewESTRule(@NotNull String var1_1, @NotNull String var2_2, @NotNull IWLRuleEventType var3_3, @NotNull String var4_4, @NotNull String var5_5, @Nullable String var6_6, @NotNull Continuation<? super EventRuleGroupVO> $completion) {
        if (!($completion instanceof addNewESTRule.1)) ** GOTO lbl-1000
        var17_8 = $completion;
        if ((var17_8.label & -2147483648) != 0) {
            var17_8.label -= -2147483648;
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
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.addNewESTRule(null, null, null, null, null, null, (Continuation<? super EventRuleGroupVO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var18_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = eventType;
                $continuation.L$4 = creationSource;
                $continuation.L$5 = conditionGroup;
                $continuation.L$6 = creationSourcePlatform;
                $continuation.label = 1;
                v0 = this.loadAndValidateSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, pixelId, (Continuation<? super Pair<DataSourceConfig, AHPixelStorageConfig>>)$continuation);
                if (v0 == var18_10) {
                    return var18_10;
                }
                ** GOTO lbl34
            }
            case 1: {
                creationSourcePlatform = (String)$continuation.L$6;
                conditionGroup = (String)$continuation.L$5;
                creationSource = (String)$continuation.L$4;
                eventType = (IWLRuleEventType)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl34:
                // 2 sources

                var8_11 = (Pair)v0;
                dataSourceConfig = (DataSourceConfig)var8_11.component1();
                storageConfig = (AHPixelStorageConfig)var8_11.component2();
                v1 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"toString(...)");
                ruleGroupId = v1;
                currentTime = Instant.now().toEpochMilli();
                newRuleGroup = new EventRuleGroups(ruleGroupId, pixelId, var3_3, EventRuleCreationSourceType.valueOf((String)creationSource), EventRuleStatusType.ACTIVE, EventRuleType.DERIVE_EVENT, String.valueOf(currentTime), CollectionsKt.listOf((Object)Boxing.boxInt((int)EventRuleTransformType.DERIVE_EVENT.getValue())), conditionGroup, creationSourcePlatform, null, 1024, null);
                hasDuplicateRuleGroup = this.isDuplicateEstRule(newRuleGroup, storageConfig.getEstRuleGroups());
                if (hasDuplicateRuleGroup) {
                    throw new IllegalStateException("Duplicate Event Rule Group!");
                }
                v2 = storageConfig.getEstRuleGroups();
                if (v2 == null) {
                    v2 = CollectionsKt.emptyList();
                }
                storageConfig.setEstRuleGroups(CollectionsKt.plus((Collection)v2, (Object)newRuleGroup));
                this.updateStoragePluginStatus$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(true, AHPixelPluginName.EST_RULE_ENGINE.toString(), storageConfig);
                $continuation.L$0 = this;
                $continuation.L$1 = pixelId;
                $continuation.L$2 = newRuleGroup;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.label = 2;
                v3 = this.saveSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, dataSourceConfig, storageConfig, (Continuation<? super Unit>)$continuation);
                if (v3 == var18_10) {
                    return var18_10;
                }
                ** GOTO lbl68
            }
            case 2: {
                newRuleGroup = (EventRuleGroups)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl68:
                // 2 sources

                return this.fromPersistenceEventRuleEntity(newRuleGroup, pixelId);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object addNewESTRule$default(AhPixelService ahPixelService, String string, String string2, IWLRuleEventType iWLRuleEventType, String string3, String string4, String string5, Continuation continuation, int n, Object object) {
        if ((n & 0x20) != 0) {
            string5 = CreationSourcePlatform.EST_FROM_SIGNALS_GATEWAY_SOURCE.getValue();
        }
        return ahPixelService.addNewESTRule(string, string2, iWLRuleEventType, string3, string4, string5, (Continuation<? super EventRuleGroupVO>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object addNewIWLParam(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull IWLParameterExtractor var4_4, @NotNull IWLExtractorConfig var5_5, @NotNull IWLRuleEventType var6_6, @NotNull String var7_7, @Nullable String var8_8, @NotNull Continuation<? super IWLParameter> $completion) {
        if (!($completion instanceof addNewIWLParam.1)) ** GOTO lbl-1000
        var25_10 = $completion;
        if ((var25_10.label & -2147483648) != 0) {
            var25_10.label -= -2147483648;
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
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.addNewIWLParam(null, null, null, null, null, null, null, null, (Continuation<? super IWLParameter>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var26_12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = ruleGroupId;
                $continuation.L$4 = extractorType;
                $continuation.L$5 = extractorConfig;
                $continuation.L$6 = eventType;
                $continuation.L$7 = domainURI;
                $continuation.L$8 = creationSourcePlatform;
                $continuation.label = 1;
                v0 = this.loadAndValidateSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, pixelId, (Continuation<? super Pair<DataSourceConfig, AHPixelStorageConfig>>)$continuation);
                if (v0 == var26_12) {
                    return var26_12;
                }
                ** GOTO lbl38
            }
            case 1: {
                creationSourcePlatform = (String)$continuation.L$8;
                domainURI = (String)$continuation.L$7;
                eventType = (IWLRuleEventType)$continuation.L$6;
                extractorConfig = (IWLExtractorConfig)$continuation.L$5;
                extractorType = (IWLParameterExtractor)$continuation.L$4;
                ruleGroupId = (String)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl38:
                // 2 sources

                var10_13 = (Pair)v0;
                dataSourceConfig = (DataSourceConfig)var10_13.component1();
                storageConfig = (AHPixelStorageConfig)var10_13.component2();
                v1 = storageConfig.getEstRuleGroups();
                if (v1 != null) {
                    $this$filter$iv = v1;
                    $i$f$filter = false;
                    var17_19 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        event = (EventRuleGroups)element$iv$iv;
                        $i$a$-filter-AhPixelService$addNewIWLParam$eventRule$1 = false;
                        if (!Intrinsics.areEqual((Object)event.getRuleGroupId(), (Object)ruleGroupId)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    v2 = (List)destination$iv$iv;
                } else {
                    v2 = null;
                }
                eventRule = v2;
                var14_27 = eventRule;
                if (var14_27 == null || var14_27.isEmpty() != false) {
                    throw new IllegalStateException("No Event rule found!");
                }
                v3 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"toString(...)");
                iwlParameterId = v3;
                currentTime = Instant.now().toEpochMilli();
                destination$iv$iv = String.valueOf(currentTime);
                newIWLParameter = new IWLParameter(iwlParameterId, var3_3, var2_2, extractorType, extractorConfig, eventType, domainURI, (String)destination$iv$iv, creationSourcePlatform, null, 512, null);
                existingIWLParameters = storageConfig.getIwlParameters();
                hasDuplicateRuleGroup = this.isDuplicateIWLParam(newIWLParameter, existingIWLParameters);
                if (hasDuplicateRuleGroup) {
                    throw new IllegalStateException("Duplicate IWL Parameters!");
                }
                v4 = storageConfig.getIwlParameters();
                if (v4 == null) {
                    v4 = CollectionsKt.emptyList();
                }
                storageConfig.setIwlParameters(CollectionsKt.plus((Collection)v4, (Object)newIWLParameter));
                this.updateStoragePluginStatus$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(true, AHPixelPluginName.IWL_PARAMETERS.toString(), storageConfig);
                $continuation.L$0 = newIWLParameter;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.label = 2;
                v5 = this.saveSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(tenantId, dataSourceConfig, storageConfig, (Continuation<? super Unit>)$continuation);
                if (v5 == var26_12) {
                    return var26_12;
                }
                ** GOTO lbl96
            }
            case 2: {
                newIWLParameter = (IWLParameter)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl96:
                // 2 sources

                return newIWLParameter;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object addNewIWLParam$default(AhPixelService ahPixelService, String string, String string2, String string3, IWLParameterExtractor iWLParameterExtractor, IWLExtractorConfig iWLExtractorConfig, IWLRuleEventType iWLRuleEventType, String string4, String string5, Continuation continuation, int n, Object object) {
        if ((n & 0x80) != 0) {
            string5 = CreationSourcePlatform.EST_FROM_SIGNALS_GATEWAY_SOURCE.getValue();
        }
        return ahPixelService.addNewIWLParam(string, string2, string3, iWLParameterExtractor, iWLExtractorConfig, iWLRuleEventType, string4, string5, (Continuation<? super IWLParameter>)continuation);
    }

    public final void updateStoragePluginStatus$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(boolean newPluginEnabled, @NotNull String pluginName, @NotNull AHPixelStorageConfig storageConfig) {
        Intrinsics.checkNotNullParameter((Object)pluginName, (String)"pluginName");
        Intrinsics.checkNotNullParameter((Object)storageConfig, (String)"storageConfig");
        Collection collection = storageConfig.getPlugins();
        if (collection == null || (collection = CollectionsKt.toMutableSet((Iterable)collection)) == null) {
            collection = new LinkedHashSet();
        }
        Collection plugins = collection;
        this.updatePluginStatus((Set<String>)plugins, newPluginEnabled, pluginName);
        storageConfig.setPlugins(CollectionsKt.toList((Iterable)plugins));
    }

    public final void updateStorageAAMFields$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(@NotNull List<String> newAAMFields, @NotNull AHPixelStorageConfig storageConfig) {
        Intrinsics.checkNotNullParameter(newAAMFields, (String)"newAAMFields");
        Intrinsics.checkNotNullParameter((Object)storageConfig, (String)"storageConfig");
        storageConfig.setAamFields(newAAMFields);
    }

    private final AhPixelConfigVO fromPersistenceEntity(DataSourceConfig sourceConfig, AHPixelStorageConfig storageConfig) {
        String string = sourceConfig.getId();
        String string2 = sourceConfig.getName();
        String string3 = storageConfig.getCreationTime();
        boolean bl = sourceConfig.getEnabled();
        List list = storageConfig.getPlugins();
        if (list == null || (list = CollectionsKt.toList((Iterable)list)) == null) {
            list = CollectionsKt.emptyList();
        }
        List list2 = list;
        List list3 = storageConfig.getAamFields();
        List<EventRuleGroupVO> list4 = this.fromPersistenceEstRulesEntity(storageConfig.getEstRuleGroups(), sourceConfig.getId());
        List<IwlParametersVO> list5 = this.fromPersistenceIwlsEntity(storageConfig.getIwlParameters(), sourceConfig.getId());
        String string4 = storageConfig.getCreationSourcePlatform();
        String string5 = storageConfig.getCreationSourceId();
        String string6 = storageConfig.getCustomIntegrityConfig();
        String string7 = storageConfig.getMetaCAPIConfig();
        return new AhPixelConfigVO(list3, string, string2, string3, bl, list2, list4, list5, string4, string5, string6, string7);
    }

    /*
     * WARNING - void declaration
     */
    private final List<IwlParametersVO> fromPersistenceIwlsEntity(List<IWLParameter> iwlParameters, String dataSourceId) {
        List list;
        List<IWLParameter> list2 = iwlParameters;
        if (list2 != null) {
            void $this$mapTo$iv$iv;
            Iterable $this$map$iv = list2;
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void iwl;
                IWLParameter iWLParameter = (IWLParameter)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl = false;
                IWLParameterExtractor iWLParameterExtractor = iwl.getExtractorType();
                IWLExtractorConfig iWLExtractorConfig = iwl.getExtractorConfig();
                IWLRuleEventType iWLRuleEventType = iwl.getEventType();
                collection.add(new IwlParametersVO(dataSourceId, iwl.getRuleGroupId(), iwl.getIwlParameterId(), iWLParameterExtractor != null ? iWLParameterExtractor.toString() : null, iWLExtractorConfig != null ? iWLExtractorConfig.toString() : null, iWLRuleEventType != null ? iWLRuleEventType.toString() : null, iwl.getDomainURI(), iwl.getCreationSourcePlatform(), iwl.getCreationSourceId()));
            }
            list = (List)destination$iv$iv;
        } else {
            list = null;
        }
        return list;
    }

    private final EventRuleGroupVO fromPersistenceEventRuleEntity(EventRuleGroups event, String dataSourceId) {
        IWLRuleEventType iWLRuleEventType = event.getDerivedEventName();
        EventRuleCreationSourceType eventRuleCreationSourceType = event.getRuleCreationSourceType();
        EventRuleStatusType eventRuleStatusType = event.getRuleStatusType();
        EventRuleType eventRuleType = event.getRulePurpose();
        return new EventRuleGroupVO(dataSourceId, event.getRuleGroupId(), iWLRuleEventType != null ? iWLRuleEventType.toString() : null, eventRuleCreationSourceType != null ? eventRuleCreationSourceType.toString() : null, eventRuleStatusType != null ? eventRuleStatusType.toString() : null, eventRuleType != null ? eventRuleType.toString() : null, event.getTransforms(), event.getCondition(), event.getCreationSourcePlatform(), event.getCreationSourceId());
    }

    /*
     * WARNING - void declaration
     */
    private final List<EventRuleGroupVO> fromPersistenceEstRulesEntity(List<EventRuleGroups> estRuleGroups, String dataSourceId) {
        List list;
        List<EventRuleGroups> list2 = estRuleGroups;
        if (list2 != null) {
            void $this$mapTo$iv$iv;
            Iterable $this$map$iv = list2;
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void event;
                EventRuleGroups eventRuleGroups = (EventRuleGroups)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl = false;
                collection.add(this.fromPersistenceEventRuleEntity((EventRuleGroups)event, dataSourceId));
            }
            list = (List)destination$iv$iv;
        } else {
            list = null;
        }
        return list;
    }

    private final boolean isDuplicateEstRule(EventRuleGroups estRule, List<EventRuleGroups> existingEstRuleGroups) {
        if (existingEstRuleGroups != null) {
            for (EventRuleGroups rule : existingEstRuleGroups) {
                if (rule.getDerivedEventName() != estRule.getDerivedEventName() || rule.getRuleCreationSourceType() != estRule.getRuleCreationSourceType() || rule.getRulePurpose() != estRule.getRulePurpose() || !Intrinsics.areEqual((Object)rule.getTransforms(), (Object)estRule.getTransforms()) || !StringsKt.equals$default((String)rule.getCondition(), (String)estRule.getCondition(), (boolean)false, (int)2, null) || rule.getRuleStatusType() != estRule.getRuleStatusType()) continue;
                return true;
            }
        }
        return false;
    }

    private final boolean isDuplicateIWLParam(IWLParameter iwlParameter, List<IWLParameter> existingIWLParameters) {
        if (existingIWLParameters != null) {
            for (IWLParameter parameter : existingIWLParameters) {
                if (!parameter.getRuleGroupId().equals(iwlParameter.getRuleGroupId()) || parameter.getExtractorType() != iwlParameter.getExtractorType() || parameter.getEventType() != iwlParameter.getEventType() || !StringsKt.equals$default((String)parameter.getDomainURI(), (String)iwlParameter.getDomainURI(), (boolean)false, (int)2, null) || !Intrinsics.areEqual((Object)parameter.getExtractorConfig(), (Object)iwlParameter.getExtractorConfig())) continue;
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final Object loadSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(@NotNull String tenantId, @NotNull String dataSourceId, @NotNull Continuation<? super SourceAndStorageConfig> $completion) {
        return AhPixelConfigDbManager.DefaultImpls.loadSourceAndStorageConfig$default(this.sgwDbManager, tenantId, dataSourceId, false, $completion, 4, null);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object loadAndValidateSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Pair<DataSourceConfig, AHPixelStorageConfig>> $completion) {
        if (!($completion instanceof loadAndValidateSourceAndStorageConfig.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AhPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.loadAndValidateSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(null, null, (Continuation<? super Pair<DataSourceConfig, AHPixelStorageConfig>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = dataSourceId;
                $continuation.label = 1;
                v0 = this.loadSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17((String)tenantId, dataSourceId, (Continuation<? super SourceAndStorageConfig>)$continuation);
                if (v0 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                dataSourceId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                sourceAndStorageConfig = (SourceAndStorageConfig)v0;
                v1 = sourceAndStorageConfig.getSource();
                if (v1 == null) {
                    throw new NotFoundSGException("Data source config not found for dataSourceId: " + dataSourceId, null, 2, null);
                }
                dataSourceConfig = v1;
                v2 = sourceAndStorageConfig.getConfig();
                if (v2 == null) {
                    throw new NotFoundSGException("Storage config not found for dataSourceId: " + dataSourceId, null, 2, null);
                }
                storageConfig = v2;
                return TuplesKt.to((Object)dataSourceConfig, (Object)storageConfig);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object saveSourceAndStorageConfig$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(@NotNull String tenantId, @NotNull DataSourceConfig sourceConfig, @NotNull AHPixelStorageConfig storageConfig, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.sgwDbManager.persistSourceAndStorageConfig(tenantId, sourceConfig, storageConfig, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService$Companion;", "", "()V", "SOURCE_TYPE", "", "getSOURCE_TYPE", "()Ljava/lang/String;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getSOURCE_TYPE() {
            return SOURCE_TYPE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

