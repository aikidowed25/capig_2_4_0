/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudfrontCertificateConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.cloudfront.CloudFrontClient
 *  software.amazon.awssdk.services.cloudfront.model.AccessDeniedException
 *  software.amazon.awssdk.services.cloudfront.model.DistributionSummary
 *  software.amazon.awssdk.services.cloudfront.model.ListDistributionsRequest
 *  software.amazon.awssdk.services.cloudfront.model.ListDistributionsResponse
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.CloudfrontManager;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudfrontCertificateConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.cloudfront.CloudFrontClient;
import software.amazon.awssdk.services.cloudfront.model.AccessDeniedException;
import software.amazon.awssdk.services.cloudfront.model.DistributionSummary;
import software.amazon.awssdk.services.cloudfront.model.ListDistributionsRequest;
import software.amazon.awssdk.services.cloudfront.model.ListDistributionsResponse;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/CloudfrontManager;", "", "amazonCloudFront", "Lsoftware/amazon/awssdk/services/cloudfront/CloudFrontClient;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lsoftware/amazon/awssdk/services/cloudfront/CloudFrontClient;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "associateDomainToCloudfront", "", "alias", "", "cloudfrontDomain", "certArn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bindCloudfrontID", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCloudFrontDistribution", "Lsoftware/amazon/awssdk/services/cloudfront/model/DistributionSummary;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCloudfrontManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudfrontManager.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/aws/CloudfrontManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n774#2:179\n865#2,2:180\n*S KotlinDebug\n*F\n+ 1 CloudfrontManager.kt\ncom/facebook/business/cloudbridge/hub/k8s/certificates/aws/CloudfrontManager\n*L\n51#1:179\n51#1:180,2\n*E\n"})
public final class CloudfrontManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudFrontClient amazonCloudFront;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CloudfrontManager(@NotNull CloudFrontClient amazonCloudFront, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)amazonCloudFront, (String)"amazonCloudFront");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.amazonCloudFront = amazonCloudFront;
        this.configDao = configDao;
    }

    /*
     * WARNING - void declaration
     */
    private final DistributionSummary getCloudFrontDistribution(String cloudfrontDomain) {
        try {
            Ref.ObjectRef distributions = new Ref.ObjectRef();
            distributions.element = CollectionsKt.emptyList();
            boolean isTruncated = true;
            String marker = "";
            while (isTruncated) {
                void $this$filterTo$iv$iv;
                void $this$filter$iv;
                ListDistributionsResponse result2;
                ListDistributionsRequest request = (ListDistributionsRequest)ListDistributionsRequest.builder().marker(marker).build();
                Intrinsics.checkNotNullExpressionValue((Object)this.amazonCloudFront.listDistributions(request), (String)"listDistributions(...)");
                List list = result2.distributionList().items();
                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"items(...)");
                Iterable iterable = list;
                Ref.ObjectRef objectRef = distributions;
                boolean $i$f$filter = false;
                void var9_10 = $this$filter$iv;
                Collection destination$iv$iv = new ArrayList();
                boolean $i$f$filterTo = false;
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    DistributionSummary distribution = (DistributionSummary)element$iv$iv;
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)distribution.domainName(), (Object)cloudfrontDomain)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                objectRef.element = (List)destination$iv$iv;
                if (!((List)distributions.element).isEmpty()) break;
                Intrinsics.checkNotNullExpressionValue((Object)result2.distributionList().nextMarker(), (String)"nextMarker(...)");
                Boolean bl = result2.distributionList().isTruncated();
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

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object bindCloudfrontID(@NotNull String var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof bindCloudfrontID.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CloudfrontManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.bindCloudfrontID(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = cloudfrontDomain;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                cloudfrontDomain = (String)$continuation.L$1;
                this = (CloudfrontManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((var4_7 = (CharSequence)(cloudfrontID = ((CloudfrontCertificateConfig)v0).getCloudfrontID())) == null || var4_7.length() == 0)) {
                    return cloudfrontID;
                }
                v1 = distributionSummary = this.getCloudFrontDistribution(cloudfrontDomain);
                v2 = v1 != null ? v1.id() : null;
                if (v2 == null) {
                    v2 = "";
                }
                id = v2;
                $continuation.L$0 = id;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v3 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Function1)new Function1<CloudfrontCertificateConfig, CloudfrontCertificateConfig>(id){
                    final /* synthetic */ String $id;
                    {
                        this.$id = $id;
                        super(1);
                    }

                    public final CloudfrontCertificateConfig invoke(CloudfrontCertificateConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CloudfrontCertificateConfig.copy$default((CloudfrontCertificateConfig)it, null, (String)this.$id, null, null, (long)0L, (long)0L, null, (boolean)false, (int)253, null);
                    }
                }, (Continuation)$continuation);
                if (v3 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl42
            }
            case 2: {
                id = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl42:
                // 2 sources

                return id;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Object associateDomainToCloudfront(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super Boolean> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [10[CASE], 5[SWITCH]], but top level block is 4[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/aws/CloudfrontManager$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

