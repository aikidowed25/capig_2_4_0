/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryAhpSourceAndDestinationSnapshot
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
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
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.AhpEventSourceAndDestinationCountProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.DataDestinationShallowDTO;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.DataSourceShallowDTO;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.PipelineIndexDTO;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryAhpSourceAndDestinationSnapshot;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import io.vertx.core.json.JsonObject;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0082@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/AhpEventSourceAndDestinationCountProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDaoCacheWrapper;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "", "getPipelines", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/PipelineIndexDTO;", "tenantId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantIds", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAhpEventSourceAndDestinationCountProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AhpEventSourceAndDestinationCountProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/AhpEventSourceAndDestinationCountProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,223:1\n1557#2:224\n1628#2,3:225\n1557#2:228\n1628#2,2:229\n1557#2:231\n1628#2,3:232\n1557#2:235\n1628#2,3:236\n1630#2:239\n1368#2:240\n1454#2,5:241\n1368#2:246\n1454#2,2:247\n774#2:249\n865#2,2:250\n1557#2:252\n1628#2,3:253\n1456#2,3:256\n1368#2:259\n1454#2,2:260\n774#2:262\n865#2,2:263\n1557#2:265\n1628#2,3:266\n1456#2,3:269\n1368#2:272\n1454#2,2:273\n774#2:275\n865#2,2:276\n1557#2:278\n1628#2,3:279\n1456#2,3:282\n1368#2:285\n1454#2,2:286\n774#2:288\n865#2,2:289\n1557#2:291\n1628#2,3:292\n1456#2,3:295\n1368#2:298\n1454#2,2:299\n774#2:301\n865#2,2:302\n1557#2:304\n1628#2,3:305\n1456#2,3:308\n1368#2:311\n1454#2,2:312\n774#2:314\n865#2,2:315\n1557#2:317\n1628#2,3:318\n1456#2,3:321\n1368#2:324\n1454#2,2:325\n774#2:327\n865#2,2:328\n1557#2:330\n1628#2,3:331\n1456#2,3:334\n774#2:337\n865#2,2:338\n774#2:340\n865#2:341\n1755#2,3:342\n1755#2,3:345\n866#2:348\n774#2:349\n865#2:350\n1755#2,3:351\n866#2:354\n774#2:355\n865#2:356\n1755#2,3:357\n866#2:360\n774#2:361\n865#2:362\n1755#2,3:363\n866#2:366\n774#2:367\n865#2:368\n1755#2,3:369\n866#2:372\n*S KotlinDebug\n*F\n+ 1 AhpEventSourceAndDestinationCountProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/AhpEventSourceAndDestinationCountProvider\n*L\n49#1:224\n49#1:225,3\n53#1:228\n53#1:229,2\n55#1:231\n55#1:232,3\n59#1:235\n59#1:236,3\n53#1:239\n86#1:240\n86#1:241,5\n88#1:246\n88#1:247,2\n90#1:249\n90#1:250,2\n91#1:252\n91#1:253,3\n88#1:256,3\n95#1:259\n95#1:260,2\n97#1:262\n97#1:263,2\n98#1:265\n98#1:266,3\n95#1:269,3\n102#1:272\n102#1:273,2\n103#1:275\n103#1:276,2\n103#1:278\n103#1:279,3\n102#1:282,3\n108#1:285\n108#1:286,2\n109#1:288\n109#1:289,2\n109#1:291\n109#1:292,3\n108#1:295,3\n114#1:298\n114#1:299,2\n116#1:301\n116#1:302,2\n117#1:304\n117#1:305,3\n114#1:308,3\n122#1:311\n122#1:312,2\n124#1:314\n124#1:315,2\n125#1:317\n125#1:318,3\n122#1:321,3\n130#1:324\n130#1:325,2\n132#1:327\n132#1:328,2\n133#1:330\n133#1:331,3\n130#1:334,3\n138#1:337\n138#1:338,2\n143#1:340\n143#1:341\n145#1:342,3\n147#1:345,3\n143#1:348\n153#1:349\n153#1:350\n155#1:351,3\n153#1:354\n158#1:355\n158#1:356\n160#1:357,3\n158#1:360\n167#1:361\n167#1:362\n169#1:363,3\n167#1:366\n172#1:367\n172#1:368\n174#1:369,3\n172#1:372\n*E\n"})
public final class AhpEventSourceAndDestinationCountProvider
implements MetricsProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final PipelineDbDaoCacheWrapper pipelineDbDao;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    public static final int FETCH_LAST_MINS = 15;

    @Inject
    public AhpEventSourceAndDestinationCountProvider(@NotNull MetricsAggregator metricsAggregator, @NotNull TenantDbDao tenantDbDao, @NotNull PipelineDbDaoCacheWrapper pipelineDbDao, @NotNull AHPConfigFeatures ahpConfigFeatures) {
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        this.metricsAggregator = metricsAggregator;
        this.tenantDbDao = tenantDbDao;
        this.pipelineDbDao = pipelineDbDao;
        this.ahpConfigFeatures = ahpConfigFeatures;
    }

    @NotNull
    public String getName() {
        return "AHP_Event_Source_And_Destination_Count_Provider";
    }

    /*
     * Unable to fully structure code
     */
    private final Object getTenantIds(Continuation<? super List<String>> $completion) {
        if (!($completion instanceof getTenantIds.1)) ** GOTO lbl-1000
        var13_2 = $completion;
        if ((var13_2.label & -2147483648) != 0) {
            var13_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AhpEventSourceAndDestinationCountProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AhpEventSourceAndDestinationCountProvider.access$getTenantIds(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAllFast((Continuation)$continuation);
                if (v0 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                $this$map$iv = (Iterable)v0;
                $i$f$map = false;
                var4_7 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var9_12 = (Tenant)item$iv$iv;
                    var11_14 = destination$iv$iv;
                    $i$a$-map-AhpEventSourceAndDestinationCountProvider$getTenantIds$2 = false;
                    var11_14.add(it.getId());
                }
                return (List)destination$iv$iv;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object getPipelines(String var1_1, Continuation<? super List<PipelineIndexDTO>> $completion) {
        if (!($completion instanceof getPipelines.1)) ** GOTO lbl-1000
        var26_3 = $completion;
        if ((var26_3.label & -2147483648) != 0) {
            var26_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AhpEventSourceAndDestinationCountProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AhpEventSourceAndDestinationCountProvider.access$getPipelines(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var27_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.pipelineDbDao.getAllForTenant((String)tenantId, (Continuation)$continuation);
                if (v0 == var27_5) {
                    return var27_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                $this$map$iv = (Iterable)v0;
                $i$f$map = false;
                var5_8 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var10_13 = (PipelineConfig)item$iv$iv;
                    var24_32 = destination$iv$iv;
                    $i$a$-map-AhpEventSourceAndDestinationCountProvider$getPipelines$2 = false;
                    $this$map$iv = it.getSourceConfig();
                    $i$f$map = false;
                    var14_19 = $this$map$iv;
                    destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        var19_26 = (SourceConfig)item$iv$iv;
                        var20_27 = destination$iv$iv /* !! */ ;
                        $i$a$-map-AhpEventSourceAndDestinationCountProvider$getPipelines$2$sources$1 = false;
                        var20_27.add(new DataSourceShallowDTO(sourceConfig.getId(), DataSourceType.valueOf((String)sourceConfig.getType())));
                    }
                    sources = (List)destination$iv$iv /* !! */ ;
                    $this$map$iv = it.getDestinationConfig();
                    $i$f$map = false;
                    destination$iv$iv /* !! */  = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        $i$a$-map-AhpEventSourceAndDestinationCountProvider$getPipelines$2$sources$1 = (DestinationConfig)item$iv$iv;
                        var20_27 = destination$iv$iv;
                        $i$a$-map-AhpEventSourceAndDestinationCountProvider$getPipelines$2$destinations$1 = false;
                        var20_27.add(new DataDestinationShallowDTO(destinationConfig.getId(), DataDestinationType.valueOf((String)destinationConfig.getType())));
                    }
                    destinations = (List)destination$iv$iv;
                    v1 = it.getId();
                    v2 = it.getName();
                    if (v2 == null) {
                        v2 = "";
                    }
                    var24_32.add(new PipelineIndexDTO(v1, v2, sources, destinations));
                }
                return (List)destination$iv$iv;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof getMetrics.1)) ** GOTO lbl-1000
        var38_2 = $completion;
        if ((var38_2.label & -2147483648) != 0) {
            var38_2.label -= -2147483648;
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
                long J$0;
                /* synthetic */ Object result;
                final /* synthetic */ AhpEventSourceAndDestinationCountProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMetrics((Continuation<? super JsonObject>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var39_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v0 == var39_4) {
                    return var39_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AhpEventSourceAndDestinationCountProvider)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                isAHPBeta = (Boolean)v0;
                queryTimestamp = Instant.now().getEpochSecond();
                dataSourceIdsFirstParty = new ArrayList<E>();
                dataSourceIdsAhSdk = new ArrayList<E>();
                dataSourceIdsMetaPixel = new ArrayList<E>();
                dataSourceIdsWebhook = new ArrayList<E>();
                dataDestinationIdsMetaCapi = new ArrayList<E>();
                dataDestinationIdsCustomHttp = new ArrayList<E>();
                dataDestinationIdsBigQuery = new ArrayList<E>();
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceIdsFirstParty;
                $continuation.L$2 = dataSourceIdsAhSdk;
                $continuation.L$3 = dataSourceIdsMetaPixel;
                $continuation.L$4 = dataSourceIdsWebhook;
                $continuation.L$5 = dataDestinationIdsMetaCapi;
                $continuation.L$6 = dataDestinationIdsCustomHttp;
                $continuation.L$7 = dataDestinationIdsBigQuery;
                $continuation.Z$0 = isAHPBeta;
                $continuation.J$0 = queryTimestamp;
                $continuation.label = 2;
                v1 = this.getTenantIds((Continuation<? super List<String>>)$continuation);
                if (v1 == var39_4) {
                    return var39_4;
                }
                ** GOTO lbl59
            }
            case 2: {
                queryTimestamp = $continuation.J$0;
                isAHPBeta = $continuation.Z$0;
                dataDestinationIdsBigQuery = (List)$continuation.L$7;
                dataDestinationIdsCustomHttp = (List)$continuation.L$6;
                dataDestinationIdsMetaCapi = (List)$continuation.L$5;
                dataSourceIdsWebhook = (List)$continuation.L$4;
                dataSourceIdsMetaPixel = (List)$continuation.L$3;
                dataSourceIdsAhSdk = (List)$continuation.L$2;
                dataSourceIdsFirstParty = (List)$continuation.L$1;
                this = (AhpEventSourceAndDestinationCountProvider)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl59:
                // 2 sources

                tenantIds = (List)v1;
                $this$flatMap$iv = tenantIds;
                $i$f$flatMap = false;
                var16_18 = $this$flatMap$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>();
                $i$f$flatMapTo = false;
                var19_28 = $this$flatMapTo$iv$iv.iterator();
lbl66:
                // 2 sources

                while (var19_28.hasNext()) {
                    element$iv$iv = var19_28.next();
                    tenantId = (String)element$iv$iv;
                    $i$a$-flatMap-AhpEventSourceAndDestinationCountProvider$getMetrics$pipelines$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = dataSourceIdsFirstParty;
                    $continuation.L$2 = dataSourceIdsAhSdk;
                    $continuation.L$3 = dataSourceIdsMetaPixel;
                    $continuation.L$4 = dataSourceIdsWebhook;
                    $continuation.L$5 = dataDestinationIdsMetaCapi;
                    $continuation.L$6 = dataDestinationIdsCustomHttp;
                    $continuation.L$7 = dataDestinationIdsBigQuery;
                    $continuation.L$8 = destination$iv$iv /* !! */ ;
                    $continuation.L$9 = var19_28;
                    $continuation.Z$0 = isAHPBeta;
                    $continuation.J$0 = queryTimestamp;
                    $continuation.label = 3;
                    v2 = this.getPipelines(tenantId, (Continuation<? super List<PipelineIndexDTO>>)$continuation);
                    if (v2 == var39_4) {
                        return var39_4;
                    }
                    ** GOTO lbl106
                }
                break;
            }
            case 3: {
                $i$f$flatMap = false;
                $i$f$flatMapTo = false;
                $i$a$-flatMap-AhpEventSourceAndDestinationCountProvider$getMetrics$pipelines$1 = false;
                queryTimestamp = $continuation.J$0;
                isAHPBeta = $continuation.Z$0;
                var19_28 = (Iterator<T>)$continuation.L$9;
                destination$iv$iv /* !! */  = (Collection)$continuation.L$8;
                dataDestinationIdsBigQuery = (List)$continuation.L$7;
                dataDestinationIdsCustomHttp = (List)$continuation.L$6;
                dataDestinationIdsMetaCapi = (List)$continuation.L$5;
                dataSourceIdsWebhook = (List)$continuation.L$4;
                dataSourceIdsMetaPixel = (List)$continuation.L$3;
                dataSourceIdsAhSdk = (List)$continuation.L$2;
                dataSourceIdsFirstParty = (List)$continuation.L$1;
                this = (AhpEventSourceAndDestinationCountProvider)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl106:
                // 2 sources

                list$iv$iv = (List)v2;
                CollectionsKt.addAll((Collection)destination$iv$iv /* !! */ , (Iterable)list$iv$iv);
                ** GOTO lbl66
            }
        }
        pipelines = (List)destination$iv$iv /* !! */ ;
        $this$flatMap$iv = pipelines;
        var35_51 = dataSourceIdsAhSdk;
        $i$f$flatMap = false;
        $this$flatMapTo$iv$iv = $this$flatMap$iv;
        destination$iv$iv /* !! */  = new ArrayList<E>();
        $i$f$flatMapTo = false;
        for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
            pipeline = (PipelineIndexDTO)element$iv$iv;
            $i$a$-flatMap-AhpEventSourceAndDestinationCountProvider$getMetrics$2 = false;
            $this$filter$iv = pipeline.getDataSources();
            $i$f$filter = false;
            var25_66 = $this$filter$iv;
            destination$iv$iv = new ArrayList<E>();
            $i$f$filterTo = false;
            for (T element$iv$iv : $this$filterTo$iv$iv) {
                it = (DataSourceShallowDTO)element$iv$iv;
                $i$a$-filter-AhpEventSourceAndDestinationCountProvider$getMetrics$2$1 = false;
                if (!(it.getSourceType() == DataSourceType.ADVERTISER_HOSTED_SDK)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            $this$map$iv = (List)destination$iv$iv;
            $i$f$map = false;
            $this$filterTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $i$f$mapTo = false;
            for (T item$iv$iv : $this$mapTo$iv$iv) {
                it = (DataSourceShallowDTO)item$iv$iv;
                var32_107 = destination$iv$iv;
                $i$a$-map-AhpEventSourceAndDestinationCountProvider$getMetrics$2$2 = false;
                var32_107.add(it.getId());
            }
            list$iv$iv = (List)destination$iv$iv;
            CollectionsKt.addAll((Collection)destination$iv$iv /* !! */ , (Iterable)list$iv$iv);
        }
        var36_111 = (List)destination$iv$iv /* !! */ ;
        var35_51.addAll(var36_111);
        $this$flatMap$iv = pipelines;
        var35_51 = dataSourceIdsFirstParty;
        $i$f$flatMap = false;
        $this$flatMapTo$iv$iv = $this$flatMap$iv;
        destination$iv$iv /* !! */  = new ArrayList<E>();
        $i$f$flatMapTo = false;
        for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
            pipeline = (PipelineIndexDTO)element$iv$iv;
            $i$a$-flatMap-AhpEventSourceAndDestinationCountProvider$getMetrics$3 = false;
            $this$filter$iv = pipeline.getDataSources();
            $i$f$filter = false;
            $this$mapTo$iv$iv = $this$filter$iv;
            destination$iv$iv = new ArrayList<E>();
            $i$f$filterTo = false;
            for (T element$iv$iv : $this$filterTo$iv$iv) {
                it = (DataSourceShallowDTO)element$iv$iv;
                $i$a$-filter-AhpEventSourceAndDestinationCountProvider$getMetrics$3$1 = false;
                if (!(it.getSourceType() == DataSourceType.ADVERTISER_HOSTED_PIXEL)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            $this$map$iv = (List)destination$iv$iv;
            $i$f$map = false;
            $this$filterTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $i$f$mapTo = false;
            for (T item$iv$iv : $this$mapTo$iv$iv) {
                it = (DataSourceShallowDTO)item$iv$iv;
                var32_107 = destination$iv$iv;
                $i$a$-map-AhpEventSourceAndDestinationCountProvider$getMetrics$3$2 = false;
                var32_107.add(it.getId());
            }
            list$iv$iv = (List)destination$iv$iv;
            CollectionsKt.addAll((Collection)destination$iv$iv /* !! */ , (Iterable)list$iv$iv);
        }
        var36_111 = (List)destination$iv$iv /* !! */ ;
        var35_51.addAll(var36_111);
        $this$flatMap$iv = pipelines;
        var35_51 = dataSourceIdsMetaPixel;
        $i$f$flatMap = false;
        $this$flatMapTo$iv$iv = $this$flatMap$iv;
        destination$iv$iv /* !! */  = new ArrayList<E>();
        $i$f$flatMapTo = false;
        for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
            pipeline = (PipelineIndexDTO)element$iv$iv;
            $i$a$-flatMap-AhpEventSourceAndDestinationCountProvider$getMetrics$4 = false;
            $this$filter$iv = pipeline.getDataSources();
            $i$f$filter = false;
            $this$mapTo$iv$iv = $this$filter$iv;
            destination$iv$iv = new ArrayList<E>();
            $i$f$filterTo = false;
            for (T element$iv$iv : $this$filterTo$iv$iv) {
                it = (DataSourceShallowDTO)element$iv$iv;
                $i$a$-filter-AhpEventSourceAndDestinationCountProvider$getMetrics$4$1 = false;
                if (!(it.getSourceType() == DataSourceType.META_PIXEL)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            $this$map$iv = (List)destination$iv$iv;
            $i$f$map = false;
            $this$filterTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $i$f$mapTo = false;
            for (T item$iv$iv : $this$mapTo$iv$iv) {
                it = (DataSourceShallowDTO)item$iv$iv;
                var32_107 = destination$iv$iv;
                $i$a$-map-AhpEventSourceAndDestinationCountProvider$getMetrics$4$2 = false;
                var32_107.add(it.getId());
            }
            list$iv$iv = (List)destination$iv$iv;
            CollectionsKt.addAll((Collection)destination$iv$iv /* !! */ , (Iterable)list$iv$iv);
        }
        var36_111 = (List)destination$iv$iv /* !! */ ;
        var35_51.addAll(var36_111);
        $this$flatMap$iv = pipelines;
        var35_51 = dataSourceIdsWebhook;
        $i$f$flatMap = false;
        $this$flatMapTo$iv$iv = $this$flatMap$iv;
        destination$iv$iv /* !! */  = new ArrayList<E>();
        $i$f$flatMapTo = false;
        for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
            pipeline = (PipelineIndexDTO)element$iv$iv;
            $i$a$-flatMap-AhpEventSourceAndDestinationCountProvider$getMetrics$5 = false;
            $this$filter$iv = pipeline.getDataSources();
            $i$f$filter = false;
            $this$mapTo$iv$iv = $this$filter$iv;
            destination$iv$iv = new ArrayList<E>();
            $i$f$filterTo = false;
            for (T element$iv$iv : $this$filterTo$iv$iv) {
                it = (DataSourceShallowDTO)element$iv$iv;
                $i$a$-filter-AhpEventSourceAndDestinationCountProvider$getMetrics$5$1 = false;
                if (!(it.getSourceType() == DataSourceType.WEBHOOK)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            $this$map$iv = (List)destination$iv$iv;
            $i$f$map = false;
            $this$filterTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $i$f$mapTo = false;
            for (T item$iv$iv : $this$mapTo$iv$iv) {
                it = (DataSourceShallowDTO)item$iv$iv;
                var32_107 = destination$iv$iv;
                $i$a$-map-AhpEventSourceAndDestinationCountProvider$getMetrics$5$2 = false;
                var32_107.add(it.getId());
            }
            list$iv$iv = (List)destination$iv$iv;
            CollectionsKt.addAll((Collection)destination$iv$iv /* !! */ , (Iterable)list$iv$iv);
        }
        var36_111 = (List)destination$iv$iv /* !! */ ;
        var35_51.addAll(var36_111);
        $this$flatMap$iv = pipelines;
        var35_51 = dataDestinationIdsMetaCapi;
        $i$f$flatMap = false;
        $this$flatMapTo$iv$iv = $this$flatMap$iv;
        destination$iv$iv /* !! */  = new ArrayList<E>();
        $i$f$flatMapTo = false;
        for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
            pipeline = (PipelineIndexDTO)element$iv$iv;
            $i$a$-flatMap-AhpEventSourceAndDestinationCountProvider$getMetrics$6 = false;
            $this$filter$iv = pipeline.getDataDestinations();
            $i$f$filter = false;
            $this$mapTo$iv$iv = $this$filter$iv;
            destination$iv$iv = new ArrayList<E>();
            $i$f$filterTo = false;
            for (T element$iv$iv : $this$filterTo$iv$iv) {
                it = (DataDestinationShallowDTO)element$iv$iv;
                $i$a$-filter-AhpEventSourceAndDestinationCountProvider$getMetrics$6$1 = false;
                if (!(it.getDestinationType() == DataDestinationType.META_CONVERSIONS_API)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            $this$map$iv = (List)destination$iv$iv;
            $i$f$map = false;
            $this$filterTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $i$f$mapTo = false;
            for (T item$iv$iv : $this$mapTo$iv$iv) {
                it = (DataDestinationShallowDTO)item$iv$iv;
                var32_107 = destination$iv$iv;
                $i$a$-map-AhpEventSourceAndDestinationCountProvider$getMetrics$6$2 = false;
                var32_107.add(it.getId());
            }
            list$iv$iv = (List)destination$iv$iv;
            CollectionsKt.addAll((Collection)destination$iv$iv /* !! */ , (Iterable)list$iv$iv);
        }
        var36_111 = (List)destination$iv$iv /* !! */ ;
        var35_51.addAll(var36_111);
        $this$flatMap$iv = pipelines;
        var35_51 = dataDestinationIdsCustomHttp;
        $i$f$flatMap = false;
        $this$flatMapTo$iv$iv = $this$flatMap$iv;
        destination$iv$iv /* !! */  = new ArrayList<E>();
        $i$f$flatMapTo = false;
        for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
            pipeline = (PipelineIndexDTO)element$iv$iv;
            $i$a$-flatMap-AhpEventSourceAndDestinationCountProvider$getMetrics$7 = false;
            $this$filter$iv = pipeline.getDataDestinations();
            $i$f$filter = false;
            $this$mapTo$iv$iv = $this$filter$iv;
            destination$iv$iv = new ArrayList<E>();
            $i$f$filterTo = false;
            for (T element$iv$iv : $this$filterTo$iv$iv) {
                it = (DataDestinationShallowDTO)element$iv$iv;
                $i$a$-filter-AhpEventSourceAndDestinationCountProvider$getMetrics$7$1 = false;
                if (!(it.getDestinationType() == DataDestinationType.CUSTOM_HTTP_API)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            $this$map$iv = (List)destination$iv$iv;
            $i$f$map = false;
            $this$filterTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $i$f$mapTo = false;
            for (T item$iv$iv : $this$mapTo$iv$iv) {
                it = (DataDestinationShallowDTO)item$iv$iv;
                var32_107 = destination$iv$iv;
                $i$a$-map-AhpEventSourceAndDestinationCountProvider$getMetrics$7$2 = false;
                var32_107.add(it.getId());
            }
            list$iv$iv = (List)destination$iv$iv;
            CollectionsKt.addAll((Collection)destination$iv$iv /* !! */ , (Iterable)list$iv$iv);
        }
        var36_111 = (List)destination$iv$iv /* !! */ ;
        var35_51.addAll(var36_111);
        $this$flatMap$iv = pipelines;
        var35_51 = dataDestinationIdsBigQuery;
        $i$f$flatMap = false;
        $this$flatMapTo$iv$iv = $this$flatMap$iv;
        destination$iv$iv /* !! */  = new ArrayList<E>();
        $i$f$flatMapTo = false;
        for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
            pipeline = (PipelineIndexDTO)element$iv$iv;
            $i$a$-flatMap-AhpEventSourceAndDestinationCountProvider$getMetrics$8 = false;
            $this$filter$iv = pipeline.getDataDestinations();
            $i$f$filter = false;
            $this$mapTo$iv$iv = $this$filter$iv;
            destination$iv$iv = new ArrayList<E>();
            $i$f$filterTo = false;
            for (T element$iv$iv : $this$filterTo$iv$iv) {
                it = (DataDestinationShallowDTO)element$iv$iv;
                $i$a$-filter-AhpEventSourceAndDestinationCountProvider$getMetrics$8$1 = false;
                if (!(it.getDestinationType() == DataDestinationType.GOOGLE_BIGQUERY_API)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            $this$map$iv = (List)destination$iv$iv;
            $i$f$map = false;
            $this$filterTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $i$f$mapTo = false;
            for (T item$iv$iv : $this$mapTo$iv$iv) {
                it = (DataDestinationShallowDTO)item$iv$iv;
                var32_107 = destination$iv$iv;
                $i$a$-map-AhpEventSourceAndDestinationCountProvider$getMetrics$8$2 = false;
                var32_107.add(it.getId());
            }
            list$iv$iv = (List)destination$iv$iv;
            CollectionsKt.addAll((Collection)destination$iv$iv /* !! */ , (Iterable)list$iv$iv);
        }
        var36_111 = (List)destination$iv$iv /* !! */ ;
        var35_51.addAll(var36_111);
        $this$filter$iv = pipelines;
        $i$f$filter = false;
        destination$iv$iv /* !! */  = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            pipeline = (PipelineIndexDTO)element$iv$iv;
            $i$a$-filter-AhpEventSourceAndDestinationCountProvider$getMetrics$dataPipelinesWithSourceAndDestination$1 = false;
            if (!(((Collection)pipeline.getDataSources()).isEmpty() == false != false && ((Collection)pipeline.getDataDestinations()).isEmpty() == false != false)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        dataPipelinesWithSourceAndDestination = (List)destination$iv$iv;
        $this$filter$iv = pipelines;
        $i$f$filter = false;
        destination$iv$iv = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (E element$iv$iv : $this$filterTo$iv$iv) {
            block70: {
                block69: {
                    pipeline = (PipelineIndexDTO)element$iv$iv;
                    $i$a$-filter-AhpEventSourceAndDestinationCountProvider$getMetrics$metaPipelineCreated$1 = false;
                    if (!(((Collection)pipeline.getDataSources()).isEmpty() == false)) ** GOTO lbl-1000
                    $this$any$iv = pipeline.getDataSources();
                    $i$f$any = false;
                    if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                        v3 = false;
                    } else {
                        for (T element$iv : $this$any$iv) {
                            it = (DataSourceShallowDTO)element$iv /* !! */ ;
                            $i$a$-any-AhpEventSourceAndDestinationCountProvider$getMetrics$metaPipelineCreated$1$1 = false;
                            if (!(it.getSourceType() == DataSourceType.META_PIXEL)) continue;
                            v3 = true;
                            break block69;
                        }
                        v3 = false;
                    }
                }
                if (!v3 || !(((Collection)pipeline.getDataDestinations()).isEmpty() == false)) ** GOTO lbl-1000
                $this$any$iv = pipeline.getDataDestinations();
                $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    v4 = false;
                } else {
                    for (T element$iv : $this$any$iv) {
                        it = (DataDestinationShallowDTO)element$iv /* !! */ ;
                        $i$a$-any-AhpEventSourceAndDestinationCountProvider$getMetrics$metaPipelineCreated$1$2 = false;
                        if (!(it.getDestinationType() == DataDestinationType.META_CONVERSIONS_API)) continue;
                        v4 = true;
                        break block70;
                    }
                    v4 = false;
                }
            }
            if (v4) {
                v5 = true;
            } else lbl-1000:
            // 3 sources

            {
                v5 = false;
            }
            if (!v5) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        metaPipelineCreated = (List)destination$iv$iv;
        $this$filter$iv = pipelines;
        $i$f$filter = false;
        destination$iv$iv = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            block71: {
                pipeline = (PipelineIndexDTO)element$iv$iv;
                $i$a$-filter-AhpEventSourceAndDestinationCountProvider$getMetrics$ahPixelPipelineCreated$1 = false;
                if (!(((Collection)pipeline.getDataSources()).isEmpty() == false)) ** GOTO lbl-1000
                $this$any$iv = pipeline.getDataSources();
                $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    v6 = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        it = (DataSourceShallowDTO)element$iv;
                        $i$a$-any-AhpEventSourceAndDestinationCountProvider$getMetrics$ahPixelPipelineCreated$1$1 = false;
                        if (!(it.getSourceType() == DataSourceType.ADVERTISER_HOSTED_PIXEL)) continue;
                        v6 = true;
                        break block71;
                    }
                    v6 = false;
                }
            }
            if (v6) {
                v7 = true;
            } else lbl-1000:
            // 2 sources

            {
                v7 = false;
            }
            if (!v7) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        ahPixelPipelineCreated = (List)destination$iv$iv;
        $this$filter$iv = pipelines;
        $i$f$filter = false;
        destination$iv$iv = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            block72: {
                pipeline = (PipelineIndexDTO)element$iv$iv;
                $i$a$-filter-AhpEventSourceAndDestinationCountProvider$getMetrics$ahPixelPipelineCompleted$1 = false;
                if (!(((Collection)pipeline.getDataSources()).isEmpty() == false)) ** GOTO lbl-1000
                $this$any$iv = pipeline.getDataSources();
                $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    v8 = false;
                } else {
                    for (E element$iv : $this$any$iv) {
                        it = (DataSourceShallowDTO)element$iv;
                        $i$a$-any-AhpEventSourceAndDestinationCountProvider$getMetrics$ahPixelPipelineCompleted$1$1 = false;
                        if (!(it.getSourceType() == DataSourceType.ADVERTISER_HOSTED_PIXEL)) continue;
                        v8 = true;
                        break block72;
                    }
                    v8 = false;
                }
            }
            if (v8 && ((Collection)pipeline.getDataDestinations()).isEmpty() == false) {
                v9 = true;
            } else lbl-1000:
            // 2 sources

            {
                v9 = false;
            }
            if (!v9) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        ahPixelPipelineCompleted = (List)destination$iv$iv;
        $this$filter$iv = pipelines;
        $i$f$filter = false;
        destination$iv$iv = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            block73: {
                pipeline = (PipelineIndexDTO)element$iv$iv;
                $i$a$-filter-AhpEventSourceAndDestinationCountProvider$getMetrics$ahSDKPipelineCreated$1 = false;
                if (!(((Collection)pipeline.getDataSources()).isEmpty() == false)) ** GOTO lbl-1000
                $this$any$iv = pipeline.getDataSources();
                $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    v10 = false;
                } else {
                    for (T element$iv : $this$any$iv) {
                        it = (DataSourceShallowDTO)element$iv;
                        $i$a$-any-AhpEventSourceAndDestinationCountProvider$getMetrics$ahSDKPipelineCreated$1$1 = false;
                        if (!(it.getSourceType() == DataSourceType.ADVERTISER_HOSTED_SDK)) continue;
                        v10 = true;
                        break block73;
                    }
                    v10 = false;
                }
            }
            if (v10) {
                v11 = true;
            } else lbl-1000:
            // 2 sources

            {
                v11 = false;
            }
            if (!v11) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        ahSDKPipelineCreated = (List)destination$iv$iv;
        $this$filter$iv = pipelines;
        $i$f$filter = false;
        destination$iv$iv = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            block74: {
                pipeline = (PipelineIndexDTO)element$iv$iv;
                $i$a$-filter-AhpEventSourceAndDestinationCountProvider$getMetrics$ahSDKPipelineCompleted$1 = false;
                if (!(((Collection)pipeline.getDataSources()).isEmpty() == false)) ** GOTO lbl-1000
                $this$any$iv = pipeline.getDataSources();
                $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    v12 = false;
                } else {
                    for (T element$iv : $this$any$iv) {
                        it = (DataSourceShallowDTO)element$iv;
                        $i$a$-any-AhpEventSourceAndDestinationCountProvider$getMetrics$ahSDKPipelineCompleted$1$1 = false;
                        if (!(it.getSourceType() == DataSourceType.ADVERTISER_HOSTED_SDK)) continue;
                        v12 = true;
                        break block74;
                    }
                    v12 = false;
                }
            }
            if (v12 && ((Collection)pipeline.getDataDestinations()).isEmpty() == false) {
                v13 = true;
            } else lbl-1000:
            // 2 sources

            {
                v13 = false;
            }
            if (!v13) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        ahSDKPipelineCompleted = (List)destination$iv$iv;
        var21_42 = new Pair[]{TuplesKt.to((Object)"ADVERTISER_HOSTED_SDK", (Object)dataSourceIdsAhSdk), TuplesKt.to((Object)"ADVERTISER_HOSTED_PIXEL", (Object)dataSourceIdsFirstParty), TuplesKt.to((Object)"META_PIXEL", (Object)dataSourceIdsMetaPixel), TuplesKt.to((Object)"WEBHOOK", (Object)dataSourceIdsWebhook)};
        v14 = MapsKt.mapOf((Pair[])var21_42);
        var21_42 = new Pair[]{TuplesKt.to((Object)"META_CONVERSIONS_API", (Object)dataDestinationIdsMetaCapi), TuplesKt.to((Object)"CUSTOM_HTTP_API", (Object)dataDestinationIdsCustomHttp), TuplesKt.to((Object)"GOOGLE_BIGQUERY", (Object)dataDestinationIdsBigQuery)};
        $continuation.L$0 = dataSourceIdsFirstParty;
        $continuation.L$1 = dataSourceIdsAhSdk;
        $continuation.L$2 = dataSourceIdsMetaPixel;
        $continuation.L$3 = dataSourceIdsWebhook;
        $continuation.L$4 = dataDestinationIdsMetaCapi;
        $continuation.L$5 = dataDestinationIdsCustomHttp;
        $continuation.L$6 = dataDestinationIdsBigQuery;
        $continuation.L$7 = pipelines;
        $continuation.L$8 = dataPipelinesWithSourceAndDestination;
        $continuation.L$9 = metaPipelineCreated;
        $continuation.L$10 = ahPixelPipelineCreated;
        $continuation.L$11 = ahPixelPipelineCompleted;
        $continuation.L$12 = ahSDKPipelineCreated;
        $continuation.L$13 = ahSDKPipelineCompleted;
        $continuation.Z$0 = isAHPBeta;
        $continuation.label = 4;
        v15 = this.metricsAggregator.fetchTelemetrySourceAndDestinationSnapshot(v14, MapsKt.mapOf((Pair[])var21_42), 15, queryTimestamp, (Continuation)$continuation);
        if (v15 == var39_4) {
            return var39_4;
        }
        ** GOTO lbl615
        {
            case 4: {
                isAHPBeta = $continuation.Z$0;
                ahSDKPipelineCompleted = (List)$continuation.L$13;
                ahSDKPipelineCreated = (List)$continuation.L$12;
                ahPixelPipelineCompleted = (List)$continuation.L$11;
                ahPixelPipelineCreated = (List)$continuation.L$10;
                metaPipelineCreated = (List)$continuation.L$9;
                dataPipelinesWithSourceAndDestination = (List)$continuation.L$8;
                pipelines = (List)$continuation.L$7;
                dataDestinationIdsBigQuery = (List)$continuation.L$6;
                dataDestinationIdsCustomHttp = (List)$continuation.L$5;
                dataDestinationIdsMetaCapi = (List)$continuation.L$4;
                dataSourceIdsWebhook = (List)$continuation.L$3;
                dataSourceIdsMetaPixel = (List)$continuation.L$2;
                dataSourceIdsAhSdk = (List)$continuation.L$1;
                dataSourceIdsFirstParty = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v15 = $result;
lbl615:
                // 2 sources

                metrics = (TelemetryAhpSourceAndDestinationSnapshot)v15;
                var21_42 = new Pair[]{TuplesKt.to((Object)"pipelines_configured_count", (Object)Boxing.boxInt((int)((Collection)pipelines).size())), TuplesKt.to((Object)"pipelines_with_source_and_destination_count", (Object)Boxing.boxInt((int)((Collection)dataPipelinesWithSourceAndDestination).size())), TuplesKt.to((Object)"meta_pipeline_completed_count", (Object)Boxing.boxInt((int)((Collection)metaPipelineCreated).size())), TuplesKt.to((Object)"ah_pixel_pipeline_created_count", (Object)Boxing.boxInt((int)((Collection)ahPixelPipelineCreated).size())), TuplesKt.to((Object)"ah_pixel_pipeline_completed_count", (Object)Boxing.boxInt((int)((Collection)ahPixelPipelineCompleted).size())), TuplesKt.to((Object)"ahsdk_pipeline_created_count", (Object)Boxing.boxInt((int)((Collection)ahSDKPipelineCreated).size())), TuplesKt.to((Object)"ahsdk_pipeline_completed_count", (Object)Boxing.boxInt((int)((Collection)ahSDKPipelineCompleted).size())), TuplesKt.to((Object)"ds_ahsdk_configured_count", (Object)Boxing.boxInt((int)((Collection)dataSourceIdsAhSdk).size())), TuplesKt.to((Object)"ds_first_party_pixel_configured_count", (Object)Boxing.boxInt((int)((Collection)dataSourceIdsFirstParty).size())), TuplesKt.to((Object)"ds_meta_pixel_configured_count", (Object)Boxing.boxInt((int)((Collection)dataSourceIdsMetaPixel).size())), TuplesKt.to((Object)"ds_webhook_configured_count", (Object)Boxing.boxInt((int)((Collection)dataSourceIdsWebhook).size())), TuplesKt.to((Object)"dd_meta_capi_configured_count", (Object)Boxing.boxInt((int)((Collection)dataDestinationIdsMetaCapi).size())), TuplesKt.to((Object)"dd_custom_http_configured_count", (Object)Boxing.boxInt((int)((Collection)dataDestinationIdsCustomHttp).size())), TuplesKt.to((Object)"dd_custom_bigquery_configured_count", (Object)Boxing.boxInt((int)((Collection)dataDestinationIdsBigQuery).size())), TuplesKt.to((Object)"event_received_count_ahsdk", (Object)Boxing.boxLong((long)metrics.getEventReceivedCountAhSdk())), TuplesKt.to((Object)"event_received_count_first_party_pixel", (Object)Boxing.boxLong((long)metrics.getEventReceivedCountFirstPartyPixel())), TuplesKt.to((Object)"event_received_count_meta_pixel", (Object)Boxing.boxLong((long)metrics.getEventReceivedCountMetaPixel())), TuplesKt.to((Object)"event_received_count_webhook", (Object)Boxing.boxLong((long)metrics.getEventReceivedCountWebhook())), TuplesKt.to((Object)"event_sent_count_meta_capi", (Object)Boxing.boxLong((long)metrics.getEventSentCountMetaCapi())), TuplesKt.to((Object)"event_sent_count_custom_http", (Object)Boxing.boxLong((long)metrics.getEventSentCountCustomHttp())), TuplesKt.to((Object)"event_sent_count_bigquery", (Object)Boxing.boxLong((long)metrics.getEventSentCountBigQuery())), TuplesKt.to((Object)"is_ahp_beta", (Object)Boxing.boxBoolean((boolean)(isAHPBeta != false)))};
                return new JsonObject(MapsKt.mapOf((Pair[])var21_42));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getTenantIds(AhpEventSourceAndDestinationCountProvider $this, Continuation $completion) {
        return $this.getTenantIds((Continuation<? super List<String>>)$completion);
    }

    public static final /* synthetic */ Object access$getPipelines(AhpEventSourceAndDestinationCountProvider $this, String tenantId, Continuation $completion) {
        return $this.getPipelines(tenantId, (Continuation<? super List<PipelineIndexDTO>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/AhpEventSourceAndDestinationCountProvider$Companion;", "", "()V", "FETCH_LAST_MINS", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

