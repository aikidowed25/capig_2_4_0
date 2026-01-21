/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSMTPConfig
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.email;

import com.facebook.business.cloudbridge.email.EmailType;
import com.facebook.business.cloudbridge.email.SendEmailResponse;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSMTPConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\tJ@\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u0014\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/email/SMTPEmailService;", "", "getSMTPConfiguration", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerSMTPConfig;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSMTPSetupAndEnabled", "", "saveSMTPConfiguration", "partnerSMTPConfig", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerSMTPConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEmail", "Lcom/facebook/business/cloudbridge/email/SendEmailResponse;", "email", "", "emailType", "Lcom/facebook/business/cloudbridge/email/EmailType;", "partnerName", "tenantAccountName", "link", "additionalEmailText", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/email/EmailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.cb-email-api.jar-java17"})
public interface SMTPEmailService {
    @Nullable
    public Object getSMTPConfiguration(@NotNull Continuation<? super PartnerSMTPConfig> var1);

    @Nullable
    public Object saveSMTPConfiguration(@NotNull PartnerSMTPConfig var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object sendEmail(@NotNull String var1, @NotNull EmailType var2, @NotNull String var3, @NotNull String var4, @NotNull String var5, @NotNull String var6, @NotNull Continuation<? super SendEmailResponse> var7);

    @Nullable
    public Object isSMTPSetupAndEnabled(@NotNull Continuation<? super Boolean> var1);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object sendEmail$default(SMTPEmailService sMTPEmailService, String string, EmailType emailType, String string2, String string3, String string4, String string5, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendEmail");
            }
            if ((n & 0x20) != 0) {
                string5 = "";
            }
            return sMTPEmailService.sendEmail(string, emailType, string2, string3, string4, string5, (Continuation<? super SendEmailResponse>)continuation);
        }
    }
}

