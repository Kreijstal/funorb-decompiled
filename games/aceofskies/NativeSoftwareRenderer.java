/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NativeSoftwareRenderer extends GraphicsRenderer implements NativeResource {
    private NativeSoftwareGraphicsHeap field_i;
    private boolean field_j;
    long field_nativeid;
    private IntrusiveDeque field_m;
    private NativeCanvasSurface field_d;
    private int field_e;
    private RendererTransform field_f;
    private int field_l;
    private IntrusiveNodeHashTable field_h;
    private NativeSoftwareRenderContext[] field_k;
    private int field_n;
    private boolean field_g;

    private final native void drawNativeVerticalLine(int param0, int param1, int param2, int param3, int param4);

    final native void copyPixels(int x, int y, int width, int height, int[] pixels, int offset, int stride);

    private final native void initializeNativeToolkit(TextureProvider param0, int param1, int param2);

    public NativeSoftwareRenderer(java.awt.Canvas param0, TextureProvider param1, int param2, int param3) {
        super(param1);
        this.field_j = false;
        this.field_nativeid = 0L;
        this.field_m = new IntrusiveDeque();
        this.field_l = 4096;
        this.field_e = 4096;
        this.field_h = new IntrusiveNodeHashTable(4);
        this.field_g = false;
        try {
          if (!GzipInflater.loadClientNativeLibrary("sw3d", (byte) -16)) {
            throw new RuntimeException("");
          }
          NativeResourceDisposer.retainRenderer(false);
          this.initializeNativeToolkit(this.field_a, 0, 0);
          AccountServiceResult.retainRasterPalettes(false, 0, true);
          this.field_g = true;
          NativeTransform3D discarded$1 = new NativeTransform3D();
          this.setRendererTransform(new NativeTransform3D());
          this.createRenderContexts(1);
          this.bindContextToCurrentThread(0);
          if (param0 != null) {
            this.prepareCanvasSurface(param0, param2, param3);
            this.bindCanvasSurface(param0);
          }
          return;
        } catch (java.lang.Throwable decompiledCaughtParameter0) {
          Throwable decompiledCaughtException = decompiledCaughtParameter0;
          Throwable var5 = decompiledCaughtException;
          this.clearRendererSlotInUse(-9);
          throw new RuntimeException();
        }
    }

    final void bindSpriteTarget(RenderSprite param0, boolean param1) {
        this.bindNativeFramebuffer(((NativeSoftwareRenderSprite) (param0)).field_nativeid, 0L);
    }

    final void drawLine(int x1, int y1, int x2, int y2, int argb, int blendMode) {
        this.drawNativeLine(x1, y1, x2, y2, argb, blendMode);
    }

    private final void bindContextToCurrentThread(int param0) {
        this.field_k[param0].activateForCurrentThread();
    }

    private final native void bindNativeFramebuffer(long param0, long param1);

    final void bindFramebuffer(Framebuffer param0) {
        NativeSoftwareFramebuffer var2 = (NativeSoftwareFramebuffer) (param0);
        this.bindNativeFramebuffer(var2.field_a.field_nativeid, var2.field_b.field_nativeid);
    }

    final native int[] getProjectionParameters();

    final void releaseRendererResources() {
        if (this.field_j) {
          return;
        }
        this.field_k = null;
        this.field_d = null;
        this.field_i = null;
        this.field_h.clearFromBucket(0);
        NativeSoftwareGraphicsHeap var1 = (NativeSoftwareGraphicsHeap) (this.field_m.first(268435455));
        while (var1 != null) {
          var1.onToolkitDispose();
          var1 = (NativeSoftwareGraphicsHeap) (this.field_m.next((byte) 103));
        }
        this.field_m.clear(268435455);
        this.disposeNativeToolkit();
        if (this.field_g) {
          RendererBitmapFont.releaseRasterPaletteReferences(24, true, false);
          this.field_g = false;
        }
        this.collectGarbage();
        NativeResourceDisposer.releaseRenderer(false);
        this.field_j = true;
    }

    final native void getClip(int[] bounds);

    private final native void uploadNativeTexturePixels(short param0, int[] param1, short param2, int param3, byte param4, byte param5, int param6, boolean param7, byte param8, byte param9, byte param10, byte param11, boolean param12, boolean param13, boolean param14, boolean param15, boolean param16, byte param17, boolean param18, boolean param19, int param20);

    private final void setRendererTransform(RendererTransform param0) {
        this.field_f = param0;
        this.setNativeTransform(((NativeTransform3D) (param0)).field_nativeid);
    }

    final void restoreDefaultFramebuffer() {
        this.bindCanvasSurface(this.field_d.field_i);
    }

    final native int getNearClipDistance();

    private final native void registerNativeTextureMetadata(short param0, short param1, int param2, byte param3, byte param4, int param5, boolean param6, byte param7, byte param8, byte param9, byte param10, boolean param11, boolean param12, boolean param13, boolean param14, boolean param15, byte param16, boolean param17, boolean param18, int param19);

    final native void setDepthRange(int param0, int param1);

    final native void setProjectionParameters(int param0, int param1, int param2, int param3);

    private final boolean uploadTextureMetadata(short param0) {
        Object var2 = null;
        Throwable var4 = null;
        Throwable decompiledCaughtException = null;
        Object var2_ref = this;
        synchronized (var2_ref) {
          TextureMaterialDefinition var3 = this.field_a.getTextureMetadata(false, (int) param0);
          if (var3 == null) {
            return false;
          }
          this.registerNativeTextureMetadata(param0, var3.field_t, var3.field_q, var3.field_c, var3.field_s, var3.field_h, var3.field_o, var3.field_r, var3.field_b, var3.field_n, var3.field_j, var3.field_f, var3.field_a, var3.field_p, var3.field_d, var3.field_l, var3.field_k, var3.field_i, var3.field_m, var3.field_e);
        }
        return true;
    }

    final RenderSprite createSprite(SpriteData data, boolean preferIndexed) {
        NativeSoftwareRenderSprite var3 = new NativeSoftwareRenderSprite(this, data.palette, data.indices, data.alpha, 0, data.width, data.width, data.height);
        ((RenderSprite) ((Object) var3)).setSpriteInsets(data.padLeft, data.padTop, data.padRight, data.padBottom);
        return (RenderSprite) ((Object) var3);
    }

    private final void prepareCanvasSurface(java.awt.Canvas param0, int param1, int param2) {
        try {
          NativeCanvasSurface var4 = (NativeCanvasSurface) (this.field_h.findByKey((byte) 106, (long)param0.hashCode()));
          if (var4 == null) {
            try {
              Class var7 = Class.forName("java.awt.Canvas");
              java.lang.reflect.Method var6 = var7.getMethod("setIgnoreRepaint", new Class[]{Boolean.TYPE});
              var6.invoke((Object) (param0), new Object[]{Boolean.TRUE});
            } catch (Exception exception) {
            }
            var4 = new NativeCanvasSurface(this, param0, param1, param2);
            this.field_h.put(-125, (long)param0.hashCode(), var4);
          } else if (var4.field_h != param1 ||
            var4.field_g != param2) {
            var4.attachCanvas(param0, param1, param2);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void advanceRendererTime(int param0) {
        NativeResourceDisposer.drainQueue((byte) 117);
        this.updateNativeTime(param0);
        NativeSoftwareGraphicsHeap var2 = (NativeSoftwareGraphicsHeap) (this.field_m.first(268435455));
        while (var2 != null) {
          var2.onToolkitTimeUpdate();
          var2 = (NativeSoftwareGraphicsHeap) (this.field_m.next((byte) 103));
        }
    }

    private final native void disposeNativeToolkit();

    final boolean supportsGraphicsHeaps() {
        return true;
    }

    public final native void dispose(boolean param0);

    final RenderSprite createArgbSprite(int[] pixels, int offset, int stride, int width, int height, boolean param5) {
        return (RenderSprite) ((Object) new NativeSoftwareRenderSprite(this, pixels, offset, stride, width, height, false));
    }

    private final void bindCanvasSurface(java.awt.Canvas param0) {
        if (param0 != null) {
          NativeCanvasSurface var2 = (NativeCanvasSurface) (this.field_h.findByKey((byte) 106, (long)param0.hashCode()));
          this.field_d = var2;
          this.bindNativeCanvasSurface(var2);
        } else {
          this.field_d = null;
          this.bindNativeCanvasSurface((NativeCanvasSurface) null);
        }
    }

    private final native void useNativeHeap(GraphicsMemoryHeap param0);

    final native void setClip(int left, int top, int right, int bottom);

    private final void createRenderContexts(int param0) {
        this.field_n = param0;
        this.field_k = new NativeSoftwareRenderContext[this.field_n];
        for (int var2 = 0; var2 < this.field_n; var2++) {
          this.field_k[var2] = new NativeSoftwareRenderContext(this, this.field_e, this.field_l);
        }
    }

    final native void fillRect(int x, int y, int width, int height, int argb, int blendMode);

    private final native void updateNativeTime(int param0);

    final GraphicsMemoryHeap createGraphicsHeap(int param0) {
        NativeSoftwareGraphicsHeap var2 = new NativeSoftwareGraphicsHeap(this, param0);
        this.field_m.addLast(119, var2);
        return (GraphicsMemoryHeap) ((Object) var2);
    }

    private final boolean loadAndUploadTexture(short param0) {
        Object var2 = null;
        int[] var4 = null;
        Throwable var5 = null;
        Throwable decompiledCaughtException = null;
        Object var2_ref = this.field_a;
        synchronized (var2_ref) {
          if (!this.field_a.isTextureReady((int) param0, -3804)) {
            return false;
          }
          TextureMaterialDefinition var3 = this.field_a.getTextureMetadata(false, (int) param0);
          if (var3 == null) {
            return false;
          }
          if (var3.field_q == 2) {
            var4 = this.field_a.loadPixels((int) param0, -10805, 128, true, 0.699999988079071f, 128);
          } else {
            var4 = this.field_a.loadPixels(128, (int) param0, (byte) -18, true, 128, 0.699999988079071f);
          }
          this.uploadNativeTexturePixels(param0, var4, var3.field_t, var3.field_q, var3.field_c, var3.field_s, var3.field_h, var3.field_o, var3.field_r, var3.field_b, var3.field_n, var3.field_j, var3.field_f, var3.field_a, var3.field_p, var3.field_d, var3.field_l, var3.field_k, var3.field_i, var3.field_m, var3.field_e);
        }
        return true;
    }

    final void copyFrontBufferToBack() {
    }

    private final Object createNativeResourceHandle() {
        return new NativeResourceHandle(this);
    }

    final boolean supportsFloatingPointTextures() {
        return false;
    }

    final RendererBitmapFont createFont(BitmapFontMetrics metrics, SpriteData[] glyphSprites, boolean param2) {
        int[] var4 = new int[glyphSprites.length];
        int[] var5 = new int[glyphSprites.length];
        boolean var6 = false;
        for (int var7 = 0; var7 < glyphSprites.length; var7++) {
          var4[var7] = glyphSprites[var7].width;
          var5[var7] = glyphSprites[var7].height;
          if (glyphSprites[var7].alpha != null) {
            var6 = true;
          }
        }
        if (!param2) {
          if (!var6) {
            return (RendererBitmapFont) ((Object) new NativePalettedBitmapFont(this, this.field_i, metrics, glyphSprites, (RenderSprite[]) null));
          }
          throw new IllegalArgumentException("Cannot specify alpha with non-mono font unless someone writes it");
        }
        if (!var6) {
          return (RendererBitmapFont) ((Object) new NativeMonochromeBitmapFont(this, this.field_i, metrics, glyphSprites, (RenderSprite[]) null));
        }
        throw new IllegalArgumentException("Cannot specify alpha with non-mono font unless someone writes it");
    }

    final native void intersectClip(int left, int top, int right, int bottom);

    final void selectGraphicsHeap(GraphicsMemoryHeap param0) {
        this.field_i = (NativeSoftwareGraphicsHeap) (param0);
        this.useNativeHeap(param0);
    }

    final void drawRectOutline(int x, int y, int width, int height, int argb, int blendMode) {
        this.drawHorizontalLine(x, y, width, argb, blendMode);
        this.drawHorizontalLine(x, y + height - 1, width, argb, blendMode);
        this.drawNativeVerticalLine(x, y + 1, height - 1, argb, blendMode);
        this.drawNativeVerticalLine(x + width - 1, y + 1, height - 1, argb, blendMode);
    }

    private final void collectGarbage() {
        System.gc();
        System.runFinalization();
        NativeResourceDisposer.drainQueue((byte) -69);
    }

    final Framebuffer createFramebuffer(ColorBuffer param0, DepthBuffer param1) {
        return (Framebuffer) ((Object) new NativeSoftwareFramebuffer(this, (NativeSoftwareRenderSprite) (param0), (NativeSoftwareDepthBuffer) (param1)));
    }

    private final native void setNativeTransform(long param0);

    final native void drawHorizontalLine(int x, int y, int length, int argb, int blendMode);

    private final native void drawNativeLine(int param0, int param1, int param2, int param3, int param4, int param5);

    final DepthBuffer createDepthBuffer(int param0, int param1) {
        return (DepthBuffer) ((Object) new NativeSoftwareDepthBuffer(param0, param1));
    }

    protected final synchronized void finalize() {
        this.clearRendererSlotInUse(-9);
        if (this.field_nativeid != 0L) {
          NativeResourceDisposer.disposeOrEnqueue((NativeResource) (this), -111);
        }
    }

    private final native void bindNativeCanvasSurface(NativeCanvasSurface param0);

    final native int getFarClipDistance();

    final void presentFrameAt(int param0, int param1) throws FramePresentationException {
        if (this.field_d == null) {
          throw new IllegalStateException("off");
        }
        this.field_d.present(param0, param1);
    }

    static {
        Math.max(Math.max(104, 20), 24573);
    }
}
