/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.vertx.core.json.JsonObject
 *  io.vertx.core.json.pointer.JsonPointer
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.vertx.core.json.JsonObject;
import io.vertx.core.json.pointer.JsonPointer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0003\u0010\b\u001a\u00020\t\u0012\b\b\u0003\u0010\n\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\u00032\b\b\u0003\u0010\u000b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u00d6\u0003J\b\u0010$\u001a\u00020\u0003H\u0017J\t\u0010%\u001a\u00020\tH\u00d6\u0001J\b\u0010&\u001a\u00020'H\u0017J\t\u0010(\u001a\u00020\u0003H\u00d6\u0001J\u0018\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e\u00a8\u0006."}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CloudResourcesConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "awsAccessKey", "", "awsSecretKey", "awsSessionToken", "configFileS3", "imageTag", "dataMgmtQueryPerHour", "", "dataEncryptionLambdaName", "glueCrawlerName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getAwsAccessKey", "()Ljava/lang/String;", "getAwsSecretKey", "getAwsSessionToken", "getConfigFileS3", "getDataEncryptionLambdaName", "getDataMgmtQueryPerHour", "()I", "getGlueCrawlerName", "getImageTag", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "getKey", "hashCode", "toJsonConfigRead", "Lio/vertx/core/json/JsonObject;", "toString", "validateConfig", "", "jsonPointer", "Lio/vertx/core/json/pointer/JsonPointer;", "value", "signals.cloudbridge.v2.libs.config.cloud-resources-config.jar-java17"})
public final class CloudResourcesConfig
extends ConfigObject {
    @NotNull
    private final String awsAccessKey;
    @NotNull
    private final String awsSecretKey;
    @NotNull
    private final String awsSessionToken;
    @NotNull
    private final String configFileS3;
    @NotNull
    private final String imageTag;
    private final int dataMgmtQueryPerHour;
    @NotNull
    private final String dataEncryptionLambdaName;
    @NotNull
    private final String glueCrawlerName;

    public CloudResourcesConfig(@JsonProperty(value="AWS_ACCESS_KEY") @NotNull String awsAccessKey, @JsonProperty(value="AWS_SECRET_KEY") @NotNull String awsSecretKey, @JsonProperty(value="AWS_SESSION_TOKEN") @NotNull String awsSessionToken, @JsonProperty(value="CONFIG_FILE_S3") @NotNull String configFileS3, @JsonProperty(value="IMAGE_TAG") @NotNull String imageTag, @JsonProperty(value="DATA_MGMT_QUERY_PER_HOUR") int dataMgmtQueryPerHour, @JsonProperty(value="DATA_ENCRYPTION_LAMBDA_NAME") @NotNull String dataEncryptionLambdaName, @JsonProperty(value="GLUE_CRAWLER_NAME") @NotNull String glueCrawlerName) {
        Intrinsics.checkNotNullParameter((Object)awsAccessKey, (String)"awsAccessKey");
        Intrinsics.checkNotNullParameter((Object)awsSecretKey, (String)"awsSecretKey");
        Intrinsics.checkNotNullParameter((Object)awsSessionToken, (String)"awsSessionToken");
        Intrinsics.checkNotNullParameter((Object)configFileS3, (String)"configFileS3");
        Intrinsics.checkNotNullParameter((Object)imageTag, (String)"imageTag");
        Intrinsics.checkNotNullParameter((Object)dataEncryptionLambdaName, (String)"dataEncryptionLambdaName");
        Intrinsics.checkNotNullParameter((Object)glueCrawlerName, (String)"glueCrawlerName");
        this.awsAccessKey = awsAccessKey;
        this.awsSecretKey = awsSecretKey;
        this.awsSessionToken = awsSessionToken;
        this.configFileS3 = configFileS3;
        this.imageTag = imageTag;
        this.dataMgmtQueryPerHour = dataMgmtQueryPerHour;
        this.dataEncryptionLambdaName = dataEncryptionLambdaName;
        this.glueCrawlerName = glueCrawlerName;
    }

    public /* synthetic */ CloudResourcesConfig(String string, String string2, String string3, String string4, String string5, int n, String string6, String string7, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            string = "";
        }
        if ((n2 & 2) != 0) {
            string2 = "";
        }
        if ((n2 & 4) != 0) {
            string3 = "";
        }
        if ((n2 & 8) != 0) {
            string4 = "";
        }
        if ((n2 & 0x10) != 0) {
            string5 = "latest";
        }
        if ((n2 & 0x20) != 0) {
            n = 6;
        }
        if ((n2 & 0x40) != 0) {
            string6 = "";
        }
        if ((n2 & 0x80) != 0) {
            string7 = "";
        }
        this(string, string2, string3, string4, string5, n, string6, string7);
    }

    @NotNull
    public final String getAwsAccessKey() {
        return this.awsAccessKey;
    }

    @NotNull
    public final String getAwsSecretKey() {
        return this.awsSecretKey;
    }

    @NotNull
    public final String getAwsSessionToken() {
        return this.awsSessionToken;
    }

    @NotNull
    public final String getConfigFileS3() {
        return this.configFileS3;
    }

    @NotNull
    public final String getImageTag() {
        return this.imageTag;
    }

    public final int getDataMgmtQueryPerHour() {
        return this.dataMgmtQueryPerHour;
    }

    @NotNull
    public final String getDataEncryptionLambdaName() {
        return this.dataEncryptionLambdaName;
    }

    @NotNull
    public final String getGlueCrawlerName() {
        return this.glueCrawlerName;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "CLOUD_RESOURCES_CONFIG";
    }

    @JsonIgnore
    @NotNull
    public JsonObject toJsonConfigRead() {
        CloudResourcesConfig maskedConfig = CloudResourcesConfig.copy$default(this, this.maskValue(this.awsAccessKey), this.maskValue(this.awsSecretKey), this.maskValue(this.awsSessionToken), null, null, 0, null, null, 248, null);
        return maskedConfig.toJson();
    }

    public void validateConfig(@NotNull JsonPointer jsonPointer, @NotNull String value) {
        Intrinsics.checkNotNullParameter((Object)jsonPointer, (String)"jsonPointer");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        String jsonPointerString = jsonPointer.toString();
        boolean settingAccessKey = Intrinsics.areEqual((Object)jsonPointerString, (Object)"/AWS_ACCESS_KEY");
        boolean settingSecretKey = Intrinsics.areEqual((Object)jsonPointerString, (Object)"/AWS_SECRET_KEY");
        boolean settingSessionToken = Intrinsics.areEqual((Object)jsonPointerString, (Object)"/AWS_SESSION_TOKEN");
        boolean updatingCredentials = settingAccessKey || settingSecretKey || settingSessionToken;
        if (!StringsKt.isBlank((CharSequence)value) && updatingCredentials) {
            throw new IllegalArgumentException("Error: " + jsonPointerString + " is no longer supported. Please migrate to using resource-based auth instead. You can refer to the playbook for instructions or contact your Meta representative.");
        }
    }

    @NotNull
    public final String component1() {
        return this.awsAccessKey;
    }

    @NotNull
    public final String component2() {
        return this.awsSecretKey;
    }

    @NotNull
    public final String component3() {
        return this.awsSessionToken;
    }

    @NotNull
    public final String component4() {
        return this.configFileS3;
    }

    @NotNull
    public final String component5() {
        return this.imageTag;
    }

    public final int component6() {
        return this.dataMgmtQueryPerHour;
    }

    @NotNull
    public final String component7() {
        return this.dataEncryptionLambdaName;
    }

    @NotNull
    public final String component8() {
        return this.glueCrawlerName;
    }

    @NotNull
    public final CloudResourcesConfig copy(@JsonProperty(value="AWS_ACCESS_KEY") @NotNull String awsAccessKey, @JsonProperty(value="AWS_SECRET_KEY") @NotNull String awsSecretKey, @JsonProperty(value="AWS_SESSION_TOKEN") @NotNull String awsSessionToken, @JsonProperty(value="CONFIG_FILE_S3") @NotNull String configFileS3, @JsonProperty(value="IMAGE_TAG") @NotNull String imageTag, @JsonProperty(value="DATA_MGMT_QUERY_PER_HOUR") int dataMgmtQueryPerHour, @JsonProperty(value="DATA_ENCRYPTION_LAMBDA_NAME") @NotNull String dataEncryptionLambdaName, @JsonProperty(value="GLUE_CRAWLER_NAME") @NotNull String glueCrawlerName) {
        Intrinsics.checkNotNullParameter((Object)awsAccessKey, (String)"awsAccessKey");
        Intrinsics.checkNotNullParameter((Object)awsSecretKey, (String)"awsSecretKey");
        Intrinsics.checkNotNullParameter((Object)awsSessionToken, (String)"awsSessionToken");
        Intrinsics.checkNotNullParameter((Object)configFileS3, (String)"configFileS3");
        Intrinsics.checkNotNullParameter((Object)imageTag, (String)"imageTag");
        Intrinsics.checkNotNullParameter((Object)dataEncryptionLambdaName, (String)"dataEncryptionLambdaName");
        Intrinsics.checkNotNullParameter((Object)glueCrawlerName, (String)"glueCrawlerName");
        return new CloudResourcesConfig(awsAccessKey, awsSecretKey, awsSessionToken, configFileS3, imageTag, dataMgmtQueryPerHour, dataEncryptionLambdaName, glueCrawlerName);
    }

    public static /* synthetic */ CloudResourcesConfig copy$default(CloudResourcesConfig cloudResourcesConfig, String string, String string2, String string3, String string4, String string5, int n, String string6, String string7, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = cloudResourcesConfig.awsAccessKey;
        }
        if ((n2 & 2) != 0) {
            string2 = cloudResourcesConfig.awsSecretKey;
        }
        if ((n2 & 4) != 0) {
            string3 = cloudResourcesConfig.awsSessionToken;
        }
        if ((n2 & 8) != 0) {
            string4 = cloudResourcesConfig.configFileS3;
        }
        if ((n2 & 0x10) != 0) {
            string5 = cloudResourcesConfig.imageTag;
        }
        if ((n2 & 0x20) != 0) {
            n = cloudResourcesConfig.dataMgmtQueryPerHour;
        }
        if ((n2 & 0x40) != 0) {
            string6 = cloudResourcesConfig.dataEncryptionLambdaName;
        }
        if ((n2 & 0x80) != 0) {
            string7 = cloudResourcesConfig.glueCrawlerName;
        }
        return cloudResourcesConfig.copy(string, string2, string3, string4, string5, n, string6, string7);
    }

    @NotNull
    public String toString() {
        return "CloudResourcesConfig(awsAccessKey=" + this.awsAccessKey + ", awsSecretKey=" + this.awsSecretKey + ", awsSessionToken=" + this.awsSessionToken + ", configFileS3=" + this.configFileS3 + ", imageTag=" + this.imageTag + ", dataMgmtQueryPerHour=" + this.dataMgmtQueryPerHour + ", dataEncryptionLambdaName=" + this.dataEncryptionLambdaName + ", glueCrawlerName=" + this.glueCrawlerName + ")";
    }

    public int hashCode() {
        int result = this.awsAccessKey.hashCode();
        result = result * 31 + this.awsSecretKey.hashCode();
        result = result * 31 + this.awsSessionToken.hashCode();
        result = result * 31 + this.configFileS3.hashCode();
        result = result * 31 + this.imageTag.hashCode();
        result = result * 31 + Integer.hashCode(this.dataMgmtQueryPerHour);
        result = result * 31 + this.dataEncryptionLambdaName.hashCode();
        result = result * 31 + this.glueCrawlerName.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudResourcesConfig)) {
            return false;
        }
        CloudResourcesConfig cloudResourcesConfig = (CloudResourcesConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.awsAccessKey, (Object)cloudResourcesConfig.awsAccessKey)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.awsSecretKey, (Object)cloudResourcesConfig.awsSecretKey)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.awsSessionToken, (Object)cloudResourcesConfig.awsSessionToken)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.configFileS3, (Object)cloudResourcesConfig.configFileS3)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.imageTag, (Object)cloudResourcesConfig.imageTag)) {
            return false;
        }
        if (this.dataMgmtQueryPerHour != cloudResourcesConfig.dataMgmtQueryPerHour) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.dataEncryptionLambdaName, (Object)cloudResourcesConfig.dataEncryptionLambdaName)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.glueCrawlerName, (Object)cloudResourcesConfig.glueCrawlerName);
    }

    public CloudResourcesConfig() {
        this(null, null, null, null, null, 0, null, null, 255, null);
    }
}

