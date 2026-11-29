/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDequeIterator implements Iterator {
    private SecondaryNodeDeque field_a;
    static GzipDecompressor field_d;
    private DualLinkNode field_c;
    private DualLinkNode field_b;

    final static void reduceIntegerVector(byte param0, int param1, int[] param2) {
        int var3_int = 0;
        try {
          var3_int = DialogMessagePane.greatestCommonDivisor(param2[param1], (byte) -18, param2[param1 + 1]);
          var3_int = DialogMessagePane.greatestCommonDivisor(param2[param1 + 2], (byte) -128, var3_int);
          param2[param1] = param2[param1] / var3_int;
          param2[1 + param1] = param2[1 + param1] / var3_int;
          if (param0 != 49) {
            SecondaryNodeDequeIterator.drawUnclippedThinRectangleOutline(-112, 3, 4, -83, true, -82);
          }
          param2[2 + param1] = param2[2 + param1] / var3_int;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "wo.E(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void fillEllipse(int param0, int param1, int param2, int param3, int param4, int param5) {
        if (param4 == param2) {
          ClampTextureOperation.fillShapeCircle(param5, param4, param3, (byte) -95, param1);
          return;
        }
        if (param0 < 110) {
          SecondaryNodeDequeIterator.reopenLoginFormWithRememberedIdentifier(-31);
        }
        if (param1 - param4 < RasterBuffer.field_e) {
          ClippedEllipseRasterizer.fillClippedEllipse(param5, param1, param4, (byte) 123, param3, param2);
          return;
        }
        if (VoronoiTextureOperation.field_z < param1 + param4) {
          ClippedEllipseRasterizer.fillClippedEllipse(param5, param1, param4, (byte) 123, param3, param2);
          return;
        }
        if (Bzip2State.field_q > -param2 + param3) {
          ClippedEllipseRasterizer.fillClippedEllipse(param5, param1, param4, (byte) 123, param3, param2);
          return;
        }
        if (LevelCompletionUpdate.field_p < param3 + param2) {
          ClippedEllipseRasterizer.fillClippedEllipse(param5, param1, param4, (byte) 123, param3, param2);
          return;
        }
        NormalMapTextureOperation.fillUnclippedEllipse(param5, -1817, param4, param1, param2, param3);
    }

    public static void clearSharedGzipDecompressor(boolean param0) {
        field_d = null;
        if (!param0) {
          SecondaryNodeDequeIterator.drawUnclippedThinRectangleOutline(-30, 57, -96, -102, false, -105);
        }
    }

    public final void remove() {
        if (null == this.field_b) {
          throw new IllegalStateException();
        }
        this.field_b.unlinkSecondary(0);
        this.field_b = null;
    }

    public final boolean hasNext() {
        return this.field_a.sentinel != this.field_c;
    }

    final static void reopenLoginFormWithRememberedIdentifier(int param0) {
        if (!LocalizedTextFormatter.field_a) {
          throw new IllegalStateException();
        }
        if (null != IsaacCipher.field_m) {
          IsaacCipher.field_m.closeDialog(true);
        }
        String var1 = StripedProgressWidget.getCurrentAccountIdentifier(17241);
        TextureMetadata.field_k = new LoginPanel(var1, (String) null, true, false, false);
        DialogHostState.field_a.showDialog(MandelbrotTextureOperation.field_x, (byte) 82);
        MandelbrotTextureOperation.field_x.replaceContent(TextureMetadata.field_k, 33);
        if (param0 > 22) {
          MandelbrotTextureOperation.field_x.finishResize(0);
          return;
        }
        field_d = (GzipDecompressor) null;
        MandelbrotTextureOperation.field_x.finishResize(0);
    }

    public final Object next() {
        Object var1 = this.field_c;
        if (var1 == this.field_a.sentinel) {
          var1 = null;
          this.field_c = null;
        } else {
          this.field_c = ((DualLinkNode) (var1)).field_p;
        }
        this.field_b = (DualLinkNode) (var1);
        return var1;
    }

    final static void drawUnclippedThinRectangleOutline(int param0, int param1, int param2, int param3, boolean param4, int param5) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int var6_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int[] var7 = null;
        int var8 = 0;
        var8 = Torquing.field_u;
        try {
          incrementValue$0 = param5;
          param5++;
          IndexedSpriteLayer.fillShapeSpan(param0, (byte) -118, param1, ShapeRasterState.field_a[incrementValue$0], param3);
          if (!param4) {
            return;
          }
          incrementValue$1 = param2;
          param2--;
          IndexedSpriteLayer.fillShapeSpan(param0, (byte) -122, param1, ShapeRasterState.field_a[incrementValue$1], param3);
          for (var6_int = param5; param2 >= var6_int; var6_int++) {
            var7 = ShapeRasterState.field_a[var6_int];
            var7[param3] = param1;
            var7[param0] = param1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var6), "wo.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    SecondaryNodeDequeIterator(SecondaryNodeDeque param0) {
        this.field_b = null;
        try {
          this.field_a = param0;
          this.field_c = this.field_a.sentinel.field_p;
          this.field_b = null;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "wo.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = new GzipDecompressor();
    }
}
