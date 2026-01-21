/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.email.EmailType
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.email.SendEmailResponse
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSMTPConfig
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.Vertx
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.ext.mail.LoginOption
 *  io.vertx.ext.mail.MailAttachment
 *  io.vertx.ext.mail.MailClient
 *  io.vertx.ext.mail.MailConfig
 *  io.vertx.ext.mail.MailMessage
 *  io.vertx.ext.mail.StartTLSOptions
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.io.ByteStreamsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.email;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.email.EmailTemplateUtil;
import com.facebook.business.cloudbridge.email.EmailType;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.email.SendEmailResponse;
import com.facebook.business.cloudbridge.email.VertxSMTPEmailService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSMTPConfig;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.Vertx;
import io.vertx.core.buffer.Buffer;
import io.vertx.ext.mail.LoginOption;
import io.vertx.ext.mail.MailAttachment;
import io.vertx.ext.mail.MailClient;
import io.vertx.ext.mail.MailConfig;
import io.vertx.ext.mail.MailMessage;
import io.vertx.ext.mail.StartTLSOptions;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.io.InputStream;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0019J>\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010#R\u000e\u0010\t\u001a\u00020\nX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/email/VertxSMTPEmailService;", "Lcom/facebook/business/cloudbridge/email/SMTPEmailService;", "vertx", "Lio/vertx/core/Vertx;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lio/vertx/core/Vertx;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "CAPIG", "", "SGW", "mailClient", "Lio/vertx/ext/mail/MailClient;", "createImageAttachment", "Lio/vertx/ext/mail/MailAttachment;", "createMailClient", "smtpConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerSMTPConfig;", "getSMTPConfiguration", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSMTPSetupAndEnabled", "", "saveSMTPConfiguration", "partnerSMTPConfig", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerSMTPConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEmail", "Lcom/facebook/business/cloudbridge/email/SendEmailResponse;", "email", "emailType", "Lcom/facebook/business/cloudbridge/email/EmailType;", "partnerName", "tenantAccountName", "link", "additionalEmailText", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/email/EmailType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-email.jar-java17"})
@SourceDebugExtension(value={"SMAP\nVertxSMTPEmailService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VertxSMTPEmailService.kt\ncom/facebook/business/cloudbridge/email/VertxSMTPEmailService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1#2:159\n*E\n"})
public final class VertxSMTPEmailService
implements SMTPEmailService {
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    private MailClient mailClient;
    @NotNull
    private final String CAPIG;
    @NotNull
    private final String SGW;

    @Inject
    public VertxSMTPEmailService(@NotNull Vertx vertx, @NotNull ConfigDao configDao, @NotNull AHPConfigFeatures ahpConfigFeatures) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        this.vertx = vertx;
        this.configDao = configDao;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.CAPIG = "Conversions API Gateway";
        this.SGW = "Signals Gateway";
    }

    @Nullable
    public Object getSMTPConfiguration(@NotNull Continuation<? super PartnerSMTPConfig> $completion) {
        return this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerSMTPConfig.class), $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object saveSMTPConfiguration(@NotNull PartnerSMTPConfig var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof saveSMTPConfiguration.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ VertxSMTPEmailService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.saveSMTPConfiguration(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = partnerSMTPConfig;
                $continuation.label = 1;
                v0 = this.configDao.writeConfig((BaseConfigObject)partnerSMTPConfig, (Continuation)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                partnerSMTPConfig = (PartnerSMTPConfig)$continuation.L$1;
                this = (VertxSMTPEmailService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                this.mailClient = this.createMailClient(partnerSMTPConfig);
                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object isSMTPSetupAndEnabled(@NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isSMTPSetupAndEnabled.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ VertxSMTPEmailService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isSMTPSetupAndEnabled((Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (VertxSMTPEmailService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                partnerConfig = (PartnerConfig)v0;
                $continuation.L$0 = partnerConfig;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerSMTPConfig.class), (Continuation)$continuation);
                if (v1 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl33
            }
            case 2: {
                partnerConfig = (PartnerConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                smtpConfig = (PartnerSMTPConfig)v1;
                return Boxing.boxBoolean((boolean)(partnerConfig.getSmtpEnabled() != false && ((CharSequence)smtpConfig.getHost()).length() > 0 != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object sendEmail(@NotNull String var1_1, @NotNull EmailType var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull String var5_5, @NotNull String var6_6, @NotNull Continuation<? super SendEmailResponse> $completion) {
        if (!($completion instanceof sendEmail.1)) ** GOTO lbl-1000
        var16_8 = $completion;
        if ((var16_8.label & -2147483648) != 0) {
            var16_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                /* synthetic */ Object result;
                final /* synthetic */ VertxSMTPEmailService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.sendEmail(null, null, null, null, null, null, (Continuation<? super SendEmailResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var8_11 = this;
                $this$sendEmail_u24lambda_u240 = var8_11;
                $i$a$-runCatching-VertxSMTPEmailService$sendEmail$2 = false;
                $continuation.L$0 = email;
                $continuation.L$1 = emailType;
                $continuation.L$2 = partnerName;
                $continuation.L$3 = tenantAccountName;
                $continuation.L$4 = link;
                $continuation.L$5 = additionalEmailText;
                $continuation.L$6 = $this$sendEmail_u24lambda_u240;
                $continuation.label = 1;
                v0 = $this$sendEmail_u24lambda_u240.getSMTPConfiguration((Continuation<? super PartnerSMTPConfig>)$continuation);
                ** if (v0 != var17_10) goto lbl29
lbl28:
                // 1 sources

                return var17_10;
lbl29:
                // 1 sources

                ** GOTO lbl43
            }
            case 1: {
                $i$a$-runCatching-VertxSMTPEmailService$sendEmail$2 = false;
                $this$sendEmail_u24lambda_u240 = (VertxSMTPEmailService)$continuation.L$6;
                additionalEmailText = (String)$continuation.L$5;
                link = (String)$continuation.L$4;
                tenantAccountName = (String)$continuation.L$3;
                partnerName = (String)$continuation.L$2;
                emailType = (EmailType)$continuation.L$1;
                email = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl43:
                // 2 sources

                smtpConfig = (PartnerSMTPConfig)v0;
                $continuation.L$0 = email;
                $continuation.L$1 = emailType;
                $continuation.L$2 = partnerName;
                $continuation.L$3 = tenantAccountName;
                $continuation.L$4 = link;
                $continuation.L$5 = additionalEmailText;
                $continuation.L$6 = $this$sendEmail_u24lambda_u240;
                $continuation.L$7 = smtpConfig;
                $continuation.label = 2;
                v1 = $this$sendEmail_u24lambda_u240.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                ** if (v1 != var17_10) goto lbl56
lbl55:
                // 1 sources

                return var17_10;
lbl56:
                // 1 sources

                ** GOTO lbl71
            }
            case 2: {
                $i$a$-runCatching-VertxSMTPEmailService$sendEmail$2 = false;
                smtpConfig = (PartnerSMTPConfig)$continuation.L$7;
                $this$sendEmail_u24lambda_u240 = (VertxSMTPEmailService)$continuation.L$6;
                additionalEmailText = (String)$continuation.L$5;
                link = (String)$continuation.L$4;
                tenantAccountName = (String)$continuation.L$3;
                partnerName = (String)$continuation.L$2;
                emailType = (EmailType)$continuation.L$1;
                email = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl71:
                // 2 sources

                productName = (Boolean)v1 != false ? $this$sendEmail_u24lambda_u240.SGW : $this$sendEmail_u24lambda_u240.CAPIG;
                if (((CharSequence)smtpConfig.getHost()).length() == 0) {
                    throw new IllegalStateException("Attempted to send email, but found no valid SMTP configuration");
                }
                if ($this$sendEmail_u24lambda_u240.mailClient == null) {
                    $this$sendEmail_u24lambda_u240.mailClient = super.createMailClient(smtpConfig);
                }
                message = new MailMessage();
                if (smtpConfig.getFromDisplayName() == null) {
                    message.setFrom(smtpConfig.getFrom());
                } else {
                    message.setFrom(smtpConfig.getFromDisplayName() + " <" + smtpConfig.getFrom() + ">");
                }
                message.setSubject(EmailTemplateUtil.INSTANCE.getEmailSubject(emailType, partnerName, productName));
                message.setTo(email);
                message.setText(EmailTemplateUtil.INSTANCE.getEmailBodyText(emailType, partnerName, productName, tenantAccountName, link, additionalEmailText));
                if (Intrinsics.areEqual((Object)productName, (Object)$this$sendEmail_u24lambda_u240.SGW) && emailType == EmailType.USER_INVITATION) {
                    attachment = super.createImageAttachment();
                    message.setInlineAttachment(attachment);
                }
                message.setHtml(EmailTemplateUtil.INSTANCE.getEmailBodyHtml(var2_2, var3_3, productName, tenantAccountName, link, additionalEmailText, var1_1));
                v2 = $this$sendEmail_u24lambda_u240.mailClient;
                if (v2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException((String)"mailClient");
                    v2 = null;
                }
                var14_18 = v2.sendMail(message);
                Intrinsics.checkNotNullExpressionValue((Object)var14_18, (String)"sendMail(...)");
                $continuation.L$0 = link;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.label = 3;
                v3 = VertxCoroutineKt.coAwait((Future)var14_18, (Continuation)$continuation);
                ** if (v3 != var17_10) goto lbl113
lbl112:
                // 1 sources

                return var17_10;
lbl113:
                // 1 sources

                ** GOTO lbl121
            }
            case 3: {
                $i$a$-runCatching-VertxSMTPEmailService$sendEmail$2 = false;
                link = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl121:
                    // 2 sources

                    $this$sendEmail_u24lambda_u240 = Result.constructor-impl((Object)new SendEmailResponse(true, HttpResponseStatus.OK.code(), "", link));
                }
                catch (Throwable $i$a$-runCatching-VertxSMTPEmailService$sendEmail$2) {
                    $this$sendEmail_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-VertxSMTPEmailService$sendEmail$2));
                }
                var8_11 = $this$sendEmail_u24lambda_u240;
                v4 = Result.exceptionOrNull-impl((Object)var8_11);
                if (v4 == null) {
                    v5 = var8_11;
                } else {
                    it = v4;
                    $i$a$-getOrElse-VertxSMTPEmailService$sendEmail$3 = false;
                    v6 = HttpResponseStatus.INTERNAL_SERVER_ERROR.code();
                    v7 = it.getMessage();
                    if (v7 == null) {
                        v7 = "";
                    }
                    v5 = new SendEmailResponse(false, v6, v7, link);
                }
                return v5;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final MailClient createMailClient(PartnerSMTPConfig smtpConfig) {
        MailConfig config = new MailConfig();
        config.setHostname(smtpConfig.getHost());
        String string = smtpConfig.getPort();
        if (string != null) {
            String string2;
            String it = string2 = string;
            boolean bl = false;
            if (((CharSequence)it).length() > 0) {
                config.setPort(Integer.parseInt(it));
            }
        }
        config.setSsl(smtpConfig.getSsl());
        config.setStarttls(smtpConfig.getStarttls() ? StartTLSOptions.REQUIRED : StartTLSOptions.DISABLED);
        if (smtpConfig.getAuth()) {
            config.setLogin(LoginOption.REQUIRED);
            config.setUsername(smtpConfig.getUser());
            config.setPassword(smtpConfig.getPassword());
        } else {
            config.setLogin(LoginOption.DISABLED);
        }
        MailClient mailClient = MailClient.create((Vertx)this.vertx, (MailConfig)config);
        Intrinsics.checkNotNullExpressionValue((Object)mailClient, (String)"create(...)");
        return mailClient;
    }

    private final MailAttachment createImageAttachment() {
        InputStream imageStream = VertxSMTPEmailService.class.getResourceAsStream("/email/SGWInviteEmailGraphic.png");
        if (imageStream == null) {
            return null;
        }
        byte[] imageBytes = ByteStreamsKt.readBytes((InputStream)imageStream);
        Buffer imageBuffer = Buffer.buffer((byte[])imageBytes);
        MailAttachment attachment = MailAttachment.create();
        attachment.setContentType("image/png");
        attachment.setData(imageBuffer);
        attachment.setDisposition("inline");
        attachment.setContentId("<SGWInviteEmailGraphic@cloudbridge>");
        return attachment;
    }
}

