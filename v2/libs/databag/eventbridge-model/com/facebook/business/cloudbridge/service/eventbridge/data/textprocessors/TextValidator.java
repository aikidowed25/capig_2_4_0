/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function1
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0010\u0006R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextValidator;", "", "check", "Lkotlin/Function1;", "", "", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "getCheck", "()Lkotlin/jvm/functions/Function1;", "NON_EMPTY", "VALID_EMAIL", "GENDER", "DATE_YYYYMMDD", "NON_EMPTY_DIGITS", "TWO_LETTER_COUNTRY_CODE", "NO_OP", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
public final class TextValidator
extends Enum<TextValidator> {
    @NotNull
    private final Function1<String, Boolean> check;
    public static final /* enum */ TextValidator NON_EMPTY = new TextValidator((Function1<? super String, Boolean>)((Function1)1.INSTANCE));
    public static final /* enum */ TextValidator VALID_EMAIL = new TextValidator((Function1<? super String, Boolean>)((Function1)2.INSTANCE));
    public static final /* enum */ TextValidator GENDER = new TextValidator((Function1<? super String, Boolean>)((Function1)3.INSTANCE));
    public static final /* enum */ TextValidator DATE_YYYYMMDD = new TextValidator((Function1<? super String, Boolean>)((Function1)4.INSTANCE));
    public static final /* enum */ TextValidator NON_EMPTY_DIGITS = new TextValidator((Function1<? super String, Boolean>)((Function1)5.INSTANCE));
    public static final /* enum */ TextValidator TWO_LETTER_COUNTRY_CODE = new TextValidator((Function1<? super String, Boolean>)((Function1)6.INSTANCE));
    public static final /* enum */ TextValidator NO_OP = new TextValidator((Function1<? super String, Boolean>)((Function1)7.INSTANCE));
    private static final /* synthetic */ TextValidator[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private TextValidator(Function1<? super String, Boolean> check) {
        this.check = check;
    }

    @NotNull
    public final Function1<String, Boolean> getCheck() {
        return this.check;
    }

    public static TextValidator[] values() {
        return (TextValidator[])$VALUES.clone();
    }

    public static TextValidator valueOf(String value) {
        return Enum.valueOf(TextValidator.class, value);
    }

    @NotNull
    public static EnumEntries<TextValidator> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = textValidatorArray = new TextValidator[]{TextValidator.NON_EMPTY, TextValidator.VALID_EMAIL, TextValidator.GENDER, TextValidator.DATE_YYYYMMDD, TextValidator.NON_EMPTY_DIGITS, TextValidator.TWO_LETTER_COUNTRY_CODE, TextValidator.NO_OP};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

