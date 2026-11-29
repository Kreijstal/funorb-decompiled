/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextureOperation extends IntrusiveNode {
    int field_k;
    static String field_q;
    static String field_j;
    ColorRowCache field_r;
    static boolean field_n;
    boolean field_p;
    TextureOperation[] field_m;
    MonochromeRowCache field_l;
    static String field_o;

    void clearRowCaches(byte param0) {
        int var2 = -68 / ((-63 - param0) / 62);
        if (this.field_p) {
          this.field_l.clear(111);
          this.field_l = null;
          return;
        }
        this.field_r.clear(-103);
        this.field_r = null;
    }

    public static void clearStaticReferences(byte param0) {
        field_q = null;
        if (param0 >= -104) {
          return;
        }
        field_o = null;
        field_j = null;
    }

    void postDecode(byte param0) {
        if (param0 <= 123) {
          field_o = (String) null;
        }
    }

    int[][] getColorRow(int param0, int param1) {
        if (param0 != -29116) {
          return (int[][]) null;
        }
        throw new IllegalStateException("This operation does not have a colour output");
    }

    final int[] getMonochromeInputRow(int param0, int param1, int param2) {
        if (param0 != 0) {
          return (int[]) null;
        }
        if (!this.field_m[param1].field_p) {
          return this.field_m[param1].getColorRow(-29116, param2)[0];
        }
        return this.field_m[param1].getMonochromeRow((byte) 98, param2);
    }

    final static void advanceIntroTransition(int param0) {
        int var2 = Torquing.field_u;
        int fieldTemp$0 = SocketJs5Transport.field_r + 1;
        SocketJs5Transport.field_r = SocketJs5Transport.field_r + 1;
        if (100 != fieldTemp$0) {
          if (35 <= SocketJs5Transport.field_r) {
            if (SocketJs5Transport.field_r < 70) {
              if (-35 + SocketJs5Transport.field_r - 35 > -5) {
                MouseWheelInput.field_d = MouseWheelInput.field_d - 4;
                if (param0 < 53) {
                  TextureOperation.clearStaticReferences((byte) 72);
                  return;
                }
                return;
              }
              MouseWheelInput.field_d = MouseWheelInput.field_d + 4;
              if (param0 < 53) {
                TextureOperation.clearStaticReferences((byte) 72);
                return;
              }
              return;
            }
            ArchiveClientState.field_e = ArchiveClientState.field_e - FullscreenFocusCanvas.field_a;
            if (param0 >= 53) {
              return;
            }
            TextureOperation.clearStaticReferences((byte) 72);
            return;
          }
          ValidationStatusIcon.field_E = ValidationStatusIcon.field_E + AccountNameCharacterRules.field_c;
          AchievementUnlockEvent.field_l = AchievementUnlockEvent.field_l + ScaledRectangle.field_g;
          if (param0 >= 53) {
            return;
          }
          TextureOperation.clearStaticReferences((byte) 72);
          return;
        }
        IntroAnimationState.field_b = true;
        SelectiveColorScaleTextureOperation.field_w = null;
        ContactImpulseSolver.field_b = null;
        IntroAnimationState.field_c = null;
        VertexMesh.field_l = null;
        AchievementStateRequest.field_l = null;
        ResourceArchive.field_j = null;
        if (param0 >= 53) {
          return;
        }
        TextureOperation.clearStaticReferences((byte) 72);
    }

    void initializeRowCaches(int param0, int param1, int param2) {
        int var4 = this.field_k == 255 ? param2 : this.field_k;
        if (this.field_p) {
          this.field_l = new MonochromeRowCache(var4, param2, param0);
          if (param1 != 17749) {
            this.postDecode((byte) -76);
            return;
          }
          return;
        }
        this.field_r = new ColorRowCache(var4, param2, param0);
        if (param1 != 17749) {
          this.postDecode((byte) -76);
          return;
        }
    }

    int[] getMonochromeRow(byte param0, int param1) {
        if (param0 < 86) {
          return (int[]) null;
        }
        throw new IllegalStateException("This operation does not have a monochrome output");
    }

    final int[][] getColorInputRow(int param0, int param1, int param2) {
        int[] var6 = null;
        int[] var4 = null;
        int[][] var5 = null;
        int[] var6Lifetime1;
        int[] var4Lifetime1;
        int[][] var5Lifetime1;
        if (param0 != 24066) {
          field_n = true;
          if (!this.field_m[param2].field_p) {
            return this.field_m[param2].getColorRow(param0 - 53182, param1);
          }
          var6 = this.field_m[param2].getMonochromeRow((byte) 112, param1);
          var4 = var6;
          var5 = new int[3][];
          var5[0] = var6;
          var5[1] = var6;
          var5[2] = var6;
          return var5;
        }
        if (!this.field_m[param2].field_p) {
          return this.field_m[param2].getColorRow(param0 - 53182, param1);
        }
        var6Lifetime1 = this.field_m[param2].getMonochromeRow((byte) 112, param1);
        var4Lifetime1 = var6Lifetime1;
        var5Lifetime1 = new int[3][];
        var5Lifetime1[0] = var6Lifetime1;
        var5Lifetime1[1] = var6Lifetime1;
        var5Lifetime1[2] = var6Lifetime1;
        return var5Lifetime1;
    }

    void decodeParameter(PacketBuffer param0, int param1, int param2) {
        try {
          if (param1 != 35) {
            field_n = false;
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "am.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    int getSpriteDependencyId(byte param0) {
        if (param0 < 26) {
          this.field_l = (MonochromeRowCache) null;
          return -1;
        }
        return -1;
    }

    int getTextureDependencyId(byte param0) {
        if (param0 <= 22) {
          this.getSpriteDependencyId((byte) -66);
          return -1;
        }
        return -1;
    }

    TextureOperation(int param0, boolean param1) {
        this.field_m = new TextureOperation[param0];
        this.field_p = param1 ? true : false;
    }

    static {
        field_q = "Names cannot contain consecutive spaces";
        field_j = "Orb coins: <%0>";
        field_o = "MUSIC:";
    }
}
