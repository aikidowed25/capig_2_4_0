/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.DataBag
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.ClickIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.DataBagHttpRequestInfo
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.HttpRequestInfoDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.TenantIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.FBPDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  io.vertx.codegen.annotations.DataObject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.data;

import com.facebook.business.cloudbridge.dataplane.databag.DataBag;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.ClickIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.DataBagHttpRequestInfo;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.HttpRequestInfoDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.TenantIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.FBPDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader;
import com.facebook.business.cloudbridge.service.eventbridge.data.RequestContext;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.extensions.ServerSideEventFromDataBagExtensionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import io.vertx.codegen.annotations.DataObject;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DataObject
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004B\u000f\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0010\u00106\u001a\u00020.2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u00107\u001a\u00020\u0006H\u0016R\u001a\u0010\b\u001a\u00020\u0006X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0007R\u001a\u0010\f\u001a\u00020\rX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\nR\u001a\u0010!\u001a\u00020\"X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0014\"\u0004\b)\u0010\u0016R\u001a\u0010*\u001a\u00020\u0006X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\n\"\u0004\b,\u0010\u0007R\u001a\u0010-\u001a\u00020.X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u00020\u0006X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\n\"\u0004\b5\u0010\u0007\u00a8\u00069"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "", "dataBag", "Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;", "(Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;)V", "requestID", "", "(Ljava/lang/String;)V", "destinationId", "getDestinationId", "()Ljava/lang/String;", "setDestinationId", "eventProcessingTimeInfo", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventProcessingTimeInfoData;", "getEventProcessingTimeInfo", "()Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventProcessingTimeInfoData;", "setEventProcessingTimeInfo", "(Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventProcessingTimeInfoData;)V", "isSystemEvent", "", "()Z", "setSystemEvent", "(Z)V", "metaDestinationDataSourceId", "getMetaDestinationDataSourceId", "setMetaDestinationDataSourceId", "requestContext", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/RequestContext;", "getRequestContext", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/RequestContext;", "setRequestContext", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/RequestContext;)V", "getRequestID", "serverSideEvent", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "getServerSideEvent", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "setServerSideEvent", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;)V", "skipProcessing", "getSkipProcessing", "setSkipProcessing", "sourceId", "getSourceId", "setSourceId", "sourceType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "getSourceType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "setSourceType", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;)V", "tenantId", "getTenantId", "setTenantId", "getDataSourceTypeFromDataBag", "toString", "Companion", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
@SourceDebugExtension(value={"SMAP\nProcessableEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessableEvent.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent\n+ 2 DataBag.kt\ncom/facebook/business/cloudbridge/dataplane/databag/DataBag\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,86:1\n65#2:87\n295#3,2:88\n1310#4,2:90\n*S KotlinDebug\n*F\n+ 1 ProcessableEvent.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent\n*L\n55#1:87\n56#1:88,2\n57#1:90,2\n*E\n"})
public final class ProcessableEvent {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String requestID;
    public RequestContext requestContext;
    public String sourceId;
    public String destinationId;
    public String tenantId;
    public ServerSideEvent serverSideEvent;
    public EventProcessingTimeInfoData eventProcessingTimeInfo;
    public DataSourceType sourceType;
    @Nullable
    private String metaDestinationDataSourceId;
    private boolean isSystemEvent;
    private boolean skipProcessing;

    public ProcessableEvent(@NotNull String requestID) {
        Intrinsics.checkNotNullParameter((Object)requestID, (String)"requestID");
        this.requestID = requestID;
    }

    public /* synthetic */ ProcessableEvent(String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toString(...)");
            string = string2;
        }
        this(string);
    }

    @NotNull
    public final String getRequestID() {
        return this.requestID;
    }

    @NotNull
    public final RequestContext getRequestContext() {
        RequestContext requestContext = this.requestContext;
        if (requestContext != null) {
            return requestContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)"requestContext");
        return null;
    }

    public final void setRequestContext(@NotNull RequestContext requestContext) {
        Intrinsics.checkNotNullParameter((Object)requestContext, (String)"<set-?>");
        this.requestContext = requestContext;
    }

    @NotNull
    public final String getSourceId() {
        String string = this.sourceId;
        if (string != null) {
            return string;
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)"sourceId");
        return null;
    }

    public final void setSourceId(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.sourceId = string;
    }

    @NotNull
    public final String getDestinationId() {
        String string = this.destinationId;
        if (string != null) {
            return string;
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)"destinationId");
        return null;
    }

    public final void setDestinationId(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.destinationId = string;
    }

    @NotNull
    public final String getTenantId() {
        String string = this.tenantId;
        if (string != null) {
            return string;
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)"tenantId");
        return null;
    }

    public final void setTenantId(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.tenantId = string;
    }

    @NotNull
    public final ServerSideEvent getServerSideEvent() {
        ServerSideEvent serverSideEvent = this.serverSideEvent;
        if (serverSideEvent != null) {
            return serverSideEvent;
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)"serverSideEvent");
        return null;
    }

    public final void setServerSideEvent(@NotNull ServerSideEvent serverSideEvent) {
        Intrinsics.checkNotNullParameter((Object)serverSideEvent, (String)"<set-?>");
        this.serverSideEvent = serverSideEvent;
    }

    @NotNull
    public final EventProcessingTimeInfoData getEventProcessingTimeInfo() {
        EventProcessingTimeInfoData eventProcessingTimeInfoData = this.eventProcessingTimeInfo;
        if (eventProcessingTimeInfoData != null) {
            return eventProcessingTimeInfoData;
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)"eventProcessingTimeInfo");
        return null;
    }

    public final void setEventProcessingTimeInfo(@NotNull EventProcessingTimeInfoData eventProcessingTimeInfoData) {
        Intrinsics.checkNotNullParameter((Object)eventProcessingTimeInfoData, (String)"<set-?>");
        this.eventProcessingTimeInfo = eventProcessingTimeInfoData;
    }

    @NotNull
    public final DataSourceType getSourceType() {
        DataSourceType dataSourceType = this.sourceType;
        if (dataSourceType != null) {
            return dataSourceType;
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)"sourceType");
        return null;
    }

    public final void setSourceType(@NotNull DataSourceType dataSourceType) {
        Intrinsics.checkNotNullParameter((Object)dataSourceType, (String)"<set-?>");
        this.sourceType = dataSourceType;
    }

    @Nullable
    public final String getMetaDestinationDataSourceId() {
        return this.metaDestinationDataSourceId;
    }

    public final void setMetaDestinationDataSourceId(@Nullable String string) {
        this.metaDestinationDataSourceId = string;
    }

    public final boolean isSystemEvent() {
        return this.isSystemEvent;
    }

    public final void setSystemEvent(boolean bl) {
        this.isSystemEvent = bl;
    }

    public final boolean getSkipProcessing() {
        return this.skipProcessing;
    }

    public final void setSkipProcessing(boolean bl) {
        this.skipProcessing = bl;
    }

    public ProcessableEvent(@NotNull DataBag dataBag) {
        Intrinsics.checkNotNullParameter((Object)dataBag, (String)"dataBag");
        this(null, 1, null);
        Object object = dataBag.get((DataBagReader)HttpRequestInfoDataBagItem.INSTANCE);
        Intrinsics.checkNotNull((Object)object);
        DataBagHttpRequestInfo httpContext = (DataBagHttpRequestInfo)object;
        Object object2 = dataBag.get((DataBagReader)PixelIDDataBagItem.INSTANCE);
        Intrinsics.checkNotNull((Object)object2);
        this.setSourceId((String)object2);
        this.setSourceType(this.getDataSourceTypeFromDataBag(dataBag));
        Object object3 = dataBag.get((DataBagReader)PixelIDDataBagItem.INSTANCE);
        Intrinsics.checkNotNull((Object)object3);
        this.setDestinationId((String)object3);
        Object object4 = dataBag.get((DataBagReader)TenantIDDataBagItem.INSTANCE);
        Intrinsics.checkNotNull((Object)object4);
        this.setTenantId((String)object4);
        this.setRequestContext(new RequestContext.HttpRequestContext(httpContext.getIpAddress(), httpContext.getUserAgent(), (String)dataBag.get((DataBagReader)ClickIDDataBagItem.INSTANCE), (String)dataBag.get((DataBagReader)FBPDataBagItem.INSTANCE)));
        Object object5 = dataBag.get((DataBagReader)EventProcessingTimeInfoDataBagItem.INSTANCE);
        Intrinsics.checkNotNull((Object)object5);
        this.setEventProcessingTimeInfo((EventProcessingTimeInfoData)object5);
        this.setServerSideEvent(ServerSideEventFromDataBagExtensionKt.from(ServerSideEvent.Companion, dataBag));
    }

    @NotNull
    public String toString() {
        return "*Masked ProcessableEvent*";
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    private final DataSourceType getDataSourceTypeFromDataBag(DataBag dataBag) {
        block7: {
            block6: {
                v0 = dataBag.get((DataBagReader)PixelIDDataBagItem.INSTANCE);
                Intrinsics.checkNotNull((Object)v0);
                sourceId = (String)v0;
                var4_3 = dataBag;
                key$iv = "pipeline_config";
                $i$f$getContext = false;
                v1 = this_$iv.getContext().get(key$iv);
                if (!(v1 instanceof PipelineConfig)) {
                    v1 = null;
                }
                if ((v2 /* !! */  = (pipelineConfig = (PipelineConfig)v1)) == null || (v2 /* !! */  = v2 /* !! */ .getSourceConfig()) == null) ** GOTO lbl-1000
                $this$firstOrNull$iv = (Iterable)v2 /* !! */ ;
                $i$f$firstOrNull = false;
                for (T element$iv : $this$firstOrNull$iv) {
                    it /* !! */  = (SourceConfig)element$iv /* !! */ ;
                    $i$a$-firstOrNull-ProcessableEvent$getDataSourceTypeFromDataBag$dataSourceType$1 = false;
                    if (!Intrinsics.areEqual((Object)it /* !! */ .getId(), (Object)sourceId)) continue;
                    v3 = element$iv /* !! */ ;
                    break block6;
                }
                v3 = null;
            }
            if ((v2 /* !! */  = (SourceConfig)v3) != null) {
                v4 = v2 /* !! */ .getType();
            } else lbl-1000:
            // 2 sources

            {
                v4 = null;
            }
            dataSourceType = v4;
            $this$firstOrNull$iv = DataSourceType.values();
            $i$f$firstOrNull = false;
            for (T element$iv : $this$firstOrNull$iv) {
                it /* !! */  = element$iv /* !! */ ;
                $i$a$-firstOrNull-ProcessableEvent$getDataSourceTypeFromDataBag$1 = false;
                if (!Intrinsics.areEqual((Object)it /* !! */ .name(), (Object)dataSourceType)) continue;
                v5 = (DataSourceType)element$iv /* !! */ ;
                break block7;
            }
            v5 = null;
        }
        if (v5 == null) {
            return DataSourceType.UNKNOWN;
        }
        return v5;
    }

    public ProcessableEvent() {
        this(null, 1, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002JF\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "context", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/RequestContext;", "pixelId", "", "dataSourceType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "tenantId", "isSystemEvent", "", "event", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "requestID", "eventProcessingTimeInfoData", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventProcessingTimeInfoData;", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final ProcessableEvent from(@NotNull RequestContext context, @NotNull String pixelId, @NotNull DataSourceType dataSourceType, @NotNull String tenantId, boolean isSystemEvent, @NotNull ServerSideEvent event, @NotNull String requestID, @NotNull EventProcessingTimeInfoData eventProcessingTimeInfoData) {
            ProcessableEvent processableEvent;
            Intrinsics.checkNotNullParameter((Object)context, (String)"context");
            Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
            Intrinsics.checkNotNullParameter((Object)dataSourceType, (String)"dataSourceType");
            Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
            Intrinsics.checkNotNullParameter((Object)event, (String)"event");
            Intrinsics.checkNotNullParameter((Object)requestID, (String)"requestID");
            Intrinsics.checkNotNullParameter((Object)eventProcessingTimeInfoData, (String)"eventProcessingTimeInfoData");
            ProcessableEvent $this$from_u24lambda_u240 = processableEvent = new ProcessableEvent(requestID);
            boolean bl = false;
            $this$from_u24lambda_u240.setRequestContext(context);
            $this$from_u24lambda_u240.setSourceId(pixelId);
            $this$from_u24lambda_u240.setSourceType(dataSourceType);
            $this$from_u24lambda_u240.setDestinationId(pixelId);
            $this$from_u24lambda_u240.setTenantId(tenantId);
            $this$from_u24lambda_u240.setServerSideEvent(event);
            $this$from_u24lambda_u240.setSystemEvent(isSystemEvent);
            $this$from_u24lambda_u240.setEventProcessingTimeInfo(eventProcessingTimeInfoData);
            return processableEvent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

