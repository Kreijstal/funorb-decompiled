/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AnimationFrameSet extends DualLinkNode {
    private byte[][] field_u;
    private int field_v;
    AnimationFrame[] field_t;

    final boolean loadAnimationFrames(byte param0) {
        int var2;
        int var3_int;
        IntrusiveDeque var3;
        int var4;
        int var6;
        PacketBuffer var8;
        int var9;
        Object var10;
        AnimationSkeleton var11;
        int var12;
        Archive var13;
        int var14;
        PacketBuffer var17;
        int[] var28;
        byte[] var29;
        int[] var30;
        byte[] var31;
        int var3_intLifetime1;
        int var6Lifetime1;
        var12 = Vertigo2.field_L ? 1 : 0;
        if (this.field_t != null) {
          return true;
        }
        if (null == this.field_u) {
          if (!ReflectionCheckRequest.field_r.tryLoadGroup(11321, this.field_v)) {
            return false;
          }
          var28 = ReflectionCheckRequest.field_r.getFileIds(0, this.field_v);
          this.field_u = new byte[var28.length][];
          for (var3_int = 0; var28.length > var3_int; var3_int++) {
            this.field_u[var3_int] = ReflectionCheckRequest.field_r.getFile(this.field_v, var28[var3_int], (byte) -107);
          }
        }
        var2 = 1;
        var14 = 0;
        var3_intLifetime1 = var14;
        while (this.field_u.length > var14) {
          var29 = this.field_u[var14];
          var17 = new PacketBuffer(var29);
          var17.position = 1;
          var6 = var17.readUnsignedShort((byte) -11);
          var2 = var2 != 0 & OutgoingPlayerInputQueue.field_b.tryLoadFlatFile(var6, (byte) -124) ? 1 : 0;
          var14++;
        }
        if (param0 < 68) {
          var13 = (Archive) null;
          AnimationFrameSet.loadGameplayModels((Archive) null, (byte) -11);
        }
        if (var2 == 0) {
          return false;
        }
        var3 = new IntrusiveDeque();
        var4 = ReflectionCheckRequest.field_r.getFileCapacity(this.field_v, (byte) -47);
        this.field_t = new AnimationFrame[var4];
        var30 = ReflectionCheckRequest.field_r.getFileIds(0, this.field_v);
        for (var6Lifetime1 = 0; var30.length > var6Lifetime1; var6Lifetime1++) {
          var31 = this.field_u[var6Lifetime1];
          var8 = new PacketBuffer(var31);
          var8.position = 1;
          var9 = var8.readUnsignedShort((byte) -11);
          var10 = null;
          var11 = (AnimationSkeleton) (var3.beginBackward((byte) 100));
          while (var11 != null) {
            if (var11.field_x != var9) {
              var11 = (AnimationSkeleton) (var3.nextBackward(68));
              continue;
            }
            var10 = var11;
            break;
          }
          if (var10 == null) {
            var10 = new AnimationSkeleton(var9, OutgoingPlayerInputQueue.field_b.getFlatFile(true, var9));
            var3.addFirst((IntrusiveNode) (var10), false);
          }
          this.field_t[var30[var6Lifetime1]] = new AnimationFrame(var31, (AnimationSkeleton) (var10));
        }
        this.field_u = (byte[][]) null;
        return true;
    }

    final static void loadGameplayModels(Archive param0, byte param1) {
        Model[] dupTemp$0 = null;
        Model dupTemp$1 = null;
        Model[] arrayValue$2 = null;
        Model[] dupTemp$3 = null;
        Model dupTemp$4 = null;
        Model[] arrayValue$5 = null;
        Model[] dupTemp$6 = null;
        Model dupTemp$7 = null;
        Model[] arrayValue$8 = null;
        Model[] dupTemp$9 = null;
        Model dupTemp$10 = null;
        Model[] arrayValue$11 = null;
        Model[] dupTemp$12 = null;
        Model dupTemp$13 = null;
        Model[] arrayValue$14 = null;
        Model[] dupTemp$15 = null;
        Model dupTemp$16 = null;
        Model[] arrayValue$17 = null;
        Model[] dupTemp$18 = null;
        Model dupTemp$19 = null;
        Model[] arrayValue$20 = null;
        Model[] arrayValue$21 = null;
        Model[] var9 = null;
        Model[] var2 = null;
        int var3_int = 0;
        Model[] dupTemp$22 = null;
        Model dupTemp$23 = null;
        Model[] arrayValue$24 = null;
        Model[] dupTemp$25 = null;
        Model dupTemp$26 = null;
        Model[] arrayValue$27 = null;
        Model[] dupTemp$28 = null;
        Model dupTemp$29 = null;
        Model[] arrayValue$30 = null;
        Model[] dupTemp$31 = null;
        Model dupTemp$32 = null;
        Model[] arrayValue$33 = null;
        Model[] dupTemp$34 = null;
        Model dupTemp$35 = null;
        Model[] arrayValue$36 = null;
        Model[] dupTemp$37 = null;
        Model dupTemp$38 = null;
        Model[] arrayValue$39 = null;
        Model var3 = null;
        Model var4 = null;
        Model var5 = null;
        int var6 = 0;
        Model var10 = null;
        SoftwareModelMesh[] dupTemp$40 = null;
        SoftwareModelMesh dupTemp$41 = null;
        SoftwareModelMesh[] arrayValue$42 = null;
        Model var11 = null;
        Model var12 = null;
        Model var13 = null;
        SoftwareModelMesh[] dupTemp$43 = null;
        SoftwareModelMesh dupTemp$44 = null;
        SoftwareModelMesh[] arrayValue$45 = null;
        Model var14 = null;
        SoftwareModelMesh[] dupTemp$46 = null;
        SoftwareModelMesh dupTemp$47 = null;
        SoftwareModelMesh[] arrayValue$48 = null;
        Model var15 = null;
        SoftwareModelMesh[] dupTemp$49 = null;
        SoftwareModelMesh dupTemp$50 = null;
        SoftwareModelMesh[] arrayValue$51 = null;
        Model var16 = null;
        SoftwareModelMesh[] dupTemp$52 = null;
        SoftwareModelMesh dupTemp$53 = null;
        SoftwareModelMesh[] arrayValue$54 = null;
        Model var17 = null;
        Model var18 = null;
        Model var19 = null;
        SoftwareModelMesh[] dupTemp$55 = null;
        SoftwareModelMesh dupTemp$56 = null;
        SoftwareModelMesh[] arrayValue$57 = null;
        Model var20 = null;
        SoftwareModelMesh[] dupTemp$58 = null;
        SoftwareModelMesh dupTemp$59 = null;
        SoftwareModelMesh[] arrayValue$60 = null;
        Model var21 = null;
        Model var22 = null;
        Model var23 = null;
        Model var24 = null;
        Model var25 = null;
        Model var26 = null;
        Model var27 = null;
        Model var28 = null;
        Model var29 = null;
        Model var30 = null;
        Model var31 = null;
        Model var32 = null;
        Model var33 = null;
        Model var34 = null;
        Model var35 = null;
        Model var36 = null;
        Model var37 = null;
        Model var38 = null;
        Model var39 = null;
        Model var40 = null;
        Model var41 = null;
        Model var42 = null;
        Model var43 = null;
        SoftwareModelMesh[] dupTemp$61 = null;
        SoftwareModelMesh dupTemp$62 = null;
        SoftwareModelMesh[] arrayValue$63 = null;
        Model var44 = null;
        SoftwareModelMesh[] dupTemp$64 = null;
        SoftwareModelMesh dupTemp$65 = null;
        SoftwareModelMesh[] arrayValue$66 = null;
        SoftwareModelMesh[] arrayValue$67 = null;
        SoftwareModelMesh[] arrayValue$68 = null;
        int var7 = Vertigo2.field_L ? 1 : 0;
        try {
          EmailAndPasswordLoginRequest.field_j[3][0] = new SoftwareModelMesh(Model.load(param0, "", "blocks/std_block_blue"), 110, 1560, 10, -10, -5);
          EmailAndPasswordLoginRequest.field_j[4][0] = new SoftwareModelMesh(Model.load(param0, "", "blocks/std_block_purple"), 110, 1560, 10, -10, -5);
          EmailAndPasswordLoginRequest.field_j[2][0] = new SoftwareModelMesh(Model.load(param0, "", "character/fan_block_purple"), 110, 1560, 10, -10, -5);
          EmailAndPasswordLoginRequest.field_j[1][0] = new SoftwareModelMesh(Model.load(param0, "", "character/fan_block_blue"), 110, 1560, 10, -10, -5);
          EmailAndPasswordLoginRequest.field_j[3][1] = new SoftwareModelMesh(Model.load(param0, "", "blocks/low_poly/std_block_blue_lp"), 110, 1560, 10, -10, -5);
          EmailAndPasswordLoginRequest.field_j[4][1] = new SoftwareModelMesh(Model.load(param0, "", "blocks/low_poly/std_block_purple_lp"), 110, 1560, 10, -10, -5);
          EmailAndPasswordLoginRequest.field_j[2][1] = new SoftwareModelMesh(Model.load(param0, "", "character/fan_block_purple_lp"), 110, 1560, 10, -10, -5);
          EmailAndPasswordLoginRequest.field_j[1][1] = new SoftwareModelMesh(Model.load(param0, "", "character/fan_block_blue_lp"), 110, 1560, 10, -10, -5);
          HighscoreSummaryRow.field_a[0][0] = Model.load(param0, "", "character/vertigo_char_nopaint");
          HighscoreSummaryRow.field_a[1][0] = Model.load(param0, "", "character/vertigo_char_01");
          HighscoreSummaryRow.field_a[2][0] = Model.load(param0, "", "character/vertigo_char_01_blue");
          HighscoreSummaryRow.field_a[3][0] = Model.load(param0, "", "character/vertigo_char_jetp_nopaint");
          HighscoreSummaryRow.field_a[4][0] = Model.load(param0, "", "character/vertigo_char_jetp_paint");
          HighscoreSummaryRow.field_a[5][0] = Model.load(param0, "", "character/vertigo_char_jetp_paint_blue");
          dupTemp$0 = HighscoreSummaryRow.field_a[6];
          dupTemp$1 = Model.load(param0, "", "character/vertigo_char_01_skul_nopaint");
          arrayValue$2 = HighscoreSummaryRow.field_a[6];
          dupTemp$0[0] = dupTemp$1;
          arrayValue$2[1] = dupTemp$1;
          dupTemp$3 = HighscoreSummaryRow.field_a[7];
          dupTemp$4 = Model.load(param0, "", "character/vertigo_char_01_skull");
          arrayValue$5 = HighscoreSummaryRow.field_a[7];
          dupTemp$3[0] = dupTemp$4;
          arrayValue$5[1] = dupTemp$4;
          dupTemp$6 = HighscoreSummaryRow.field_a[8];
          dupTemp$7 = Model.load(param0, "", "character/vertigo_char_01_skull_blue_paint");
          arrayValue$8 = HighscoreSummaryRow.field_a[8];
          dupTemp$6[0] = dupTemp$7;
          arrayValue$8[1] = dupTemp$7;
          dupTemp$9 = HighscoreSummaryRow.field_a[10];
          dupTemp$10 = Model.load(param0, "", "character/vertigo_char_01_skull_blue_paint");
          arrayValue$11 = HighscoreSummaryRow.field_a[10];
          dupTemp$9[0] = dupTemp$10;
          arrayValue$11[1] = dupTemp$10;
          dupTemp$12 = HighscoreSummaryRow.field_a[9];
          dupTemp$13 = Model.load(param0, "", "character/vertigo_char_skull_jetp_paint_blue");
          arrayValue$14 = HighscoreSummaryRow.field_a[9];
          dupTemp$12[0] = dupTemp$13;
          arrayValue$14[1] = dupTemp$13;
          dupTemp$15 = HighscoreSummaryRow.field_a[12];
          dupTemp$16 = Model.load(param0, "", "character/vertigo_char_01_skull_jetp_paint");
          arrayValue$17 = HighscoreSummaryRow.field_a[12];
          dupTemp$15[0] = dupTemp$16;
          arrayValue$17[1] = dupTemp$16;
          dupTemp$18 = HighscoreSummaryRow.field_a[11];
          dupTemp$19 = Model.load(param0, "", "character/vertigo_char_01_ghost");
          arrayValue$20 = HighscoreSummaryRow.field_a[11];
          arrayValue$21 = HighscoreSummaryRow.field_a[11];
          dupTemp$18[0] = dupTemp$19;
          arrayValue$21[1] = dupTemp$19;
          arrayValue$20[1] = dupTemp$19;
          HighscoreSummaryRow.field_a[0][1] = Model.load(param0, "", "character/vertigo_char_nopaint_P2");
          HighscoreSummaryRow.field_a[1][1] = Model.load(param0, "", "character/vertigo_char_01_P2");
          HighscoreSummaryRow.field_a[2][1] = Model.load(param0, "", "character/vertigo_char_01_blue_P2");
          HighscoreSummaryRow.field_a[3][1] = Model.load(param0, "", "character/vertigo_char_jetp_nopaint_P2");
          HighscoreSummaryRow.field_a[4][1] = Model.load(param0, "", "character/vertigo_char_jetp_paint_P2");
          HighscoreSummaryRow.field_a[5][1] = Model.load(param0, "", "character/vertigo_char_jetp_paint_blue_P2");
          ShapeDrawingTextureFilter.field_A = Model.load(param0, "", "character/dynamite");
          AccountServiceResult.field_d[0] = Model.load(param0, "", "character/vertigo_blobs");
          AccountServiceResult.field_d[1] = Model.load(param0, "", "character/vertigo_blobs_blue");
          SpriteTextureMeshRenderer.field_c = Model.load(param0, "", "character/flame");
          Model.load(param0, "", "character/death_block");
          TextureMaterialProperties.field_e = Model.load(param0, "", "character/death_block_electric");
          CheckboxLabelStyle.field_p = Model.load(param0, "", "character/mouth");
          RichTextLayout.field_u = Model.load(param0, "", "character/spikes");
          SpriteState.field_v = Model.load(param0, "", "character/char_shadow");
          var9 = new Model[2];
          var2 = var9;
          var2[1] = SpriteTextureMeshRenderer.field_c;
          for (var3_int = 0; var3_int < 2; var3_int++) {
            var2[0] = HighscoreSummaryRow.field_a[3][var3_int];
            HighscoreSummaryRow.field_a[3][var3_int] = new Model(var9, 2);
            var2[0] = HighscoreSummaryRow.field_a[4][var3_int];
            HighscoreSummaryRow.field_a[4][var3_int] = new Model(var9, 2);
            var2[0] = HighscoreSummaryRow.field_a[5][var3_int];
            HighscoreSummaryRow.field_a[5][var3_int] = new Model(var9, 2);
          }
          var2[1] = CheckboxLabelStyle.field_p;
          var2[0] = HighscoreSummaryRow.field_a[6][0];
          dupTemp$22 = HighscoreSummaryRow.field_a[6];
          dupTemp$23 = new Model(var9, 2);
          arrayValue$24 = HighscoreSummaryRow.field_a[6];
          dupTemp$22[0] = dupTemp$23;
          arrayValue$24[1] = dupTemp$23;
          var2[0] = HighscoreSummaryRow.field_a[7][0];
          dupTemp$25 = HighscoreSummaryRow.field_a[7];
          dupTemp$26 = new Model(var9, 2);
          arrayValue$27 = HighscoreSummaryRow.field_a[7];
          dupTemp$25[0] = dupTemp$26;
          arrayValue$27[1] = dupTemp$26;
          var2[0] = HighscoreSummaryRow.field_a[8][0];
          dupTemp$28 = HighscoreSummaryRow.field_a[8];
          dupTemp$29 = new Model(var9, 2);
          arrayValue$30 = HighscoreSummaryRow.field_a[8];
          dupTemp$28[0] = dupTemp$29;
          arrayValue$30[1] = dupTemp$29;
          var2[0] = HighscoreSummaryRow.field_a[10][0];
          dupTemp$31 = HighscoreSummaryRow.field_a[10];
          dupTemp$32 = new Model(var9, 2);
          arrayValue$33 = HighscoreSummaryRow.field_a[10];
          dupTemp$31[0] = dupTemp$32;
          arrayValue$33[1] = dupTemp$32;
          var2[0] = HighscoreSummaryRow.field_a[9][0];
          dupTemp$34 = HighscoreSummaryRow.field_a[9];
          dupTemp$35 = new Model(var9, 2);
          arrayValue$36 = HighscoreSummaryRow.field_a[9];
          dupTemp$34[0] = dupTemp$35;
          arrayValue$36[1] = dupTemp$35;
          var2[0] = HighscoreSummaryRow.field_a[12][0];
          dupTemp$37 = HighscoreSummaryRow.field_a[12];
          dupTemp$38 = new Model(var9, 2);
          arrayValue$39 = HighscoreSummaryRow.field_a[12];
          dupTemp$37[0] = dupTemp$38;
          arrayValue$39[1] = dupTemp$38;
          MusicPatchPcmStream.field_r = Model.load(param0, "", "character/explosion");
          var3 = Model.load(param0, "", "character/debris");
          var4 = Model.load(param0, "", "character/debris_blue");
          var5 = Model.load(param0, "", "character/debris_grey");
          PlayerState.field_q[0] = Model.load(param0, "", "character/purple_block_cracked_for_anim");
          JaggrabClient.field_f[0] = Model.load(param0, "", "character/blue_block_cracked_for_anim");
          StartupProgressTracker.field_a[0] = Model.load(param0, "", "character/grey_block_cracked_for_anim");
          PlayerState.field_q[1] = Model.load(param0, "", "character/purple_block_cracked_for_anim_lp");
          JaggrabClient.field_f[1] = Model.load(param0, "", "character/blue_block_cracked_for_anim_lp");
          StartupProgressTracker.field_a[1] = Model.load(param0, "", "character/grey_block_cracked_for_anim_lp");
          for (var6 = 0; var6 < 2; var6++) {
            var2[0] = var3;
            var2[1] = PlayerState.field_q[var6];
            PlayerState.field_q[var6] = new Model(var9, 2);
            var2[0] = var4;
            var2[1] = JaggrabClient.field_f[var6];
            JaggrabClient.field_f[var6] = new Model(var9, 2);
            var2[0] = var5;
            var2[1] = StartupProgressTracker.field_a[var6];
            StartupProgressTracker.field_a[var6] = new Model(var9, 2);
          }
          var10 = Model.load(param0, "", "game_object_models/paint_bucket_purple");
          dupTemp$40 = EmailAndPasswordLoginRequest.field_j[5];
          dupTemp$41 = new SoftwareModelMesh(var10, 110, 1560, 10, -10, -5);
          arrayValue$42 = EmailAndPasswordLoginRequest.field_j[5];
          dupTemp$40[0] = dupTemp$41;
          arrayValue$42[1] = dupTemp$41;
          var11 = Model.load(param0, "", "blocks/bomb_block");
          EmailAndPasswordLoginRequest.field_j[8][0] = new SoftwareModelMesh(var11, 110, 1560, 10, -10, -5);
          var12 = Model.load(param0, "", "blocks/low_poly/bomb_block_lp");
          EmailAndPasswordLoginRequest.field_j[8][1] = new SoftwareModelMesh(var12, 110, 1560, 10, -10, -5);
          var13 = Model.load(param0, "", "game_object_models/compass");
          dupTemp$43 = EmailAndPasswordLoginRequest.field_j[9];
          dupTemp$44 = new SoftwareModelMesh(var13, 110, 1560, 10, -10, -5);
          arrayValue$45 = EmailAndPasswordLoginRequest.field_j[9];
          dupTemp$43[0] = dupTemp$44;
          arrayValue$45[1] = dupTemp$44;
          var14 = Model.load(param0, "", "game_object_models/paint_bucket_blue");
          dupTemp$46 = EmailAndPasswordLoginRequest.field_j[10];
          dupTemp$47 = new SoftwareModelMesh(var14, 110, 1560, 10, -10, -5);
          arrayValue$48 = EmailAndPasswordLoginRequest.field_j[10];
          dupTemp$46[0] = dupTemp$47;
          arrayValue$48[1] = dupTemp$47;
          var15 = Model.load(param0, "", "game_object_models/dynamite");
          dupTemp$49 = EmailAndPasswordLoginRequest.field_j[11];
          dupTemp$50 = new SoftwareModelMesh(var15, 110, 1560, 10, -10, -5);
          arrayValue$51 = EmailAndPasswordLoginRequest.field_j[11];
          dupTemp$49[0] = dupTemp$50;
          arrayValue$51[1] = dupTemp$50;
          var16 = Model.load(param0, "", "game_object_models/100_coin");
          dupTemp$52 = EmailAndPasswordLoginRequest.field_j[12];
          dupTemp$53 = new SoftwareModelMesh(var16, 110, 1560, 10, -10, -5);
          arrayValue$54 = EmailAndPasswordLoginRequest.field_j[12];
          dupTemp$52[0] = dupTemp$53;
          arrayValue$54[1] = dupTemp$53;
          var17 = Model.load(param0, "", "blocks/blocking_block");
          EmailAndPasswordLoginRequest.field_j[17][0] = new SoftwareModelMesh(var17, 110, 1560, 10, -10, -5);
          var18 = Model.load(param0, "", "blocks/low_poly/blocking_block_lp");
          EmailAndPasswordLoginRequest.field_j[17][1] = new SoftwareModelMesh(var18, 110, 1560, 10, -10, -5);
          Bzip2State.field_i = Model.load(param0, "", "character/portal_block_purple");
          EmailAndPasswordLoginRequest.field_j[7][0] = new SoftwareModelMesh(Bzip2State.field_i, 110, 1560, 10, -10, -5);
          Bzip2State.field_i = Model.load(param0, "", "character/portal_block_purple_lp");
          EmailAndPasswordLoginRequest.field_j[7][1] = new SoftwareModelMesh(Bzip2State.field_i, 110, 1560, 10, -10, -5);
          var19 = Model.load(param0, "", "game_object_models/jetpack");
          dupTemp$55 = EmailAndPasswordLoginRequest.field_j[18];
          dupTemp$56 = new SoftwareModelMesh(var19, 110, 1560, 10, -10, -5);
          arrayValue$57 = EmailAndPasswordLoginRequest.field_j[18];
          dupTemp$55[0] = dupTemp$56;
          arrayValue$57[1] = dupTemp$56;
          var20 = Model.load(param0, "", "game_object_models/restart_point");
          dupTemp$58 = EmailAndPasswordLoginRequest.field_j[20];
          dupTemp$59 = new SoftwareModelMesh(var20, 110, 1560, 10, -10, -5);
          arrayValue$60 = EmailAndPasswordLoginRequest.field_j[20];
          dupTemp$58[0] = dupTemp$59;
          arrayValue$60[1] = dupTemp$59;
          var21 = Model.load(param0, "", "blocks/cracked_block");
          EmailAndPasswordLoginRequest.field_j[15][0] = new SoftwareModelMesh(var21, 110, 1560, 10, -10, -5);
          var22 = Model.load(param0, "", "blocks/low_poly/cracked_block_lp");
          EmailAndPasswordLoginRequest.field_j[15][1] = new SoftwareModelMesh(var22, 110, 1560, 10, -10, -5);
          var23 = Model.load(param0, "", "character/ice_block_cracked");
          EmailAndPasswordLoginRequest.field_j[23][0] = new SoftwareModelMesh(var23, 110, 1560, 10, -10, -5);
          if (param1 >= -25) {
            Archive var8 = (Archive) null;
            AnimationFrameSet.loadGameplayModels((Archive) null, (byte) 72);
          }
          var24 = Model.load(param0, "", "character/ice_block_cracked_lp");
          EmailAndPasswordLoginRequest.field_j[23][1] = new SoftwareModelMesh(var24, 110, 1560, 10, -10, -5);
          var25 = Model.load(param0, "", "character/ice_block_cracked_for_anim");
          EmailAndPasswordLoginRequest.field_j[28][0] = new SoftwareModelMesh(var25, 110, 1560, 10, -10, -5);
          var26 = Model.load(param0, "", "character/ice_block_cracked_for_anim_lp");
          EmailAndPasswordLoginRequest.field_j[28][1] = new SoftwareModelMesh(var26, 110, 1560, 10, -10, -5);
          var27 = Model.load(param0, "", "blocks/repel_block");
          EmailAndPasswordLoginRequest.field_j[13][0] = new SoftwareModelMesh(var27, 110, 1560, 10, -10, -5);
          var28 = Model.load(param0, "", "blocks/low_poly/repel_block_lp");
          EmailAndPasswordLoginRequest.field_j[13][1] = new SoftwareModelMesh(var28, 110, 1560, 10, -10, -5);
          var29 = Model.load(param0, "", "blocks/attract_block");
          EmailAndPasswordLoginRequest.field_j[14][0] = new SoftwareModelMesh(var29, 110, 1560, 10, -10, -5);
          var30 = Model.load(param0, "", "blocks/low_poly/attract_block_lp");
          EmailAndPasswordLoginRequest.field_j[14][1] = new SoftwareModelMesh(var30, 110, 1560, 10, -10, -5);
          var31 = Model.load(param0, "", "character/portal_block_red_purple");
          EmailAndPasswordLoginRequest.field_j[25][0] = new SoftwareModelMesh(var31, 110, 1560, 10, -10, -5);
          var32 = Model.load(param0, "", "character/portal_block_red_purple_lp");
          EmailAndPasswordLoginRequest.field_j[25][1] = new SoftwareModelMesh(var32, 110, 1560, 10, -10, -5);
          var33 = Model.load(param0, "", "character/portal_block_red_blue");
          EmailAndPasswordLoginRequest.field_j[26][0] = new SoftwareModelMesh(var33, 110, 1560, 10, -10, -5);
          var34 = Model.load(param0, "", "character/portal_block_red_blue_lp");
          EmailAndPasswordLoginRequest.field_j[26][1] = new SoftwareModelMesh(var34, 110, 1560, 10, -10, -5);
          var35 = Model.load(param0, "", "blocks/death_block");
          EmailAndPasswordLoginRequest.field_j[6][0] = new SoftwareModelMesh(var35, 110, 1560, 10, -10, -5);
          var36 = Model.load(param0, "", "character/death_block_lp");
          EmailAndPasswordLoginRequest.field_j[6][1] = new SoftwareModelMesh(var36, 110, 1560, 10, -10, -5);
          var37 = Model.load(param0, "", "blocks/unpaintable_block");
          EmailAndPasswordLoginRequest.field_j[27][0] = new SoftwareModelMesh(var37, 110, 1560, 10, -10, -5);
          var38 = Model.load(param0, "", "blocks/low_poly/unpaintable_block_lp");
          EmailAndPasswordLoginRequest.field_j[27][1] = new SoftwareModelMesh(var38, 110, 1560, 10, -10, -5);
          var39 = Model.load(param0, "", "blocks/bomb_block_flash");
          EmailAndPasswordLoginRequest.field_j[22][0] = new SoftwareModelMesh(var39, 110, 1560, 10, -10, -5);
          var40 = Model.load(param0, "", "blocks/low_poly/bomb_block_flash_lp");
          EmailAndPasswordLoginRequest.field_j[22][1] = new SoftwareModelMesh(var40, 110, 1560, 10, -10, -5);
          var41 = Model.load(param0, "", "blocks/sticky_block");
          EmailAndPasswordLoginRequest.field_j[16][0] = new SoftwareModelMesh(var41, 110, 1560, 10, -10, -5);
          var42 = Model.load(param0, "", "blocks/low_poly/sticky_block_lp");
          EmailAndPasswordLoginRequest.field_j[16][1] = new SoftwareModelMesh(var42, 110, 1560, 10, -10, -5);
          var43 = Model.load(param0, "", "game_object_models/extra_life");
          dupTemp$61 = EmailAndPasswordLoginRequest.field_j[19];
          dupTemp$62 = new SoftwareModelMesh(var43, 110, 1560, 10, -10, -5);
          arrayValue$63 = EmailAndPasswordLoginRequest.field_j[19];
          dupTemp$61[0] = dupTemp$62;
          arrayValue$63[1] = dupTemp$62;
          var44 = Model.load(param0, "", "game_object_models/skull");
          dupTemp$64 = EmailAndPasswordLoginRequest.field_j[29];
          dupTemp$65 = new SoftwareModelMesh(var44, 110, 1560, 10, -10, -5);
          arrayValue$66 = EmailAndPasswordLoginRequest.field_j[30];
          arrayValue$67 = EmailAndPasswordLoginRequest.field_j[30];
          arrayValue$68 = EmailAndPasswordLoginRequest.field_j[29];
          dupTemp$64[0] = dupTemp$65;
          arrayValue$68[1] = dupTemp$65;
          arrayValue$67[0] = dupTemp$65;
          arrayValue$66[1] = dupTemp$65;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ei.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    AnimationFrameSet(int param0) {
        this.field_v = param0;
    }

    static {
    }
}
