/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.model;

import com.facebook.business.cloudbridge.pipeline.source.model.AppEventPipelineConfig;
import com.facebook.business.cloudbridge.pipeline.source.model.AppSdkDiagnosticConfig;
import com.facebook.business.cloudbridge.pipeline.source.model.AppSdkFeatureConfig;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(value=JsonInclude.Include.NON_EMPTY)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u0016\b\u0003\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0016\b\u0003\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0016\b\u0003\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0002\u0010\u000eJ\u0017\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0017\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00c6\u0003J\u0017\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\rH\u00c6\u0003J{\u0010(\u001a\u00020\u00002\u0016\b\u0003\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0016\b\u0003\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0016\b\u0003\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\rH\u00c6\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010,\u001a\u00020-H\u00d6\u0001J\t\u0010.\u001a\u00020\u0004H\u00d6\u0001R*\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\f\u001a\u0004\u0018\u00010\r8\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R$\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!\u00a8\u0006/"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkDatasetConfig;", "", "domains", "", "", "aamConfig", "eventPipelines", "", "Lcom/facebook/business/cloudbridge/pipeline/source/model/AppEventPipelineConfig;", "config", "sdkFeatureFlags", "Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkFeatureConfig;", "diagnosticConfig", "Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkDiagnosticConfig;", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkFeatureConfig;Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkDiagnosticConfig;)V", "getAamConfig", "()Ljava/util/Map;", "setAamConfig", "(Ljava/util/Map;)V", "getConfig", "setConfig", "getDiagnosticConfig", "()Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkDiagnosticConfig;", "setDiagnosticConfig", "(Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkDiagnosticConfig;)V", "getDomains", "getEventPipelines", "()Ljava/util/List;", "setEventPipelines", "(Ljava/util/List;)V", "getSdkFeatureFlags", "()Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkFeatureConfig;", "setSdkFeatureFlags", "(Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkFeatureConfig;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AppSdkDatasetConfig {
    @Nullable
    private final Map<String, String> domains;
    @Nullable
    private Map<String, String> aamConfig;
    @Nullable
    private List<AppEventPipelineConfig> eventPipelines;
    @Nullable
    private Map<String, String> config;
    @Nullable
    private AppSdkFeatureConfig sdkFeatureFlags;
    @Nullable
    private AppSdkDiagnosticConfig diagnosticConfig;

    public AppSdkDatasetConfig(@JsonProperty(value="domains") @Nullable Map<String, String> domains, @JsonProperty(value="aam_config") @Nullable Map<String, String> aamConfig, @JsonProperty(value="event_pipelines") @Nullable List<AppEventPipelineConfig> eventPipelines, @JsonProperty(value="config") @Nullable Map<String, String> config, @JsonProperty(value="sdk_feature_flags") @Nullable AppSdkFeatureConfig sdkFeatureFlags, @JsonProperty(value="diagnostic_config") @Nullable AppSdkDiagnosticConfig diagnosticConfig) {
        this.domains = domains;
        this.aamConfig = aamConfig;
        this.eventPipelines = eventPipelines;
        this.config = config;
        this.sdkFeatureFlags = sdkFeatureFlags;
        this.diagnosticConfig = diagnosticConfig;
    }

    public /* synthetic */ AppSdkDatasetConfig(Map map, Map map2, List list, Map map3, AppSdkFeatureConfig appSdkFeatureConfig, AppSdkDiagnosticConfig appSdkDiagnosticConfig, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            map = null;
        }
        if ((n & 2) != 0) {
            map2 = null;
        }
        if ((n & 4) != 0) {
            list = null;
        }
        if ((n & 8) != 0) {
            map3 = null;
        }
        if ((n & 0x10) != 0) {
            appSdkFeatureConfig = null;
        }
        if ((n & 0x20) != 0) {
            appSdkDiagnosticConfig = null;
        }
        this(map, map2, list, map3, appSdkFeatureConfig, appSdkDiagnosticConfig);
    }

    @Nullable
    public final Map<String, String> getDomains() {
        return this.domains;
    }

    @JsonProperty(value="aam_config")
    @Nullable
    public final Map<String, String> getAamConfig() {
        return this.aamConfig;
    }

    public final void setAamConfig(@Nullable Map<String, String> map) {
        this.aamConfig = map;
    }

    @JsonProperty(value="event_pipelines")
    @Nullable
    public final List<AppEventPipelineConfig> getEventPipelines() {
        return this.eventPipelines;
    }

    public final void setEventPipelines(@Nullable List<AppEventPipelineConfig> list) {
        this.eventPipelines = list;
    }

    @Nullable
    public final Map<String, String> getConfig() {
        return this.config;
    }

    public final void setConfig(@Nullable Map<String, String> map) {
        this.config = map;
    }

    @JsonProperty(value="sdk_feature_flags")
    @Nullable
    public final AppSdkFeatureConfig getSdkFeatureFlags() {
        return this.sdkFeatureFlags;
    }

    public final void setSdkFeatureFlags(@Nullable AppSdkFeatureConfig appSdkFeatureConfig) {
        this.sdkFeatureFlags = appSdkFeatureConfig;
    }

    @JsonProperty(value="diagnostic_config")
    @Nullable
    public final AppSdkDiagnosticConfig getDiagnosticConfig() {
        return this.diagnosticConfig;
    }

    public final void setDiagnosticConfig(@Nullable AppSdkDiagnosticConfig appSdkDiagnosticConfig) {
        this.diagnosticConfig = appSdkDiagnosticConfig;
    }

    @Nullable
    public final Map<String, String> component1() {
        return this.domains;
    }

    @Nullable
    public final Map<String, String> component2() {
        return this.aamConfig;
    }

    @Nullable
    public final List<AppEventPipelineConfig> component3() {
        return this.eventPipelines;
    }

    @Nullable
    public final Map<String, String> component4() {
        return this.config;
    }

    @Nullable
    public final AppSdkFeatureConfig component5() {
        return this.sdkFeatureFlags;
    }

    @Nullable
    public final AppSdkDiagnosticConfig component6() {
        return this.diagnosticConfig;
    }

    @NotNull
    public final AppSdkDatasetConfig copy(@JsonProperty(value="domains") @Nullable Map<String, String> domains, @JsonProperty(value="aam_config") @Nullable Map<String, String> aamConfig, @JsonProperty(value="event_pipelines") @Nullable List<AppEventPipelineConfig> eventPipelines, @JsonProperty(value="config") @Nullable Map<String, String> config, @JsonProperty(value="sdk_feature_flags") @Nullable AppSdkFeatureConfig sdkFeatureFlags, @JsonProperty(value="diagnostic_config") @Nullable AppSdkDiagnosticConfig diagnosticConfig) {
        return new AppSdkDatasetConfig(domains, aamConfig, eventPipelines, config, sdkFeatureFlags, diagnosticConfig);
    }

    public static /* synthetic */ AppSdkDatasetConfig copy$default(AppSdkDatasetConfig appSdkDatasetConfig, Map map, Map map2, List list, Map map3, AppSdkFeatureConfig appSdkFeatureConfig, AppSdkDiagnosticConfig appSdkDiagnosticConfig, int n, Object object) {
        if ((n & 1) != 0) {
            map = appSdkDatasetConfig.domains;
        }
        if ((n & 2) != 0) {
            map2 = appSdkDatasetConfig.aamConfig;
        }
        if ((n & 4) != 0) {
            list = appSdkDatasetConfig.eventPipelines;
        }
        if ((n & 8) != 0) {
            map3 = appSdkDatasetConfig.config;
        }
        if ((n & 0x10) != 0) {
            appSdkFeatureConfig = appSdkDatasetConfig.sdkFeatureFlags;
        }
        if ((n & 0x20) != 0) {
            appSdkDiagnosticConfig = appSdkDatasetConfig.diagnosticConfig;
        }
        return appSdkDatasetConfig.copy(map, map2, list, map3, appSdkFeatureConfig, appSdkDiagnosticConfig);
    }

    @NotNull
    public String toString() {
        return "AppSdkDatasetConfig(domains=" + this.domains + ", aamConfig=" + this.aamConfig + ", eventPipelines=" + this.eventPipelines + ", config=" + this.config + ", sdkFeatureFlags=" + this.sdkFeatureFlags + ", diagnosticConfig=" + this.diagnosticConfig + ")";
    }

    public int hashCode() {
        int result = this.domains == null ? 0 : ((Object)this.domains).hashCode();
        result = result * 31 + (this.aamConfig == null ? 0 : ((Object)this.aamConfig).hashCode());
        result = result * 31 + (this.eventPipelines == null ? 0 : ((Object)this.eventPipelines).hashCode());
        result = result * 31 + (this.config == null ? 0 : ((Object)this.config).hashCode());
        result = result * 31 + (this.sdkFeatureFlags == null ? 0 : this.sdkFeatureFlags.hashCode());
        result = result * 31 + (this.diagnosticConfig == null ? 0 : this.diagnosticConfig.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppSdkDatasetConfig)) {
            return false;
        }
        AppSdkDatasetConfig appSdkDatasetConfig = (AppSdkDatasetConfig)other;
        if (!Intrinsics.areEqual(this.domains, appSdkDatasetConfig.domains)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.aamConfig, appSdkDatasetConfig.aamConfig)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.eventPipelines, appSdkDatasetConfig.eventPipelines)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.config, appSdkDatasetConfig.config)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sdkFeatureFlags, (Object)appSdkDatasetConfig.sdkFeatureFlags)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.diagnosticConfig, (Object)appSdkDatasetConfig.diagnosticConfig);
    }

    public AppSdkDatasetConfig() {
        this(null, null, null, null, null, null, 63, null);
    }
}

