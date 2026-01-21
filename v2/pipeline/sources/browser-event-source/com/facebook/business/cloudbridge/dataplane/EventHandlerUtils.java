/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.DataBag
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.DataBagHttpRequestInfo
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventExperimentDetail
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.HttpRequestInfoDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.TestEventCodeDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$Companion
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.extensions.ServerSideEventFromDataBagExtensionKt
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.dataplane.EventHandlerUtils;
import com.facebook.business.cloudbridge.dataplane.databag.DataBag;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.DataBagHttpRequestInfo;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventExperimentDetail;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.HttpRequestInfoDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.TestEventCodeDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.extensions.ServerSideEventFromDataBagExtensionKt;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ_\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00122'\b\u0002\u0010\u0013\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0015\u00a2\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/EventHandlerUtils;", "", "userDataFieldProcessor", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "buildPipelineDataRequest", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "bag", "Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;", "requestId", "", "pixelId", "tenantId", "tags", "", "genExperimentDetail", "Lkotlin/Function1;", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventExperimentDetail;", "Lkotlin/ParameterName;", "name", "detail", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nEventHandlerUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventHandlerUtils.kt\ncom/facebook/business/cloudbridge/dataplane/EventHandlerUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
public final class EventHandlerUtils {
    @NotNull
    private final UserDataFieldProcessor userDataFieldProcessor;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final ClusterMetadata clusterMetadata;

    @Inject
    public EventHandlerUtils(@NotNull UserDataFieldProcessor userDataFieldProcessor, @NotNull CloudbridgeMetrics metrics, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)userDataFieldProcessor, (String)"userDataFieldProcessor");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.userDataFieldProcessor = userDataFieldProcessor;
        this.metrics = metrics;
        this.clusterMetadata = clusterMetadata;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final PipelineDataRequestVO buildPipelineDataRequest(@NotNull DataBag bag, @NotNull String requestId, @NotNull String pixelId, @NotNull String tenantId, @NotNull List<String> tags, @NotNull Function1<? super EventExperimentDetail, EventExperimentDetail> genExperimentDetail) {
        void $this$buildPipelineDataRequest_u24lambda_u241;
        EventMetaInfoData eventMetaInfoData;
        ServerSideEvent.UserData userData;
        EventMetaInfoData it;
        ServerSideEvent serverSideEvent;
        ServerSideEvent event;
        Intrinsics.checkNotNullParameter((Object)bag, (String)"bag");
        Intrinsics.checkNotNullParameter((Object)requestId, (String)"requestId");
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter(tags, (String)"tags");
        Intrinsics.checkNotNullParameter(genExperimentDetail, (String)"genExperimentDetail");
        ServerSideEvent serverSideEvent2 = event = ServerSideEventFromDataBagExtensionKt.from((ServerSideEvent.Companion)ServerSideEvent.Companion, (DataBag)bag);
        ServerSideEvent.UserData userData2 = event.getUserData();
        if (userData2 != null) {
            ServerSideEvent.UserData userData3 = userData2;
            serverSideEvent = serverSideEvent2;
            boolean bl = false;
            userData = this.userDataFieldProcessor.normalizeAndValidation((ServerSideEvent.UserData)it);
            serverSideEvent2 = serverSideEvent;
        } else {
            userData = null;
        }
        serverSideEvent2.setUserData(userData);
        EventMetaInfoData eventMetaInfoData2 = event.getEventMetaInfoData();
        if (eventMetaInfoData2 == null) {
            eventMetaInfoData2 = new EventMetaInfoData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
        }
        EventMetaInfoData originMetaInfo = eventMetaInfoData2;
        it = eventMetaInfoData = EventMetaInfoData.copy$default((EventMetaInfoData)originMetaInfo, null, null, null, null, null, null, (String)pixelId, null, (EventExperimentDetail)((EventExperimentDetail)genExperimentDetail.invoke((Object)originMetaInfo.getExperimentDetail())), null, null, null, null, null, null, null, null, (int)130751, null);
        serverSideEvent = event;
        boolean bl = false;
        $this$buildPipelineDataRequest_u24lambda_u241.getTags().addAll((Collection)tags);
        serverSideEvent.setEventMetaInfoData(eventMetaInfoData);
        DataBagHttpRequestInfo requestInfo = (DataBagHttpRequestInfo)bag.get((DataBagReader)HttpRequestInfoDataBagItem.INSTANCE);
        String testEventCode = (String)bag.get((DataBagReader)TestEventCodeDataBagItem.INSTANCE);
        DataBagHttpRequestInfo dataBagHttpRequestInfo = requestInfo;
        String string = dataBagHttpRequestInfo != null ? dataBagHttpRequestInfo.getIpAddress() : null;
        DataBagHttpRequestInfo dataBagHttpRequestInfo2 = requestInfo;
        String string2 = dataBagHttpRequestInfo2 != null ? dataBagHttpRequestInfo2.getUserAgent() : null;
        List list = CollectionsKt.listOf((Object)event);
        long l = this.metrics.start().getValue();
        String string3 = this.clusterMetadata.getInstanceId();
        return new PipelineDataRequestVO(requestId, pixelId, tenantId, string, string2, list, "browser_source", l, string3, null, testEventCode, null, 2560, null);
    }

    public static /* synthetic */ PipelineDataRequestVO buildPipelineDataRequest$default(EventHandlerUtils eventHandlerUtils, DataBag dataBag, String string, String string2, String string3, List list, Function1 function1, int n, Object object) {
        if ((n & 0x10) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 0x20) != 0) {
            function1 = buildPipelineDataRequest.1.INSTANCE;
        }
        return eventHandlerUtils.buildPipelineDataRequest(dataBag, string, string2, string3, list, (Function1<? super EventExperimentDetail, EventExperimentDetail>)function1);
    }
}

