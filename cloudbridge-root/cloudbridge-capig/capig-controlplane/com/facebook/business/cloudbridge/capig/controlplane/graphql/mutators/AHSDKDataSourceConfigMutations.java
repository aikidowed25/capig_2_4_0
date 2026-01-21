/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigUpdateVO
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigVO
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.AHSDKDataSourceConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AHSDKDataSourceConfigMutations;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigUpdateVO;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigVO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000eH\u0002J\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AHSDKDataSourceConfigMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "ahSdkManager", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;)V", "buildAhSdkConfigUpdateObject", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/vos/AhSdkConfigUpdateVO;", "input", "", "", "updateAHSDKConfigForSourceHandler", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/AHSDKDataSourceConfigDTO;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAHSDKDataSourceConfigMutations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AHSDKDataSourceConfigMutations.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AHSDKDataSourceConfigMutations\n+ 2 asListOfType.kt\ncom/facebook/business/cloudbridge/util/AsListOfTypeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n19#2:138\n11#2:140\n19#2:145\n11#2:147\n19#2:151\n11#2:153\n19#2:158\n11#2:160\n1#3:139\n1#3:144\n1#3:146\n1#3:152\n1#3:157\n1#3:159\n1734#4,3:141\n1734#4,3:148\n1734#4,3:154\n1734#4,3:161\n*S KotlinDebug\n*F\n+ 1 AHSDKDataSourceConfigMutations.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AHSDKDataSourceConfigMutations\n*L\n85#1:138\n85#1:140\n111#1:145\n111#1:147\n116#1:151\n116#1:153\n123#1:158\n123#1:160\n85#1:139\n111#1:146\n116#1:152\n123#1:159\n85#1:141,3\n111#1:148,3\n116#1:154,3\n123#1:161,3\n*E\n"})
public final class AHSDKDataSourceConfigMutations {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final AhSdkService ahSdkManager;
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    public static final String INPUT_DATASET_ID = "datasetId";
    @NotNull
    public static final String INPUT_OS_VERSION = "osVersion";
    @NotNull
    public static final String INPUT_SDK_VERSION = "sdkVersion";
    @NotNull
    public static final String INPUT_AAM_CONFIG_RULES = "aamConfigRules";
    @NotNull
    public static final String INPUT_IS_AUTO_LOG_ENABLED = "isAutoLogEnabled";
    @NotNull
    public static final String INPUT_APP_LINK_AUTO_SETUP = "appLinkAutoSetUp";
    @NotNull
    public static final String INPUT_ADVERTISER_ID_COLLECTION_ENABLED = "advertiserIDCollectionEnabled";
    @NotNull
    public static final String INPUT_SK_AD_NETWORK_REPORTING = "skAdNetworkReporting";
    @NotNull
    public static final String INPUT_SESSION_TIMEOUT_INTERVAL = "sessionTimeoutInterval";
    @NotNull
    public static final String INPUT_IN_APP_PURCHASE_LOGGING = "inAppPurchaseLogging";
    @NotNull
    public static final String INPUT_IN_APP_PURCHASE_LOGGING_SHARED_SECRET = "inAppPurchaseLoggingSharedSecret";
    @NotNull
    public static final String INPUT_APP_LINK_PARAMS = "appLinkParams";
    @NotNull
    public static final String INPUT_BLOCKLIST_EVENTS = "blocklistEvents";
    @NotNull
    public static final String INPUT_SELECTED_INDUSTRY = "selectedIndustry";
    @NotNull
    public static final String INPUT_SELECTED_EVENTS = "selectedEvents";
    @NotNull
    public static final String INPUT_IS_CONTACT_DATA_HASH_ENABLED = "isContactDataHashEnabled";
    @NotNull
    public static final String INPUT_APPLE_PAY_PURCHASE_LOGGING = "applePayPurchaseLogging";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AHSDKDataSourceConfigMutations(@NotNull CloudBridgeScopes scopes, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull AhSdkService ahSdkManager, @NotNull PipelineManager pipelineManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)ahSdkManager, (String)"ahSdkManager");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        this.scopes = scopes;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.ahSdkManager = ahSdkManager;
        this.pipelineManager = pipelineManager;
    }

    @NotNull
    public final DataFetcher<CompletionStage<AHSDKDataSourceConfigDTO>> updateAHSDKConfigForSourceHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super AHSDKDataSourceConfigDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AHSDKDataSourceConfigMutations this$0;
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
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        input = (Map)v0;
                        dataSourceId = String.valueOf(input.get("datasetId"));
                        osVersion = String.valueOf(input.get("osVersion"));
                        sdkVersion = String.valueOf(input.get("sdkVersion"));
                        this.L$0 = tenantId;
                        this.L$1 = input;
                        this.L$2 = dataSourceId;
                        this.L$3 = osVersion;
                        this.L$4 = sdkVersion;
                        this.label = 1;
                        v1 = AHSDKDataSourceConfigMutations.access$getAhpConfigFeatures$p(this.this$0).isSignalsGatewayPlatform((Continuation)this);
                        if (v1 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl31
                    }
                    case 1: {
                        sdkVersion = (String)this.L$4;
                        osVersion = (String)this.L$3;
                        dataSourceId = (String)this.L$2;
                        input = (Map)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl31:
                        // 2 sources

                        if (!((Boolean)v1).booleanValue()) {
                            throw new NotFoundSGException("Endpoint is not supported", null, 2, null);
                        }
                        v2 = AHSDKDataSourceConfigMutations.access$getPipelineManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = tenantId;
                        this.L$1 = input;
                        this.L$2 = dataSourceId;
                        this.L$3 = osVersion;
                        this.L$4 = sdkVersion;
                        this.label = 2;
                        v3 = v2.getCAPIConfigFromDataSource(tenantId, dataSourceId, (Continuation<? super MetaCAPIConfig>)((Continuation)this));
                        if (v3 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl53
                    }
                    case 2: {
                        sdkVersion = (String)this.L$4;
                        osVersion = (String)this.L$3;
                        dataSourceId = (String)this.L$2;
                        input = (Map)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl53:
                        // 2 sources

                        if ((capiConfig = (MetaCAPIConfig)v3) == null) {
                            AHSDKDataSourceConfigMutations.access$getLogger$cp().info((Function0)new Function0<Object>(tenantId, dataSourceId){
                                final /* synthetic */ String $tenantId;
                                final /* synthetic */ String $dataSourceId;
                                {
                                    this.$tenantId = $tenantId;
                                    this.$dataSourceId = $dataSourceId;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "No CAPI config associated to destination for tenant id: " + this.$tenantId + " and Data Source Id: " + this.$dataSourceId;
                                }
                            });
                        }
                        updateObject = AHSDKDataSourceConfigMutations.access$buildAhSdkConfigUpdateObject(this.this$0, input);
                        v4 = AHSDKDataSourceConfigMutations.access$getAhSdkManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 3;
                        v5 = v4.updateConfig((String)var3_4, dataSourceId, sdkVersion, osVersion, updateObject, capiConfig, (Continuation)this);
                        if (v5 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl71
                    }
                    case 3: {
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl71:
                        // 2 sources

                        updatedConfigObj = (AhSdkConfigVO)v5;
                        return AHSDKDataSourceConfigDTO.Companion.fromObject(updatedConfigObj);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super AHSDKDataSourceConfigDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final AhSdkConfigUpdateVO buildAhSdkConfigUpdateObject(Map<String, ? extends Object> input) {
        AhSdkConfigUpdateVO updateObject;
        block41: {
            boolean bl;
            Object it$iv$iv;
            Object element$iv$iv$iv;
            Iterator iterator;
            boolean $i$f$all;
            Iterable $this$all$iv$iv$iv;
            boolean $i$f$asListOfType;
            List $this$asListOfType$iv$iv;
            boolean bl2;
            Object it$iv;
            String key$iv;
            Map<String, ? extends Object> $this$getListOfType$iv;
            boolean $i$f$getListOfType;
            AhSdkConfigUpdateVO ahSdkConfigUpdateVO;
            Object it;
            updateObject = new AhSdkConfigUpdateVO(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
            Object object = input.get(INPUT_AAM_CONFIG_RULES);
            if (object != null) {
                List list;
                List list2;
                it = object;
                boolean bl3 = false;
                Map<String, ? extends Object> map = input;
                String string = INPUT_AAM_CONFIG_RULES;
                ahSdkConfigUpdateVO = updateObject;
                $i$f$getListOfType = false;
                Object v = $this$getListOfType$iv.get(key$iv);
                if (v != null) {
                    boolean bl4;
                    block37: {
                        it$iv = v;
                        bl2 = false;
                        $this$asListOfType$iv$iv = (List)it$iv;
                        $i$f$asListOfType = false;
                        $this$all$iv$iv$iv = $this$asListOfType$iv$iv;
                        $i$f$all = false;
                        if ($this$all$iv$iv$iv instanceof Collection && ((Collection)$this$all$iv$iv$iv).isEmpty()) {
                            bl4 = true;
                        } else {
                            iterator = $this$all$iv$iv$iv.iterator();
                            while (iterator.hasNext()) {
                                it$iv$iv = element$iv$iv$iv = iterator.next();
                                bl = false;
                                if (it$iv$iv instanceof String) continue;
                                bl4 = false;
                                break block37;
                            }
                            bl4 = true;
                        }
                    }
                    list2 = bl4 ? $this$asListOfType$iv$iv : null;
                } else {
                    list2 = list = null;
                }
                if (list2 == null) {
                    list = CollectionsKt.emptyList();
                }
                ahSdkConfigUpdateVO.setAamConfigRules(list);
            }
            Object object2 = input.get(INPUT_IS_AUTO_LOG_ENABLED);
            if (object2 != null) {
                it = object2;
                boolean bl5 = false;
                updateObject.setAutoLogEnabled((Boolean)it);
            }
            Object object3 = input.get(INPUT_APP_LINK_AUTO_SETUP);
            if (object3 != null) {
                it = object3;
                boolean bl6 = false;
                updateObject.setAppLinkAutoSetupEnabled((Boolean)it);
            }
            Object object4 = input.get(INPUT_ADVERTISER_ID_COLLECTION_ENABLED);
            if (object4 != null) {
                it = object4;
                boolean bl7 = false;
                updateObject.setAdvertiserIdCollectionEnabled((Boolean)it);
            }
            Object object5 = input.get(INPUT_SESSION_TIMEOUT_INTERVAL);
            if (object5 != null) {
                it = object5;
                boolean bl8 = false;
                updateObject.setSessionTimeoutInterval((Integer)it);
            }
            Object object6 = input.get(INPUT_IN_APP_PURCHASE_LOGGING);
            if (object6 != null) {
                it = object6;
                boolean bl9 = false;
                updateObject.setInAppPurchaseLoggingEnabled((Boolean)it);
            }
            Object object7 = input.get(INPUT_SK_AD_NETWORK_REPORTING);
            if (object7 != null) {
                it = object7;
                boolean bl10 = false;
                updateObject.setSkAdNetworkReportingEnabled((Boolean)it);
            }
            Object object8 = input.get(INPUT_IN_APP_PURCHASE_LOGGING_SHARED_SECRET);
            if (object8 != null) {
                it = object8;
                boolean bl11 = false;
                updateObject.setInAppPurchaseLoggingSharedSecret((String)it);
            }
            Object object9 = input.get(INPUT_APP_LINK_PARAMS);
            if (object9 != null) {
                List list;
                List list3;
                it = object9;
                boolean bl12 = false;
                $this$getListOfType$iv = input;
                key$iv = INPUT_APP_LINK_PARAMS;
                ahSdkConfigUpdateVO = updateObject;
                $i$f$getListOfType = false;
                Object object10 = $this$getListOfType$iv.get(key$iv);
                if (object10 != null) {
                    boolean bl13;
                    block38: {
                        it$iv = object10;
                        bl2 = false;
                        $this$asListOfType$iv$iv = (List)it$iv;
                        $i$f$asListOfType = false;
                        $this$all$iv$iv$iv = $this$asListOfType$iv$iv;
                        $i$f$all = false;
                        if ($this$all$iv$iv$iv instanceof Collection && ((Collection)$this$all$iv$iv$iv).isEmpty()) {
                            bl13 = true;
                        } else {
                            iterator = $this$all$iv$iv$iv.iterator();
                            while (iterator.hasNext()) {
                                it$iv$iv = element$iv$iv$iv = iterator.next();
                                bl = false;
                                if (it$iv$iv instanceof String) continue;
                                bl13 = false;
                                break block38;
                            }
                            bl13 = true;
                        }
                    }
                    list3 = bl13 ? $this$asListOfType$iv$iv : null;
                } else {
                    list3 = list = null;
                }
                if (list3 == null) {
                    list = CollectionsKt.emptyList();
                }
                ahSdkConfigUpdateVO.setAppLinkParams(list);
            }
            Object object11 = input.get(INPUT_BLOCKLIST_EVENTS);
            if (object11 != null) {
                List list;
                List list4;
                it = object11;
                boolean bl14 = false;
                $this$getListOfType$iv = input;
                key$iv = INPUT_BLOCKLIST_EVENTS;
                ahSdkConfigUpdateVO = updateObject;
                $i$f$getListOfType = false;
                Object object12 = $this$getListOfType$iv.get(key$iv);
                if (object12 != null) {
                    boolean bl15;
                    block39: {
                        it$iv = object12;
                        bl2 = false;
                        $this$asListOfType$iv$iv = (List)it$iv;
                        $i$f$asListOfType = false;
                        $this$all$iv$iv$iv = $this$asListOfType$iv$iv;
                        $i$f$all = false;
                        if ($this$all$iv$iv$iv instanceof Collection && ((Collection)$this$all$iv$iv$iv).isEmpty()) {
                            bl15 = true;
                        } else {
                            iterator = $this$all$iv$iv$iv.iterator();
                            while (iterator.hasNext()) {
                                it$iv$iv = element$iv$iv$iv = iterator.next();
                                bl = false;
                                if (it$iv$iv instanceof String) continue;
                                bl15 = false;
                                break block39;
                            }
                            bl15 = true;
                        }
                    }
                    list4 = bl15 ? $this$asListOfType$iv$iv : null;
                } else {
                    list4 = list = null;
                }
                if (list4 == null) {
                    list = CollectionsKt.emptyList();
                }
                ahSdkConfigUpdateVO.setBlocklistEvents(list);
            }
            Object object13 = input.get(INPUT_SELECTED_INDUSTRY);
            if (object13 != null) {
                it = object13;
                boolean bl16 = false;
                updateObject.setSelectedIndustry((String)it);
            }
            Object object14 = input.get(INPUT_SELECTED_EVENTS);
            if (object14 != null) {
                List list;
                List list5;
                it = object14;
                boolean bl17 = false;
                $this$getListOfType$iv = input;
                key$iv = INPUT_SELECTED_EVENTS;
                ahSdkConfigUpdateVO = updateObject;
                $i$f$getListOfType = false;
                Object object15 = $this$getListOfType$iv.get(key$iv);
                if (object15 != null) {
                    boolean bl18;
                    block40: {
                        it$iv = object15;
                        bl2 = false;
                        $this$asListOfType$iv$iv = (List)it$iv;
                        $i$f$asListOfType = false;
                        $this$all$iv$iv$iv = $this$asListOfType$iv$iv;
                        $i$f$all = false;
                        if ($this$all$iv$iv$iv instanceof Collection && ((Collection)$this$all$iv$iv$iv).isEmpty()) {
                            bl18 = true;
                        } else {
                            iterator = $this$all$iv$iv$iv.iterator();
                            while (iterator.hasNext()) {
                                it$iv$iv = element$iv$iv$iv = iterator.next();
                                bl = false;
                                if (it$iv$iv instanceof String) continue;
                                bl18 = false;
                                break block40;
                            }
                            bl18 = true;
                        }
                    }
                    list5 = bl18 ? $this$asListOfType$iv$iv : null;
                } else {
                    list5 = list = null;
                }
                if (list5 == null) {
                    list = CollectionsKt.emptyList();
                }
                ahSdkConfigUpdateVO.setSelectedEvents(list);
            }
            Object object16 = input.get(INPUT_IS_CONTACT_DATA_HASH_ENABLED);
            if (object16 != null) {
                it = object16;
                boolean bl19 = false;
                updateObject.setContactDataHashEnabled((Boolean)it);
            }
            Object object17 = input.get(INPUT_APPLE_PAY_PURCHASE_LOGGING);
            if (object17 == null) break block41;
            it = object17;
            boolean bl20 = false;
            updateObject.setApplePayPurchaseLoggingEnabled((Boolean)it);
        }
        return updateObject;
    }

    public static final /* synthetic */ AHPConfigFeatures access$getAhpConfigFeatures$p(AHSDKDataSourceConfigMutations $this) {
        return $this.ahpConfigFeatures;
    }

    public static final /* synthetic */ PipelineManager access$getPipelineManager$p(AHSDKDataSourceConfigMutations $this) {
        return $this.pipelineManager;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ AhSdkConfigUpdateVO access$buildAhSdkConfigUpdateObject(AHSDKDataSourceConfigMutations $this, Map input) {
        return $this.buildAhSdkConfigUpdateObject(input);
    }

    public static final /* synthetic */ AhSdkService access$getAhSdkManager$p(AHSDKDataSourceConfigMutations $this) {
        return $this.ahSdkManager;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/AHSDKDataSourceConfigMutations$Companion;", "", "()V", "INPUT_AAM_CONFIG_RULES", "", "INPUT_ADVERTISER_ID_COLLECTION_ENABLED", "INPUT_APPLE_PAY_PURCHASE_LOGGING", "INPUT_APP_LINK_AUTO_SETUP", "INPUT_APP_LINK_PARAMS", "INPUT_BLOCKLIST_EVENTS", "INPUT_DATASET_ID", "INPUT_IN_APP_PURCHASE_LOGGING", "INPUT_IN_APP_PURCHASE_LOGGING_SHARED_SECRET", "INPUT_IS_AUTO_LOG_ENABLED", "INPUT_IS_CONTACT_DATA_HASH_ENABLED", "INPUT_OS_VERSION", "INPUT_SDK_VERSION", "INPUT_SELECTED_EVENTS", "INPUT_SELECTED_INDUSTRY", "INPUT_SESSION_TIMEOUT_INTERVAL", "INPUT_SK_AD_NETWORK_REPORTING", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

