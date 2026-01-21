/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  io.vertx.core.json.Json
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.io.TextStreamsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.graphql.data.FeatureDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.PartnerConfigDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.RouteDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.RoutesDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.RoutesQuery;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.vertx.core.json.Json;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 #2\u00020\u0001:\u0001#B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J*\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J*\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J*\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001aJ*\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0082@\u00a2\u0006\u0002\u0010 J\"\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0082@\u00a2\u0006\u0002\u0010\"R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/RoutesQuery;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "disableFeatures", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/FeatureDTO;", "features", "featureCodes", "", "", "disablePartnerFeatures", "Lcom/facebook/business/cloudbridge/hub/graphql/data/PartnerConfigDTO;", "partnerConfig", "enableFeatures", "enableSolutionFeatures", "Lcom/facebook/business/cloudbridge/hub/graphql/data/RouteDTO;", "solutions", "get", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/RoutesDTO;", "processPartnerConfig", "env", "Lgraphql/schema/DataFetchingEnvironment;", "(Ljava/util/List;Lgraphql/schema/DataFetchingEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processSolutions", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nRoutesQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoutesQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/RoutesQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,116:1\n1557#2:117\n1628#2,3:118\n1557#2:121\n1628#2,3:122\n1557#2:125\n1628#2,3:126\n1557#2:129\n1628#2,3:130\n*S KotlinDebug\n*F\n+ 1 RoutesQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/RoutesQuery\n*L\n78#1:117\n78#1:118,3\n88#1:121\n88#1:122,3\n96#1:125\n96#1:126,3\n108#1:129\n108#1:130,3\n*E\n"})
public final class RoutesQuery {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    public static final String ROUTES_RESOURCE = "com/facebook/business/cloudbridge/hub/routeConfig.json";

    @Inject
    public RoutesQuery(@NotNull CloudBridgeScopes scopes, @NotNull AuthzEngine authzEngine, @NotNull CloudbridgeFlags flags, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.scopes = scopes;
        this.authzEngine = authzEngine;
        this.flags = flags;
        this.configDao = configDao;
    }

    @NotNull
    public final DataFetcher<CompletionStage<RoutesDTO>> get() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super RoutesDTO>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ RoutesQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = this.this$0.getClass().getClassLoader().getResource("com/facebook/business/cloudbridge/hub/routeConfig.json");
                        if (v0 != null) {
                            var5_4 = v0;
                            var6_5 = Charsets.UTF_8;
                            var7_6 = TextStreamsKt.readBytes((URL)var5_4);
                            v1 = new String(var7_6, var6_5);
                        } else {
                            v1 = null;
                        }
                        configJson = v1;
                        defaultRoutes = (RoutesDTO)Json.CODEC.fromString(configJson, RoutesDTO.class);
                        this.L$0 = defaultRoutes;
                        this.label = 1;
                        v2 = RoutesQuery.access$processPartnerConfig(this.this$0, defaultRoutes.getPartnerConfig(), env, (Continuation)this);
                        if (v2 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl26
                    }
                    case 1: {
                        defaultRoutes = (RoutesDTO)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl26:
                        // 2 sources

                        partnerConfig = (List)v2;
                        this.L$0 = defaultRoutes;
                        this.L$1 = partnerConfig;
                        this.label = 2;
                        v3 = RoutesQuery.access$processSolutions(this.this$0, defaultRoutes.getSolutions(), (Continuation)this);
                        if (v3 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl39
                    }
                    case 2: {
                        partnerConfig = (List)this.L$1;
                        defaultRoutes = (RoutesDTO)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl39:
                        // 2 sources

                        solutionsConfig = (List)v3;
                        return new RoutesDTO(defaultRoutes.getRoute(), partnerConfig, solutionsConfig);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super RoutesDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object processPartnerConfig(List<PartnerConfigDTO> var1_1, DataFetchingEnvironment var2_2, Continuation<? super List<PartnerConfigDTO>> $completion) {
        if (!($completion instanceof processPartnerConfig.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ RoutesQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return RoutesQuery.access$processPartnerConfig(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                roleStore = new RoutingContextRoleStore(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env));
                $continuation.L$0 = this;
                $continuation.L$1 = partnerConfig;
                $continuation.label = 1;
                v0 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.ADMIN, (RoleStore)((RoleStore)roleStore), (boolean)false, (Continuation)$continuation, (int)4, null);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl25
            }
            case 1: {
                partnerConfig = (List<PartnerConfigDTO>)$continuation.L$1;
                this = (RoutesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                isAdmin = (Boolean)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = partnerConfig;
                $continuation.Z$0 = isAdmin;
                $continuation.label = 2;
                v1 = this.flags.get("COST_MANAGEMENT", (Continuation)$continuation);
                if (v1 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl40
            }
            case 2: {
                isAdmin = $continuation.Z$0;
                partnerConfig = (List)$continuation.L$1;
                this = (RoutesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl40:
                // 2 sources

                v2 = ((CloudbridgeFlagSet)v1).getBool("enabled");
                isCostManagementEnabled = v2 != null ? v2 : true;
                filteredPartnerConfig = partnerConfig;
                if (!isAdmin) {
                    filteredPartnerConfig = this.disablePartnerFeatures(filteredPartnerConfig, SetsKt.setOf((Object)"clients"));
                }
                if (!isCostManagementEnabled) {
                    filteredPartnerConfig = this.disablePartnerFeatures(filteredPartnerConfig, SetsKt.setOf((Object)"costManagement"));
                }
                return filteredPartnerConfig;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object processSolutions(List<RouteDTO> var1_1, Continuation<? super List<RouteDTO>> $completion) {
        if (!($completion instanceof processSolutions.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ RoutesQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return RoutesQuery.access$processSolutions(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = solutions;
                $continuation.label = 1;
                v0 = this.flags.get("PARTNER_INTEGRATIONS", (Continuation)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                solutions = (List)$continuation.L$1;
                this = (RoutesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                v1 = ((CloudbridgeFlagSet)v0).getBool("enabled");
                partnerIntegrationFlagEnabled = (int)(v1 != null ? v1 : true);
                $continuation.L$0 = this;
                $continuation.L$1 = solutions;
                $continuation.I$0 = partnerIntegrationFlagEnabled;
                $continuation.label = 2;
                v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v2 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl40
            }
            case 2: {
                partnerIntegrationFlagEnabled = $continuation.I$0;
                solutions = (List)$continuation.L$1;
                this = (RoutesQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl40:
                // 2 sources

                partnerConfig = (PartnerConfig)v2;
                partnerIntegrationsConfig = partnerConfig.getPartnerIntegrationsConfig();
                partnerEnabledIntegration = partnerIntegrationsConfig.getEnabled();
                return partnerIntegrationFlagEnabled != 0 && partnerEnabledIntegration != false ? this.enableSolutionFeatures(solutions, SetsKt.setOf((Object)"partner-integrations")) : var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final List<RouteDTO> enableSolutionFeatures(List<RouteDTO> solutions, Set<String> featureCodes) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = solutions;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void route;
            RouteDTO routeDTO = (RouteDTO)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(RouteDTO.copy$default((RouteDTO)route, null, null, null, this.enableFeatures(route.getFeatures(), featureCodes), 7, null));
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    private final List<PartnerConfigDTO> disablePartnerFeatures(List<PartnerConfigDTO> partnerConfig, Set<String> featureCodes) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = partnerConfig;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void config;
            PartnerConfigDTO partnerConfigDTO = (PartnerConfigDTO)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(PartnerConfigDTO.copy$default((PartnerConfigDTO)config, null, null, this.disableFeatures(config.getFeatures(), featureCodes), 3, null));
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    private final List<FeatureDTO> disableFeatures(List<FeatureDTO> features, Set<String> featureCodes) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = features;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            FeatureDTO featureDTO = (FeatureDTO)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(featureCodes.contains(it.getFeatureCode()) ? FeatureDTO.copy$default((FeatureDTO)it, null, null, null, false, false, 23, null) : it);
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    private final List<FeatureDTO> enableFeatures(List<FeatureDTO> features, Set<String> featureCodes) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = features;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            FeatureDTO featureDTO = (FeatureDTO)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(featureCodes.contains(it.getFeatureCode()) ? FeatureDTO.copy$default((FeatureDTO)it, null, null, null, true, false, 23, null) : it);
        }
        return (List)destination$iv$iv;
    }

    public static final /* synthetic */ Object access$processPartnerConfig(RoutesQuery $this, List partnerConfig, DataFetchingEnvironment env, Continuation $completion) {
        return $this.processPartnerConfig(partnerConfig, env, (Continuation<? super List<PartnerConfigDTO>>)$completion);
    }

    public static final /* synthetic */ Object access$processSolutions(RoutesQuery $this, List solutions, Continuation $completion) {
        return $this.processSolutions(solutions, (Continuation<? super List<RouteDTO>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/RoutesQuery$Companion;", "", "()V", "ROUTES_RESOURCE", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

