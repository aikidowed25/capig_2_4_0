/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.telemetry.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/util/DomainDetailsDTO;", "", "optimalDomain", "", "fallbackDomain", "is1PConfigured", "", "isOptimalDomainHasDefaultUrl", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getFallbackDomain", "()Ljava/lang/String;", "()Z", "getOptimalDomain", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
public final class DomainDetailsDTO {
    @NotNull
    private final String optimalDomain;
    @NotNull
    private final String fallbackDomain;
    private final boolean is1PConfigured;
    private final boolean isOptimalDomainHasDefaultUrl;

    public DomainDetailsDTO(@NotNull String optimalDomain, @NotNull String fallbackDomain, boolean is1PConfigured, boolean isOptimalDomainHasDefaultUrl) {
        Intrinsics.checkNotNullParameter((Object)optimalDomain, (String)"optimalDomain");
        Intrinsics.checkNotNullParameter((Object)fallbackDomain, (String)"fallbackDomain");
        this.optimalDomain = optimalDomain;
        this.fallbackDomain = fallbackDomain;
        this.is1PConfigured = is1PConfigured;
        this.isOptimalDomainHasDefaultUrl = isOptimalDomainHasDefaultUrl;
    }

    @NotNull
    public final String getOptimalDomain() {
        return this.optimalDomain;
    }

    @NotNull
    public final String getFallbackDomain() {
        return this.fallbackDomain;
    }

    public final boolean is1PConfigured() {
        return this.is1PConfigured;
    }

    public final boolean isOptimalDomainHasDefaultUrl() {
        return this.isOptimalDomainHasDefaultUrl;
    }

    @NotNull
    public final String component1() {
        return this.optimalDomain;
    }

    @NotNull
    public final String component2() {
        return this.fallbackDomain;
    }

    public final boolean component3() {
        return this.is1PConfigured;
    }

    public final boolean component4() {
        return this.isOptimalDomainHasDefaultUrl;
    }

    @NotNull
    public final DomainDetailsDTO copy(@NotNull String optimalDomain, @NotNull String fallbackDomain, boolean is1PConfigured, boolean isOptimalDomainHasDefaultUrl) {
        Intrinsics.checkNotNullParameter((Object)optimalDomain, (String)"optimalDomain");
        Intrinsics.checkNotNullParameter((Object)fallbackDomain, (String)"fallbackDomain");
        return new DomainDetailsDTO(optimalDomain, fallbackDomain, is1PConfigured, isOptimalDomainHasDefaultUrl);
    }

    public static /* synthetic */ DomainDetailsDTO copy$default(DomainDetailsDTO domainDetailsDTO, String string, String string2, boolean bl, boolean bl2, int n, Object object) {
        if ((n & 1) != 0) {
            string = domainDetailsDTO.optimalDomain;
        }
        if ((n & 2) != 0) {
            string2 = domainDetailsDTO.fallbackDomain;
        }
        if ((n & 4) != 0) {
            bl = domainDetailsDTO.is1PConfigured;
        }
        if ((n & 8) != 0) {
            bl2 = domainDetailsDTO.isOptimalDomainHasDefaultUrl;
        }
        return domainDetailsDTO.copy(string, string2, bl, bl2);
    }

    @NotNull
    public String toString() {
        return "DomainDetailsDTO(optimalDomain=" + this.optimalDomain + ", fallbackDomain=" + this.fallbackDomain + ", is1PConfigured=" + this.is1PConfigured + ", isOptimalDomainHasDefaultUrl=" + this.isOptimalDomainHasDefaultUrl + ")";
    }

    public int hashCode() {
        int result = this.optimalDomain.hashCode();
        result = result * 31 + this.fallbackDomain.hashCode();
        result = result * 31 + Boolean.hashCode(this.is1PConfigured);
        result = result * 31 + Boolean.hashCode(this.isOptimalDomainHasDefaultUrl);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainDetailsDTO)) {
            return false;
        }
        DomainDetailsDTO domainDetailsDTO = (DomainDetailsDTO)other;
        if (!Intrinsics.areEqual((Object)this.optimalDomain, (Object)domainDetailsDTO.optimalDomain)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.fallbackDomain, (Object)domainDetailsDTO.fallbackDomain)) {
            return false;
        }
        if (this.is1PConfigured != domainDetailsDTO.is1PConfigured) {
            return false;
        }
        return this.isOptimalDomainHasDefaultUrl == domainDetailsDTO.isOptimalDomainHasDefaultUrl;
    }
}

