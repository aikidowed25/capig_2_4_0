/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.acm.AcmClient
 *  software.amazon.awssdk.services.acm.model.AccessDeniedException
 *  software.amazon.awssdk.services.acm.model.AcmRequest
 *  software.amazon.awssdk.services.acm.model.AddTagsToCertificateRequest
 *  software.amazon.awssdk.services.acm.model.CertificateDetail
 *  software.amazon.awssdk.services.acm.model.CertificateStatus
 *  software.amazon.awssdk.services.acm.model.DeleteCertificateRequest
 *  software.amazon.awssdk.services.acm.model.DescribeCertificateRequest
 *  software.amazon.awssdk.services.acm.model.DescribeCertificateResponse
 *  software.amazon.awssdk.services.acm.model.InvalidArnException
 *  software.amazon.awssdk.services.acm.model.RequestCertificateRequest
 *  software.amazon.awssdk.services.acm.model.ResourceNotFoundException
 *  software.amazon.awssdk.services.acm.model.Tag
 *  software.amazon.awssdk.services.acm.model.ValidationMethod
 */
package com.facebook.business.cloudbridge.aws;

import com.facebook.business.cloudbridge.aws.ACMManager;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.acm.AcmClient;
import software.amazon.awssdk.services.acm.model.AccessDeniedException;
import software.amazon.awssdk.services.acm.model.AcmRequest;
import software.amazon.awssdk.services.acm.model.AddTagsToCertificateRequest;
import software.amazon.awssdk.services.acm.model.CertificateDetail;
import software.amazon.awssdk.services.acm.model.CertificateStatus;
import software.amazon.awssdk.services.acm.model.DeleteCertificateRequest;
import software.amazon.awssdk.services.acm.model.DescribeCertificateRequest;
import software.amazon.awssdk.services.acm.model.DescribeCertificateResponse;
import software.amazon.awssdk.services.acm.model.InvalidArnException;
import software.amazon.awssdk.services.acm.model.RequestCertificateRequest;
import software.amazon.awssdk.services.acm.model.ResourceNotFoundException;
import software.amazon.awssdk.services.acm.model.Tag;
import software.amazon.awssdk.services.acm.model.ValidationMethod;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000  2\u00020\u0001:\u0001 B!\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u001e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000bJ\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u001a\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u000bH\u0082@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/aws/ACMManager;", "", "acmClientCloudfront", "Lsoftware/amazon/awssdk/services/acm/AcmClient;", "acmClient", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lsoftware/amazon/awssdk/services/acm/AcmClient;Lsoftware/amazon/awssdk/services/acm/AcmClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "addTag", "", "certArn", "", "createCertificate", "domainName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCertificateInCloudfront", "createCertificateInCloudfrontWithAlternativeDomain", "alternativeDomain", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCertificate", "certificateArn", "getACMClientByCertArn", "getCertDetail", "Lsoftware/amazon/awssdk/services/acm/model/CertificateDetail;", "getCertStatus", "Lsoftware/amazon/awssdk/services/acm/model/CertificateStatus;", "getMissingACMPermissions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCertificatePresent", "", "makeRequestCertificateRequest", "Lsoftware/amazon/awssdk/services/acm/model/RequestCertificateRequest;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-aws.jar-java17"})
@SourceDebugExtension(value={"SMAP\nACMManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ACMManager.kt\ncom/facebook/business/cloudbridge/aws/ACMManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
public final class ACMManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AcmClient acmClientCloudfront;
    @NotNull
    private final AcmClient acmClient;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public ACMManager(@Named(value="cloudfront") @NotNull AcmClient acmClientCloudfront, @NotNull AcmClient acmClient, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)acmClientCloudfront, (String)"acmClientCloudfront");
        Intrinsics.checkNotNullParameter((Object)acmClient, (String)"acmClient");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.acmClientCloudfront = acmClientCloudfront;
        this.acmClient = acmClient;
        this.clusterMetadata = clusterMetadata;
    }

    @NotNull
    public final CertificateStatus getCertStatus(@NotNull String certArn) {
        Intrinsics.checkNotNullParameter((Object)certArn, (String)"certArn");
        DescribeCertificateRequest describeCertificateRequest = (DescribeCertificateRequest)DescribeCertificateRequest.builder().certificateArn(certArn).build();
        DescribeCertificateResponse describeCertificateResult = this.getACMClientByCertArn(certArn).describeCertificate(describeCertificateRequest);
        String string = describeCertificateResult.certificate().statusAsString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"statusAsString(...)");
        String statusAsString = string;
        CertificateStatus certificateStatus = CertificateStatus.fromValue((String)statusAsString);
        Intrinsics.checkNotNullExpressionValue((Object)certificateStatus, (String)"fromValue(...)");
        return certificateStatus;
    }

    @NotNull
    public final CertificateDetail getCertDetail(@NotNull String certArn) {
        Intrinsics.checkNotNullParameter((Object)certArn, (String)"certArn");
        DescribeCertificateRequest describeCertificateRequest = (DescribeCertificateRequest)DescribeCertificateRequest.builder().certificateArn(certArn).build();
        DescribeCertificateResponse describeCertificateResult = this.getACMClientByCertArn(certArn).describeCertificate(describeCertificateRequest);
        CertificateDetail certificateDetail = describeCertificateResult.certificate();
        Intrinsics.checkNotNullExpressionValue((Object)certificateDetail, (String)"certificate(...)");
        return certificateDetail;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createCertificate(@NotNull String var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof createCertificate.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ACMManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createCertificate(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                wildcardDomain = "*." + (String)domainName;
                $continuation.L$0 = this;
                $continuation.L$1 = wildcardDomain;
                $continuation.label = 1;
                v0 = this.makeRequestCertificateRequest((String)domainName, (Continuation<? super RequestCertificateRequest>)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                wildcardDomain = (String)$continuation.L$1;
                this = (ACMManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                var6_7 = new String[]{wildcardDomain};
                v1 = ((RequestCertificateRequest)v0).toBuilder().subjectAlternativeNames(var6_7).build();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"build(...)");
                requestCertificateRequest = (RequestCertificateRequest)v1;
                v2 = this.acmClient.requestCertificate(requestCertificateRequest);
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"requestCertificate(...)");
                requestCertificateResult = v2;
                v3 = requestCertificateResult.certificateArn();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"certificateArn(...)");
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createCertificateInCloudfront(@NotNull String var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof createCertificateInCloudfront.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ACMManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createCertificateInCloudfront(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.makeRequestCertificateRequest((String)domainName, (Continuation<? super RequestCertificateRequest>)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (ACMManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                requestCertificateRequest = (RequestCertificateRequest)v0;
                v1 = this.acmClientCloudfront.requestCertificate(requestCertificateRequest);
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"requestCertificate(...)");
                requestCertificateResult = v1;
                v2 = requestCertificateResult.certificateArn();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"certificateArn(...)");
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createCertificateInCloudfrontWithAlternativeDomain(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof createCertificateInCloudfrontWithAlternativeDomain.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ACMManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createCertificateInCloudfrontWithAlternativeDomain(null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = alternativeDomain;
                $continuation.label = 1;
                v0 = this.makeRequestCertificateRequest((String)domainName, (Continuation<? super RequestCertificateRequest>)$continuation);
                if (v0 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                alternativeDomain = (String)$continuation.L$1;
                this = (ACMManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                var6_7 = new String[]{alternativeDomain};
                v1 = ((RequestCertificateRequest)v0).toBuilder().subjectAlternativeNames(var6_7).build();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"build(...)");
                requestCertificateRequest = (RequestCertificateRequest)v1;
                v2 = this.acmClientCloudfront.requestCertificate(requestCertificateRequest);
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"requestCertificate(...)");
                requestCertificateResult = v2;
                v3 = requestCertificateResult.certificateArn();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"certificateArn(...)");
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object makeRequestCertificateRequest(String domainName, Continuation<? super RequestCertificateRequest> $completion) {
        Object object;
        Object object2;
        try {
            boolean bl = false;
            object2 = Result.constructor-impl((Object)this.clusterMetadata.getClusterName());
        }
        catch (Throwable throwable) {
            object2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable it = throwable;
            boolean bl = false;
            object = "";
        }
        String clusterName = (String)object;
        Tag[] tagArray = new Tag[]{Tag.builder().key("cluster_name").value(clusterName).build()};
        AcmRequest acmRequest = RequestCertificateRequest.builder().domainName(domainName).validationMethod(ValidationMethod.DNS).tags(tagArray).build();
        Intrinsics.checkNotNullExpressionValue((Object)acmRequest, (String)"build(...)");
        return acmRequest;
    }

    public final void deleteCertificate(@NotNull String certificateArn) {
        Intrinsics.checkNotNullParameter((Object)certificateArn, (String)"certificateArn");
        DeleteCertificateRequest deleteCertificateRequest = (DeleteCertificateRequest)DeleteCertificateRequest.builder().certificateArn(certificateArn).build();
        this.getACMClientByCertArn(certificateArn).deleteCertificate(deleteCertificateRequest);
    }

    public final boolean isCertificatePresent(@NotNull String certArn) {
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)certArn, (String)"certArn");
        DescribeCertificateRequest describeCertificateRequest = (DescribeCertificateRequest)DescribeCertificateRequest.builder().certificateArn(certArn).build();
        try {
            this.getACMClientByCertArn(certArn).describeCertificate(describeCertificateRequest);
            bl = true;
        }
        catch (ResourceNotFoundException e) {
            bl = false;
        }
        catch (InvalidArnException e) {
            bl = false;
        }
        catch (AccessDeniedException e) {
            bl = false;
        }
        return bl;
    }

    public final void addTag(@NotNull String certArn) {
        Intrinsics.checkNotNullParameter((Object)certArn, (String)"certArn");
        Tag[] tagArray = new Tag[]{Tag.builder().key("cluster_name").value(this.clusterMetadata.getClusterName()).build()};
        AddTagsToCertificateRequest addTagsToCertificateRequest = (AddTagsToCertificateRequest)AddTagsToCertificateRequest.builder().certificateArn(certArn).tags(tagArray).build();
        this.getACMClientByCertArn(certArn).addTagsToCertificate(addTagsToCertificateRequest);
    }

    @Nullable
    public final Object getMissingACMPermissions(@NotNull Continuation<? super String> $completion) {
        String string;
        try {
            String dummyCertArn = "arn:aws:acm:us-east-1:123456789123:certificate/a1234567-d000-123b-a123-1a234cf567e8";
            DescribeCertificateRequest describeCertificateRequest = (DescribeCertificateRequest)DescribeCertificateRequest.builder().certificateArn(dummyCertArn).build();
            this.acmClientCloudfront.describeCertificate(describeCertificateRequest);
            string = "";
        }
        catch (ResourceNotFoundException e) {
            logger.info((Function0)new Function0<Object>(e){
                final /* synthetic */ ResourceNotFoundException $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return "Certificate not found, but we have permission to check: " + this.$e.getMessage();
                }
            });
            string = "";
        }
        catch (AccessDeniedException e) {
            logger.info((Function0)new Function0<Object>(e){
                final /* synthetic */ AccessDeniedException $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return "Expected error with error message= " + this.$e.getMessage();
                }
            });
            String string2 = e.getMessage();
            string = (string2 != null ? StringsKt.contains$default((CharSequence)string2, (CharSequence)"is not authorized to perform: acm:DescribeCertificate", (boolean)false, (int)2, null) : false) ? "acm:RequestCertificate on arn:aws:acm:us-east-1:*:certificate/*,\nacm:DescribeCertificate on arn:aws:acm:us-east-1:*:certificate/*,\nacm:AddTagsToCertificate on arn:aws:acm:us-east-1:*:certificate/*\n" : "";
        }
        return string;
    }

    private final AcmClient getACMClientByCertArn(String certArn) {
        if (StringsKt.contains$default((CharSequence)certArn, (CharSequence)"us-east-1", (boolean)false, (int)2, null)) {
            return this.acmClientCloudfront;
        }
        return this.acmClient;
    }

    public static final /* synthetic */ Object access$makeRequestCertificateRequest(ACMManager $this, String domainName, Continuation $completion) {
        return $this.makeRequestCertificateRequest(domainName, (Continuation<? super RequestCertificateRequest>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/aws/ACMManager$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-aws.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

