/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.plugins;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/plugins/PartnerIntegrationPluginDTO;", "", "isEnabled", "", "hostUrl", "", "content", "(ZLjava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getHostUrl", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PartnerIntegrationPluginDTO {
    private final boolean isEnabled;
    @NotNull
    private final String hostUrl;
    @NotNull
    private final String content;

    public PartnerIntegrationPluginDTO(boolean isEnabled2, @NotNull String hostUrl, @NotNull String content) {
        Intrinsics.checkNotNullParameter((Object)hostUrl, (String)"hostUrl");
        Intrinsics.checkNotNullParameter((Object)content, (String)"content");
        this.isEnabled = isEnabled2;
        this.hostUrl = hostUrl;
        this.content = content;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public final String getHostUrl() {
        return this.hostUrl;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final boolean component1() {
        return this.isEnabled;
    }

    @NotNull
    public final String component2() {
        return this.hostUrl;
    }

    @NotNull
    public final String component3() {
        return this.content;
    }

    @NotNull
    public final PartnerIntegrationPluginDTO copy(boolean isEnabled2, @NotNull String hostUrl, @NotNull String content) {
        Intrinsics.checkNotNullParameter((Object)hostUrl, (String)"hostUrl");
        Intrinsics.checkNotNullParameter((Object)content, (String)"content");
        return new PartnerIntegrationPluginDTO(isEnabled2, hostUrl, content);
    }

    public static /* synthetic */ PartnerIntegrationPluginDTO copy$default(PartnerIntegrationPluginDTO partnerIntegrationPluginDTO, boolean bl, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            bl = partnerIntegrationPluginDTO.isEnabled;
        }
        if ((n & 2) != 0) {
            string = partnerIntegrationPluginDTO.hostUrl;
        }
        if ((n & 4) != 0) {
            string2 = partnerIntegrationPluginDTO.content;
        }
        return partnerIntegrationPluginDTO.copy(bl, string, string2);
    }

    @NotNull
    public String toString() {
        return "PartnerIntegrationPluginDTO(isEnabled=" + this.isEnabled + ", hostUrl=" + this.hostUrl + ", content=" + this.content + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.isEnabled);
        result2 = result2 * 31 + this.hostUrl.hashCode();
        result2 = result2 * 31 + this.content.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerIntegrationPluginDTO)) {
            return false;
        }
        PartnerIntegrationPluginDTO partnerIntegrationPluginDTO = (PartnerIntegrationPluginDTO)other;
        if (this.isEnabled != partnerIntegrationPluginDTO.isEnabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hostUrl, (Object)partnerIntegrationPluginDTO.hostUrl)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.content, (Object)partnerIntegrationPluginDTO.content);
    }
}

