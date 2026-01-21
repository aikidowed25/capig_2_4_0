/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConfigObjectDTO;", "", "configValue", "", "tenantId", "(Ljava/lang/String;Ljava/lang/String;)V", "getConfigValue", "()Ljava/lang/String;", "getTenantId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class ConfigObjectDTO {
    @NotNull
    private final String configValue;
    @Nullable
    private final String tenantId;

    public ConfigObjectDTO(@NotNull String configValue, @Nullable String tenantId) {
        Intrinsics.checkNotNullParameter((Object)configValue, (String)"configValue");
        this.configValue = configValue;
        this.tenantId = tenantId;
    }

    public /* synthetic */ ConfigObjectDTO(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string2 = null;
        }
        this(string, string2);
    }

    @NotNull
    public final String getConfigValue() {
        return this.configValue;
    }

    @Nullable
    public final String getTenantId() {
        return this.tenantId;
    }

    @NotNull
    public final String component1() {
        return this.configValue;
    }

    @Nullable
    public final String component2() {
        return this.tenantId;
    }

    @NotNull
    public final ConfigObjectDTO copy(@NotNull String configValue, @Nullable String tenantId) {
        Intrinsics.checkNotNullParameter((Object)configValue, (String)"configValue");
        return new ConfigObjectDTO(configValue, tenantId);
    }

    public static /* synthetic */ ConfigObjectDTO copy$default(ConfigObjectDTO configObjectDTO, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = configObjectDTO.configValue;
        }
        if ((n & 2) != 0) {
            string2 = configObjectDTO.tenantId;
        }
        return configObjectDTO.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "ConfigObjectDTO(configValue=" + this.configValue + ", tenantId=" + this.tenantId + ")";
    }

    public int hashCode() {
        int result = this.configValue.hashCode();
        result = result * 31 + (this.tenantId == null ? 0 : this.tenantId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigObjectDTO)) {
            return false;
        }
        ConfigObjectDTO configObjectDTO = (ConfigObjectDTO)other;
        if (!Intrinsics.areEqual((Object)this.configValue, (Object)configObjectDTO.configValue)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.tenantId, (Object)configObjectDTO.tenantId);
    }
}

