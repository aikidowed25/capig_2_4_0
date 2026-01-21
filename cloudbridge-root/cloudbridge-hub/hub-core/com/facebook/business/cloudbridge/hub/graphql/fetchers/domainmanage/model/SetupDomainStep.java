/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStep;", "", "(Ljava/lang/String;I)V", "SET_ENCRYPTION_MODE", "CREATE_CERTIFICATE", "CREATE_DNS_RECORDS", "CREATE_FALLBACK_DOMAIN", "ACTIVATE_CERTIFICATE", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SetupDomainStep
extends Enum<SetupDomainStep> {
    public static final /* enum */ SetupDomainStep SET_ENCRYPTION_MODE = new SetupDomainStep();
    public static final /* enum */ SetupDomainStep CREATE_CERTIFICATE = new SetupDomainStep();
    public static final /* enum */ SetupDomainStep CREATE_DNS_RECORDS = new SetupDomainStep();
    public static final /* enum */ SetupDomainStep CREATE_FALLBACK_DOMAIN = new SetupDomainStep();
    public static final /* enum */ SetupDomainStep ACTIVATE_CERTIFICATE = new SetupDomainStep();
    private static final /* synthetic */ SetupDomainStep[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static SetupDomainStep[] values() {
        return (SetupDomainStep[])$VALUES.clone();
    }

    public static SetupDomainStep valueOf(String value) {
        return Enum.valueOf(SetupDomainStep.class, value);
    }

    @NotNull
    public static EnumEntries<SetupDomainStep> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = setupDomainStepArray = new SetupDomainStep[]{SetupDomainStep.SET_ENCRYPTION_MODE, SetupDomainStep.CREATE_CERTIFICATE, SetupDomainStep.CREATE_DNS_RECORDS, SetupDomainStep.CREATE_FALLBACK_DOMAIN, SetupDomainStep.ACTIVATE_CERTIFICATE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

