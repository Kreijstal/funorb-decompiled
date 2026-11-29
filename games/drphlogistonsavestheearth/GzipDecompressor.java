/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GzipDecompressor {
    private java.util.zip.Inflater field_b;
    static String[][] field_a;

    private GzipDecompressor(int param0, int param1, int param2) {
    }

    final static int getAssetLoadingProgress(boolean param0) {
        if (SocketConnector.field_f < 2) {
          return 0;
        }
        if (ClientPreferencesSupport.field_c == 0) {
          if (!AccountCreationResultPanel.field_Jb.ensureIndexLoaded(0)) {
            return 20;
          }
          if (!AccountCreationResultPanel.field_Jb.tryLoadGroupByName(255, "commonui")) {
            return 40;
          }
          if (!ResourceLoadingProgress.field_i.ensureIndexLoaded(0)) {
            return 50;
          }
          if (!ResourceLoadingProgress.field_i.tryLoadGroupByName(255, "commonui")) {
            return 60;
          }
          if (!MusicPatch.field_t.ensureIndexLoaded(0)) {
            return 70;
          }
          if (!MusicPatch.field_t.tryLoadAllGroups((byte) 54)) {
            return 80;
          }
        } else {
          if (DiskArchiveRequest.field_I != null) {
            if (!DiskArchiveRequest.field_I.ensureIndexLoaded(0)) {
              return 14;
            }
            if (!DiskArchiveRequest.field_I.hasGroupName((byte) 12, "")) {
              return 29;
            }
            if (!DiskArchiveRequest.field_I.tryLoadGroupByName(255, "")) {
              return 29;
            }
          }
          if (!AccountCreationResultPanel.field_Jb.ensureIndexLoaded(0)) {
            return 43;
          }
          if (!AccountCreationResultPanel.field_Jb.tryLoadGroupByName(255, "commonui")) {
            return 57;
          }
          if (!ResourceLoadingProgress.field_i.ensureIndexLoaded(0)) {
            return 71;
          }
          if (!ResourceLoadingProgress.field_i.tryLoadGroupByName(255, "commonui")) {
            return 80;
          }
          if (!MusicPatch.field_t.ensureIndexLoaded(0)) {
            return 82;
          }
          if (!MusicPatch.field_t.tryLoadAllGroups((byte) 22)) {
            return 86;
          }
        }
        if (!param0) {
          return 119;
        }
        return 100;
    }

    final static void allocateRankingRowBuffers(int param0, int param1, int param2) {
        if (null == MutableModelMesh.field_t ||
          !(MutableModelMesh.field_t.length >= param0)) {
          MutableModelMesh.field_t = new int[2 * param0];
        }
        if (null == RankingAndProgressState.field_i ||
          !(RankingAndProgressState.field_i.length >= param0)) {
          RankingAndProgressState.field_i = new int[param0 * 2];
        }
        if (param1 < 48) {
          GzipDecompressor.getAssetLoadingProgress(true);
        }
        if (null != AsyncUrlDownload.field_h &&
          param0 <= AsyncUrlDownload.field_h.length) {
          if (CommonInterfaceResources.field_a == null) {
            CommonInterfaceResources.field_a = new int[param0 * 2];
            if (null == OutgoingClientTraffic.field_d ||
              !(param0 <= OutgoingClientTraffic.field_d.length)) {
              OutgoingClientTraffic.field_d = new int[param0 * 2];
            }
            if (null == GameResourceArchive.field_c ||
              !(param0 <= GameResourceArchive.field_c.length)) {
              GameResourceArchive.field_c = new int[2 * param0];
            }
            if (null == ProgressPacketAndFixedPointSupport.field_a) {
              ProgressPacketAndFixedPointSupport.field_a = new int[2 * (param2 + param0)];
              if (null == ScriptFontResources.field_c ||
                !(ScriptFontResources.field_c.length >= param0)) {
                ScriptFontResources.field_c = new boolean[param0 * 2];
              }
            } else {
              if (ProgressPacketAndFixedPointSupport.field_a.length < param2 + param0) {
                ProgressPacketAndFixedPointSupport.field_a = new int[2 * (param2 + param0)];
                if (null == ScriptFontResources.field_c ||
                  !(ScriptFontResources.field_c.length >= param0)) {
                  ScriptFontResources.field_c = new boolean[param0 * 2];
                }
              } else {
                if (null == ScriptFontResources.field_c) {
                  ScriptFontResources.field_c = new boolean[param0 * 2];
                } else {
                  if (ScriptFontResources.field_c.length < param0) {
                    ScriptFontResources.field_c = new boolean[param0 * 2];
                  }
                }
              }
            }
          } else {
            if (CommonInterfaceResources.field_a.length < param0) {
              CommonInterfaceResources.field_a = new int[param0 * 2];
              if (null == OutgoingClientTraffic.field_d ||
                !(param0 <= OutgoingClientTraffic.field_d.length)) {
                OutgoingClientTraffic.field_d = new int[param0 * 2];
              }
              if (null == GameResourceArchive.field_c ||
                !(param0 <= GameResourceArchive.field_c.length)) {
                GameResourceArchive.field_c = new int[2 * param0];
              }
              if (null == ProgressPacketAndFixedPointSupport.field_a ||
                !(ProgressPacketAndFixedPointSupport.field_a.length >= param2 + param0)) {
                ProgressPacketAndFixedPointSupport.field_a = new int[2 * (param2 + param0)];
              }
            } else {
              if (null == OutgoingClientTraffic.field_d ||
                !(param0 <= OutgoingClientTraffic.field_d.length)) {
                OutgoingClientTraffic.field_d = new int[param0 * 2];
              }
              if (null == GameResourceArchive.field_c ||
                !(param0 <= GameResourceArchive.field_c.length)) {
                GameResourceArchive.field_c = new int[2 * param0];
              }
              if (null == ProgressPacketAndFixedPointSupport.field_a) {
                ProgressPacketAndFixedPointSupport.field_a = new int[2 * (param2 + param0)];
              } else {
                if (ProgressPacketAndFixedPointSupport.field_a.length < param2 + param0) {
                  ProgressPacketAndFixedPointSupport.field_a = new int[2 * (param2 + param0)];
                }
              }
            }
            if (null == ScriptFontResources.field_c) {
              ScriptFontResources.field_c = new boolean[param0 * 2];
            } else {
              if (ScriptFontResources.field_c.length < param0) {
                ScriptFontResources.field_c = new boolean[param0 * 2];
              }
            }
          }
          BoundedRandomAccessFile.field_f = -2147483648;
          AlienBackgroundArtwork.field_c = 2147483647;
          LevelArchiveSupport.field_b = -2147483648;
          BranchingArcEffect.field_b = 0;
          MusicPatchNode.field_B = 2147483647;
          return;
        }
        AsyncUrlDownload.field_h = new int[param0 * 2];
        if (CommonInterfaceResources.field_a == null) {
          CommonInterfaceResources.field_a = new int[param0 * 2];
          if (null == OutgoingClientTraffic.field_d ||
            !(param0 <= OutgoingClientTraffic.field_d.length)) {
            OutgoingClientTraffic.field_d = new int[param0 * 2];
          }
          if (null == GameResourceArchive.field_c ||
            !(param0 <= GameResourceArchive.field_c.length)) {
            GameResourceArchive.field_c = new int[2 * param0];
          }
          if (null == ProgressPacketAndFixedPointSupport.field_a ||
            !(ProgressPacketAndFixedPointSupport.field_a.length >= param2 + param0)) {
            ProgressPacketAndFixedPointSupport.field_a = new int[2 * (param2 + param0)];
          }
          if (null == ScriptFontResources.field_c ||
            !(ScriptFontResources.field_c.length >= param0)) {
            ScriptFontResources.field_c = new boolean[param0 * 2];
          }
        } else {
          if (CommonInterfaceResources.field_a.length >= param0) {
            if (null == OutgoingClientTraffic.field_d ||
              !(param0 <= OutgoingClientTraffic.field_d.length)) {
              OutgoingClientTraffic.field_d = new int[param0 * 2];
            }
            if (null == GameResourceArchive.field_c ||
              !(param0 <= GameResourceArchive.field_c.length)) {
              GameResourceArchive.field_c = new int[2 * param0];
            }
            if (null == ProgressPacketAndFixedPointSupport.field_a ||
              !(ProgressPacketAndFixedPointSupport.field_a.length >= param2 + param0)) {
              ProgressPacketAndFixedPointSupport.field_a = new int[2 * (param2 + param0)];
            }
            if (null == ScriptFontResources.field_c ||
              !(ScriptFontResources.field_c.length >= param0)) {
              ScriptFontResources.field_c = new boolean[param0 * 2];
            }
          } else {
            CommonInterfaceResources.field_a = new int[param0 * 2];
            if (null == OutgoingClientTraffic.field_d ||
              !(param0 <= OutgoingClientTraffic.field_d.length)) {
              OutgoingClientTraffic.field_d = new int[param0 * 2];
            }
            if (null == GameResourceArchive.field_c ||
              !(param0 <= GameResourceArchive.field_c.length)) {
              GameResourceArchive.field_c = new int[2 * param0];
            }
            if (null == ProgressPacketAndFixedPointSupport.field_a ||
              !(ProgressPacketAndFixedPointSupport.field_a.length >= param2 + param0)) {
              ProgressPacketAndFixedPointSupport.field_a = new int[2 * (param2 + param0)];
            }
            if (null != ScriptFontResources.field_c &&
              ScriptFontResources.field_c.length >= param0) {
              BoundedRandomAccessFile.field_f = -2147483648;
              AlienBackgroundArtwork.field_c = 2147483647;
              LevelArchiveSupport.field_b = -2147483648;
              BranchingArcEffect.field_b = 0;
              MusicPatchNode.field_B = 2147483647;
              return;
            }
            ScriptFontResources.field_c = new boolean[param0 * 2];
          }
        }
        BoundedRandomAccessFile.field_f = -2147483648;
        AlienBackgroundArtwork.field_c = 2147483647;
        LevelArchiveSupport.field_b = -2147483648;
        BranchingArcEffect.field_b = 0;
        MusicPatchNode.field_B = 2147483647;
    }

    public GzipDecompressor() {
        this(-1, 1000000, 1000000);
    }

    final void decompress(byte[] param0, PacketBuffer param1, int param2) {
        try {
          RuntimeException stackIn_15_0 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          StringBuilder stackIn_18_1 = null;
          String stackIn_19_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var4 = null;
          RuntimeException var4_ref = null;
          try {
            if (param1.payload[param1.position] == 31 &&
              param1.payload[param1.position + 1] == -117) {
              if (null == this.field_b) {
                this.field_b = new java.util.zip.Inflater(true);
              }
              try {
                this.field_b.setInput(param1.payload, param1.position + 10, -param1.position + (-18 + param1.payload.length));
                if (param2 != -1) {
                  return;
                }
                this.field_b.inflate(param0);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var4 = (Exception) (Object) decompiledCaughtException;
                this.field_b.reset();
                throw new RuntimeException("");
              }
              this.field_b.reset();
              return;
            }
            throw new RuntimeException("");
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_15_0 = var4_ref;
            stackIn_15_1 = new StringBuilder().append("mg.C(");
            if (param0 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
            if (param1 == null) {
              stackIn_19_2 = "null";
            } else {
              stackIn_19_2 = "{...}";
            }
            throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 5) {
          return;
        }
        field_a = (String[][]) null;
    }

    static {
        field_a = new String[][]{new String[]{"Dr Phlogiston's personal journal, October 18th", "I have received an urgent telephone call from Major General Fitzroy of the Royal Guard. It seems there is an unknown fleet of flying ships approaching my city!", "I must bring forward the demonstration of my aerial gunboat.", "The Major General had me posing for a photograph of my craft while I awaited the arrival of my pilot.", "My pilot seems a most peculiar young man.", "His name is Captain Piercy.", "", "I hope, for all our sakes, that his piloting skills are better than his manners, and his dress sense!"}, new String[]{"October 20th: Success! My aerial gunboat has proved its worth in the defence of Brighton. The strange invaders were repelled, but it appears they were merely regrouping. I have just received a telegram, from Bath this time. We must fly there immediately to fight off another fleet of these infernal creatures!"}, new String[]{"October 23rd: Cpt. Piercy still worries me. He takes far too much delight in pushing my aerial gunboat to its very limits! Another wave of mechanical monsters is fast approaching London. Cpt. Piercy can scarcely contain his excitement at the prospect of yet another aerial confrontation."}, new String[]{"October 25th: After fighting off three separate fleets, we have enjoyed a brief respite. I have used this time to finish the installation of some new experimental systems.", "We must now take to the skies once again, this time to leave Earth far behind us. The Astronomer Royal came to see me with terrifying news: he has found the invaders in the empty space above our sky!", "Thus do Cpt. Piercy and I rush to the aerial gunboat, to launch ourselves towards them once more."}, new String[]{"October 30th: Captain Piercy's demeanour has become far more serious since we flew into space. Perhaps it has dawned upon him how dangerous this enemy we face is, or perhaps he caught a glimpse, as I did, of the Earth as it looks from this distance. Our home, and everything we have ever seen or done, can now be hidden from view by a single thumb."}, new String[]{"November 4th: I no longer doubt Captain Piercy's skills one jot. We have flown almost to our destination, and he has wielded this craft as a weapon far deadlier than I thought possible. His skills will be tested further still, as another wave of alien craft has been launched against us..."}, new String[]{"November 7th: I can no longer hear Earth on the wireless. It is no surprise given the great distance.", "One thing I can detect, though, is a strange chattering; I assume it to be wireless signals from these...alien...creatures.", "I have given Captain Piercy the signals' bearings. Let us see what fate has in store for us..."}, new String[]{"November 8th: I have modified my wireless equipment to indicate the direction of the strongest signal sources on this alien planet, and we have set course for the nearest of them. I pray it is not too late to head off this invasion and save Earth..."}, new String[]{"November 9th: We barely survived that last attack run. Neither of us can bear to think what will happen to Earth if we do not destroy these invaders once and for all!"}};
    }
}
