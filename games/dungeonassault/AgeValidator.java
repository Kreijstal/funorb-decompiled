/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AgeValidator extends TextFieldValidator {
    static String field_r;
    static int[] field_o;
    static boolean field_s;
    static int field_p;
    static String field_q;
    static String field_n;
    static String field_m;

    final static void initializeMenuChoiceLabels(int param0) {
        int var4_int = 0;
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        String[][] var1 = null;
        RuntimeException var1_ref = null;
        String[][] var2 = null;
        String var3_ref_String = null;
        int var3 = 0;
        String var4 = null;
        String var5 = null;
        int var6 = 0;
        int var8 = 0;
        RaiderDefinition[] var9 = null;
        RaiderDefinition var10 = null;
        String var3_ref_StringLifetime1;
        String var3_ref_StringLifetime2;
        String var3_ref_StringLifetime3;
        String var3_ref_StringLifetime4;
        String var3_ref_StringLifetime5;
        String var3_ref_StringLifetime6;
        String var3_ref_StringLifetime7;
        String var3_ref_StringLifetime8;
        String var3_ref_StringLifetime9;
        String var3_ref_StringLifetime10;
        String var3_ref_StringLifetime11;
        String var3_ref_StringLifetime12;
        String var3_ref_StringLifetime13;
        String var3_ref_StringLifetime14;
        String var3_ref_StringLifetime15;
        String var3_ref_StringLifetime16;
        String var3_ref_StringLifetime17;
        String var3_ref_StringLifetime18;
        String var3_ref_StringLifetime19;
        String var3_ref_StringLifetime20;
        String var3_ref_StringLifetime21;
        String var3_ref_StringLifetime22;
        String var3_ref_StringLifetime23;
        String var3_ref_StringLifetime24;
        String var3_ref_StringLifetime25;
        String var3_ref_StringLifetime26;
        String var3_ref_StringLifetime27;
        String var3_ref_StringLifetime28;
        String var3_ref_StringLifetime29;
        String var3_ref_StringLifetime30;
        String var3_ref_StringLifetime31;
        String var3_ref_StringLifetime32;
        String var3_ref_StringLifetime33;
        String var3_ref_StringLifetime34;
        String var3_ref_StringLifetime35;
        String var3_ref_StringLifetime36;
        String var3_ref_StringLifetime37;
        String var3_ref_StringLifetime38;
        String var3_ref_StringLifetime39;
        String var3_ref_StringLifetime40;
        String var3_ref_StringLifetime41;
        String var3_ref_StringLifetime42;
        String var3_ref_StringLifetime43;
        String var3_ref_StringLifetime44;
        String var3_ref_StringLifetime45;
        String var3_ref_StringLifetime46;
        String var3_ref_StringLifetime47;
        String var3_ref_StringLifetime48;
        String var3_ref_StringLifetime49;
        String var3_ref_StringLifetime50;
        String var3_ref_StringLifetime51;
        String var3_ref_StringLifetime52;
        String var3_ref_StringLifetime53;
        String var3_ref_StringLifetime54;
        String var3_ref_StringLifetime55;
        String var3_ref_StringLifetime56;
        String var3_ref_StringLifetime57;
        String var3_ref_StringLifetime58;
        String var3_ref_StringLifetime59;
        String var3_ref_StringLifetime60;
        String var3_ref_StringLifetime61;
        String var3_ref_StringLifetime62;
        String var3_ref_StringLifetime63;
        String var3_ref_StringLifetime64;
        String var3_ref_StringLifetime65;
        String var3_ref_StringLifetime66;
        String var3_ref_StringLifetime67;
        String var3_ref_StringLifetime68;
        String var3_ref_StringLifetime69;
        String var3_ref_StringLifetime70;
        String var3_ref_StringLifetime71;
        String var4Lifetime1;
        String var4Lifetime2;
        String var4Lifetime3;
        String var4Lifetime4;
        String var4Lifetime5;
        String var4Lifetime6;
        String var4Lifetime7;
        String var4Lifetime8;
        String var4Lifetime9;
        String var4Lifetime10;
        String var4Lifetime11;
        String var4Lifetime12;
        String var4Lifetime13;
        String var4Lifetime14;
        String var4Lifetime15;
        String var4Lifetime16;
        String var4Lifetime17;
        String var4Lifetime18;
        String var4Lifetime19;
        String var4Lifetime20;
        String var4Lifetime21;
        String var4Lifetime22;
        String var4Lifetime23;
        String var4Lifetime24;
        String var4Lifetime25;
        String var4Lifetime26;
        String var4Lifetime27;
        String var4Lifetime28;
        String var4Lifetime29;
        String var4Lifetime30;
        String var4Lifetime31;
        String var4Lifetime32;
        String var4Lifetime33;
        String var4Lifetime34;
        String var4Lifetime35;
        String var4Lifetime36;
        String var4Lifetime37;
        String var4Lifetime38;
        String var4Lifetime39;
        String var4Lifetime40;
        String var4Lifetime41;
        String var4Lifetime42;
        String var4Lifetime43;
        String var4Lifetime44;
        String var4Lifetime45;
        String var4Lifetime46;
        String var4Lifetime47;
        String var4Lifetime48;
        String var4Lifetime49;
        String var4Lifetime50;
        String var4Lifetime51;
        String var4Lifetime52;
        String var4Lifetime53;
        String var4Lifetime54;
        String var4Lifetime55;
        String var4Lifetime56;
        String var4Lifetime57;
        String var4Lifetime58;
        String var4Lifetime59;
        String var4Lifetime60;
        String var4Lifetime61;
        String var4Lifetime62;
        String var4Lifetime63;
        String var4Lifetime64;
        String var4Lifetime65;
        String var4Lifetime66;
        String var4Lifetime67;
        String var4Lifetime68;
        String var4Lifetime69;
        String var4Lifetime70;
        String var4Lifetime71;
        String var5Lifetime1;
        String var5Lifetime2;
        String var5Lifetime3;
        String var5Lifetime4;
        String var5Lifetime5;
        String var5Lifetime6;
        String var5Lifetime7;
        String var5Lifetime8;
        String var5Lifetime9;
        String var5Lifetime10;
        String var5Lifetime11;
        String var5Lifetime12;
        String var5Lifetime13;
        String var5Lifetime14;
        String var5Lifetime15;
        String var5Lifetime16;
        String var5Lifetime17;
        String var5Lifetime18;
        String var5Lifetime19;
        String var5Lifetime20;
        String var5Lifetime21;
        String var5Lifetime22;
        String var5Lifetime23;
        String var5Lifetime24;
        String var5Lifetime25;
        String var5Lifetime26;
        String var5Lifetime27;
        String var5Lifetime28;
        String var5Lifetime29;
        String var5Lifetime30;
        String var5Lifetime31;
        String var5Lifetime32;
        String var5Lifetime33;
        String var5Lifetime34;
        String var5Lifetime35;
        String var5Lifetime36;
        String var5Lifetime37;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var3Lifetime4;
        var8 = DungeonAssault.field_K;
        try {
          if (DualLinkNode.field_m != null) {
            return;
          }
          DualLinkNode.field_m = new String[29];
          DualLinkNode.field_m[0] = DungeonSoundEffectPlayback.field_q.toUpperCase();
          DualLinkNode.field_m[1] = RaidMusicPlayback.field_b.toUpperCase();
          DualLinkNode.field_m[2] = DisplayNameAvailabilityCheck.field_c.toUpperCase();
          DualLinkNode.field_m[3] = RaidMusicPlayback.field_b.toUpperCase();
          DualLinkNode.field_m[4] = ResizableModalDialog.field_W.toUpperCase();
          DualLinkNode.field_m[5] = StripedProgressWidget.field_C.toUpperCase();
          DualLinkNode.field_m[6] = StableScreenAssets.field_a.toUpperCase();
          DualLinkNode.field_m[7] = QueuedBinaryServiceSubmission.field_m.toUpperCase();
          DualLinkNode.field_m[8] = DungeonAssetInitialization.field_a.toUpperCase();
          DualLinkNode.field_m[9] = LoginDialogState.field_d.toUpperCase();
          DualLinkNode.field_m[10] = null;
          DualLinkNode.field_m[11] = RaidTargetSelectionState.field_d.toUpperCase();
          DualLinkNode.field_m[12] = LoginIdentifier.field_h.toUpperCase();
          DualLinkNode.field_m[13] = VerticalScrollbar.field_B.toUpperCase();
          DualLinkNode.field_m[14] = HuffmanDecoder.field_a.toUpperCase();
          DualLinkNode.field_m[15] = ConnectionStage.field_g.toUpperCase();
          DualLinkNode.field_m[16] = CachedResourceArchiveFactory.field_e.toUpperCase();
          DualLinkNode.field_m[17] = FixedPointCosineLookup.field_e.toUpperCase();
          DualLinkNode.field_m[18] = PlayerDungeonProfile.field_E.toUpperCase();
          DualLinkNode.field_m[19] = ArchiveLoadStep.field_a.toUpperCase();
          DualLinkNode.field_m[20] = DecodedSpritePixelBuffers.field_k.toUpperCase();
          DualLinkNode.field_m[21] = ArchiveRequest.field_y.toUpperCase();
          DualLinkNode.field_m[22] = MasteryOrbTheme.field_b.toUpperCase();
          DualLinkNode.field_m[23] = BoundedRandomSupport.field_e.toUpperCase();
          DualLinkNode.field_m[24] = SecondaryNodeDequeIterator.field_k.toUpperCase();
          DualLinkNode.field_m[26] = KeyboardInput.field_d.toUpperCase();
          DualLinkNode.field_m[25] = StateStyledWidget.field_y.toUpperCase();
          DualLinkNode.field_m[27] = MeshRenderTables.field_a.toUpperCase();
          var1 = new String[LayeredWidgetTreeNode.field_ac][];
          var1[LayeredWidgetTreeNode.field_fc] = SocialContactNode.field_Gb;
          var1[LayeredWidgetTreeNode.field_hc] = DeferredGamePacket.field_i;
          var1[LayeredWidgetTreeNode.field_Mb] = DefaultTextWidgetRenderer.field_h;
          var1[LayeredWidgetTreeNode.field_Wb] = DualLinkDeque.field_c;
          var1[LayeredWidgetTreeNode.field_Nb] = ClientSocialListSupport.field_a;
          var1[LayeredWidgetTreeNode.field_jc] = DualLinkNode.field_t;
          var1[LayeredWidgetTreeNode.field_Hb] = DungeonRoomPreviewState.field_f;
          var1[LayeredWidgetTreeNode.field_Ob] = StateStyledWidget.field_F;
          var1[LayeredWidgetTreeNode.field_Qb] = LayeredWidgetTreeNode.field_oc;
          var1[LayeredWidgetTreeNode.field_Lb] = GameSocketState.field_g;
          var1[LayeredWidgetTreeNode.field_mc] = DungeonWidgetContainer.field_z;
          var1[LayeredWidgetTreeNode.field_dc] = RaidRankingsQueue.field_f;
          var1[LayeredWidgetTreeNode.field_Vb] = AchievementSubmissionSupport.field_b;
          var1[LayeredWidgetTreeNode.field_Zb] = LayeredWidgetTreeNode.field_Rb;
          var1[LayeredWidgetTreeNode.field_Jb] = TextLinkRenderer.field_g;
          var1[LayeredWidgetTreeNode.field_Sb] = RaiderStatChangeText.field_d;
          var1[LayeredWidgetTreeNode.field_Ib] = IndexedParticleEmitter.field_d;
          var1[LayeredWidgetTreeNode.field_Gb] = HuffmanDecoder.field_d;
          var1[LayeredWidgetTreeNode.field_pc] = RaiderSelectionWidget.field_P;
          var1[LayeredWidgetTreeNode.field_gc] = ModalDialog.field_N;
          var1[LayeredWidgetTreeNode.field_bc] = BoundedRandomAccessFile.field_f;
          var1[LayeredWidgetTreeNode.field_ec] = RaidRankingsRequest.field_k;
          var1[LayeredWidgetTreeNode.field_Ub] = RadialSelectorWidget.field_S;
          var2 = new String[LayeredWidgetTreeNode.field_ac][];
          var2[LayeredWidgetTreeNode.field_fc] = ProxySocketConnector.field_l;
          var2[LayeredWidgetTreeNode.field_hc] = IntrusiveNode.field_f;
          var2[LayeredWidgetTreeNode.field_Mb] = ClientSecureRandomState.field_f;
          var2[LayeredWidgetTreeNode.field_Wb] = DropTargetWidgetContainer.field_H;
          var2[LayeredWidgetTreeNode.field_Nb] = MeshRenderTables.field_d;
          var2[LayeredWidgetTreeNode.field_jc] = DungeonMusicAndMenuResources.field_a;
          var2[LayeredWidgetTreeNode.field_Hb] = HighscoreLookupRequest.field_i;
          var2[LayeredWidgetTreeNode.field_Ob] = ClientSceneResources.field_e;
          var2[LayeredWidgetTreeNode.field_Qb] = ClientOverlayActionSupport.field_b;
          var2[LayeredWidgetTreeNode.field_Lb] = RichTextLayout.field_n;
          var2[LayeredWidgetTreeNode.field_mc] = DungeonWidget.field_j;
          var2[LayeredWidgetTreeNode.field_dc] = NameSuggestionsPanel.field_K;
          var2[LayeredWidgetTreeNode.field_Vb] = IconLabelTooltip.field_e;
          var2[LayeredWidgetTreeNode.field_Zb] = RichTextWidget.field_N;
          var2[LayeredWidgetTreeNode.field_Jb] = ClientSecureRandomState.field_b;
          var2[LayeredWidgetTreeNode.field_Sb] = BufferedSocket.field_f;
          var2[LayeredWidgetTreeNode.field_Ib] = ArchiveNetworkClient.field_l;
          var2[LayeredWidgetTreeNode.field_Gb] = SocketConnector.field_b;
          var2[LayeredWidgetTreeNode.field_pc] = DungeonViewSettings.field_Kb;
          var2[LayeredWidgetTreeNode.field_gc] = MeshPriorityBucketSupport.field_d;
          var2[LayeredWidgetTreeNode.field_bc] = LoginPanel.field_N;
          var2[LayeredWidgetTreeNode.field_ec] = DisplayNameValidationSupport.field_c;
          var2[LayeredWidgetTreeNode.field_Ub] = WeightedCacheEntry.field_z;
          var9 = RaiderTypeDefinitions.field_b;
          for (var4_int = 0; var9.length > var4_int; var4_int++) {
            var10 = var9[var4_int];
            if (var10 != null) {
              if (var10.field_s != -1) {
                var10.field_d = var1[var10.field_s];
                var10.field_C = var2[var10.field_s];
              }
              var6 = var10.field_A.length;
              var10.field_k = new String[var6][];
              var10.field_D = new String[var6][];
              for (var7 = 0; var6 > var7; var7++) {
                var10.field_D[var7] = var1[var10.field_A[var7]];
                var10.field_k[var7] = var2[var10.field_A[var7]];
              }
            }
          }
          var3_ref_String = DungeonLocalizationResources.field_a;
          var4 = FullscreenStatusDialog.field_lb;
          if (null != RaiderTypeDefinitions.field_b[1]) {
            RaiderTypeDefinitions.field_b[1].field_F = var3_ref_String;
            RaiderTypeDefinitions.field_b[1].field_G = var4;
          }
          var3_ref_StringLifetime1 = ValidationStatusIcon.field_J;
          var4Lifetime1 = IntegerListNode.field_p;
          if (null != RaiderTypeDefinitions.field_b[2]) {
            RaiderTypeDefinitions.field_b[2].field_G = var4Lifetime1;
            RaiderTypeDefinitions.field_b[2].field_F = var3_ref_StringLifetime1;
          }
          var3_ref_StringLifetime2 = DecodedSpritePixelBuffers.field_l;
          var4Lifetime2 = ProgressUpdateRequest.field_m;
          if (RaiderTypeDefinitions.field_b[3] != null) {
            RaiderTypeDefinitions.field_b[3].field_F = var3_ref_StringLifetime2;
            RaiderTypeDefinitions.field_b[3].field_G = var4Lifetime2;
          }
          var3_ref_StringLifetime3 = FrameTimer.field_a;
          var4Lifetime3 = TextTemplateVariables.field_d;
          if (null != RaiderTypeDefinitions.field_b[4]) {
            RaiderTypeDefinitions.field_b[4].field_G = var4Lifetime3;
            RaiderTypeDefinitions.field_b[4].field_F = var3_ref_StringLifetime3;
          }
          var3_ref_StringLifetime4 = RotatedInterfaceArtwork.field_c;
          var4Lifetime4 = AchievementScreenEffects.field_c;
          if (null != RaiderTypeDefinitions.field_b[5]) {
            RaiderTypeDefinitions.field_b[5].field_F = var3_ref_StringLifetime4;
            RaiderTypeDefinitions.field_b[5].field_G = var4Lifetime4;
          }
          var3_ref_StringLifetime5 = DungeonAssault.field_J;
          var4Lifetime5 = DungeonRoomDefinitions.field_j;
          if (RaiderTypeDefinitions.field_b[6] != null) {
            RaiderTypeDefinitions.field_b[6].field_G = var4Lifetime5;
            RaiderTypeDefinitions.field_b[6].field_F = var3_ref_StringLifetime5;
          }
          var3_ref_StringLifetime6 = WidgetTransitionPhase.field_b;
          var4Lifetime6 = NetworkGameClient.field_t;
          if (null != RaiderTypeDefinitions.field_b[7]) {
            RaiderTypeDefinitions.field_b[7].field_F = var3_ref_StringLifetime6;
            RaiderTypeDefinitions.field_b[7].field_G = var4Lifetime6;
          }
          var3_ref_StringLifetime7 = ArchiveChecksumSupport.field_b;
          var4Lifetime7 = RaiderSelectionWidget.field_ab;
          if (null != RaiderTypeDefinitions.field_b[8]) {
            RaiderTypeDefinitions.field_b[8].field_G = var4Lifetime7;
            RaiderTypeDefinitions.field_b[8].field_F = var3_ref_StringLifetime7;
          }
          var3_ref_StringLifetime8 = StandardContentDialog.field_Cb;
          var4Lifetime8 = RaiderDetailsTooltip.field_h;
          if (RaiderTypeDefinitions.field_b[9] != null) {
            RaiderTypeDefinitions.field_b[9].field_G = var4Lifetime8;
            RaiderTypeDefinitions.field_b[9].field_F = var3_ref_StringLifetime8;
          }
          var3_ref_StringLifetime9 = Bzip2State.field_H;
          var4Lifetime9 = DualLinkHashTable.field_h;
          if (RaiderTypeDefinitions.field_b[10] != null) {
            RaiderTypeDefinitions.field_b[10].field_F = var3_ref_StringLifetime9;
            RaiderTypeDefinitions.field_b[10].field_G = var4Lifetime9;
          }
          var3_ref_StringLifetime10 = LoginPanel.field_W;
          var4Lifetime10 = StripedProgressWidget.field_Q;
          if (RaiderTypeDefinitions.field_b[11] != null) {
            RaiderTypeDefinitions.field_b[11].field_G = var4Lifetime10;
            RaiderTypeDefinitions.field_b[11].field_F = var3_ref_StringLifetime10;
          }
          var3_ref_StringLifetime11 = LogoMeshDecoder.field_g;
          var4Lifetime11 = IndexedParticleEmitter.field_r;
          if (RaiderTypeDefinitions.field_b[12] != null) {
            RaiderTypeDefinitions.field_b[12].field_G = var4Lifetime11;
            RaiderTypeDefinitions.field_b[12].field_F = var3_ref_StringLifetime11;
          }
          var3_ref_StringLifetime12 = SaveChangesDialog.field_v;
          var4Lifetime12 = RememberedLoginMethod.field_a;
          if (null != RaiderTypeDefinitions.field_b[13]) {
            RaiderTypeDefinitions.field_b[13].field_F = var3_ref_StringLifetime12;
            RaiderTypeDefinitions.field_b[13].field_G = var4Lifetime12;
          }
          var3_ref_StringLifetime13 = WidgetTreeNode.field_jb;
          var4Lifetime13 = IntegerListNode.field_l;
          if (RaiderTypeDefinitions.field_b[14] != null) {
            RaiderTypeDefinitions.field_b[14].field_G = var4Lifetime13;
            RaiderTypeDefinitions.field_b[14].field_F = var3_ref_StringLifetime13;
          }
          var3_ref_StringLifetime14 = AlphaWidgetContainer.field_I;
          var4Lifetime14 = LogoMeshDecoder.field_f;
          if (null != RaiderTypeDefinitions.field_b[15]) {
            RaiderTypeDefinitions.field_b[15].field_F = var3_ref_StringLifetime14;
            RaiderTypeDefinitions.field_b[15].field_G = var4Lifetime14;
          }
          var3_ref_StringLifetime15 = CurrentRaidView.field_d;
          var4Lifetime15 = CurrentRaidView.field_c;
          if (RaiderTypeDefinitions.field_b[16] != null) {
            RaiderTypeDefinitions.field_b[16].field_G = var4Lifetime15;
            RaiderTypeDefinitions.field_b[16].field_F = var3_ref_StringLifetime15;
          }
          var3_ref_StringLifetime16 = DisplayNameValidationSupport.field_d;
          var4Lifetime16 = RaiderDefinition.field_n;
          if (null != RaiderTypeDefinitions.field_b[17]) {
            RaiderTypeDefinitions.field_b[17].field_F = var3_ref_StringLifetime16;
            RaiderTypeDefinitions.field_b[17].field_G = var4Lifetime16;
          }
          var3_ref_StringLifetime17 = TextLinkRenderer.field_i;
          var4Lifetime17 = ReflectionCheckRequest.field_p;
          if (RaiderTypeDefinitions.field_b[18] != null) {
            RaiderTypeDefinitions.field_b[18].field_G = var4Lifetime17;
            RaiderTypeDefinitions.field_b[18].field_F = var3_ref_StringLifetime17;
          }
          var3_ref_StringLifetime18 = MenuSelectionInput.field_c;
          var4Lifetime18 = GameRequestBuffers.field_h;
          if (null != RaiderTypeDefinitions.field_b[19]) {
            RaiderTypeDefinitions.field_b[19].field_F = var3_ref_StringLifetime18;
            RaiderTypeDefinitions.field_b[19].field_G = var4Lifetime18;
          }
          var3_ref_StringLifetime19 = DungeonSoundEffectPlayback.field_l;
          var4Lifetime19 = DungeonTileState.field_k;
          if (null != RaiderTypeDefinitions.field_b[20]) {
            RaiderTypeDefinitions.field_b[20].field_F = var3_ref_StringLifetime19;
            RaiderTypeDefinitions.field_b[20].field_G = var4Lifetime19;
          }
          var3_ref_StringLifetime20 = SocialContactNode.field_Mb;
          var4Lifetime20 = DungeonConfirmationDialog.field_q;
          if (RaiderTypeDefinitions.field_b[21] != null) {
            RaiderTypeDefinitions.field_b[21].field_F = var3_ref_StringLifetime20;
            RaiderTypeDefinitions.field_b[21].field_G = var4Lifetime20;
          }
          var3_ref_StringLifetime21 = AccountCreationService.field_b;
          var4Lifetime21 = field_r;
          if (RaiderTypeDefinitions.field_b[22] != null) {
            RaiderTypeDefinitions.field_b[22].field_F = var3_ref_StringLifetime21;
            RaiderTypeDefinitions.field_b[22].field_G = var4Lifetime21;
          }
          var3_ref_StringLifetime22 = SaveChangesDialog.field_p;
          var4Lifetime22 = DungeonRoomDefinitions.field_b;
          if (null != RaiderTypeDefinitions.field_b[23]) {
            RaiderTypeDefinitions.field_b[23].field_G = var4Lifetime22;
            RaiderTypeDefinitions.field_b[23].field_F = var3_ref_StringLifetime22;
          }
          var3_ref_StringLifetime23 = GameSocketState.field_f;
          var4Lifetime23 = CheckboxRenderer.field_a;
          if (null != RaiderTypeDefinitions.field_b[24]) {
            RaiderTypeDefinitions.field_b[24].field_G = var4Lifetime23;
            RaiderTypeDefinitions.field_b[24].field_F = var3_ref_StringLifetime23;
          }
          var3_ref_StringLifetime24 = RaiderTypeDefinitions.field_d;
          var4Lifetime24 = IncomingGamePacketState.field_g;
          if (RaiderTypeDefinitions.field_b[25] != null) {
            RaiderTypeDefinitions.field_b[25].field_G = var4Lifetime24;
            RaiderTypeDefinitions.field_b[25].field_F = var3_ref_StringLifetime24;
          }
          var3_ref_StringLifetime25 = ClientSoundAndTextSupport.field_g;
          var4Lifetime25 = MarkerSliderWidget.field_M;
          if (RaiderTypeDefinitions.field_b[26] != null) {
            RaiderTypeDefinitions.field_b[26].field_F = var3_ref_StringLifetime25;
            RaiderTypeDefinitions.field_b[26].field_G = var4Lifetime25;
          }
          var3_ref_StringLifetime26 = RaidSetupAndResultsDialog.field_m;
          var4Lifetime26 = DelegatingCanvas.field_l;
          if (RaiderTypeDefinitions.field_b[27] != null) {
            RaiderTypeDefinitions.field_b[27].field_G = var4Lifetime26;
            RaiderTypeDefinitions.field_b[27].field_F = var3_ref_StringLifetime26;
          }
          var3_ref_StringLifetime27 = MeshPriorityBucketSupport.field_c;
          var4Lifetime27 = ClientSocialListSupport.field_g;
          if (null != RaiderTypeDefinitions.field_b[28]) {
            RaiderTypeDefinitions.field_b[28].field_F = var3_ref_StringLifetime27;
            RaiderTypeDefinitions.field_b[28].field_G = var4Lifetime27;
          }
          var3_ref_StringLifetime28 = ImageProducerRasterBuffer.field_i;
          var4Lifetime28 = IterableNodeHashTable.field_c;
          if (RaiderTypeDefinitions.field_b[29] != null) {
            RaiderTypeDefinitions.field_b[29].field_G = var4Lifetime28;
            RaiderTypeDefinitions.field_b[29].field_F = var3_ref_StringLifetime28;
          }
          var3_ref_StringLifetime29 = PlainTextTooltip.field_k;
          var4Lifetime29 = ProgressLookupRequest.field_i;
          if (RaiderTypeDefinitions.field_b[30] != null) {
            RaiderTypeDefinitions.field_b[30].field_G = var4Lifetime29;
            RaiderTypeDefinitions.field_b[30].field_F = var3_ref_StringLifetime29;
          }
          var3_ref_StringLifetime30 = RaiderRecruitmentScreen.field_v;
          var4Lifetime30 = ClientTooltipState.field_b;
          if (null != RaiderTypeDefinitions.field_b[31]) {
            RaiderTypeDefinitions.field_b[31].field_F = var3_ref_StringLifetime30;
            RaiderTypeDefinitions.field_b[31].field_G = var4Lifetime30;
          }
          var3_ref_StringLifetime31 = DungeonRoomDefinitions.field_e;
          var4Lifetime31 = SoundEffectVolumeSettings.field_e;
          if (null != RaiderTypeDefinitions.field_b[32]) {
            RaiderTypeDefinitions.field_b[32].field_G = var4Lifetime31;
            RaiderTypeDefinitions.field_b[32].field_F = var3_ref_StringLifetime31;
          }
          var3_ref_StringLifetime32 = GouraudTriangleDrawing.field_f;
          var4Lifetime32 = AccountServiceResult.field_b;
          if (null != RaiderTypeDefinitions.field_b[33]) {
            RaiderTypeDefinitions.field_b[33].field_G = var4Lifetime32;
            RaiderTypeDefinitions.field_b[33].field_F = var3_ref_StringLifetime32;
          }
          var3_ref_StringLifetime33 = UiWidget.field_r;
          var4Lifetime33 = QueuedGameServiceRequest.field_n;
          if (RaiderTypeDefinitions.field_b[34] != null) {
            RaiderTypeDefinitions.field_b[34].field_F = var3_ref_StringLifetime33;
            RaiderTypeDefinitions.field_b[34].field_G = var4Lifetime33;
          }
          var3_ref_StringLifetime34 = PasswordFieldRenderer.field_A;
          var4Lifetime34 = ResourceArchive.field_a;
          var5 = (String) null;
          if (DungeonRoomDefinitions.field_i[0] != null) {
            DungeonRoomDefinitions.field_i[0].field_o = var5;
            DungeonRoomDefinitions.field_i[0].field_z = var3_ref_StringLifetime34;
            DungeonRoomDefinitions.field_i[0].field_t = var4Lifetime34;
          }
          var3_ref_StringLifetime35 = ButtonGroupLink.field_n;
          var4Lifetime35 = StartupArchiveIndex.field_c;
          var5Lifetime1 = (String) null;
          if (null != DungeonRoomDefinitions.field_i[1]) {
            DungeonRoomDefinitions.field_i[1].field_z = var3_ref_StringLifetime35;
            DungeonRoomDefinitions.field_i[1].field_t = var4Lifetime35;
            DungeonRoomDefinitions.field_i[1].field_o = var5Lifetime1;
          }
          var3_ref_StringLifetime36 = RegistrationAgreementPane.field_S;
          var4Lifetime36 = (String) null;
          var5Lifetime2 = (String) null;
          if (null != DungeonRoomDefinitions.field_i[2]) {
            DungeonRoomDefinitions.field_i[2].field_o = var5Lifetime2;
            DungeonRoomDefinitions.field_i[2].field_z = var3_ref_StringLifetime36;
            DungeonRoomDefinitions.field_i[2].field_t = var4Lifetime36;
          }
          var3_ref_StringLifetime37 = ProgressDialog.field_mb;
          var4Lifetime37 = (String) null;
          var5Lifetime3 = (String) null;
          if (null != DungeonRoomDefinitions.field_i[3]) {
            DungeonRoomDefinitions.field_i[3].field_o = var5Lifetime3;
            DungeonRoomDefinitions.field_i[3].field_t = var4Lifetime37;
            DungeonRoomDefinitions.field_i[3].field_z = var3_ref_StringLifetime37;
          }
          var3_ref_StringLifetime38 = DungeonRaidScreen.field_F;
          var4Lifetime38 = SocketConnector.field_e;
          var5Lifetime4 = (String) null;
          if (DungeonRoomDefinitions.field_i[4] != null) {
            DungeonRoomDefinitions.field_i[4].field_o = var5Lifetime4;
            DungeonRoomDefinitions.field_i[4].field_z = var3_ref_StringLifetime38;
            DungeonRoomDefinitions.field_i[4].field_t = var4Lifetime38;
          }
          var3_ref_StringLifetime39 = FindDragonDialog.field_m;
          var4Lifetime39 = AchievementScreenEffects.field_b;
          var5Lifetime5 = (String) null;
          if (null != DungeonRoomDefinitions.field_i[5]) {
            DungeonRoomDefinitions.field_i[5].field_z = var3_ref_StringLifetime39;
            DungeonRoomDefinitions.field_i[5].field_o = var5Lifetime5;
            DungeonRoomDefinitions.field_i[5].field_t = var4Lifetime39;
          }
          var3_ref_StringLifetime40 = SavedRasterState.field_w;
          var4Lifetime40 = HighscoreSubmission.field_j;
          var5Lifetime6 = DungeonProfileState.field_e;
          if (DungeonRoomDefinitions.field_i[6] != null) {
            DungeonRoomDefinitions.field_i[6].field_t = var4Lifetime40;
            DungeonRoomDefinitions.field_i[6].field_z = var3_ref_StringLifetime40;
            DungeonRoomDefinitions.field_i[6].field_o = var5Lifetime6;
          }
          var3_ref_StringLifetime41 = InsetIconLabelRenderer.field_q;
          var4Lifetime41 = RichTextWidget.field_L;
          var5Lifetime7 = (String) null;
          if (null != DungeonRoomDefinitions.field_i[7]) {
            DungeonRoomDefinitions.field_i[7].field_t = var4Lifetime41;
            DungeonRoomDefinitions.field_i[7].field_z = var3_ref_StringLifetime41;
            DungeonRoomDefinitions.field_i[7].field_o = var5Lifetime7;
          }
          var3_ref_StringLifetime42 = DungeonPreviewSelection.field_h;
          var4Lifetime42 = ClientOverlayActionSupport.field_f;
          var5Lifetime8 = FullscreenFocusCanvas.field_a;
          if (null != DungeonRoomDefinitions.field_i[8]) {
            DungeonRoomDefinitions.field_i[8].field_t = var4Lifetime42;
            DungeonRoomDefinitions.field_i[8].field_o = var5Lifetime8;
            DungeonRoomDefinitions.field_i[8].field_z = var3_ref_StringLifetime42;
          }
          var3_ref_StringLifetime43 = FullscreenStatusDialog.field_mb;
          if (param0 != -23487) {
            return;
          }
          var4Lifetime43 = LoginCredentials.field_j;
          var5Lifetime9 = KeyboardQueueState.field_c;
          if (DungeonRoomDefinitions.field_i[9] != null) {
            DungeonRoomDefinitions.field_i[9].field_t = var4Lifetime43;
            DungeonRoomDefinitions.field_i[9].field_z = var3_ref_StringLifetime43;
            DungeonRoomDefinitions.field_i[9].field_o = var5Lifetime9;
          }
          var3_ref_StringLifetime44 = HorizontalScrollbar.field_z;
          var4Lifetime44 = SoundEffectHandle.field_k;
          var5Lifetime10 = QuickChatPhraseDefinition.field_w;
          if (DungeonRoomDefinitions.field_i[10] != null) {
            DungeonRoomDefinitions.field_i[10].field_z = var3_ref_StringLifetime44;
            DungeonRoomDefinitions.field_i[10].field_t = var4Lifetime44;
            DungeonRoomDefinitions.field_i[10].field_o = var5Lifetime10;
          }
          var3_ref_StringLifetime45 = DualLinkNode.field_u;
          var4Lifetime45 = ClientSceneResources.field_b;
          var5Lifetime11 = (String) null;
          if (DungeonRoomDefinitions.field_i[11] != null) {
            DungeonRoomDefinitions.field_i[11].field_z = var3_ref_StringLifetime45;
            DungeonRoomDefinitions.field_i[11].field_o = var5Lifetime11;
            DungeonRoomDefinitions.field_i[11].field_t = var4Lifetime45;
          }
          var3_ref_StringLifetime46 = LogoMeshMaterial.field_a;
          var4Lifetime46 = PlainTextTooltip.field_i;
          var5Lifetime12 = WidgetTransitionPhase.field_e;
          if (null != DungeonRoomDefinitions.field_i[12]) {
            DungeonRoomDefinitions.field_i[12].field_z = var3_ref_StringLifetime46;
            DungeonRoomDefinitions.field_i[12].field_t = var4Lifetime46;
            DungeonRoomDefinitions.field_i[12].field_o = var5Lifetime12;
          }
          var3_ref_StringLifetime47 = NanoFrameTimer.field_o;
          var4Lifetime47 = ChatMessageBuffer.field_c;
          var5Lifetime13 = NodeHashTableIterator.field_e;
          if (null != DungeonRoomDefinitions.field_i[13]) {
            DungeonRoomDefinitions.field_i[13].field_o = var5Lifetime13;
            DungeonRoomDefinitions.field_i[13].field_z = var3_ref_StringLifetime47;
            DungeonRoomDefinitions.field_i[13].field_t = var4Lifetime47;
          }
          var3_ref_StringLifetime48 = DefaultWidgetThemeAccess.field_b;
          var4Lifetime48 = RoomConstructionOptionWidget.field_P;
          var5Lifetime14 = (String) null;
          if (null != DungeonRoomDefinitions.field_i[14]) {
            DungeonRoomDefinitions.field_i[14].field_o = var5Lifetime14;
            DungeonRoomDefinitions.field_i[14].field_t = var4Lifetime48;
            DungeonRoomDefinitions.field_i[14].field_z = var3_ref_StringLifetime48;
          }
          var3_ref_StringLifetime49 = RoomConstructionOptionWidget.field_O;
          var4Lifetime49 = CachedSpriteReference.field_b;
          var5Lifetime15 = (String) null;
          if (null != DungeonRoomDefinitions.field_i[15]) {
            DungeonRoomDefinitions.field_i[15].field_z = var3_ref_StringLifetime49;
            DungeonRoomDefinitions.field_i[15].field_t = var4Lifetime49;
            DungeonRoomDefinitions.field_i[15].field_o = var5Lifetime15;
          }
          var3_ref_StringLifetime50 = HighscoreSubmissionQueue.field_c;
          var4Lifetime50 = ChatHistory.field_a;
          var5Lifetime16 = RaiderStatChangeText.field_a;
          if (DungeonRoomDefinitions.field_i[16] != null) {
            DungeonRoomDefinitions.field_i[16].field_o = var5Lifetime16;
            DungeonRoomDefinitions.field_i[16].field_z = var3_ref_StringLifetime50;
            DungeonRoomDefinitions.field_i[16].field_t = var4Lifetime50;
          }
          var3_ref_StringLifetime51 = AccountCreationResultPanel.field_Ub;
          var4Lifetime51 = TutorialScrollResources.field_f;
          var5Lifetime17 = (String) null;
          if (null != DungeonRoomDefinitions.field_i[17]) {
            DungeonRoomDefinitions.field_i[17].field_t = var4Lifetime51;
            DungeonRoomDefinitions.field_i[17].field_z = var3_ref_StringLifetime51;
            DungeonRoomDefinitions.field_i[17].field_o = var5Lifetime17;
          }
          var3_ref_StringLifetime52 = ProgressDialog.field_rb;
          var4Lifetime52 = SocialListConnectionState.field_a;
          var5Lifetime18 = (String) null;
          if (DungeonRoomDefinitions.field_i[18] != null) {
            DungeonRoomDefinitions.field_i[18].field_t = var4Lifetime52;
            DungeonRoomDefinitions.field_i[18].field_z = var3_ref_StringLifetime52;
            DungeonRoomDefinitions.field_i[18].field_o = var5Lifetime18;
          }
          var3_ref_StringLifetime53 = VerticalScrollbar.field_G;
          var4Lifetime53 = RaidRankingsQueue.field_d;
          var5Lifetime19 = (String) null;
          if (DungeonRoomDefinitions.field_i[19] != null) {
            DungeonRoomDefinitions.field_i[19].field_z = var3_ref_StringLifetime53;
            DungeonRoomDefinitions.field_i[19].field_o = var5Lifetime19;
            DungeonRoomDefinitions.field_i[19].field_t = var4Lifetime53;
          }
          var3_ref_StringLifetime54 = MusicPatchPcmStream.field_p;
          var4Lifetime54 = ValidationStatusWidget.field_Y;
          var5Lifetime20 = PlayerDungeonProfile.field_x;
          if (null != DungeonRoomDefinitions.field_i[20]) {
            DungeonRoomDefinitions.field_i[20].field_t = var4Lifetime54;
            DungeonRoomDefinitions.field_i[20].field_z = var3_ref_StringLifetime54;
            DungeonRoomDefinitions.field_i[20].field_o = var5Lifetime20;
          }
          var3_ref_StringLifetime55 = NameSuggestionsPanel.field_P;
          var4Lifetime55 = ClientFrameRateCounter.field_c;
          var5Lifetime21 = TextTemplateVariables.field_l;
          if (null != DungeonRoomDefinitions.field_i[21]) {
            DungeonRoomDefinitions.field_i[21].field_z = var3_ref_StringLifetime55;
            DungeonRoomDefinitions.field_i[21].field_t = var4Lifetime55;
            DungeonRoomDefinitions.field_i[21].field_o = var5Lifetime21;
          }
          var3_ref_StringLifetime56 = DungeonConstructionBudget.field_a;
          var4Lifetime56 = TriangleMesh.field_D;
          var5Lifetime22 = DecodedSpritePixelBuffers.field_m;
          if (null != DungeonRoomDefinitions.field_i[22]) {
            DungeonRoomDefinitions.field_i[22].field_z = var3_ref_StringLifetime56;
            DungeonRoomDefinitions.field_i[22].field_o = var5Lifetime22;
            DungeonRoomDefinitions.field_i[22].field_t = var4Lifetime56;
          }
          var3_ref_StringLifetime57 = RaidPresentationResources.field_Kb;
          var4Lifetime57 = DungeonBuilderInterfaceSupport.field_e;
          var5Lifetime23 = IndexedParticleEmitter.field_e;
          if (null != DungeonRoomDefinitions.field_i[23]) {
            DungeonRoomDefinitions.field_i[23].field_t = var4Lifetime57;
            DungeonRoomDefinitions.field_i[23].field_z = var3_ref_StringLifetime57;
            DungeonRoomDefinitions.field_i[23].field_o = var5Lifetime23;
          }
          var3_ref_StringLifetime58 = OverheadDungeonViewport.field_i;
          var4Lifetime58 = ScrollableWidgetContainer.field_R;
          var5Lifetime24 = LogoMeshDecoder.field_b;
          if (DungeonRoomDefinitions.field_i[24] != null) {
            DungeonRoomDefinitions.field_i[24].field_o = var5Lifetime24;
            DungeonRoomDefinitions.field_i[24].field_z = var3_ref_StringLifetime58;
            DungeonRoomDefinitions.field_i[24].field_t = var4Lifetime58;
          }
          var3_ref_StringLifetime59 = AccountCreationResultPanel.field_Vb;
          var4Lifetime59 = CachedArchiveSource.field_n;
          var5Lifetime25 = (String) null;
          if (null != DungeonRoomDefinitions.field_i[25]) {
            DungeonRoomDefinitions.field_i[25].field_z = var3_ref_StringLifetime59;
            DungeonRoomDefinitions.field_i[25].field_o = var5Lifetime25;
            DungeonRoomDefinitions.field_i[25].field_t = var4Lifetime59;
          }
          var3_ref_StringLifetime60 = WeightedCacheEntry.field_v;
          var4Lifetime60 = ProgressDialog.field_lb;
          var5Lifetime26 = ProgressRequestSupport.field_w;
          if (DungeonRoomDefinitions.field_i[26] != null) {
            DungeonRoomDefinitions.field_i[26].field_z = var3_ref_StringLifetime60;
            DungeonRoomDefinitions.field_i[26].field_t = var4Lifetime60;
            DungeonRoomDefinitions.field_i[26].field_o = var5Lifetime26;
          }
          var3_ref_StringLifetime61 = RaiderRecruitmentScreen.field_s;
          var4Lifetime61 = MembershipBenefitsResources.field_e;
          var5Lifetime27 = EmailFormatValidator.field_p;
          if (DungeonRoomDefinitions.field_i[27] != null) {
            DungeonRoomDefinitions.field_i[27].field_o = var5Lifetime27;
            DungeonRoomDefinitions.field_i[27].field_z = var3_ref_StringLifetime61;
            DungeonRoomDefinitions.field_i[27].field_t = var4Lifetime61;
          }
          var3_ref_StringLifetime62 = DiskCacheWorker.field_a;
          var4Lifetime62 = HighscorePlayerNameRecord.field_c;
          var5Lifetime28 = MarkerSliderWidget.field_L;
          if (DungeonRoomDefinitions.field_i[28] != null) {
            DungeonRoomDefinitions.field_i[28].field_t = var4Lifetime62;
            DungeonRoomDefinitions.field_i[28].field_z = var3_ref_StringLifetime62;
            DungeonRoomDefinitions.field_i[28].field_o = var5Lifetime28;
          }
          var3_ref_StringLifetime63 = Raider.field_h;
          var4Lifetime63 = QueuedAchievementQuery.field_k;
          var5Lifetime29 = (String) null;
          if (DungeonRoomDefinitions.field_i[29] != null) {
            DungeonRoomDefinitions.field_i[29].field_o = var5Lifetime29;
            DungeonRoomDefinitions.field_i[29].field_z = var3_ref_StringLifetime63;
            DungeonRoomDefinitions.field_i[29].field_t = var4Lifetime63;
          }
          var3_ref_StringLifetime64 = PacketBuffer.field_q;
          var4Lifetime64 = ClientSocialListSupport.field_d;
          var5Lifetime30 = (String) null;
          if (DungeonRoomDefinitions.field_i[30] != null) {
            DungeonRoomDefinitions.field_i[30].field_t = var4Lifetime64;
            DungeonRoomDefinitions.field_i[30].field_z = var3_ref_StringLifetime64;
            DungeonRoomDefinitions.field_i[30].field_o = var5Lifetime30;
          }
          var3_ref_StringLifetime65 = MusicPatch.field_i;
          var4Lifetime65 = ResizableModalDialog.field_eb;
          var5Lifetime31 = (String) null;
          if (DungeonRoomDefinitions.field_i[31] != null) {
            DungeonRoomDefinitions.field_i[31].field_o = var5Lifetime31;
            DungeonRoomDefinitions.field_i[31].field_z = var3_ref_StringLifetime65;
            DungeonRoomDefinitions.field_i[31].field_t = var4Lifetime65;
          }
          var3_ref_StringLifetime66 = DefaultWidgetThemeAccess.field_a;
          var4Lifetime66 = StateStyledWidget.field_x;
          var5Lifetime32 = DungeonTileState.field_b;
          if (null != DungeonRoomDefinitions.field_i[32]) {
            DungeonRoomDefinitions.field_i[32].field_t = var4Lifetime66;
            DungeonRoomDefinitions.field_i[32].field_o = var5Lifetime32;
            DungeonRoomDefinitions.field_i[32].field_z = var3_ref_StringLifetime66;
          }
          var3_ref_StringLifetime67 = ImageProducerRasterBuffer.field_q;
          var4Lifetime67 = LogoMeshMaterial.field_b;
          var5Lifetime33 = (String) null;
          if (null != DungeonRoomDefinitions.field_i[33]) {
            DungeonRoomDefinitions.field_i[33].field_t = var4Lifetime67;
            DungeonRoomDefinitions.field_i[33].field_o = var5Lifetime33;
            DungeonRoomDefinitions.field_i[33].field_z = var3_ref_StringLifetime67;
          }
          var3_ref_StringLifetime68 = FrameTimer.field_b;
          var4Lifetime68 = NanoFrameTimer.field_f;
          var5Lifetime34 = IntroSlideshow.field_b;
          if (null != DungeonRoomDefinitions.field_i[34]) {
            DungeonRoomDefinitions.field_i[34].field_o = var5Lifetime34;
            DungeonRoomDefinitions.field_i[34].field_z = var3_ref_StringLifetime68;
            DungeonRoomDefinitions.field_i[34].field_t = var4Lifetime68;
          }
          var3_ref_StringLifetime69 = DungeonMusicAndMenuResources.field_b;
          var4Lifetime69 = AccountCreationResultPanel.field_Nb;
          var5Lifetime35 = LoginCredentials.field_d;
          if (null != DungeonRoomDefinitions.field_i[35]) {
            DungeonRoomDefinitions.field_i[35].field_t = var4Lifetime69;
            DungeonRoomDefinitions.field_i[35].field_o = var5Lifetime35;
            DungeonRoomDefinitions.field_i[35].field_z = var3_ref_StringLifetime69;
          }
          var3_ref_StringLifetime70 = AchievementDisplayState.field_d;
          var4Lifetime70 = TextLineMetrics.field_a;
          var5Lifetime36 = WeightedLruCache.field_g;
          if (DungeonRoomDefinitions.field_i[36] != null) {
            DungeonRoomDefinitions.field_i[36].field_o = var5Lifetime36;
            DungeonRoomDefinitions.field_i[36].field_z = var3_ref_StringLifetime70;
            DungeonRoomDefinitions.field_i[36].field_t = var4Lifetime70;
          }
          var3_ref_StringLifetime71 = DualLinkNode.field_s;
          var4Lifetime71 = PasswordFieldRenderer.field_z;
          var5Lifetime37 = DequeWidgetContainer.field_J;
          if (null != DungeonRoomDefinitions.field_i[37]) {
            DungeonRoomDefinitions.field_i[37].field_z = var3_ref_StringLifetime71;
            DungeonRoomDefinitions.field_i[37].field_t = var4Lifetime71;
            DungeonRoomDefinitions.field_i[37].field_o = var5Lifetime37;
          }
          RaidRankingsQueue.field_b[3] = TextLineMetrics.field_n;
          RaidRankingsQueue.field_b[0] = FullscreenFocusCanvas.field_d;
          RaidRankingsQueue.field_b[2] = LogoMeshDecoder.field_d;
          RaidRankingsQueue.field_b[1] = SocketArchiveNetworkClient.field_z;
          ByteStorage.field_a[1] = IsometricDungeonViewport.field_j;
          ByteStorage.field_a[0] = SingleChildWidgetContainer.field_E;
          ByteStorage.field_a[3] = DropTargetWidgetContainer.field_J;
          ByteStorage.field_a[2] = StateStyledWidget.field_C;
          DiskCacheWorker.field_e = new String[254];
          for (var3 = 0; var3 < Bzip2State.field_p.length; var3++) {
            DiskCacheWorker.field_e[var3 + PackedBitSet.field_a] = FieldValidationState.field_b[var3];
            DiskCacheWorker.field_e[var3 + (DungeonWidget.field_l + PackedBitSet.field_a)] = FullscreenFocusCanvas.field_h[var3];
          }
          for (var3Lifetime1 = 0; Raider.field_m.length > var3Lifetime1; var3Lifetime1++) {
            DiskCacheWorker.field_e[var3Lifetime1 + MeshPriorityBucketSupport.field_a] = RadialSelectorWidget.field_O[var3Lifetime1];
            DiskCacheWorker.field_e[DungeonWidget.field_l + MeshPriorityBucketSupport.field_a + var3Lifetime1] = IsaacRandom.field_f[var3Lifetime1];
          }
          for (var3Lifetime2 = 0; var3Lifetime2 < TextHotspotBounds.field_s.length; var3Lifetime2++) {
            DiskCacheWorker.field_e[TutorialMessagePage.field_d + var3Lifetime2] = BufferedRandomAccessFile.field_m[var3Lifetime2];
            DiskCacheWorker.field_e[var3Lifetime2 + (TutorialMessagePage.field_d + DungeonWidget.field_l)] = DisplayMode.field_h[var3Lifetime2];
          }
          for (var3Lifetime3 = 0; var3Lifetime3 < ArchiveLoadStep.field_n.length; var3Lifetime3++) {
            DiskCacheWorker.field_e[var3Lifetime3 + WidgetTreeNode.field_z] = AchievementDisplayState.field_c[var3Lifetime3];
            DiskCacheWorker.field_e[WidgetTreeNode.field_z + (DungeonWidget.field_l + var3Lifetime3)] = ClientWidgetTheme.field_n[var3Lifetime3];
          }
          for (var3Lifetime4 = 0; var3Lifetime4 < SecondaryNodeDequeIterator.field_j.length; var3Lifetime4++) {
            DiskCacheWorker.field_e[RoomConstructionOptionWidget.field_R + var3Lifetime4] = PackedBitSet.field_i[var3Lifetime4];
            DiskCacheWorker.field_e[var3Lifetime4 + (DungeonWidget.field_l + RoomConstructionOptionWidget.field_R)] = PackedBitSet.field_d[var3Lifetime4];
          }
          InteractiveWidget.field_H = new TextTemplateVariables();
          InteractiveWidget.field_H.setTemplateVariable("<col=FF0000>" + SpriteFrameSkin.field_d + "</col>", -111, "attack");
          InteractiveWidget.field_H.setTemplateVariable("<col=0A7500>" + IntrusiveDequeCursor.field_c + "</col>", param0 + 23590, "defence");
          InteractiveWidget.field_H.setTemplateVariable("<col=21634A>" + RaidRankingsRequest.field_n + "</col>", -114, "dodge");
          InteractiveWidget.field_H.setTemplateVariable("<col=00A7D2>" + QuickChatPhraseDefinition.field_x + "</col>", 59, "sneak");
          InteractiveWidget.field_H.setTemplateVariable("<col=9F70CF>" + BufferedSocket.field_a + "</col>", 93, "snare");
          InteractiveWidget.field_H.setTemplateVariable("<col=7B633A>" + WeightedLruCache.field_f + "</col>", 116, "detect");
          InteractiveWidget.field_H.setTemplateVariable(ClientWidgetTheme.field_b, -114, "charge");
          InteractiveWidget.field_H.setTemplateVariable(LoginPanel.field_L, param0 + 23391, "advance");
          InteractiveWidget.field_H.setTemplateVariable(ArchiveProvider.field_d, 66, "flee");
          InteractiveWidget.field_H.setTemplateVariable(PasswordValidator.field_m, 69, "useskill");
          InteractiveWidget.field_H.setTemplateVariable("<img=1>", 104, "command");
          InteractiveWidget.field_H.setTemplateVariable("<col=FF0000>", -117, "highlight");
          InteractiveWidget.field_H.setTemplateVariable(ClientException.colorTextRed(ScreenPoint.field_e, -1), param0 ^ 23494, "raider");
          InteractiveWidget.field_H.setTemplateVariable(ClientException.colorTextRed(AccountRequestState.field_a, param0 ^ 23486), -107, "monster");
          InteractiveWidget.field_H.setTemplateVariable(ClientException.colorTextRed(DungeonAssault.field_H, -1), 74, "trap");
          InteractiveWidget.field_H.setTemplateVariable(ClientException.colorTextRed(DisplayMode.field_e, -1), -106, "guardian");
          InteractiveWidget.field_H.setTemplateVariable(ClientException.colorTextRed(AchievementSubmission.field_m, -1), param0 + 23560, "raiders");
          InteractiveWidget.field_H.setTemplateVariable(ClientException.colorTextRed(LoginDialogState.field_f, -1), 102, "monsters");
          InteractiveWidget.field_H.setTemplateVariable(ClientException.colorTextRed(SecondaryNodeDeque.field_e, -1), param0 ^ -23517, "traps");
          InteractiveWidget.field_H.setTemplateVariable(ClientException.colorTextRed(PackedBitSet.field_j, -1), -115, "guardians");
          InteractiveWidget.field_H.setTemplateVariable("<col=8B1717>", -103, "col_charge");
          InteractiveWidget.field_H.setTemplateVariable("<col=2E5D17>", -106, "col_advance");
          InteractiveWidget.field_H.setTemplateVariable("<col=8B8B2E>", -101, "col_flee");
          InteractiveWidget.field_H.setTemplateVariable("<col=178B8B>", -113, "col_useskill");
          InteractiveWidget.field_H.setTemplateVariable("<col=FF0000>", 93, "col_attack");
          InteractiveWidget.field_H.setTemplateVariable("<col=0A7500>", 87, "col_defence");
          InteractiveWidget.field_H.setTemplateVariable("<col=21634A>", -126, "col_dodge");
          InteractiveWidget.field_H.setTemplateVariable("<col=00A7D2>", -117, "col_sneak");
          InteractiveWidget.field_H.setTemplateVariable("<col=9F70CF>", 72, "col_snare");
          InteractiveWidget.field_H.setTemplateVariable("<col=7B633A>", -122, "col_detect");
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1_ref), "he.A(" + param0 + ')');
        }
    }

    public static void clearAgeValidatorStatics(byte param0) {
        field_n = null;
        field_q = null;
        field_r = null;
        field_m = null;
        field_o = null;
        if (param0 < 27) {
          AgeValidator.loadMembershipInterfaceAssets((byte) 107);
        }
    }

    final static void configureAndOpenStartupOverlay(int param0, int param1, int param2, int param3, int param4, int param5, int param6, RgbSprite[] param7, int param8, int param9, RgbSprite[] param10, BitmapFont param11, BitmapFont param12, int param13, boolean param14) {
        try {
          RgbSprite[] var16 = (RgbSprite[]) null;
          MusicPatchNode.configureAccountThemeFromSprites(param2, param8, param0, 87, param4, param10, MembershipBenefitsResources.field_a, param11, 0, field_p, param1, param5, (RgbSprite[]) null, param13, param6, param3, param7, 480, param12, LogoMeshMaterial.field_c, param9);
          PasswordFieldRenderer.showStartupNoticeForDisplayMode(param14, -31425);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "he.F(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + (param7 != null ? "{...}" : "null") + ',' + param8 + ',' + param9 + ',' + (param10 != null ? "{...}" : "null") + ',' + (param11 != null ? "{...}" : "null") + ',' + (param12 != null ? "{...}" : "null") + ',' + param13 + ',' + param14 + ')');
        }
    }

    final FieldValidationState getValidationStatus(String param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        CharSequence var5 = null;
        CharSequence var6 = null;
        FieldValidationState stackIn_3_0 = null;
        FieldValidationState stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = -39 / ((param1 - 5) / 44);
          var5 = (CharSequence) ((Object) param0);
          if (!ResizableModalDialog.isSignedDecimalInteger(var5, 10)) {
            stackIn_3_0 = VerticalScrollbar.field_J;
            return stackIn_3_0;
          }
          var6 = (CharSequence) ((Object) param0);
          var4 = AccountNameResponses.parseSignedDecimalInt((byte) 47, var6);
          if (var4 > 0 &&
            var4 <= 130) {
            return AwtRasterBuffer.field_d;
          }
          stackIn_8_0 = VerticalScrollbar.field_J;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("he.C(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    AgeValidator(EditableTextField param0) {
        super(param0);
    }

    final String getValidationMessage(byte param0, String param1) {
        RuntimeException var3 = null;
        String stackIn_5_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 44) {
            field_q = (String) null;
          }
          if (this.getValidationStatus(param1, 86) != VerticalScrollbar.field_J) {
            return null;
          }
          stackIn_5_0 = LogoMeshMaterial.field_f;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("he.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static void loadMembershipInterfaceAssets(byte param0) {
        int var1_int = 0;
        int var2 = 0;
        RgbSprite var2_ref_cn = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        String var5_ref_String = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9_int = 0;
        RgbSprite var9 = null;
        int var10 = 0;
        RgbSprite var11 = null;
        RgbSprite var12 = null;
        String var14 = null;
        RgbSprite var16 = null;
        int[] var27 = null;
        int[] var28 = null;
        int[] var29 = null;
        int[] var30 = null;
        int stackIn_50_0 = 0;
        int stackIn_51_1 = 0;
        boolean stackIn_57_0 = false;
        boolean stackIn_67_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var2Lifetime4;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var3Lifetime4;
        int var3Lifetime5;
        int var5Lifetime1;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var9_intLifetime1;
        int var9_intLifetime2;
        int var9_intLifetime3;
        var10 = DungeonAssault.field_K;
        try {
          if (null != AccountCreationResultPanel.field_Qb &&
            AccountCreationResultPanel.field_Qb.ensureIndexLoaded(-14354) &&
            AccountCreationResultPanel.field_Qb.tryLoadGroupByName(false, "benefits") &&
            null != ContentTransitionDialog.field_pb &&
            ContentTransitionDialog.field_pb.ensureIndexLoaded(-14354) &&
            ContentTransitionDialog.field_pb.tryLoadGroupByName(false, "benefits")) {
            GuestPlayConfirmationForm.field_Q = InsetIconLabelRenderer.loadRgbSpriteByName(AccountCreationResultPanel.field_Qb, "benefits", 11091, "headline");
            TutorialMessagePage.field_c = InsetIconLabelRenderer.loadRgbSpriteByName(AccountCreationResultPanel.field_Qb, "benefits", 11091, "blurbpane");
            AsyncUrlDownload.field_i = InsetIconLabelRenderer.loadRgbSpriteByName(AccountCreationResultPanel.field_Qb, "benefits", 11091, "button");
            DirectByteStorage.field_g = InsetIconLabelRenderer.loadRgbSpriteByName(AccountCreationResultPanel.field_Qb, "benefits", 11091, "signup_text");
            IndexedParticleEmitter.field_u = InsetIconLabelRenderer.loadRgbSpriteByName(AccountCreationResultPanel.field_Qb, "benefits", 11091, "menu_text");
            MouseWheelInput.field_g = InsetIconLabelRenderer.loadRgbSpriteByName(AccountCreationResultPanel.field_Qb, "benefits", 11091, "button_frame");
            DelegatingCanvas.field_c = InsetIconLabelRenderer.loadRgbSpriteByName(AccountCreationResultPanel.field_Qb, "benefits", 11091, "arrow");
            Bzip2State.field_e = (BitmapFont) ((Object) StartupRenderingSupport.loadAlphaMaskFontByName(ContentTransitionDialog.field_pb, 200, "large_font", "benefits", AccountCreationResultPanel.field_Qb));
            TextLineMetrics.field_l = (BitmapFont) ((Object) StartupRenderingSupport.loadAlphaMaskFontByName(ContentTransitionDialog.field_pb, 200, "small_font", "benefits", AccountCreationResultPanel.field_Qb));
            var27 = SoftwareRasterizer.field_b;
            var2 = SoftwareRasterizer.field_i;
            var3 = SoftwareRasterizer.field_c;
            SoftwareRasterizer.saveClip(ClientSecureRandomState.field_e);
            var11 = new RgbSprite(4 + DelegatingCanvas.field_c.field_y, DelegatingCanvas.field_c.field_v + 4);
            var11.bindAsRenderTarget();
            DelegatingCanvas.field_c.drawGrayModulated(2, 2, BoundedRandomSupport.field_d);
            StripedProgressWidget.expandSpriteOutline(1, 2, var11.field_y, var11, 0, var11.field_v, 0, false);
            DelegatingCanvas.field_c = var11;
            HighscoreLookupRequest.field_j = DelegatingCanvas.field_c.copyMirroredHorizontally();
            var12 = new RgbSprite(195, 221);
            var6 = var12.field_y / 2;
            var12.bindAsRenderTarget();
            Bzip2State.field_e.drawCentred(StandardContentDialog.substituteIndexedPlaceholders(new String[]{HighscorePlayerNameRecord.field_f}, IntrusiveDeque.field_a, 30496), var6, 40, 16777215, -1);
            TextLineMetrics.field_l.drawCentred(StandardContentDialog.substituteIndexedPlaceholders(new String[]{HighscorePlayerNameRecord.field_f}, AchievementIconEntry.field_t, 30496), var6, 60, 16777215, -1);
            Bzip2State.field_e.drawCentred(StandardContentDialog.substituteIndexedPlaceholders(new String[]{SecondaryNodeDeque.field_f}, RichTextWidget.field_K, 30496), var6, 110, 16777215, -1);
            TextLineMetrics.field_l.drawCentred(StandardContentDialog.substituteIndexedPlaceholders(new String[]{SecondaryNodeDeque.field_f}, ClientSocialListSupport.field_b, 30496), var6, 130, 16777215, -1);
            Bzip2State.field_e.drawCentred(ArchiveSourceManager.field_l, var6, 180, 16777215, -1);
            TextLineMetrics.field_l.drawCentred(AchievementTitleArtwork.field_c, var6, 200, 16777215, -1);
            StripedProgressWidget.expandSpriteOutline(1, 3, var12.field_y, var12, 0, var12.field_v, 0, false);
            TutorialMessagePage.field_c.bindAsRenderTarget();
            var12.draw(18 - TutorialMessagePage.field_c.field_w, -TutorialMessagePage.field_c.field_A + 241);
            for (var7 = 0; var7 < PacketBuffer.field_l.length; var7++) {
              DungeonTooltip.field_b[var7].bindAsRenderTarget();
              TextLineMetrics.field_l.drawParagraph(PacketBuffer.field_l[var7], 3, 3, DungeonTooltip.field_b[var7].field_y - 6, -6 + DungeonTooltip.field_b[var7].field_v, BoundedRandomSupport.field_d, -1, 1, 1, TextLineMetrics.field_l.field_H + TextLineMetrics.field_l.field_E);
              StripedProgressWidget.expandSpriteOutline(1, 3, DungeonTooltip.field_b[var7].field_y, DungeonTooltip.field_b[var7], 0, DungeonTooltip.field_b[var7].field_v, 0, false);
            }
            PacketBuffer.field_l = null;
            IntrusiveNode.field_d = DirectByteStorage.field_g.copy();
            IntrusiveNode.field_d.bindAsRenderTarget();
            DungeonConstructionBudget.recolorGreenDominantPixels(64, -971598481, 0, 0, 2 * SoftwareRasterizer.field_c / 3, SoftwareRasterizer.field_i);
            SoftwareRasterizer.setRasterBuffer(var27, var2, var3);
            SoftwareRasterizer.restoreClip(ClientSecureRandomState.field_e);
            AccountCreationResultPanel.field_Qb = null;
            DungeonMusicAndMenuResources.field_f = 390 + (AsyncUrlDownload.field_i.field_v - MouseWheelInput.field_g.field_v) / 2;
            EditableTextField.field_T = 434 + (AsyncUrlDownload.field_i.field_y - MouseWheelInput.field_g.field_y) / 2;
            DungeonGridAndButtonResources.field_b = (AsyncUrlDownload.field_i.field_v - MouseWheelInput.field_g.field_v) / 2 + 390;
            ArchiveLoadQueue.field_h = (AsyncUrlDownload.field_i.field_y - MouseWheelInput.field_g.field_y) / 2 + 231;
          }
          if (ModalDialog.field_Q == null) {
            return;
          }
          if (MenuScreen.field_z != null &&
            Bzip2State.field_e != null) {
            var28 = SoftwareRasterizer.field_b;
            var2Lifetime1 = SoftwareRasterizer.field_i;
            var3Lifetime1 = SoftwareRasterizer.field_c;
            SoftwareRasterizer.saveClip(ClientSecureRandomState.field_e);
            var14 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{DungeonModalDialog.field_c[LoginDialogState.field_g]}, TutorialScrollResources.field_e, 30496);
            var5 = Bzip2State.field_e.maxLineWidth(var14, PackedBitSet.field_b);
            var6Lifetime1 = Bzip2State.field_e.textHeight(var14, PackedBitSet.field_b, Bzip2State.field_e.field_E + Bzip2State.field_e.field_H);
            var7Lifetime1 = (-var5 + PackedBitSet.field_b) / 2 + IsometricDungeonViewport.field_m;
            var8 = (-var6Lifetime1 + PlainTextTooltip.field_d) / 2 + HighscoreSubmissionQueue.field_b;
            var5 += 6;
            var7Lifetime1 -= 3;
            var6Lifetime1 += 6;
            if (0 > var7Lifetime1) {
              var9_int = -var7Lifetime1;
              var5 = var5 + 2 * var9_int;
              MenuScreen.field_z.field_E = MenuScreen.field_z.field_E + 2 * var9_int;
              IsometricDungeonViewport.field_m = IsometricDungeonViewport.field_m + var9_int;
              MenuScreen.field_z.field_w = MenuScreen.field_z.field_w + var9_int;
              var7Lifetime1 = var7Lifetime1 + var9_int;
              ArchiveSourceManager.field_b = ArchiveSourceManager.field_b - var9_int;
            }
            var8 -= 3;
            if (MenuScreen.field_z.field_E < var7Lifetime1 + var5) {
              var9_intLifetime1 = var5 + (var7Lifetime1 - MenuScreen.field_z.field_E);
              ArchiveSourceManager.field_b = ArchiveSourceManager.field_b - var9_intLifetime1;
              var5 = var5 + var9_intLifetime1 * 2;
              MenuScreen.field_z.field_w = MenuScreen.field_z.field_w + var9_intLifetime1;
              IsometricDungeonViewport.field_m = IsometricDungeonViewport.field_m + var9_intLifetime1;
              MenuScreen.field_z.field_E = MenuScreen.field_z.field_E + var9_intLifetime1 * 2;
              var7Lifetime1 = var7Lifetime1 + var9_intLifetime1;
            }
            if (var8 < 0) {
              var9_intLifetime2 = -var8;
              var6Lifetime1 = var6Lifetime1 + 2 * var9_intLifetime2;
              MenuScreen.field_z.field_G = MenuScreen.field_z.field_G + var9_intLifetime2 * 2;
              ColoredTextLineSupport.field_a = ColoredTextLineSupport.field_a - var9_intLifetime2;
              MenuScreen.field_z.field_A = MenuScreen.field_z.field_A + var9_intLifetime2;
              var8 = var8 + var9_intLifetime2;
              HighscoreSubmissionQueue.field_b = HighscoreSubmissionQueue.field_b + var9_intLifetime2;
            }
            if (var8 + var6Lifetime1 > MenuScreen.field_z.field_G) {
              var9_intLifetime3 = var8 + (var6Lifetime1 - MenuScreen.field_z.field_G);
              var6Lifetime1 = var6Lifetime1 + var9_intLifetime3 * 2;
              ColoredTextLineSupport.field_a = ColoredTextLineSupport.field_a - var9_intLifetime3;
              MenuScreen.field_z.field_G = MenuScreen.field_z.field_G + 2 * var9_intLifetime3;
              var8 = var8 + var9_intLifetime3;
              MenuScreen.field_z.field_A = MenuScreen.field_z.field_A + var9_intLifetime3;
              HighscoreSubmissionQueue.field_b = HighscoreSubmissionQueue.field_b + var9_intLifetime3;
            }
            MenuScreen.field_z.normalizeCanvas();
            var9 = new RgbSprite(MenuScreen.field_z.field_E, MenuScreen.field_z.field_G);
            var9.bindAsRenderTarget();
            Bzip2State.field_e.drawParagraph(var14, IsometricDungeonViewport.field_m, HighscoreSubmissionQueue.field_b, PackedBitSet.field_b, PlainTextTooltip.field_d, 16777215, -1, 1, 1, Bzip2State.field_e.field_H + Bzip2State.field_e.field_E);
            StripedProgressWidget.expandSpriteOutline(1, 3, var9.field_E, var9, 0, var9.field_G, 0, false);
            MenuScreen.field_z.bindAsRenderTarget();
            var9.draw(0, 0);
            IntroSequenceScreen.field_r = new RgbSprite(640, 480);
            IntroSequenceScreen.field_r.bindAsRenderTarget();
            MenuScreen.field_z.drawRotated((MenuScreen.field_z.field_E >> 1) + ArchiveSourceManager.field_b, (MenuScreen.field_z.field_G >> 1) + ColoredTextLineSupport.field_a, IntrusiveDeque.field_f, 4096);
            MenuScreen.field_z = null;
            IntroSequenceScreen.field_r.trimTransparentBorders();
            SoftwareRasterizer.setRasterBuffer(var28, var2Lifetime1, var3Lifetime1);
            SoftwareRasterizer.restoreClip(ClientSecureRandomState.field_e);
          }
          if (IndexedParticleEmitter.field_m != null &&
            null != TextLineMetrics.field_l) {
            var29 = SoftwareRasterizer.field_b;
            var2Lifetime2 = SoftwareRasterizer.field_i;
            var3Lifetime2 = SoftwareRasterizer.field_c;
            SoftwareRasterizer.saveClip(ClientSecureRandomState.field_e);
            var16 = new RgbSprite(412, 43);
            var5_ref_String = StandardContentDialog.substituteIndexedPlaceholders(new String[]{IndexedParticleEmitter.field_m}, ArchiveSourceManager.field_a, 30496);
            IndexedParticleEmitter.field_m = null;
            var16.bindAsRenderTarget();
            TextLineMetrics.field_l.drawParagraph(var5_ref_String, 3, 3, var16.field_y - 6, var16.field_v - 6, 16777215, -1, 0, 1, TextLineMetrics.field_l.field_H + TextLineMetrics.field_l.field_E);
            StripedProgressWidget.expandSpriteOutline(1, 3, var16.field_y, var16, 0, var16.field_v, 0, false);
            ModalDialog.field_Q.bindAsRenderTarget();
            var16.draw(199 - ModalDialog.field_Q.field_w, 83 - ModalDialog.field_Q.field_A);
            SoftwareRasterizer.setRasterBuffer(var29, var2Lifetime2, var3Lifetime2);
            SoftwareRasterizer.restoreClip(ClientSecureRandomState.field_e);
          }
          if (WhirlpoolHasher.field_b != null &&
            TextLineMetrics.field_l != null) {
            var30 = SoftwareRasterizer.field_b;
            var2Lifetime3 = SoftwareRasterizer.field_i;
            var3Lifetime3 = SoftwareRasterizer.field_c;
            SoftwareRasterizer.saveClip(ClientSecureRandomState.field_e);
            var4 = 6 + TextLineMetrics.field_l.maxLineWidth(ClientSecureRandomState.field_h, 640);
            var5Lifetime1 = 20 + WhirlpoolHasher.field_b.field_E + var4;
            var6Lifetime2 = -(var5Lifetime1 / 2) + 427;
            var7Lifetime2 = WhirlpoolHasher.field_b.field_E + (var6Lifetime2 + 20);
            ModalDialog.field_Q.bindAsRenderTarget();
            TextLineMetrics.field_l.drawString(ClientSecureRandomState.field_h, var7Lifetime2 - ModalDialog.field_Q.field_w, TextLineMetrics.field_l.field_H + 155 - (ModalDialog.field_Q.field_A - TextLineMetrics.field_l.field_E), 16777215, -1);
            StripedProgressWidget.expandSpriteOutline(1, 3, var4, ModalDialog.field_Q, -ModalDialog.field_Q.field_w + (var7Lifetime2 - 4), 50, -ModalDialog.field_Q.field_A + 155, false);
            var8Lifetime1 = -((-TextLineMetrics.field_l.field_E - TextLineMetrics.field_l.field_H + (-3 + WhirlpoolHasher.field_b.field_G)) / 2) + (155 - ModalDialog.field_Q.field_A);
            WhirlpoolHasher.field_b.draw(-ModalDialog.field_Q.field_w + var6Lifetime2, var8Lifetime1);
            SoftwareRasterizer.setRasterBuffer(var30, var2Lifetime3, var3Lifetime3);
            SoftwareRasterizer.restoreClip(ClientSecureRandomState.field_e);
            WhirlpoolHasher.field_b = null;
          }
          SoftwareRasterizer.saveClip(ClientSecureRandomState.field_e);
          var1_int = -53 / ((param0 + 30) / 57);
          SoftwareRasterizer.fillRoundedRectangleAlpha(16, 16, 608, 112, 15, DungeonPreviewSelection.field_c, IsometricDungeonViewport.field_u);
          SoftwareRasterizer.fillRoundedRectangleAlpha(231, 144, 393, 232, 15, DungeonPreviewSelection.field_c, IsometricDungeonViewport.field_u);
          if (null != GuestPlayConfirmationForm.field_Q) {
            GuestPlayConfirmationForm.field_Q.draw(0, 0);
          }
          if (TutorialMessagePage.field_c != null) {
            TutorialMessagePage.field_c.draw(0, 0);
          }
          ModalDialog.field_Q.draw(0, 0);
          if (IntroSequenceScreen.field_r != null) {
            IntroSequenceScreen.field_r.draw(0, 0);
          }
          if (AsyncUrlDownload.field_i != null &&
            MouseWheelInput.field_g != null) {
            AsyncUrlDownload.field_i.draw(231, 390);
            var2_ref_cn = DirectByteStorage.field_g;
            if (DungeonSoundEffectPlayback.field_i.field_b == 0) {
              var2_ref_cn = IntrusiveNode.field_d;
            }
            var2_ref_cn.draw(0, 0);
            stackIn_50_0 = DecodedSpriteMetrics.field_e;
            if (DungeonSoundEffectPlayback.field_i.field_b == 0) {
              stackIn_51_1 = 4;
            } else {
              stackIn_51_1 = 3;
            }
            var3Lifetime4 = (ChatMessage.lookupFixedPointSine(stackIn_50_0 << stackIn_51_1, (byte) 86) * 40 >> 16) + 40;
            if (var3Lifetime4 > 0) {
              AsyncUrlDownload.field_i.drawAdditive(230, 389, var3Lifetime4);
              AsyncUrlDownload.field_i.drawAdditive(232, 389, var3Lifetime4);
              AsyncUrlDownload.field_i.drawAdditive(232, 391, var3Lifetime4);
              AsyncUrlDownload.field_i.drawAdditive(230, 391, var3Lifetime4);
              var2_ref_cn.drawAdditive(1, 1, var3Lifetime4);
              var2_ref_cn.drawAdditive(-1, 1, var3Lifetime4);
              var2_ref_cn.drawAdditive(1, -1, var3Lifetime4);
              var2_ref_cn.drawAdditive(-1, -1, var3Lifetime4);
            }
            stackIn_57_0 = (DungeonSoundEffectPlayback.field_i.field_b == 0);
            SoundEffect.drawMembershipButton(stackIn_57_0, ArchiveLoadQueue.field_h, 127, DungeonGridAndButtonResources.field_b);
          }
          if (AsyncUrlDownload.field_i != null &&
            null != MouseWheelInput.field_g) {
            AsyncUrlDownload.field_i.draw(434, 390);
            IndexedParticleEmitter.field_u.draw(0, 0);
            if (1 == DungeonSoundEffectPlayback.field_i.field_b) {
              DungeonConstructionBudget.recolorGreenDominantPixels(64, -971598481, 436, 392, 7 * AsyncUrlDownload.field_i.field_v / 12, -4 + AsyncUrlDownload.field_i.field_y);
            }
            stackIn_67_0 = (1 == DungeonSoundEffectPlayback.field_i.field_b);
            SoundEffect.drawMembershipButton(stackIn_67_0, EditableTextField.field_T, 126, DungeonMusicAndMenuResources.field_f);
          }
          if (DelegatingCanvas.field_c != null) {
            var2Lifetime4 = -(DelegatingCanvas.field_c.field_G / 2) + 357;
            DelegatingCanvas.field_c.draw(-DelegatingCanvas.field_c.field_E + 269, var2Lifetime4);
            HighscoreLookupRequest.field_j.draw(586, var2Lifetime4);
            if (var2Lifetime4 < SpriteAnimation.field_h &&
              var2Lifetime4 + DelegatingCanvas.field_c.field_v > SpriteAnimation.field_h) {
              var3Lifetime5 = 40 + (ChatMessage.lookupFixedPointSine(DecodedSpriteMetrics.field_e << 4, (byte) 86) * 40 >> 16);
              if (var3Lifetime5 <= 0) {
                TriangleMesh.drawMembershipScreenshotPreview(245);
                DungeonTooltip.field_b[DisplayNameAvailabilityCheck.field_f].draw(269, 340);
                return;
              }
              if (RaiderSelectionWidget.field_S > -DelegatingCanvas.field_c.field_y + 269 &&
                RaiderSelectionWidget.field_S < 269) {
                DelegatingCanvas.field_c.drawAdditive(269 - DelegatingCanvas.field_c.field_E - 1, var2Lifetime4 - 1, var3Lifetime5);
                DelegatingCanvas.field_c.drawAdditive(-DelegatingCanvas.field_c.field_E + 269 + 1, -1 + var2Lifetime4, var3Lifetime5);
                DelegatingCanvas.field_c.drawAdditive(-DelegatingCanvas.field_c.field_E + 269 - 1, 1 + var2Lifetime4, var3Lifetime5);
                DelegatingCanvas.field_c.drawAdditive(269 - DelegatingCanvas.field_c.field_E + 1, 1 + var2Lifetime4, var3Lifetime5);
              } else {
                if (RaiderSelectionWidget.field_S > 586 &&
                  DelegatingCanvas.field_c.field_y + 586 > RaiderSelectionWidget.field_S) {
                  HighscoreLookupRequest.field_j.drawAdditive(585, -1 + var2Lifetime4, var3Lifetime5);
                  HighscoreLookupRequest.field_j.drawAdditive(587, var2Lifetime4 - 1, var3Lifetime5);
                  HighscoreLookupRequest.field_j.drawAdditive(585, 1 + var2Lifetime4, var3Lifetime5);
                  HighscoreLookupRequest.field_j.drawAdditive(587, var2Lifetime4 + 1, var3Lifetime5);
                }
              }
            }
          }
          TriangleMesh.drawMembershipScreenshotPreview(245);
          DungeonTooltip.field_b[DisplayNameAvailabilityCheck.field_f].draw(269, 340);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1), "he.G(" + param0 + ')');
        }
    }

    final static void drawAdditivelyTintedSpriteMask(int[] param0, int param1, boolean param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13, int[] param14) {
        int incrementValue$1 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var15_int = 0;
        RuntimeException var15 = null;
        int var16 = 0;
        int var17 = 0;
        var17 = DungeonAssault.field_K;
        try {
          var15_int = param5 & 16711935;
          var16 = param5 & 65280;
          for (param1 = -param3; param1 < 0; param1++) {
            for (param13 = -param4; param13 < 0; param13++) {
              param12 = param14[param9++];
              if (param12 != 0) {
                param12 = param12 >> 16;
                param6 = param0[param8];
                param12 = (var16 * param12 & 16711680 | -16711936 & param12 * var15_int) >>> 8;
                param11 = param6 + param12;
                param12 = (16711935 & param6) + (16711935 & param12);
                param6 = (param12 & 16777472) + (65536 & -param12 + param11);
                incrementValue$1 = param8;
                param8++;
                param0[incrementValue$1] = ClientSoundAndTextSupport.bitwiseOr(-(param6 >>> 8) + param6, -param6 + param11);
              } else {
                param8++;
              }
            }
            param8 = param8 + param7;
            param9 = param9 + param10;
          }
          if (param2) {
            AgeValidator.loadMembershipInterfaceAssets((byte) -34);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var15 = decompiledCaughtException;
          stackIn_15_0 = var15;
          stackIn_15_1 = new StringBuilder().append("he.B(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(',');
          if (param14 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    static {
        field_r = "The mysterious and sultry dark elf assassin knows that the quickest way to someone's heart is through their chest cavity. She has honed the art of assassination to perfection.";
        field_o = new int[]{74, 70, 73, 70, 0};
        field_n = "Unpacking animations";
        field_q = "Creating a Jagex account is simple and free. Your account will remember your progress, highscores and achievements in every game. You can also use it to play some of our multiplayer games - and Jagex's other games!<br><br><col=2164A2>Please note - if you have a RuneScape account, you can click 'Go Back' and use your existing account to log in!</col>";
    }
}
