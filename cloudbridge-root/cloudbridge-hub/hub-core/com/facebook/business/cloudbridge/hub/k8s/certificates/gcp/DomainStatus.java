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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/DomainStatus;", "", "(Ljava/lang/String;I)V", "NOT_AVAILABLE", "PROVISIONING", "ACTIVE", "FAILED_NOT_VISIBLE", "FAILED_CAA_CHECKING", "FAILED_CAA_FORBIDDEN", "FAILED_RATE_LIMITED", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DomainStatus
extends Enum<DomainStatus> {
    @NotNull
    public static final Companion Companion;
    public static final /* enum */ DomainStatus NOT_AVAILABLE;
    public static final /* enum */ DomainStatus PROVISIONING;
    public static final /* enum */ DomainStatus ACTIVE;
    public static final /* enum */ DomainStatus FAILED_NOT_VISIBLE;
    public static final /* enum */ DomainStatus FAILED_CAA_CHECKING;
    public static final /* enum */ DomainStatus FAILED_CAA_FORBIDDEN;
    public static final /* enum */ DomainStatus FAILED_RATE_LIMITED;
    private static final /* synthetic */ DomainStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static DomainStatus[] values() {
        return (DomainStatus[])$VALUES.clone();
    }

    public static DomainStatus valueOf(String value) {
        return Enum.valueOf(DomainStatus.class, value);
    }

    @NotNull
    public static EnumEntries<DomainStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        NOT_AVAILABLE = new DomainStatus();
        PROVISIONING = new DomainStatus();
        ACTIVE = new DomainStatus();
        FAILED_NOT_VISIBLE = new DomainStatus();
        FAILED_CAA_CHECKING = new DomainStatus();
        FAILED_CAA_FORBIDDEN = new DomainStatus();
        FAILED_RATE_LIMITED = new DomainStatus();
        $VALUES = domainStatusArray = new DomainStatus[]{DomainStatus.NOT_AVAILABLE, DomainStatus.PROVISIONING, DomainStatus.ACTIVE, DomainStatus.FAILED_NOT_VISIBLE, DomainStatus.FAILED_CAA_CHECKING, DomainStatus.FAILED_CAA_FORBIDDEN, DomainStatus.FAILED_RATE_LIMITED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/DomainStatus$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/DomainStatus;", "name", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nCertificateAndDomainStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CertificateAndDomainStatus.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/DomainStatus$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final DomainStatus from(@NotNull String name) {
            DomainStatus domainStatus;
            DomainStatus domainStatus2;
            block2: {
                Intrinsics.checkNotNullParameter((Object)name, (String)"name");
                DomainStatus[] domainStatusArray = DomainStatus.values();
                int n = domainStatusArray.length;
                for (int i = 0; i < n; ++i) {
                    DomainStatus domainStatus3;
                    DomainStatus it = domainStatus3 = domainStatusArray[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.name(), (Object)name)) continue;
                    domainStatus2 = domainStatus3;
                    break block2;
                }
                domainStatus2 = domainStatus = null;
            }
            if (domainStatus2 == null) {
                domainStatus = NOT_AVAILABLE;
            }
            return domainStatus;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

