/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SkeletalAnimationFrameSet extends DualLinkNode {
    static boolean field_y;
    private int field_w;
    static String field_s;
    static String field_u;
    static int field_x;
    SkeletalAnimationFrame[] field_t;
    private byte[][] field_v;

    public static void resetStaticState(byte param0) {
        if (param0 <= 38) {
          field_x = 64;
        }
        field_s = null;
        field_u = null;
    }

    final boolean pollAnimationFrameSet(byte param0) {
        int var6 = 0;
        int var2;
        int var3_int;
        PrimaryNodeDeque var3;
        int var4;
        PacketBuffer var6_ref_kg;
        int var7;
        PacketBuffer var8;
        int var9;
        Object var10;
        SkeletalAnimationRig var11;
        int var12;
        int var13;
        int[] var26;
        byte[] var27;
        int[] var28;
        byte[] var29;
        int var3_intLifetime1;
        int var4Lifetime1;
        var12 = Confined.field_J ? 1 : 0;
        if (this.field_t != null) {
          return true;
        }
        if (this.field_v == null) {
          if (!AnimationArchiveAndDialogResources.field_f.tryLoadGroup(this.field_w, 0)) {
            return false;
          }
          var26 = AnimationArchiveAndDialogResources.field_f.getFileIds((byte) -112, this.field_w);
          this.field_v = new byte[var26.length][];
          for (var3_int = 0; var26.length > var3_int; var3_int++) {
            this.field_v[var3_int] = AnimationArchiveAndDialogResources.field_f.getFile((byte) -2, this.field_w, var26[var3_int]);
          }
        }
        var2 = 1;
        var4 = -111 / ((-14 - param0) / 63);
        var13 = 0;
        var3_intLifetime1 = var13;
        while (var13 < this.field_v.length) {
          var27 = this.field_v[var13];
          var6_ref_kg = new PacketBuffer(var27);
          var6_ref_kg.position = 1;
          var7 = var6_ref_kg.readUnsignedShort((byte) 25);
          var2 = var2 != 0 & EndgameTunnelEffect.field_a.tryLoadFlatFile(var7, (byte) -37) ? 1 : 0;
          var13++;
        }
        if (var2 == 0) {
          return false;
        }
        var3 = new PrimaryNodeDeque();
        var4Lifetime1 = AnimationArchiveAndDialogResources.field_f.getFileCapacity(this.field_w, (byte) -121);
        this.field_t = new SkeletalAnimationFrame[var4Lifetime1];
        var28 = AnimationArchiveAndDialogResources.field_f.getFileIds((byte) -115, this.field_w);
        for (var6 = 0; var6 < var28.length; var6++) {
          var29 = this.field_v[var6];
          var8 = new PacketBuffer(var29);
          var8.position = 1;
          var9 = var8.readUnsignedShort((byte) 25);
          var10 = null;
          var11 = (SkeletalAnimationRig) (var3.beginForward(47));
          while (var11 != null) {
            if (var9 != var11.field_v) {
              var11 = (SkeletalAnimationRig) (var3.nextForward(2123));
              continue;
            }
            var10 = var11;
            break;
          }
          if (var10 == null) {
            var10 = new SkeletalAnimationRig(var9, EndgameTunnelEffect.field_a.getFlatFile(var9, (byte) 125));
            var3.addLast((IntrusiveNode) (var10), (byte) -112);
          }
          this.field_t[var28[var6]] = new SkeletalAnimationFrame(var29, (SkeletalAnimationRig) (var10));
        }
        this.field_v = (byte[][]) null;
        return true;
    }

    final static boolean isAppletStartupMarkerSet(byte param0, java.applet.Applet param1) {
        try {
          int var6 = 0;
          String var2 = null;
          String var3 = null;
          int var4 = 0;
          String[] var5 = null;
          int var7 = 0;
          int var8 = 0;
          boolean stackIn_16_0 = false;
          RuntimeException stackIn_19_0 = null;
          StringBuilder stackIn_19_1 = null;
          String stackIn_20_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2_ref = null;
          RuntimeException var2_ref2 = null;
          var8 = Confined.field_J ? 1 : 0;
          try {
            if (PacketAndLoadingSupport.field_g) {
              return true;
            }
            try {
              var2 = "tuhstatbut";
              var4 = -38 % ((18 - param0) / 56);
              var3 = (String) (JavaScriptBridge.callWithoutArguments(114, "getcookies", param1));
              var5 = SkeletalAnimationRig.splitOnCharacter(0, ';', var3);
              for (var6 = 0; var6 < var5.length; var6++) {
                var7 = var5[var6].indexOf('=');
                if (var7 >= 0 &&
                  var5[var6].substring(0, var7).trim().equals(var2)) {
                  return true;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = decompiledCaughtException;
            }
            stackIn_16_0 = (null != param1.getParameter("tuhstatbut"));
            return stackIn_16_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_19_0 = var2_ref2;
            stackIn_19_1 = new StringBuilder().append("sg.E(").append(param0).append(',');
            if (param1 == null) {
              stackIn_20_2 = "null";
            } else {
              stackIn_20_2 = "{...}";
            }
            throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void prepareRunHighscoreSubmission(byte param0) {
        if (param0 < 85) {
          field_y = true;
        }
        if (TunnelMesh.field_J == null) {
          if (HighscoresRequest.field_v.field_h <= 0) {
          } else {
            if (!ProjectedSpriteSupport.field_c) {
              TunnelMesh.field_J = new HighscoreSubmissionRequest(0, 65535, HighscoresRequest.field_v.field_B.field_yb + GameMenuOption.field_h, HighscoresRequest.field_v.field_J.field_o + ArchiveIndex.field_g, -HighscoresRequest.field_v.field_h + ArchiveLoadingStateAndAssets.field_a, SliderRenderer.field_i, new int[]{-1 + (HighscoresRequest.field_v.field_J.field_o + HighscoresRequest.field_v.field_h * 25)});
            } else {
              TunnelMesh.field_J = new HighscoreSubmissionRequest(1, 65534, GameMenuOption.field_h + HighscoresRequest.field_v.field_B.field_yb, ArchiveIndex.field_g + HighscoresRequest.field_v.field_J.field_o, -HighscoresRequest.field_v.field_h + ArchiveLoadingStateAndAssets.field_a, SliderRenderer.field_i, new int[]{HighscoresRequest.field_v.field_J.field_o + (HighscoresRequest.field_v.field_h * 25 - 1)});
            }
            if (!CachedArchiveSource.isGuestSessionActive(true)) {
              AccountAndHighscoreSubmission.queueHighscoreSubmission(TunnelMesh.field_J, -1, 3);
            }
            InteractiveWidget.field_K = true;
          }
        }
    }

    final void scaleFrameTranslations(int param0, int param1, int param2, int param3) {
        this.field_t[param2].scaleTranslationTracks(param3, param0);
        if (param1 != 61) {
          this.scaleFrameTranslations(-114, 7, -56, 63);
        }
    }

    SkeletalAnimationFrameSet(int param0) {
        this.field_w = param0;
    }

    static {
        field_u = "You can <col=FFFFFF>press any arrow key</col> to return to keyboard control.";
        field_s = "Friends can be added in multiplayer<nbsp>games";
    }
}
