/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IterableNodeHashTable implements Iterable {
    static ResourceArchive field_c;
    static long field_e;
    IntrusiveNode[] buckets;
    static int field_f;
    static int field_g;
    private IntrusiveNode field_b;
    static Sprite field_h;
    int bucketCount;

    final void put(byte param0, IntrusiveNode param1, long param2) {
        if (null != param1.previous) {
          param1.unlink(true);
        }
        IntrusiveNode var5 = this.buckets[(int)((long)(this.bucketCount - 1) & param2)];
        if (param0 < 2) {
          return;
        }
        try {
          param1.next = var5;
          param1.previous = var5.previous;
          param1.previous.next = param1;
          param1.key = param2;
          param1.next.previous = param1;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "fd.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 != 0) {
          return;
        }
        field_h = null;
    }

    final static void padSpriteToFourPixelAlignment(byte param0, Sprite param1) {
        int var7 = 0;
        int var8 = 0;
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var9 = 0;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          if ((3 & (param1.storedHeight | param1.storedWidth | param1.offsetX | param1.offsetY)) == 0) {
            return;
          }
          var2_int = (3 & param1.offsetX) + param1.storedWidth;
          var2_int = 4 - ((var2_int & 3) - var2_int);
          var3 = param1.storedHeight + (param1.offsetY & 3);
          var3 = 4 - (var3 & 3) + var3;
          var4 = new int[var2_int * var3];
          var5 = 0;
          if (param0 != -44) {
            field_h = (Sprite) null;
          }
          var6 = (3 & param1.offsetY) * var2_int + (param1.offsetX & 3);
          for (var7 = 0; param1.storedHeight > var7; var7++) {
            for (var8 = 0; param1.storedWidth > var8; var8++) {
              incrementValue$0 = var6;
              var6++;
              incrementValue$1 = var5;
              var5++;
              var4[incrementValue$0] = param1.pixels[incrementValue$1];
            }
            var6 = var6 + (var2_int - param1.storedWidth);
          }
          param1.storedHeight = var3;
          param1.storedWidth = var2_int;
          param1.offsetY = param1.offsetY & -4;
          param1.pixels = var4;
          param1.offsetX = param1.offsetX & -4;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("fd.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static void showGuestPlayConfirmation(int param0) {
        LabeledWidgetContainer.field_K.replaceContent(0, new GuestPlayConfirmationForm());
        if (param0 != -2068) {
          field_h = (Sprite) null;
        }
    }

    final static boolean contactSortsAfter(ContactEntry param0, int param1, ContactEntry param2) {
        int var3_int = 0;
        int var4 = 0;
        Sprite var5 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param1 <= 49) {
            var5 = (Sprite) null;
            IterableNodeHashTable.padSpriteToFourPixelAlignment((byte) -65, (Sprite) null);
          }
          var3_int = param0.field_ob - param2.field_ob;
          if (param0.field_mb == LinkTextRenderer.field_d) {
            var3_int -= 200;
          } else {
            if (null == param0.field_mb) {
              var3_int += 200;
            }
          }
          if (LinkTextRenderer.field_d != param2.field_mb) {
            if (null == param2.field_mb) {
              var3_int -= 200;
            }
          } else {
            var3_int += 200;
          }
          return !(var3_int <= 0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_19_0 = var3;
          stackIn_19_1 = new StringBuilder().append("fd.A(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final IntrusiveNode get(int param0, long param1) {
        IntrusiveNode var4;
        IntrusiveNode var5;
        int var6;
        ContactEntry var7;
        IntrusiveNode var5Lifetime1;
        var6 = TorChallenge.field_F ? 1 : 0;
        var4 = this.buckets[(int)(param1 & (long)(-1 + this.bucketCount))];
        if (param0 > 72) {
          this.field_b = var4.next;
          while (true) {
            if (this.field_b == var4) {
              this.field_b = null;
              return null;
            }
            if (param1 != this.field_b.key) {
              this.field_b = this.field_b.next;
              continue;
            }
            break;
          }
          var5 = this.field_b;
          this.field_b = this.field_b.next;
          return var5;
        }
        var7 = (ContactEntry) null;
        IterableNodeHashTable.contactSortsAfter((ContactEntry) null, -124, (ContactEntry) null);
        this.field_b = var4.next;
        while (true) {
          if (this.field_b == var4) {
            this.field_b = null;
            return null;
          }
          if (param1 != this.field_b.key) {
            this.field_b = this.field_b.next;
            continue;
          }
          break;
        }
        var5Lifetime1 = this.field_b;
        this.field_b = this.field_b.next;
        return var5Lifetime1;
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new NodeHashTableIterator(this));
    }

    final static void startTimedSoundLoop(byte param0) {
        PcmSample var1 = LevelSelectionAndSoundState.field_h[9];
        int var2 = MusicPatchEnvelope.field_g[9];
        var1.field_l = var1.field_k.length;
        if (param0 == -86) {
          MusicPatchPcmStream.field_p = RawPcmStream.createForPlaybackRate(var1, 100, var2);
          MusicPatchPcmStream.field_p.setLoopCount(-1);
          MusicPatchPcmStream.field_p.setLoopBounds(0, var1.field_k.length);
          OverlayLayoutState.field_a = AsyncUrlDownload.registerSoundEffectStream(MusicPatchPcmStream.field_p, 6222);
          return;
        }
    }

    private IterableNodeHashTable() throws Throwable {
        throw new Error();
    }

    static {
        field_g = 9;
    }
}
