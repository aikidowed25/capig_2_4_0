/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel;

import com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/SourceAndStorageConfig;", "", "source", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;)V", "getConfig", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;", "getSource", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class SourceAndStorageConfig {
    @Nullable
    private final DataSourceConfig source;
    @Nullable
    private final AHPixelStorageConfig config;

    public SourceAndStorageConfig(@Nullable DataSourceConfig source, @Nullable AHPixelStorageConfig config) {
        this.source = source;
        this.config = config;
    }

    @Nullable
    public final DataSourceConfig getSource() {
        return this.source;
    }

    @Nullable
    public final AHPixelStorageConfig getConfig() {
        return this.config;
    }

    @Nullable
    public final DataSourceConfig component1() {
        return this.source;
    }

    @Nullable
    public final AHPixelStorageConfig component2() {
        return this.config;
    }

    @NotNull
    public final SourceAndStorageConfig copy(@Nullable DataSourceConfig source, @Nullable AHPixelStorageConfig config) {
        return new SourceAndStorageConfig(source, config);
    }

    public static /* synthetic */ SourceAndStorageConfig copy$default(SourceAndStorageConfig sourceAndStorageConfig, DataSourceConfig dataSourceConfig, AHPixelStorageConfig aHPixelStorageConfig, int n, Object object) {
        if ((n & 1) != 0) {
            dataSourceConfig = sourceAndStorageConfig.source;
        }
        if ((n & 2) != 0) {
            aHPixelStorageConfig = sourceAndStorageConfig.config;
        }
        return sourceAndStorageConfig.copy(dataSourceConfig, aHPixelStorageConfig);
    }

    @NotNull
    public String toString() {
        return "SourceAndStorageConfig(source=" + this.source + ", config=" + this.config + ")";
    }

    public int hashCode() {
        int result = this.source == null ? 0 : this.source.hashCode();
        result = result * 31 + (this.config == null ? 0 : this.config.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SourceAndStorageConfig)) {
            return false;
        }
        SourceAndStorageConfig sourceAndStorageConfig = (SourceAndStorageConfig)other;
        if (!Intrinsics.areEqual((Object)this.source, (Object)sourceAndStorageConfig.source)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.config, (Object)sourceAndStorageConfig.config);
    }
}

