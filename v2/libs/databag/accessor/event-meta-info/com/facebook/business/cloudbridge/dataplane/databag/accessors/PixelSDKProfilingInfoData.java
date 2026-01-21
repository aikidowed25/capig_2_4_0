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
package com.facebook.business.cloudbridge.dataplane.databag.accessors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Ju\u0010 \u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/PixelSDKProfilingInfoData;", "", "jsExecutionTime", "", "basicResource", "basicDownloadTime", "basicTransferSize", "basicDecodedSize", "configResource", "configDownloadTime", "configTransferSize", "configDecodedSize", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBasicDecodedSize", "()Ljava/lang/String;", "getBasicDownloadTime", "getBasicResource", "getBasicTransferSize", "getConfigDecodedSize", "getConfigDownloadTime", "getConfigResource", "getConfigTransferSize", "getJsExecutionTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.databag.accessor.event-meta-info.jar-java17"})
public final class PixelSDKProfilingInfoData {
    @Nullable
    private final String jsExecutionTime;
    @Nullable
    private final String basicResource;
    @Nullable
    private final String basicDownloadTime;
    @Nullable
    private final String basicTransferSize;
    @Nullable
    private final String basicDecodedSize;
    @Nullable
    private final String configResource;
    @Nullable
    private final String configDownloadTime;
    @Nullable
    private final String configTransferSize;
    @Nullable
    private final String configDecodedSize;

    public PixelSDKProfilingInfoData(@JsonProperty(value="js_execution_time") @Nullable String jsExecutionTime, @JsonProperty(value="basic_resource") @Nullable String basicResource, @JsonProperty(value="basic_download_time") @Nullable String basicDownloadTime, @JsonProperty(value="basic_transfer_size") @Nullable String basicTransferSize, @JsonProperty(value="basic_decoded_size") @Nullable String basicDecodedSize, @JsonProperty(value="config_resource") @Nullable String configResource, @JsonProperty(value="config_download_time") @Nullable String configDownloadTime, @JsonProperty(value="config_transfer_size") @Nullable String configTransferSize, @JsonProperty(value="config_decoded_size") @Nullable String configDecodedSize) {
        this.jsExecutionTime = jsExecutionTime;
        this.basicResource = basicResource;
        this.basicDownloadTime = basicDownloadTime;
        this.basicTransferSize = basicTransferSize;
        this.basicDecodedSize = basicDecodedSize;
        this.configResource = configResource;
        this.configDownloadTime = configDownloadTime;
        this.configTransferSize = configTransferSize;
        this.configDecodedSize = configDecodedSize;
    }

    public /* synthetic */ PixelSDKProfilingInfoData(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 8) != 0) {
            string4 = null;
        }
        if ((n & 0x10) != 0) {
            string5 = null;
        }
        if ((n & 0x20) != 0) {
            string6 = null;
        }
        if ((n & 0x40) != 0) {
            string7 = null;
        }
        if ((n & 0x80) != 0) {
            string8 = null;
        }
        if ((n & 0x100) != 0) {
            string9 = null;
        }
        this(string, string2, string3, string4, string5, string6, string7, string8, string9);
    }

    @Nullable
    public final String getJsExecutionTime() {
        return this.jsExecutionTime;
    }

    @Nullable
    public final String getBasicResource() {
        return this.basicResource;
    }

    @Nullable
    public final String getBasicDownloadTime() {
        return this.basicDownloadTime;
    }

    @Nullable
    public final String getBasicTransferSize() {
        return this.basicTransferSize;
    }

    @Nullable
    public final String getBasicDecodedSize() {
        return this.basicDecodedSize;
    }

    @Nullable
    public final String getConfigResource() {
        return this.configResource;
    }

    @Nullable
    public final String getConfigDownloadTime() {
        return this.configDownloadTime;
    }

    @Nullable
    public final String getConfigTransferSize() {
        return this.configTransferSize;
    }

    @Nullable
    public final String getConfigDecodedSize() {
        return this.configDecodedSize;
    }

    @Nullable
    public final String component1() {
        return this.jsExecutionTime;
    }

    @Nullable
    public final String component2() {
        return this.basicResource;
    }

    @Nullable
    public final String component3() {
        return this.basicDownloadTime;
    }

    @Nullable
    public final String component4() {
        return this.basicTransferSize;
    }

    @Nullable
    public final String component5() {
        return this.basicDecodedSize;
    }

    @Nullable
    public final String component6() {
        return this.configResource;
    }

    @Nullable
    public final String component7() {
        return this.configDownloadTime;
    }

    @Nullable
    public final String component8() {
        return this.configTransferSize;
    }

    @Nullable
    public final String component9() {
        return this.configDecodedSize;
    }

    @NotNull
    public final PixelSDKProfilingInfoData copy(@JsonProperty(value="js_execution_time") @Nullable String jsExecutionTime, @JsonProperty(value="basic_resource") @Nullable String basicResource, @JsonProperty(value="basic_download_time") @Nullable String basicDownloadTime, @JsonProperty(value="basic_transfer_size") @Nullable String basicTransferSize, @JsonProperty(value="basic_decoded_size") @Nullable String basicDecodedSize, @JsonProperty(value="config_resource") @Nullable String configResource, @JsonProperty(value="config_download_time") @Nullable String configDownloadTime, @JsonProperty(value="config_transfer_size") @Nullable String configTransferSize, @JsonProperty(value="config_decoded_size") @Nullable String configDecodedSize) {
        return new PixelSDKProfilingInfoData(jsExecutionTime, basicResource, basicDownloadTime, basicTransferSize, basicDecodedSize, configResource, configDownloadTime, configTransferSize, configDecodedSize);
    }

    public static /* synthetic */ PixelSDKProfilingInfoData copy$default(PixelSDKProfilingInfoData pixelSDKProfilingInfoData, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, int n, Object object) {
        if ((n & 1) != 0) {
            string = pixelSDKProfilingInfoData.jsExecutionTime;
        }
        if ((n & 2) != 0) {
            string2 = pixelSDKProfilingInfoData.basicResource;
        }
        if ((n & 4) != 0) {
            string3 = pixelSDKProfilingInfoData.basicDownloadTime;
        }
        if ((n & 8) != 0) {
            string4 = pixelSDKProfilingInfoData.basicTransferSize;
        }
        if ((n & 0x10) != 0) {
            string5 = pixelSDKProfilingInfoData.basicDecodedSize;
        }
        if ((n & 0x20) != 0) {
            string6 = pixelSDKProfilingInfoData.configResource;
        }
        if ((n & 0x40) != 0) {
            string7 = pixelSDKProfilingInfoData.configDownloadTime;
        }
        if ((n & 0x80) != 0) {
            string8 = pixelSDKProfilingInfoData.configTransferSize;
        }
        if ((n & 0x100) != 0) {
            string9 = pixelSDKProfilingInfoData.configDecodedSize;
        }
        return pixelSDKProfilingInfoData.copy(string, string2, string3, string4, string5, string6, string7, string8, string9);
    }

    @NotNull
    public String toString() {
        return "PixelSDKProfilingInfoData(jsExecutionTime=" + this.jsExecutionTime + ", basicResource=" + this.basicResource + ", basicDownloadTime=" + this.basicDownloadTime + ", basicTransferSize=" + this.basicTransferSize + ", basicDecodedSize=" + this.basicDecodedSize + ", configResource=" + this.configResource + ", configDownloadTime=" + this.configDownloadTime + ", configTransferSize=" + this.configTransferSize + ", configDecodedSize=" + this.configDecodedSize + ")";
    }

    public int hashCode() {
        int result = this.jsExecutionTime == null ? 0 : this.jsExecutionTime.hashCode();
        result = result * 31 + (this.basicResource == null ? 0 : this.basicResource.hashCode());
        result = result * 31 + (this.basicDownloadTime == null ? 0 : this.basicDownloadTime.hashCode());
        result = result * 31 + (this.basicTransferSize == null ? 0 : this.basicTransferSize.hashCode());
        result = result * 31 + (this.basicDecodedSize == null ? 0 : this.basicDecodedSize.hashCode());
        result = result * 31 + (this.configResource == null ? 0 : this.configResource.hashCode());
        result = result * 31 + (this.configDownloadTime == null ? 0 : this.configDownloadTime.hashCode());
        result = result * 31 + (this.configTransferSize == null ? 0 : this.configTransferSize.hashCode());
        result = result * 31 + (this.configDecodedSize == null ? 0 : this.configDecodedSize.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixelSDKProfilingInfoData)) {
            return false;
        }
        PixelSDKProfilingInfoData pixelSDKProfilingInfoData = (PixelSDKProfilingInfoData)other;
        if (!Intrinsics.areEqual((Object)this.jsExecutionTime, (Object)pixelSDKProfilingInfoData.jsExecutionTime)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.basicResource, (Object)pixelSDKProfilingInfoData.basicResource)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.basicDownloadTime, (Object)pixelSDKProfilingInfoData.basicDownloadTime)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.basicTransferSize, (Object)pixelSDKProfilingInfoData.basicTransferSize)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.basicDecodedSize, (Object)pixelSDKProfilingInfoData.basicDecodedSize)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.configResource, (Object)pixelSDKProfilingInfoData.configResource)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.configDownloadTime, (Object)pixelSDKProfilingInfoData.configDownloadTime)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.configTransferSize, (Object)pixelSDKProfilingInfoData.configTransferSize)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.configDecodedSize, (Object)pixelSDKProfilingInfoData.configDecodedSize);
    }

    public PixelSDKProfilingInfoData() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }
}

