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

import com.facebook.business.cloudbridge.pipeline.source.model.AppObserverConfig;
import com.facebook.business.cloudbridge.pipeline.source.model.AppOperatorConfig;
import com.facebook.business.cloudbridge.pipeline.source.model.AppSinkConfig;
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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0003\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u0017\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005H\u00c6\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00c6\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\fH\u00c6\u0003J[\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0016\b\u0003\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006#"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/model/AppEventPipelineConfig;", "", "pipeline", "", "config", "", "observer", "", "Lcom/facebook/business/cloudbridge/pipeline/source/model/AppObserverConfig;", "operator", "Lcom/facebook/business/cloudbridge/pipeline/source/model/AppOperatorConfig;", "sink", "Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSinkConfig;", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSinkConfig;)V", "getConfig", "()Ljava/util/Map;", "getObserver", "()Ljava/util/List;", "getOperator", "getPipeline", "()Ljava/lang/String;", "getSink", "()Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSinkConfig;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AppEventPipelineConfig {
    @NotNull
    private final String pipeline;
    @Nullable
    private final Map<String, String> config;
    @Nullable
    private final List<AppObserverConfig> observer;
    @Nullable
    private final List<AppOperatorConfig> operator;
    @Nullable
    private final AppSinkConfig sink;

    public AppEventPipelineConfig(@JsonProperty(value="pipeline") @NotNull String pipeline, @JsonProperty(value="config") @Nullable Map<String, String> config, @JsonProperty(value="observer") @Nullable List<AppObserverConfig> observer, @JsonProperty(value="operator") @Nullable List<AppOperatorConfig> operator, @JsonProperty(value="sink") @Nullable AppSinkConfig sink) {
        Intrinsics.checkNotNullParameter((Object)pipeline, (String)"pipeline");
        this.pipeline = pipeline;
        this.config = config;
        this.observer = observer;
        this.operator = operator;
        this.sink = sink;
    }

    public /* synthetic */ AppEventPipelineConfig(String string, Map map, List list, List list2, AppSinkConfig appSinkConfig, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            map = null;
        }
        if ((n & 4) != 0) {
            list = null;
        }
        if ((n & 8) != 0) {
            list2 = null;
        }
        if ((n & 0x10) != 0) {
            appSinkConfig = null;
        }
        this(string, map, list, list2, appSinkConfig);
    }

    @NotNull
    public final String getPipeline() {
        return this.pipeline;
    }

    @Nullable
    public final Map<String, String> getConfig() {
        return this.config;
    }

    @Nullable
    public final List<AppObserverConfig> getObserver() {
        return this.observer;
    }

    @Nullable
    public final List<AppOperatorConfig> getOperator() {
        return this.operator;
    }

    @Nullable
    public final AppSinkConfig getSink() {
        return this.sink;
    }

    @NotNull
    public final String component1() {
        return this.pipeline;
    }

    @Nullable
    public final Map<String, String> component2() {
        return this.config;
    }

    @Nullable
    public final List<AppObserverConfig> component3() {
        return this.observer;
    }

    @Nullable
    public final List<AppOperatorConfig> component4() {
        return this.operator;
    }

    @Nullable
    public final AppSinkConfig component5() {
        return this.sink;
    }

    @NotNull
    public final AppEventPipelineConfig copy(@JsonProperty(value="pipeline") @NotNull String pipeline, @JsonProperty(value="config") @Nullable Map<String, String> config, @JsonProperty(value="observer") @Nullable List<AppObserverConfig> observer, @JsonProperty(value="operator") @Nullable List<AppOperatorConfig> operator, @JsonProperty(value="sink") @Nullable AppSinkConfig sink) {
        Intrinsics.checkNotNullParameter((Object)pipeline, (String)"pipeline");
        return new AppEventPipelineConfig(pipeline, config, observer, operator, sink);
    }

    public static /* synthetic */ AppEventPipelineConfig copy$default(AppEventPipelineConfig appEventPipelineConfig, String string, Map map, List list, List list2, AppSinkConfig appSinkConfig, int n, Object object) {
        if ((n & 1) != 0) {
            string = appEventPipelineConfig.pipeline;
        }
        if ((n & 2) != 0) {
            map = appEventPipelineConfig.config;
        }
        if ((n & 4) != 0) {
            list = appEventPipelineConfig.observer;
        }
        if ((n & 8) != 0) {
            list2 = appEventPipelineConfig.operator;
        }
        if ((n & 0x10) != 0) {
            appSinkConfig = appEventPipelineConfig.sink;
        }
        return appEventPipelineConfig.copy(string, map, list, list2, appSinkConfig);
    }

    @NotNull
    public String toString() {
        return "AppEventPipelineConfig(pipeline=" + this.pipeline + ", config=" + this.config + ", observer=" + this.observer + ", operator=" + this.operator + ", sink=" + this.sink + ")";
    }

    public int hashCode() {
        int result = this.pipeline.hashCode();
        result = result * 31 + (this.config == null ? 0 : ((Object)this.config).hashCode());
        result = result * 31 + (this.observer == null ? 0 : ((Object)this.observer).hashCode());
        result = result * 31 + (this.operator == null ? 0 : ((Object)this.operator).hashCode());
        result = result * 31 + (this.sink == null ? 0 : this.sink.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppEventPipelineConfig)) {
            return false;
        }
        AppEventPipelineConfig appEventPipelineConfig = (AppEventPipelineConfig)other;
        if (!Intrinsics.areEqual((Object)this.pipeline, (Object)appEventPipelineConfig.pipeline)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.config, appEventPipelineConfig.config)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.observer, appEventPipelineConfig.observer)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.operator, appEventPipelineConfig.operator)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.sink, (Object)appEventPipelineConfig.sink);
    }
}

