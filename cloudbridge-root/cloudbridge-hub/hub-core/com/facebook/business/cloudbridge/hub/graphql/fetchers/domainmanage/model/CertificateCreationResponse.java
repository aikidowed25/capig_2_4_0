/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareDnsParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/CertificateCreationResponse;", "", "success", "", "cloudflareDnsParameters", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareDnsParameters;", "(ZLcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareDnsParameters;)V", "getCloudflareDnsParameters", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareDnsParameters;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CertificateCreationResponse {
    private final boolean success;
    @NotNull
    private final CloudflareDnsParameters cloudflareDnsParameters;

    public CertificateCreationResponse(boolean success, @NotNull CloudflareDnsParameters cloudflareDnsParameters) {
        Intrinsics.checkNotNullParameter((Object)cloudflareDnsParameters, (String)"cloudflareDnsParameters");
        this.success = success;
        this.cloudflareDnsParameters = cloudflareDnsParameters;
    }

    public /* synthetic */ CertificateCreationResponse(boolean bl, CloudflareDnsParameters cloudflareDnsParameters, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            cloudflareDnsParameters = new CloudflareDnsParameters(null, null, null, null, null, 31, null);
        }
        this(bl, cloudflareDnsParameters);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    @NotNull
    public final CloudflareDnsParameters getCloudflareDnsParameters() {
        return this.cloudflareDnsParameters;
    }

    public final boolean component1() {
        return this.success;
    }

    @NotNull
    public final CloudflareDnsParameters component2() {
        return this.cloudflareDnsParameters;
    }

    @NotNull
    public final CertificateCreationResponse copy(boolean success, @NotNull CloudflareDnsParameters cloudflareDnsParameters) {
        Intrinsics.checkNotNullParameter((Object)cloudflareDnsParameters, (String)"cloudflareDnsParameters");
        return new CertificateCreationResponse(success, cloudflareDnsParameters);
    }

    public static /* synthetic */ CertificateCreationResponse copy$default(CertificateCreationResponse certificateCreationResponse, boolean bl, CloudflareDnsParameters cloudflareDnsParameters, int n, Object object) {
        if ((n & 1) != 0) {
            bl = certificateCreationResponse.success;
        }
        if ((n & 2) != 0) {
            cloudflareDnsParameters = certificateCreationResponse.cloudflareDnsParameters;
        }
        return certificateCreationResponse.copy(bl, cloudflareDnsParameters);
    }

    @NotNull
    public String toString() {
        return "CertificateCreationResponse(success=" + this.success + ", cloudflareDnsParameters=" + this.cloudflareDnsParameters + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.success);
        result2 = result2 * 31 + this.cloudflareDnsParameters.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CertificateCreationResponse)) {
            return false;
        }
        CertificateCreationResponse certificateCreationResponse = (CertificateCreationResponse)other;
        if (this.success != certificateCreationResponse.success) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.cloudflareDnsParameters, (Object)certificateCreationResponse.cloudflareDnsParameters);
    }

    public CertificateCreationResponse() {
        this(false, null, 3, null);
    }
}

