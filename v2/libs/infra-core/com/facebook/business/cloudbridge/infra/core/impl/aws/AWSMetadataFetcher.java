/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.CloudMetadataFetcher
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl.aws;

import com.facebook.business.cloudbridge.infra.core.CloudMetadataFetcher;
import com.facebook.business.cloudbridge.infra.core.impl.aws.AWSMetadataFetcher;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0002\r\u000eB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001c\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002J\n\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/aws/AWSMetadataFetcher;", "Lcom/facebook/business/cloudbridge/infra/core/CloudMetadataFetcher;", "()V", "getMetadata", "", "metadataURL", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetadataIMDSv1", "Lcom/facebook/business/cloudbridge/infra/core/impl/aws/AWSMetadataFetcher$Result;", "getMetadataIMDSv2", "getMetadataImpl", "token", "getToken", "Companion", "Result", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAWSMetadataFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AWSMetadataFetcher.kt\ncom/facebook/business/cloudbridge/infra/core/impl/aws/AWSMetadataFetcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"})
public final class AWSMetadataFetcher
implements CloudMetadataFetcher {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long TIME_OUT_SEC = 3L;
    @NotNull
    private static final String AWS_EC2_LOCAL_ADDRESS = "http://169.254.169.254/latest/meta-data/";
    @NotNull
    private static final String AWS_EC2_METADATA_TOKEN_ADDRESS = "http://169.254.169.254/latest/api/token";
    private static final int HTTP_STATUS_200 = 200;
    @NotNull
    private static final String EC2_METADATA_TOKEN_TTL_HDR = "X-aws-ec2-metadata-token-ttl-seconds";
    @NotNull
    private static final String EC2_METADATA_TOKEN_TTL_SEC = "30";
    @NotNull
    private static final String EC2_METADATA_TOKEN_HDR = "X-aws-ec2-metadata-token";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    private final String getToken() {
        HttpClient client = HttpClient.newBuilder().build();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(AWS_EC2_METADATA_TOKEN_ADDRESS)).header(EC2_METADATA_TOKEN_TTL_HDR, EC2_METADATA_TOKEN_TTL_SEC).PUT(HttpRequest.BodyPublishers.noBody()).timeout(Duration.ofSeconds(3L)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        int status = response.statusCode();
        String body = response.body();
        if (status != 200) {
            logger.error((Function0)new Function0<Object>(status, body){
                final /* synthetic */ int $status;
                final /* synthetic */ String $body;
                {
                    this.$status = $status;
                    this.$body = $body;
                    super(0);
                }

                public final Object invoke() {
                    return "failed to get INMSv2 token: status=" + this.$status + ", resp=" + this.$body;
                }
            });
            return null;
        }
        return body;
    }

    private final Result getMetadataImpl(String metadataURL, String token) {
        HttpRequest.Builder builder;
        HttpClient client = HttpClient.newBuilder().build();
        HttpRequest.Builder $this$getMetadataImpl_u24lambda_u240 = builder = HttpRequest.newBuilder().uri(URI.create(AWS_EC2_LOCAL_ADDRESS + metadataURL));
        boolean bl = false;
        if (token != null) {
            $this$getMetadataImpl_u24lambda_u240.header(EC2_METADATA_TOKEN_HDR, token);
        }
        HttpRequest request = builder.timeout(Duration.ofSeconds(3L)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        int n = response.statusCode();
        String string = response.body();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"body(...)");
        return new Result(n, string);
    }

    static /* synthetic */ Result getMetadataImpl$default(AWSMetadataFetcher aWSMetadataFetcher, String string, String string2, int n, Object object) {
        if ((n & 2) != 0) {
            string2 = null;
        }
        return aWSMetadataFetcher.getMetadataImpl(string, string2);
    }

    private final Result getMetadataIMDSv1(String metadataURL) {
        return AWSMetadataFetcher.getMetadataImpl$default(this, metadataURL, null, 2, null);
    }

    private final Result getMetadataIMDSv2(String metadataURL) {
        return this.getMetadataImpl(metadataURL, this.getToken());
    }

    @Nullable
    public Object getMetadata(@NotNull String metadataURL, @NotNull Continuation<? super String> $completion) {
        Result resultIMDSv1 = this.getMetadataIMDSv1(metadataURL);
        logger.info((Function0)new Function0<Object>(resultIMDSv1){
            final /* synthetic */ Result $resultIMDSv1;
            {
                this.$resultIMDSv1 = $resultIMDSv1;
                super(0);
            }

            public final Object invoke() {
                return "getMetadata IMDSv1: status=" + this.$resultIMDSv1.getStatus();
            }
        });
        if (resultIMDSv1.getStatus() == 200) {
            return resultIMDSv1.getBody();
        }
        Result resultIMDSv2 = this.getMetadataIMDSv2(metadataURL);
        logger.info((Function0)new Function0<Object>(resultIMDSv2){
            final /* synthetic */ Result $resultIMDSv2;
            {
                this.$resultIMDSv2 = $resultIMDSv2;
                super(0);
            }

            public final Object invoke() {
                return "getMetadata IMDSv2: status=" + this.$resultIMDSv2.getStatus();
            }
        });
        return resultIMDSv2.getStatus() == 200 ? resultIMDSv2.getBody() : "";
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/aws/AWSMetadataFetcher$Companion;", "", "()V", "AWS_EC2_LOCAL_ADDRESS", "", "AWS_EC2_METADATA_TOKEN_ADDRESS", "EC2_METADATA_TOKEN_HDR", "EC2_METADATA_TOKEN_TTL_HDR", "EC2_METADATA_TOKEN_TTL_SEC", "HTTP_STATUS_200", "", "TIME_OUT_SEC", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/aws/AWSMetadataFetcher$Result;", "", "status", "", "body", "", "(ILjava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getStatus", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
    public static final class Result {
        private final int status;
        @NotNull
        private final String body;

        public Result(int status, @NotNull String body) {
            Intrinsics.checkNotNullParameter((Object)body, (String)"body");
            this.status = status;
            this.body = body;
        }

        public final int getStatus() {
            return this.status;
        }

        @NotNull
        public final String getBody() {
            return this.body;
        }

        public final int component1() {
            return this.status;
        }

        @NotNull
        public final String component2() {
            return this.body;
        }

        @NotNull
        public final Result copy(int status, @NotNull String body) {
            Intrinsics.checkNotNullParameter((Object)body, (String)"body");
            return new Result(status, body);
        }

        public static /* synthetic */ Result copy$default(Result result, int n, String string, int n2, Object object) {
            if ((n2 & 1) != 0) {
                n = result.status;
            }
            if ((n2 & 2) != 0) {
                string = result.body;
            }
            return result.copy(n, string);
        }

        @NotNull
        public String toString() {
            return "Result(status=" + this.status + ", body=" + this.body + ")";
        }

        public int hashCode() {
            int result = Integer.hashCode(this.status);
            result = result * 31 + this.body.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result)other;
            if (this.status != result.status) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.body, (Object)result.body);
        }
    }
}

