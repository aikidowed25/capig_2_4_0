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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/audience/consumer/vos/GeneralAudienceRecordSchema;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "EXTERN_ID", "EMAIL", "PHONE", "GEN", "DOBY", "DOBM", "DOBD", "LN", "FN", "FI", "CT", "ST", "ZIP", "MADID", "COUNTRY", "signals.cloudbridge.v2.audience.jar-java17"})
public final class GeneralAudienceRecordSchema
extends Enum<GeneralAudienceRecordSchema> {
    @NotNull
    private final String value;
    public static final /* enum */ GeneralAudienceRecordSchema EXTERN_ID = new GeneralAudienceRecordSchema("EXTERN_ID");
    public static final /* enum */ GeneralAudienceRecordSchema EMAIL = new GeneralAudienceRecordSchema("EMAIL");
    public static final /* enum */ GeneralAudienceRecordSchema PHONE = new GeneralAudienceRecordSchema("PHONE");
    public static final /* enum */ GeneralAudienceRecordSchema GEN = new GeneralAudienceRecordSchema("GEN");
    public static final /* enum */ GeneralAudienceRecordSchema DOBY = new GeneralAudienceRecordSchema("DOBY");
    public static final /* enum */ GeneralAudienceRecordSchema DOBM = new GeneralAudienceRecordSchema("DOBM");
    public static final /* enum */ GeneralAudienceRecordSchema DOBD = new GeneralAudienceRecordSchema("DOBD");
    public static final /* enum */ GeneralAudienceRecordSchema LN = new GeneralAudienceRecordSchema("LN");
    public static final /* enum */ GeneralAudienceRecordSchema FN = new GeneralAudienceRecordSchema("FN");
    public static final /* enum */ GeneralAudienceRecordSchema FI = new GeneralAudienceRecordSchema("FI");
    public static final /* enum */ GeneralAudienceRecordSchema CT = new GeneralAudienceRecordSchema("CT");
    public static final /* enum */ GeneralAudienceRecordSchema ST = new GeneralAudienceRecordSchema("ST");
    public static final /* enum */ GeneralAudienceRecordSchema ZIP = new GeneralAudienceRecordSchema("ZIP");
    public static final /* enum */ GeneralAudienceRecordSchema MADID = new GeneralAudienceRecordSchema("MADID");
    public static final /* enum */ GeneralAudienceRecordSchema COUNTRY = new GeneralAudienceRecordSchema("COUNTRY");
    private static final /* synthetic */ GeneralAudienceRecordSchema[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private GeneralAudienceRecordSchema(String value) {
        this.value = value;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public static GeneralAudienceRecordSchema[] values() {
        return (GeneralAudienceRecordSchema[])$VALUES.clone();
    }

    public static GeneralAudienceRecordSchema valueOf(String value) {
        return Enum.valueOf(GeneralAudienceRecordSchema.class, value);
    }

    @NotNull
    public static EnumEntries<GeneralAudienceRecordSchema> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = generalAudienceRecordSchemaArray = new GeneralAudienceRecordSchema[]{GeneralAudienceRecordSchema.EXTERN_ID, GeneralAudienceRecordSchema.EMAIL, GeneralAudienceRecordSchema.PHONE, GeneralAudienceRecordSchema.GEN, GeneralAudienceRecordSchema.DOBY, GeneralAudienceRecordSchema.DOBM, GeneralAudienceRecordSchema.DOBD, GeneralAudienceRecordSchema.LN, GeneralAudienceRecordSchema.FN, GeneralAudienceRecordSchema.FI, GeneralAudienceRecordSchema.CT, GeneralAudienceRecordSchema.ST, GeneralAudienceRecordSchema.ZIP, GeneralAudienceRecordSchema.MADID, GeneralAudienceRecordSchema.COUNTRY};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

