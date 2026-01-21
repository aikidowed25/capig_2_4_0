/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreenerAllowlistWrapper;", "Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;", "delegate", "headerAllowlist", "", "", "(Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;Ljava/util/Set;)V", "isHeaderRestricted", "", "header", "isHostRestricted", "host", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
@SourceDebugExtension(value={"SMAP\nWebRequestScreenerAllowlistWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebRequestScreenerAllowlistWrapper.kt\ncom/facebook/business/cloudbridge/commons/web/WebRequestScreenerAllowlistWrapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,21:1\n1557#2:22\n1628#2,3:23\n*S KotlinDebug\n*F\n+ 1 WebRequestScreenerAllowlistWrapper.kt\ncom/facebook/business/cloudbridge/commons/web/WebRequestScreenerAllowlistWrapper\n*L\n7#1:22\n7#1:23,3\n*E\n"})
public final class WebRequestScreenerAllowlistWrapper
implements WebRequestScreener {
    @NotNull
    private final WebRequestScreener delegate;
    @NotNull
    private final Set<String> headerAllowlist;

    /*
     * WARNING - void declaration
     */
    public WebRequestScreenerAllowlistWrapper(@NotNull WebRequestScreener delegate, @NotNull Set<String> headerAllowlist) {
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Intrinsics.checkNotNullParameter((Object)delegate, (String)"delegate");
        Intrinsics.checkNotNullParameter(headerAllowlist, (String)"headerAllowlist");
        this.delegate = delegate;
        Iterable iterable = headerAllowlist;
        WebRequestScreenerAllowlistWrapper webRequestScreenerAllowlistWrapper = this;
        boolean $i$f$map = false;
        void var5_6 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            String string = (String)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            String string2 = it.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
            collection.add(string2);
        }
        webRequestScreenerAllowlistWrapper.headerAllowlist = CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
    }

    @Override
    public boolean isHeaderRestricted(@NotNull String header) {
        Intrinsics.checkNotNullParameter((Object)header, (String)"header");
        String string = header.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toLowerCase(...)");
        return this.headerAllowlist.contains(string) ? false : this.delegate.isHeaderRestricted(header);
    }

    @Override
    public boolean isHostRestricted(@NotNull String host) {
        Intrinsics.checkNotNullParameter((Object)host, (String)"host");
        return this.delegate.isHostRestricted(host);
    }
}

