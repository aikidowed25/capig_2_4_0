/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.databind.PropertyNamingStrategies$UpperSnakeCaseStrategy
 *  com.fasterxml.jackson.databind.annotation.JsonNaming
 *  com.google.gson.Gson
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.auth.credentials.AwsBasicCredentials
 *  software.amazon.awssdk.auth.credentials.AwsCredentials
 *  software.amazon.awssdk.core.ResponseInputStream
 *  software.amazon.awssdk.regions.Region
 *  software.amazon.awssdk.services.s3.S3Client
 *  software.amazon.awssdk.services.s3.S3ClientBuilder
 *  software.amazon.awssdk.services.s3.model.DeleteObjectRequest
 *  software.amazon.awssdk.services.s3.model.DeleteObjectResponse
 *  software.amazon.awssdk.services.s3.model.GetObjectRequest
 *  software.amazon.awssdk.services.s3.model.GetObjectResponse
 *  software.amazon.awssdk.services.s3.model.ListObjectsV2Request
 *  software.amazon.awssdk.services.s3.model.ListObjectsV2Request$Builder
 *  software.amazon.awssdk.services.s3.model.PutObjectRequest
 *  software.amazon.awssdk.services.s3.model.S3Exception
 *  software.amazon.awssdk.services.s3.model.S3Object
 *  software.amazon.awssdk.services.s3.model.S3Request
 *  software.amazon.awssdk.services.s3.presigner.S3Presigner
 *  software.amazon.awssdk.services.s3.presigner.S3Presigner$Builder
 *  software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest
 */
package com.facebook.business.cloudbridge.infra.core.impl.awss3;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.impl.awss3.AmazonS3Service;
import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import com.google.gson.Gson;
import java.io.InputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3ClientBuilder;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.DeleteObjectResponse;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;
import software.amazon.awssdk.services.s3.model.S3Object;
import software.amazon.awssdk.services.s3.model.S3Request;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001#B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0003H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u001e\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@\u00a2\u0006\u0002\u0010\u001aJ\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u0012\u0010\u001f\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030!H\u0096@\u00a2\u0006\u0002\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/awss3/AmazonS3Service;", "Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService;", "bucketName", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "credentials", "tenantDirectory", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Ljava/lang/String;Ljava/lang/String;)V", "getCredentials", "()Ljava/lang/String;", "s3Client", "Lsoftware/amazon/awssdk/services/s3/S3Client;", "s3Presigner", "Lsoftware/amazon/awssdk/services/s3/presigner/S3Presigner;", "getTenantDirectory", "deleteFile", "", "fileName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchFileStream", "Ljava/io/InputStream;", "generatePreSignedUploadUrl", "filePath", "expirationInMinutes", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isValidCredential", "", "s3Credentials", "Lcom/facebook/business/cloudbridge/infra/core/impl/awss3/AmazonS3Service$S3Credentials;", "isValidStorage", "listDirectory", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "S3Credentials", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class AmazonS3Service
implements CloudStorageService {
    @NotNull
    private final String bucketName;
    @NotNull
    private final CloudBridgeScopes scopes;
    @Nullable
    private final String credentials;
    @NotNull
    private final String tenantDirectory;
    @NotNull
    private final S3Client s3Client;
    @NotNull
    private final S3Presigner s3Presigner;

    public AmazonS3Service(@NotNull String bucketName, @NotNull CloudBridgeScopes scopes, @Nullable String credentials, @NotNull String tenantDirectory) {
        S3Presigner.Builder presignerBuilder;
        S3ClientBuilder builder;
        Intrinsics.checkNotNullParameter((Object)bucketName, (String)"bucketName");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)tenantDirectory, (String)"tenantDirectory");
        this.bucketName = bucketName;
        this.scopes = scopes;
        this.credentials = credentials;
        this.tenantDirectory = tenantDirectory;
        S3Credentials s3Credentials = (S3Credentials)new Gson().fromJson(this.credentials, S3Credentials.class);
        if (this.isValidStorage(s3Credentials)) {
            builder = (S3ClientBuilder)S3Client.builder().region(Region.of((String)s3Credentials.getRegion()));
            presignerBuilder = S3Presigner.builder().region(Region.of((String)s3Credentials.getRegion()));
            if (this.isValidCredential(s3Credentials)) {
                AwsBasicCredentials awsCredentials = AwsBasicCredentials.create((String)s3Credentials.getAccessKey(), (String)s3Credentials.getSecretKey());
                builder.credentialsProvider(() -> AmazonS3Service._init_$lambda$0(awsCredentials));
                presignerBuilder.credentialsProvider(() -> AmazonS3Service._init_$lambda$1(awsCredentials));
            }
        } else {
            throw new IllegalArgumentException("Could not initiate S3 Client with Invalid S3 Config");
        }
        Object object = builder.build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        this.s3Client = (S3Client)object;
        S3Presigner s3Presigner = presignerBuilder.build();
        Intrinsics.checkNotNullExpressionValue((Object)s3Presigner, (String)"build(...)");
        this.s3Presigner = s3Presigner;
    }

    public /* synthetic */ AmazonS3Service(String string, CloudBridgeScopes cloudBridgeScopes, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            string3 = "";
        }
        this(string, cloudBridgeScopes, string2, string3);
    }

    @Nullable
    public final String getCredentials() {
        return this.credentials;
    }

    @NotNull
    public String getTenantDirectory() {
        return this.tenantDirectory;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean isValidStorage(S3Credentials s3Credentials) {
        if (StringsKt.isBlank((CharSequence)this.bucketName)) return false;
        S3Credentials s3Credentials2 = s3Credentials;
        CharSequence charSequence = s3Credentials2 != null ? s3Credentials2.getRegion() : null;
        if (charSequence == null) return false;
        if (!StringsKt.isBlank((CharSequence)charSequence)) return true;
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean isValidCredential(S3Credentials s3Credentials) {
        S3Credentials s3Credentials2 = s3Credentials;
        CharSequence charSequence = s3Credentials2 != null ? s3Credentials2.getAccessKey() : null;
        if (charSequence == null) return false;
        if (StringsKt.isBlank((CharSequence)charSequence)) {
            return false;
        }
        boolean bl = false;
        if (bl) return false;
        S3Credentials s3Credentials3 = s3Credentials;
        charSequence = s3Credentials3 != null ? s3Credentials3.getSecretKey() : null;
        if (charSequence == null) return false;
        if (!StringsKt.isBlank((CharSequence)charSequence)) return true;
        return false;
    }

    @Nullable
    public Object listDirectory(@NotNull Continuation<? super List<String>> $completion) throws S3Exception {
        ListObjectsV2Request.Builder builder;
        ListObjectsV2Request.Builder $this$listDirectory_u24lambda_u242 = builder = ListObjectsV2Request.builder().bucket(this.bucketName);
        boolean bl = false;
        if (((CharSequence)this.getTenantDirectory()).length() > 0) {
            $this$listDirectory_u24lambda_u242.prefix(this.getTenantDirectory());
        }
        ListObjectsV2Request listRequest = (ListObjectsV2Request)builder.build();
        return this.scopes.runBlocking((Function0)new Function0<List<? extends String>>(this, listRequest){
            final /* synthetic */ AmazonS3Service this$0;
            final /* synthetic */ ListObjectsV2Request $listRequest;
            {
                this.this$0 = $receiver;
                this.$listRequest = $listRequest;
                super(0);
            }

            /*
             * WARNING - void declaration
             */
            public final List<String> invoke() {
                void $this$mapTo$iv$iv;
                List list = AmazonS3Service.access$getS3Client$p(this.this$0).listObjectsV2(this.$listRequest).contents();
                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"contents(...)");
                Iterable $this$map$iv = list;
                boolean $i$f$map = false;
                Iterable iterable = $this$map$iv;
                Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                boolean $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    void it;
                    S3Object s3Object = (S3Object)item$iv$iv;
                    Collection collection = destination$iv$iv;
                    boolean bl = false;
                    collection.add(it.key());
                }
                return (List)destination$iv$iv;
            }
        }, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object fetchFileStream(@NotNull String var1_1, @NotNull Continuation<? super InputStream> $completion) throws S3Exception {
        if (!($completion instanceof fetchFileStream.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AmazonS3Service this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchFileStream(null, (Continuation<? super InputStream>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = GetObjectRequest.builder().bucket(this.bucketName).key((String)fileName).build();
                Intrinsics.checkNotNullExpressionValue((Object)var4_6, (String)"build(...)");
                getObjectRequest = (GetObjectRequest)var4_6;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<ResponseInputStream<GetObjectResponse>>(this, getObjectRequest){
                    final /* synthetic */ AmazonS3Service this$0;
                    final /* synthetic */ GetObjectRequest $getObjectRequest;
                    {
                        this.this$0 = $receiver;
                        this.$getObjectRequest = $getObjectRequest;
                        super(0);
                    }

                    public final ResponseInputStream<GetObjectResponse> invoke() {
                        return AmazonS3Service.access$getS3Client$p(this.this$0).getObject(this.$getObjectRequest);
                    }
                }, (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl23
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"runBlocking(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object deleteFile(@NotNull String fileName, @NotNull Continuation<? super Unit> $completion) throws S3Exception {
        S3Request s3Request = DeleteObjectRequest.builder().bucket(this.bucketName).key(fileName).build();
        Intrinsics.checkNotNullExpressionValue((Object)s3Request, (String)"build(...)");
        DeleteObjectRequest deleteRequest = (DeleteObjectRequest)s3Request;
        Object object = this.scopes.runBlocking((Function0)new Function0<DeleteObjectResponse>(this, deleteRequest){
            final /* synthetic */ AmazonS3Service this$0;
            final /* synthetic */ DeleteObjectRequest $deleteRequest;
            {
                this.this$0 = $receiver;
                this.$deleteRequest = $deleteRequest;
                super(0);
            }

            public final DeleteObjectResponse invoke() {
                return AmazonS3Service.access$getS3Client$p(this.this$0).deleteObject(this.$deleteRequest);
            }
        }, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object generatePreSignedUploadUrl(@NotNull String var1_1, long var2_2, @NotNull Continuation<? super String> $completion) throws S3Exception {
        if (!($completion instanceof generatePreSignedUploadUrl.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AmazonS3Service this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.generatePreSignedUploadUrl(null, 0L, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                fullKey = ((CharSequence)this.getTenantDirectory()).length() > 0 != false ? this.getTenantDirectory() + (String)filePath : var1_1;
                putObjectRequest = (PutObjectRequest)PutObjectRequest.builder().bucket(this.bucketName).key(fullKey).build();
                preSignRequest = PutObjectPresignRequest.builder().signatureDuration(Duration.ofMinutes((long)expirationInMinutes)).putObjectRequest(putObjectRequest).build();
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<String>(this, preSignRequest){
                    final /* synthetic */ AmazonS3Service this$0;
                    final /* synthetic */ PutObjectPresignRequest $preSignRequest;
                    {
                        this.this$0 = $receiver;
                        this.$preSignRequest = $preSignRequest;
                        super(0);
                    }

                    public final String invoke() {
                        return AmazonS3Service.access$getS3Presigner$p(this.this$0).presignPutObject(this.$preSignRequest).url().toString();
                    }
                }, (Continuation)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"runBlocking(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final AwsCredentials _init_$lambda$0(AwsBasicCredentials $awsCredentials) {
        return (AwsCredentials)$awsCredentials;
    }

    private static final AwsCredentials _init_$lambda$1(AwsBasicCredentials $awsCredentials) {
        return (AwsCredentials)$awsCredentials;
    }

    public static final /* synthetic */ S3Client access$getS3Client$p(AmazonS3Service $this) {
        return $this.s3Client;
    }

    public static final /* synthetic */ S3Presigner access$getS3Presigner$p(AmazonS3Service $this) {
        return $this.s3Presigner;
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @JsonNaming(value=PropertyNamingStrategies.UpperSnakeCaseStrategy.class)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/awss3/AmazonS3Service$S3Credentials;", "", "region", "", "accessKey", "secretKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessKey", "()Ljava/lang/String;", "getRegion", "getSecretKey", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
    public static final class S3Credentials {
        @Nullable
        private final String region;
        @Nullable
        private final String accessKey;
        @Nullable
        private final String secretKey;

        public S3Credentials(@Nullable String region, @Nullable String accessKey, @Nullable String secretKey) {
            this.region = region;
            this.accessKey = accessKey;
            this.secretKey = secretKey;
        }

        public /* synthetic */ S3Credentials(String string, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                string = null;
            }
            if ((n & 2) != 0) {
                string2 = null;
            }
            if ((n & 4) != 0) {
                string3 = null;
            }
            this(string, string2, string3);
        }

        @Nullable
        public final String getRegion() {
            return this.region;
        }

        @Nullable
        public final String getAccessKey() {
            return this.accessKey;
        }

        @Nullable
        public final String getSecretKey() {
            return this.secretKey;
        }

        @Nullable
        public final String component1() {
            return this.region;
        }

        @Nullable
        public final String component2() {
            return this.accessKey;
        }

        @Nullable
        public final String component3() {
            return this.secretKey;
        }

        @NotNull
        public final S3Credentials copy(@Nullable String region, @Nullable String accessKey, @Nullable String secretKey) {
            return new S3Credentials(region, accessKey, secretKey);
        }

        public static /* synthetic */ S3Credentials copy$default(S3Credentials s3Credentials, String string, String string2, String string3, int n, Object object) {
            if ((n & 1) != 0) {
                string = s3Credentials.region;
            }
            if ((n & 2) != 0) {
                string2 = s3Credentials.accessKey;
            }
            if ((n & 4) != 0) {
                string3 = s3Credentials.secretKey;
            }
            return s3Credentials.copy(string, string2, string3);
        }

        @NotNull
        public String toString() {
            return "S3Credentials(region=" + this.region + ", accessKey=" + this.accessKey + ", secretKey=" + this.secretKey + ")";
        }

        public int hashCode() {
            int result = this.region == null ? 0 : this.region.hashCode();
            result = result * 31 + (this.accessKey == null ? 0 : this.accessKey.hashCode());
            result = result * 31 + (this.secretKey == null ? 0 : this.secretKey.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof S3Credentials)) {
                return false;
            }
            S3Credentials s3Credentials = (S3Credentials)other;
            if (!Intrinsics.areEqual((Object)this.region, (Object)s3Credentials.region)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.accessKey, (Object)s3Credentials.accessKey)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.secretKey, (Object)s3Credentials.secretKey);
        }

        public S3Credentials() {
            this(null, null, null, 7, null);
        }
    }
}

