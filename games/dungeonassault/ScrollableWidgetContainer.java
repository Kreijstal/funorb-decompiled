/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ScrollableWidgetContainer extends DungeonWidgetContainer {
    private VerticalScrollbar field_T;
    static String field_R;
    private int field_S;
    static int field_P;
    private int[] field_B;
    private RgbSprite field_U;
    private int field_H;
    private RgbSprite field_Q;
    private int field_O;
    private int field_V;
    static String field_W;

    final static EmailValidationError validateEmailDomain(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String[] var3 = null;
        String[] var4 = null;
        int var5 = 0;
        String var6 = null;
        EmailValidationError var7 = null;
        int var8 = 0;
        EmailValidationError stackIn_4_0 = null;
        EmailValidationError stackIn_8_0 = null;
        EmailValidationError stackIn_11_0 = null;
        EmailValidationError stackIn_14_0 = null;
        EmailValidationError stackIn_19_0 = null;
        EmailValidationError stackIn_22_0 = null;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = DungeonAssault.field_K;
        try {
          var2_int = param1.length();
          if (var2_int == 0) {
            stackIn_4_0 = AccountNameResponses.field_e;
            return stackIn_4_0;
          }
          if (var2_int > 255) {
            stackIn_8_0 = GameRequestBuffers.field_d;
            return stackIn_8_0;
          }
          var3 = RaiderRecruitmentScreen.splitOnCharacter(86, '.', param1);
          if (var3.length < 2) {
            stackIn_11_0 = AccountNameResponses.field_e;
            return stackIn_11_0;
          }
          var4 = var3;
          if (param0 >= -3) {
            stackIn_14_0 = (EmailValidationError) null;
            return stackIn_14_0;
          }
          var5 = 0;
          while (true) {
            if (var5 >= var4.length) {
              stackIn_22_0 = SecondaryNodeDequeIterator.rejectNumericEmailDomainSuffix(-49, var3[-1 + var3.length]);
              return stackIn_22_0;
            }
            var6 = var4[var5];
            var7 = TextFieldValidator.validateEmailDomainLabel(0, var6);
            if (var7 == null) {
              var5++;
              continue;
            }
            break;
          }
          stackIn_19_0 = var7;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("ed.LA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    final void drawWidgetBackground(int param0, int param1, byte param2) {
        if (!this.field_N) {
          return;
        }
        this.synchronizeScrollLayout(76);
        this.field_U = SoundEffectHandle.captureRasterRegion(this.field_i + param1, (byte) 95, 7, param0 + this.field_t, this.field_q, this.field_U);
        this.field_Q = SoundEffectHandle.captureRasterRegion(this.field_i - (-param1 - this.field_x) - 7, (byte) 119, 7, param0 + this.field_t, this.field_q, this.field_Q);
        int var4 = 83 % ((param2 - 41) / 61);
        super.drawWidgetBackground(param0, param1, (byte) -87);
        if (this.field_T.field_w) {
          this.field_T.drawWidgetBackground(param0, param1, (byte) 122);
        }
    }

    final void resizeWidget(boolean param0, int param1, int param2) {
        this.field_T.translateWidget(0, param1 - this.field_q, 105);
        this.field_T.resizeWidget(param0, 8, -4 + param2);
        super.resizeWidget(false, param1, param2);
    }

    private final void initializeVerticalScrollbar(byte param0) {
        this.field_T = new VerticalScrollbar(-8 + this.field_t + this.field_q, this.field_i + 8, 5, this.field_x - 16, 65536, 0);
        if (param0 >= -30) {
          field_R = (String) null;
        }
        this.field_S = 0;
    }

    private final int measureContentHeight(boolean param0) {
        int var5 = 0;
        int var6 = 0;
        int var7 = DungeonAssault.field_K;
        if (null == this.field_J) {
          return 0;
        }
        int var2 = 2147483647;
        int var3 = 0;
        DungeonWidget var4 = (DungeonWidget) (this.field_J.beginBackward(-24172));
        while (var4 != null) {
          var5 = -this.field_i + var4.field_i;
          var6 = -this.field_i + var4.field_x + var4.field_i;
          if (var5 < var2) {
            var2 = var5;
          }
          if (var3 < var6) {
            var3 = var6;
          }
          var4 = (DungeonWidget) (this.field_J.nextBackward(4));
        }
        if (!param0) {
          ScrollableWidgetContainer.isOfflineMode(true);
        }
        return -var2 + var3;
    }

    final void synchronizeScrollLayout(int param0) {
        int var2;
        int var3;
        int var4;
        DungeonWidget var5;
        int var6;
        DungeonWidget var7;
        int var4Lifetime1;
        var6 = DungeonAssault.field_K;
        var2 = this.measureContentHeight(true) + 15;
        if (this.field_S != this.field_T.field_z ||
          this.field_H != var2 ||
          this.field_V != this.field_x) {
          var3 = var2 - this.field_x;
          if (0 < var3) {
            this.field_T.field_w = true;
            var4 = -(this.field_T.field_z * var3 / this.field_T.field_C) + this.field_O;
            if (this.field_J != null) {
              var5 = (DungeonWidget) (this.field_J.beginBackward(-24172));
              while (var5 != null) {
                var5.translateWidget(var4, 0, 101);
                var5 = (DungeonWidget) (this.field_J.nextBackward(4));
              }
            }
            this.field_O = this.field_O - var4;
          } else {
            this.field_T.field_w = false;
            if (null != this.field_J) {
              var7 = (DungeonWidget) (this.field_J.beginBackward(-24172));
              while (var7 != null) {
                var7.translateWidget(this.field_O, 0, 77);
                var7 = (DungeonWidget) (this.field_J.nextBackward(4));
              }
            }
            this.field_O = 0;
          }
          this.field_S = this.field_T.field_z;
          if (0 < var3) {
            var4Lifetime1 = this.field_T.field_C * 32 / var3;
            if (this.field_T.field_D < var4Lifetime1) {
              this.field_T.field_D = var4Lifetime1;
            }
            if (this.field_T.field_H < var4Lifetime1 >> 1) {
              this.field_T.field_H = var4Lifetime1 >> 1;
            }
          }
          this.field_V = this.field_x;
          this.field_H = var2;
        }
        if (param0 < 32) {
          this.field_T = (VerticalScrollbar) null;
        }
    }

    final void translateWidget(int param0, int param1, int param2) {
        this.field_T.translateWidget(param0, param1, 75);
        if (param2 <= 69) {
          return;
        }
        super.translateWidget(param0, param1, 121);
    }

    final void drawWidget(int param0, int param1, int param2) {
        int var4;
        int var5;
        int var6;
        int var7;
        int var6Lifetime1;
        var7 = DungeonAssault.field_K;
        if (!this.field_N) {
          return;
        }
        this.synchronizeScrollLayout(66);
        super.drawWidget(param0, param1, param2);
        if (this.field_T.field_w) {
          this.field_T.drawWidget(param0, param1 + 0, param2);
        }
        var4 = param0 + this.field_t;
        var5 = this.field_i + param2;
        SoftwareRasterizer.saveClip(this.field_B);
        if (this.field_U != null) {
          for (var6 = 0; var6 < 7; var6++) {
            SoftwareRasterizer.setClip(var4, var6 + var5, var4 + this.field_q, var5 - (-var6 - 1));
            this.field_U.drawWithOpacity(var4, var5, 32 * (-var6 + 7));
          }
        }
        if (this.field_Q != null) {
          for (var6Lifetime1 = 0; var6Lifetime1 < 7; var6Lifetime1++) {
            SoftwareRasterizer.setClip(var4, var5 + this.field_x - 7 + var6Lifetime1, this.field_q + var4, -6 + (var5 + this.field_x) + var6Lifetime1);
            this.field_Q.drawWithOpacity(var4, var5 + this.field_x - 7, (var6Lifetime1 + 1) * 32);
          }
        }
        SoftwareRasterizer.restoreClip(this.field_B);
    }

    final void handleWidgetMouseWheel(int param0, int param1) {
        this.field_T.handleWidgetMouseWheel(param0, param1);
    }

    final void addChildWidget(DungeonWidget param0, byte param1) {
        try {
          param0.translateWidget(10 + this.field_O, 0, 79);
          if (param1 > -27) {
            String var4 = (String) null;
            ScrollableWidgetContainer.validateEmailDomain(-69, (String) null);
          }
          super.addChildWidget(param0, (byte) -76);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ed.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_W = null;
        int var1 = 100 / ((param0 - 2) / 63);
        field_R = null;
    }

    final static void loadRaiderRevealAndDefeatAnimations(String param0, int param1, int param2, int param3, String param4, int param5) {
        if (param3 != 31353) {
          return;
        }
        try {
          String var7 = (String) null;
          ByteArrayPoolSupport.loadRaiderActionSoundEffects(param5, param0, param2, param1, 125, 96, (String) null, param4);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ed.S(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ')');
        }
    }

    final static boolean isOfflineMode(boolean param0) {
        if (!param0) {
          ScrollableWidgetContainer.drawBuilderRoomPiece(96, 83, -11, (byte) -90, -63);
        }
        return AsyncUrlDownload.field_l;
    }

    final void setScrollPixelOffset(int param0, int param1) {
        if (!this.field_T.field_w) {
          return;
        }
        int var3 = this.measureContentHeight(true) + 20;
        int var4 = var3 - this.field_x;
        if (param0 <= 23) {
          this.field_B = (int[]) null;
        }
        this.field_T.field_z = this.field_T.field_C * param1 / var4;
        this.synchronizeScrollLayout(77);
    }

    final void scrollToTop(boolean param0) {
        if (!param0) {
          return;
        }
        this.field_T.field_z = 0;
        this.synchronizeScrollLayout(95);
    }

    final static void writeReflectionCheckReplies(boolean param0, CipherPacketBuffer param1) {
        try {
          int var5 = 0;
          int var10_int = 0;
          RuntimeException stackIn_67_0 = null;
          StringBuilder stackIn_67_1 = null;
          String stackIn_68_2 = null;
          Throwable decompiledCaughtException = null;
          RuntimeException var2 = null;
          int var3 = 0;
          int var4 = 0;
          int var6_int = 0;
          ClassNotFoundException var6 = null;
          InvalidClassException var6_ref = null;
          StreamCorruptedException var6_ref2 = null;
          OptionalDataException var6_ref3 = null;
          IllegalAccessException var6_ref4 = null;
          IllegalArgumentException var6_ref5 = null;
          java.lang.reflect.InvocationTargetException var6_ref6 = null;
          SecurityException var6_ref7 = null;
          IOException var6_ref8 = null;
          NullPointerException var6_ref9 = null;
          Exception var6_ref10 = null;
          Throwable var6_ref11 = null;
          int var8 = 0;
          Object[] var9 = null;
          Object var10 = null;
          ObjectInputStream var11 = null;
          int var12 = 0;
          ReflectionCheckRequest var13 = null;
          java.lang.reflect.Field var15 = null;
          Object var16 = null;
          Object var17 = null;
          java.lang.reflect.Field var17_ref = null;
          ReflectionCheckRequest var18 = null;
          java.lang.reflect.Field var19 = null;
          Object var21 = null;
          Object var22 = null;
          byte[][] var25 = null;
          java.lang.reflect.Field var26 = null;
          java.lang.reflect.Method var27 = null;
          java.lang.reflect.Method var28 = null;
          int var8Lifetime1;
          var17 = null;
          var16 = null;
          var21 = null;
          var22 = null;
          var12 = DungeonAssault.field_K;
          try {
            var13 = (ReflectionCheckRequest) (RichTextLayout.field_k.beginBackward(-24172));
            var18 = var13;
            if (var18 == null) {
              return;
            }
            var3 = 0;
            for (var4 = 0; var4 < var18.field_q; var4++) {
              if (null != var13.field_s[var4]) {
                if (var13.field_s[var4].status == 2) {
                  var13.field_r[var4] = -5;
                }
                if (var13.field_s[var4].status == 0) {
                  var3 = 1;
                }
              }
              if (null != var13.field_o[var4]) {
                if (var13.field_o[var4].status == 2) {
                  var13.field_r[var4] = -6;
                }
                if (var13.field_o[var4].status == 0) {
                  var3 = 1;
                }
              }
            }
            if (var3 != 0) {
              return;
            }
            var4 = param1.position;
            param1.writeInt((byte) 63, var18.field_j);
            for (var5 = 0; var18.field_q > var5; var5++) {
              if (var18.field_r[var5] == 0) {
                try {
                  var6_int = var18.field_n[var5];
                  if (var6_int == 0) {
                    var15 = (java.lang.reflect.Field) (var18.field_s[var5].result);
                    var8 = var15.getInt((Object) null);
                    param1.writeByte(6, 0);
                    param1.writeInt((byte) 63, var8);
                  } else {
                    if (1 != var6_int) {
                      if (var6_int == 2) {
                        var26 = (java.lang.reflect.Field) (var18.field_s[var5].result);
                        var8 = var26.getModifiers();
                        param1.writeByte(6, 0);
                        param1.writeInt((byte) 63, var8);
                      }
                    } else {
                      var17_ref = (java.lang.reflect.Field) (var18.field_s[var5].result);
                      var19 = var17_ref;
                      var19.setInt((Object) null, var18.field_l[var5]);
                      param1.writeByte(6, 0);
                    }
                  }
                  if (var6_int == 3) {
                    var27 = (java.lang.reflect.Method) (var18.field_o[var5].result);
                    var25 = var18.field_k[var5];
                    var9 = new Object[var25.length];
                    for (var10_int = 0; var10_int < var25.length; var10_int++) {
                      var11 = new ObjectInputStream((InputStream) ((Object) new ByteArrayInputStream(var25[var10_int])));
                      var9[var10_int] = var11.readObject();
                    }
                    var10 = var27.invoke((Object) null, var9);
                    if (var10 == null) {
                      param1.writeByte(6, 0);
                    } else if (var10 instanceof Number) {
                      param1.writeByte(6, 1);
                      param1.writeLong(63, ((Number) (var10)).longValue());
                    } else if (!(var10 instanceof String)) {
                      param1.writeByte(6, 4);
                    } else {
                      param1.writeByte(6, 2);
                      param1.writeString((String) (var10), (byte) -20);
                    }
                  } else {
                    if (var6_int == 4) {
                      var28 = (java.lang.reflect.Method) (var18.field_o[var5].result);
                      var8Lifetime1 = var28.getModifiers();
                      param1.writeByte(6, 0);
                      param1.writeInt((byte) 63, var8Lifetime1);
                    }
                  }
                } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var6 = (ClassNotFoundException) (Object) decompiledCaughtException;
                  param1.writeByte(6, -10);
                } catch (java.io.InvalidClassException decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var6_ref = (InvalidClassException) (Object) decompiledCaughtException;
                  param1.writeByte(6, -11);
                } catch (java.io.StreamCorruptedException decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var6_ref2 = (StreamCorruptedException) (Object) decompiledCaughtException;
                  param1.writeByte(6, -12);
                } catch (java.io.OptionalDataException decompiledCaughtParameter3) {
                  decompiledCaughtException = decompiledCaughtParameter3;
                  var6_ref3 = (OptionalDataException) (Object) decompiledCaughtException;
                  param1.writeByte(6, -13);
                } catch (java.lang.IllegalAccessException decompiledCaughtParameter4) {
                  decompiledCaughtException = decompiledCaughtParameter4;
                  var6_ref4 = (IllegalAccessException) (Object) decompiledCaughtException;
                  param1.writeByte(6, -14);
                } catch (java.lang.IllegalArgumentException decompiledCaughtParameter5) {
                  decompiledCaughtException = decompiledCaughtParameter5;
                  var6_ref5 = (IllegalArgumentException) (Object) decompiledCaughtException;
                  param1.writeByte(6, -15);
                } catch (java.lang.reflect.InvocationTargetException decompiledCaughtParameter6) {
                  decompiledCaughtException = decompiledCaughtParameter6;
                  var6_ref6 = (java.lang.reflect.InvocationTargetException) (Object) decompiledCaughtException;
                  param1.writeByte(6, -16);
                } catch (java.lang.SecurityException decompiledCaughtParameter7) {
                  decompiledCaughtException = decompiledCaughtParameter7;
                  var6_ref7 = (SecurityException) (Object) decompiledCaughtException;
                  param1.writeByte(6, -17);
                } catch (java.io.IOException decompiledCaughtParameter8) {
                  decompiledCaughtException = decompiledCaughtParameter8;
                  var6_ref8 = (IOException) (Object) decompiledCaughtException;
                  param1.writeByte(6, -18);
                } catch (java.lang.NullPointerException decompiledCaughtParameter9) {
                  decompiledCaughtException = decompiledCaughtParameter9;
                  var6_ref9 = (NullPointerException) (Object) decompiledCaughtException;
                  param1.writeByte(6, -19);
                } catch (java.lang.Exception decompiledCaughtParameter10) {
                  decompiledCaughtException = decompiledCaughtParameter10;
                  var6_ref10 = (Exception) (Object) decompiledCaughtException;
                  param1.writeByte(6, -20);
                } catch (java.lang.Throwable decompiledCaughtParameter11) {
                  decompiledCaughtException = decompiledCaughtParameter11;
                  var6_ref11 = decompiledCaughtException;
                  param1.writeByte(6, -21);
                }
              } else {
                param1.writeByte(6, var18.field_r[var5]);
              }
            }
            param1.appendCrc32((byte) -106, var4);
            var18.unlink(param0);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter12) {
            decompiledCaughtException = decompiledCaughtParameter12;
            var2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_67_0 = var2;
            stackIn_67_1 = new StringBuilder().append("ed.H(").append(param0).append(',');
            if (param1 == null) {
              stackIn_68_2 = "null";
            } else {
              stackIn_68_2 = "{...}";
            }
            throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_67_0), ((StringBuilder) (Object) stackIn_67_1).append(stackIn_68_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void drawBuilderRoomPiece(int param0, int param1, int param2, byte param3, int param4) {
        RgbSprite var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var5 = DungeonProfileState.field_d.field_L[param2].field_a;
        if (param3 >= -67) {
          field_P = -4;
        }
        if (null != DungeonRoomPreviewState.field_c[param2]) {
          var5 = DungeonRoomPreviewState.field_c[param2].field_a;
        }
        if (DungeonRoomDefinitions.field_i[var5].field_g == 2) {
          var6 = AccountCreationResultPanel.getDungeonPieceSprite((byte) -70, var5);
          if (var6 != null) {
            var7 = var6.field_E * 5 >> 3;
            var8 = 5 * var6.field_G >> 3;
            var6.drawScaledSilhouette(param1 + (-var7 + 48 >> 1), -var8 + (40 + param0), var7, var8, param4);
          }
        }
        ClientSceneResources.field_a[var5].drawSilhouette(param1, param0 + 1, param4);
    }

    final DungeonWidget findWidgetAt(int param0, int param1, int param2) {
        DungeonWidget var4 = null;
        if (param0 > -10) {
          this.translateWidget(-111, 75, 17);
        }
        if (this.field_w &&
          this.field_T.field_w) {
          var4 = this.field_T.findWidgetAt(-19, param1, param2);
          if (var4 != null) {
            return var4;
          }
        }
        return super.findWidgetAt(-65, param1, param2);
    }

    ScrollableWidgetContainer(int param0, int param1, int param2, int param3) {
        super(param0, param1, param2, param3);
        this.field_B = new int[4];
        this.initializeVerticalScrollbar((byte) -40);
    }

    final void detachWidget(byte param0) {
        this.field_T.detachWidget(param0);
        super.detachWidget((byte) 30);
    }

    static {
        field_R = "Any raider setting foot inside this room will quickly be swarmed by a cloud of bloodsucking bats.<br><br>Defeated raiders permanently lose 1 <%attack> and 1 <%defence>. (If <%defence> reduced to 0, the raider dies)";
        field_P = 240;
        field_W = "This game has been updated! Please reload this page.";
    }
}
