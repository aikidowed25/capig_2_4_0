/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0006\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\n\u001a\u00020\u000bH\u00d6\u0001J\t\u0010\f\u001a\u00020\rH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/MetaPluginStatusDTO;", "", "isEnabled", "", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class MetaPluginStatusDTO {
    private final boolean isEnabled;

    public MetaPluginStatusDTO(@JsonProperty(value="isEnabled") boolean isEnabled) {
        this.isEnabled = isEnabled;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final boolean component1() {
        return this.isEnabled;
    }

    @NotNull
    public final MetaPluginStatusDTO copy(@JsonProperty(value="isEnabled") boolean isEnabled) {
        return new MetaPluginStatusDTO(isEnabled);
    }

    public static /* synthetic */ MetaPluginStatusDTO copy$default(MetaPluginStatusDTO metaPluginStatusDTO, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = metaPluginStatusDTO.isEnabled;
        }
        return metaPluginStatusDTO.copy(bl);
    }

    @NotNull
    public String toString() {
        return "MetaPluginStatusDTO(isEnabled=" + this.isEnabled + ")";
    }

    public int hashCode() {
        return Boolean.hashCode(this.isEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaPluginStatusDTO)) {
            return false;
        }
        MetaPluginStatusDTO metaPluginStatusDTO = (MetaPluginStatusDTO)other;
        return this.isEnabled == metaPluginStatusDTO.isEnabled;
    }
}

