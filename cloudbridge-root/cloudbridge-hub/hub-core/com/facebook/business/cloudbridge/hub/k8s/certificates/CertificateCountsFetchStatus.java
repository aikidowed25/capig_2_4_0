/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/CertificateCountsFetchStatus;", "", "(Ljava/lang/String;I)V", "SUCCESS", "FAILED", "ACCESS_DENIED", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CertificateCountsFetchStatus
extends Enum<CertificateCountsFetchStatus> {
    public static final /* enum */ CertificateCountsFetchStatus SUCCESS = new CertificateCountsFetchStatus();
    public static final /* enum */ CertificateCountsFetchStatus FAILED = new CertificateCountsFetchStatus();
    public static final /* enum */ CertificateCountsFetchStatus ACCESS_DENIED = new CertificateCountsFetchStatus();
    private static final /* synthetic */ CertificateCountsFetchStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static CertificateCountsFetchStatus[] values() {
        return (CertificateCountsFetchStatus[])$VALUES.clone();
    }

    public static CertificateCountsFetchStatus valueOf(String value) {
        return Enum.valueOf(CertificateCountsFetchStatus.class, value);
    }

    @NotNull
    public static EnumEntries<CertificateCountsFetchStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = certificateCountsFetchStatusArray = new CertificateCountsFetchStatus[]{CertificateCountsFetchStatus.SUCCESS, CertificateCountsFetchStatus.FAILED, CertificateCountsFetchStatus.ACCESS_DENIED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

