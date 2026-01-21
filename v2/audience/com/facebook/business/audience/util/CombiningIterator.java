/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.jvm.internal.markers.KMappedMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.util;

import com.facebook.business.audience.util.CombineResult;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000f\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u000e\b\u0002\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u0005BI\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0010\u001a\u00020\u0011H\u0096\u0002J\u001b\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0006H\u0096\u0002J\u001f\u0010\u0013\u001a\u0004\u0018\u0001H\u0014\"\u0004\b\u0003\u0010\u0014*\b\u0012\u0004\u0012\u0002H\u00140\u0005H\u0002\u00a2\u0006\u0002\u0010\u0015R\u0012\u0010\r\u001a\u0004\u0018\u00018\u0000X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u000eR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00018\u0001X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u000eR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/audience/util/CombiningIterator;", "L", "R", "K", "", "", "Lcom/facebook/business/audience/util/CombineResult;", "leftIterator", "leftKey", "Lkotlin/Function1;", "rightIterator", "rightKey", "(Ljava/util/Iterator;Lkotlin/jvm/functions/Function1;Ljava/util/Iterator;Lkotlin/jvm/functions/Function1;)V", "l", "Ljava/lang/Object;", "r", "hasNext", "", "next", "nextOrNull", "T", "(Ljava/util/Iterator;)Ljava/lang/Object;", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCombiningIterator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CombiningIterator.kt\ncom/facebook/business/audience/util/CombiningIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,70:1\n1#2:71\n*E\n"})
public final class CombiningIterator<L, R, K extends Comparable<? super K>>
implements Iterator<CombineResult<L, R, K>>,
KMappedMarker {
    @NotNull
    private final Iterator<L> leftIterator;
    @NotNull
    private final Function1<L, K> leftKey;
    @NotNull
    private final Iterator<R> rightIterator;
    @NotNull
    private final Function1<R, K> rightKey;
    @Nullable
    private L l;
    @Nullable
    private R r;

    public CombiningIterator(@NotNull Iterator<? extends L> leftIterator, @NotNull Function1<? super L, ? extends K> leftKey, @NotNull Iterator<? extends R> rightIterator, @NotNull Function1<? super R, ? extends K> rightKey) {
        Intrinsics.checkNotNullParameter(leftIterator, (String)"leftIterator");
        Intrinsics.checkNotNullParameter(leftKey, (String)"leftKey");
        Intrinsics.checkNotNullParameter(rightIterator, (String)"rightIterator");
        Intrinsics.checkNotNullParameter(rightKey, (String)"rightKey");
        this.leftIterator = leftIterator;
        this.leftKey = leftKey;
        this.rightIterator = rightIterator;
        this.rightKey = rightKey;
        this.l = this.nextOrNull(this.leftIterator);
        this.r = this.nextOrNull(this.rightIterator);
    }

    private final <T> T nextOrNull(Iterator<? extends T> $this$nextOrNull) {
        return $this$nextOrNull.hasNext() ? (T)$this$nextOrNull.next() : null;
    }

    @Override
    public boolean hasNext() {
        return this.l != null || this.r != null;
    }

    @Override
    @NotNull
    public CombineResult<L, R, K> next() {
        Comparable comparable;
        Comparable comparable2;
        if (this.l == null && this.r == null) {
            throw new IndexOutOfBoundsException();
        }
        L l = this.l;
        if (l != null) {
            L it = l;
            boolean bl = false;
            comparable2 = (Comparable)this.leftKey.invoke(it);
        } else {
            comparable2 = null;
        }
        Comparable lKey = comparable2;
        R r = this.r;
        if (r != null) {
            R it = r;
            boolean bl = false;
            comparable = (Comparable)this.rightKey.invoke(it);
        } else {
            comparable = null;
        }
        Comparable rKey = comparable;
        if (lKey == null || rKey != null && rKey.compareTo(lKey) < 0) {
            Comparable comparable3 = rKey;
            Intrinsics.checkNotNull((Object)comparable3);
            R r2 = this.r;
            Intrinsics.checkNotNull(r2);
            CombineResult.RightOnly res = new CombineResult.RightOnly(comparable3, r2);
            this.r = this.nextOrNull(this.rightIterator);
            return res;
        }
        if (rKey == null || rKey.compareTo(lKey) > 0) {
            L l2 = this.l;
            Intrinsics.checkNotNull(l2);
            CombineResult.LeftOnly res = new CombineResult.LeftOnly(lKey, l2);
            this.l = this.nextOrNull(this.leftIterator);
            return res;
        }
        if (!Intrinsics.areEqual((Object)lKey, (Object)rKey)) {
            String string = "Failed requirement.";
            throw new IllegalArgumentException(string.toString());
        }
        L l3 = this.l;
        Intrinsics.checkNotNull(l3);
        R r3 = this.r;
        Intrinsics.checkNotNull(r3);
        CombineResult.Both<L, R, Comparable> res = new CombineResult.Both<L, R, Comparable>(rKey, l3, r3);
        this.l = this.nextOrNull(this.leftIterator);
        this.r = this.nextOrNull(this.rightIterator);
        return res;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

