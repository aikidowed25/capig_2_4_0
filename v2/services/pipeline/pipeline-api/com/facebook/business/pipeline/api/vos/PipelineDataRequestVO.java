/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.pipeline.api.vos;

import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.pipeline.api.vos.ProcessorConfigVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0002\u0010\u0014J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\rH\u00c6\u0003J\t\u00101\u001a\u00020\u0003H\u00c6\u0003J\u0091\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00c6\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00106\u001a\u000207H\u00d6\u0001J\t\u00108\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016\u00a8\u00069"}, d2={"Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "", "requestId", "", "sourceId", "tenantId", "clientIpAddress", "clientUserAgent", "eventList", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "eventProcessingTimeSource", "eventProcessingTimeValue", "", "instanceId", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "testEventCode", "processorConfigVO", "Lcom/facebook/business/pipeline/api/vos/ProcessorConfigVO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLjava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;Ljava/lang/String;Lcom/facebook/business/pipeline/api/vos/ProcessorConfigVO;)V", "getClientIpAddress", "()Ljava/lang/String;", "getClientUserAgent", "getConfig", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "getEventList", "()Ljava/util/List;", "getEventProcessingTimeSource", "getEventProcessingTimeValue", "()J", "getInstanceId", "getProcessorConfigVO", "()Lcom/facebook/business/pipeline/api/vos/ProcessorConfigVO;", "getRequestId", "getSourceId", "getTenantId", "getTestEventCode", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.pipeline.pipeline-api.jar-java17"})
public final class PipelineDataRequestVO {
    @NotNull
    private final String requestId;
    @NotNull
    private final String sourceId;
    @NotNull
    private final String tenantId;
    @Nullable
    private final String clientIpAddress;
    @Nullable
    private final String clientUserAgent;
    @NotNull
    private final List<ServerSideEvent> eventList;
    @NotNull
    private final String eventProcessingTimeSource;
    private final long eventProcessingTimeValue;
    @NotNull
    private final String instanceId;
    @Nullable
    private final PipelineConfig config;
    @Nullable
    private final String testEventCode;
    @Nullable
    private final ProcessorConfigVO processorConfigVO;

    public PipelineDataRequestVO(@NotNull String requestId, @NotNull String sourceId, @NotNull String tenantId, @Nullable String clientIpAddress, @Nullable String clientUserAgent, @NotNull List<ServerSideEvent> eventList, @NotNull String eventProcessingTimeSource, long eventProcessingTimeValue, @NotNull String instanceId, @Nullable PipelineConfig config, @Nullable String testEventCode, @Nullable ProcessorConfigVO processorConfigVO) {
        Intrinsics.checkNotNullParameter((Object)requestId, (String)"requestId");
        Intrinsics.checkNotNullParameter((Object)sourceId, (String)"sourceId");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter(eventList, (String)"eventList");
        Intrinsics.checkNotNullParameter((Object)eventProcessingTimeSource, (String)"eventProcessingTimeSource");
        Intrinsics.checkNotNullParameter((Object)instanceId, (String)"instanceId");
        this.requestId = requestId;
        this.sourceId = sourceId;
        this.tenantId = tenantId;
        this.clientIpAddress = clientIpAddress;
        this.clientUserAgent = clientUserAgent;
        this.eventList = eventList;
        this.eventProcessingTimeSource = eventProcessingTimeSource;
        this.eventProcessingTimeValue = eventProcessingTimeValue;
        this.instanceId = instanceId;
        this.config = config;
        this.testEventCode = testEventCode;
        this.processorConfigVO = processorConfigVO;
    }

    public /* synthetic */ PipelineDataRequestVO(String string, String string2, String string3, String string4, String string5, List list, String string6, long l, String string7, PipelineConfig pipelineConfig, String string8, ProcessorConfigVO processorConfigVO, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x200) != 0) {
            pipelineConfig = null;
        }
        if ((n & 0x400) != 0) {
            string8 = null;
        }
        if ((n & 0x800) != 0) {
            processorConfigVO = null;
        }
        this(string, string2, string3, string4, string5, list, string6, l, string7, pipelineConfig, string8, processorConfigVO);
    }

    @NotNull
    public final String getRequestId() {
        return this.requestId;
    }

    @NotNull
    public final String getSourceId() {
        return this.sourceId;
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
    }

    @Nullable
    public final String getClientIpAddress() {
        return this.clientIpAddress;
    }

    @Nullable
    public final String getClientUserAgent() {
        return this.clientUserAgent;
    }

    @NotNull
    public final List<ServerSideEvent> getEventList() {
        return this.eventList;
    }

    @NotNull
    public final String getEventProcessingTimeSource() {
        return this.eventProcessingTimeSource;
    }

    public final long getEventProcessingTimeValue() {
        return this.eventProcessingTimeValue;
    }

    @NotNull
    public final String getInstanceId() {
        return this.instanceId;
    }

    @Nullable
    public final PipelineConfig getConfig() {
        return this.config;
    }

    @Nullable
    public final String getTestEventCode() {
        return this.testEventCode;
    }

    @Nullable
    public final ProcessorConfigVO getProcessorConfigVO() {
        return this.processorConfigVO;
    }

    @NotNull
    public final String component1() {
        return this.requestId;
    }

    @NotNull
    public final String component2() {
        return this.sourceId;
    }

    @NotNull
    public final String component3() {
        return this.tenantId;
    }

    @Nullable
    public final String component4() {
        return this.clientIpAddress;
    }

    @Nullable
    public final String component5() {
        return this.clientUserAgent;
    }

    @NotNull
    public final List<ServerSideEvent> component6() {
        return this.eventList;
    }

    @NotNull
    public final String component7() {
        return this.eventProcessingTimeSource;
    }

    public final long component8() {
        return this.eventProcessingTimeValue;
    }

    @NotNull
    public final String component9() {
        return this.instanceId;
    }

    @Nullable
    public final PipelineConfig component10() {
        return this.config;
    }

    @Nullable
    public final String component11() {
        return this.testEventCode;
    }

    @Nullable
    public final ProcessorConfigVO component12() {
        return this.processorConfigVO;
    }

    @NotNull
    public final PipelineDataRequestVO copy(@NotNull String requestId, @NotNull String sourceId, @NotNull String tenantId, @Nullable String clientIpAddress, @Nullable String clientUserAgent, @NotNull List<ServerSideEvent> eventList, @NotNull String eventProcessingTimeSource, long eventProcessingTimeValue, @NotNull String instanceId, @Nullable PipelineConfig config, @Nullable String testEventCode, @Nullable ProcessorConfigVO processorConfigVO) {
        Intrinsics.checkNotNullParameter((Object)requestId, (String)"requestId");
        Intrinsics.checkNotNullParameter((Object)sourceId, (String)"sourceId");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter(eventList, (String)"eventList");
        Intrinsics.checkNotNullParameter((Object)eventProcessingTimeSource, (String)"eventProcessingTimeSource");
        Intrinsics.checkNotNullParameter((Object)instanceId, (String)"instanceId");
        return new PipelineDataRequestVO(requestId, sourceId, tenantId, clientIpAddress, clientUserAgent, eventList, eventProcessingTimeSource, eventProcessingTimeValue, instanceId, config, testEventCode, processorConfigVO);
    }

    public static /* synthetic */ PipelineDataRequestVO copy$default(PipelineDataRequestVO pipelineDataRequestVO, String string, String string2, String string3, String string4, String string5, List list, String string6, long l, String string7, PipelineConfig pipelineConfig, String string8, ProcessorConfigVO processorConfigVO, int n, Object object) {
        if ((n & 1) != 0) {
            string = pipelineDataRequestVO.requestId;
        }
        if ((n & 2) != 0) {
            string2 = pipelineDataRequestVO.sourceId;
        }
        if ((n & 4) != 0) {
            string3 = pipelineDataRequestVO.tenantId;
        }
        if ((n & 8) != 0) {
            string4 = pipelineDataRequestVO.clientIpAddress;
        }
        if ((n & 0x10) != 0) {
            string5 = pipelineDataRequestVO.clientUserAgent;
        }
        if ((n & 0x20) != 0) {
            list = pipelineDataRequestVO.eventList;
        }
        if ((n & 0x40) != 0) {
            string6 = pipelineDataRequestVO.eventProcessingTimeSource;
        }
        if ((n & 0x80) != 0) {
            l = pipelineDataRequestVO.eventProcessingTimeValue;
        }
        if ((n & 0x100) != 0) {
            string7 = pipelineDataRequestVO.instanceId;
        }
        if ((n & 0x200) != 0) {
            pipelineConfig = pipelineDataRequestVO.config;
        }
        if ((n & 0x400) != 0) {
            string8 = pipelineDataRequestVO.testEventCode;
        }
        if ((n & 0x800) != 0) {
            processorConfigVO = pipelineDataRequestVO.processorConfigVO;
        }
        return pipelineDataRequestVO.copy(string, string2, string3, string4, string5, list, string6, l, string7, pipelineConfig, string8, processorConfigVO);
    }

    @NotNull
    public String toString() {
        return "PipelineDataRequestVO(requestId=" + this.requestId + ", sourceId=" + this.sourceId + ", tenantId=" + this.tenantId + ", clientIpAddress=" + this.clientIpAddress + ", clientUserAgent=" + this.clientUserAgent + ", eventList=" + this.eventList + ", eventProcessingTimeSource=" + this.eventProcessingTimeSource + ", eventProcessingTimeValue=" + this.eventProcessingTimeValue + ", instanceId=" + this.instanceId + ", config=" + this.config + ", testEventCode=" + this.testEventCode + ", processorConfigVO=" + this.processorConfigVO + ")";
    }

    public int hashCode() {
        int result = this.requestId.hashCode();
        result = result * 31 + this.sourceId.hashCode();
        result = result * 31 + this.tenantId.hashCode();
        result = result * 31 + (this.clientIpAddress == null ? 0 : this.clientIpAddress.hashCode());
        result = result * 31 + (this.clientUserAgent == null ? 0 : this.clientUserAgent.hashCode());
        result = result * 31 + ((Object)this.eventList).hashCode();
        result = result * 31 + this.eventProcessingTimeSource.hashCode();
        result = result * 31 + Long.hashCode(this.eventProcessingTimeValue);
        result = result * 31 + this.instanceId.hashCode();
        result = result * 31 + (this.config == null ? 0 : this.config.hashCode());
        result = result * 31 + (this.testEventCode == null ? 0 : this.testEventCode.hashCode());
        result = result * 31 + (this.processorConfigVO == null ? 0 : this.processorConfigVO.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineDataRequestVO)) {
            return false;
        }
        PipelineDataRequestVO pipelineDataRequestVO = (PipelineDataRequestVO)other;
        if (!Intrinsics.areEqual((Object)this.requestId, (Object)pipelineDataRequestVO.requestId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sourceId, (Object)pipelineDataRequestVO.sourceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)pipelineDataRequestVO.tenantId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clientIpAddress, (Object)pipelineDataRequestVO.clientIpAddress)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clientUserAgent, (Object)pipelineDataRequestVO.clientUserAgent)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.eventList, pipelineDataRequestVO.eventList)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventProcessingTimeSource, (Object)pipelineDataRequestVO.eventProcessingTimeSource)) {
            return false;
        }
        if (this.eventProcessingTimeValue != pipelineDataRequestVO.eventProcessingTimeValue) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.instanceId, (Object)pipelineDataRequestVO.instanceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.config, (Object)pipelineDataRequestVO.config)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.testEventCode, (Object)pipelineDataRequestVO.testEventCode)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.processorConfigVO, (Object)pipelineDataRequestVO.processorConfigVO);
    }
}

