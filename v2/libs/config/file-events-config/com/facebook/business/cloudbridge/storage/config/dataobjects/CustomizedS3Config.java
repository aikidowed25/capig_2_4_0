/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.databind.PropertyNamingStrategies$UpperSnakeCaseStrategy
 *  com.fasterxml.jackson.databind.annotation.JsonNaming
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonNaming(value=PropertyNamingStrategies.UpperSnakeCaseStrategy.class)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomizedS3Config;", "", "region", "", "bucket", "accessKey", "secretKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessKey", "()Ljava/lang/String;", "getBucket", "getRegion", "getSecretKey", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.file-events-config.jar-java17"})
public final class CustomizedS3Config {
    @Nullable
    private final String region;
    @Nullable
    private final String bucket;
    @Nullable
    private final String accessKey;
    @Nullable
    private final String secretKey;

    public CustomizedS3Config(@Nullable String region, @Nullable String bucket, @Nullable String accessKey, @Nullable String secretKey) {
        this.region = region;
        this.bucket = bucket;
        this.accessKey = accessKey;
        this.secretKey = secretKey;
    }

    public /* synthetic */ CustomizedS3Config(String string, String string2, String string3, String string4, int n, DefaultConstructorMarker defaultConstructorMarker) {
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
        this(string, string2, string3, string4);
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    public final String getBucket() {
        return this.bucket;
    }

    @Nullable
    public final String getAccessKey() {
        return this.accessKey;
    }

    @Nullable
    public final String getSecretKey() {
        return this.secretKey;
    }

    @Nullable
    public final String component1() {
        return this.region;
    }

    @Nullable
    public final String component2() {
        return this.bucket;
    }

    @Nullable
    public final String component3() {
        return this.accessKey;
    }

    @Nullable
    public final String component4() {
        return this.secretKey;
    }

    @NotNull
    public final CustomizedS3Config copy(@Nullable String region, @Nullable String bucket, @Nullable String accessKey, @Nullable String secretKey) {
        return new CustomizedS3Config(region, bucket, accessKey, secretKey);
    }

    public static /* synthetic */ CustomizedS3Config copy$default(CustomizedS3Config customizedS3Config, String string, String string2, String string3, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            string = customizedS3Config.region;
        }
        if ((n & 2) != 0) {
            string2 = customizedS3Config.bucket;
        }
        if ((n & 4) != 0) {
            string3 = customizedS3Config.accessKey;
        }
        if ((n & 8) != 0) {
            string4 = customizedS3Config.secretKey;
        }
        return customizedS3Config.copy(string, string2, string3, string4);
    }

    @NotNull
    public String toString() {
        return "CustomizedS3Config(region=" + this.region + ", bucket=" + this.bucket + ", accessKey=" + this.accessKey + ", secretKey=" + this.secretKey + ")";
    }

    public int hashCode() {
        int result = this.region == null ? 0 : this.region.hashCode();
        result = result * 31 + (this.bucket == null ? 0 : this.bucket.hashCode());
        result = result * 31 + (this.accessKey == null ? 0 : this.accessKey.hashCode());
        result = result * 31 + (this.secretKey == null ? 0 : this.secretKey.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomizedS3Config)) {
            return false;
        }
        CustomizedS3Config customizedS3Config = (CustomizedS3Config)other;
        if (!Intrinsics.areEqual((Object)this.region, (Object)customizedS3Config.region)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.bucket, (Object)customizedS3Config.bucket)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.accessKey, (Object)customizedS3Config.accessKey)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.secretKey, (Object)customizedS3Config.secretKey);
    }

    public CustomizedS3Config() {
        this(null, null, null, null, 15, null);
    }
}

