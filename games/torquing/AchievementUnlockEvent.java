/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementUnlockEvent extends IntrusiveNode {
    static int[] field_m;
    static String field_j;
    int field_k;
    static Sprite[] field_n;
    static int field_l;

    public static void clearStaticReferences(int param0) {
        if (param0 == -36) {
          field_j = null;
          field_n = null;
          field_m = null;
          return;
        }
        AchievementUnlockEvent.clearStaticReferences(-48);
        field_j = null;
        field_n = null;
        field_m = null;
    }

    AchievementUnlockEvent(int param0) {
        this.field_k = param0;
    }

    final static TextureOperation createTextureOperation(int param0, int param1) {
        int var2;
        int var3;
        var3 = Torquing.field_u;
        var2 = param0;
        if (0 == var2) {
          return (TextureOperation) ((Object) new ConstantMonochromeTextureOperation());
        }
        if (1 == var2) {
          return (TextureOperation) ((Object) new ConstantColorTextureOperation());
        }
        if (var2 == 2) {
          return (TextureOperation) ((Object) new HorizontalCoordinateTextureOperation());
        }
        if (var2 == 3) {
          return (TextureOperation) ((Object) new VerticalCoordinateTextureOperation());
        }
        if (var2 == 4) {
          return (TextureOperation) ((Object) new BrickPatternTextureOperation());
        }
        if (var2 == 5) {
          return (TextureOperation) ((Object) new BoxBlurTextureOperation());
        }
        if (var2 == 6) {
          return (TextureOperation) ((Object) new ClampTextureOperation());
        }
        if (7 == var2) {
          return (TextureOperation) ((Object) new CombineTextureOperation());
        }
        if (var2 == 8) {
          return (TextureOperation) ((Object) new ToneCurveTextureOperation());
        }
        if (9 == var2) {
          return (TextureOperation) ((Object) new FlipTextureOperation());
        }
        if (var2 == 10) {
          return (TextureOperation) ((Object) new ColorGradientTextureOperation());
        }
        if (11 == var2) {
          return (TextureOperation) ((Object) new GrayscaleTintTextureOperation());
        }
        if (12 == var2) {
          return (TextureOperation) ((Object) new WavePatternTextureOperation());
        }
        if (var2 == 13) {
          return (TextureOperation) ((Object) new HashNoiseTextureOperation());
        }
        if (var2 == 14) {
          return (TextureOperation) ((Object) new CrossGradientTextureOperation());
        }
        if (var2 == 15) {
          return (TextureOperation) ((Object) new VoronoiTextureOperation());
        }
        if (var2 == 16) {
          return (TextureOperation) ((Object) new DiagonalTileMaskTextureOperation());
        }
        if (var2 == 17) {
          return (TextureOperation) ((Object) new HslAdjustTextureOperation());
        }
        if (var2 == 18) {
          return (TextureOperation) ((Object) new TiledSpriteTextureOperation());
        }
        if (var2 == 19) {
          return (TextureOperation) ((Object) new PolarDisplacementTextureOperation());
        }
        if (var2 == 20) {
          return (TextureOperation) ((Object) new TileTextureOperation());
        }
        if (var2 == 21) {
          return (TextureOperation) ((Object) new MaskBlendTextureOperation());
        }
        if (var2 == 22) {
          return (TextureOperation) ((Object) new InvertTextureOperation());
        }
        if (var2 == 23) {
          return (TextureOperation) ((Object) new OctantRemapTextureOperation());
        }
        if (var2 == 24) {
          return (TextureOperation) ((Object) new ColorToGrayscaleTextureOperation());
        }
        if (25 == var2) {
          return (TextureOperation) ((Object) new SelectiveColorScaleTextureOperation());
        }
        if (var2 == 26) {
          return (TextureOperation) ((Object) new ThresholdTextureOperation());
        }
        if (var2 == 27) {
          return (TextureOperation) ((Object) new StripePatternTextureOperation());
        }
        if (28 == var2) {
          return (TextureOperation) ((Object) new RandomBlockTextureOperation());
        }
        if (29 == var2) {
          return (TextureOperation) ((Object) new ShapeRasterTextureOperation());
        }
        if (var2 == 30) {
          return (TextureOperation) ((Object) new RangeRemapTextureOperation());
        }
        if (var2 == 31) {
          return (TextureOperation) ((Object) new MandelbrotTextureOperation());
        }
        if (var2 == 32) {
          return (TextureOperation) ((Object) new DirectionalLightingTextureOperation());
        }
        if (var2 == 33) {
          return (TextureOperation) ((Object) new NormalMapTextureOperation());
        }
        if (var2 == 34) {
          return (TextureOperation) ((Object) new PerlinNoiseTextureOperation());
        }
        if (var2 == 35) {
          return (TextureOperation) ((Object) new SlopeMagnitudeTextureOperation());
        }
        if (36 == var2) {
          return (TextureOperation) ((Object) new TextureSampleOperation());
        }
        if (37 == var2) {
          return (TextureOperation) ((Object) new CrossedWaveMaskTextureOperation());
        }
        if (var2 == 38) {
          return (TextureOperation) ((Object) new RandomLineTextureOperation());
        }
        if (var2 == 39) {
          return (TextureOperation) ((Object) new SpriteSampleTextureOperation());
        }
        if (param1 == 37) {
          return null;
        }
        return (TextureOperation) null;
    }

    static {
        field_m = new int[4];
    }
}
