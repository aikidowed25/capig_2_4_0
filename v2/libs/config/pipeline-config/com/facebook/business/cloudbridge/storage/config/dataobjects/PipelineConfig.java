/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineUsage;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PluginProcessorInfo;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u000e\b\u0003\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b\u0012\u000e\b\u0003\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\b\u0012\b\b\u0003\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u00c6\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\r0\bH\u00c6\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000f0\bH\u00c6\u0003J\t\u00102\u001a\u00020\u0011H\u00c6\u0003J\u007f\u00103\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u000e\b\u0003\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u000e\b\u0003\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\b\b\u0003\u0010\u0010\u001a\u00020\u0011H\u00c6\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107H\u00d6\u0003J\b\u00108\u001a\u00020\u0003H\u0016J\t\u00109\u001a\u00020:H\u00d6\u0001J\t\u0010;\u001a\u00020\u0003H\u00d6\u0001R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0018\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u0016R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010\u001b\u00a8\u0006<"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "id", "", "status", "name", "type", "processorConfig", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ProcessorConfig;", "pluginProcessorConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PluginProcessorInfo;", "sourceConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/SourceConfig;", "destinationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DestinationConfig;", "pipelineUsage", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineUsage;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineUsage;)V", "getDestinationConfig", "()Ljava/util/List;", "setDestinationConfig", "(Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getPipelineUsage", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineUsage;", "setPipelineUsage", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineUsage;)V", "getPluginProcessorConfig", "setPluginProcessorConfig", "getProcessorConfig", "setProcessorConfig", "getSourceConfig", "setSourceConfig", "getStatus", "setStatus", "getType", "setType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.pipeline-config.jar-java17"})
public final class PipelineConfig
extends BaseConfigObject {
    @NotNull
    private final String id;
    @NotNull
    private String status;
    @Nullable
    private String name;
    @Nullable
    private String type;
    @NotNull
    private List<ProcessorConfig> processorConfig;
    @NotNull
    private List<PluginProcessorInfo> pluginProcessorConfig;
    @NotNull
    private List<SourceConfig> sourceConfig;
    @NotNull
    private List<DestinationConfig> destinationConfig;
    @NotNull
    private PipelineUsage pipelineUsage;

    public PipelineConfig(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="STATUS") @NotNull String status, @JsonProperty(value="NAME") @Nullable String name, @JsonProperty(value="TYPE") @Nullable String type, @JsonProperty(value="PROCESSOR_CONFIG") @NotNull List<ProcessorConfig> processorConfig, @JsonProperty(value="PLUGIN_PROCESSORCONFIG") @NotNull List<PluginProcessorInfo> pluginProcessorConfig, @JsonProperty(value="SOURCE_CONFIG") @NotNull List<SourceConfig> sourceConfig, @JsonProperty(value="DESTINATION_CONFIG") @NotNull List<DestinationConfig> destinationConfig, @JsonProperty(value="PIPELINE_USAGE") @NotNull PipelineUsage pipelineUsage) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter(processorConfig, (String)"processorConfig");
        Intrinsics.checkNotNullParameter(pluginProcessorConfig, (String)"pluginProcessorConfig");
        Intrinsics.checkNotNullParameter(sourceConfig, (String)"sourceConfig");
        Intrinsics.checkNotNullParameter(destinationConfig, (String)"destinationConfig");
        Intrinsics.checkNotNullParameter((Object)pipelineUsage, (String)"pipelineUsage");
        this.id = id;
        this.status = status;
        this.name = name;
        this.type = type;
        this.processorConfig = processorConfig;
        this.pluginProcessorConfig = pluginProcessorConfig;
        this.sourceConfig = sourceConfig;
        this.destinationConfig = destinationConfig;
        this.pipelineUsage = pipelineUsage;
    }

    public /* synthetic */ PipelineConfig(String string, String string2, String string3, String string4, List list, List list2, List list3, List list4, PipelineUsage pipelineUsage, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string2 = PipelineStatus.ACTIVE.toString();
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 8) != 0) {
            string4 = null;
        }
        if ((n & 0x10) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 0x20) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((n & 0x40) != 0) {
            list3 = CollectionsKt.emptyList();
        }
        if ((n & 0x80) != 0) {
            list4 = CollectionsKt.emptyList();
        }
        if ((n & 0x100) != 0) {
            pipelineUsage = new PipelineUsage(0, 0, 0, 0, 0L, 31, null);
        }
        this(string, string2, string3, string4, list, list2, list3, list4, pipelineUsage);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.status = string;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final void setName(@Nullable String string) {
        this.name = string;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public final void setType(@Nullable String string) {
        this.type = string;
    }

    @NotNull
    public final List<ProcessorConfig> getProcessorConfig() {
        return this.processorConfig;
    }

    public final void setProcessorConfig(@NotNull List<ProcessorConfig> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.processorConfig = list;
    }

    @NotNull
    public final List<PluginProcessorInfo> getPluginProcessorConfig() {
        return this.pluginProcessorConfig;
    }

    public final void setPluginProcessorConfig(@NotNull List<PluginProcessorInfo> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.pluginProcessorConfig = list;
    }

    @NotNull
    public final List<SourceConfig> getSourceConfig() {
        return this.sourceConfig;
    }

    public final void setSourceConfig(@NotNull List<SourceConfig> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.sourceConfig = list;
    }

    @NotNull
    public final List<DestinationConfig> getDestinationConfig() {
        return this.destinationConfig;
    }

    public final void setDestinationConfig(@NotNull List<DestinationConfig> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.destinationConfig = list;
    }

    @NotNull
    public final PipelineUsage getPipelineUsage() {
        return this.pipelineUsage;
    }

    public final void setPipelineUsage(@NotNull PipelineUsage pipelineUsage) {
        Intrinsics.checkNotNullParameter((Object)pipelineUsage, (String)"<set-?>");
        this.pipelineUsage = pipelineUsage;
    }

    @NotNull
    public String getKey() {
        return "PIPELINE";
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.status;
    }

    @Nullable
    public final String component3() {
        return this.name;
    }

    @Nullable
    public final String component4() {
        return this.type;
    }

    @NotNull
    public final List<ProcessorConfig> component5() {
        return this.processorConfig;
    }

    @NotNull
    public final List<PluginProcessorInfo> component6() {
        return this.pluginProcessorConfig;
    }

    @NotNull
    public final List<SourceConfig> component7() {
        return this.sourceConfig;
    }

    @NotNull
    public final List<DestinationConfig> component8() {
        return this.destinationConfig;
    }

    @NotNull
    public final PipelineUsage component9() {
        return this.pipelineUsage;
    }

    @NotNull
    public final PipelineConfig copy(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="STATUS") @NotNull String status, @JsonProperty(value="NAME") @Nullable String name, @JsonProperty(value="TYPE") @Nullable String type, @JsonProperty(value="PROCESSOR_CONFIG") @NotNull List<ProcessorConfig> processorConfig, @JsonProperty(value="PLUGIN_PROCESSORCONFIG") @NotNull List<PluginProcessorInfo> pluginProcessorConfig, @JsonProperty(value="SOURCE_CONFIG") @NotNull List<SourceConfig> sourceConfig, @JsonProperty(value="DESTINATION_CONFIG") @NotNull List<DestinationConfig> destinationConfig, @JsonProperty(value="PIPELINE_USAGE") @NotNull PipelineUsage pipelineUsage) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter(processorConfig, (String)"processorConfig");
        Intrinsics.checkNotNullParameter(pluginProcessorConfig, (String)"pluginProcessorConfig");
        Intrinsics.checkNotNullParameter(sourceConfig, (String)"sourceConfig");
        Intrinsics.checkNotNullParameter(destinationConfig, (String)"destinationConfig");
        Intrinsics.checkNotNullParameter((Object)pipelineUsage, (String)"pipelineUsage");
        return new PipelineConfig(id, status, name, type, processorConfig, pluginProcessorConfig, sourceConfig, destinationConfig, pipelineUsage);
    }

    public static /* synthetic */ PipelineConfig copy$default(PipelineConfig pipelineConfig, String string, String string2, String string3, String string4, List list, List list2, List list3, List list4, PipelineUsage pipelineUsage, int n, Object object) {
        if ((n & 1) != 0) {
            string = pipelineConfig.id;
        }
        if ((n & 2) != 0) {
            string2 = pipelineConfig.status;
        }
        if ((n & 4) != 0) {
            string3 = pipelineConfig.name;
        }
        if ((n & 8) != 0) {
            string4 = pipelineConfig.type;
        }
        if ((n & 0x10) != 0) {
            list = pipelineConfig.processorConfig;
        }
        if ((n & 0x20) != 0) {
            list2 = pipelineConfig.pluginProcessorConfig;
        }
        if ((n & 0x40) != 0) {
            list3 = pipelineConfig.sourceConfig;
        }
        if ((n & 0x80) != 0) {
            list4 = pipelineConfig.destinationConfig;
        }
        if ((n & 0x100) != 0) {
            pipelineUsage = pipelineConfig.pipelineUsage;
        }
        return pipelineConfig.copy(string, string2, string3, string4, list, list2, list3, list4, pipelineUsage);
    }

    @NotNull
    public String toString() {
        return "PipelineConfig(id=" + this.id + ", status=" + this.status + ", name=" + this.name + ", type=" + this.type + ", processorConfig=" + this.processorConfig + ", pluginProcessorConfig=" + this.pluginProcessorConfig + ", sourceConfig=" + this.sourceConfig + ", destinationConfig=" + this.destinationConfig + ", pipelineUsage=" + this.pipelineUsage + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + (this.name == null ? 0 : this.name.hashCode());
        result = result * 31 + (this.type == null ? 0 : this.type.hashCode());
        result = result * 31 + ((Object)this.processorConfig).hashCode();
        result = result * 31 + ((Object)this.pluginProcessorConfig).hashCode();
        result = result * 31 + ((Object)this.sourceConfig).hashCode();
        result = result * 31 + ((Object)this.destinationConfig).hashCode();
        result = result * 31 + this.pipelineUsage.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineConfig)) {
            return false;
        }
        PipelineConfig pipelineConfig = (PipelineConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.id, (Object)pipelineConfig.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)pipelineConfig.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)pipelineConfig.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.type, (Object)pipelineConfig.type)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.processorConfig, pipelineConfig.processorConfig)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.pluginProcessorConfig, pipelineConfig.pluginProcessorConfig)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.sourceConfig, pipelineConfig.sourceConfig)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.destinationConfig, pipelineConfig.destinationConfig)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.pipelineUsage, (Object)pipelineConfig.pipelineUsage);
    }
}

