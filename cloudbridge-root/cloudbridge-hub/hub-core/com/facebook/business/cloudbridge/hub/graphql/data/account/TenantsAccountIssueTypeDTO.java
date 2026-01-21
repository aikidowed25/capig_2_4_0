/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantsAccountIssueTypeDTO;", "", "(Ljava/lang/String;I)V", "DOMAIN_SETUP_INCOMPLETE", "DATASET_NOT_RECEIVING", "DATASET_NOT_PUBLISHING", "DATASET_INVALID_TOKEN", "NONE", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantsAccountIssueTypeDTO
extends Enum<TenantsAccountIssueTypeDTO> {
    public static final /* enum */ TenantsAccountIssueTypeDTO DOMAIN_SETUP_INCOMPLETE = new TenantsAccountIssueTypeDTO();
    public static final /* enum */ TenantsAccountIssueTypeDTO DATASET_NOT_RECEIVING = new TenantsAccountIssueTypeDTO();
    public static final /* enum */ TenantsAccountIssueTypeDTO DATASET_NOT_PUBLISHING = new TenantsAccountIssueTypeDTO();
    public static final /* enum */ TenantsAccountIssueTypeDTO DATASET_INVALID_TOKEN = new TenantsAccountIssueTypeDTO();
    public static final /* enum */ TenantsAccountIssueTypeDTO NONE = new TenantsAccountIssueTypeDTO();
    private static final /* synthetic */ TenantsAccountIssueTypeDTO[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static TenantsAccountIssueTypeDTO[] values() {
        return (TenantsAccountIssueTypeDTO[])$VALUES.clone();
    }

    public static TenantsAccountIssueTypeDTO valueOf(String value) {
        return Enum.valueOf(TenantsAccountIssueTypeDTO.class, value);
    }

    @NotNull
    public static EnumEntries<TenantsAccountIssueTypeDTO> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = tenantsAccountIssueTypeDTOArray = new TenantsAccountIssueTypeDTO[]{TenantsAccountIssueTypeDTO.DOMAIN_SETUP_INCOMPLETE, TenantsAccountIssueTypeDTO.DATASET_NOT_RECEIVING, TenantsAccountIssueTypeDTO.DATASET_NOT_PUBLISHING, TenantsAccountIssueTypeDTO.DATASET_INVALID_TOKEN, TenantsAccountIssueTypeDTO.NONE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

