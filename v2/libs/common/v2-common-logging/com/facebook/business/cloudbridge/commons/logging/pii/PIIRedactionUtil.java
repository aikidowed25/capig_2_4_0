/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.logging.pii;

import com.facebook.business.cloudbridge.commons.logging.pii.PIIRedactionUtil;
import com.facebook.business.cloudbridge.commons.logging.pii.RegexPattern;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.AccessTokenRegexPatternKt;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.CreditCardRegexPatternKt;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.DateOfBirthRegexPatternKt;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.EmailRegexPatternKt;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.GuidRegexPatternKt;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.IPV4RegexPatternKt;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.IPV6RegexPatternKt;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.InternationalPhoneRegexPatternKt;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.MD5RegexPatternKt;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.PasswordRegexPatternKt;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.SHA256Base64RegexPatternKt;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.SHA256RegexPatternKt;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.SHA512RegexPatternKt;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.SSNRegexPatternKt;
import com.facebook.business.cloudbridge.commons.logging.pii.regex.USPhoneRegexPatternKt;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.IntStream;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u001c\u0010\f\u001a\u00020\r2\n\u0010\u000e\u001a\u00060\u000fj\u0002`\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/commons/logging/pii/PIIRedactionUtil;", "", "maskPatterns", "", "Lcom/facebook/business/cloudbridge/commons/logging/pii/RegexPattern;", "(Ljava/util/List;)V", "aggregatedPattern", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "maskMessage", "", "message", "redactPII", "", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "matcher", "Ljava/util/regex/Matcher;", "Companion", "signals.cloudbridge.v2.libs.common.v2-common-logging.jar-java17"})
public final class PIIRedactionUtil {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final Pattern aggregatedPattern;
    @NotNull
    private static final List<RegexPattern> maskPatterns;
    @NotNull
    private static final PIIRedactionUtil defaultInstance;

    public PIIRedactionUtil(@NotNull List<? extends RegexPattern> maskPatterns) {
        Intrinsics.checkNotNullParameter(maskPatterns, (String)"maskPatterns");
        this.aggregatedPattern = Pattern.compile(CollectionsKt.joinToString$default((Iterable)maskPatterns, (CharSequence)"|", (CharSequence)"(", (CharSequence)")", (int)0, null, (Function1)aggregatedPattern.1.INSTANCE, (int)24, null), 8);
    }

    @NotNull
    public final String maskMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        StringBuilder sb = new StringBuilder(message);
        Matcher matcher = this.aggregatedPattern.matcher(sb);
        while (matcher.find()) {
            Intrinsics.checkNotNull((Object)matcher);
            this.redactPII(sb, matcher);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        return string;
    }

    private final void redactPII(StringBuilder sb, Matcher matcher) {
        IntStream.rangeClosed(1, matcher.groupCount()).forEach(arg_0 -> PIIRedactionUtil.redactPII$lambda$1(matcher, sb, arg_0));
    }

    private static final void redactPII$lambda$1$lambda$0(StringBuilder $sb, int i) {
        $sb.setCharAt(i, '*');
    }

    private static final void redactPII$lambda$1(Matcher $matcher, StringBuilder $sb, int group) {
        if ($matcher.group(group) != null) {
            IntStream.range($matcher.start(group), $matcher.end(group)).forEach(arg_0 -> PIIRedactionUtil.redactPII$lambda$1$lambda$0($sb, arg_0));
        }
    }

    static {
        Object[] objectArray = new RegexPattern[]{AccessTokenRegexPatternKt.getAccessTokenRegexPattern(), CreditCardRegexPatternKt.getCreditCardRegexPattern(), DateOfBirthRegexPatternKt.getDateOfBirthRegexPattern(), EmailRegexPatternKt.getEmailRegexPattern(), GuidRegexPatternKt.getGuidRegexPattern(), IPV4RegexPatternKt.getIPV4RegexPattern(), IPV6RegexPatternKt.getIPV6RegexPattern(), InternationalPhoneRegexPatternKt.getInternationalPhoneRegexPattern(), MD5RegexPatternKt.getMD5RegexPattern(), PasswordRegexPatternKt.getPasswordRegexPattern(), SHA256RegexPatternKt.getSHA256RegexPattern(), SHA512RegexPatternKt.getSHA512RegexPattern(), SSNRegexPatternKt.getSSNRegexPattern(), USPhoneRegexPatternKt.getUSPhoneRegexPattern(), SHA256Base64RegexPatternKt.getSHA256Base64RegexPattern()};
        maskPatterns = CollectionsKt.listOf((Object[])objectArray);
        defaultInstance = new PIIRedactionUtil(maskPatterns);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/commons/logging/pii/PIIRedactionUtil$Companion;", "", "()V", "defaultInstance", "Lcom/facebook/business/cloudbridge/commons/logging/pii/PIIRedactionUtil;", "maskPatterns", "", "Lcom/facebook/business/cloudbridge/commons/logging/pii/RegexPattern;", "maskMessage", "", "message", "signals.cloudbridge.v2.libs.common.v2-common-logging.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String maskMessage(@NotNull String message) {
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            return defaultInstance.maskMessage(message);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

