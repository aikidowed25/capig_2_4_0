/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonInclude(value=JsonInclude.Include.NON_EMPTY)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0003\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u0017\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005H\u00c6\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0016\b\u0003\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/model/AppOperatorConfig;", "", "name", "", "config", "", "(Ljava/lang/String;Ljava/util/Map;)V", "getConfig", "()Ljava/util/Map;", "setConfig", "(Ljava/util/Map;)V", "getName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AppOperatorConfig {
    @NotNull
    private final String name;
    @Nullable
    private Map<String, String> config;

    public AppOperatorConfig(@JsonProperty(value="name") @NotNull String name, @JsonProperty(value="config") @Nullable Map<String, String> config) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this.name = name;
        this.config = config;
    }

    public /* synthetic */ AppOperatorConfig(String string, Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            map = null;
        }
        this(string, map);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Map<String, String> getConfig() {
        return this.config;
    }

    public final void setConfig(@Nullable Map<String, String> map) {
        this.config = map;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @Nullable
    public final Map<String, String> component2() {
        return this.config;
    }

    @NotNull
    public final AppOperatorConfig copy(@JsonProperty(value="name") @NotNull String name, @JsonProperty(value="config") @Nullable Map<String, String> config) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return new AppOperatorConfig(name, config);
    }

    public static /* synthetic */ AppOperatorConfig copy$default(AppOperatorConfig appOperatorConfig, String string, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            string = appOperatorConfig.name;
        }
        if ((n & 2) != 0) {
            map = appOperatorConfig.config;
        }
        return appOperatorConfig.copy(string, map);
    }

    @NotNull
    public String toString() {
        return "AppOperatorConfig(name=" + this.name + ", config=" + this.config + ")";
    }

    public int hashCode() {
        int result = this.name.hashCode();
        result = result * 31 + (this.config == null ? 0 : ((Object)this.config).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppOperatorConfig)) {
            return false;
        }
        AppOperatorConfig appOperatorConfig = (AppOperatorConfig)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)appOperatorConfig.name)) {
            return false;
        }
        return Intrinsics.areEqual(this.config, appOperatorConfig.config);
    }
}

