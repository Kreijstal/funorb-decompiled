/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RatedMatchSetupPanel extends TileEffect {
    static String field_i;
    private int field_g;
    static String[][] field_j;
    private CranberryEvent field_f;
    static String field_h;

    final boolean advanceTileEffect(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        if (this.field_g == 60) {
          MusicPatchPcmStream.playBattleSampleWithGain(192, -1, 25);
          if (param0 > 21) {
            fieldTemp$0 = this.field_g - 1;
            this.field_g = this.field_g - 1;
            if (fieldTemp$0 >= 0) {
              return false;
            }
            MusicPatchPcmStream.playBattleSampleWithGain(256, -1, 19);
            CurvePoint.prepareCreatureEffectApplications(-120, this.field_f, this.field_e);
            return true;
          }
          field_j = (String[][]) null;
          fieldTemp$1 = this.field_g - 1;
          this.field_g = this.field_g - 1;
          if (fieldTemp$1 >= 0) {
            return false;
          }
          MusicPatchPcmStream.playBattleSampleWithGain(256, -1, 19);
          CurvePoint.prepareCreatureEffectApplications(-120, this.field_f, this.field_e);
          return true;
        }
        if (param0 <= 21) {
          field_j = (String[][]) null;
          fieldTemp$2 = this.field_g - 1;
          this.field_g = this.field_g - 1;
          if (fieldTemp$2 >= 0) {
            return false;
          }
          MusicPatchPcmStream.playBattleSampleWithGain(256, -1, 19);
          CurvePoint.prepareCreatureEffectApplications(-120, this.field_f, this.field_e);
          return true;
        }
        int fieldTemp$3 = this.field_g - 1;
        this.field_g = this.field_g - 1;
        if (fieldTemp$3 >= 0) {
          return false;
        }
        MusicPatchPcmStream.playBattleSampleWithGain(256, -1, 19);
        CurvePoint.prepareCreatureEffectApplications(-120, this.field_f, this.field_e);
        return true;
    }

    RatedMatchSetupPanel(BattleScreen param0, CranberryEvent param1, int param2, int param3) {
        super(param0, param2, param3);
        try {
          this.field_f = param1;
          this.field_g = 80;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ffa.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static TextureOperator createTextureOperator(int param0, int param1) {
        int var2;
        int var3;
        var3 = BachelorFridge.field_y;
        var2 = param1;
        if (var2 == 0) {
          return (TextureOperator) ((Object) new MonochromeFillOperator());
        }
        if (var2 == 1) {
          return (TextureOperator) ((Object) new ColorFillOperator());
        }
        if (var2 == 2) {
          return (TextureOperator) ((Object) new HorizontalGradientOperator());
        }
        if (3 == var2) {
          return (TextureOperator) ((Object) new VerticalGradientOperator());
        }
        if (var2 == 4) {
          return (TextureOperator) ((Object) new BrickPatternOperator());
        }
        if (5 == var2) {
          return (TextureOperator) ((Object) new BoxBlurOperator());
        }
        if (var2 == 6) {
          return (TextureOperator) ((Object) new ClampOperator());
        }
        if (var2 == 7) {
          return (TextureOperator) ((Object) new BlendModeOperator());
        }
        if (var2 == 8) {
          return (TextureOperator) ((Object) new CurveOperator());
        }
        if (var2 == 9) {
          return (TextureOperator) ((Object) new FlipOperator());
        }
        if (var2 == 10) {
          return (TextureOperator) ((Object) new ColorGradientOperator());
        }
        if (11 == var2) {
          return (TextureOperator) ((Object) new ColorizeOperator());
        }
        if (var2 == 12) {
          return (TextureOperator) ((Object) new WaveformOperator());
        }
        if (var2 == 13) {
          return (TextureOperator) ((Object) new WhiteNoiseOperator());
        }
        if (var2 == 14) {
          return (TextureOperator) ((Object) new BevelOperator());
        }
        if (var2 == 15) {
          return (TextureOperator) ((Object) new VoronoiNoiseOperator());
        }
        if (var2 == 16) {
          return (TextureOperator) ((Object) new WeaveOperator());
        }
        if (var2 == 17) {
          return (TextureOperator) ((Object) new HslAdjustOperator());
        }
        if (18 == var2) {
          return (TextureOperator) ((Object) new SpriteTileOperator());
        }
        if (var2 == 19) {
          return (TextureOperator) ((Object) new DisplacementOperator());
        }
        if (20 == var2) {
          return (TextureOperator) ((Object) new TileOperator());
        }
        if (21 == var2) {
          return (TextureOperator) ((Object) new MaskBlendOperator());
        }
        if (var2 == 22) {
          return (TextureOperator) ((Object) new InvertOperator());
        }
        if (var2 == 23) {
          return (TextureOperator) ((Object) new KaleidoscopeOperator());
        }
        if (24 == var2) {
          return (TextureOperator) ((Object) new GrayscaleOperator());
        }
        if (var2 == 25) {
          return (TextureOperator) ((Object) new ColorKeyOperator());
        }
        if (var2 == 26) {
          return (TextureOperator) ((Object) new ThresholdOperator());
        }
        if (var2 == 27) {
          return (TextureOperator) ((Object) new StripeOperator());
        }
        if (var2 == 28) {
          return (TextureOperator) ((Object) new RandomBrickOperator());
        }
        if (var2 == 29) {
          return (TextureOperator) ((Object) new ShapeRasterizerOperator());
        }
        if (30 == var2) {
          return (TextureOperator) ((Object) new RangeOperator());
        }
        if (var2 == 31) {
          return (TextureOperator) ((Object) new MandelbrotOperator());
        }
        if (32 == var2) {
          return (TextureOperator) ((Object) new EmbossOperator());
        }
        if (var2 == 33) {
          return (TextureOperator) ((Object) new NormalMapOperator());
        }
        if (var2 == 34) {
          return (TextureOperator) ((Object) new PerlinNoiseOperator());
        }
        if (35 == var2) {
          return (TextureOperator) ((Object) new EdgeDetectOperator());
        }
        if (var2 == 36) {
          return (TextureOperator) ((Object) new TextureSampleOperator());
        }
        if (var2 == 37) {
          return (TextureOperator) ((Object) new CrossedSineBandsOperator());
        }
        if (38 == var2) {
          return (TextureOperator) ((Object) new LineNoiseOperator());
        }
        if (var2 == 39) {
          return (TextureOperator) ((Object) new SpriteSampleOperator());
        }
        if (param0 == -16) {
          return null;
        }
        field_i = (String) null;
        return null;
    }

    final static void queueAccountPageAction(String param0, int param1) {
        try {
          DropTargetWidgetContainer.field_D = param0;
          FridgeDirtLevelState.queueAccountUiAction(param1, 8192);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ffa.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        int var4 = (400 + (-(this.field_g * 655360) + 52428800 >> 16)) * this.field_g / 80;
        if (param1) {
          DelegatingCanvas.field_c.drawWithOpacity(param2, param0 + (-var4 - 64), 192);
          return;
        }
    }

    public static void clearRatedMatchSetupCaptions(int param0) {
        field_j = (String[][]) null;
        field_h = null;
        field_i = null;
        if (param0 != 22533) {
          String var2 = (String) null;
          RatedMatchSetupPanel.queueAccountPageAction((String) null, -3);
        }
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        if (param1 != 0) {
          this.drawTileEffectUnderlay(-61, 93, 65);
        }
    }

    static {
        field_i = "Only show game chat from my friends";
        field_h = "Here you can set up a rated game. If you win, your rating will go up. If<nbsp>you lose, it will go down!<br><br>Please specify your preferences and click '<%0>'. Our system will then attempt to find a suitable opponent in under a minute, depending on how busy the lobby<nbsp>is.<br><br>This is an excellent way to get to know new people!";
    }
}
