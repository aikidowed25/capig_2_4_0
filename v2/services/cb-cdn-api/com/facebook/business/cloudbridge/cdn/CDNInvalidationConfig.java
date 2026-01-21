/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\b\u0010\r\u001a\u00020\u0003H\u0017J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/cdn/CDNInvalidationConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "independentPixelJsVersion", "", "(Ljava/lang/String;)V", "getIndependentPixelJsVersion", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-cdn-api.jar-java17"})
public final class CDNInvalidationConfig
extends ConfigObject {
    @NotNull
    private final String independentPixelJsVersion;

    public CDNInvalidationConfig(@JsonProperty(value="INDEPENDENT_PIXEL_JS_VERSION") @NotNull String independentPixelJsVersion) {
        Intrinsics.checkNotNullParameter((Object)independentPixelJsVersion, (String)"independentPixelJsVersion");
        this.independentPixelJsVersion = independentPixelJsVersion;
    }

    public /* synthetic */ CDNInvalidationConfig(String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        this(string);
    }

    @NotNull
    public final String getIndependentPixelJsVersion() {
        return this.independentPixelJsVersion;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "CDN_INVALIDATION_CONFIG";
    }

    @NotNull
    public final String component1() {
        return this.independentPixelJsVersion;
    }

    @NotNull
    public final CDNInvalidationConfig copy(@JsonProperty(value="INDEPENDENT_PIXEL_JS_VERSION") @NotNull String independentPixelJsVersion) {
        Intrinsics.checkNotNullParameter((Object)independentPixelJsVersion, (String)"independentPixelJsVersion");
        return new CDNInvalidationConfig(independentPixelJsVersion);
    }

    public static /* synthetic */ CDNInvalidationConfig copy$default(CDNInvalidationConfig cDNInvalidationConfig, String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = cDNInvalidationConfig.independentPixelJsVersion;
        }
        return cDNInvalidationConfig.copy(string);
    }

    @NotNull
    public String toString() {
        return "CDNInvalidationConfig(independentPixelJsVersion=" + this.independentPixelJsVersion + ")";
    }

    public int hashCode() {
        return this.independentPixelJsVersion.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CDNInvalidationConfig)) {
            return false;
        }
        CDNInvalidationConfig cDNInvalidationConfig = (CDNInvalidationConfig)((Object)other);
        return Intrinsics.areEqual((Object)this.independentPixelJsVersion, (Object)cDNInvalidationConfig.independentPixelJsVersion);
    }

    public CDNInvalidationConfig() {
        this(null, 1, null);
    }
}

