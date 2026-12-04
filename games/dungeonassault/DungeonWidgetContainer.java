/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DungeonWidgetContainer extends DungeonWidget {
    static String field_G;
    static String[] field_z;
    static DungeonWidget field_M;
    static EmailValidationError field_E;
    static ResourceArchive field_A;
    private int[] field_L;
    static boolean field_D;
    boolean field_N;
    static int[] field_I;
    static RgbSprite field_F;
    IntrusiveDeque field_J;
    static String[] field_C;
    static int field_K;

    void drawWidgetBackground(int param0, int param1, byte param2) {
        int var4;
        DungeonWidget var5;
        int var6;
        int var4Lifetime1;
        DungeonWidget var5Lifetime1;
        var6 = DungeonAssault.field_K;
        if (!this.field_N) {
          return;
        }
        if (null != this.field_L) {
          SoftwareRasterizer.saveClip(this.field_L);
          SoftwareRasterizer.intersectClip(param0 + this.field_t, param1 + this.field_i, this.field_q + this.field_t + param0, param1 + this.field_x + this.field_i);
          var4 = 56 % ((41 - param2) / 61);
          if (null == this.field_J) {
            SoftwareRasterizer.restoreClip(this.field_L);
            return;
          }
          var5 = (DungeonWidget) (this.field_J.beginBackward(-24172));
          while (var5 != null) {
            var5.drawWidgetBackground(param0, param1, (byte) 122);
            var5 = (DungeonWidget) (this.field_J.nextBackward(4));
          }
          SoftwareRasterizer.restoreClip(this.field_L);
          return;
        }
        this.field_L = new int[4];
        SoftwareRasterizer.saveClip(this.field_L);
        SoftwareRasterizer.intersectClip(param0 + this.field_t, param1 + this.field_i, this.field_q + this.field_t + param0, param1 + this.field_x + this.field_i);
        var4Lifetime1 = 56 % ((41 - param2) / 61);
        if (null != this.field_J) {
          var5Lifetime1 = (DungeonWidget) (this.field_J.beginBackward(-24172));
          while (var5Lifetime1 != null) {
            var5Lifetime1.drawWidgetBackground(param0, param1, (byte) 122);
            var5Lifetime1 = (DungeonWidget) (this.field_J.nextBackward(4));
          }
        }
        SoftwareRasterizer.restoreClip(this.field_L);
    }

    final static void setAppletStartupMarker(byte param0, java.applet.Applet param1) {
        long var4 = 0L;
        ProgressUpdateRequest.field_k = true;
        String var2 = "tuhstatbut";
        String var3 = "rvnadlm";
        if (param0 >= -121) {
          return;
        }
        try {
          var4 = -1L;
          UiWidget.writeBrowserCookie(false, var2, var4, param1, var3);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "np.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static String formatDungeonTimestamp(int param0, int param1) {
        if (param0 != 3) {
          field_F = (RgbSprite) null;
          return TextTemplateBinding.formatGameTimestamp((byte) -122, 3, 3, param1);
        }
        return TextTemplateBinding.formatGameTimestamp((byte) -122, 3, 3, param1);
    }

    final static void showLoginForPendingAccount(byte param0) {
        String var2 = (String) null;
        ScreenPoint.replaceLoginPanel((byte) -92, (String) null, AgeValidator.field_m);
        if (param0 < 45) {
          DungeonWidgetContainer.formatDungeonTimestamp(25, 106);
        }
    }

    void detachWidget(byte param0) {
        int var3;
        DungeonWidget var4;
        var3 = DungeonAssault.field_K;
        if (null != this.field_J) {
          var4 = (DungeonWidget) (this.field_J.beginBackward(param0 ^ -24182));
          while (var4 != null) {
            var4.detachWidget((byte) 30);
            var4 = (DungeonWidget) (this.field_J.nextBackward(4));
          }
        }
        super.detachWidget(param0);
    }

    void addChildWidget(DungeonWidget param0, byte param1) {
        int var3_int = 0;
        int var4 = 0;
        try {
          if (param1 > -27) {
            field_I = (int[]) null;
          }
          var3_int = this.field_t;
          if (0 != (1 & param0.field_v)) {
            var3_int = var3_int + this.field_q;
          }
          var4 = this.field_i;
          if (0 != (param0.field_v & 2)) {
            var4 = var4 + this.field_x;
          }
          param0.translateWidget(var4, var3_int, 100);
          if (null == this.field_J) {
            this.field_J = new IntrusiveDeque();
          }
          this.field_J.addLast(param0, false);
          param0.field_r = (DungeonWidget) (this);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "np.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    DungeonWidgetContainer(int param0, int param1, int param2, int param3) {
        super(param0, param1, param2, param3, 0);
        this.field_N = true;
    }

    public static void clearStaticReferences(byte param0) {
        field_G = null;
        field_I = null;
        field_z = null;
        field_F = null;
        field_E = null;
        field_A = null;
        field_M = null;
        if (param0 == -74) {
          field_C = null;
          return;
        }
    }

    void translateWidget(int param0, int param1, int param2) {
        int var5;
        DungeonWidget var6;
        var5 = DungeonAssault.field_K;
        if (param1 != 0) {
          if (null != this.field_J) {
            var6 = (DungeonWidget) (this.field_J.beginBackward(-24172));
            while (var6 != null) {
              var6.translateWidget(param0, param1, 75);
              var6 = (DungeonWidget) (this.field_J.nextBackward(4));
            }
          }
        } else {
          if (0 == param0) {
            return;
          }
          if (null != this.field_J) {
            var6 = (DungeonWidget) (this.field_J.beginBackward(-24172));
            while (var6 != null) {
              var6.translateWidget(param0, param1, 75);
              var6 = (DungeonWidget) (this.field_J.nextBackward(4));
            }
          }
        }
        if (param2 < 69) {
          this.drawWidget(-70, -8, 121);
        }
        this.field_i = this.field_i + param0;
        this.field_t = this.field_t + param1;
    }

    void resizeWidget(boolean param0, int param1, int param2) {
        int stackIn_5_0 = 0;
        int stackIn_8_0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_17_0 = 0;
        int stackIn_23_0 = 0;
        int stackIn_27_0 = 0;
        int stackIn_29_0 = 0;
        int stackIn_29_1 = 0;
        int stackIn_41_0 = 0;
        int stackIn_44_0 = 0;
        int stackIn_50_0 = 0;
        int stackIn_53_0 = 0;
        int var4;
        int var5;
        Object var6;
        DungeonWidget var6_ref;
        int var6_int;
        int var7;
        int var8;
        DungeonWidget var6_refLifetime1;
        var6 = null;
        var8 = DungeonAssault.field_K;
        var4 = param1 - this.field_q;
        var5 = param2 - this.field_x;
        regionExit1: {
          if (!param0) {
            if (this.field_J == null) {
              if (0 != (this.field_v & 1)) {
                stackIn_41_0 = -var4;
              } else {
                stackIn_41_0 = 0;
              }
              var6_int = stackIn_41_0;
              if ((2 & this.field_v) == 0) {
                stackIn_44_0 = 0;
              } else {
                stackIn_44_0 = -var5;
              }
              var7 = stackIn_44_0;
              break regionExit1;
            }
            var6_ref = (DungeonWidget) (this.field_J.beginBackward(-24172));
            while (var6_ref != null) {
              if ((var6_ref.field_v & 4) != 0) {
                var6_ref.translateWidget(0, var4, 111);
              }
              if ((8 & var6_ref.field_v) != 0) {
                var6_ref.translateWidget(var5, 0, 92);
              }
              var6_ref = (DungeonWidget) (this.field_J.nextBackward(4));
            }
            if (0 != (this.field_v & 1)) {
              stackIn_50_0 = -var4;
            } else {
              stackIn_50_0 = 0;
            }
            var6_int = stackIn_50_0;
            if ((2 & this.field_v) == 0) {
              stackIn_53_0 = 0;
            } else {
              stackIn_53_0 = -var5;
            }
            var7 = stackIn_53_0;
            this.translateWidget(var7, var6_int, 115);
            this.field_q = param1;
            this.field_x = param2;
            return;
          }
          field_A = (ResourceArchive) null;
          if (this.field_J == null) {
            if (0 != (this.field_v & 1)) {
              stackIn_5_0 = -var4;
            } else {
              stackIn_5_0 = 0;
            }
            var6_int = stackIn_5_0;
            if ((2 & this.field_v) == 0) {
              stackIn_8_0 = 0;
            } else {
              stackIn_8_0 = -var5;
            }
            var7 = stackIn_8_0;
          } else {
            var6_refLifetime1 = (DungeonWidget) (this.field_J.beginBackward(-24172));
            while (var6_refLifetime1 != null) {
              stackIn_29_0 = ~(var6_refLifetime1.field_v & 4);
              stackIn_29_1 = -1;
              if (stackIn_29_0 != stackIn_29_1) {
                var6_refLifetime1.translateWidget(0, var4, 111);
              }
              if ((8 & var6_refLifetime1.field_v) != 0) {
                var6_refLifetime1.translateWidget(var5, 0, 92);
              }
              var6_refLifetime1 = (DungeonWidget) (this.field_J.nextBackward(4));
            }
            if (0 != (this.field_v & 1)) {
              stackIn_14_0 = -var4;
            } else {
              stackIn_14_0 = 0;
            }
            var6_int = stackIn_14_0;
            if ((2 & this.field_v) == 0) {
              stackIn_17_0 = 0;
            } else {
              stackIn_17_0 = -var5;
            }
            var7 = stackIn_17_0;
          }
        }
        this.translateWidget(var7, var6_int, 115);
        this.field_q = param1;
        this.field_x = param2;
    }

    void drawWidget(int param0, int param1, int param2) {
        int var5;
        DungeonWidget var6;
        var5 = DungeonAssault.field_K;
        if (!this.field_N) {
          return;
        }
        if (this.field_L != null) {
          SoftwareRasterizer.saveClip(this.field_L);
          SoftwareRasterizer.intersectClip(this.field_t + param0, param2 + this.field_i, param0 + (this.field_q + this.field_t), this.field_i + this.field_x + param2);
          if (param1 == 8187) {
            if (null != this.field_J) {
              var6 = (DungeonWidget) (this.field_J.beginBackward(-24172));
              while (var6 != null) {
                var6.drawWidget(param0, 8187, param2);
                var6 = (DungeonWidget) (this.field_J.nextBackward(4));
              }
              SoftwareRasterizer.restoreClip(this.field_L);
              return;
            }
          } else {
            this.findWidgetAt(-49, 0, 87);
            if (null != this.field_J) {
              var6 = (DungeonWidget) (this.field_J.beginBackward(-24172));
              while (var6 != null) {
                var6.drawWidget(param0, 8187, param2);
                var6 = (DungeonWidget) (this.field_J.nextBackward(4));
              }
            }
          }
        } else {
          this.field_L = new int[4];
          SoftwareRasterizer.saveClip(this.field_L);
          SoftwareRasterizer.intersectClip(this.field_t + param0, param2 + this.field_i, param0 + (this.field_q + this.field_t), this.field_i + this.field_x + param2);
          if (param1 == 8187) {
            if (null != this.field_J) {
              var6 = (DungeonWidget) (this.field_J.beginBackward(-24172));
              while (var6 != null) {
                var6.drawWidget(param0, 8187, param2);
                var6 = (DungeonWidget) (this.field_J.nextBackward(4));
              }
            }
          } else {
            this.findWidgetAt(-49, 0, 87);
            if (null != this.field_J) {
              var6 = (DungeonWidget) (this.field_J.beginBackward(-24172));
              while (var6 != null) {
                var6.drawWidget(param0, 8187, param2);
                var6 = (DungeonWidget) (this.field_J.nextBackward(4));
              }
            }
          }
        }
        SoftwareRasterizer.restoreClip(this.field_L);
    }

    DungeonWidget findWidgetAt(int param0, int param1, int param2) {
        DungeonWidget dupTemp$1 = null;
        DungeonWidget dupTemp$2 = null;
        DungeonWidget var5;
        int var6;
        java.applet.Applet var7;
        DungeonWidget var8;
        DungeonWidget var5Lifetime1;
        DungeonWidget var8Lifetime1;
        var6 = DungeonAssault.field_K;
        if (!this.containsPointer((byte) 117, param1, param2)) {
          return null;
        }
        if (param0 < -10) {
          if (this.field_J == null) {
            return (DungeonWidget) (this);
          }
          var8 = (DungeonWidget) (this.field_J.beginBackward(-24172));
          while (var8 != null) {
            dupTemp$1 = var8.findWidgetAt(-31, param1, param2);
            var5 = dupTemp$1;
            if (dupTemp$1 != null) {
              return var5;
            }
            var8 = (DungeonWidget) (this.field_J.nextBackward(4));
          }
          return (DungeonWidget) (this);
        }
        var7 = (java.applet.Applet) null;
        DungeonWidgetContainer.setAppletStartupMarker((byte) 33, (java.applet.Applet) null);
        if (this.field_J == null) {
          return (DungeonWidget) (this);
        }
        var8Lifetime1 = (DungeonWidget) (this.field_J.beginBackward(-24172));
        while (var8Lifetime1 != null) {
          dupTemp$2 = var8Lifetime1.findWidgetAt(-31, param1, param2);
          var5Lifetime1 = dupTemp$2;
          if (dupTemp$2 != null) {
            return var5Lifetime1;
          }
          var8Lifetime1 = (DungeonWidget) (this.field_J.nextBackward(4));
        }
        return (DungeonWidget) (this);
    }

    static {
        field_G = "Raider avoided guardian and disarmed it.";
        field_z = new String[]{"Armoured", "The heavy plate armour worn by the <%0> negates the first blow he recieves each combat."};
        field_C = new String[]{null, "Each dungeon room may contain a <%monster>, a <%trap>, or a <%guardian>. These different types of rooms will be explained as you encounter them.<br><br><%command>Continue exploring the dungeon. Move your party towards the hoard room.</col>"};
        field_D = false;
        field_I = new int[6];
        field_E = new EmailValidationError();
    }
}
