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
package com.facebook.business.cloudbridge.hub.graphql.data.domainmanage;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;", "", "(Ljava/lang/String;I)V", "NOT_CREATED", "PENDING_VALIDATION", "ISSUED", "INACTIVE", "EXPIRED", "VALIDATION_TIMED_OUT", "REVOKED", "DELETED", "FAILED", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CertificateStatusTypeDTO
extends Enum<CertificateStatusTypeDTO> {
    @NotNull
    public static final Companion Companion;
    public static final /* enum */ CertificateStatusTypeDTO NOT_CREATED;
    public static final /* enum */ CertificateStatusTypeDTO PENDING_VALIDATION;
    public static final /* enum */ CertificateStatusTypeDTO ISSUED;
    public static final /* enum */ CertificateStatusTypeDTO INACTIVE;
    public static final /* enum */ CertificateStatusTypeDTO EXPIRED;
    public static final /* enum */ CertificateStatusTypeDTO VALIDATION_TIMED_OUT;
    public static final /* enum */ CertificateStatusTypeDTO REVOKED;
    public static final /* enum */ CertificateStatusTypeDTO DELETED;
    public static final /* enum */ CertificateStatusTypeDTO FAILED;
    private static final /* synthetic */ CertificateStatusTypeDTO[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static CertificateStatusTypeDTO[] values() {
        return (CertificateStatusTypeDTO[])$VALUES.clone();
    }

    public static CertificateStatusTypeDTO valueOf(String value) {
        return Enum.valueOf(CertificateStatusTypeDTO.class, value);
    }

    @NotNull
    public static EnumEntries<CertificateStatusTypeDTO> getEntries() {
        return $ENTRIES;
    }

    static {
        NOT_CREATED = new CertificateStatusTypeDTO();
        PENDING_VALIDATION = new CertificateStatusTypeDTO();
        ISSUED = new CertificateStatusTypeDTO();
        INACTIVE = new CertificateStatusTypeDTO();
        EXPIRED = new CertificateStatusTypeDTO();
        VALIDATION_TIMED_OUT = new CertificateStatusTypeDTO();
        REVOKED = new CertificateStatusTypeDTO();
        DELETED = new CertificateStatusTypeDTO();
        FAILED = new CertificateStatusTypeDTO();
        $VALUES = certificateStatusTypeDTOArray = new CertificateStatusTypeDTO[]{CertificateStatusTypeDTO.NOT_CREATED, CertificateStatusTypeDTO.PENDING_VALIDATION, CertificateStatusTypeDTO.ISSUED, CertificateStatusTypeDTO.INACTIVE, CertificateStatusTypeDTO.EXPIRED, CertificateStatusTypeDTO.VALIDATION_TIMED_OUT, CertificateStatusTypeDTO.REVOKED, CertificateStatusTypeDTO.DELETED, CertificateStatusTypeDTO.FAILED};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;", "name", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nCertificateStatusTypeDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CertificateStatusTypeDTO.kt\ncom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,19:1\n1#2:20\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final CertificateStatusTypeDTO from(@NotNull String name) {
            CertificateStatusTypeDTO certificateStatusTypeDTO;
            CertificateStatusTypeDTO certificateStatusTypeDTO2;
            block2: {
                Intrinsics.checkNotNullParameter((Object)name, (String)"name");
                CertificateStatusTypeDTO[] certificateStatusTypeDTOArray = CertificateStatusTypeDTO.values();
                int n = certificateStatusTypeDTOArray.length;
                for (int i = 0; i < n; ++i) {
                    CertificateStatusTypeDTO certificateStatusTypeDTO3;
                    CertificateStatusTypeDTO it = certificateStatusTypeDTO3 = certificateStatusTypeDTOArray[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.name(), (Object)name)) continue;
                    certificateStatusTypeDTO2 = certificateStatusTypeDTO3;
                    break block2;
                }
                certificateStatusTypeDTO2 = certificateStatusTypeDTO = null;
            }
            if (certificateStatusTypeDTO2 == null) {
                certificateStatusTypeDTO = NOT_CREATED;
            }
            return certificateStatusTypeDTO;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

