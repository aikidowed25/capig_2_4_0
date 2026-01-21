/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.consumer.vos;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/audience/consumer/vos/DFCAKeyIdentifierType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "EMAIL", "PHONE_SHA256", "LN_FN_CT_ST", "LN_FN_ZIP", "MADID", "EMAIL_FN", "EMAIL_LN", "PHONE_FN", "LN_FN_ZIP_DOBY", "LN_FN_CT_ST_DOBY", "LN_FI_ZIP", "LN_FI_CT_ST", "LN_FI_ST_DOB", "LN_FN_ST_DOBY", "LN_FN_COUNTRY_DOB", "LN_FN_DOB", "EXTERN_ID", "signals.cloudbridge.v2.audience.jar-java17"})
public final class DFCAKeyIdentifierType
extends Enum<DFCAKeyIdentifierType> {
    @NotNull
    private final String value;
    public static final /* enum */ DFCAKeyIdentifierType EMAIL = new DFCAKeyIdentifierType("EMAIL_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType PHONE_SHA256 = new DFCAKeyIdentifierType("PHONE_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType LN_FN_CT_ST = new DFCAKeyIdentifierType("LN_FN_CT_ST_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType LN_FN_ZIP = new DFCAKeyIdentifierType("LN_FN_ZIP_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType MADID = new DFCAKeyIdentifierType("MADID_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType EMAIL_FN = new DFCAKeyIdentifierType("EMAIL_FN_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType EMAIL_LN = new DFCAKeyIdentifierType("EMAIL_LN_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType PHONE_FN = new DFCAKeyIdentifierType("PHONE_FN_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType LN_FN_ZIP_DOBY = new DFCAKeyIdentifierType("LN_FN_ZIP_DOBY_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType LN_FN_CT_ST_DOBY = new DFCAKeyIdentifierType("LN_FN_CT_ST_DOBY_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType LN_FI_ZIP = new DFCAKeyIdentifierType("LN_FI_ZIP_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType LN_FI_CT_ST = new DFCAKeyIdentifierType("LN_FI_CT_ST_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType LN_FI_ST_DOB = new DFCAKeyIdentifierType("LN_FI_ST_DOB_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType LN_FN_ST_DOBY = new DFCAKeyIdentifierType("LN_FN_ST_DOBY_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType LN_FN_COUNTRY_DOB = new DFCAKeyIdentifierType("LN_FN_COUNTRY_DOB_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType LN_FN_DOB = new DFCAKeyIdentifierType("LN_FN_DOB_SHA256");
    public static final /* enum */ DFCAKeyIdentifierType EXTERN_ID = new DFCAKeyIdentifierType("EXTERN_ID");
    private static final /* synthetic */ DFCAKeyIdentifierType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private DFCAKeyIdentifierType(String value) {
        this.value = value;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public static DFCAKeyIdentifierType[] values() {
        return (DFCAKeyIdentifierType[])$VALUES.clone();
    }

    public static DFCAKeyIdentifierType valueOf(String value) {
        return Enum.valueOf(DFCAKeyIdentifierType.class, value);
    }

    @NotNull
    public static EnumEntries<DFCAKeyIdentifierType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = dFCAKeyIdentifierTypeArray = new DFCAKeyIdentifierType[]{DFCAKeyIdentifierType.EMAIL, DFCAKeyIdentifierType.PHONE_SHA256, DFCAKeyIdentifierType.LN_FN_CT_ST, DFCAKeyIdentifierType.LN_FN_ZIP, DFCAKeyIdentifierType.MADID, DFCAKeyIdentifierType.EMAIL_FN, DFCAKeyIdentifierType.EMAIL_LN, DFCAKeyIdentifierType.PHONE_FN, DFCAKeyIdentifierType.LN_FN_ZIP_DOBY, DFCAKeyIdentifierType.LN_FN_CT_ST_DOBY, DFCAKeyIdentifierType.LN_FI_ZIP, DFCAKeyIdentifierType.LN_FI_CT_ST, DFCAKeyIdentifierType.LN_FI_ST_DOB, DFCAKeyIdentifierType.LN_FN_ST_DOBY, DFCAKeyIdentifierType.LN_FN_COUNTRY_DOB, DFCAKeyIdentifierType.LN_FN_DOB, DFCAKeyIdentifierType.EXTERN_ID};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

