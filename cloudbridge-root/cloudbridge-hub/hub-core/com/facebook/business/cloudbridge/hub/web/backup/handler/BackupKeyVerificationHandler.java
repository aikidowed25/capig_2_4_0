/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.json.DecodeException
 *  io.vertx.ext.web.FileUpload
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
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
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.backup.handler;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import com.facebook.business.cloudbridge.hub.web.backup.handler.BackupKeyVerificationHandler;
import com.facebook.business.cloudbridge.hub.web.backup.handler.BackupKeyVerificationHandlerKt;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.json.DecodeException;
import io.vertx.ext.web.FileUpload;
import io.vertx.ext.web.RoutingContext;
import java.io.FileInputStream;
import java.util.Base64;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.inject.Inject;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0094@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/handler/BackupKeyVerificationHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "backupEncryptionService", "Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionService;", "(Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionService;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class BackupKeyVerificationHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final BackupEncryptionService backupEncryptionService;
    @NotNull
    public static final String REQUEST_ATTR_PRIVATE_KEY = "private-key";
    @NotNull
    public static final String deserializeErrorMsg = "Backup data is not able to be deserialized";

    @Inject
    public BackupKeyVerificationHandler(@NotNull BackupEncryptionService backupEncryptionService) {
        Intrinsics.checkNotNullParameter((Object)backupEncryptionService, (String)"backupEncryptionService");
        this.backupEncryptionService = backupEncryptionService;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ BackupKeyVerificationHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.handleCoro(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = ctx.fileUploads();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"fileUploads(...)");
                fileUpload = (FileUpload)CollectionsKt.first((List)v0);
                fileInputStream = new FileInputStream(fileUpload.uploadedFileName());
                key = Base64.getDecoder().decode(ctx.request().formAttributes().get("private-key"));
                v1 = fileInputStream;
                Intrinsics.checkNotNull((Object)key);
                $continuation.L$0 = ctx;
                $continuation.label = 1;
                v2 = this.backupEncryptionService.decryptBackupToByteArray(v1, key, (Continuation<? super byte[]>)$continuation);
                ** if (v2 != var8_5) goto lbl26
lbl25:
                // 1 sources

                return var8_5;
lbl26:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                ctx = (RoutingContext)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl33:
                    // 2 sources

                    ctx.response().end();
                }
                catch (BadPaddingException e) {
                    BackupKeyVerificationHandlerKt.access$getLogger$p().error((Throwable)e, (Function0)handleCoro.2.INSTANCE);
                    ctx.fail(HttpResponseStatus.BAD_REQUEST.code());
                }
                catch (IllegalArgumentException e) {
                    BackupKeyVerificationHandlerKt.access$getLogger$p().error((Throwable)e, (Function0)handleCoro.3.INSTANCE);
                    ctx.response().setStatusCode(HttpResponseStatus.UNPROCESSABLE_ENTITY.code()).end("Backup data is not able to be deserialized");
                }
                catch (DecodeException e) {
                    BackupKeyVerificationHandlerKt.access$getLogger$p().error((Throwable)e, (Function0)handleCoro.4.INSTANCE);
                    ctx.response().setStatusCode(HttpResponseStatus.UNPROCESSABLE_ENTITY.code()).end("Backup data is not able to be deserialized");
                }
                catch (Exception e) {
                    BackupKeyVerificationHandlerKt.access$getLogger$p().error((Throwable)e, (Function0)handleCoro.5.INSTANCE);
                    ctx.fail(HttpResponseStatus.INTERNAL_SERVER_ERROR.code());
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/handler/BackupKeyVerificationHandler$Companion;", "", "()V", "REQUEST_ATTR_PRIVATE_KEY", "", "deserializeErrorMsg", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

