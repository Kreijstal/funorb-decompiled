/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DualLinkNodeHashTable {
    static volatile int pressX;
    private int field_d;
    private DualLinkNode[] field_i;
    private long field_e;
    static Sprite[] field_k;
    static String field_c;
    static int field_f;
    static String[][] field_h;
    private DualLinkNode field_j;
    static String field_b;
    static int field_g;

    final DualLinkNode findFirstForKey(boolean param0, long param1) {
        DualLinkNode var5 = null;
        int var6 = TorChallenge.field_F ? 1 : 0;
        this.field_e = param1;
        DualLinkNode var4 = this.field_i[(int)((long)(this.field_d - 1) & param1)];
        this.field_j = var4.secondaryNext;
        while (this.field_j != var4) {
          if (param1 == this.field_j.field_l) {
            var5 = this.field_j;
            this.field_j = this.field_j.secondaryNext;
            return var5;
          }
          this.field_j = this.field_j.secondaryNext;
        }
        this.field_j = null;
        if (!param0) {
          DualLinkNodeHashTable.clearStaticReferences(-111);
          return null;
        }
        return null;
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_h = (String[][]) null;
        field_b = null;
        field_k = null;
        if (param0 != 2432) {
          DualLinkNodeHashTable.drawHalfBlendedFlatTriangle(-83, -115, 30, -114, -9, 120, 10, -28);
        }
    }

    final static void drawHalfBlendedFlatTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var9 = TorChallenge.field_F ? 1 : 0;
        if (param5 == 0) {
          if (param7 > param6) {
            if (param7 < param4) {
              ArchiveLoadRequirement.rasterizeHalfBlendedFlatTriangle(param6, (byte) -55, param4, param3, param0, param7, SoftwareRasterizer.pixels, param1, param2);
              return;
            }
            if (param6 < param4) {
              ArchiveLoadRequirement.rasterizeHalfBlendedFlatTriangle(param6, (byte) -75, param7, param3, param2, param4, SoftwareRasterizer.pixels, param1, param0);
              return;
            }
            ArchiveLoadRequirement.rasterizeHalfBlendedFlatTriangle(param4, (byte) -126, param7, param3, param1, param6, SoftwareRasterizer.pixels, param2, param0);
            return;
          }
          if (param6 < param4) {
            ArchiveLoadRequirement.rasterizeHalfBlendedFlatTriangle(param7, (byte) 111, param4, param3, param1, param6, SoftwareRasterizer.pixels, param0, param2);
            return;
          }
          if (param4 > param7) {
            ArchiveLoadRequirement.rasterizeHalfBlendedFlatTriangle(param7, (byte) 91, param6, param3, param2, param4, SoftwareRasterizer.pixels, param0, param1);
            return;
          }
          ArchiveLoadRequirement.rasterizeHalfBlendedFlatTriangle(param4, (byte) -83, param6, param3, param0, param7, SoftwareRasterizer.pixels, param2, param1);
          return;
        }
        pressX = 117;
        if (param7 > param6) {
          if (param7 < param4) {
            ArchiveLoadRequirement.rasterizeHalfBlendedFlatTriangle(param6, (byte) -55, param4, param3, param0, param7, SoftwareRasterizer.pixels, param1, param2);
            return;
          }
          if (param6 < param4) {
            ArchiveLoadRequirement.rasterizeHalfBlendedFlatTriangle(param6, (byte) -75, param7, param3, param2, param4, SoftwareRasterizer.pixels, param1, param0);
            return;
          }
          ArchiveLoadRequirement.rasterizeHalfBlendedFlatTriangle(param4, (byte) -126, param7, param3, param1, param6, SoftwareRasterizer.pixels, param2, param0);
          return;
        }
        if (param6 < param4) {
          ArchiveLoadRequirement.rasterizeHalfBlendedFlatTriangle(param7, (byte) 111, param4, param3, param1, param6, SoftwareRasterizer.pixels, param0, param2);
          return;
        }
        if (param4 > param7) {
          ArchiveLoadRequirement.rasterizeHalfBlendedFlatTriangle(param7, (byte) 91, param6, param3, param2, param4, SoftwareRasterizer.pixels, param0, param1);
          return;
        }
        ArchiveLoadRequirement.rasterizeHalfBlendedFlatTriangle(param4, (byte) -83, param6, param3, param0, param7, SoftwareRasterizer.pixels, param2, param1);
    }

    final DualLinkNode findNextForKey(byte param0) {
        DualLinkNode var2;
        DualLinkNode var3;
        int var4;
        DualLinkNode var2Lifetime1;
        DualLinkNode var3Lifetime1;
        var4 = TorChallenge.field_F ? 1 : 0;
        if (null == this.field_j) {
          return null;
        }
        if (param0 > 122) {
          var2 = this.field_i[(int)((long)(this.field_d - 1) & this.field_e)];
          while (true) {
            if (this.field_j == var2) {
              this.field_j = null;
              return null;
            }
            if (~this.field_e != ~this.field_j.field_l) {
              this.field_j = this.field_j.secondaryNext;
              continue;
            }
            break;
          }
          var3 = this.field_j;
          this.field_j = this.field_j.secondaryNext;
          return var3;
        }
        this.field_e = 17L;
        var2Lifetime1 = this.field_i[(int)((long)(this.field_d - 1) & this.field_e)];
        while (true) {
          if (this.field_j == var2Lifetime1) {
            this.field_j = null;
            return null;
          }
          if (~this.field_e != ~this.field_j.field_l) {
            this.field_j = this.field_j.secondaryNext;
            continue;
          }
          break;
        }
        var3Lifetime1 = this.field_j;
        this.field_j = this.field_j.secondaryNext;
        return var3Lifetime1;
    }

    DualLinkNodeHashTable(int param0) {
        int var2 = 0;
        DualLinkNode dupTemp$0 = null;
        DualLinkNode var3 = null;
        this.field_i = new DualLinkNode[param0];
        this.field_d = param0;
        for (var2 = 0; param0 > var2; var2++) {
          dupTemp$0 = new DualLinkNode();
          var3 = dupTemp$0;
          this.field_i[var2] = dupTemp$0;
          var3.secondaryPrevious = var3;
          var3.secondaryNext = var3;
        }
    }

    final void put(long param0, DualLinkNode param1, int param2) {
        DualLinkNode var5 = null;
        try {
          if (param1.secondaryPrevious != null) {
            param1.unlinkSecondary(12695);
          }
          var5 = this.field_i[(int)(param0 & (long)(this.field_d - 1))];
          param1.secondaryNext = var5;
          param1.secondaryPrevious = var5.secondaryPrevious;
          param1.secondaryPrevious.secondaryNext = param1;
          param1.field_l = param0;
          param1.secondaryNext.secondaryPrevious = param1;
          int var6 = 87 / ((35 - param2) / 63);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "aa.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        pressX = 0;
        field_c = "Use this alternative as your account name";
        field_h = new String[][]{new String[]{"Welcome to Tor Challenge! Use the <img=1> and <img=0> arrow keys to move to the next sign.", "You can press <img=3>, <img=5> or <img=4> to jump. Jump up to the next sign.", "Try jumping while holding the <img=0> arrow key to make it across this gap. Don't worry if you fall, just jump back to this sign and try again.", "Down these steps is a monster. Hold the <img=6> key to attack.", "This potion will restore one orb of health. You will only be able to pick this up when it is needed.", "Give your new skills a try by battling up these steps. Watch out for monsters and remember to press <img=6> to attack them.", "Watch out for holes! They usually lead to danger or earlier parts of the tower. Jump over this one by pressing <img=3>, <img=5> or <img=4>.", "This is a power seal. Your aim on each tower is to collect them all. If you die, you will start at the last seal you collected and regain your health.", "Jump over the hole by pressing <img=3>, <img=5> or <img=4>.", "Battle your way up this tower. You can attack while in the air by pressing <img=6>.", "Here is a second seal. Only three more to go.", "Watch out for the spitter above. It will shoot every few seconds. You can deflect its shots with an attack, but it is usually better to hit these from behind.", "At many stages in your quest you will have a choice on where to go.  Remember that exploration can be very rewarding!", "Do you see the large glowing door above you? This is the exit - it will take you to the next tower. The exit opens up when you've collected three seals on the tower.", "Don't forget to jump over the holes. Otherwise, you will have to repeat parts of the tower.", "Make a giant leap to the seal. You can jump quite far with a run up, so go for it!", "Well done for reaching the top of the tower! On collecting this seal you should have seen that you now have an extra health orb. You get an extra orb for every 5 seals you collect, so it's worth collecting them all.", "Just walk into the exit and press <img=2> to proceed to the next tower. Good luck on your quest."}, new String[]{"Fight your way around the tower to the seal on your left. Remember to press <img=6> to attack and <img=5> to jump.", "It is possible to jump from this platform up to the silver coin on the left.", "Collecting this super crystal will give you ten seconds to collect 10 bonus crystals. Getting them all will give you a score multiplier and an extra life!", "Don't fall down here, you will be back at the start of the tower! Jump up to the left.", "Time your fall carefully to dodge the runners below.", "Be careful when attacking the thudder above. It will deal two points of damage if it hits you!", "Most towers have many hidden shortcuts. You could have got here from the platform down to the left.", "If you're not doing so well you can run back to the previous seal to get your health back.", "This tower's exit is up and to the right, but leaving now means you will not have collected all five of the seals.", "Wait here and a platform will come to take you across the gap. Try not to fall off.", "Did you spot the seal back to the right? Don't forget to collect it.", "Watch out when fighting near moving platforms as they can be destroyed. If you destroy one by mistake, it will reappear if you leave then come back."}, new String[]{"Watch out: slimer!", "Watch out: more slimers!", "The next seal is up to the right - try to find a route to it.", "This wall is too high to jump over from here, but you should be able to reach the seal in a different way.", "Watch your step!", "A good tactic for slimers is to jump up and knock them off the ceiling.", "To reach the exit, go left."}, new String[]{"Choose your route carefully and stay aware at all times.", "Test of agility.", "Test of combat.", "Watch out on the platform above.", "This door leads to the other side of the tower. Press <img=2> to enter it.", "Beware of the powerful thudders above. They can throw rocks down at you.", "Slimer alert!", "Through this door lies the other side of the tower. Press <img=2> to enter it.", "Don't forget that moving platforms can be destroyed.", "Be very careful on the platforms above. Some enemies will respawn quickly after being killed.", "Well done for making it through. The seal is just above, to the left.", "Look for uncollected coins to work out where you haven't been yet.", "Beware: extreme danger beyond!", "Beware: extreme danger above!"}, new String[]{"Don't stand here reading this for too long. Those rocketeers will get you!", "Getting jade coins is hard without the right tools. Maybe you should come back later...", "Time your jumps well.", "Don't fall!", "Keep going, you can make it.", "He who hesitates is lost.", "Well done!", "This door leads to the exit.", "Look out above."}, new String[]{""}};
        field_b = "Discard";
    }
}
