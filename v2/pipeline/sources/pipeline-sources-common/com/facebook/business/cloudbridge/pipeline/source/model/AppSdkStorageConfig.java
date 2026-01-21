/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.model;

import com.facebook.business.cloudbridge.pipeline.source.model.AppEventPipelineConfig;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0014\b\u0001\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\rJ\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0003J\u0015\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tH\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003Jc\u0010&\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0003\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0004H\u00c6\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010*\u001a\u00020+H\u00d6\u0001J\t\u0010,\u001a\u00020\u0004H\u00d6\u0001R\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00048\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001b\u00a8\u0006-"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkStorageConfig;", "", "aamConfig", "", "", "eventPipelines", "", "Lcom/facebook/business/cloudbridge/pipeline/source/model/AppEventPipelineConfig;", "config", "", "iapSecret", "selectedIndustry", "selectedEvents", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAamConfig", "()Ljava/util/List;", "setAamConfig", "(Ljava/util/List;)V", "getConfig", "()Ljava/util/Map;", "setConfig", "(Ljava/util/Map;)V", "getEventPipelines", "setEventPipelines", "getIapSecret", "()Ljava/lang/String;", "setIapSecret", "(Ljava/lang/String;)V", "getSelectedEvents", "setSelectedEvents", "getSelectedIndustry", "setSelectedIndustry", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AppSdkStorageConfig {
    @NotNull
    private List<String> aamConfig;
    @NotNull
    private List<AppEventPipelineConfig> eventPipelines;
    @NotNull
    private Map<String, String> config;
    @Nullable
    private String iapSecret;
    @Nullable
    private String selectedIndustry;
    @Nullable
    private String selectedEvents;

    public AppSdkStorageConfig(@JsonProperty(value="aam_config") @NotNull List<String> aamConfig, @JsonProperty(value="event_pipelines") @NotNull List<AppEventPipelineConfig> eventPipelines, @JsonProperty(value="config") @NotNull Map<String, String> config, @JsonProperty(value="iap_secret") @Nullable String iapSecret, @JsonProperty(value="selected_industry") @Nullable String selectedIndustry, @JsonProperty(value="selected_events") @Nullable String selectedEvents) {
        Intrinsics.checkNotNullParameter(aamConfig, (String)"aamConfig");
        Intrinsics.checkNotNullParameter(eventPipelines, (String)"eventPipelines");
        Intrinsics.checkNotNullParameter(config, (String)"config");
        this.aamConfig = aamConfig;
        this.eventPipelines = eventPipelines;
        this.config = config;
        this.iapSecret = iapSecret;
        this.selectedIndustry = selectedIndustry;
        this.selectedEvents = selectedEvents;
    }

    public /* synthetic */ AppSdkStorageConfig(List list, List list2, Map map, String string, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            string = null;
        }
        if ((n & 0x10) != 0) {
            string2 = null;
        }
        if ((n & 0x20) != 0) {
            string3 = null;
        }
        this(list, list2, map, string, string2, string3);
    }

    @JsonProperty(value="aam_config")
    @NotNull
    public final List<String> getAamConfig() {
        return this.aamConfig;
    }

    public final void setAamConfig(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.aamConfig = list;
    }

    @JsonProperty(value="event_pipelines")
    @NotNull
    public final List<AppEventPipelineConfig> getEventPipelines() {
        return this.eventPipelines;
    }

    public final void setEventPipelines(@NotNull List<AppEventPipelineConfig> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.eventPipelines = list;
    }

    @NotNull
    public final Map<String, String> getConfig() {
        return this.config;
    }

    public final void setConfig(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.config = map;
    }

    @JsonProperty(value="iap_secret")
    @Nullable
    public final String getIapSecret() {
        return this.iapSecret;
    }

    public final void setIapSecret(@Nullable String string) {
        this.iapSecret = string;
    }

    @Nullable
    public final String getSelectedIndustry() {
        return this.selectedIndustry;
    }

    public final void setSelectedIndustry(@Nullable String string) {
        this.selectedIndustry = string;
    }

    @Nullable
    public final String getSelectedEvents() {
        return this.selectedEvents;
    }

    public final void setSelectedEvents(@Nullable String string) {
        this.selectedEvents = string;
    }

    @NotNull
    public final List<String> component1() {
        return this.aamConfig;
    }

    @NotNull
    public final List<AppEventPipelineConfig> component2() {
        return this.eventPipelines;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.config;
    }

    @Nullable
    public final String component4() {
        return this.iapSecret;
    }

    @Nullable
    public final String component5() {
        return this.selectedIndustry;
    }

    @Nullable
    public final String component6() {
        return this.selectedEvents;
    }

    @NotNull
    public final AppSdkStorageConfig copy(@JsonProperty(value="aam_config") @NotNull List<String> aamConfig, @JsonProperty(value="event_pipelines") @NotNull List<AppEventPipelineConfig> eventPipelines, @JsonProperty(value="config") @NotNull Map<String, String> config, @JsonProperty(value="iap_secret") @Nullable String iapSecret, @JsonProperty(value="selected_industry") @Nullable String selectedIndustry, @JsonProperty(value="selected_events") @Nullable String selectedEvents) {
        Intrinsics.checkNotNullParameter(aamConfig, (String)"aamConfig");
        Intrinsics.checkNotNullParameter(eventPipelines, (String)"eventPipelines");
        Intrinsics.checkNotNullParameter(config, (String)"config");
        return new AppSdkStorageConfig(aamConfig, eventPipelines, config, iapSecret, selectedIndustry, selectedEvents);
    }

    public static /* synthetic */ AppSdkStorageConfig copy$default(AppSdkStorageConfig appSdkStorageConfig, List list, List list2, Map map, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            list = appSdkStorageConfig.aamConfig;
        }
        if ((n & 2) != 0) {
            list2 = appSdkStorageConfig.eventPipelines;
        }
        if ((n & 4) != 0) {
            map = appSdkStorageConfig.config;
        }
        if ((n & 8) != 0) {
            string = appSdkStorageConfig.iapSecret;
        }
        if ((n & 0x10) != 0) {
            string2 = appSdkStorageConfig.selectedIndustry;
        }
        if ((n & 0x20) != 0) {
            string3 = appSdkStorageConfig.selectedEvents;
        }
        return appSdkStorageConfig.copy(list, list2, map, string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "AppSdkStorageConfig(aamConfig=" + this.aamConfig + ", eventPipelines=" + this.eventPipelines + ", config=" + this.config + ", iapSecret=" + this.iapSecret + ", selectedIndustry=" + this.selectedIndustry + ", selectedEvents=" + this.selectedEvents + ")";
    }

    public int hashCode() {
        int result = ((Object)this.aamConfig).hashCode();
        result = result * 31 + ((Object)this.eventPipelines).hashCode();
        result = result * 31 + ((Object)this.config).hashCode();
        result = result * 31 + (this.iapSecret == null ? 0 : this.iapSecret.hashCode());
        result = result * 31 + (this.selectedIndustry == null ? 0 : this.selectedIndustry.hashCode());
        result = result * 31 + (this.selectedEvents == null ? 0 : this.selectedEvents.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppSdkStorageConfig)) {
            return false;
        }
        AppSdkStorageConfig appSdkStorageConfig = (AppSdkStorageConfig)other;
        if (!Intrinsics.areEqual(this.aamConfig, appSdkStorageConfig.aamConfig)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.eventPipelines, appSdkStorageConfig.eventPipelines)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.config, appSdkStorageConfig.config)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.iapSecret, (Object)appSdkStorageConfig.iapSecret)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.selectedIndustry, (Object)appSdkStorageConfig.selectedIndustry)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.selectedEvents, (Object)appSdkStorageConfig.selectedEvents);
    }
}

