/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.automaticbackup.BackupStorageProvider
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.auth.credentials.AwsCredentialsProvider
 *  software.amazon.awssdk.auth.credentials.InstanceProfileCredentialsProvider
 *  software.amazon.awssdk.core.ResponseInputStream
 *  software.amazon.awssdk.core.sync.RequestBody
 *  software.amazon.awssdk.services.s3.S3Client
 *  software.amazon.awssdk.services.s3.S3ClientBuilder
 *  software.amazon.awssdk.services.s3.model.GetObjectRequest$Builder
 *  software.amazon.awssdk.services.s3.model.HeadObjectRequest$Builder
 *  software.amazon.awssdk.services.s3.model.HeadObjectResponse
 *  software.amazon.awssdk.services.s3.model.PutObjectRequest$Builder
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.commons.automaticbackup.BackupStorageProvider;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.InstanceProfileCredentialsProvider;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3ClientBuilder;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.HeadObjectRequest;
import software.amazon.awssdk.services.s3.model.HeadObjectResponse;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0016R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/S3Service;", "Lcom/facebook/business/cloudbridge/commons/automaticbackup/BackupStorageProvider;", "storageBucketName", "", "clusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/core/ClusterType;)V", "bucketName", "getObjectData", "Ljava/io/InputStream;", "key", "getObjectModifiedTime", "Ljava/time/LocalDateTime;", "getS3Client", "Lsoftware/amazon/awssdk/services/s3/S3Client;", "objectExist", "", "save", "", "data", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-aws.jar-java17"})
public final class S3Service
implements BackupStorageProvider {
    @NotNull
    private final String storageBucketName;
    @NotNull
    private final ClusterType clusterType;
    @NotNull
    private final String bucketName;

    public S3Service(@NotNull String storageBucketName, @NotNull ClusterType clusterType) {
        Intrinsics.checkNotNullParameter((Object)storageBucketName, (String)"storageBucketName");
        Intrinsics.checkNotNullParameter((Object)clusterType, (String)"clusterType");
        this.storageBucketName = storageBucketName;
        this.clusterType = clusterType;
        this.bucketName = this.storageBucketName;
    }

    public void save(@NotNull String key, @NotNull String data) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        S3Client s3Client = this.getS3Client();
        s3Client.putObject(arg_0 -> S3Service.save$lambda$0(this, key, arg_0), RequestBody.fromString((String)data));
    }

    @NotNull
    public LocalDateTime getObjectModifiedTime(@NotNull String key) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        S3Client s3Client = this.getS3Client();
        HeadObjectResponse objectMetadata = s3Client.headObject(arg_0 -> S3Service.getObjectModifiedTime$lambda$1(this, key, arg_0));
        LocalDateTime localDateTime = LocalDateTime.ofInstant(objectMetadata.lastModified(), ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"ofInstant(...)");
        return localDateTime;
    }

    public boolean objectExist(@NotNull String key) {
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        S3Client s3Client = this.getS3Client();
        try {
            s3Client.headObject(arg_0 -> S3Service.objectExist$lambda$2(this, key, arg_0));
            bl = true;
        }
        catch (Exception e) {
            bl = false;
        }
        return bl;
    }

    @NotNull
    public InputStream getObjectData(@NotNull String key) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        S3Client s3Client = this.getS3Client();
        ResponseInputStream responseInputStream = s3Client.getObject(arg_0 -> S3Service.getObjectData$lambda$3(this, key, arg_0));
        Intrinsics.checkNotNullExpressionValue((Object)responseInputStream, (String)"getObject(...)");
        return (InputStream)responseInputStream;
    }

    private final S3Client getS3Client() {
        S3Client s3Client;
        if (WhenMappings.$EnumSwitchMapping$0[this.clusterType.ordinal()] == 1) {
            Object object = S3Client.builder().build();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
            s3Client = (S3Client)object;
        } else {
            Object object = ((S3ClientBuilder)S3Client.builder().credentialsProvider((AwsCredentialsProvider)InstanceProfileCredentialsProvider.create())).build();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
            s3Client = (S3Client)object;
        }
        return s3Client;
    }

    private static final void save$lambda$0(S3Service this$0, String $key, PutObjectRequest.Builder builder) {
        builder.bucket(this$0.bucketName).key($key);
    }

    private static final void getObjectModifiedTime$lambda$1(S3Service this$0, String $key, HeadObjectRequest.Builder builder) {
        builder.bucket(this$0.bucketName).key($key);
    }

    private static final void objectExist$lambda$2(S3Service this$0, String $key, HeadObjectRequest.Builder builder) {
        builder.bucket(this$0.bucketName).key($key);
    }

    private static final void getObjectData$lambda$3(S3Service this$0, String $key, GetObjectRequest.Builder builder) {
        builder.bucket(this$0.bucketName).key($key);
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.AWS_APPRUNNER.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

