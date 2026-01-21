/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator$CnameStatus
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage;

import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.DNSValidationStatusTypeDTO;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u00a8\u0006\u0003"}, d2={"toDTO", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DNSValidationStatusTypeDTO;", "Lcom/facebook/business/cloudbridge/commons/web/DNSValidator$CnameStatus;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DomainDNSQueriesKt {
    @NotNull
    public static final DNSValidationStatusTypeDTO toDTO(@NotNull DNSValidator.CnameStatus $this$toDTO) {
        Intrinsics.checkNotNullParameter((Object)$this$toDTO, (String)"<this>");
        return switch (WhenMappings.$EnumSwitchMapping$0[$this$toDTO.ordinal()]) {
            case 1 -> DNSValidationStatusTypeDTO.PENDING_CONFIGURATION;
            case 2 -> DNSValidationStatusTypeDTO.VALIDATED;
            case 3 -> DNSValidationStatusTypeDTO.FAILED;
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DNSValidator.CnameStatus.values().length];
            try {
                nArray[DNSValidator.CnameStatus.PENDING_CONFIGURATION.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DNSValidator.CnameStatus.VALIDATED.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DNSValidator.CnameStatus.FAILED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

