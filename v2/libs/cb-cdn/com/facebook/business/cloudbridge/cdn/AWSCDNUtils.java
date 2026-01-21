/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cdn.CDNInvalidationResult
 *  com.facebook.business.cloudbridge.cdn.CDNInvalidationStatus
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.services.cloudfront.CloudFrontClient
 *  software.amazon.awssdk.services.cloudfront.model.CreateInvalidationRequest
 *  software.amazon.awssdk.services.cloudfront.model.CreateInvalidationResponse
 *  software.amazon.awssdk.services.cloudfront.model.DistributionSummary
 *  software.amazon.awssdk.services.cloudfront.model.Invalidation
 *  software.amazon.awssdk.services.cloudfront.model.InvalidationBatch
 *  software.amazon.awssdk.services.cloudfront.model.ListDistributionsRequest
 *  software.amazon.awssdk.services.cloudfront.model.ListDistributionsResponse
 *  software.amazon.awssdk.services.cloudfront.model.Paths
 */
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.cdn.AWSCDNUtils;
import com.facebook.business.cloudbridge.cdn.CDNInvalidationResult;
import com.facebook.business.cloudbridge.cdn.CDNInvalidationStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.services.cloudfront.CloudFrontClient;
import software.amazon.awssdk.services.cloudfront.model.CreateInvalidationRequest;
import software.amazon.awssdk.services.cloudfront.model.CreateInvalidationResponse;
import software.amazon.awssdk.services.cloudfront.model.DistributionSummary;
import software.amazon.awssdk.services.cloudfront.model.Invalidation;
import software.amazon.awssdk.services.cloudfront.model.InvalidationBatch;
import software.amazon.awssdk.services.cloudfront.model.ListDistributionsRequest;
import software.amazon.awssdk.services.cloudfront.model.ListDistributionsResponse;
import software.amazon.awssdk.services.cloudfront.model.Paths;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/cdn/AWSCDNUtils;", "", "cloudFrontClient", "Lsoftware/amazon/awssdk/services/cloudfront/CloudFrontClient;", "(Lsoftware/amazon/awssdk/services/cloudfront/CloudFrontClient;)V", "awsInvalidateCDN", "Lcom/facebook/business/cloudbridge/cdn/CDNInvalidationResult;", "cloudfrontDomain", "", "getDistributionId", "Companion", "signals.cloudbridge.v2.libs.cb-cdn.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAWSCDNUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AWSCDNUtils.kt\ncom/facebook/business/cloudbridge/cdn/AWSCDNUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n774#2:65\n865#2,2:66\n*S KotlinDebug\n*F\n+ 1 AWSCDNUtils.kt\ncom/facebook/business/cloudbridge/cdn/AWSCDNUtils\n*L\n57#1:65\n57#1:66,2\n*E\n"})
public final class AWSCDNUtils {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudFrontClient cloudFrontClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AWSCDNUtils(@NotNull CloudFrontClient cloudFrontClient) {
        Intrinsics.checkNotNullParameter((Object)cloudFrontClient, (String)"cloudFrontClient");
        this.cloudFrontClient = cloudFrontClient;
    }

    @NotNull
    public final CDNInvalidationResult awsInvalidateCDN(@NotNull String cloudfrontDomain) {
        Object object;
        Object $this$awsInvalidateCDN_u24lambda_u240;
        Intrinsics.checkNotNullParameter((Object)cloudfrontDomain, (String)"cloudfrontDomain");
        String string = this.getDistributionId(cloudfrontDomain);
        if (string == null) {
            return new CDNInvalidationResult(CDNInvalidationStatus.FAIL, "Cloudfront distributionId is null");
        }
        String distributionId = string;
        String[] stringArray = new String[]{"/*"};
        Paths paths = (Paths)Paths.builder().quantity(Integer.valueOf(1)).items(stringArray).build();
        InvalidationBatch invalidationBatch = (InvalidationBatch)InvalidationBatch.builder().paths(paths).callerReference(String.valueOf(System.currentTimeMillis())).build();
        CreateInvalidationRequest invalidationRequest = (CreateInvalidationRequest)CreateInvalidationRequest.builder().distributionId(distributionId).invalidationBatch(invalidationBatch).build();
        Object object2 = this;
        try {
            $this$awsInvalidateCDN_u24lambda_u240 = object2;
            boolean bl = false;
            CreateInvalidationResponse invalidationResponse = ((AWSCDNUtils)$this$awsInvalidateCDN_u24lambda_u240).cloudFrontClient.createInvalidation(invalidationRequest);
            logger.debug((Function0)new Function0<Object>(invalidationResponse){
                final /* synthetic */ CreateInvalidationResponse $invalidationResponse;
                {
                    this.$invalidationResponse = $invalidationResponse;
                    super(0);
                }

                public final Object invoke() {
                    Invalidation invalidation = this.$invalidationResponse.invalidation();
                    return "AWS Cloudfront CDN invalidationID: " + (invalidation != null ? invalidation.id() : null);
                }
            });
            $this$awsInvalidateCDN_u24lambda_u240 = Result.constructor-impl((Object)new CDNInvalidationResult(CDNInvalidationStatus.SUCCESS, null, 2, null));
        }
        catch (Throwable bl) {
            $this$awsInvalidateCDN_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$awsInvalidateCDN_u24lambda_u240;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable exception = throwable;
            boolean bl = false;
            logger.error(exception, (Function0)awsInvalidateCDN.2.1.INSTANCE);
            object = new CDNInvalidationResult(CDNInvalidationStatus.FAIL, exception.toString());
        }
        return (CDNInvalidationResult)object;
    }

    /*
     * WARNING - void declaration
     */
    private final String getDistributionId(String cloudfrontDomain) {
        Boolean bl;
        String marker = "";
        do {
            void $this$filterTo$iv$iv;
            ListDistributionsResponse result = this.cloudFrontClient.listDistributions((ListDistributionsRequest)ListDistributionsRequest.builder().marker(marker).build());
            List list = result.distributionList().items();
            Intrinsics.checkNotNullExpressionValue((Object)list, (String)"items(...)");
            Iterable $this$filter$iv = list;
            boolean $i$f$filter = false;
            Iterable iterable = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                DistributionSummary it = (DistributionSummary)element$iv$iv;
                boolean bl2 = false;
                if (!Intrinsics.areEqual((Object)it.domainName(), (Object)cloudfrontDomain)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List distributions = (List)destination$iv$iv;
            if (!((Collection)distributions).isEmpty()) {
                return ((DistributionSummary)distributions.get(0)).id();
            }
            Intrinsics.checkNotNullExpressionValue((Object)result.distributionList().nextMarker(), (String)"nextMarker(...)");
            bl = result.distributionList().isTruncated();
            Intrinsics.checkNotNullExpressionValue((Object)bl, (String)"isTruncated(...)");
        } while (bl.booleanValue());
        return null;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cdn/AWSCDNUtils$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-cdn.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

