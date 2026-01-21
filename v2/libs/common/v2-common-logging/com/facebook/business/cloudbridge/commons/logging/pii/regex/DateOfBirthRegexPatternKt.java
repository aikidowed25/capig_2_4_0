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

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2={"DateOfBirthRegexPattern", "Lcom/facebook/business/cloudbridge/commons/logging/pii/RegexPattern;", "getDateOfBirthRegexPattern", "()Lcom/facebook/business/cloudbridge/commons/logging/pii/RegexPattern;", "signals.cloudbridge.v2.libs.common.v2-common-logging.jar-java17"})
public final class DateOfBirthRegexPatternKt {
    @NotNull
    private static final RegexPattern DateOfBirthRegexPattern = DateOfBirthRegexPatternKt::DateOfBirthRegexPattern$lambda$0;

    @NotNull
    public static final RegexPattern getDateOfBirthRegexPattern() {
        return DateOfBirthRegexPattern;
    }

    private static final String DateOfBirthRegexPattern$lambda$0() {
        return "(?i)(dob|dateofbirth|birthdate|date_of_birth)[\"]?(\\s*)[=:][\"]?(\\s*)(19|20)\\d\\d[- \\/.](0[1-9]|1[012])[- \\/.](0[1-9]|[12][0-9]|3[01])";
    }
}

