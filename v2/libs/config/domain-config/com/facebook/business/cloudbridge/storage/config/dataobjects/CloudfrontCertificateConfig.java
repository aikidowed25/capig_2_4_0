/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b\u0012\b\b\u0003\u0010\t\u001a\u00020\b\u0012\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\b\b\u0003\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\bH\u00c6\u0003J\t\u0010 \u001a\u00020\bH\u00c6\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u00c6\u0003J\t\u0010\"\u001a\u00020\rH\u00c6\u0003J_\u0010#\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\b2\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0003\u0010\f\u001a\u00020\rH\u00c6\u0001J\u0013\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010&H\u00d6\u0003J\b\u0010'\u001a\u00020\u0003H\u0017J\t\u0010(\u001a\u00020)H\u00d6\u0001J\t\u0010*\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012\u00a8\u0006+"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CloudfrontCertificateConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "certificateARN", "", "cloudfrontID", "cloudfrontDomain", "renewalEligibility", "issuedAt", "", "notAfter", "certificatesForDeletion", "", "cdnEnabled", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/util/List;Z)V", "getCdnEnabled", "()Z", "getCertificateARN", "()Ljava/lang/String;", "getCertificatesForDeletion", "()Ljava/util/List;", "getCloudfrontDomain", "getCloudfrontID", "getIssuedAt", "()J", "getNotAfter", "getRenewalEligibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.domain-config.jar-java17"})
public final class CloudfrontCertificateConfig
extends ConfigObject {
    @NotNull
    private final String certificateARN;
    @NotNull
    private final String cloudfrontID;
    @NotNull
    private final String cloudfrontDomain;
    @NotNull
    private final String renewalEligibility;
    private final long issuedAt;
    private final long notAfter;
    @NotNull
    private final List<String> certificatesForDeletion;
    private final boolean cdnEnabled;

    public CloudfrontCertificateConfig(@JsonProperty(value="CERTIFICATE_ARN") @NotNull String certificateARN, @JsonProperty(value="CLOUDFRONT_ID") @NotNull String cloudfrontID, @JsonProperty(value="CLOUDFRONT_HOSTNAME") @NotNull String cloudfrontDomain, @JsonProperty(value="RENEWAL_ELIGIBILITY") @NotNull String renewalEligibility, @JsonProperty(value="ISSUED_AT") long issuedAt, @JsonProperty(value="NOT_AFTER") long notAfter, @JsonProperty(value="CERTIFICATES_FOR_DELETION") @NotNull List<String> certificatesForDeletion, @JsonProperty(value="CDN_ENABLED") boolean cdnEnabled) {
        Intrinsics.checkNotNullParameter((Object)certificateARN, (String)"certificateARN");
        Intrinsics.checkNotNullParameter((Object)cloudfrontID, (String)"cloudfrontID");
        Intrinsics.checkNotNullParameter((Object)cloudfrontDomain, (String)"cloudfrontDomain");
        Intrinsics.checkNotNullParameter((Object)renewalEligibility, (String)"renewalEligibility");
        Intrinsics.checkNotNullParameter(certificatesForDeletion, (String)"certificatesForDeletion");
        this.certificateARN = certificateARN;
        this.cloudfrontID = cloudfrontID;
        this.cloudfrontDomain = cloudfrontDomain;
        this.renewalEligibility = renewalEligibility;
        this.issuedAt = issuedAt;
        this.notAfter = notAfter;
        this.certificatesForDeletion = certificatesForDeletion;
        this.cdnEnabled = cdnEnabled;
    }

    public /* synthetic */ CloudfrontCertificateConfig(String string, String string2, String string3, String string4, long l, long l2, List list, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        if ((n & 4) != 0) {
            string3 = "";
        }
        if ((n & 8) != 0) {
            string4 = "";
        }
        if ((n & 0x10) != 0) {
            l = 0L;
        }
        if ((n & 0x20) != 0) {
            l2 = 0L;
        }
        if ((n & 0x40) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 0x80) != 0) {
            bl = false;
        }
        this(string, string2, string3, string4, l, l2, list, bl);
    }

    @NotNull
    public final String getCertificateARN() {
        return this.certificateARN;
    }

    @NotNull
    public final String getCloudfrontID() {
        return this.cloudfrontID;
    }

    @NotNull
    public final String getCloudfrontDomain() {
        return this.cloudfrontDomain;
    }

    @NotNull
    public final String getRenewalEligibility() {
        return this.renewalEligibility;
    }

    public final long getIssuedAt() {
        return this.issuedAt;
    }

    public final long getNotAfter() {
        return this.notAfter;
    }

    @NotNull
    public final List<String> getCertificatesForDeletion() {
        return this.certificatesForDeletion;
    }

    public final boolean getCdnEnabled() {
        return this.cdnEnabled;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "CLOUDFRONT_CERTIFICATE_CONFIG";
    }

    @NotNull
    public final String component1() {
        return this.certificateARN;
    }

    @NotNull
    public final String component2() {
        return this.cloudfrontID;
    }

    @NotNull
    public final String component3() {
        return this.cloudfrontDomain;
    }

    @NotNull
    public final String component4() {
        return this.renewalEligibility;
    }

    public final long component5() {
        return this.issuedAt;
    }

    public final long component6() {
        return this.notAfter;
    }

    @NotNull
    public final List<String> component7() {
        return this.certificatesForDeletion;
    }

    public final boolean component8() {
        return this.cdnEnabled;
    }

    @NotNull
    public final CloudfrontCertificateConfig copy(@JsonProperty(value="CERTIFICATE_ARN") @NotNull String certificateARN, @JsonProperty(value="CLOUDFRONT_ID") @NotNull String cloudfrontID, @JsonProperty(value="CLOUDFRONT_HOSTNAME") @NotNull String cloudfrontDomain, @JsonProperty(value="RENEWAL_ELIGIBILITY") @NotNull String renewalEligibility, @JsonProperty(value="ISSUED_AT") long issuedAt, @JsonProperty(value="NOT_AFTER") long notAfter, @JsonProperty(value="CERTIFICATES_FOR_DELETION") @NotNull List<String> certificatesForDeletion, @JsonProperty(value="CDN_ENABLED") boolean cdnEnabled) {
        Intrinsics.checkNotNullParameter((Object)certificateARN, (String)"certificateARN");
        Intrinsics.checkNotNullParameter((Object)cloudfrontID, (String)"cloudfrontID");
        Intrinsics.checkNotNullParameter((Object)cloudfrontDomain, (String)"cloudfrontDomain");
        Intrinsics.checkNotNullParameter((Object)renewalEligibility, (String)"renewalEligibility");
        Intrinsics.checkNotNullParameter(certificatesForDeletion, (String)"certificatesForDeletion");
        return new CloudfrontCertificateConfig(certificateARN, cloudfrontID, cloudfrontDomain, renewalEligibility, issuedAt, notAfter, certificatesForDeletion, cdnEnabled);
    }

    public static /* synthetic */ CloudfrontCertificateConfig copy$default(CloudfrontCertificateConfig cloudfrontCertificateConfig, String string, String string2, String string3, String string4, long l, long l2, List list, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = cloudfrontCertificateConfig.certificateARN;
        }
        if ((n & 2) != 0) {
            string2 = cloudfrontCertificateConfig.cloudfrontID;
        }
        if ((n & 4) != 0) {
            string3 = cloudfrontCertificateConfig.cloudfrontDomain;
        }
        if ((n & 8) != 0) {
            string4 = cloudfrontCertificateConfig.renewalEligibility;
        }
        if ((n & 0x10) != 0) {
            l = cloudfrontCertificateConfig.issuedAt;
        }
        if ((n & 0x20) != 0) {
            l2 = cloudfrontCertificateConfig.notAfter;
        }
        if ((n & 0x40) != 0) {
            list = cloudfrontCertificateConfig.certificatesForDeletion;
        }
        if ((n & 0x80) != 0) {
            bl = cloudfrontCertificateConfig.cdnEnabled;
        }
        return cloudfrontCertificateConfig.copy(string, string2, string3, string4, l, l2, list, bl);
    }

    @NotNull
    public String toString() {
        return "CloudfrontCertificateConfig(certificateARN=" + this.certificateARN + ", cloudfrontID=" + this.cloudfrontID + ", cloudfrontDomain=" + this.cloudfrontDomain + ", renewalEligibility=" + this.renewalEligibility + ", issuedAt=" + this.issuedAt + ", notAfter=" + this.notAfter + ", certificatesForDeletion=" + this.certificatesForDeletion + ", cdnEnabled=" + this.cdnEnabled + ")";
    }

    public int hashCode() {
        int result = this.certificateARN.hashCode();
        result = result * 31 + this.cloudfrontID.hashCode();
        result = result * 31 + this.cloudfrontDomain.hashCode();
        result = result * 31 + this.renewalEligibility.hashCode();
        result = result * 31 + Long.hashCode(this.issuedAt);
        result = result * 31 + Long.hashCode(this.notAfter);
        result = result * 31 + ((Object)this.certificatesForDeletion).hashCode();
        result = result * 31 + Boolean.hashCode(this.cdnEnabled);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudfrontCertificateConfig)) {
            return false;
        }
        CloudfrontCertificateConfig cloudfrontCertificateConfig = (CloudfrontCertificateConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.certificateARN, (Object)cloudfrontCertificateConfig.certificateARN)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cloudfrontID, (Object)cloudfrontCertificateConfig.cloudfrontID)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cloudfrontDomain, (Object)cloudfrontCertificateConfig.cloudfrontDomain)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.renewalEligibility, (Object)cloudfrontCertificateConfig.renewalEligibility)) {
            return false;
        }
        if (this.issuedAt != cloudfrontCertificateConfig.issuedAt) {
            return false;
        }
        if (this.notAfter != cloudfrontCertificateConfig.notAfter) {
            return false;
        }
        if (!Intrinsics.areEqual(this.certificatesForDeletion, cloudfrontCertificateConfig.certificatesForDeletion)) {
            return false;
        }
        return this.cdnEnabled == cloudfrontCertificateConfig.cdnEnabled;
    }

    public CloudfrontCertificateConfig() {
        this(null, null, null, null, 0L, 0L, null, false, 255, null);
    }
}

