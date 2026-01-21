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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AudienceStorageConfig;", "", "storeId", "", "(Ljava/lang/String;)V", "getStoreId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
public final class AudienceStorageConfig {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String storeId;

    public AudienceStorageConfig(@JsonProperty(value="STORE_ID") @NotNull String storeId) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        this.storeId = storeId;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    public final String component1() {
        return this.storeId;
    }

    @NotNull
    public final AudienceStorageConfig copy(@JsonProperty(value="STORE_ID") @NotNull String storeId) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        return new AudienceStorageConfig(storeId);
    }

    public static /* synthetic */ AudienceStorageConfig copy$default(AudienceStorageConfig audienceStorageConfig, String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceStorageConfig.storeId;
        }
        return audienceStorageConfig.copy(string);
    }

    @NotNull
    public String toString() {
        return "AudienceStorageConfig(storeId=" + this.storeId + ")";
    }

    public int hashCode() {
        return this.storeId.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceStorageConfig)) {
            return false;
        }
        AudienceStorageConfig audienceStorageConfig = (AudienceStorageConfig)other;
        return Intrinsics.areEqual((Object)this.storeId, (Object)audienceStorageConfig.storeId);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AudienceStorageConfig$Companion;", "", "()V", "getKey", "", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getKey() {
            return "AUDIENCE_STORAGE_CONFIG";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

