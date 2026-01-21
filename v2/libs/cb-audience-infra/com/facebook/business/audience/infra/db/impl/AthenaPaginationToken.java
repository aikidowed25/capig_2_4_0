/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra.db.impl;

import com.facebook.business.audience.infra.db.impl.AthenaPaginationToken;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005B\u000f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\u0006\u0010\b\u001a\u00020\u0003J\b\u0010\t\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\n\u001a\u00020\u0003J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/audience/infra/db/impl/AthenaPaginationToken;", "", "queryExecutionId", "", "pageToken", "(Ljava/lang/String;Ljava/lang/String;)V", "paginationToken", "(Ljava/lang/String;)V", "get", "getPageToken", "getQueryExecutionId", "getToken", "Companion", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAthenaPaginationToken.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AthenaPaginationToken.kt\ncom/facebook/business/audience/infra/db/impl/AthenaPaginationToken\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
public final class AthenaPaginationToken {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String queryExecutionId;
    @Nullable
    private final String pageToken;
    @NotNull
    private final String paginationToken;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public AthenaPaginationToken(@NotNull String queryExecutionId, @Nullable String pageToken) {
        Intrinsics.checkNotNullParameter((Object)queryExecutionId, (String)"queryExecutionId");
        this.queryExecutionId = queryExecutionId;
        this.pageToken = pageToken;
        String string = pageToken;
        if (string == null) {
            string = "";
        }
        this.paginationToken = queryExecutionId + "   " + string;
    }

    /*
     * WARNING - void declaration
     */
    public AthenaPaginationToken(@NotNull String paginationToken) {
        Intrinsics.checkNotNullParameter((Object)paginationToken, (String)"paginationToken");
        this.paginationToken = paginationToken;
        try {
            void it;
            Object object = new String[]{"   "};
            List parts = StringsKt.split$default((CharSequence)paginationToken, (String[])object, (boolean)false, (int)2, (int)2, null);
            if (parts.size() != 2) {
                throw new IllegalArgumentException("Invalid pagination token format: " + paginationToken);
            }
            this.queryExecutionId = (String)parts.get(0);
            object = parts.get(1);
            String string = (String)object;
            AthenaPaginationToken athenaPaginationToken = this;
            boolean bl = false;
            boolean bl2 = ((CharSequence)it).length() > 0;
            athenaPaginationToken.pageToken = (String)(bl2 ? object : null);
        }
        catch (Exception e) {
            throw new IllegalArgumentException("Invalid pagination token: " + paginationToken, e);
        }
    }

    @NotNull
    public final String get() {
        return this.paginationToken;
    }

    @NotNull
    public final String getToken(@NotNull String queryExecutionId, @Nullable String pageToken) {
        Intrinsics.checkNotNullParameter((Object)queryExecutionId, (String)"queryExecutionId");
        String string = pageToken;
        if (string == null) {
            string = "";
        }
        return queryExecutionId + "   " + string;
    }

    @NotNull
    public final String getQueryExecutionId() {
        return this.queryExecutionId;
    }

    @Nullable
    public final String getPageToken() {
        return this.pageToken;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/audience/infra/db/impl/AthenaPaginationToken$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

