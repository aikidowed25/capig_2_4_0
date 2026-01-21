/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.cloudfront.CloudFrontClient
 *  software.amazon.awssdk.services.cloudfront.model.AccessDeniedException
 *  software.amazon.awssdk.services.cloudfront.model.Aliases
 *  software.amazon.awssdk.services.cloudfront.model.CacheBehavior
 *  software.amazon.awssdk.services.cloudfront.model.CloudFrontException
 *  software.amazon.awssdk.services.cloudfront.model.DistributionConfig
 *  software.amazon.awssdk.services.cloudfront.model.DistributionSummary
 *  software.amazon.awssdk.services.cloudfront.model.GetDistributionConfigRequest
 *  software.amazon.awssdk.services.cloudfront.model.GetDistributionConfigResponse
 *  software.amazon.awssdk.services.cloudfront.model.GetDistributionRequest
 *  software.amazon.awssdk.services.cloudfront.model.GetDistributionResponse
 *  software.amazon.awssdk.services.cloudfront.model.ListDistributionsRequest
 *  software.amazon.awssdk.services.cloudfront.model.ListDistributionsResponse
 *  software.amazon.awssdk.services.cloudfront.model.MinimumProtocolVersion
 *  software.amazon.awssdk.services.cloudfront.model.Origin
 *  software.amazon.awssdk.services.cloudfront.model.SSLSupportMethod
 *  software.amazon.awssdk.services.cloudfront.model.UpdateDistributionRequest
 *  software.amazon.awssdk.services.cloudfront.model.UpdateDistributionResponse
 *  software.amazon.awssdk.services.cloudfront.model.ViewerCertificate
 */
package com.facebook.business.cloudbridge.aws;

import com.facebook.business.cloudbridge.aws.CloudfrontManager;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.cloudfront.CloudFrontClient;
import software.amazon.awssdk.services.cloudfront.model.AccessDeniedException;
import software.amazon.awssdk.services.cloudfront.model.Aliases;
import software.amazon.awssdk.services.cloudfront.model.CacheBehavior;
import software.amazon.awssdk.services.cloudfront.model.CloudFrontException;
import software.amazon.awssdk.services.cloudfront.model.DistributionConfig;
import software.amazon.awssdk.services.cloudfront.model.DistributionSummary;
import software.amazon.awssdk.services.cloudfront.model.GetDistributionConfigRequest;
import software.amazon.awssdk.services.cloudfront.model.GetDistributionConfigResponse;
import software.amazon.awssdk.services.cloudfront.model.GetDistributionRequest;
import software.amazon.awssdk.services.cloudfront.model.GetDistributionResponse;
import software.amazon.awssdk.services.cloudfront.model.ListDistributionsRequest;
import software.amazon.awssdk.services.cloudfront.model.ListDistributionsResponse;
import software.amazon.awssdk.services.cloudfront.model.MinimumProtocolVersion;
import software.amazon.awssdk.services.cloudfront.model.Origin;
import software.amazon.awssdk.services.cloudfront.model.SSLSupportMethod;
import software.amazon.awssdk.services.cloudfront.model.UpdateDistributionRequest;
import software.amazon.awssdk.services.cloudfront.model.UpdateDistributionResponse;
import software.amazon.awssdk.services.cloudfront.model.ViewerCertificate;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\bJ\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000eJ&\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\u0017\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/aws/CloudfrontManager;", "", "cloudFrontClient", "Lsoftware/amazon/awssdk/services/cloudfront/CloudFrontClient;", "(Lsoftware/amazon/awssdk/services/cloudfront/CloudFrontClient;)V", "associateDomainToCloudfrontInternal", "", "cloudfrontId", "", "alias", "certArn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAliasInternal", "cloudfrontID", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCloudFrontDistribution", "Lsoftware/amazon/awssdk/services/cloudfront/model/DistributionSummary;", "cloudfrontDomain", "getCloudFrontInstanceForUrl", "originUrl", "isCDNEnabledInternal", "isCloudfront1pDomainInUseInternal", "domain", "missCloudfrontPermission", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-aws.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCloudfrontManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudfrontManager.kt\ncom/facebook/business/cloudbridge/aws/CloudfrontManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,265:1\n774#2:266\n865#2,2:267\n774#2:269\n865#2,2:270\n1863#2,2:272\n*S KotlinDebug\n*F\n+ 1 CloudfrontManager.kt\ncom/facebook/business/cloudbridge/aws/CloudfrontManager\n*L\n42#1:266\n42#1:267,2\n82#1:269\n82#1:270,2\n252#1:272,2\n*E\n"})
public final class CloudfrontManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudFrontClient cloudFrontClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CloudfrontManager(@NotNull CloudFrontClient cloudFrontClient) {
        Intrinsics.checkNotNullParameter((Object)cloudFrontClient, (String)"cloudFrontClient");
        this.cloudFrontClient = cloudFrontClient;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public final Object getCloudFrontInstanceForUrl(@NotNull String originUrl, @NotNull Continuation<? super DistributionSummary> $completion) {
        try {
            Ref.ObjectRef distributions = new Ref.ObjectRef();
            distributions.element = CollectionsKt.emptyList();
            boolean isTruncated = true;
            String marker = "";
            while (isTruncated) {
                void $this$filterTo$iv$iv;
                void $this$filter$iv;
                ListDistributionsResponse result = this.cloudFrontClient.listDistributions((ListDistributionsRequest)ListDistributionsRequest.builder().marker(marker).build());
                List list = result.distributionList().items();
                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"items(...)");
                Iterable iterable = list;
                Ref.ObjectRef objectRef = distributions;
                boolean $i$f$filter = false;
                void var9_10 = $this$filter$iv;
                Collection destination$iv$iv = new ArrayList();
                boolean $i$f$filterTo = false;
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    DistributionSummary it = (DistributionSummary)element$iv$iv;
                    boolean bl = false;
                    if (!((Origin)it.origins().items().get(0)).domainName().equals(originUrl)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                objectRef.element = (List)destination$iv$iv;
                if (!((List)distributions.element).isEmpty()) break;
                Intrinsics.checkNotNullExpressionValue((Object)result.distributionList().nextMarker(), (String)"nextMarker(...)");
                Boolean bl = result.distributionList().isTruncated();
                Intrinsics.checkNotNullExpressionValue((Object)bl, (String)"isTruncated(...)");
                isTruncated = bl;
            }
            if (((List)distributions.element).isEmpty()) {
                logger.warn((Function0)getCloudFrontInstanceForUrl.3.INSTANCE);
                return null;
            }
            logger.info((Function0)new Function0<Object>((Ref.ObjectRef<List<DistributionSummary>>)distributions){
                final /* synthetic */ Ref.ObjectRef<List<DistributionSummary>> $distributions;
                {
                    this.$distributions = $distributions;
                    super(0);
                }

                public final Object invoke() {
                    return "Found " + ((List)this.$distributions.element).size() + " distributions.";
                }
            });
            return ((List)distributions.element).get(0);
        }
        catch (AccessDeniedException e) {
            logger.error((Throwable)e, (Function0)getCloudFrontInstanceForUrl.5.INSTANCE);
            return null;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public final DistributionSummary getCloudFrontDistribution(@NotNull String cloudfrontDomain) {
        Intrinsics.checkNotNullParameter((Object)cloudfrontDomain, (String)"cloudfrontDomain");
        try {
            Ref.ObjectRef distributions = new Ref.ObjectRef();
            distributions.element = CollectionsKt.emptyList();
            boolean isTruncated = true;
            String marker = "";
            while (isTruncated) {
                void $this$filterTo$iv$iv;
                void $this$filter$iv;
                ListDistributionsResponse result = this.cloudFrontClient.listDistributions((ListDistributionsRequest)ListDistributionsRequest.builder().marker(marker).build());
                List list = result.distributionList().items();
                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"items(...)");
                Iterable iterable = list;
                Ref.ObjectRef objectRef = distributions;
                boolean $i$f$filter = false;
                void var8_9 = $this$filter$iv;
                Collection destination$iv$iv = new ArrayList();
                boolean $i$f$filterTo = false;
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    DistributionSummary it = (DistributionSummary)element$iv$iv;
                    boolean bl = false;
                    if (!it.domainName().equals(cloudfrontDomain)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                objectRef.element = (List)destination$iv$iv;
                if (!((List)distributions.element).isEmpty()) break;
                Intrinsics.checkNotNullExpressionValue((Object)result.distributionList().nextMarker(), (String)"nextMarker(...)");
                Boolean bl = result.distributionList().isTruncated();
                Intrinsics.checkNotNullExpressionValue((Object)bl, (String)"isTruncated(...)");
                isTruncated = bl;
            }
            if (((List)distributions.element).isEmpty()) {
                logger.warn((Function0)new Function0<Object>(cloudfrontDomain){
                    final /* synthetic */ String $cloudfrontDomain;
                    {
                        this.$cloudfrontDomain = $cloudfrontDomain;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Did not find a cloudfront distribution. Fallback domain is " + this.$cloudfrontDomain;
                    }
                });
                return null;
            }
            logger.info((Function0)new Function0<Object>((Ref.ObjectRef<List<DistributionSummary>>)distributions){
                final /* synthetic */ Ref.ObjectRef<List<DistributionSummary>> $distributions;
                {
                    this.$distributions = $distributions;
                    super(0);
                }

                public final Object invoke() {
                    return "Found " + ((List)this.$distributions.element).size() + " distributions.";
                }
            });
            return (DistributionSummary)((List)distributions.element).get(0);
        }
        catch (AccessDeniedException e) {
            logger.error((Throwable)e, (Function0)getCloudFrontDistribution.4.INSTANCE);
            return null;
        }
    }

    @Nullable
    public final Object associateDomainToCloudfrontInternal(@NotNull String cloudfrontId, @NotNull String alias, @NotNull String certArn, @NotNull Continuation<? super Boolean> $completion) {
        try {
            GetDistributionConfigResponse distributionConfig = this.cloudFrontClient.getDistributionConfig((GetDistributionConfigRequest)GetDistributionConfigRequest.builder().id(cloudfrontId).build());
            Instant associatingBefore = Instant.now();
            ViewerCertificate certificate = (ViewerCertificate)ViewerCertificate.builder().acmCertificateArn(certArn).cloudFrontDefaultCertificate(Boxing.boxBoolean((boolean)false)).sslSupportMethod(SSLSupportMethod.SNI_ONLY).minimumProtocolVersion(MinimumProtocolVersion.TLS_V1_2_2021).build();
            String[] stringArray = new String[]{alias};
            Aliases aliases = (Aliases)Aliases.builder().quantity(Boxing.boxInt((int)1)).items(stringArray).build();
            DistributionConfig config = distributionConfig.distributionConfig();
            String etag = distributionConfig.eTag();
            UpdateDistributionRequest updateRequest = (UpdateDistributionRequest)UpdateDistributionRequest.builder().distributionConfig((DistributionConfig)config.toBuilder().viewerCertificate(certificate).aliases(aliases).build()).id(cloudfrontId).ifMatch(etag).build();
            Instant associatingAfter = this.cloudFrontClient.updateDistribution(updateRequest).distribution().lastModifiedTime();
            if (associatingAfter.isAfter(associatingBefore)) {
                return Boxing.boxBoolean((boolean)true);
            }
            logger.info((Function0)associateDomainToCloudfrontInternal.2.INSTANCE);
            return Boxing.boxBoolean((boolean)false);
        }
        catch (CloudFrontException e) {
            logger.error((Throwable)e, (Function0)new Function0<Object>(e){
                final /* synthetic */ CloudFrontException $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return "Having error in associating alias, " + this.$e.getMessage();
                }
            });
            return Boxing.boxBoolean((boolean)false);
        }
    }

    @Nullable
    public final Object deleteAliasInternal(@NotNull String cloudfrontID, @NotNull Continuation<? super Boolean> $completion) {
        try {
            boolean bl;
            Aliases aliasesList;
            GetDistributionConfigResponse distributionConfig = this.cloudFrontClient.getDistributionConfig((GetDistributionConfigRequest)GetDistributionConfigRequest.builder().id(cloudfrontID).build());
            Aliases aliases = aliasesList = distributionConfig.distributionConfig().aliases();
            if (aliases != null) {
                Integer n = aliases.quantity();
                bl = n != null && n == 0;
            } else {
                bl = false;
            }
            if (bl) {
                logger.info((Function0)deleteAliasInternal.2.INSTANCE);
                return Boxing.boxBoolean((boolean)true);
            }
            Aliases aliases2 = (Aliases)Aliases.builder().quantity(Boxing.boxInt((int)0)).items(new String[0]).build();
            DistributionConfig config = distributionConfig.distributionConfig();
            String etag = distributionConfig.eTag();
            UpdateDistributionRequest updateRequest = (UpdateDistributionRequest)UpdateDistributionRequest.builder().distributionConfig((DistributionConfig)config.toBuilder().aliases(aliases2).build()).id(cloudfrontID).ifMatch(etag).build();
            UpdateDistributionResponse updateResult = this.cloudFrontClient.updateDistribution(updateRequest);
            Integer n = updateResult.distribution().distributionConfig().aliases().quantity();
            return Boxing.boxBoolean((n != null && n == 0 ? 1 : 0) != 0);
        }
        catch (CloudFrontException e) {
            logger.error((Throwable)e, (Function0)new Function0<Object>(e){
                final /* synthetic */ CloudFrontException $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return "Having cloudfront error in deleting alias," + this.$e.getMessage();
                }
            });
            return Boxing.boxBoolean((boolean)false);
        }
        catch (Exception e) {
            logger.error((Throwable)e, (Function0)new Function0<Object>(e){
                final /* synthetic */ Exception $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return "Having unknown error in deleting alias, " + this.$e.getMessage();
                }
            });
            return Boxing.boxBoolean((boolean)false);
        }
    }

    @Nullable
    public final Object isCloudfront1pDomainInUseInternal(@NotNull String domain, @NotNull String cloudfrontID, @NotNull String certArn, @NotNull Continuation<? super Boolean> $completion) {
        GetDistributionResponse distribution = this.cloudFrontClient.getDistribution((GetDistributionRequest)GetDistributionRequest.builder().id(cloudfrontID).build());
        Aliases aliases = distribution.distribution().distributionConfig().aliases();
        String certificateArn = distribution.distribution().distributionConfig().viewerCertificate().acmCertificateArn();
        return Boxing.boxBoolean((aliases.items().contains(domain) && Intrinsics.areEqual((Object)certificateArn, (Object)certArn) ? 1 : 0) != 0);
    }

    @Nullable
    public final Object missCloudfrontPermission(@NotNull String cloudfrontID, @NotNull Continuation<? super Boolean> $completion) {
        try {
            GetDistributionConfigResponse distributionConfig = this.cloudFrontClient.getDistributionConfig((GetDistributionConfigRequest)GetDistributionConfigRequest.builder().id(cloudfrontID).build());
            DistributionConfig config = distributionConfig.distributionConfig();
            String etag = distributionConfig.eTag();
            this.cloudFrontClient.updateDistribution((UpdateDistributionRequest)UpdateDistributionRequest.builder().distributionConfig(config).id(cloudfrontID).ifMatch(etag).build());
            return Boxing.boxBoolean((boolean)false);
        }
        catch (CloudFrontException e) {
            return Boxing.boxBoolean((boolean)true);
        }
    }

    @Nullable
    public final Object isCDNEnabledInternal(@NotNull String cloudfrontDomain, @NotNull Continuation<? super Boolean> $completion) {
        try {
            DistributionSummary distributionSummary = this.getCloudFrontDistribution(cloudfrontDomain);
            Object object = distributionSummary;
            if (object != null && (object = object.cacheBehaviors()) != null && (object = object.items()) != null) {
                Iterable $this$forEach$iv = (Iterable)object;
                boolean $i$f$forEach = false;
                for (Object element$iv : $this$forEach$iv) {
                    CacheBehavior it = (CacheBehavior)element$iv;
                    boolean bl = false;
                    String string = it.pathPattern();
                    Intrinsics.checkNotNullExpressionValue((Object)string, (String)"pathPattern(...)");
                    if (!StringsKt.contains$default((CharSequence)string, (CharSequence)"*/capig-events.js", (boolean)false, (int)2, null)) {
                        String string2 = it.pathPattern();
                        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"pathPattern(...)");
                        if (!StringsKt.contains$default((CharSequence)string2, (CharSequence)"*.js", (boolean)false, (int)2, null)) continue;
                    }
                    return Boxing.boxBoolean((boolean)true);
                }
            }
            return Boxing.boxBoolean((boolean)false);
        }
        catch (CloudFrontException e) {
            logger.error((Throwable)e, (Function0)new Function0<Object>(e){
                final /* synthetic */ CloudFrontException $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return "Missing 'Cloudfront.ListDistributions' permission. Error message = " + this.$e.getMessage();
                }
            });
            return Boxing.boxBoolean((boolean)false);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/aws/CloudfrontManager$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-aws.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

