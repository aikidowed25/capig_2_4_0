/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SignalsGatewayPluginDTO;", "", "name", "", "enabled", "", "customConfig", "", "(Ljava/lang/String;ZLjava/util/Map;)V", "getCustomConfig", "()Ljava/util/Map;", "getEnabled", "()Z", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SignalsGatewayPluginDTO {
    @NotNull
    private final String name;
    private final boolean enabled;
    @NotNull
    private final Map<String, String> customConfig;

    public SignalsGatewayPluginDTO(@NotNull String name, boolean enabled, @NotNull Map<String, String> customConfig) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(customConfig, (String)"customConfig");
        this.name = name;
        this.enabled = enabled;
        this.customConfig = customConfig;
    }

    public /* synthetic */ SignalsGatewayPluginDTO(String string, boolean bl, Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            bl = false;
        }
        if ((n & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        this(string, bl, map);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final Map<String, String> getCustomConfig() {
        return this.customConfig;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    public final boolean component2() {
        return this.enabled;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.customConfig;
    }

    @NotNull
    public final SignalsGatewayPluginDTO copy(@NotNull String name, boolean enabled, @NotNull Map<String, String> customConfig) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(customConfig, (String)"customConfig");
        return new SignalsGatewayPluginDTO(name, enabled, customConfig);
    }

    public static /* synthetic */ SignalsGatewayPluginDTO copy$default(SignalsGatewayPluginDTO signalsGatewayPluginDTO, String string, boolean bl, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            string = signalsGatewayPluginDTO.name;
        }
        if ((n & 2) != 0) {
            bl = signalsGatewayPluginDTO.enabled;
        }
        if ((n & 4) != 0) {
            map = signalsGatewayPluginDTO.customConfig;
        }
        return signalsGatewayPluginDTO.copy(string, bl, map);
    }

    @NotNull
    public String toString() {
        return "SignalsGatewayPluginDTO(name=" + this.name + ", enabled=" + this.enabled + ", customConfig=" + this.customConfig + ")";
    }

    public int hashCode() {
        int result2 = this.name.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.enabled);
        result2 = result2 * 31 + ((Object)this.customConfig).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignalsGatewayPluginDTO)) {
            return false;
        }
        SignalsGatewayPluginDTO signalsGatewayPluginDTO = (SignalsGatewayPluginDTO)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)signalsGatewayPluginDTO.name)) {
            return false;
        }
        if (this.enabled != signalsGatewayPluginDTO.enabled) {
            return false;
        }
        return Intrinsics.areEqual(this.customConfig, signalsGatewayPluginDTO.customConfig);
    }
}

