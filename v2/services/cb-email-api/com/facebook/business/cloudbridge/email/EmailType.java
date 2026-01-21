/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.email;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/email/EmailType;", "", "shorthand", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getShorthand", "()Ljava/lang/String;", "USER_INVITATION", "ACCOUNT_INVITATION", "RESET_PASSWORD", "OTP", "ADVANCED_MATCHING_ENABLED", "FB_LOGIN_ID_ENABLED", "TEST", "Companion", "signals.cloudbridge.v2.services.cb-email-api.jar-java17"})
public final class EmailType
extends Enum<EmailType> {
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String shorthand;
    public static final /* enum */ EmailType USER_INVITATION;
    public static final /* enum */ EmailType ACCOUNT_INVITATION;
    public static final /* enum */ EmailType RESET_PASSWORD;
    public static final /* enum */ EmailType OTP;
    public static final /* enum */ EmailType ADVANCED_MATCHING_ENABLED;
    public static final /* enum */ EmailType FB_LOGIN_ID_ENABLED;
    public static final /* enum */ EmailType TEST;
    private static final /* synthetic */ EmailType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private EmailType(String shorthand) {
        this.shorthand = shorthand;
    }

    @NotNull
    public final String getShorthand() {
        return this.shorthand;
    }

    public static EmailType[] values() {
        return (EmailType[])$VALUES.clone();
    }

    public static EmailType valueOf(String value) {
        return Enum.valueOf(EmailType.class, value);
    }

    @NotNull
    public static EnumEntries<EmailType> getEntries() {
        return $ENTRIES;
    }

    static {
        USER_INVITATION = new EmailType("inv");
        ACCOUNT_INVITATION = new EmailType("acc");
        RESET_PASSWORD = new EmailType("rsp");
        OTP = new EmailType("code");
        ADVANCED_MATCHING_ENABLED = new EmailType("cee");
        FB_LOGIN_ID_ENABLED = new EmailType("fblogin");
        TEST = new EmailType("test");
        $VALUES = emailTypeArray = new EmailType[]{EmailType.USER_INVITATION, EmailType.ACCOUNT_INVITATION, EmailType.RESET_PASSWORD, EmailType.OTP, EmailType.ADVANCED_MATCHING_ENABLED, EmailType.FB_LOGIN_ID_ENABLED, EmailType.TEST};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/email/EmailType$Companion;", "", "()V", "fromShorthand", "Lcom/facebook/business/cloudbridge/email/EmailType;", "emailTypeShorthand", "", "signals.cloudbridge.v2.services.cb-email-api.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nEmailType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmailType.kt\ncom/facebook/business/cloudbridge/email/EmailType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n1#2:19\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final EmailType fromShorthand(@NotNull String emailTypeShorthand) {
            EmailType emailType;
            block2: {
                Intrinsics.checkNotNullParameter((Object)emailTypeShorthand, (String)"emailTypeShorthand");
                EmailType[] emailTypeArray = EmailType.values();
                int n = emailTypeArray.length;
                for (int i = 0; i < n; ++i) {
                    EmailType emailType2;
                    EmailType emailType3 = emailType2 = emailTypeArray[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)emailType3.getShorthand(), (Object)emailTypeShorthand)) continue;
                    emailType = emailType2;
                    break block2;
                }
                emailType = null;
            }
            if (emailType == null) {
                throw new IllegalArgumentException("Unrecognized email type shorthand");
            }
            return emailType;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

