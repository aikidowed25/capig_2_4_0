/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.GraphApiClient
 *  com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.EnabledComponentFeatureConfigs
 *  com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.FeatureProperties
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  io.vertx.core.json.Json
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.updates.featurerollouts;

import com.facebook.business.cloudbridge.commons.web.GraphApiClient;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.FeatureConfigDownloader;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.EnabledComponentFeatureConfigs;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.FeatureInfo;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.FeatureInfoResponse;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.FeatureProperties;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.model.FeatureProperty;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import io.vertx.core.json.Json;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0016\u0010\t\u001a\u00020\r2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u000e\u0010\u0010\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/FeatureConfigDownloader;", "", "graphApiClient", "Lcom/facebook/business/cloudbridge/commons/web/GraphApiClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "(Lcom/facebook/business/cloudbridge/commons/web/GraphApiClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;)V", "convert", "Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/model/EnabledComponentFeatureConfigs;", "featureInfo", "Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/model/FeatureInfoResponse;", "Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/model/FeatureProperties;", "", "Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/model/FeatureProperty;", "getConfig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGraphApiUrl", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nFeatureConfigDownloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureConfigDownloader.kt\ncom/facebook/business/cloudbridge/hub/updates/featurerollouts/FeatureConfigDownloader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n774#2:68\n865#2,2:69\n1187#2,2:71\n1261#2,4:73\n774#2:77\n865#2,2:78\n1187#2,2:80\n1261#2,4:82\n*S KotlinDebug\n*F\n+ 1 FeatureConfigDownloader.kt\ncom/facebook/business/cloudbridge/hub/updates/featurerollouts/FeatureConfigDownloader\n*L\n47#1:68\n47#1:69,2\n48#1:71,2\n48#1:73,4\n56#1:77\n56#1:78,2\n57#1:80,2\n57#1:82,4\n*E\n"})
public final class FeatureConfigDownloader {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final GraphApiClient graphApiClient;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    public static final String CLOUDBRIDGE_FEATURE_INFO_ENDPOINT = "cloudbridge_feature_info";

    @Inject
    public FeatureConfigDownloader(@NotNull GraphApiClient graphApiClient, @NotNull ClusterMetadata clusterMetadata, @NotNull ConfigAccessor configAccessor) {
        Intrinsics.checkNotNullParameter((Object)graphApiClient, (String)"graphApiClient");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        this.graphApiClient = graphApiClient;
        this.clusterMetadata = clusterMetadata;
        this.configAccessor = configAccessor;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getConfig(@NotNull Continuation<? super EnabledComponentFeatureConfigs> $completion) {
        if (!($completion instanceof getConfig.1)) ** GOTO lbl-1000
        var7_2 = $completion;
        if ((var7_2.label & -2147483648) != 0) {
            var7_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ FeatureConfigDownloader this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getConfig((Continuation<? super EnabledComponentFeatureConfigs>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getGraphApiUrl((Continuation<? super String>)$continuation);
                if (v0 == var8_4) {
                    return var8_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (FeatureConfigDownloader)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                url = (String)v0;
                var4_6 = new Pair[]{TuplesKt.to((Object)"instance_id", (Object)this.clusterMetadata.getInstanceId()), TuplesKt.to((Object)"cluster_type", (Object)this.clusterMetadata.getClusterType().getValue()), TuplesKt.to((Object)"current_version", (Object)this.clusterMetadata.getAppVersion())};
                request = MapsKt.mapOf((Pair[])var4_6);
                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.graphApiClient.post(url, request, (Continuation)$continuation);
                if (v1 == var8_4) {
                    return var8_4;
                }
                ** GOTO lbl35
            }
            case 2: {
                this = (FeatureConfigDownloader)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                responseJson = (String)v1;
                response = (FeatureInfoResponse)Json.decodeValue((String)responseJson, FeatureInfoResponse.class);
                FeatureConfigDownloader.logger.debug((Function0)new Function0<Object>(response){
                    final /* synthetic */ FeatureInfoResponse $response;
                    {
                        this.$response = $response;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Loaded feature config " + this.$response;
                    }
                });
                Intrinsics.checkNotNull((Object)response);
                return this.convert(response);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final EnabledComponentFeatureConfigs convert(FeatureInfoResponse featureInfo) {
        void $this$associateTo$iv$iv;
        void $this$filterTo$iv$iv;
        Iterable $this$filter$iv = featureInfo.getFeatures();
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Iterable destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            FeatureInfo it = (FeatureInfo)element$iv$iv;
            boolean bl = false;
            if (!(it.getComponent() != null)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$associate$iv = (List)destination$iv$iv;
        boolean $i$f$associate = false;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
        destination$iv$iv = $this$associate$iv;
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
        boolean $i$f$associateTo = false;
        for (Object element$iv$iv : $this$associateTo$iv$iv) {
            Map map = destination$iv$iv2;
            FeatureInfo it = (FeatureInfo)element$iv$iv;
            boolean bl = false;
            String string = it.getComponent();
            Intrinsics.checkNotNull((Object)string);
            Pair pair = TuplesKt.to((Object)string, (Object)this.convert(it.getProperties()));
            map.put(pair.getFirst(), pair.getSecond());
        }
        Map map = destination$iv$iv2;
        return new EnabledComponentFeatureConfigs(map);
    }

    /*
     * WARNING - void declaration
     */
    private final FeatureProperties convert(List<FeatureProperty> featureInfo) {
        void $this$associateTo$iv$iv;
        void $this$filterTo$iv$iv;
        Iterable $this$filter$iv = featureInfo;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Iterable destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            FeatureProperty it = (FeatureProperty)element$iv$iv;
            boolean bl = false;
            if (!(it.getKey() != null && it.getValue() != null)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$associate$iv = (List)destination$iv$iv;
        boolean $i$f$associate = false;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
        destination$iv$iv = $this$associate$iv;
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
        boolean $i$f$associateTo = false;
        for (Object element$iv$iv : $this$associateTo$iv$iv) {
            Map map = destination$iv$iv2;
            FeatureProperty it = (FeatureProperty)element$iv$iv;
            boolean bl = false;
            String string = it.getKey();
            Intrinsics.checkNotNull((Object)string);
            String string2 = it.getValue();
            Intrinsics.checkNotNull((Object)string2);
            Pair pair = TuplesKt.to((Object)string, (Object)string2);
            map.put(pair.getFirst(), pair.getSecond());
        }
        Map map = destination$iv$iv2;
        return new FeatureProperties(map);
    }

    /*
     * Unable to fully structure code
     */
    private final Object getGraphApiUrl(Continuation<? super String> $completion) {
        if (!($completion instanceof getGraphApiUrl.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ FeatureConfigDownloader this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FeatureConfigDownloader.access$getGraphApiUrl(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                hubConfig = (SolutionsHubConfig)v0;
                graphApiRootUrl = StringsKt.removeSuffix((String)hubConfig.getFeatureBasedRolloutsServiceUrl(), (CharSequence)"/");
                return graphApiRootUrl + "/cloudbridge_feature_info";
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getGraphApiUrl(FeatureConfigDownloader $this, Continuation $completion) {
        return $this.getGraphApiUrl((Continuation<? super String>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/featurerollouts/FeatureConfigDownloader$Companion;", "", "()V", "CLOUDBRIDGE_FEATURE_INFO_ENDPOINT", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

