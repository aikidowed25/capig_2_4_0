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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u00c6\u0003JK\u0010\u001b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u00072\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u00d6\u0003J\b\u0010 \u001a\u00020\u0003H\u0017J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CertificateConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "certificateARN", "", "albUrl", "renewalEligibility", "issuedAt", "", "notAfter", "certificatesForDeletion", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/util/List;)V", "getAlbUrl", "()Ljava/lang/String;", "getCertificateARN", "getCertificatesForDeletion", "()Ljava/util/List;", "getIssuedAt", "()J", "getNotAfter", "getRenewalEligibility", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.domain-config.jar-java17"})
public final class CertificateConfig
extends ConfigObject {
    @NotNull
    private final String certificateARN;
    @NotNull
    private final String albUrl;
    @NotNull
    private final String renewalEligibility;
    private final long issuedAt;
    private final long notAfter;
    @NotNull
    private final List<String> certificatesForDeletion;

    public CertificateConfig(@JsonProperty(value="CERTIFICATE_ARN") @NotNull String certificateARN, @JsonProperty(value="ALB_HOSTNAME") @NotNull String albUrl, @JsonProperty(value="RENEWAL_ELIGIBILITY") @NotNull String renewalEligibility, @JsonProperty(value="ISSUED_AT") long issuedAt, @JsonProperty(value="NOT_AFTER") long notAfter, @JsonProperty(value="CERTIFICATES_FOR_DELETION") @NotNull List<String> certificatesForDeletion) {
        Intrinsics.checkNotNullParameter((Object)certificateARN, (String)"certificateARN");
        Intrinsics.checkNotNullParameter((Object)albUrl, (String)"albUrl");
        Intrinsics.checkNotNullParameter((Object)renewalEligibility, (String)"renewalEligibility");
        Intrinsics.checkNotNullParameter(certificatesForDeletion, (String)"certificatesForDeletion");
        this.certificateARN = certificateARN;
        this.albUrl = albUrl;
        this.renewalEligibility = renewalEligibility;
        this.issuedAt = issuedAt;
        this.notAfter = notAfter;
        this.certificatesForDeletion = certificatesForDeletion;
    }

    public /* synthetic */ CertificateConfig(String string, String string2, String string3, long l, long l2, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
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
            l = 0L;
        }
        if ((n & 0x10) != 0) {
            l2 = 0L;
        }
        if ((n & 0x20) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(string, string2, string3, l, l2, list);
    }

    @NotNull
    public final String getCertificateARN() {
        return this.certificateARN;
    }

    @NotNull
    public final String getAlbUrl() {
        return this.albUrl;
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

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "CERTIFICATE_CONFIG";
    }

    @NotNull
    public final String component1() {
        return this.certificateARN;
    }

    @NotNull
    public final String component2() {
        return this.albUrl;
    }

    @NotNull
    public final String component3() {
        return this.renewalEligibility;
    }

    public final long component4() {
        return this.issuedAt;
    }

    public final long component5() {
        return this.notAfter;
    }

    @NotNull
    public final List<String> component6() {
        return this.certificatesForDeletion;
    }

    @NotNull
    public final CertificateConfig copy(@JsonProperty(value="CERTIFICATE_ARN") @NotNull String certificateARN, @JsonProperty(value="ALB_HOSTNAME") @NotNull String albUrl, @JsonProperty(value="RENEWAL_ELIGIBILITY") @NotNull String renewalEligibility, @JsonProperty(value="ISSUED_AT") long issuedAt, @JsonProperty(value="NOT_AFTER") long notAfter, @JsonProperty(value="CERTIFICATES_FOR_DELETION") @NotNull List<String> certificatesForDeletion) {
        Intrinsics.checkNotNullParameter((Object)certificateARN, (String)"certificateARN");
        Intrinsics.checkNotNullParameter((Object)albUrl, (String)"albUrl");
        Intrinsics.checkNotNullParameter((Object)renewalEligibility, (String)"renewalEligibility");
        Intrinsics.checkNotNullParameter(certificatesForDeletion, (String)"certificatesForDeletion");
        return new CertificateConfig(certificateARN, albUrl, renewalEligibility, issuedAt, notAfter, certificatesForDeletion);
    }

    public static /* synthetic */ CertificateConfig copy$default(CertificateConfig certificateConfig, String string, String string2, String string3, long l, long l2, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = certificateConfig.certificateARN;
        }
        if ((n & 2) != 0) {
            string2 = certificateConfig.albUrl;
        }
        if ((n & 4) != 0) {
            string3 = certificateConfig.renewalEligibility;
        }
        if ((n & 8) != 0) {
            l = certificateConfig.issuedAt;
        }
        if ((n & 0x10) != 0) {
            l2 = certificateConfig.notAfter;
        }
        if ((n & 0x20) != 0) {
            list = certificateConfig.certificatesForDeletion;
        }
        return certificateConfig.copy(string, string2, string3, l, l2, list);
    }

    @NotNull
    public String toString() {
        return "CertificateConfig(certificateARN=" + this.certificateARN + ", albUrl=" + this.albUrl + ", renewalEligibility=" + this.renewalEligibility + ", issuedAt=" + this.issuedAt + ", notAfter=" + this.notAfter + ", certificatesForDeletion=" + this.certificatesForDeletion + ")";
    }

    public int hashCode() {
        int result = this.certificateARN.hashCode();
        result = result * 31 + this.albUrl.hashCode();
        result = result * 31 + this.renewalEligibility.hashCode();
        result = result * 31 + Long.hashCode(this.issuedAt);
        result = result * 31 + Long.hashCode(this.notAfter);
        result = result * 31 + ((Object)this.certificatesForDeletion).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CertificateConfig)) {
            return false;
        }
        CertificateConfig certificateConfig = (CertificateConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.certificateARN, (Object)certificateConfig.certificateARN)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.albUrl, (Object)certificateConfig.albUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.renewalEligibility, (Object)certificateConfig.renewalEligibility)) {
            return false;
        }
        if (this.issuedAt != certificateConfig.issuedAt) {
            return false;
        }
        if (this.notAfter != certificateConfig.notAfter) {
            return false;
        }
        return Intrinsics.areEqual(this.certificatesForDeletion, certificateConfig.certificatesForDeletion);
    }

    public CertificateConfig() {
        this(null, null, null, 0L, 0L, null, 63, null);
    }
}

