/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.RequestContext
 *  com.facebook.business.cloudbridge.service.eventbridge.data.RequestContext$HttpRequestContext
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.RequestContext;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fJ \u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\fH\u0002\u00a8\u0006\u0011"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/SinkDataMapper;", "", "()V", "getDataSourceTypeFromId", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "data", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "toListProcessableEvent", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "from", "destinationId", "", "toProcessableEvent", "event", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "destId", "signals.cloudbridge.v2.pipeline.sinks.pipeline-sinks-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nSinkDataMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SinkDataMapper.kt\ncom/meta/business/cloudbridge/service/pipeline/SinkDataMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,57:1\n1557#2:58\n1628#2,3:59\n295#2,2:62\n1310#3,2:64\n*S KotlinDebug\n*F\n+ 1 SinkDataMapper.kt\ncom/meta/business/cloudbridge/service/pipeline/SinkDataMapper\n*L\n18#1:58\n18#1:59,3\n52#1:62,2\n53#1:64,2\n*E\n"})
public final class SinkDataMapper {
    @Inject
    public SinkDataMapper() {
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final List<ProcessableEvent> toListProcessableEvent(@NotNull PipelineDataRequestVO from, @NotNull String destinationId) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)from, (String)"from");
        Intrinsics.checkNotNullParameter((Object)destinationId, (String)"destinationId");
        Iterable $this$map$iv = from.getEventList();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            ServerSideEvent serverSideEvent = (ServerSideEvent)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.toProcessableEvent((ServerSideEvent)it, from, destinationId));
        }
        return (List)destination$iv$iv;
    }

    private final ProcessableEvent toProcessableEvent(ServerSideEvent event, PipelineDataRequestVO data, String destId) {
        ProcessableEvent processableEvent;
        ServerSideEvent.UserData userData = event.getUserData();
        ServerSideEvent.UserData userData2 = event.getUserData();
        RequestContext.HttpRequestContext httpContext = new RequestContext.HttpRequestContext(data.getClientIpAddress(), data.getClientUserAgent(), userData != null ? userData.getClickId() : null, userData2 != null ? userData2.getBrowserId() : null);
        ProcessableEvent $this$toProcessableEvent_u24lambda_u241 = processableEvent = new ProcessableEvent(null, 1, null);
        boolean bl = false;
        $this$toProcessableEvent_u24lambda_u241.setRequestContext((RequestContext)httpContext);
        $this$toProcessableEvent_u24lambda_u241.setSourceId(data.getSourceId());
        $this$toProcessableEvent_u24lambda_u241.setSourceType(this.getDataSourceTypeFromId(data));
        $this$toProcessableEvent_u24lambda_u241.setDestinationId(destId);
        $this$toProcessableEvent_u24lambda_u241.setTenantId(data.getTenantId());
        $this$toProcessableEvent_u24lambda_u241.setEventProcessingTimeInfo(new EventProcessingTimeInfoData(new CloudbridgeMetricsTime(data.getEventProcessingTimeValue()), data.getEventProcessingTimeSource()));
        $this$toProcessableEvent_u24lambda_u241.setServerSideEvent(event);
        return processableEvent;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final DataSourceType getDataSourceTypeFromId(PipelineDataRequestVO data) {
        block7: {
            block6: {
                if (Intrinsics.areEqual((Object)data.getTenantId(), (Object)"DefaultSystemTenant")) {
                    return DataSourceType.META_PIXEL;
                }
                v0 /* !! */  = data.getConfig();
                if (v0 /* !! */  == null || (v0 /* !! */  = v0 /* !! */ .getSourceConfig()) == null) ** GOTO lbl-1000
                $this$firstOrNull$iv = (Iterable)v0 /* !! */ ;
                $i$f$firstOrNull = false;
                for (T element$iv : $this$firstOrNull$iv) {
                    it = (SourceConfig)element$iv;
                    $i$a$-firstOrNull-SinkDataMapper$getDataSourceTypeFromId$dataSourceType$1 = false;
                    if (!Intrinsics.areEqual((Object)it.getId(), (Object)data.getSourceId())) continue;
                    v1 = element$iv;
                    break block6;
                }
                v1 = null;
            }
            if ((v0 /* !! */  = (SourceConfig)v1) != null) {
                v2 = v0 /* !! */ .getType();
            } else lbl-1000:
            // 2 sources

            {
                v2 = null;
            }
            dataSourceType = v2;
            $this$firstOrNull$iv = DataSourceType.values();
            $i$f$firstOrNull = false;
            var6_4 = $this$firstOrNull$iv.length;
            for (var5_3 = 0; var5_3 < var6_4; ++var5_3) {
                it = element$iv = $this$firstOrNull$iv[var5_3];
                $i$a$-firstOrNull-SinkDataMapper$getDataSourceTypeFromId$1 = false;
                if (!Intrinsics.areEqual((Object)it.name(), (Object)dataSourceType)) continue;
                v3 = element$iv;
                break block7;
            }
            v3 = v4 = null;
        }
        if (v3 == null) {
            v4 = DataSourceType.UNKNOWN;
        }
        return v4;
    }
}

