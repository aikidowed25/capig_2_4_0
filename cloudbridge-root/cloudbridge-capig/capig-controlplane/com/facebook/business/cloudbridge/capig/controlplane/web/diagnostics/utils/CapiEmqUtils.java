/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebUtils
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.meta.business.cloudbridge.util.GraphVersionKt
 *  io.vertx.core.Future
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils.CapiEmqUtils;
import com.facebook.business.cloudbridge.commons.web.WebUtils;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.meta.business.cloudbridge.util.GraphVersionKt;
import io.vertx.core.Future;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\u001c\u001d\u001eB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J.\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000eJ(\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0086@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/CapiEmqUtils;", "", "()V", "logger", "Lmu/KLogger;", "fetchEmqData", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/CapiEmqUtils$EmqApiResponse;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "graphApiBaseUrl", "", "config", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/CapiEmqUtils$CapiDestinationData;", "dataDestinationId", "(Lio/vertx/ext/web/client/WebClient;Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/CapiEmqUtils$CapiDestinationData;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCapiDestinationData", "tenantId", "dataDestinationDTO", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCapiEmqScores", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/CapiEmqUtils$EmqScoreData;", "webArray", "Lio/vertx/core/json/JsonArray;", "(Lio/vertx/core/json/JsonArray;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CapiDestinationData", "EmqApiResponse", "EmqScoreData", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCapiEmqUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapiEmqUtils.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/CapiEmqUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1611#2,9:206\n1863#2:215\n1864#2:217\n1620#2:218\n1#3:216\n*S KotlinDebug\n*F\n+ 1 CapiEmqUtils.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/CapiEmqUtils\n*L\n99#1:206,9\n99#1:215\n99#1:217\n99#1:218\n99#1:216\n*E\n"})
public final class CapiEmqUtils {
    @NotNull
    public static final CapiEmqUtils INSTANCE = new CapiEmqUtils();
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

    private CapiEmqUtils() {
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getCapiDestinationData(@NotNull String var1_1, @NotNull DataDestinationDTO var2_2, @NotNull DataDestinationDbDao var3_3, @NotNull Continuation<? super CapiDestinationData> $completion) {
        if (!($completion instanceof getCapiDestinationData.1)) ** GOTO lbl-1000
        var12_5 = $completion;
        if ((var12_5.label & -2147483648) != 0) {
            var12_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CapiEmqUtils this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCapiDestinationData(null, null, null, (Continuation<? super CapiDestinationData>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = dataDestinationDTO;
                $continuation.label = 1;
                v0 = dataDestinationDbDao.getById((String)tenantId, dataDestinationDTO.getId(), (Continuation)$continuation);
                if (v0 == var13_7) {
                    return var13_7;
                }
                ** GOTO lbl22
            }
            case 1: {
                dataDestinationDTO = (DataDestinationDTO)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                Intrinsics.checkNotNull((Object)v0);
                destinationConfig = (DataDestinationConfig)v0;
                v1 = customConfigs = (MetaCAPIConfig)ConversionKt.readConfig((Map)destinationConfig.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                accessToken = v1 != null ? v1.getAccessToken() : null;
                v2 = customConfigs;
                metaDatasetId = v2 != null ? v2.getDestinationId() : null;
                v3 = customConfigs;
                apiVersion = GraphVersionKt.getSupportedGraphVersion((String)(v3 != null ? v3.getApiVersion() : null));
                var10_13 = metaDatasetId;
                if (var10_13 == null || var10_13.length() == 0) {
                    CapiEmqUtils.logger.error((Function0)new Function0<Object>(dataDestinationDTO){
                        final /* synthetic */ DataDestinationDTO $dataDestinationDTO;
                        {
                            this.$dataDestinationDTO = $dataDestinationDTO;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Dataset ID is null/empty for destination " + this.$dataDestinationDTO.getId();
                        }
                    });
                    v4 = null;
                } else {
                    var10_13 = accessToken;
                    if (var10_13 == null || var10_13.length() == 0) {
                        CapiEmqUtils.logger.error((Function0)new Function0<Object>(dataDestinationDTO){
                            final /* synthetic */ DataDestinationDTO $dataDestinationDTO;
                            {
                                this.$dataDestinationDTO = $dataDestinationDTO;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Access token is null/empty for destination " + this.$dataDestinationDTO.getId();
                            }
                        });
                        v4 = null;
                    } else {
                        v4 = new CapiDestinationData(accessToken, metaDatasetId, apiVersion);
                    }
                }
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object fetchEmqData(@NotNull WebClient var1_1, @NotNull String var2_2, @NotNull CapiDestinationData var3_3, @NotNull String var4_4, @NotNull Continuation<? super EmqApiResponse> $completion) {
        if (!($completion instanceof fetchEmqData.1)) ** GOTO lbl-1000
        var9_6 = $completion;
        if ((var9_6.label & -2147483648) != 0) {
            var9_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CapiEmqUtils this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchEmqData(null, null, null, null, (Continuation<? super EmqApiResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = var1_1.getAbs((String)graphApiBaseUrl + "/" + config.getApiVersion() + "/dataset_quality").addQueryParam("access_token", config.getAccessToken()).addQueryParam("dataset_id", config.getMetaDatasetId()).addQueryParam("fields", "web{event_match_quality,event_name}").send();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"send(...)");
                $continuation.L$0 = dataDestinationId;
                $continuation.label = 1;
                v1 = VertxCoroutineKt.coAwait((Future)v0, (Continuation)$continuation);
                ** if (v1 != var10_8) goto lbl21
lbl20:
                // 1 sources

                return var10_8;
lbl21:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                dataDestinationId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl28:
                    // 2 sources

                    if (!WebUtils.INSTANCE.isSuccessResponse((response = (HttpResponse)v1).statusCode())) {
                        errorMsg = "API request failed with status " + response.statusCode() + " for destination " + dataDestinationId;
                        CapiEmqUtils.logger.error((Function0)new Function0<Object>(errorMsg){
                            final /* synthetic */ String $errorMsg;
                            {
                                this.$errorMsg = $errorMsg;
                                super(0);
                            }

                            public final Object invoke() {
                                return this.$errorMsg;
                            }
                        });
                        return new EmqApiResponse(false, null, errorMsg);
                    }
                    webArray = response.bodyAsJsonObject().getJsonArray("web");
                    return new EmqApiResponse(true, webArray, null, 4, null);
                }
                catch (Exception e) {
                    errorMsg = "Exception occurred while fetching EMQ data for destination " + dataDestinationId + ": " + e.getMessage();
                    CapiEmqUtils.logger.error((Throwable)e, (Function0)new Function0<Object>(errorMsg){
                        final /* synthetic */ String $errorMsg;
                        {
                            this.$errorMsg = $errorMsg;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$errorMsg;
                        }
                    });
                    return new EmqApiResponse(false, null, errorMsg);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public final Object getCapiEmqScores(@Nullable JsonArray webArray, @NotNull Continuation<? super List<EmqScoreData>> $completion) {
        void $this$mapNotNullTo$iv$iv;
        if (webArray == null || webArray.size() <= 0) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv = (Iterable)webArray;
        boolean $i$f$mapNotNull = false;
        Iterable iterable = $this$mapNotNull$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv$iv$iv.iterator();
        while (iterator.hasNext()) {
            EmqScoreData emqScoreData;
            Object element$iv$iv$iv;
            Object element$iv$iv = element$iv$iv$iv = iterator.next();
            boolean bl = false;
            Object eventData = element$iv$iv;
            boolean bl2 = false;
            Intrinsics.checkNotNull(eventData, (String)"null cannot be cast to non-null type io.vertx.core.json.JsonObject");
            JsonObject emqData = ((JsonObject)eventData).getJsonObject("event_match_quality");
            if (emqData != null && emqData.containsKey("composite_score")) {
                EmqScoreData emqScoreData2;
                try {
                    Double score = emqData.getDouble("composite_score");
                    Intrinsics.checkNotNull((Object)score);
                    emqScoreData2 = new EmqScoreData(score);
                }
                catch (Exception e) {
                    emqScoreData2 = null;
                }
                emqScoreData = emqScoreData2;
            } else {
                emqScoreData = null;
            }
            if (emqScoreData == null) continue;
            EmqScoreData it$iv$iv = emqScoreData;
            boolean bl3 = false;
            destination$iv$iv.add(it$iv$iv);
        }
        return (List)destination$iv$iv;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J+\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/CapiEmqUtils$CapiDestinationData;", "", "accessToken", "", "metaDatasetId", "apiVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getApiVersion", "getMetaDatasetId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class CapiDestinationData {
        @Nullable
        private final String accessToken;
        @Nullable
        private final String metaDatasetId;
        @NotNull
        private final String apiVersion;

        public CapiDestinationData(@Nullable String accessToken, @Nullable String metaDatasetId, @NotNull String apiVersion) {
            Intrinsics.checkNotNullParameter((Object)apiVersion, (String)"apiVersion");
            this.accessToken = accessToken;
            this.metaDatasetId = metaDatasetId;
            this.apiVersion = apiVersion;
        }

        @Nullable
        public final String getAccessToken() {
            return this.accessToken;
        }

        @Nullable
        public final String getMetaDatasetId() {
            return this.metaDatasetId;
        }

        @NotNull
        public final String getApiVersion() {
            return this.apiVersion;
        }

        @Nullable
        public final String component1() {
            return this.accessToken;
        }

        @Nullable
        public final String component2() {
            return this.metaDatasetId;
        }

        @NotNull
        public final String component3() {
            return this.apiVersion;
        }

        @NotNull
        public final CapiDestinationData copy(@Nullable String accessToken, @Nullable String metaDatasetId, @NotNull String apiVersion) {
            Intrinsics.checkNotNullParameter((Object)apiVersion, (String)"apiVersion");
            return new CapiDestinationData(accessToken, metaDatasetId, apiVersion);
        }

        public static /* synthetic */ CapiDestinationData copy$default(CapiDestinationData capiDestinationData, String string, String string2, String string3, int n, Object object) {
            if ((n & 1) != 0) {
                string = capiDestinationData.accessToken;
            }
            if ((n & 2) != 0) {
                string2 = capiDestinationData.metaDatasetId;
            }
            if ((n & 4) != 0) {
                string3 = capiDestinationData.apiVersion;
            }
            return capiDestinationData.copy(string, string2, string3);
        }

        @NotNull
        public String toString() {
            return "CapiDestinationData(accessToken=" + this.accessToken + ", metaDatasetId=" + this.metaDatasetId + ", apiVersion=" + this.apiVersion + ")";
        }

        public int hashCode() {
            int result = this.accessToken == null ? 0 : this.accessToken.hashCode();
            result = result * 31 + (this.metaDatasetId == null ? 0 : this.metaDatasetId.hashCode());
            result = result * 31 + this.apiVersion.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CapiDestinationData)) {
                return false;
            }
            CapiDestinationData capiDestinationData = (CapiDestinationData)other;
            if (!Intrinsics.areEqual((Object)this.accessToken, (Object)capiDestinationData.accessToken)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.metaDatasetId, (Object)capiDestinationData.metaDatasetId)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.apiVersion, (Object)capiDestinationData.apiVersion);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0007H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/CapiEmqUtils$EmqApiResponse;", "", "success", "", "webArray", "Lio/vertx/core/json/JsonArray;", "errorMessage", "", "(ZLio/vertx/core/json/JsonArray;Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "getSuccess", "()Z", "getWebArray", "()Lio/vertx/core/json/JsonArray;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class EmqApiResponse {
        private final boolean success;
        @Nullable
        private final JsonArray webArray;
        @Nullable
        private final String errorMessage;

        public EmqApiResponse(boolean success, @Nullable JsonArray webArray, @Nullable String errorMessage) {
            this.success = success;
            this.webArray = webArray;
            this.errorMessage = errorMessage;
        }

        public /* synthetic */ EmqApiResponse(boolean bl, JsonArray jsonArray, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 4) != 0) {
                string = null;
            }
            this(bl, jsonArray, string);
        }

        public final boolean getSuccess() {
            return this.success;
        }

        @Nullable
        public final JsonArray getWebArray() {
            return this.webArray;
        }

        @Nullable
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final boolean component1() {
            return this.success;
        }

        @Nullable
        public final JsonArray component2() {
            return this.webArray;
        }

        @Nullable
        public final String component3() {
            return this.errorMessage;
        }

        @NotNull
        public final EmqApiResponse copy(boolean success, @Nullable JsonArray webArray, @Nullable String errorMessage) {
            return new EmqApiResponse(success, webArray, errorMessage);
        }

        public static /* synthetic */ EmqApiResponse copy$default(EmqApiResponse emqApiResponse, boolean bl, JsonArray jsonArray, String string, int n, Object object) {
            if ((n & 1) != 0) {
                bl = emqApiResponse.success;
            }
            if ((n & 2) != 0) {
                jsonArray = emqApiResponse.webArray;
            }
            if ((n & 4) != 0) {
                string = emqApiResponse.errorMessage;
            }
            return emqApiResponse.copy(bl, jsonArray, string);
        }

        @NotNull
        public String toString() {
            return "EmqApiResponse(success=" + this.success + ", webArray=" + this.webArray + ", errorMessage=" + this.errorMessage + ")";
        }

        public int hashCode() {
            int result = Boolean.hashCode(this.success);
            result = result * 31 + (this.webArray == null ? 0 : this.webArray.hashCode());
            result = result * 31 + (this.errorMessage == null ? 0 : this.errorMessage.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmqApiResponse)) {
                return false;
            }
            EmqApiResponse emqApiResponse = (EmqApiResponse)other;
            if (this.success != emqApiResponse.success) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.webArray, (Object)emqApiResponse.webArray)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.errorMessage, (Object)emqApiResponse.errorMessage);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/utils/CapiEmqUtils$EmqScoreData;", "", "compositeScore", "", "(D)V", "getCompositeScore", "()D", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class EmqScoreData {
        private final double compositeScore;

        public EmqScoreData(double compositeScore) {
            this.compositeScore = compositeScore;
        }

        public final double getCompositeScore() {
            return this.compositeScore;
        }

        public final double component1() {
            return this.compositeScore;
        }

        @NotNull
        public final EmqScoreData copy(double compositeScore) {
            return new EmqScoreData(compositeScore);
        }

        public static /* synthetic */ EmqScoreData copy$default(EmqScoreData emqScoreData, double d, int n, Object object) {
            if ((n & 1) != 0) {
                d = emqScoreData.compositeScore;
            }
            return emqScoreData.copy(d);
        }

        @NotNull
        public String toString() {
            return "EmqScoreData(compositeScore=" + this.compositeScore + ")";
        }

        public int hashCode() {
            return Double.hashCode(this.compositeScore);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmqScoreData)) {
                return false;
            }
            EmqScoreData emqScoreData = (EmqScoreData)other;
            return Double.compare(this.compositeScore, emqScoreData.compositeScore) == 0;
        }
    }
}

