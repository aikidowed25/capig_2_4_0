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

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2={"InternationalPhoneRegexPattern", "Lcom/facebook/business/cloudbridge/commons/logging/pii/RegexPattern;", "getInternationalPhoneRegexPattern", "()Lcom/facebook/business/cloudbridge/commons/logging/pii/RegexPattern;", "signals.cloudbridge.v2.libs.common.v2-common-logging.jar-java17"})
public final class InternationalPhoneRegexPatternKt {
    @NotNull
    private static final RegexPattern InternationalPhoneRegexPattern = InternationalPhoneRegexPatternKt::InternationalPhoneRegexPattern$lambda$0;

    @NotNull
    public static final RegexPattern getInternationalPhoneRegexPattern() {
        return InternationalPhoneRegexPattern;
    }

    private static final String InternationalPhoneRegexPattern$lambda$0() {
        return "(\\+[17](?: |\\-)?|\\+[1-9]\\d{0,2}(?: |\\-)?|\\+1-\\d{3}(?: |\\-)?)(0\\d|\\([0-9]{3}\\)|[1-9]{0,3})(?:((?: |\\-)[0-9]{2}){4}|((?:[0-9]{2}){4})|((?: |\\-)[0-9]{3}(?: |\\-)[0-9]{4})|([0-9]{7}))";
    }
}

