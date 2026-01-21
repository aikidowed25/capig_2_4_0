/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0004H\u00d6\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/WebDetectionDTO;", "", "pixelBrowserAgent", "", "", "(Ljava/util/List;)V", "getPixelBrowserAgent", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class WebDetectionDTO {
    @Nullable
    private final List<String> pixelBrowserAgent;

    public WebDetectionDTO(@Nullable List<String> pixelBrowserAgent) {
        this.pixelBrowserAgent = pixelBrowserAgent;
    }

    @Nullable
    public final List<String> getPixelBrowserAgent() {
        return this.pixelBrowserAgent;
    }

    @Nullable
    public final List<String> component1() {
        return this.pixelBrowserAgent;
    }

    @NotNull
    public final WebDetectionDTO copy(@Nullable List<String> pixelBrowserAgent) {
        return new WebDetectionDTO(pixelBrowserAgent);
    }

    public static /* synthetic */ WebDetectionDTO copy$default(WebDetectionDTO webDetectionDTO, List list, int n, Object object) {
        if ((n & 1) != 0) {
            list = webDetectionDTO.pixelBrowserAgent;
        }
        return webDetectionDTO.copy(list);
    }

    @NotNull
    public String toString() {
        return "WebDetectionDTO(pixelBrowserAgent=" + this.pixelBrowserAgent + ")";
    }

    public int hashCode() {
        return this.pixelBrowserAgent == null ? 0 : ((Object)this.pixelBrowserAgent).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebDetectionDTO)) {
            return false;
        }
        WebDetectionDTO webDetectionDTO = (WebDetectionDTO)other;
        return Intrinsics.areEqual(this.pixelBrowserAgent, webDetectionDTO.pixelBrowserAgent);
    }
}

