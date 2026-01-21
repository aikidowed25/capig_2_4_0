/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/ConfigDaoSettings;", "", "ddbConfigTableName", "", "ddbChangelogTableName", "ddbTableRegion", "ddbEnabled", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getDdbChangelogTableName", "()Ljava/lang/String;", "getDdbConfigTableName", "getDdbEnabled", "()Z", "getDdbTableRegion", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class ConfigDaoSettings {
    @NotNull
    private final String ddbConfigTableName;
    @NotNull
    private final String ddbChangelogTableName;
    @NotNull
    private final String ddbTableRegion;
    private final boolean ddbEnabled;

    public ConfigDaoSettings(@NotNull String ddbConfigTableName, @NotNull String ddbChangelogTableName, @NotNull String ddbTableRegion, boolean ddbEnabled) {
        Intrinsics.checkNotNullParameter((Object)ddbConfigTableName, (String)"ddbConfigTableName");
        Intrinsics.checkNotNullParameter((Object)ddbChangelogTableName, (String)"ddbChangelogTableName");
        Intrinsics.checkNotNullParameter((Object)ddbTableRegion, (String)"ddbTableRegion");
        this.ddbConfigTableName = ddbConfigTableName;
        this.ddbChangelogTableName = ddbChangelogTableName;
        this.ddbTableRegion = ddbTableRegion;
        this.ddbEnabled = ddbEnabled;
    }

    @NotNull
    public final String getDdbConfigTableName() {
        return this.ddbConfigTableName;
    }

    @NotNull
    public final String getDdbChangelogTableName() {
        return this.ddbChangelogTableName;
    }

    @NotNull
    public final String getDdbTableRegion() {
        return this.ddbTableRegion;
    }

    public final boolean getDdbEnabled() {
        return this.ddbEnabled;
    }

    @NotNull
    public final String component1() {
        return this.ddbConfigTableName;
    }

    @NotNull
    public final String component2() {
        return this.ddbChangelogTableName;
    }

    @NotNull
    public final String component3() {
        return this.ddbTableRegion;
    }

    public final boolean component4() {
        return this.ddbEnabled;
    }

    @NotNull
    public final ConfigDaoSettings copy(@NotNull String ddbConfigTableName, @NotNull String ddbChangelogTableName, @NotNull String ddbTableRegion, boolean ddbEnabled) {
        Intrinsics.checkNotNullParameter((Object)ddbConfigTableName, (String)"ddbConfigTableName");
        Intrinsics.checkNotNullParameter((Object)ddbChangelogTableName, (String)"ddbChangelogTableName");
        Intrinsics.checkNotNullParameter((Object)ddbTableRegion, (String)"ddbTableRegion");
        return new ConfigDaoSettings(ddbConfigTableName, ddbChangelogTableName, ddbTableRegion, ddbEnabled);
    }

    public static /* synthetic */ ConfigDaoSettings copy$default(ConfigDaoSettings configDaoSettings, String string, String string2, String string3, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = configDaoSettings.ddbConfigTableName;
        }
        if ((n & 2) != 0) {
            string2 = configDaoSettings.ddbChangelogTableName;
        }
        if ((n & 4) != 0) {
            string3 = configDaoSettings.ddbTableRegion;
        }
        if ((n & 8) != 0) {
            bl = configDaoSettings.ddbEnabled;
        }
        return configDaoSettings.copy(string, string2, string3, bl);
    }

    @NotNull
    public String toString() {
        return "ConfigDaoSettings(ddbConfigTableName=" + this.ddbConfigTableName + ", ddbChangelogTableName=" + this.ddbChangelogTableName + ", ddbTableRegion=" + this.ddbTableRegion + ", ddbEnabled=" + this.ddbEnabled + ")";
    }

    public int hashCode() {
        int result = this.ddbConfigTableName.hashCode();
        result = result * 31 + this.ddbChangelogTableName.hashCode();
        result = result * 31 + this.ddbTableRegion.hashCode();
        result = result * 31 + Boolean.hashCode(this.ddbEnabled);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigDaoSettings)) {
            return false;
        }
        ConfigDaoSettings configDaoSettings = (ConfigDaoSettings)other;
        if (!Intrinsics.areEqual((Object)this.ddbConfigTableName, (Object)configDaoSettings.ddbConfigTableName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.ddbChangelogTableName, (Object)configDaoSettings.ddbChangelogTableName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.ddbTableRegion, (Object)configDaoSettings.ddbTableRegion)) {
            return false;
        }
        return this.ddbEnabled == configDaoSettings.ddbEnabled;
    }
}

