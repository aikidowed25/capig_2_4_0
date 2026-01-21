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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/audience/consumer/vos/DfcaSingleKeyIdentifierSchema;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "EXTERN_ID", "EMAIL", "PHONE", "GEN", "DOBY", "DOBM", "DOBD", "LN", "FN", "FI", "CT", "ST", "ZIP", "MADID", "COUNTRY", "signals.cloudbridge.v2.audience.jar-java17"})
public final class DfcaSingleKeyIdentifierSchema
extends Enum<DfcaSingleKeyIdentifierSchema> {
    @NotNull
    private final String value;
    public static final /* enum */ DfcaSingleKeyIdentifierSchema EXTERN_ID = new DfcaSingleKeyIdentifierSchema("EXTERN_ID");
    public static final /* enum */ DfcaSingleKeyIdentifierSchema EMAIL = new DfcaSingleKeyIdentifierSchema("EMAIL");
    public static final /* enum */ DfcaSingleKeyIdentifierSchema PHONE = new DfcaSingleKeyIdentifierSchema("PHONE");
    public static final /* enum */ DfcaSingleKeyIdentifierSchema GEN = new DfcaSingleKeyIdentifierSchema("GEN");
    public static final /* enum */ DfcaSingleKeyIdentifierSchema DOBY = new DfcaSingleKeyIdentifierSchema("DOBY");
    public static final /* enum */ DfcaSingleKeyIdentifierSchema DOBM = new DfcaSingleKeyIdentifierSchema("DOBM");
    public static final /* enum */ DfcaSingleKeyIdentifierSchema DOBD = new DfcaSingleKeyIdentifierSchema("DOBD");
    public static final /* enum */ DfcaSingleKeyIdentifierSchema LN = new DfcaSingleKeyIdentifierSchema("LN");
    public static final /* enum */ DfcaSingleKeyIdentifierSchema FN = new DfcaSingleKeyIdentifierSchema("FN");
    public static final /* enum */ DfcaSingleKeyIdentifierSchema FI = new DfcaSingleKeyIdentifierSchema("FI");
    public static final /* enum */ DfcaSingleKeyIdentifierSchema CT = new DfcaSingleKeyIdentifierSchema("CT");
    public static final /* enum */ DfcaSingleKeyIdentifierSchema ST = new DfcaSingleKeyIdentifierSchema("ST");
    public static final /* enum */ DfcaSingleKeyIdentifierSchema ZIP = new DfcaSingleKeyIdentifierSchema("ZIP");
    public static final /* enum */ DfcaSingleKeyIdentifierSchema MADID = new DfcaSingleKeyIdentifierSchema("MADID");
    public static final /* enum */ DfcaSingleKeyIdentifierSchema COUNTRY = new DfcaSingleKeyIdentifierSchema("COUNTRY");
    private static final /* synthetic */ DfcaSingleKeyIdentifierSchema[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private DfcaSingleKeyIdentifierSchema(String value) {
        this.value = value;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public static DfcaSingleKeyIdentifierSchema[] values() {
        return (DfcaSingleKeyIdentifierSchema[])$VALUES.clone();
    }

    public static DfcaSingleKeyIdentifierSchema valueOf(String value) {
        return Enum.valueOf(DfcaSingleKeyIdentifierSchema.class, value);
    }

    @NotNull
    public static EnumEntries<DfcaSingleKeyIdentifierSchema> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = dfcaSingleKeyIdentifierSchemaArray = new DfcaSingleKeyIdentifierSchema[]{DfcaSingleKeyIdentifierSchema.EXTERN_ID, DfcaSingleKeyIdentifierSchema.EMAIL, DfcaSingleKeyIdentifierSchema.PHONE, DfcaSingleKeyIdentifierSchema.GEN, DfcaSingleKeyIdentifierSchema.DOBY, DfcaSingleKeyIdentifierSchema.DOBM, DfcaSingleKeyIdentifierSchema.DOBD, DfcaSingleKeyIdentifierSchema.LN, DfcaSingleKeyIdentifierSchema.FN, DfcaSingleKeyIdentifierSchema.FI, DfcaSingleKeyIdentifierSchema.CT, DfcaSingleKeyIdentifierSchema.ST, DfcaSingleKeyIdentifierSchema.ZIP, DfcaSingleKeyIdentifierSchema.MADID, DfcaSingleKeyIdentifierSchema.COUNTRY};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

