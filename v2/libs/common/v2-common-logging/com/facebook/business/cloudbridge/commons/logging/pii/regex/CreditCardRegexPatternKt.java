/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.logging.pii.regex;

import com.facebook.business.cloudbridge.commons.logging.pii.RegexPattern;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2={"CreditCardRegexPattern", "Lcom/facebook/business/cloudbridge/commons/logging/pii/RegexPattern;", "getCreditCardRegexPattern", "()Lcom/facebook/business/cloudbridge/commons/logging/pii/RegexPattern;", "signals.cloudbridge.v2.libs.common.v2-common-logging.jar-java17"})
public final class CreditCardRegexPatternKt {
    @NotNull
    private static final RegexPattern CreditCardRegexPattern = CreditCardRegexPatternKt::CreditCardRegexPattern$lambda$0;

    @NotNull
    public static final RegexPattern getCreditCardRegexPattern() {
        return CreditCardRegexPattern;
    }

    private static final String CreditCardRegexPattern$lambda$0() {
        return "(?:4\\d{12}(?:\\d{3})?|(?:5[1-5]\\d{2}|222[1-9]|22[3-9]\\d|2[3-6]\\d{2}|27[01]\\d|2720)\\d{12}|3[47]\\d{13}|5019\\d{12}|3(?:0[0-5]|[68]\\d)\\d{11}|6(?:011|5\\d{2})\\d{12}|(?:2131|1800|35\\d{3})\\d{11})";
    }
}

