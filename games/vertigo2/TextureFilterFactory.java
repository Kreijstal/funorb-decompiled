/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextureFilterFactory implements QuickChatArchiveMarker {
    static int field_b;
    static String field_c;
    static int field_a;

    final static TextureOperator createTextureFilterByOpcode(int param0, int param1) {
        ConstantMonochromeTextureFilter stackIn_82_0 = null;
        ConstantColorTextureFilter stackIn_84_0 = null;
        HorizontalGradientTextureFilter stackIn_86_0 = null;
        VerticalGradientTextureFilter stackIn_88_0 = null;
        BrickPatternTextureFilter stackIn_90_0 = null;
        BoxBlurTextureFilter stackIn_92_0 = null;
        ClampTextureFilter stackIn_94_0 = null;
        ArithmeticCombineTextureFilter stackIn_96_0 = null;
        CurveTextureFilter stackIn_98_0 = null;
        FlipTextureFilter stackIn_100_0 = null;
        ColorGradientTextureFilter stackIn_102_0 = null;
        GrayscaleTintTextureFilter stackIn_104_0 = null;
        WavePatternTextureFilter stackIn_106_0 = null;
        HashNoiseTextureFilter stackIn_108_0 = null;
        CrossPatternTextureFilter stackIn_110_0 = null;
        CellularNoiseTextureFilter stackIn_112_0 = null;
        WeaveTextureFilter stackIn_114_0 = null;
        HslAdjustmentTextureFilter stackIn_116_0 = null;
        TiledSpriteTextureFilter stackIn_118_0 = null;
        DisplacementTextureFilter stackIn_120_0 = null;
        TileTextureFilter stackIn_122_0 = null;
        MaskBlendTextureFilter stackIn_124_0 = null;
        InvertTextureFilter stackIn_126_0 = null;
        KaleidoscopeTextureFilter stackIn_128_0 = null;
        GrayscaleAverageTextureFilter stackIn_130_0 = null;
        SelectiveColorScaleTextureFilter stackIn_132_0 = null;
        RangeMaskTextureFilter stackIn_134_0 = null;
        StripePatternTextureFilter stackIn_136_0 = null;
        IrregularBrickTextureFilter stackIn_138_0 = null;
        ShapeDrawingTextureFilter stackIn_140_0 = null;
        LinearRemapTextureFilter stackIn_142_0 = null;
        MandelbrotTextureFilter stackIn_144_0 = null;
        BumpLightingTextureFilter stackIn_146_0 = null;
        NormalMapTextureFilter stackIn_148_0 = null;
        FractalNoiseTextureFilter stackIn_150_0 = null;
        SlopeMagnitudeTextureFilter stackIn_152_0 = null;
        ExternalTextureFilter stackIn_154_0 = null;
        DiagonalWaveTextureFilter stackIn_156_0 = null;
        RandomLineTextureFilter stackIn_158_0 = null;
        SpriteImageTextureFilter stackIn_160_0 = null;
        Object stackIn_162_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param0 != -39) {
            field_c = (String) null;
          }
          var2_int = param1;
          if (var2_int == 0) {
            stackIn_82_0 = new ConstantMonochromeTextureFilter();
            return (TextureOperator) ((Object) stackIn_82_0);
          }
          if (var2_int == 1) {
            stackIn_84_0 = new ConstantColorTextureFilter();
            return (TextureOperator) ((Object) stackIn_84_0);
          }
          if (var2_int == 2) {
            stackIn_86_0 = new HorizontalGradientTextureFilter();
            return (TextureOperator) ((Object) stackIn_86_0);
          }
          if (var2_int == 3) {
            stackIn_88_0 = new VerticalGradientTextureFilter();
            return (TextureOperator) ((Object) stackIn_88_0);
          }
          if (4 == var2_int) {
            stackIn_90_0 = new BrickPatternTextureFilter();
            return (TextureOperator) ((Object) stackIn_90_0);
          }
          if (var2_int == 5) {
            stackIn_92_0 = new BoxBlurTextureFilter();
            return (TextureOperator) ((Object) stackIn_92_0);
          }
          if (6 == var2_int) {
            stackIn_94_0 = new ClampTextureFilter();
            return (TextureOperator) ((Object) stackIn_94_0);
          }
          if (var2_int == 7) {
            stackIn_96_0 = new ArithmeticCombineTextureFilter();
            return (TextureOperator) ((Object) stackIn_96_0);
          }
          if (var2_int == 8) {
            stackIn_98_0 = new CurveTextureFilter();
            return (TextureOperator) ((Object) stackIn_98_0);
          }
          if (var2_int == 9) {
            stackIn_100_0 = new FlipTextureFilter();
            return (TextureOperator) ((Object) stackIn_100_0);
          }
          if (10 == var2_int) {
            stackIn_102_0 = new ColorGradientTextureFilter();
            return (TextureOperator) ((Object) stackIn_102_0);
          }
          if (var2_int == 11) {
            stackIn_104_0 = new GrayscaleTintTextureFilter();
            return (TextureOperator) ((Object) stackIn_104_0);
          }
          if (12 == var2_int) {
            stackIn_106_0 = new WavePatternTextureFilter();
            return (TextureOperator) ((Object) stackIn_106_0);
          }
          if (var2_int == 13) {
            stackIn_108_0 = new HashNoiseTextureFilter();
            return (TextureOperator) ((Object) stackIn_108_0);
          }
          if (14 == var2_int) {
            stackIn_110_0 = new CrossPatternTextureFilter();
            return (TextureOperator) ((Object) stackIn_110_0);
          }
          if (var2_int == 15) {
            stackIn_112_0 = new CellularNoiseTextureFilter();
            return (TextureOperator) ((Object) stackIn_112_0);
          }
          if (var2_int == 16) {
            stackIn_114_0 = new WeaveTextureFilter();
            return (TextureOperator) ((Object) stackIn_114_0);
          }
          if (var2_int == 17) {
            stackIn_116_0 = new HslAdjustmentTextureFilter();
            return (TextureOperator) ((Object) stackIn_116_0);
          }
          if (var2_int == 18) {
            stackIn_118_0 = new TiledSpriteTextureFilter();
            return (TextureOperator) ((Object) stackIn_118_0);
          }
          if (19 == var2_int) {
            stackIn_120_0 = new DisplacementTextureFilter();
            return (TextureOperator) ((Object) stackIn_120_0);
          }
          if (var2_int == 20) {
            stackIn_122_0 = new TileTextureFilter();
            return (TextureOperator) ((Object) stackIn_122_0);
          }
          if (var2_int == 21) {
            stackIn_124_0 = new MaskBlendTextureFilter();
            return (TextureOperator) ((Object) stackIn_124_0);
          }
          if (var2_int == 22) {
            stackIn_126_0 = new InvertTextureFilter();
            return (TextureOperator) ((Object) stackIn_126_0);
          }
          if (23 == var2_int) {
            stackIn_128_0 = new KaleidoscopeTextureFilter();
            return (TextureOperator) ((Object) stackIn_128_0);
          }
          if (24 == var2_int) {
            stackIn_130_0 = new GrayscaleAverageTextureFilter();
            return (TextureOperator) ((Object) stackIn_130_0);
          }
          if (25 == var2_int) {
            stackIn_132_0 = new SelectiveColorScaleTextureFilter();
            return (TextureOperator) ((Object) stackIn_132_0);
          }
          if (26 == var2_int) {
            stackIn_134_0 = new RangeMaskTextureFilter();
            return (TextureOperator) ((Object) stackIn_134_0);
          }
          if (var2_int == 27) {
            stackIn_136_0 = new StripePatternTextureFilter();
            return (TextureOperator) ((Object) stackIn_136_0);
          }
          if (var2_int == 28) {
            stackIn_138_0 = new IrregularBrickTextureFilter();
            return (TextureOperator) ((Object) stackIn_138_0);
          }
          if (29 == var2_int) {
            stackIn_140_0 = new ShapeDrawingTextureFilter();
            return (TextureOperator) ((Object) stackIn_140_0);
          }
          if (30 == var2_int) {
            stackIn_142_0 = new LinearRemapTextureFilter();
            return (TextureOperator) ((Object) stackIn_142_0);
          }
          if (var2_int == 31) {
            stackIn_144_0 = new MandelbrotTextureFilter();
            return (TextureOperator) ((Object) stackIn_144_0);
          }
          if (var2_int == 32) {
            stackIn_146_0 = new BumpLightingTextureFilter();
            return (TextureOperator) ((Object) stackIn_146_0);
          }
          if (33 == var2_int) {
            stackIn_148_0 = new NormalMapTextureFilter();
            return (TextureOperator) ((Object) stackIn_148_0);
          }
          if (var2_int == 34) {
            stackIn_150_0 = new FractalNoiseTextureFilter();
            return (TextureOperator) ((Object) stackIn_150_0);
          }
          if (var2_int == 35) {
            stackIn_152_0 = new SlopeMagnitudeTextureFilter();
            return (TextureOperator) ((Object) stackIn_152_0);
          }
          if (var2_int == 36) {
            stackIn_154_0 = new ExternalTextureFilter();
            return (TextureOperator) ((Object) stackIn_154_0);
          }
          if (var2_int == 37) {
            stackIn_156_0 = new DiagonalWaveTextureFilter();
            return (TextureOperator) ((Object) stackIn_156_0);
          }
          if (var2_int == 38) {
            stackIn_158_0 = new RandomLineTextureFilter();
            return (TextureOperator) ((Object) stackIn_158_0);
          }
          if (39 == var2_int) {
            stackIn_160_0 = new SpriteImageTextureFilter();
            return (TextureOperator) ((Object) stackIn_160_0);
          }
          stackIn_162_0 = null;
          return (TextureOperator) (stackIn_162_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "qf.A(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearPrivateChatFilterLabel(byte param0) {
        try {
          field_c = null;
          if (param0 > -117) {
            field_c = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "qf.B(" + param0 + ')');
        }
    }

    static {
        field_c = "Show private chat from my friends and opponents";
        field_b = 0;
    }
}
