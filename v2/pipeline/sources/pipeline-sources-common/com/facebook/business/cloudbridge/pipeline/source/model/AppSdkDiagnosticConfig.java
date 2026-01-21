/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(value=JsonInclude.Include.NON_EMPTY)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0005H\u00d6\u0001R\u001c\u0010\u0004\u001a\u00020\u00058\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u00020\u00038\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/model/AppSdkDiagnosticConfig;", "", "newerSdkVersionAvailable", "", "currentServerVersion", "", "(ZLjava/lang/String;)V", "getCurrentServerVersion", "()Ljava/lang/String;", "setCurrentServerVersion", "(Ljava/lang/String;)V", "getNewerSdkVersionAvailable", "()Z", "setNewerSdkVersionAvailable", "(Z)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AppSdkDiagnosticConfig {
    private boolean newerSdkVersionAvailable;
    @NotNull
    private String currentServerVersion;

    public AppSdkDiagnosticConfig(@JsonProperty(value="newer_sdk_version_available") boolean newerSdkVersionAvailable, @JsonProperty(value="current_server_version") @NotNull String currentServerVersion) {
        Intrinsics.checkNotNullParameter((Object)currentServerVersion, (String)"currentServerVersion");
        this.newerSdkVersionAvailable = newerSdkVersionAvailable;
        this.currentServerVersion = currentServerVersion;
    }

    @JsonProperty(value="newer_sdk_version_available")
    public final boolean getNewerSdkVersionAvailable() {
        return this.newerSdkVersionAvailable;
    }

    public final void setNewerSdkVersionAvailable(boolean bl) {
        this.newerSdkVersionAvailable = bl;
    }

    @JsonProperty(value="current_server_version")
    @NotNull
    public final String getCurrentServerVersion() {
        return this.currentServerVersion;
    }

    public final void setCurrentServerVersion(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.currentServerVersion = string;
    }

    public final boolean component1() {
        return this.newerSdkVersionAvailable;
    }

    @NotNull
    public final String component2() {
        return this.currentServerVersion;
    }

    @NotNull
    public final AppSdkDiagnosticConfig copy(@JsonProperty(value="newer_sdk_version_available") boolean newerSdkVersionAvailable, @JsonProperty(value="current_server_version") @NotNull String currentServerVersion) {
        Intrinsics.checkNotNullParameter((Object)currentServerVersion, (String)"currentServerVersion");
        return new AppSdkDiagnosticConfig(newerSdkVersionAvailable, currentServerVersion);
    }

    public static /* synthetic */ AppSdkDiagnosticConfig copy$default(AppSdkDiagnosticConfig appSdkDiagnosticConfig, boolean bl, String string, int n, Object object) {
        if ((n & 1) != 0) {
            bl = appSdkDiagnosticConfig.newerSdkVersionAvailable;
        }
        if ((n & 2) != 0) {
            string = appSdkDiagnosticConfig.currentServerVersion;
        }
        return appSdkDiagnosticConfig.copy(bl, string);
    }

    @NotNull
    public String toString() {
        return "AppSdkDiagnosticConfig(newerSdkVersionAvailable=" + this.newerSdkVersionAvailable + ", currentServerVersion=" + this.currentServerVersion + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.newerSdkVersionAvailable);
        result = result * 31 + this.currentServerVersion.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppSdkDiagnosticConfig)) {
            return false;
        }
        AppSdkDiagnosticConfig appSdkDiagnosticConfig = (AppSdkDiagnosticConfig)other;
        if (this.newerSdkVersionAvailable != appSdkDiagnosticConfig.newerSdkVersionAvailable) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.currentServerVersion, (Object)appSdkDiagnosticConfig.currentServerVersion);
    }
}

