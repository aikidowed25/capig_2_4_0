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
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerIntegrationsConfig;", "", "enabled", "", "content", "", "redirectionEnabled", "(ZLjava/lang/String;Z)V", "getContent", "()Ljava/lang/String;", "getEnabled", "()Z", "getRedirectionEnabled", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.partner-config.jar-java17"})
public final class PartnerIntegrationsConfig {
    private final boolean enabled;
    @NotNull
    private final String content;
    private final boolean redirectionEnabled;

    public PartnerIntegrationsConfig(@JsonProperty(value="ENABLED") boolean enabled, @JsonProperty(value="CONTENT") @NotNull String content, @JsonProperty(value="REDIRECTION_ENABLED") boolean redirectionEnabled) {
        Intrinsics.checkNotNullParameter((Object)content, (String)"content");
        this.enabled = enabled;
        this.content = content;
        this.redirectionEnabled = redirectionEnabled;
    }

    public /* synthetic */ PartnerIntegrationsConfig(boolean bl, String string, boolean bl2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            string = "{\"title\": \"\", \"description\": \"\", \"url\": \"\", \"urlTitle\": \"\", \"image\": \"\"}";
        }
        if ((n & 4) != 0) {
            bl2 = false;
        }
        this(bl, string, bl2);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final boolean getRedirectionEnabled() {
        return this.redirectionEnabled;
    }

    public final boolean component1() {
        return this.enabled;
    }

    @NotNull
    public final String component2() {
        return this.content;
    }

    public final boolean component3() {
        return this.redirectionEnabled;
    }

    @NotNull
    public final PartnerIntegrationsConfig copy(@JsonProperty(value="ENABLED") boolean enabled, @JsonProperty(value="CONTENT") @NotNull String content, @JsonProperty(value="REDIRECTION_ENABLED") boolean redirectionEnabled) {
        Intrinsics.checkNotNullParameter((Object)content, (String)"content");
        return new PartnerIntegrationsConfig(enabled, content, redirectionEnabled);
    }

    public static /* synthetic */ PartnerIntegrationsConfig copy$default(PartnerIntegrationsConfig partnerIntegrationsConfig, boolean bl, String string, boolean bl2, int n, Object object) {
        if ((n & 1) != 0) {
            bl = partnerIntegrationsConfig.enabled;
        }
        if ((n & 2) != 0) {
            string = partnerIntegrationsConfig.content;
        }
        if ((n & 4) != 0) {
            bl2 = partnerIntegrationsConfig.redirectionEnabled;
        }
        return partnerIntegrationsConfig.copy(bl, string, bl2);
    }

    @NotNull
    public String toString() {
        return "PartnerIntegrationsConfig(enabled=" + this.enabled + ", content=" + this.content + ", redirectionEnabled=" + this.redirectionEnabled + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.enabled);
        result = result * 31 + this.content.hashCode();
        result = result * 31 + Boolean.hashCode(this.redirectionEnabled);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerIntegrationsConfig)) {
            return false;
        }
        PartnerIntegrationsConfig partnerIntegrationsConfig = (PartnerIntegrationsConfig)other;
        if (this.enabled != partnerIntegrationsConfig.enabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.content, (Object)partnerIntegrationsConfig.content)) {
            return false;
        }
        return this.redirectionEnabled == partnerIntegrationsConfig.redirectionEnabled;
    }

    public PartnerIntegrationsConfig() {
        this(false, null, false, 7, null);
    }
}

