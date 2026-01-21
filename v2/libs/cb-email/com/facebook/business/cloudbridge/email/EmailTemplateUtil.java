/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.email.EmailType
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.email;

import com.facebook.business.cloudbridge.email.EmailType;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J@\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004J8\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0004J\u001e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/email/EmailTemplateUtil;", "", "()V", "getEmailBodyHtml", "", "emailType", "Lcom/facebook/business/cloudbridge/email/EmailType;", "partnerName", "productName", "tenantAccountName", "link", "additionalEmailText", "email", "getEmailBodyText", "getEmailSubject", "signals.cloudbridge.v2.libs.cb-email.jar-java17"})
public final class EmailTemplateUtil {
    @NotNull
    public static final EmailTemplateUtil INSTANCE = new EmailTemplateUtil();

    private EmailTemplateUtil() {
    }

    @NotNull
    public final String getEmailSubject(@NotNull EmailType emailType, @NotNull String partnerName, @NotNull String productName) {
        Intrinsics.checkNotNullParameter((Object)emailType, (String)"emailType");
        Intrinsics.checkNotNullParameter((Object)partnerName, (String)"partnerName");
        Intrinsics.checkNotNullParameter((Object)productName, (String)"productName");
        return switch (WhenMappings.$EnumSwitchMapping$0[emailType.ordinal()]) {
            case 1 -> productName + " Invitation Email";
            case 2 -> partnerName + " has invited you to " + productName;
            case 3 -> productName + " Reset Password Link";
            case 4 -> productName + " login code";
            case 5 -> "Enhance events with additional available user data";
            case 6 -> "Enhance events with Facebook Login ID";
            case 7 -> productName + " Test Email";
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    @NotNull
    public final String getEmailBodyHtml(@NotNull EmailType emailType, @NotNull String partnerName, @NotNull String productName, @NotNull String tenantAccountName, @NotNull String link, @NotNull String additionalEmailText, @NotNull String email) {
        Intrinsics.checkNotNullParameter((Object)emailType, (String)"emailType");
        Intrinsics.checkNotNullParameter((Object)partnerName, (String)"partnerName");
        Intrinsics.checkNotNullParameter((Object)productName, (String)"productName");
        Intrinsics.checkNotNullParameter((Object)tenantAccountName, (String)"tenantAccountName");
        Intrinsics.checkNotNullParameter((Object)link, (String)"link");
        Intrinsics.checkNotNullParameter((Object)additionalEmailText, (String)"additionalEmailText");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        return switch (WhenMappings.$EnumSwitchMapping$0[emailType.ordinal()]) {
            case 1 -> {
                if (Intrinsics.areEqual((Object)productName, (Object)"Conversions API Gateway")) {
                    yield StringsKt.trimIndent((String)("\n              <p>Hello, <br/><br/></p>\n              <p>" + partnerName + " has invited you to join " + tenantAccountName + " account by " + productName + ".</p>\n              <p>" + additionalEmailText + "</p>\n              <p>Follow the invitation link below to get started.</p>\n              <p><a href=" + link + ">Accept Invitation</a></p>\n              <p>Link is valid for 24 hours.<br/><br/></p>\n              <p>Thanks,</p>\n              <p>The " + productName + " Team</p>"));
                }
                yield StringsKt.trimIndent((String)("\n              <table width='800' bgcolor='#F5F5F5' cellpadding='0' cellspacing='0' style='font-family: Roboto; height: 1021px; margin: 0 auto;'>\n              <tr><td align='center' style='padding-top: 40px;'>\n              <table width='500' bgcolor='white' cellpadding='0' cellspacing='0' style='border-radius: 16px; box-shadow: 0px 0px 5px 2px #00000026;'>\n              <tr><td align='center' style='padding: 24px 0;'>\n              <table width='452' cellpadding='0' cellspacing='0'>\n              <tr><td align='center'>\n              <img src='cid:SGWInviteEmailGraphic@cloudbridge' alt='sgw-email-graphic' width='452' height='220' style='display: block; object-fit: cover;' />\n              <h2 style='font-size: 30px; font-weight: 500; line-height: 40px; margin: 24px 0 16px 0;'>Welcome to " + productName + "!</h2>\n              </td></tr>\n              <tr><td style='font-size: 16px; font-weight: 400; line-height: 24px;'>\n              <p>Hello,<br /></p>\n              <p>You have been invited to join a " + productName + " account for " + partnerName + "</p>\n              <p>" + additionalEmailText + "</p>\n              <p>Signals Gateway is an all-in-one data solution that helps businesses maximize the value of their first-party data while maintaining control and privacy.</p>\n              <p>Accept your invitation to set up your user profile and start connecting data from any source to any destination, Meta or beyond.</p>\n              <br />\n              <table width='100%%' cellpadding='0' cellspacing='0'><tr><td align='center'>\n              <a href='" + link + "' style='text-decoration:none; color:white; display: inline-block; text-align: center; border: none; border-radius: 6px; background-color: #1677FF; width: 452px; height: 40px;font-size: 16px; line-height: 40px; text-decoration: none;'>Accept Invitation</a>\n              </td></tr></table>\n              </td></tr>\n              </table>\n              </td></tr>\n              </table>\n              <table width='500' cellpadding='0' cellspacing='0' style='font-size: 11px; font-weight: 400; line-height: 16px; padding: 24px 0px; color: gray; margin-top: 24px;'>\n              <tr><td align='center'>\n              <p>This email was sent to " + email + ". You can <a href='https://business.meta.com/?locale=en_US'>learn more</a> about advertising.</p>\n              <table width='100%%' cellpadding='0' cellspacing='0' style='border-top: 1px solid #C9CCD1; margin-top: 16px; padding-top: 20px;'>\n              <tr>\n              <td style='text-align: left;'>&#169; 2025 Signals Gateway</td>\n              <td style='text-align: right;'>\n              <a href='https://developers.facebook.com/docs/marketing-api/gateway-products/signals-gateway/' style='margin-right: 20px; color: gray; text-decoration: underline;'>Technical Requirements</a>\n              <a href='https://developers.facebook.com/docs/marketing-api/gateway-products/signals-gateway/setup' style='color: gray; text-decoration: underline;'>About Signals Gateway</a>\n              </td>\n              </tr>\n              </table>\n              </td></tr>\n              </table>\n              </td></tr>\n              </table>"));
            }
            case 2 -> StringsKt.trimIndent((String)("\n            <p>Hello, <br/><br/></p>\n            <p>An administrator from " + partnerName + " has invited you to " + tenantAccountName + "'s " + productName + " account.\n            <p>Follow the invitation link below to get started.</p>\n            <p><a href=" + link + ">Get Started</a></p>\n            <p>If you think you received this message by mistake, please contact our team.<br/><br/></p>\n            <p>Thanks,</p>\n            <p>The " + productName + " Team</p>"));
            case 3 -> StringsKt.trimIndent((String)("\n            <p>Hello, <br/><br/></p>\n            <p>" + partnerName + " has sent you the reset password link for " + tenantAccountName + " account by " + productName + ".\n            <p>Follow the reset password link</p>\n            <p><a href=" + link + ">Reset Password</a></p>\n            <p>Link is valid for 24 hours.<br/><br/></p>\n            <p>Thanks,</p>\" +\n            <p>The " + productName + " Team</p>"));
            case 4 -> StringsKt.trimIndent((String)("\n            <p>Hello, <br/><br/></p>\n            <p>" + partnerName + " has sent you the login code for your account by " + productName + ".\n            <p>Login code: " + link + " <br/></p>\n            <p>Code is valid for 10 minutes.<br/><br/></p>\n            <p>Thanks,</p>\n            <p>The " + productName + " Team</p>"));
            case 5 -> StringsKt.trimIndent((String)("\n            <p>Dear " + tenantAccountName + ", <br/><br/></p>\n            <p>Enhance events with advanced matching has been enabled on your\n            " + productName + " instance.\n            This setting enables a cookie on your website that can be\n            used to store hashed advanced matching data, and can help you attribute more\n            conversions and show your ads to people that find them relevant.</p>\n            <p> This setting is available on the <a href=" + link + ">Overview</a>\n            page in your " + productName + " account,\n            and can be disabled at any time. <br/><br/></p>\n            <p>Thanks,</p>\n            <p>The " + productName + " Team</p>"));
            case 6 -> StringsKt.trimIndent((String)("\n            <p>Dear " + tenantAccountName + ", <br/><br/></p>\" +\n            <p>Enhance events with Facebook Login ID has been enabled on your\n            " + productName + " instance.\n            This setting enables a cookie on your website that can be\n            used to store Facebook Login IDs, and can help you attribute more\n            conversions and show your ads to people that find them relevant.</p>\n            <p> This setting is available on the <a href=" + link + ">Overview</a>\n            page in your " + productName + " account,\n            and can be disabled at any time. <br/><br/></p>\n            <p>Thanks,</p>\n            <p>The " + productName + " Team</p>"));
            case 7 -> StringsKt.trimIndent((String)("\n            <p>Hello, <br/><br/></p>\n            <p>This is a test email.<br/><br/></p>\n            <p>Thanks,</p>\n            <p>The " + productName + " Team</p>"));
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    public static /* synthetic */ String getEmailBodyHtml$default(EmailTemplateUtil emailTemplateUtil, EmailType emailType, String string, String string2, String string3, String string4, String string5, String string6, int n, Object object) {
        if ((n & 0x20) != 0) {
            string5 = "";
        }
        return emailTemplateUtil.getEmailBodyHtml(emailType, string, string2, string3, string4, string5, string6);
    }

    @NotNull
    public final String getEmailBodyText(@NotNull EmailType emailType, @NotNull String partnerName, @NotNull String productName, @NotNull String tenantAccountName, @NotNull String link, @NotNull String additionalEmailText) {
        String string;
        Intrinsics.checkNotNullParameter((Object)emailType, (String)"emailType");
        Intrinsics.checkNotNullParameter((Object)partnerName, (String)"partnerName");
        Intrinsics.checkNotNullParameter((Object)productName, (String)"productName");
        Intrinsics.checkNotNullParameter((Object)tenantAccountName, (String)"tenantAccountName");
        Intrinsics.checkNotNullParameter((Object)link, (String)"link");
        Intrinsics.checkNotNullParameter((Object)additionalEmailText, (String)"additionalEmailText");
        switch (WhenMappings.$EnumSwitchMapping$0[emailType.ordinal()]) {
            case 1: {
                String string2 = "Hello, \n\n" + partnerName + " has invited you to join " + tenantAccountName + " account by " + productName + ".\n" + additionalEmailText + "\nFollow the invitation link below to get started.\nAccept Invitation: " + link + " \nLink is valid for 24 hours.\n\nThanks,\nThe " + productName + " Team\n";
                Object[] objectArray = new Object[]{};
                String string3 = String.format(string2, Arrays.copyOf(objectArray, objectArray.length));
                string = string3;
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"format(...)");
                break;
            }
            case 2: {
                String string4 = "Hello, \n\nAn administrator from " + partnerName + " has invited you to " + tenantAccountName + "'s " + productName + " account.\nFollow the invitation link below to get started.\nGet Started: " + link + " \nIf you think you received this message by mistake, please contact our team.\n\nThanks, \nThe " + productName + " Team\n";
                Object[] objectArray = new Object[]{};
                String string5 = String.format(string4, Arrays.copyOf(objectArray, objectArray.length));
                string = string5;
                Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"format(...)");
                break;
            }
            case 3: {
                String string6 = "Hello, \n\n" + partnerName + " has sent you the reset password link for " + tenantAccountName + " account by " + productName + ".\nFollow the reset password link\nReset password: " + link + " \nLink is valid for 24 hours.\n\nThanks, \nThe " + productName + " Team\n";
                Object[] objectArray = new Object[]{};
                String string7 = String.format(string6, Arrays.copyOf(objectArray, objectArray.length));
                string = string7;
                Intrinsics.checkNotNullExpressionValue((Object)string7, (String)"format(...)");
                break;
            }
            case 4: {
                String string8 = "Hello, \n\n" + partnerName + " has sent you the login code for your account by " + productName + ".\nLogin code: " + link + " \nCode is valid for 10 minutes.\n\nThanks, \nThe " + productName + " Team\n";
                Object[] objectArray = new Object[]{};
                String string9 = String.format(string8, Arrays.copyOf(objectArray, objectArray.length));
                string = string9;
                Intrinsics.checkNotNullExpressionValue((Object)string9, (String)"format(...)");
                break;
            }
            case 5: {
                String string10 = "Dear " + tenantAccountName + ", \n\nEnhance events with advanced matching has been enabled on your " + productName + " instance.This setting enables a cookie on your website that can be used to store hashed advanced matching data, and can help you attribute more conversions and show your ads to people that find them relevant.\n\nThis setting is available on the Overview page: " + link + " in your " + productName + " account, and can be disabled at any time. \n\nThanks,\nThe " + productName + " Team\n";
                Object[] objectArray = new Object[]{};
                String string11 = String.format(string10, Arrays.copyOf(objectArray, objectArray.length));
                string = string11;
                Intrinsics.checkNotNullExpressionValue((Object)string11, (String)"format(...)");
                break;
            }
            case 6: {
                String string12 = "Dear " + tenantAccountName + ", \n\nEnhance events with Facebook Login ID has been enabled on your " + productName + " instance. This setting enables a cookie on your website that can be used to store Facebook Login IDs, and can help you attribute more conversions and show your ads to people that find them relevant.\n\nThis setting is available on the Overview page: " + link + " in your " + productName + " account, and can be disabled at any time. \n\nThanks,\nThe " + productName + " Team\n";
                Object[] objectArray = new Object[]{};
                String string13 = String.format(string12, Arrays.copyOf(objectArray, objectArray.length));
                string = string13;
                Intrinsics.checkNotNullExpressionValue((Object)string13, (String)"format(...)");
                break;
            }
            case 7: {
                String string14 = "Hello, \n\nThis is a test email. \n\nThanks, \nThe " + productName + " Team\n";
                Object[] objectArray = new Object[]{};
                String string15 = String.format(string14, Arrays.copyOf(objectArray, objectArray.length));
                string = string15;
                Intrinsics.checkNotNullExpressionValue((Object)string15, (String)"format(...)");
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return string;
    }

    public static /* synthetic */ String getEmailBodyText$default(EmailTemplateUtil emailTemplateUtil, EmailType emailType, String string, String string2, String string3, String string4, String string5, int n, Object object) {
        if ((n & 0x20) != 0) {
            string5 = "";
        }
        return emailTemplateUtil.getEmailBodyText(emailType, string, string2, string3, string4, string5);
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[EmailType.values().length];
            try {
                nArray[EmailType.USER_INVITATION.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EmailType.ACCOUNT_INVITATION.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EmailType.RESET_PASSWORD.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EmailType.OTP.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EmailType.ADVANCED_MATCHING_ENABLED.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EmailType.FB_LOGIN_ID_ENABLED.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EmailType.TEST.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

