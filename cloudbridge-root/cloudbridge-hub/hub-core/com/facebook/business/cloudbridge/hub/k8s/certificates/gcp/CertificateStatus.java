/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.gcp;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/CertificateStatus;", "", "(Ljava/lang/String;I)V", "NOT_AVAILABLE", "PROVISIONING", "ACTIVE", "PROVISIONING_FAILED", "PROVISIONING_FAILED_PERMANENTLY", "RENEWAL_FAILED", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CertificateStatus
extends Enum<CertificateStatus> {
    @NotNull
    public static final Companion Companion;
    public static final /* enum */ CertificateStatus NOT_AVAILABLE;
    public static final /* enum */ CertificateStatus PROVISIONING;
    public static final /* enum */ CertificateStatus ACTIVE;
    public static final /* enum */ CertificateStatus PROVISIONING_FAILED;
    public static final /* enum */ CertificateStatus PROVISIONING_FAILED_PERMANENTLY;
    public static final /* enum */ CertificateStatus RENEWAL_FAILED;
    private static final /* synthetic */ CertificateStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static CertificateStatus[] values() {
        return (CertificateStatus[])$VALUES.clone();
    }

    public static CertificateStatus valueOf(String value) {
        return Enum.valueOf(CertificateStatus.class, value);
    }

    @NotNull
    public static EnumEntries<CertificateStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        NOT_AVAILABLE = new CertificateStatus();
        PROVISIONING = new CertificateStatus();
        ACTIVE = new CertificateStatus();
        PROVISIONING_FAILED = new CertificateStatus();
        PROVISIONING_FAILED_PERMANENTLY = new CertificateStatus();
        RENEWAL_FAILED = new CertificateStatus();
        $VALUES = certificateStatusArray = new CertificateStatus[]{CertificateStatus.NOT_AVAILABLE, CertificateStatus.PROVISIONING, CertificateStatus.ACTIVE, CertificateStatus.PROVISIONING_FAILED, CertificateStatus.PROVISIONING_FAILED_PERMANENTLY, CertificateStatus.RENEWAL_FAILED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/CertificateStatus$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/CertificateStatus;", "name", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nCertificateAndDomainStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CertificateAndDomainStatus.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/CertificateStatus$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final CertificateStatus from(@NotNull String name) {
            CertificateStatus certificateStatus;
            CertificateStatus certificateStatus2;
            block2: {
                Intrinsics.checkNotNullParameter((Object)name, (String)"name");
                CertificateStatus[] certificateStatusArray = CertificateStatus.values();
                int n = certificateStatusArray.length;
                for (int i = 0; i < n; ++i) {
                    CertificateStatus certificateStatus3;
                    CertificateStatus it = certificateStatus3 = certificateStatusArray[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.name(), (Object)name)) continue;
                    certificateStatus2 = certificateStatus3;
                    break block2;
                }
                certificateStatus2 = certificateStatus = null;
            }
            if (certificateStatus2 == null) {
                certificateStatus = NOT_AVAILABLE;
            }
            return certificateStatus;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

