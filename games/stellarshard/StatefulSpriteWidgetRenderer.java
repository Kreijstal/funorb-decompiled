/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StatefulSpriteWidgetRenderer extends DefaultTextWidgetRenderer {
    private SpriteBackedWidgetStyle[] field_x;
    static int field_r;
    static int field_p;
    static int field_v;
    static int field_w;
    static java.applet.Applet field_u;
    private SpriteBackedWidgetStyle field_t;
    static int[] field_s;
    static String field_q;

    final static String getAccountLoginIdentifier(int param0) {
        if (AccountUiStep.field_a == IndexedSpriteState.field_l) {
          return PasswordValidator.field_p;
        }
        if (AccountUiStep.field_a == DiskArchiveRequest.field_E) {
          return SoundCache.field_c;
        }
        if (param0 != -5) {
          field_p = -104;
        }
        if (!SecondaryNodeQueue.field_f.hasValidationResponse(true)) {
          return SoundCache.field_c;
        }
        return FullscreenFocusCanvas.field_a;
    }

    final SpriteBackedWidgetStyle createStateStyle(byte param0, int param1) {
        int var3 = -43 % ((param0 - 73) / 41);
        SpriteBackedWidgetStyle dupTemp$0 = new SpriteBackedWidgetStyle();
        this.field_x[param1] = dupTemp$0;
        return dupTemp$0;
    }

    final static void requeueProgressSubmission(PendingProgressSubmission param0, int param1, boolean param2) {
        try {
          SocketConnector.field_e.addLast(-104, param0);
          if (param2) {
            field_u = (java.applet.Applet) null;
          }
          LocalizedTextAndPacketSupport.writeProgressSubmissionPacket(param1, param0, (byte) 71);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "tc.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    StatefulSpriteWidgetRenderer(StatefulSpriteWidgetRenderer param0, boolean param1) {
        this();
        try {
          param0.copyStateStylesTo(param1, -59, this);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "tc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 > -52) {
          return;
        }
        field_s = null;
        field_u = null;
        field_q = null;
    }

    final void setFrameSpritesForAllStates(int param0, Sprite[] param1) {
        int var4 = 0;
        SpriteBackedWidgetStyle[] var3 = null;
        SpriteBackedWidgetStyle var5 = null;
        int var6 = 0;
        SpriteBackedWidgetStyle[] var7 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = stellarshard.field_B;
        try {
          var7 = this.field_x;
          var3 = var7;
          if (param0 >= -64) {
            this.field_t = (SpriteBackedWidgetStyle) null;
          }
          for (var4 = 0; var7.length > var4; var4++) {
            var5 = var7[var4];
            if (var5 != null) {
              var5.field_d = param1;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("tc.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void checkRendererInitializationGuard(int param0) {
        if (param0 != 1) {
          field_p = 121;
        }
    }

    final static int recordArchiveConnectionFailure(int param0, byte param1) {
        int var2;
        int var3;
        var3 = stellarshard.field_B;
        if (param1 < 124) {
          field_q = (String) null;
        }
        MembershipScreenshotPreview.field_b = 0;
        StartupFrameResources.field_b = null;
        DraggableWidgetContainer.field_A = null;
        var2 = TextLinkRenderer.field_b;
        TextLinkRenderer.field_b = FaceNormal.field_b;
        QuickChatPhrase.field_v.field_i = QuickChatPhrase.field_v.field_i + 1;
        if (param0 == 51) {
          QuickChatPhrase.field_v.field_g = 2;
        } else {
          if (param0 != 50) {
            QuickChatPhrase.field_v.field_g = 1;
          } else {
            QuickChatPhrase.field_v.field_g = 5;
          }
        }
        FaceNormal.field_b = var2;
        if (QuickChatPhrase.field_v.field_i >= 2 &&
          51 == param0) {
          return 2;
        }
        if (2 <= QuickChatPhrase.field_v.field_i &&
          param0 == 50) {
          return 5;
        }
        if (QuickChatPhrase.field_v.field_i >= 4) {
          return 1;
        }
        return -1;
    }

    public StatefulSpriteWidgetRenderer() {
        this.field_x = new SpriteBackedWidgetStyle[6];
        this.field_t = new SpriteBackedWidgetStyle();
        SpriteBackedWidgetStyle dupTemp$0 = new SpriteBackedWidgetStyle();
        this.field_x[0] = dupTemp$0;
        SpriteBackedWidgetStyle var1 = dupTemp$0;
        var1.resetStyle((byte) 62);
    }

    final void setStateFrameSprites(int param0, int param1, Sprite[] param2) {
        int var4_int = 0;
        int var4_intLifetime1;
        try {
          var4_int = param0;
          if (this.field_x[var4_int] == null) {
            this.field_x[var4_int] = new SpriteBackedWidgetStyle();
          }
          this.field_x[param0].field_d = param2;
          var4_intLifetime1 = -105 % ((param1 - 56) / 32);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "tc.G(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void setContentSpriteForAllStates(boolean param0, Sprite param1) {
        int var4 = 0;
        SpriteBackedWidgetStyle[] var3 = null;
        SpriteBackedWidgetStyle var5 = null;
        int var6 = 0;
        SpriteBackedWidgetStyle[] var7 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = stellarshard.field_B;
        try {
          var7 = this.field_x;
          var3 = var7;
          if (!param0) {
            return;
          }
          for (var4 = 0; var4 < var7.length; var4++) {
            var5 = var7[var4];
            if (var5 != null) {
              var5.field_b = param1;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("tc.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    public final void paintWidget(boolean param0, int param1, int param2, UiWidget param3, int param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_33_0 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        SpriteBackedWidgetStyle var7 = null;
        SpriteBackedWidgetStyle var9 = null;
        InteractiveWidget var10 = null;
        SpriteBackedWidgetStyle var11 = null;
        SpriteBackedWidgetStyle var12 = null;
        SpriteBackedWidgetStyle var13 = null;
        SpriteBackedWidgetStyle var14 = null;
        try {
          if (param3 instanceof InteractiveWidget) {
            stackIn_3_0 = (UiWidget) (param3);
          } else {
            stackIn_3_0 = null;
          }
          var10 = (InteractiveWidget) (stackIn_3_0);
          if (param4 != 4549) {
            StatefulSpriteWidgetRenderer.getAccountLoginIdentifier(22);
          }
          IntrusiveNode.pushIntersectedRasterClip(126, param3.field_p + (param1 + param3.field_w), param3.field_k + param2, param2 + param3.field_k + param3.field_t, param1 + param3.field_w);
          if (var10 != null) {
            param0 = param0 & var10.field_E;
          }
          var7 = this.field_x[0];
          this.field_t.resetStyle((byte) 76);
          var7.applyStyleOverrides(this, this.field_t, param4 ^ 4584, param2, param3, param1);
          if (var10 != null) {
            if (var10.field_z) {
              var11 = this.field_x[1];
              if (var11 != null) {
                var11.applyStyleOverrides(this, this.field_t, 94, param2, param3, param1);
              }
            }
            if (var10.field_q) {
              var12 = this.field_x[3];
              if (var10.field_o != 0 &&
                var12 != null) {
                var12.applyStyleOverrides(this, this.field_t, 126, param2, param3, param1);
              } else {
                var9 = this.field_x[2];
                if (var9 != null) {
                  var9.applyStyleOverrides(this, this.field_t, param4 ^ -4525, param2, param3, param1);
                }
              }
            }
          }
          if (param3.isFocused(0)) {
            var13 = this.field_x[5];
            if (var13 != null) {
              var13.applyStyleOverrides(this, this.field_t, 99, param2, param3, param1);
            }
          }
          if (!param0) {
            var14 = this.field_x[4];
            if (var14 != null) {
              var14.applyStyleOverrides(this, this.field_t, -122, param2, param3, param1);
            }
          }
          this.field_t.drawWidgetAppearance(param2, this, param3, param4 - 4547, param1);
          DefaultTextWidgetRenderer.restoreSavedRasterState((byte) -58);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_33_0 = var6;
          stackIn_33_1 = new StringBuilder().append("tc.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_33_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param4).append(')').toString());
        }
    }

    private final void copyStateStylesTo(boolean param0, int param1, StatefulSpriteWidgetRenderer param2) {
        int var5 = 0;
        SpriteBackedWidgetStyle dupTemp$0 = null;
        SpriteBackedWidgetStyle stackIn_8_0 = null;
        SpriteBackedWidgetStyle stackIn_9_1 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        SpriteBackedWidgetStyle var6 = null;
        SpriteBackedWidgetStyle var7 = null;
        int var8 = 0;
        var8 = stellarshard.field_B;
        try {
          var4_int = -94 % ((6 - param1) / 63);
          super.copyStyleTo(param2, (byte) -34);
          if (param0) {
            for (var5 = 0; var5 < 6; var5++) {
              var6 = this.field_x[var5];
              if (var6 != null) {
                var7 = param2.field_x[var5];
                stackIn_8_0 = var6;
                if (var7 == null) {
                  dupTemp$0 = new SpriteBackedWidgetStyle();
                  param2.field_x[var5] = dupTemp$0;
                  stackIn_9_1 = dupTemp$0;
                } else {
                  stackIn_9_1 = var7;
                }
                ((SpriteBackedWidgetStyle) (Object) stackIn_8_0).copyStyleTo(stackIn_9_1, true);
              } else {
                param2.field_x[var5] = null;
              }
            }
            return;
          }
          ArrayBlockSupport.copyObjectRange(this.field_x, 0, param2.field_x, 0, 6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_15_0 = var4;
          stackIn_15_1 = new StringBuilder().append("tc.K(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    static {
        field_v = 0;
        field_q = "Continue";
    }
}
