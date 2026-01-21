/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient$DefaultImpls
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeConfig
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelConfigVO
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.EventRuleGroupVO
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.IwlParametersVO
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.google.gson.Gson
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
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventRuleGroupDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.GatewayFirstPartyPixelConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.IWLParametersDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.GatewayPixelQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeConfig;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.EventRuleGroupVO;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.IwlParametersVO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.google.gson.Gson;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001b\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0096\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/GatewayPixelQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GatewayFirstPartyPixelConfigDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "ahPixelService", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;", "openBridgeClient", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;)V", "fetcher", "logger", "Lmu/KLogger;", "convertToESTRuleGroupsDTO", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventRuleGroupDTO;", "rule", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/EventRuleGroupVO;", "convertToGatewayPixelConfigDTO", "config", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/AhPixelConfigVO;", "isFromMetaPixelEnabled", "", "(Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/AhPixelConfigVO;Ljava/lang/Boolean;)Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GatewayFirstPartyPixelConfigDTO;", "convertToIWLParametersDTO", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/IWLParametersDTO;", "parameters", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/IwlParametersVO;", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGatewayPixelQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GatewayPixelQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/GatewayPixelQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n1557#2:120\n1628#2,3:121\n1557#2:124\n1628#2,3:125\n*S KotlinDebug\n*F\n+ 1 GatewayPixelQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/GatewayPixelQuery\n*L\n72#1:120\n72#1:121,3\n73#1:124\n73#1:125,3\n*E\n"})
public final class GatewayPixelQuery
implements DataFetcher<CompletionStage<GatewayFirstPartyPixelConfigDTO>> {
    @NotNull
    private final AhPixelService ahPixelService;
    @NotNull
    private final OpenBridgeClient openBridgeClient;
    @NotNull
    private final KLogger logger;
    @NotNull
    private final DataFetcher<CompletionStage<GatewayFirstPartyPixelConfigDTO>> fetcher;

    @Inject
    public GatewayPixelQuery(@NotNull CloudBridgeScopes scopes, @NotNull AhPixelService ahPixelService, @NotNull OpenBridgeClient openBridgeClient) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)ahPixelService, (String)"ahPixelService");
        Intrinsics.checkNotNullParameter((Object)openBridgeClient, (String)"openBridgeClient");
        this.ahPixelService = ahPixelService;
        this.openBridgeClient = openBridgeClient;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super GatewayFirstPartyPixelConfigDTO>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ GatewayPixelQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var9_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("pixelId");
                        Intrinsics.checkNotNull((Object)v0);
                        pixelId = (String)v0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v1 = GatewayPixelQuery.access$getAhPixelService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = pixelId;
                        this.L$1 = tenantId;
                        this.label = 1;
                        v2 = v1.getAHPixel(tenantId, pixelId, (Continuation)this);
                        ** if (v2 != var9_2) goto lbl20
lbl19:
                        // 1 sources

                        return var9_2;
lbl20:
                        // 1 sources

                        ** GOTO lbl28
                    }
                    case 1: {
                        tenantId = (String)this.L$1;
                        pixelId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl28:
                        // 2 sources

                        v3 = (AhPixelConfigVO)v2;
                        if (v3 == null) {
                            throw new NotFoundSGException("Not be able find the config for data source " + pixelId + " in tenant " + tenantId, null, 2, null);
                        }
                        config = v3;
                        isFromMetaPixelEnabled = null;
                        metaConfig = (MetaCAPIConfig)new Gson().fromJson(config.getMetaCAPIConfig(), MetaCAPIConfig.class);
                        if (metaConfig == null || metaConfig.getDestinationId() == null) ** GOTO lbl55
                        v4 = GatewayPixelQuery.access$getOpenBridgeClient$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        v5 = metaConfig.getDestinationId();
                        Intrinsics.checkNotNull((Object)v5);
                        this.L$0 = config;
                        this.L$1 = null;
                        this.label = 2;
                        v6 = OpenBridgeClient.DefaultImpls.getOpenBridgeForPixel$default((OpenBridgeClient)v4, (String)tenantId, (String)v5, (MetaCAPIConfig)metaConfig, null, (Continuation)((Continuation)this), (int)8, null);
                        ** if (v6 != var9_2) goto lbl45
lbl44:
                        // 1 sources

                        return var9_2;
lbl45:
                        // 1 sources

                        ** GOTO lbl53
                    }
                    case 2: {
                        isFromMetaPixelEnabled = null;
                        config = (AhPixelConfigVO)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v6 = $result;
lbl53:
                            // 2 sources

                            if ((openBridgeConfig = (OpenBridgeConfig)v6) != null) {
                                isFromMetaPixelEnabled = openBridgeConfig.isSGWPixelFromMetaPixel();
                            }
lbl55:
                            // 4 sources

                            var3_4 = GatewayPixelQuery.access$convertToGatewayPixelConfigDTO(this.this$0, config, isFromMetaPixelEnabled);
                        }
                        catch (Exception e) {
                            GatewayPixelQuery.access$getLogger$p(this.this$0).error((Throwable)e, (Function0)new Function0<Object>(e){
                                final /* synthetic */ Exception $e;
                                {
                                    this.$e = $e;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Could not query gateway pixel settings. " + this.$e.getMessage();
                                }
                            });
                            var3_4 = null;
                        }
                        return var3_4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super GatewayFirstPartyPixelConfigDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public CompletionStage<GatewayFirstPartyPixelConfigDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    /*
     * WARNING - void declaration
     */
    private final GatewayFirstPartyPixelConfigDTO convertToGatewayPixelConfigDTO(AhPixelConfigVO config, Boolean isFromMetaPixelEnabled) {
        List list;
        List list2;
        Iterable iterable;
        Iterable destination$iv$iv;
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
        return new GatewayFirstPartyPixelConfigDTO(config.getId(), config.getName(), config.getCreationTime(), config.getEnabledStatus(), config.getPlugins(), config.getAamFields(), estRuleDTO, iwlParametersDTO, config.getCreationSourcePlatform(), config.getCreationSourceId(), config.getCustomIntegrityScript(), isFromMetaPixelEnabled);
    }

    private final EventRuleGroupDTO convertToESTRuleGroupsDTO(EventRuleGroupVO rule) {
        return new EventRuleGroupDTO(rule.getPixelId(), rule.getRuleId(), rule.getDerivedEventName(), rule.getRuleCreationSourceType(), rule.getRuleStatusType(), rule.getRulePurpose(), rule.getTransforms(), rule.getCondition(), rule.getCreationSourcePlatform(), rule.getCreationSourceId());
    }

    private final IWLParametersDTO convertToIWLParametersDTO(IwlParametersVO parameters) {
        return new IWLParametersDTO(parameters.getPixelId(), parameters.getRuleId(), parameters.getIwlParameterId(), parameters.getExtractorType(), parameters.getExtractorConfig(), parameters.getEventType(), parameters.getDomainURI(), parameters.getCreationSourcePlatform(), parameters.getCreationSourceId());
    }

    public static final /* synthetic */ AhPixelService access$getAhPixelService$p(GatewayPixelQuery $this) {
        return $this.ahPixelService;
    }

    public static final /* synthetic */ OpenBridgeClient access$getOpenBridgeClient$p(GatewayPixelQuery $this) {
        return $this.openBridgeClient;
    }

    public static final /* synthetic */ GatewayFirstPartyPixelConfigDTO access$convertToGatewayPixelConfigDTO(GatewayPixelQuery $this, AhPixelConfigVO config, Boolean isFromMetaPixelEnabled) {
        return $this.convertToGatewayPixelConfigDTO(config, isFromMetaPixelEnabled);
    }

    public static final /* synthetic */ KLogger access$getLogger$p(GatewayPixelQuery $this) {
        return $this.logger;
    }
}

