/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantSpecificConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.CAPIConfigPerPixel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantSpecificConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0003\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J?\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\u0014\b\u0003\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u00d6\u0003J\b\u0010\u001c\u001a\u00020\u0003H\u0017J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConversionsAPIConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantSpecificConfigObject;", "businessId", "", "batchPublishPeriod", "", "batchingEnabled", "", "configPerPixel", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CAPIConfigPerPixel;", "(Ljava/lang/String;JZLjava/util/Map;)V", "getBatchPublishPeriod", "()J", "getBatchingEnabled", "()Z", "getBusinessId", "()Ljava/lang/String;", "getConfigPerPixel", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.conversions-api-config.jar-java17"})
public final class ConversionsAPIConfig
extends TenantSpecificConfigObject {
    @Nullable
    private final String businessId;
    private final long batchPublishPeriod;
    private final boolean batchingEnabled;
    @NotNull
    private final Map<String, CAPIConfigPerPixel> configPerPixel;

    public ConversionsAPIConfig(@JsonProperty(value="BUSINESS_ID") @Nullable String businessId, @JsonProperty(value="BATCH_PUBLISH_PERIOD") long batchPublishPeriod, @JsonProperty(value="BATCHING_ENABLED") boolean batchingEnabled, @JsonProperty(value="CONFIG_PER_PIXEL") @NotNull Map<String, CAPIConfigPerPixel> configPerPixel) {
        Intrinsics.checkNotNullParameter(configPerPixel, (String)"configPerPixel");
        this.businessId = businessId;
        this.batchPublishPeriod = batchPublishPeriod;
        this.batchingEnabled = batchingEnabled;
        this.configPerPixel = configPerPixel;
    }

    public /* synthetic */ ConversionsAPIConfig(String string, long l, boolean bl, Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            l = 1000L;
        }
        if ((n & 4) != 0) {
            bl = true;
        }
        if ((n & 8) != 0) {
            map = MapsKt.emptyMap();
        }
        this(string, l, bl, map);
    }

    @Nullable
    public final String getBusinessId() {
        return this.businessId;
    }

    public final long getBatchPublishPeriod() {
        return this.batchPublishPeriod;
    }

    public final boolean getBatchingEnabled() {
        return this.batchingEnabled;
    }

    @NotNull
    public final Map<String, CAPIConfigPerPixel> getConfigPerPixel() {
        return this.configPerPixel;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "CONVERSIONS_API_CONFIG";
    }

    @Nullable
    public final String component1() {
        return this.businessId;
    }

    public final long component2() {
        return this.batchPublishPeriod;
    }

    public final boolean component3() {
        return this.batchingEnabled;
    }

    @NotNull
    public final Map<String, CAPIConfigPerPixel> component4() {
        return this.configPerPixel;
    }

    @NotNull
    public final ConversionsAPIConfig copy(@JsonProperty(value="BUSINESS_ID") @Nullable String businessId, @JsonProperty(value="BATCH_PUBLISH_PERIOD") long batchPublishPeriod, @JsonProperty(value="BATCHING_ENABLED") boolean batchingEnabled, @JsonProperty(value="CONFIG_PER_PIXEL") @NotNull Map<String, CAPIConfigPerPixel> configPerPixel) {
        Intrinsics.checkNotNullParameter(configPerPixel, (String)"configPerPixel");
        return new ConversionsAPIConfig(businessId, batchPublishPeriod, batchingEnabled, configPerPixel);
    }

    public static /* synthetic */ ConversionsAPIConfig copy$default(ConversionsAPIConfig conversionsAPIConfig, String string, long l, boolean bl, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            string = conversionsAPIConfig.businessId;
        }
        if ((n & 2) != 0) {
            l = conversionsAPIConfig.batchPublishPeriod;
        }
        if ((n & 4) != 0) {
            bl = conversionsAPIConfig.batchingEnabled;
        }
        if ((n & 8) != 0) {
            map = conversionsAPIConfig.configPerPixel;
        }
        return conversionsAPIConfig.copy(string, l, bl, map);
    }

    @NotNull
    public String toString() {
        return "ConversionsAPIConfig(businessId=" + this.businessId + ", batchPublishPeriod=" + this.batchPublishPeriod + ", batchingEnabled=" + this.batchingEnabled + ", configPerPixel=" + this.configPerPixel + ")";
    }

    public int hashCode() {
        int result = this.businessId == null ? 0 : this.businessId.hashCode();
        result = result * 31 + Long.hashCode(this.batchPublishPeriod);
        result = result * 31 + Boolean.hashCode(this.batchingEnabled);
        result = result * 31 + ((Object)this.configPerPixel).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversionsAPIConfig)) {
            return false;
        }
        ConversionsAPIConfig conversionsAPIConfig = (ConversionsAPIConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.businessId, (Object)conversionsAPIConfig.businessId)) {
            return false;
        }
        if (this.batchPublishPeriod != conversionsAPIConfig.batchPublishPeriod) {
            return false;
        }
        if (this.batchingEnabled != conversionsAPIConfig.batchingEnabled) {
            return false;
        }
        return Intrinsics.areEqual(this.configPerPixel, conversionsAPIConfig.configPerPixel);
    }

    public ConversionsAPIConfig() {
        this(null, 0L, false, null, 15, null);
    }
}

