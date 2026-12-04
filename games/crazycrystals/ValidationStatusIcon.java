/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ValidationStatusIcon extends InteractiveWidget {
    private int field_D;
    private FieldValidator field_H;
    static QuickChatParameterType field_E;
    static String field_C;
    static RgbSprite[] field_B;
    static volatile int field_I;
    static int field_F;

    final String getTooltipText(byte param0) {
        if (this.field_m) {
          return this.field_H.getValidationMessage(-16774);
        }
        if (param0 < -23) {
          return null;
        }
        ValidationStatusIcon.clearStaticReferences((byte) -41);
        return null;
    }

    final static String readVersionedString(int param0, DataInputStream param1) throws IOException {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        byte[] var4 = null;
        String stackIn_4_0 = null;
        String stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param1.readInt();
          var3 = var2_int >>> 24;
          var2_int = var2_int & 16777215;
          if (var3 > 1) {
            throw new RuntimeException("Unsupported string version number: " + var3);
          }
          var4 = new byte[var2_int];
          param1.readFully(var4);
          if (param0 <= var3) {
            stackIn_6_0 = ResourceArchive.decodeLegacyUtf8((byte) 109, var4);
            return stackIn_6_0;
          }
          stackIn_4_0 = EncodedNameLoginCredentials.decodeCp1252Text((byte) -80, var4);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("sb.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void updatePointer(UiWidget param0, int param1, int param2, int param3) {
        try {
          this.field_D = this.field_D + 1;
          int var5_int = -82 % ((param1 + 50) / 59);
          super.updatePointer(param0, -121, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "sb.N(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final boolean takeFocus(boolean param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            return false;
          }
          field_B = (RgbSprite[]) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("sb.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void loadLevelLostSound(ResourceArchive param0, int param1) {
        try {
          if (param1 != 18180) {
            ResourceArchive var3 = (ResourceArchive) null;
            ValidationStatusIcon.loadLevelLostSound((ResourceArchive) null, 6);
          }
          RankingTableRequest.field_k = VorbisSample.loadByName(param0, "initialset", "level-lost").decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "sb.O(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 == 2) {
          field_B = null;
          field_C = null;
          field_E = null;
          return;
        }
        field_C = (String) null;
        field_B = null;
        field_C = null;
        field_E = null;
    }

    ValidationStatusIcon(FieldValidator param0) {
        try {
          this.field_H = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "sb.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawWidget(int param0, byte param1, int param2, int param3) {
        int var5;
        int var6;
        FieldValidationState var8;
        int var9;
        int var10;
        int var11;
        RgbSprite var15;
        RgbSprite var14;
        RgbSprite var16;
        RgbSprite var17;
        RgbSprite var18;
        RgbSprite var20;
        RgbSprite var21;
        RgbSprite var22;
        int var9Lifetime1;
        int var9Lifetime2;
        int var10Lifetime1;
        int var10Lifetime2;
        FieldValidationState var8Lifetime1;
        var11 = CrazyCrystals.field_B;
        super.drawWidget(param0, (byte) -110, param2, param3);
        if (param3 != 0) {
          return;
        }
        var5 = (this.field_g >> 1) + (this.field_r + param2);
        var6 = (this.field_f >> 1) + (param0 + this.field_j);
        if (param1 < -12) {
          var8 = this.field_H.getValidationStatus((byte) 45);
          if (var8 != AnimatedScoreTallyPhase.field_h &&
            var8 != SurvivalBonus.field_h) {
            if (var8 == AccountDialogActions.field_c) {
              var20 = KeyboardFrameStateSupport.field_b[2];
              var20.drawAdditive(-(var20.field_l >> 1) + var5, -(var20.field_u >> 1) + var6, 256);
              return;
            }
            if (GzipDecompressor.field_b != var8) {
              return;
            }
            var21 = KeyboardFrameStateSupport.field_b[1];
            var21.drawAdditive(-(var21.field_l >> 1) + var5, -(var21.field_u >> 1) + var6, 256);
            return;
          }
          var22 = KeyboardFrameStateSupport.field_b[0];
          var9 = var22.field_n << 1;
          var10 = var22.field_o << 1;
          if (null == ImageProducerRasterBuffer.field_l) {
            ImageProducerRasterBuffer.field_l = new RgbSprite(var9, var10);
            PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, ImageProducerRasterBuffer.field_l);
          } else {
            if (var9 > ImageProducerRasterBuffer.field_l.field_l) {
              ImageProducerRasterBuffer.field_l = new RgbSprite(var9, var10);
              PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, ImageProducerRasterBuffer.field_l);
            } else {
              if (ImageProducerRasterBuffer.field_l.field_u < var10) {
                ImageProducerRasterBuffer.field_l = new RgbSprite(var9, var10);
                PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, ImageProducerRasterBuffer.field_l);
              } else {
                PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, ImageProducerRasterBuffer.field_l);
                SoftwareRasterizer.clearRaster();
              }
            }
          }
          var22.drawRotatedAbout(112, 144, var22.field_n << 4, var22.field_o << 4, -this.field_D << 10, 4096);
          QuickChatPhraseRepository.popRasterState(1);
          ImageProducerRasterBuffer.field_l.drawAdditive(-var22.field_n + var5, -var22.field_o + var6, 256);
          return;
        }
        field_C = (String) null;
        var8Lifetime1 = this.field_H.getValidationStatus((byte) 45);
        if (var8Lifetime1 == AnimatedScoreTallyPhase.field_h) {
          var15 = KeyboardFrameStateSupport.field_b[0];
          var9Lifetime1 = var15.field_n << 1;
          var10Lifetime1 = var15.field_o << 1;
          if (null != ImageProducerRasterBuffer.field_l &&
            var9Lifetime1 <= ImageProducerRasterBuffer.field_l.field_l &&
            ImageProducerRasterBuffer.field_l.field_u >= var10Lifetime1) {
            PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, ImageProducerRasterBuffer.field_l);
            SoftwareRasterizer.clearRaster();
          } else {
            ImageProducerRasterBuffer.field_l = new RgbSprite(var9Lifetime1, var10Lifetime1);
            PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, ImageProducerRasterBuffer.field_l);
          }
          var15.drawRotatedAbout(112, 144, var15.field_n << 4, var15.field_o << 4, -this.field_D << 10, 4096);
          QuickChatPhraseRepository.popRasterState(1);
          ImageProducerRasterBuffer.field_l.drawAdditive(-var15.field_n + var5, -var15.field_o + var6, 256);
          return;
        }
        if (var8Lifetime1 != SurvivalBonus.field_h) {
          if (var8Lifetime1 == AccountDialogActions.field_c) {
            var17 = KeyboardFrameStateSupport.field_b[2];
            var17.drawAdditive(-(var17.field_l >> 1) + var5, -(var17.field_u >> 1) + var6, 256);
            return;
          }
          if (GzipDecompressor.field_b != var8Lifetime1) {
            return;
          }
          var18 = KeyboardFrameStateSupport.field_b[1];
          var18.drawAdditive(-(var18.field_l >> 1) + var5, -(var18.field_u >> 1) + var6, 256);
          return;
        }
        var16 = KeyboardFrameStateSupport.field_b[0];
        var14 = var16;
        var9Lifetime2 = var16.field_n << 1;
        var10Lifetime2 = var16.field_o << 1;
        if (null != ImageProducerRasterBuffer.field_l &&
          var9Lifetime2 <= ImageProducerRasterBuffer.field_l.field_l &&
          ImageProducerRasterBuffer.field_l.field_u >= var10Lifetime2) {
          PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, ImageProducerRasterBuffer.field_l);
          SoftwareRasterizer.clearRaster();
        } else {
          ImageProducerRasterBuffer.field_l = new RgbSprite(var9Lifetime2, var10Lifetime2);
          PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, ImageProducerRasterBuffer.field_l);
        }
        var16.drawRotatedAbout(112, 144, var16.field_n << 4, var16.field_o << 4, -this.field_D << 10, 4096);
        QuickChatPhraseRepository.popRasterState(1);
        ImageProducerRasterBuffer.field_l.drawAdditive(-var16.field_n + var5, -var16.field_o + var6, 256);
    }

    static {
        field_E = new QuickChatParameterType(8, 0, 4, 1);
        field_C = "To Customer Support";
        field_I = 0;
    }
}
