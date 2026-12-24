package fpmre;

final class Aot0 {
    static int run(ArmInterpreter c, int k) throws Exception {
        int[] r = c.state.r;
        GuestMemory m = c.memory;
        switch (k) {
        case 7388: return b1cdc(c, r, m);
        case 7424: return b1d00(c, r, m);
        case 7464: return b1d28(c, r, m);
        case 7848: return b1ea8(c, r, m);
        case 7852: return b1eac(c, r, m);
        case 7892: return b1ed4(c, r, m);
        case 7936: return b1f00(c, r, m);
        case 8056: return b1f78(c, r, m);
        case 8064: return b1f80(c, r, m);
        case 8080: return b1f90(c, r, m);
        case 8276: return b2054(c, r, m);
        case 8320: { int n = 0; do { n += b2080(c, r, m); } while (r[15] == 8320 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 8352: return b20a0(c, r, m);
        case 8384: return b20c0(c, r, m);
        case 8428: return b20ec(c, r, m);
        case 8452: { int n = 0; do { n += b2104(c, r, m); } while (r[15] == 8452 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 8484: return b2124(c, r, m);
        case 8528: return b2150(c, r, m);
        case 8544: return b2160(c, r, m);
        case 8548: { int n = 0; do { n += b2164(c, r, m); } while (r[15] == 8548 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 8588: return b218c(c, r, m);
        case 8592: return b2190(c, r, m);
        case 8608: { int n = 0; do { n += b21a0(c, r, m); } while (r[15] == 8608 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 8632: return b21b8(c, r, m);
        case 8916: return b22d4(c, r, m);
        case 8924: return b22dc(c, r, m);
        case 10832: return b2a50(c, r, m);
        case 10856: return b2a68(c, r, m);
        case 10868: return b2a74(c, r, m);
        case 10880: return b2a80(c, r, m);
        case 10892: return b2a8c(c, r, m);
        case 10944: return b2ac0(c, r, m);
        case 12044: return b2f0c(c, r, m);
        case 12148: return b2f74(c, r, m);
        case 12196: return b2fa4(c, r, m);
        case 12204: return b2fac(c, r, m);
        case 12316: return b301c(c, r, m);
        case 12328: return b3028(c, r, m);
        case 12336: return b3030(c, r, m);
        case 12348: return b303c(c, r, m);
        case 12356: return b3044(c, r, m);
        case 12364: return b304c(c, r, m);
        case 12388: return b3064(c, r, m);
        case 12396: return b306c(c, r, m);
        case 12412: return b307c(c, r, m);
        case 12592: return b3130(c, r, m);
        case 12980: return b32b4(c, r, m);
        case 13108: return b3334(c, r, m);
        case 13124: return b3344(c, r, m);
        case 13148: return b335c(c, r, m);
        case 13176: return b3378(c, r, m);
        case 13248: return b33c0(c, r, m);
        case 13312: return b3400(c, r, m);
        case 13360: return b3430(c, r, m);
        case 13432: return b3478(c, r, m);
        case 13500: return b34bc(c, r, m);
        case 13532: { int n = 0; do { n += b34dc(c, r, m); } while (r[15] == 13532 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 13544: return b34e8(c, r, m);
        case 13576: return b3508(c, r, m);
        case 13664: { int n = 0; do { n += b3560(c, r, m); } while (r[15] == 13664 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 13704: { int n = 0; do { n += b3588(c, r, m); } while (r[15] == 13704 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 13752: return b35b8(c, r, m);
        case 13808: return b35f0(c, r, m);
        case 13816: return b35f8(c, r, m);
        case 13848: return b3618(c, r, m);
        case 14304: return b37e0(c, r, m);
        case 14336: return b3800(c, r, m);
        case 14360: return b3818(c, r, m);
        case 14392: return b3838(c, r, m);
        case 14672: { int n = 0; do { n += b3950(c, r, m); } while (r[15] == 14672 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 15692: return b3d4c(c, r, m);
        case 15724: return b3d6c(c, r, m);
        case 15752: return b3d88(c, r, m);
        case 15792: return b3db0(c, r, m);
        case 15840: return b3de0(c, r, m);
        case 15856: return b3df0(c, r, m);
        case 15896: return b3e18(c, r, m);
        case 15916: return b3e2c(c, r, m);
        case 15924: return b3e34(c, r, m);
        case 15952: return b3e50(c, r, m);
        case 15956: return b3e54(c, r, m);
        case 15964: return b3e5c(c, r, m);
        case 19352: return b4b98(c, r, m);
        case 21956: { int n = 0; do { n += b55c4(c, r, m); } while (r[15] == 21956 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 21992: return b55e8(c, r, m);
        case 25164: return b624c(c, r, m);
        case 25188: return b6264(c, r, m);
        case 25200: return b6270(c, r, m);
        case 26044: return b65bc(c, r, m);
        case 26060: return b65cc(c, r, m);
        case 26064: return b65d0(c, r, m);
        case 26092: return b65ec(c, r, m);
        case 26112: return b6600(c, r, m);
        case 27640: return b6bf8(c, r, m);
        case 27656: return b6c08(c, r, m);
        case 27668: return b6c14(c, r, m);
        case 27692: return b6c2c(c, r, m);
        case 27708: return b6c3c(c, r, m);
        case 27712: return b6c40(c, r, m);
        case 27720: return b6c48(c, r, m);
        case 27724: return b6c4c(c, r, m);
        case 28768: return b7060(c, r, m);
        case 28792: return b7078(c, r, m);
        case 28896: return b70e0(c, r, m);
        case 28916: return b70f4(c, r, m);
        case 29432: return b72f8(c, r, m);
        case 29436: return b72fc(c, r, m);
        case 29448: return b7308(c, r, m);
        case 31336: { int n = 0; do { n += b7a68(c, r, m); } while (r[15] == 31336 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 31792: return b7c30(c, r, m);
        case 31804: return b7c3c(c, r, m);
        case 32980: return b80d4(c, r, m);
        case 32992: return b80e0(c, r, m);
        case 33004: return b80ec(c, r, m);
        case 33040: { int n = 0; do { n += b8110(c, r, m); } while (r[15] == 33040 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 33068: return b812c(c, r, m);
        case 33100: { int n = 0; do { n += b814c(c, r, m); } while (r[15] == 33100 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 33116: return b815c(c, r, m);
        case 33124: return b8164(c, r, m);
        case 33132: return b816c(c, r, m);
        case 33152: return b8180(c, r, m);
        case 33240: return b81d8(c, r, m);
        case 33252: return b81e4(c, r, m);
        case 33304: return b8218(c, r, m);
        case 33328: return b8230(c, r, m);
        case 33336: return b8238(c, r, m);
        case 33424: return b8290(c, r, m);
        case 33448: return b82a8(c, r, m);
        case 33460: return b82b4(c, r, m);
        case 69100: { int n = 0; do { n += b10dec(c, r, m); } while (r[15] == 69100 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 147476: return b24014(c, r, m);
        case 147508: return b24034(c, r, m);
        case 147528: return b24048(c, r, m);
        case 147544: return b24058(c, r, m);
        case 147612: return b2409c(c, r, m);
        case 147644: return b240bc(c, r, m);
        case 147716: return b24104(c, r, m);
        case 147736: return b24118(c, r, m);
        case 147748: return b24124(c, r, m);
        case 147788: return b2414c(c, r, m);
        case 147820: return b2416c(c, r, m);
        case 147828: return b24174(c, r, m);
        case 147856: return b24190(c, r, m);
        case 147860: return b24194(c, r, m);
        case 147964: return b241fc(c, r, m);
        case 148052: return b24254(c, r, m);
        case 148092: return b2427c(c, r, m);
        case 148104: return b24288(c, r, m);
        case 148132: return b242a4(c, r, m);
        case 148136: return b242a8(c, r, m);
        case 150412: return b24b8c(c, r, m);
        case 150920: return b24d88(c, r, m);
        case 150948: return b24da4(c, r, m);
        case 151132: return b24e5c(c, r, m);
        case 157992: return b26928(c, r, m);
        case 158204: return b269fc(c, r, m);
        case 164212: { int n = 0; do { n += b28174(c, r, m); } while (r[15] == 164212 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 164260: return b281a4(c, r, m);
        case 164788: return b283b4(c, r, m);
        case 164864: return b28400(c, r, m);
        case 164872: return b28408(c, r, m);
        case 179284: return b2bc54(c, r, m);
        case 179360: return b2bca0(c, r, m);
        case 179368: return b2bca8(c, r, m);
        case 179408: return b2bcd0(c, r, m);
        case 179416: return b2bcd8(c, r, m);
        case 179464: return b2bd08(c, r, m);
        case 179492: return b2bd24(c, r, m);
        case 179536: return b2bd50(c, r, m);
        case 180504: return b2c118(c, r, m);
        case 180512: return b2c120(c, r, m);
        case 180568: return b2c158(c, r, m);
        case 180604: return b2c17c(c, r, m);
        case 180612: return b2c184(c, r, m);
        case 180656: return b2c1b0(c, r, m);
        case 180744: return b2c208(c, r, m);
        case 181460: return b2c4d4(c, r, m);
        case 181496: return b2c4f8(c, r, m);
        case 181504: return b2c500(c, r, m);
        case 181520: return b2c510(c, r, m);
        case 181528: return b2c518(c, r, m);
        case 181548: return b2c52c(c, r, m);
        case 181560: return b2c538(c, r, m);
        case 181576: return b2c548(c, r, m);
        case 181588: return b2c554(c, r, m);
        case 181604: return b2c564(c, r, m);
        case 181616: return b2c570(c, r, m);
        case 181632: return b2c580(c, r, m);
        case 181644: return b2c58c(c, r, m);
        case 181656: return b2c598(c, r, m);
        case 181920: return b2c6a0(c, r, m);
        case 181956: return b2c6c4(c, r, m);
        case 182016: return b2c700(c, r, m);
        case 182044: return b2c71c(c, r, m);
        case 182204: return b2c7bc(c, r, m);
        case 182248: return b2c7e8(c, r, m);
        case 182324: return b2c834(c, r, m);
        case 182332: return b2c83c(c, r, m);
        case 182344: return b2c848(c, r, m);
        case 182360: return b2c858(c, r, m);
        case 182384: return b2c870(c, r, m);
        case 182400: return b2c880(c, r, m);
        case 182420: return b2c894(c, r, m);
        case 182440: return b2c8a8(c, r, m);
        case 182652: return b2c97c(c, r, m);
        case 182660: return b2c984(c, r, m);
        case 182796: return b2ca0c(c, r, m);
        case 182812: return b2ca1c(c, r, m);
        case 182876: return b2ca5c(c, r, m);
        case 182888: return b2ca68(c, r, m);
        case 182904: return b2ca78(c, r, m);
        case 182924: return b2ca8c(c, r, m);
        case 182940: return b2ca9c(c, r, m);
        case 182968: return b2cab8(c, r, m);
        case 182988: return b2cacc(c, r, m);
        case 183008: return b2cae0(c, r, m);
        case 183068: return b2cb1c(c, r, m);
        case 183088: return b2cb30(c, r, m);
        case 183184: return b2cb90(c, r, m);
        case 183196: return b2cb9c(c, r, m);
        case 183216: return b2cbb0(c, r, m);
        case 183312: return b2cc10(c, r, m);
        case 183320: return b2cc18(c, r, m);
        case 183332: return b2cc24(c, r, m);
        case 183392: return b2cc60(c, r, m);
        case 183424: return b2cc80(c, r, m);
        case 183428: return b2cc84(c, r, m);
        case 183876: { int n = 0; do { n += b2ce44(c, r, m); } while (r[15] == 183876 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 184212: return b2cf94(c, r, m);
        case 184220: return b2cf9c(c, r, m);
        case 184448: return b2d080(c, r, m);
        case 184616: return b2d128(c, r, m);
        case 184808: return b2d1e8(c, r, m);
        case 185220: return b2d384(c, r, m);
        case 185636: return b2d524(c, r, m);
        case 186104: return b2d6f8(c, r, m);
        case 186128: return b2d710(c, r, m);
        case 186148: return b2d724(c, r, m);
        case 186176: return b2d740(c, r, m);
        case 186196: return b2d754(c, r, m);
        case 186216: return b2d768(c, r, m);
        case 186236: return b2d77c(c, r, m);
        case 186260: return b2d794(c, r, m);
        case 186264: return b2d798(c, r, m);
        case 186268: return b2d79c(c, r, m);
        case 187016: return b2da88(c, r, m);
        case 187032: return b2da98(c, r, m);
        case 187044: return b2daa4(c, r, m);
        case 187060: return b2dab4(c, r, m);
        case 204628: return b31f54(c, r, m);
        }
        return 0;
    }
    private static int b1cdc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 48; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); m.write32(a + 16, r[4]); m.write32(a + 20, r[5]); m.write32(a + 24, r[6]); m.write32(a + 28, r[7]); m.write32(a + 32, r[8]); m.write32(a + 36, r[10]); m.write32(a + 40, r[11]); m.write32(a + 44, r[14]); r[13] = b - 48; }
        r[4] = r[0];
        r[0] = 0;
        { int a = r[13] + 12; int n = r[13] + 12; m.write32(a, r[0]); }
        r[11] = r[2];
        { int a = r[4] + 284; int n = r[4] + 284; r[2] = m.ldr(a); }
        r[5] = r[1];
        c.sub(r[2], 0);
        r[15] = 7424; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 7848; }
        return 9;
    }
    private static int b1d00(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 212; int n = r[4] + 212; r[0] = m.ldr(a); }
        r[15] = 7428; c.step(); if (c.halted || r[15] != 7432 || c.stopReason.length() != 0) return 1;
        r[15] = 7436; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 7464; }
        return 2;
    }
    private static int b1d28(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 236; int n = r[4] + 236; r[1] = m.ldr(a); }
        { int a = r[4] + 200; int n = r[4] + 200; r[3] = m.ldr(a); }
        { int a = r[1] + (r[3] << 2); int n = r[1] + (r[3] << 2); r[1] = m.ldr(a); }
        { int a = r[1] + (r[5] << 2); int n = r[1] + (r[5] << 2); r[1] = m.ldr(a); }
        c.sub(r[1], 0);
        r[15] = 7488; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 7848; }
        return 6;
    }
    private static int b1ea8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 7852; { int b = r[13]; int a = b + 0; r[0] = m.read32(a + 0); r[1] = m.read32(a + 4); r[2] = m.read32(a + 8); r[3] = m.read32(a + 12); r[4] = m.read32(a + 16); r[5] = m.read32(a + 20); r[6] = m.read32(a + 24); r[7] = m.read32(a + 28); r[8] = m.read32(a + 32); r[10] = m.read32(a + 36); r[11] = m.read32(a + 40); int t = m.read32(a + 44); r[13] = b + 48; c.state.branchExchange(t); }
        return 1;
    }
    private static int b1eac(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 16; m.write32(a + 0, r[3]); m.write32(a + 4, r[4]); m.write32(a + 8, r[5]); m.write32(a + 12, r[14]); r[13] = b - 16; }
        { int a = 7864 + 2768; int n = 7864 + 2768; r[5] = m.ldr(a); }
        r[15] = 7860; c.step(); if (c.halted || r[15] != 7864 || c.stopReason.length() != 0) return 2;
        r[5] = r[5] + r[9];
        { int a = r[5] + 8; int n = r[5] + 8; r[1] = m.ldr(a); }
        { int a = 7880 + 2756; int n = 7880 + 2756; r[0] = m.ldr(a); }
        r[4] = 0;
        r[15] = 7884; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 7892; }
        return 7;
    }
    private static int b1ed4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[1], 0);
        r[15] = 7900; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 7936; }
        return 2;
    }
    private static int b1f00(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[5] + 8; int n = r[5] + 8; r[0] = m.ldr(a); }
        r[15] = 7944; { int b = r[13]; int a = b + 0; r[3] = m.read32(a + 0); r[4] = m.read32(a + 4); r[5] = m.read32(a + 8); int t = m.read32(a + 12); r[13] = b + 16; c.state.branchExchange(t); }
        return 2;
    }
    private static int b1f78(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 200; int n = r[0] + 200; r[0] = m.ldr(a); }
        r[15] = 8064; c.state.branchExchange(r[14]);
        return 2;
    }
    private static int b1f80(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[2], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[0] + 176; int n = r[0] + 176; r[3] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[3], r[2]);
        r[15] = 8080; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 8104; }
        return 4;
    }
    private static int b1f90(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 164; int n = r[0] + 164; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[2], 160);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[0] + (r[1] << 2); int n = r[0] + (r[1] << 2); r[0] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[0] + (r[2] << 2); int n = r[0] + (r[2] << 2); r[0] = m.ldr(a); }
        r[15] = 8104; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) c.state.branchExchange(r[14]);
        return 6;
    }
    private static int b2054(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[4];
        { int a = r[8] + 220; int n = r[8] + 220; r[2] = m.ldr(a); }
        { int a = r[6] + (r[1] << 0); int n = r[6] + (r[1] << 0); r[1] = m.read8(a); }
        { int a = r[2] + (r[10] << 2); int n = r[2] + (r[10] << 2); r[2] = m.ldr(a); }
        r[4] = r[4] + 1;
        r[2] = r[2] & r[1];
        r[2] = r[0] + (r[2] << 1);
        { int a = r[2] + 0; int n = r[2] + 0; r[3] = (short) m.read16(a); }
        { int a = r[8] + 224; int n = r[8] + 224; r[2] = m.ldr(a); }
        { int a = r[2] + (r[10] << 2); int n = r[2] + (r[10] << 2); r[2] = m.ldr(a); }
        r[15] = 8316; c.step(); if (c.halted || r[15] != 8320 || c.stopReason.length() != 0) return 10;
        r[1] = r[2];
        c.sub(r[1], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[5];
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[12] + (r[1] << 1);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[1] + 0; int n = r[1] + 0; m.write16(a, r[3]); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[5] = r[5] + 1;
        r[2] = r[2] - 1;
        r[15] = 8352; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 8320; }
        return 18;
    }
    private static int b2080(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[2];
        c.sub(r[1], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[5];
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[12] + (r[1] << 1);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[1] + 0; int n = r[1] + 0; m.write16(a, r[3]); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[5] = r[5] + 1;
        r[2] = r[2] - 1;
        r[15] = 8352; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 8320; }
        return 8;
    }
    private static int b20a0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[5], r[7]);
        r[15] = 8360; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 8276; }
        return 2;
    }
    private static int b20c0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[4];
        { int a = r[6] + (r[1] << 0); int n = r[6] + (r[1] << 0); r[1] = m.read8(a); }
        r[4] = r[4] + 1;
        c.sub(r[1], 127);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[1] = r[0] + (r[1] << 1);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[1] + 0; int n = r[1] + 0; r[2] = m.read16(a); }
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[1] = r[5];
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[1] = r[12] + (r[1] << 1);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[1] + 0; int n = r[1] + 0; m.write16(a, r[2]); }
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[5] = r[5] + 1;
        r[15] = 8428; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 8484; }
        return 11;
    }
    private static int b20ec(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = r[4];
        { int a = r[6] + (r[2] << 0); int n = r[6] + (r[2] << 0); r[2] = m.read8(a); }
        r[4] = r[4] + 1;
        r[2] = r[0] + (r[2] << 1);
        { int a = r[2] + 0; int n = r[2] + 0; r[3] = (short) m.read16(a); }
        r[2] = r[1] - 128;
        r[1] = r[2];
        c.sub(r[1], 0);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[5];
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[12] + (r[1] << 1);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[1] + 0; int n = r[1] + 0; m.write16(a, r[3]); }
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[5] = r[5] + 1;
        r[2] = r[2] - 1;
        r[15] = 8484; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 8452; }
        return 14;
    }
    private static int b2104(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[2];
        c.sub(r[1], 0);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[5];
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[12] + (r[1] << 1);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[1] + 0; int n = r[1] + 0; m.write16(a, r[3]); }
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[5] = r[5] + 1;
        r[2] = r[2] - 1;
        r[15] = 8484; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 8452; }
        return 8;
    }
    private static int b2124(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[5], r[7]);
        r[15] = 8492; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 8384; }
        return 2;
    }
    private static int b2150(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = r[2] + 1;
        { int a = r[6] + r[2]; int n = r[6] + r[2]; r[12] = (byte) m.read8(a); }
        c.sub(r[12], 0);
        r[15] = 8544; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 8592; }
        return 4;
    }
    private static int b2160(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[12] = r[12] + 128;
        r[2] = r[2] + 1;
        { int a = r[6] + (r[2] << 0); int n = r[6] + (r[2] << 0); r[4] = m.read8(a); }
        r[1] = r[1] + 1;
        r[5] = r[14] + (r[1] << 1);
        r[4] = r[0] + (r[4] << 1);
        { int a = r[4] + 0; int n = r[4] + 0; r[4] = m.read16(a); }
        r[12] = r[12] - 1;
        c.sub(r[12], 0);
        { int a = r[5] + 0; int n = r[5] + 0; m.write16(a, r[4]); }
        r[15] = 8588; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 8548; }
        return 11;
    }
    private static int b2164(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = r[2] + 1;
        { int a = r[6] + (r[2] << 0); int n = r[6] + (r[2] << 0); r[4] = m.read8(a); }
        r[1] = r[1] + 1;
        r[5] = r[14] + (r[1] << 1);
        r[4] = r[0] + (r[4] << 1);
        { int a = r[4] + 0; int n = r[4] + 0; r[4] = m.read16(a); }
        r[12] = r[12] - 1;
        c.sub(r[12], 0);
        { int a = r[5] + 0; int n = r[5] + 0; m.write16(a, r[4]); }
        r[15] = 8588; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 8548; }
        return 10;
    }
    private static int b218c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 8632; }
        return 1;
    }
    private static int b2190(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = r[2] + 1;
        { int a = r[6] + (r[2] << 0); int n = r[6] + (r[2] << 0); r[4] = m.read8(a); }
        r[4] = r[0] + (r[4] << 1);
        { int a = r[4] + 0; int n = r[4] + 0; r[4] = (short) m.read16(a); }
        r[1] = r[1] + 1;
        r[5] = r[14] + (r[1] << 1);
        r[12] = r[12] - 1;
        c.sub(r[12], 0);
        { int a = r[5] + 0; int n = r[5] + 0; m.write16(a, r[4]); }
        r[15] = 8632; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 8608; }
        return 10;
    }
    private static int b21a0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[1] + 1;
        r[5] = r[14] + (r[1] << 1);
        r[12] = r[12] - 1;
        c.sub(r[12], 0);
        { int a = r[5] + 0; int n = r[5] + 0; m.write16(a, r[4]); }
        r[15] = 8632; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 8608; }
        return 6;
    }
    private static int b21b8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[1], r[3]);
        r[15] = 8640; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 8528; }
        return 2;
    }
    private static int b22d4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[7] = c.sub(r[7], 1);
        r[15] = 8924; if ((c.state.cpsr < 0)) { r[15] = 10624; }
        return 2;
    }
    private static int b22dc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[4];
        { int a = r[6] + (r[1] << 0); int n = r[6] + (r[1] << 0); r[1] = m.read8(a); }
        r[4] = r[4] + 1;
        r[1] = r[0] + (r[1] << 1);
        { int a = r[1] + 0; int n = r[1] + 0; r[2] = m.read16(a); }
        r[1] = r[5];
        r[1] = r[3] + (r[1] << 1);
        { int a = r[1] + 0; int n = r[1] + 0; m.write16(a, r[2]); }
        r[5] = r[5] + 1;
        { r[15] = 8916; }
        return 10;
    }
    private static int b2a50(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 48; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); m.write32(a + 16, r[4]); m.write32(a + 20, r[5]); m.write32(a + 24, r[6]); m.write32(a + 28, r[7]); m.write32(a + 32, r[8]); m.write32(a + 36, r[10]); m.write32(a + 40, r[11]); m.write32(a + 44, r[14]); r[13] = b - 48; }
        { int a = r[13] + 48; int n = r[13] + 48; r[11] = m.ldr(a); }
        r[8] = r[2];
        r[7] = r[1];
        r[4] = r[0];
        { r[14] = 10856; r[15] = 232784; }
        return 6;
    }
    private static int b2a68(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[5] = r[0];
        r[0] = r[4];
        { r[14] = 10868; r[15] = 232856; }
        return 3;
    }
    private static int b2a74(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[6] = r[0];
        r[0] = r[4];
        { r[14] = 10880; r[15] = 232928; }
        return 3;
    }
    private static int b2a80(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[10] = r[0];
        r[0] = r[4];
        { r[14] = 10892; r[15] = 232988; }
        return 3;
    }
    private static int b2a8c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 12; int n = r[13] + 12; r[1] = m.ldr(a); }
        r[13] = r[13] + 16;
        r[1] = r[7] + r[1];
        c.sub(r[1], r[5]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[8] + r[11];
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[1], r[6]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[5] + r[10];
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[1], r[7]);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[0] = r[6] + r[0];
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[0], r[8]);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = 0;
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[0] = 1;
        r[15] = 10944; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); r[11] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 13;
    }
    private static int b2ac0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 264; int n = r[0] + 264; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + r[1]; int n = r[0] + r[1]; r[0] = (byte) m.read8(a); }
        r[15] = 10960; c.state.branchExchange(r[14]);
        return 4;
    }
    private static int b2f0c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 32; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[7]); m.write32(a + 16, r[8]); m.write32(a + 20, r[10]); m.write32(a + 24, r[11]); m.write32(a + 28, r[14]); r[13] = b - 32; }
        r[13] = r[13] - 72;
        r[4] = r[0];
        { int a = r[13] + 112; int n = r[13] + 112; r[0] = m.ldr(a); }
        r[6] = r[3];
        { int a = r[13] + 108; int n = r[13] + 108; r[3] = m.ldr(a); }
        { int a = r[13] + 104; int n = r[13] + 104; r[5] = m.ldr(a); }
        { int a = r[0] + 0; int n = r[0] + 0; r[7] = m.ldr(a); }
        r[15] = 12076; c.step(); if (c.halted || r[15] != 12080 || c.stopReason.length() != 0) return 8;
        { int a = r[13] + 64; int n = r[13] + 64; m.write32(a, r[7]); }
        { int a = r[0] + 4; int n = r[0] + 4; r[8] = m.ldr(a); }
        r[0] = 0;
        { int a = r[13] + 48; int n = r[13] + 48; m.write32(a, r[0]); }
        { int a = r[13] + 44; int n = r[13] + 44; m.write32(a, r[0]); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[0] = r[7];
        { int a = r[13] + 56; int n = r[13] + 56; m.write32(a, r[7]); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[7] = r[8];
        r[11] = r[2];
        { int a = r[13] + 60; int n = r[13] + 60; m.write32(a, r[8]); }
        { int a = r[13] + 52; int n = r[13] + 52; m.write32(a, r[8]); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[8] = r[0];
        r[10] = r[1];
        r[1] = r[11];
        r[0] = r[4];
        r[2] = r[5];
        { r[14] = 12148; r[15] = 10944; }
        return 25;
    }
    private static int b2f74(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[10], 0);
        r[15] = 12160; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 12204; }
        return 3;
    }
    private static int b2fa4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 72;
        r[15] = 12204; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); r[11] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 2;
    }
    private static int b2fac(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 12212 + 1024; int n = 12212 + 1024; r[0] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 4; int n = r[0] + 4; r[0] = m.ldr(a); }
        c.sub(r[0], 1);
        r[15] = 12224; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 12316; }
        return 5;
    }
    private static int b301c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[11];
        r[0] = r[4];
        { r[14] = 12328; r[15] = 10944; }
        return 3;
    }
    private static int b3028(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        r[15] = 12336; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 12196; }
        return 2;
    }
    private static int b3030(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[7], 0);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[8], 0);
        r[15] = 12348; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 12196; }
        return 3;
    }
    private static int b303c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[10];
        { r[14] = 12356; r[15] = 228744; }
        return 2;
    }
    private static int b3044(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        r[15] = 12364; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 12396; }
        return 2;
    }
    private static int b304c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[7];
        r[2] = r[5];
        r[1] = r[6];
        r[0] = r[10];
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[8]); }
        { r[14] = 12388; r[15] = 10832; }
        return 6;
    }
    private static int b3064(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        r[15] = 12396; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 12196; }
        return 2;
    }
    private static int b306c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 156; int n = r[4] + 156; r[0] = m.ldr(a); }
        { int a = 12408 + 832; int n = 12408 + 832; r[1] = m.ldr(a); }
        r[15] = 12404; c.step(); if (c.halted || r[15] != 12408 || c.stopReason.length() != 0) return 2;
        r[15] = 12412; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 12196; }
        return 3;
    }
    private static int b307c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 204; int n = r[4] + 204; r[0] = m.ldr(a); }
        { int a = r[13] + 40; int n = r[13] + 40; m.write32(a, r[0]); }
        { int a = r[4] + 236; int n = r[4] + 236; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[4] + 200; int n = r[4] + 200; r[1] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + (r[1] << 2); int n = r[0] + (r[1] << 2); r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + (r[11] << 2); int n = r[0] + (r[11] << 2); r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 48; int n = r[13] + 48; m.write32(a, r[0]); }
        { int a = r[4] + 228; int n = r[4] + 228; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[4] + 200; int n = r[4] + 200; r[1] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + (r[1] << 2); int n = r[0] + (r[1] << 2); r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + (r[11] << 2); int n = r[0] + (r[11] << 2); r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 44; int n = r[13] + 44; m.write32(a, r[0]); }
        { int a = r[4] + 212; int n = r[4] + 212; r[0] = m.ldr(a); }
        r[15] = 12480; c.step(); if (c.halted || r[15] != 12484 || c.stopReason.length() != 0) return 17;
        r[15] = 12488; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 12592; }
        return 18;
    }
    private static int b3130(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 108; int n = r[13] + 108; r[3] = m.ldr(a); }
        { int a = r[13] + 48; int n = r[13] + 48; r[0] = m.ldr(a); }
        r[1] = r[3] & 7;
        { int a = r[13] + 68; int n = r[13] + 68; m.write32(a, r[1]); }
        c.sub(r[0], 0);
        r[15] = 12616; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 12980; }
        return 6;
    }
    private static int b32b4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 12988 + 248; int n = 12988 + 248; r[0] = m.ldr(a); }
        { int a = r[13] + 64; int n = r[13] + 64; r[7] = m.ldr(a); }
        { int a = r[13] + 60; int n = r[13] + 60; r[8] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 84; int n = r[0] + 84; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 13008; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 13108; }
        return 7;
    }
    private static int b3334(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[11];
        r[0] = r[4];
        { int a = r[13] + 48; int n = r[13] + 48; r[2] = m.ldr(a); }
        { r[14] = 13124; r[15] = 7388; }
        return 4;
    }
    private static int b3344(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 13132 + 112; int n = 13132 + 112; r[0] = m.ldr(a); }
        { int a = r[13] + 68; int n = r[13] + 68; r[1] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + (r[1] << 2); int n = r[0] + (r[1] << 2); r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 13148; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 13180; }
        return 6;
    }
    private static int b335c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = 20;
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[3]); }
        r[3] = r[5];
        r[2] = r[6];
        r[0] = r[10];
        { int a = r[13] + 48; int n = r[13] + 48; r[1] = m.ldr(a); }
        { r[14] = 13176; r[15] = 233300; }
        return 7;
    }
    private static int b3378(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 12196; }
        return 1;
    }
    private static int b33c0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 32; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); m.write32(a + 16, r[4]); m.write32(a + 20, r[5]); m.write32(a + 24, r[6]); m.write32(a + 28, r[14]); r[13] = b - 32; }
        r[6] = r[13] + 32;
        r[14] = r[2];
        r[12] = r[1];
        r[4] = r[3];
        { int a = 13276 + 2372; int n = 13276 + 2372; r[3] = m.ldr(a); }
        { int b = r[6]; int a = b + 0; r[1] = m.read32(a + 0); r[2] = m.read32(a + 4); r[6] = m.read32(a + 8); }
        { int a = r[13] + 44; int n = r[13] + 44; r[5] = m.ldr(a); }
        r[3] = r[3] + r[9];
        { int a = r[3] + 4; int n = r[3] + 4; m.write32(a, r[5]); }
        { int a = r[3] + 0; int n = r[3] + 0; m.write32(a, r[6]); }
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[1]); m.write32(a + 4, r[2]); m.write32(a + 8, r[3]); }
        r[3] = r[4];
        r[2] = r[14];
        r[1] = r[12];
        { r[14] = 13312; r[15] = 12044; }
        return 16;
    }
    private static int b3400(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 13316; { int b = r[13]; int a = b + 0; r[0] = m.read32(a + 0); r[1] = m.read32(a + 4); r[2] = m.read32(a + 8); r[3] = m.read32(a + 12); r[4] = m.read32(a + 16); r[5] = m.read32(a + 20); r[6] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 1;
    }
    private static int b3430(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 80; int n = r[0] + 80; r[2] = m.ldr(a); }
        { int a = r[2] + (r[1] << 0); int n = r[2] + (r[1] << 0); r[2] = m.read8(a); }
        { int a = r[0] + 156; int n = r[0] + 156; r[3] = m.ldr(a); }
        r[3] = r[3] & 1048576;
        c.sub(r[3], 0);
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[0] + 72; int n = r[0] + 72; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[0] + (r[1] << 0); int n = r[0] + (r[1] << 0); r[0] = m.read8(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + 76; int n = r[0] + 76; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[0] = r[0] + (r[1] << 1);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + 0; int n = r[0] + 0; r[0] = (short) m.read16(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[1] = r[2] & 192;
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = r[0] | (r[1] << 2);
        r[15] = 13412; c.state.branchExchange(r[14]);
        return 13;
    }
    private static int b3478(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 32; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[7]); m.write32(a + 16, r[8]); m.write32(a + 20, r[10]); m.write32(a + 24, r[11]); m.write32(a + 28, r[14]); r[13] = b - 32; }
        r[13] = r[13] - 24;
        { int a = r[13] + 64; int n = r[13] + 64; r[10] = m.ldr(a); }
        r[5] = r[0];
        { int a = r[0] + 40; int n = r[0] + 40; r[0] = m.ldr(a); }
        r[11] = r[1];
        r[0] = r[0] + (r[2] << 1);
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = (short) m.read16(a); }
        r[7] = 0;
        r[6] = 0;
        r[8] = r[0] + r[3];
        { int a = r[5] + 80; int n = r[5] + 80; r[0] = m.ldr(a); }
        r[1] = r[8];
        { int a = r[0] + (r[8] << 0); int n = r[0] + (r[8] << 0); r[0] = m.read8(a); }
        r[4] = r[0] & 255;
        r[0] = r[5];
        { r[14] = 13500; r[15] = 13360; }
        return 17;
    }
    private static int b34bc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[5] + 156; int n = r[5] + 156; r[1] = m.ldr(a); }
        r[15] = 13504; c.step(); if (c.halted || r[15] != 13508 || c.stopReason.length() != 0) return 1;
        r[15] = 13512; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 13532; }
        return 2;
    }
    private static int b34dc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 13532; c.step(); if (c.halted || r[15] != 13536 || c.stopReason.length() != 0) return 0;
        { int a = r[13] + 20; int n = r[13] + 20; m.write32(a, r[0]); }
        r[15] = 13544; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 13576; }
        return 2;
    }
    private static int b34e8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[5] + 12; int n = r[5] + 12; r[1] = m.ldr(a); }
        r[1] = r[1] + (r[0] << 1);
        { int a = r[1] + 0; int n = r[1] + 0; r[1] = m.read16(a); }
        r[7] = r[1] & 255;
        { int a = r[5] + 16; int n = r[5] + 16; r[1] = m.ldr(a); }
        r[1] = r[1] + (r[0] << 1);
        { int a = r[1] + 0; int n = r[1] + 0; r[1] = m.read16(a); }
        r[6] = r[1] & 255;
        { int a = r[5] + 84; int n = r[5] + 84; r[1] = m.ldr(a); }
        r[15] = 13580; c.step(); if (c.halted || r[15] != 13584 || c.stopReason.length() != 0) return 9;
        if (((c.state.cpsr & 0x40000000) == 0)) r[14] = r[7];
        r[2] = r[7];
        { int a = r[5] + 88; int n = r[5] + 88; r[12] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[7] = r[6];
        r[3] = r[6];
        r[1] = r[1] + (r[8] << 1);
        { int a = r[1] + 0; int n = r[1] + 0; r[1] = (short) m.read16(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[6] = r[14];
        r[12] = r[12] + (r[8] << 1);
        { int a = r[12] + 0; int n = r[12] + 0; r[12] = (short) m.read16(a); }
        r[15] = 13624; c.step(); if (c.halted || r[15] != 13628 || c.stopReason.length() != 0) return 19;
        r[15] = 13632; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 13664; }
        return 20;
    }
    private static int b3508(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[5] + 84; int n = r[5] + 84; r[1] = m.ldr(a); }
        r[15] = 13580; c.step(); if (c.halted || r[15] != 13584 || c.stopReason.length() != 0) return 1;
        if (((c.state.cpsr & 0x40000000) == 0)) r[14] = r[7];
        r[2] = r[7];
        { int a = r[5] + 88; int n = r[5] + 88; r[12] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[7] = r[6];
        r[3] = r[6];
        r[1] = r[1] + (r[8] << 1);
        { int a = r[1] + 0; int n = r[1] + 0; r[1] = (short) m.read16(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[6] = r[14];
        r[12] = r[12] + (r[8] << 1);
        { int a = r[12] + 0; int n = r[12] + 0; r[12] = (short) m.read16(a); }
        r[15] = 13624; c.step(); if (c.halted || r[15] != 13628 || c.stopReason.length() != 0) return 11;
        r[15] = 13632; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 13664; }
        return 12;
    }
    private static int b3560(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 13664; c.step(); if (c.halted || r[15] != 13668 || c.stopReason.length() != 0) return 0;
        r[15] = 13672; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 13704; }
        return 1;
    }
    private static int b3588(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 13704; c.step(); if (c.halted || r[15] != 13708 || c.stopReason.length() != 0) return 0;
        r[15] = 13712; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 13752; }
        return 1;
    }
    private static int b35b8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 56; int n = r[13] + 56; r[14] = m.ldr(a); }
        r[15] = 13756; c.step(); if (c.halted || r[15] != 13760 || c.stopReason.length() != 0) return 1;
        r[14] = r[14] + r[1];
        { int a = r[13] + 60; int n = r[13] + 60; r[1] = m.ldr(a); }
        r[12] = r[1] + r[12];
        r[15] = 13776; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 13816; }
        return 5;
    }
    private static int b35f0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 24;
        r[15] = 13816; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); r[11] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 2;
    }
    private static int b35f8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[4] & 15;
        { int b = r[13]; int a = b + 4; m.write32(a + 0, r[1]); m.write32(a + 4, r[2]); m.write32(a + 8, r[3]); }
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[12]); }
        { int a = r[13] + 20; int n = r[13] + 20; r[2] = m.ldr(a); }
        r[3] = r[14];
        r[1] = r[11];
        r[0] = r[5];
        { r[14] = 13848; r[15] = 13248; }
        return 8;
    }
    private static int b3618(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 13808; }
        return 1;
    }
    private static int b37e0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 156; int n = r[0] + 156; r[2] = m.ldr(a); }
        r[15] = 14308; c.step(); if (c.halted || r[15] != 14312 || c.stopReason.length() != 0) return 1;
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[0] + 212; int n = r[0] + 212; r[2] = m.ldr(a); }
        r[15] = 14316; c.step(); if (c.halted || r[15] != 14320 || c.stopReason.length() != 0) return 2;
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[0] + 44; int n = r[0] + 44; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = r[0] + (r[1] << 2);
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[0] + 3; int n = r[0] + 3; r[0] = m.read8(a); }
        r[15] = 14336; if (((c.state.cpsr & 0x40000000) != 0)) c.state.branchExchange(r[14]);
        return 6;
    }
    private static int b3800(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 48; int n = r[0] + 48; r[0] = m.ldr(a); }
        r[0] = r[0] + (r[1] << 3);
        { int a = r[0] + 6; int n = r[0] + 6; r[0] = m.read16(a); }
        r[0] = (r[0] << 16);
        r[0] = (r[0] >>> 16);
        r[15] = 14360; c.state.branchExchange(r[14]);
        return 6;
    }
    private static int b3818(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 156; int n = r[0] + 156; r[2] = m.ldr(a); }
        r[15] = 14364; c.step(); if (c.halted || r[15] != 14368 || c.stopReason.length() != 0) return 1;
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[0] + 212; int n = r[0] + 212; r[2] = m.ldr(a); }
        r[15] = 14372; c.step(); if (c.halted || r[15] != 14376 || c.stopReason.length() != 0) return 2;
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[0] + 44; int n = r[0] + 44; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = r[0] + (r[1] << 2);
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[0] + 2; int n = r[0] + 2; r[0] = m.read8(a); }
        r[15] = 14392; if (((c.state.cpsr & 0x40000000) != 0)) c.state.branchExchange(r[14]);
        return 6;
    }
    private static int b3838(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 48; int n = r[0] + 48; r[0] = m.ldr(a); }
        r[0] = r[0] + (r[1] << 3);
        { int a = r[0] + 4; int n = r[0] + 4; r[0] = m.read16(a); }
        r[0] = (r[0] << 16);
        r[0] = (r[0] >>> 16);
        r[15] = 14416; c.state.branchExchange(r[14]);
        return 6;
    }
    private static int b3950(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], r[7]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[2] = r[5] + (r[0] << 1);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[4] + 280; int n = r[4] + 280; r[1] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = r[0] + 1;
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[2] + 0; int n = r[2] + 0; m.write16(a, r[1]); }
        r[15] = 14696; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 14672; }
        return 6;
    }
    private static int b3d4c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 256; int n = r[0] + 256; r[3] = m.ldr(a); }
        c.sub(r[3], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[3] + (r[2] << 2); int n = r[3] + (r[2] << 2); r[3] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[3], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[3] + 0; int n = r[3] + 0; r[3] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[3] + (r[1] << 2); int n = r[3] + (r[1] << 2); r[3] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[3], 0);
        r[15] = 15724; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 15784; }
        return 8;
    }
    private static int b3d6c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 244; int n = r[0] + 244; r[3] = m.ldr(a); }
        c.sub(r[3], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[3] + (r[2] << 2); int n = r[3] + (r[2] << 2); r[3] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[3], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[3] + (r[1] << 2); int n = r[3] + (r[1] << 2); r[3] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[3], 0);
        r[15] = 15752; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 15784; }
        return 7;
    }
    private static int b3d88(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 260; int n = r[0] + 260; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + (r[2] << 2); int n = r[0] + (r[2] << 2); r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + (r[1] << 2); int n = r[0] + (r[1] << 2); r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = 0;
        r[15] = 15784; if (((c.state.cpsr & 0x40000000) != 0)) c.state.branchExchange(r[14]);
        return 8;
    }
    private static int b3db0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 48; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); m.write32(a + 16, r[4]); m.write32(a + 20, r[5]); m.write32(a + 24, r[6]); m.write32(a + 28, r[7]); m.write32(a + 32, r[8]); m.write32(a + 36, r[10]); m.write32(a + 40, r[11]); m.write32(a + 44, r[14]); r[13] = b - 48; }
        r[5] = r[0];
        { int a = 15808 + 2260; int n = 15808 + 2260; r[0] = m.ldr(a); }
        r[13] = r[13] - 16;
        { int a = r[13] + 64; int n = r[13] + 64; r[8] = m.ldr(a); }
        { int a = r[13] + 68; int n = r[13] + 68; r[10] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 4; int n = r[0] + 4; r[0] = m.ldr(a); }
        r[11] = r[3];
        r[6] = r[2];
        c.sub(r[0], 0);
        r[15] = 15840; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 15896; }
        return 12;
    }
    private static int b3de0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[6];
        { int a = r[5] + 200; int n = r[5] + 200; r[2] = m.ldr(a); }
        r[0] = r[5];
        { r[14] = 15856; r[15] = 15692; }
        return 4;
    }
    private static int b3df0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        r[15] = 15864; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 15896; }
        return 2;
    }
    private static int b3e18(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[5] + 32; int n = r[5] + 32; r[0] = m.ldr(a); }
        { int a = r[0] + (r[6] << 0); int n = r[0] + (r[6] << 0); r[0] = m.read8(a); }
        r[7] = r[0] & 255;
        c.sub(r[7], 0);
        r[15] = 15916; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 15964; }
        return 5;
    }
    private static int b3e2c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[4] = 0;
        { r[15] = 15956; }
        return 2;
    }
    private static int b3e34(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b + 4; m.write32(a + 0, r[8]); m.write32(a + 4, r[10]); }
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[11]); }
        { int a = r[13] + 20; int n = r[13] + 20; r[1] = m.ldr(a); }
        r[3] = r[4];
        r[2] = r[6];
        r[0] = r[5];
        { r[14] = 15952; r[15] = 13432; }
        return 7;
    }
    private static int b3e50(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[4] = r[4] + 1;
        c.sub(r[4], r[7]);
        r[15] = 15964; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 15924; }
        return 3;
    }
    private static int b3e54(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[4], r[7]);
        r[15] = 15964; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 15924; }
        return 2;
    }
    private static int b3e5c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 32;
        r[15] = 15972; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); r[11] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 2;
    }
    private static int b4b98(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 40; int n = r[0] + 40; r[3] = m.ldr(a); }
        { int a = r[0] + 84; int n = r[0] + 84; r[0] = m.ldr(a); }
        r[1] = r[3] + (r[1] << 1);
        { int a = r[1] + 0; int n = r[1] + 0; r[1] = (short) m.read16(a); }
        r[1] = r[1] + r[2];
        r[0] = r[0] + (r[1] << 1);
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = (short) m.read16(a); }
        r[15] = 19384; c.state.branchExchange(r[14]);
        return 8;
    }
    private static int b55c4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 104; int n = r[13] + 104; r[0] = m.ldr(a); }
        r[5] = r[5] + 1;
        r[0] = r[0] + (r[5] << 1);
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = (short) m.read16(a); }
        { int a = r[13] + 124; int n = r[13] + 124; r[2] = m.ldr(a); }
        r[4] = r[4] + r[7];
        c.sub(r[0], r[2]);
        if (((c.state.cpsr & 0x40000000) == 0)) r[2] = r[10] + (r[4] << 1);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[2] + 0; int n = r[2] + 0; m.write16(a, r[0]); }
        r[1] = c.sub(r[1], 1);
        r[15] = 22000; if ((c.state.cpsr >= 0)) { r[15] = 21956; }
        return 11;
    }
    private static int b55e8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = c.sub(r[1], 1);
        r[15] = 22000; if ((c.state.cpsr >= 0)) { r[15] = 21956; }
        return 2;
    }
    private static int b624c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 16; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[14]); r[13] = b - 16; }
        { int a = r[0] + 324; int n = r[0] + 324; r[6] = m.ldr(a); }
        r[5] = r[0];
        r[15] = 25176; c.step(); if (c.halted || r[15] != 25180 || c.stopReason.length() != 0) return 3;
        r[4] = r[1];
        r[15] = 25188; if (((c.state.cpsr & 0x40000000) != 0)) { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); int t = m.read32(a + 12); r[13] = b + 16; c.state.branchExchange(t); }
        return 5;
    }
    private static int b6264(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[4];
        { int a = r[5] + 320; int n = r[5] + 320; r[0] = m.ldr(a); }
        { r[14] = 25200; r[15] = 297144; }
        return 3;
    }
    private static int b6270(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[6] + (r[1] << 2); int n = r[6] + (r[1] << 2); r[2] = m.ldr(a); }
        { int a = r[2] + 0; int n = r[2] + 0; r[0] = m.ldr(a); }
        c.sub(r[0], r[4]);
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[2] + 4; int n = r[2] + 4; r[0] = m.ldr(a); }
        r[15] = 25220; if (((c.state.cpsr & 0x40000000) != 0)) { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); int t = m.read32(a + 12); r[13] = b + 16; c.state.branchExchange(t); }
        return 5;
    }
    private static int b65bc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 8; m.write32(a + 0, r[4]); m.write32(a + 4, r[14]); r[13] = b - 8; }
        r[4] = r[1];
        c.sub(r[0], 0);
        r[15] = 26060; if (((c.state.cpsr & 0x40000000) != 0)) { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); int t = m.read32(a + 4); r[13] = b + 8; c.state.branchExchange(t); }
        return 4;
    }
    private static int b65cc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[14] = 26064; r[15] = 264464; }
        return 1;
    }
    private static int b65d0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 0; int n = r[4] + 0; r[1] = m.ldr(a); }
        { int a = r[0] + (r[1] << 0); int n = r[0] + (r[1] << 0); r[2] = m.read8(a); }
        r[3] = r[2] - 192;
        c.sub(r[3], 32);
        if (((c.state.cpsr & 0x20000000) == 0)) r[2] = (r[2] << 27);
        if (((c.state.cpsr & 0x20000000) == 0)) r[2] = (r[2] >>> 21);
        r[15] = 26092; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 26172; }
        return 7;
    }
    private static int b65ec(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[2] - 224;
        c.sub(r[3], 16);
        if (((c.state.cpsr & 0x20000000) == 0)) r[2] = (r[2] << 28);
        if (((c.state.cpsr & 0x20000000) == 0)) r[2] = (r[2] >>> 16);
        r[15] = 26112; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 26152; }
        return 5;
    }
    private static int b6600(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[2], 240);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = r[2];
        r[15] = 26124; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); int t = m.read32(a + 4); r[13] = b + 8; c.state.branchExchange(t); }
        return 3;
    }
    private static int b6bf8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 184; int n = r[0] + 184; r[3] = m.ldr(a); }
        { int a = r[3] + (r[1] << 2); int n = r[3] + (r[1] << 2); r[1] = m.ldr(a); }
        c.sub(r[1], r[2]);
        r[15] = 27656; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) c.state.branchExchange(r[14]);
        return 4;
    }
    private static int b6c08(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[2], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[0] + 200; int n = r[0] + 200; m.write32(a, r[2]); }
        r[15] = 27668; c.state.branchExchange(r[14]);
        return 3;
    }
    private static int b6c14(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 20; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[7]); m.write32(a + 16, r[14]); r[13] = b - 20; }
        { int a = r[0] + 180; int n = r[0] + 180; r[6] = m.ldr(a); }
        r[7] = r[1];
        r[5] = r[0];
        r[4] = 0;
        { r[15] = 27712; }
        return 6;
    }
    private static int b6c2c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = r[7];
        r[1] = r[4];
        r[0] = r[5];
        { r[14] = 27708; r[15] = 27640; }
        return 4;
    }
    private static int b6c3c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[4] = r[4] + 1;
        c.sub(r[4], r[6]);
        r[15] = 27720; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 27692; }
        return 3;
    }
    private static int b6c40(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[4], r[6]);
        r[15] = 27720; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 27692; }
        return 2;
    }
    private static int b6c48(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 27724; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); int t = m.read32(a + 16); r[13] = b + 20; c.state.branchExchange(t); }
        return 1;
    }
    private static int b6c4c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 27732 + 1744; int n = 27732 + 1744; r[3] = m.ldr(a); }
        r[3] = r[3] + r[9];
        { int a = r[3] + 16; int n = r[3] + 16; r[3] = m.ldr(a); }
        c.sub(r[3], 0);
        if (((c.state.cpsr & 0x40000000) != 0)) r[1] = r[2];
        r[15] = 27748; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 26044; }
        return 6;
    }
    private static int b7060(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 28776 + 700; int n = 28776 + 700; r[8] = m.ldr(a); }
        r[2] = r[13] + 16;
        r[8] = r[8] + r[9];
        { int a = r[8] + 20; int n = r[8] + 20; r[1] = m.ldr(a); }
        r[0] = r[6];
        { r[14] = 28792; r[15] = 27724; }
        return 6;
    }
    private static int b7078(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 92);
        r[15] = 28800; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 28896; }
        return 2;
    }
    private static int b70e0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 28904 + 576; int n = 28904 + 576; r[1] = m.ldr(a); }
        r[1] = r[1] + r[9];
        { int a = r[1] + 0; int n = r[1] + 0; r[1] = m.read8(a); }
        c.sub(r[0], r[1]);
        r[15] = 28916; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 29436; }
        return 5;
    }
    private static int b70f4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 32);
        r[15] = 28924; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 28964; }
        return 2;
    }
    private static int b72f8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[5] = r[0] + r[5];
        { int a = r[13] + 16; int n = r[13] + 16; r[0] = m.ldr(a); }
        r[0] = r[0] + 1;
        { int a = r[13] + 16; int n = r[13] + 16; m.write32(a, r[0]); }
        { int a = r[13] + 16; int n = r[13] + 16; r[0] = m.ldr(a); }
        { int a = r[13] + 8; int n = r[13] + 8; r[1] = m.ldr(a); }
        c.sub(r[0], r[1]);
        r[15] = 29464; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 28768; }
        return 8;
    }
    private static int b72fc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 16; int n = r[13] + 16; r[0] = m.ldr(a); }
        r[0] = r[0] + 1;
        { int a = r[13] + 16; int n = r[13] + 16; m.write32(a, r[0]); }
        { int a = r[13] + 16; int n = r[13] + 16; r[0] = m.ldr(a); }
        { int a = r[13] + 8; int n = r[13] + 8; r[1] = m.ldr(a); }
        c.sub(r[0], r[1]);
        r[15] = 29464; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 28768; }
        return 7;
    }
    private static int b7308(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 16; int n = r[13] + 16; r[0] = m.ldr(a); }
        { int a = r[13] + 8; int n = r[13] + 8; r[1] = m.ldr(a); }
        c.sub(r[0], r[1]);
        r[15] = 29464; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 28768; }
        return 4;
    }
    private static int b7a68(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[4], r[7]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = r[6] + (r[4] << 1);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.read16(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[5] + (r[4] << 0); int n = r[5] + (r[4] << 0); m.write8(a, r[0]); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[4] = r[4] + 1;
        r[15] = 31360; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 31336; }
        return 6;
    }
    private static int b7c30(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 336; int n = r[0] + 336; r[0] = m.ldr(a); }
        { int a = r[0] + (r[1] << 2); int n = r[0] + (r[1] << 2); r[0] = m.ldr(a); }
        r[15] = 31804; c.state.branchExchange(r[14]);
        return 3;
    }
    private static int b7c3c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 336; int n = r[0] + 336; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) r[0] = 1;
        r[15] = 31820; c.state.branchExchange(r[14]);
        return 4;
    }
    private static int b80d4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 100; int n = r[13] + 100; r[1] = m.ldr(a); }
        c.sub(r[6], r[1]);
        r[15] = 32992; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 33448; }
        return 3;
    }
    private static int b80e0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 104; int n = r[13] + 104; r[1] = m.ldr(a); }
        c.sub(r[4], r[1]);
        r[15] = 33004; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 33448; }
        return 3;
    }
    private static int b80ec(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 0; int n = r[13] + 0; r[0] = m.ldr(a); }
        { int a = r[13] + 92; int n = r[13] + 92; r[1] = m.ldr(a); }
        r[2] = ~2016;
        r[0] = r[0] - r[1];
        { int a = r[13] + 100; int n = r[13] + 100; r[1] = m.ldr(a); }
        r[7] = r[0];
        r[1] = r[4] - r[1];
        { int a = r[13] + 4; int n = r[13] + 4; m.write32(a, r[1]); }
        r[1] = r[1] - 1;
        c.sub(r[1], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[13] + 28; int n = r[13] + 28; r[3] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[1] - 1;
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[3] = r[3] + (r[0] << 1);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[3] + 0; int n = r[3] + 0; m.write16(a, r[2]); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[0] = r[0] + r[8];
        r[15] = 33068; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 33040; }
        return 16;
    }
    private static int b8110(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[1], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[13] + 28; int n = r[13] + 28; r[3] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[1] - 1;
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[3] = r[3] + (r[0] << 1);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[3] + 0; int n = r[3] + 0; m.write16(a, r[2]); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[0] = r[0] + r[8];
        r[15] = 33068; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 33040; }
        return 7;
    }
    private static int b812c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 0; int n = r[13] + 0; r[0] = m.ldr(a); }
        { int a = r[13] + 20; int n = r[13] + 20; r[1] = m.ldr(a); }
        r[0] = r[8] * r[1] + r[0];
        { int a = r[13] + 92; int n = r[13] + 92; r[1] = m.ldr(a); }
        r[0] = r[0] - r[1];
        { int a = r[13] + 104; int n = r[13] + 104; r[1] = m.ldr(a); }
        r[1] = r[1] - r[6];
        { r[15] = 33116; }
        return 8;
    }
    private static int b814c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 28; int n = r[13] + 28; r[3] = m.ldr(a); }
        r[3] = r[3] + (r[0] << 1);
        { int a = r[3] + 0; int n = r[3] + 0; m.write16(a, r[2]); }
        r[0] = r[0] - r[8];
        r[1] = c.sub(r[1], 1);
        r[15] = 33124; if ((c.state.cpsr >= 0)) { r[15] = 33100; }
        return 6;
    }
    private static int b815c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = c.sub(r[1], 1);
        r[15] = 33124; if ((c.state.cpsr >= 0)) { r[15] = 33100; }
        return 2;
    }
    private static int b8164(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[4], r[6]);
        r[15] = 33132; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 33336; }
        return 2;
    }
    private static int b816c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[10] = 0;
        r[11] = 0;
        r[0] = r[6] - r[4];
        { int a = r[13] + 8; int n = r[13] + 8; r[1] = m.ldr(a); }
        { r[14] = 33152; r[15] = 297144; }
        return 5;
    }
    private static int b8180(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 100; int n = r[13] + 100; r[1] = m.ldr(a); }
        { int a = 33164 + 2140; int n = 33164 + 2140; r[3] = m.ldr(a); }
        c.sub(r[4], r[1]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[13] + 4; int n = r[13] + 4; r[1] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[7] = r[1] * r[8] + r[7];
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[13] + 100; int n = r[13] + 100; r[1] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[1] = r[1] - r[4];
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[10] = r[0] * r[1];
        { int a = r[13] + 104; int n = r[13] + 104; r[1] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[13] + 100; int n = r[13] + 100; r[4] = m.ldr(a); }
        c.sub(r[6], r[1]);
        { int a = r[13] + 36; int n = r[13] + 36; r[1] = m.ldr(a); }
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[13] + 104; int n = r[13] + 104; r[6] = m.ldr(a); }
        { int a = r[1] + (r[5] << 0); int n = r[1] + (r[5] << 0); r[1] = m.read8(a); }
        { int a = r[13] + 24; int n = r[13] + 24; r[12] = m.ldr(a); }
        { int a = r[12] + 280; int n = r[12] + 280; r[2] = m.ldr(a); }
        c.sub(r[2], r[1]);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 32; int n = r[13] + 32; r[12] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[1] = r[12] + (r[1] << 1);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[1] + 0; int n = r[1] + 0; r[1] = (short) m.read16(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = 33240 + 2064; int n = 33240 + 2064; r[1] = m.ldr(a); }
        { r[15] = 33328; }
        return 22;
    }
    private static int b81d8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = (r[10] >> 8);
        c.sub(r[11], r[2]);
        r[15] = 33252; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 33304; }
        return 3;
    }
    private static int b81e4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 80; int n = r[13] + 80; r[12] = m.ldr(a); }
        r[1] = r[2] - r[11];
        r[5] = r[12] * r[1] + r[5];
        { int a = r[13] + 36; int n = r[13] + 36; r[1] = m.ldr(a); }
        r[11] = r[2];
        { int a = r[1] + (r[5] << 0); int n = r[1] + (r[5] << 0); r[1] = m.read8(a); }
        { int a = r[13] + 24; int n = r[13] + 24; r[12] = m.ldr(a); }
        { int a = r[12] + 280; int n = r[12] + 280; r[12] = m.ldr(a); }
        c.sub(r[12], r[1]);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 32; int n = r[13] + 32; r[12] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[1] = r[12] + (r[1] << 1);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[1] + 0; int n = r[1] + 0; r[1] = (short) m.read16(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[1] = r[3];
        { int a = r[13] + 28; int n = r[13] + 28; r[2] = m.ldr(a); }
        r[10] = r[10] + r[0];
        r[2] = r[2] + (r[7] << 1);
        { int a = r[2] + 0; int n = r[2] + 0; m.write16(a, r[1]); }
        r[7] = r[7] + r[8];
        r[4] = r[4] + 1;
        c.sub(r[4], r[6]);
        r[15] = 33336; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 33240; }
        return 21;
    }
    private static int b8218(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 28; int n = r[13] + 28; r[2] = m.ldr(a); }
        r[10] = r[10] + r[0];
        r[2] = r[2] + (r[7] << 1);
        { int a = r[2] + 0; int n = r[2] + 0; m.write16(a, r[1]); }
        r[7] = r[7] + r[8];
        r[4] = r[4] + 1;
        c.sub(r[4], r[6]);
        r[15] = 33336; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 33240; }
        return 8;
    }
    private static int b8230(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[4], r[6]);
        r[15] = 33336; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 33240; }
        return 2;
    }
    private static int b8238(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 108; int n = r[13] + 108; r[0] = m.ldr(a); }
        { int a = r[13] + 120; int n = r[13] + 120; r[1] = m.ldr(a); }
        r[0] = r[0] + r[1];
        { int a = r[13] + 108; int n = r[13] + 108; m.write32(a, r[0]); }
        { int a = r[13] + 112; int n = r[13] + 112; r[0] = m.ldr(a); }
        { int a = r[13] + 124; int n = r[13] + 124; r[1] = m.ldr(a); }
        r[0] = r[0] + r[1];
        { int a = r[13] + 112; int n = r[13] + 112; m.write32(a, r[0]); }
        { int a = r[13] + 88; int n = r[13] + 88; r[0] = m.ldr(a); }
        { int a = r[13] + 116; int n = r[13] + 116; r[1] = m.ldr(a); }
        r[0] = r[0] + r[1];
        { int a = r[13] + 88; int n = r[13] + 88; m.write32(a, r[0]); }
        { int a = r[13] + 108; int n = r[13] + 108; r[0] = m.ldr(a); }
        r[4] = (r[0] >> 8);
        { int a = r[13] + 112; int n = r[13] + 112; r[0] = m.ldr(a); }
        r[6] = (r[0] >> 8);
        { int a = r[13] + 88; int n = r[13] + 88; r[0] = m.ldr(a); }
        r[5] = (r[0] >> 8);
        c.sub(r[5], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[5] = 0;
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = 0;
        r[15] = 33424; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 33444; }
        return 22;
    }
    private static int b8290(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 80; int n = r[13] + 80; r[12] = m.ldr(a); }
        c.sub(r[5], r[12]);
        r[15] = 33436; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 33448; }
        return 3;
    }
    private static int b82a8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 0; int n = r[13] + 0; r[0] = m.ldr(a); }
        r[0] = r[0] + 1;
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[0]); }
        { int a = r[13] + 0; int n = r[13] + 0; r[0] = m.ldr(a); }
        { int a = r[13] + 96; int n = r[13] + 96; r[1] = m.ldr(a); }
        c.sub(r[0], r[1]);
        r[15] = 33476; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 32980; }
        return 7;
    }
    private static int b82b4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 0; int n = r[13] + 0; r[0] = m.ldr(a); }
        { int a = r[13] + 96; int n = r[13] + 96; r[1] = m.ldr(a); }
        c.sub(r[0], r[1]);
        r[15] = 33476; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 32980; }
        return 4;
    }
    private static int b10dec(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], r[10]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[4] + (r[2] << 2); int n = r[4] + (r[2] << 2); r[3] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[5] + (r[7] << 2); int n = r[5] + (r[7] << 2); r[12] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[3] + (r[0] << 2); int n = r[3] + (r[0] << 2); r[3] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = r[0] + 1;
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[12] + (r[1] << 2); int n = r[12] + (r[1] << 2); m.write32(a, r[3]); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[1] = r[1] + 1;
        r[15] = 69132; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 69100; }
        return 8;
    }
    private static int b24014(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[1] + (r[0] << 2); int n = r[1] + (r[0] << 2); r[12] = m.ldr(a); }
        c.sub(r[12], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[3] + (r[0] << 2); int n = r[3] + (r[0] << 2); r[12] = m.ldr(a); }
        r[15] = 147488; c.step(); if (c.halted || r[15] != 147492 || c.stopReason.length() != 0) return 3;
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = r[0] + 1;
        r[15] = 147500; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 147508; }
        return 5;
    }
    private static int b24034(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], r[2]);
        r[15] = 147516; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 147476; }
        return 2;
    }
    private static int b24048(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[6] + 360; int n = r[6] + 360; r[0] = m.ldr(a); }
        c.sub(r[4], r[7]);
        { int a = r[0] + (r[4] << 2); int n = r[0] + (r[4] << 2); r[5] = m.ldr(a); }
        r[15] = 147544; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 147612; }
        return 4;
    }
    private static int b24058(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[6] + 368; int n = r[6] + 368; r[0] = m.ldr(a); }
        { int a = r[0] + (r[4] << 2); int n = r[0] + (r[4] << 2); r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 147560; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 147612; }
        return 4;
    }
    private static int b2409c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[6] + 372; int n = r[6] + 372; r[0] = m.ldr(a); }
        { int a = r[0] + (r[4] << 2); int n = r[0] + (r[4] << 2); r[1] = m.ldr(a); }
        c.sub(r[1], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + (r[4] << 2); int n = r[0] + (r[4] << 2); m.write32(a, r[10]); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[0] = r[5];
        if (((c.state.cpsr & 0x40000000) == 0)) r[2] = 0;
        if (((c.state.cpsr & 0x40000000) == 0)) r[1] = 10;
        r[15] = 147644; if (((c.state.cpsr & 0x40000000) == 0)) { r[14] = 147644; r[15] = 147088; }
        return 8;
    }
    private static int b240bc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[6] + 368; int n = r[6] + 368; r[0] = m.ldr(a); }
        { int a = r[0] + (r[4] << 2); int n = r[0] + (r[4] << 2); r[0] = m.ldr(a); }
        c.sub(r[0], 1);
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[6] + 364; int n = r[6] + 364; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[0] + (r[4] << 2); int n = r[0] + (r[4] << 2); r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) c.sub(r[0], 0);
        r[15] = 147672; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 147716; }
        return 7;
    }
    private static int b24104(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[6] + 364; int n = r[6] + 364; r[0] = m.ldr(a); }
        { int a = r[6] + 368; int n = r[6] + 368; r[1] = m.ldr(a); }
        { int a = r[0] + (r[4] << 2); int n = r[0] + (r[4] << 2); r[0] = m.ldr(a); }
        { int a = r[1] + (r[4] << 2); int n = r[1] + (r[4] << 2); m.write32(a, r[0]); }
        r[4] = r[4] - 1;
        c.sub(r[4], 0);
        r[15] = 147744; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 147528; }
        return 7;
    }
    private static int b24118(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[4], 0);
        r[15] = 147744; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 147528; }
        return 2;
    }
    private static int b24124(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 147756 + 1348; int n = 147756 + 1348; r[2] = m.ldr(a); }
        r[2] = r[2] + r[9];
        { int a = r[2] + 364; int n = r[2] + 364; r[1] = m.ldr(a); }
        { int a = r[1] + (r[0] << 2); int n = r[1] + (r[0] << 2); r[1] = m.ldr(a); }
        c.sub(r[1], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[2] + 360; int n = r[2] + 360; r[1] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[2] = 0;
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[1] + (r[0] << 2); int n = r[1] + (r[0] << 2); r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[1] = 2;
        r[15] = 147788; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 147088; }
        return 10;
    }
    private static int b2414c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 147792; c.state.branchExchange(r[14]);
        return 1;
    }
    private static int b2416c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[4];
        { r[14] = 147828; r[15] = 147748; }
        return 2;
    }
    private static int b24174(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[5] + 368; int n = r[5] + 368; r[0] = m.ldr(a); }
        { int a = r[0] + (r[4] << 2); int n = r[0] + (r[4] << 2); r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[5] + 384; int n = r[5] + 384; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + (r[4] << 2); int n = r[0] + (r[4] << 2); r[0] = m.ldr(a); }
        r[15] = 147848; c.step(); if (c.halted || r[15] != 147852 || c.stopReason.length() != 0) return 5;
        r[15] = 147856; if (((c.state.cpsr & 0x40000000) == 0)) { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); int t = m.read32(a + 12); r[13] = b + 16; c.state.branchExchange(t); }
        return 6;
    }
    private static int b24190(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[4] = r[4] + 1;
        { int a = r[6] + 128; int n = r[6] + 128; r[0] = m.ldr(a); }
        c.sub(r[4], r[0]);
        r[15] = 147872; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 147820; }
        return 4;
    }
    private static int b24194(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[6] + 128; int n = r[6] + 128; r[0] = m.ldr(a); }
        c.sub(r[4], r[0]);
        r[15] = 147872; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 147820; }
        return 3;
    }
    private static int b241fc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 16; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[14]); r[13] = b - 16; }
        r[6] = r[1];
        { int a = 147980 + 1124; int n = 147980 + 1124; r[1] = m.ldr(a); }
        r[5] = ~0;
        r[1] = r[1] + r[9];
        { int a = r[1] + 360; int n = r[1] + 360; r[2] = m.ldr(a); }
        { int a = r[1] + 364; int n = r[1] + 364; r[1] = m.ldr(a); }
        { int a = r[2] + (r[0] << 2); int n = r[2] + (r[0] << 2); r[4] = m.ldr(a); }
        { int a = r[1] + (r[0] << 2); int n = r[1] + (r[0] << 2); r[1] = m.ldr(a); }
        c.sub(r[1], 0);
        r[15] = 148008; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 148052; }
        return 11;
    }
    private static int b24254(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[6];
        r[15] = 148060; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); int t = m.read32(a + 12); r[13] = b + 16; c.state.branchExchange(t); }
        return 2;
    }
    private static int b2427c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[0];
        r[0] = r[4];
        { r[14] = 148104; r[15] = 147964; }
        return 3;
    }
    private static int b24288(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[5] + 364; int n = r[5] + 364; r[1] = m.ldr(a); }
        { int a = r[1] + (r[4] << 2); int n = r[1] + (r[4] << 2); r[1] = m.ldr(a); }
        c.sub(r[1], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[5] + 384; int n = r[5] + 384; r[1] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[1] + (r[4] << 2); int n = r[1] + (r[4] << 2); r[1] = m.ldr(a); }
        r[15] = 148124; c.step(); if (c.halted || r[15] != 148128 || c.stopReason.length() != 0) return 5;
        r[15] = 148132; if (((c.state.cpsr & 0x40000000) == 0)) { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); int t = m.read32(a + 12); r[13] = b + 16; c.state.branchExchange(t); }
        return 6;
    }
    private static int b242a4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[4] = r[4] + 1;
        { int a = r[6] + 128; int n = r[6] + 128; r[1] = m.ldr(a); }
        c.sub(r[4], r[1]);
        r[15] = 148148; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 148092; }
        return 4;
    }
    private static int b242a8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[6] + 128; int n = r[6] + 128; r[1] = m.ldr(a); }
        c.sub(r[4], r[1]);
        r[15] = 148148; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 148092; }
        return 3;
    }
    private static int b24b8c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 150420 + 1740; int n = 150420 + 1740; r[1] = m.ldr(a); }
        r[1] = r[1] + r[9];
        { int a = r[1] + 420; int n = r[1] + 420; r[0] = m.ldr(a); }
        { int a = r[0] + (r[4] << 2); int n = r[0] + (r[4] << 2); r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 150436; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 150920; }
        return 6;
    }
    private static int b24d88(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[4] = r[4] + 1;
        c.sub(r[4], 30);
        r[15] = 150932; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 150412; }
        return 3;
    }
    private static int b24da4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 232636; }
        return 1;
    }
    private static int b24e5c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = (r[0] >>> 28);
        r[15] = 151140; c.state.branchExchange(r[14]);
        return 2;
    }
    private static int b26928(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[5] + 420; int n = r[5] + 420; r[0] = m.ldr(a); }
        { int a = r[0] + (r[4] << 2); int n = r[0] + (r[4] << 2); r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 158008; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 158204; }
        return 4;
    }
    private static int b269fc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[4] = r[4] + 1;
        c.sub(r[4], 30);
        r[15] = 158216; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 157992; }
        return 3;
    }
    private static int b28174(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = (r[2] >> 8);
        r[3] = r[6] + (r[3] << 1);
        { int a = r[3] + 0; int n = r[3] + 0; r[3] = m.read16(a); }
        r[11] = r[14] + r[1];
        r[11] = r[5] + (r[11] << 1);
        { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[3]); }
        r[11] = r[4] - r[1];
        r[11] = r[11] + r[14];
        r[11] = r[5] + (r[11] << 1);
        { int a = r[11] - 2; int n = r[11] - 2; m.write16(a, r[3]); }
        r[1] = r[1] + 1;
        r[2] = r[2] + r[0];
        c.sub(r[1], (r[4] >> 1));
        r[15] = 164268; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 164212; }
        return 14;
    }
    private static int b281a4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[1], (r[4] >> 1));
        r[15] = 164268; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 164212; }
        return 2;
    }
    private static int b283b4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = (r[0] << 16);
        r[0] = (r[0] >>> 16);
        r[15] = 164800; c.state.branchExchange(r[14]);
        return 3;
    }
    private static int b28400(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = (r[0] >>> 24);
        r[15] = 164872; c.state.branchExchange(r[14]);
        return 2;
    }
    private static int b28408(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = (r[0] << 8);
        r[0] = (r[0] >>> 24);
        r[15] = 164884; c.state.branchExchange(r[14]);
        return 3;
    }
    private static int b2bc54(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 16; m.write32(a + 0, r[3]); m.write32(a + 4, r[4]); m.write32(a + 8, r[5]); m.write32(a + 12, r[14]); r[13] = b - 16; }
        r[4] = r[1];
        { int a = 179300 + 2140; int n = 179300 + 2140; r[1] = m.ldr(a); }
        r[5] = r[2];
        r[1] = r[1] + r[9];
        { int a = r[1] - 672; int n = r[1] - 672; r[2] = m.ldr(a); }
        c.sub(r[0], r[2]);
        r[15] = 179316; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 179360; }
        return 8;
    }
    private static int b2bca0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[4];
        r[15] = 179368; { int b = r[13]; int a = b + 0; r[3] = m.read32(a + 0); r[4] = m.read32(a + 4); r[5] = m.read32(a + 8); int t = m.read32(a + 12); r[13] = b + 16; c.state.branchExchange(t); }
        return 2;
    }
    private static int b2bca8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 179376 + 2064; int n = 179376 + 2064; r[1] = m.ldr(a); }
        { int b = r[13]; int a = b - 8; m.write32(a + 0, r[4]); m.write32(a + 4, r[14]); r[13] = b - 8; }
        r[1] = r[1] + r[9];
        { int a = r[1] - 672; int n = r[1] - 672; r[2] = m.ldr(a); }
        r[4] = 0;
        c.sub(r[0], r[2]);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[0] = r[0] - r[2];
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = (r[0] << 8);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[0] = 4096 - r[2];
        r[15] = 179408; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[14] = 179408; r[15] = 297144; }
        return 10;
    }
    private static int b2bcd0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[4];
        r[15] = 179416; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); int t = m.read32(a + 4); r[13] = b + 8; c.state.branchExchange(t); }
        return 2;
    }
    private static int b2bcd8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 179424 + 2012; int n = 179424 + 2012; r[2] = m.ldr(a); }
        r[2] = r[2] + r[9];
        { int a = r[2] + 884; int n = r[2] + 884; r[1] = m.ldr(a); }
        { int a = r[1] + (r[0] << 2); int n = r[1] + (r[0] << 2); r[0] = m.ldr(a); }
        r[15] = 179432; c.step(); if (c.halted || r[15] != 179436 || c.stopReason.length() != 0) return 4;
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = 50;
        if (((c.state.cpsr & 0x40000000) == 0)) r[0] = 500;
        { int a = r[2] + 636; int n = r[2] + 636; m.write32(a, r[0]); }
        r[15] = 179452; c.state.branchExchange(r[14]);
        return 8;
    }
    private static int b2bd08(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 24; m.write32(a + 0, r[1]); m.write32(a + 4, r[2]); m.write32(a + 8, r[3]); m.write32(a + 12, r[4]); m.write32(a + 16, r[5]); m.write32(a + 20, r[14]); r[13] = b - 24; }
        { int a = 179476 + 1956; int n = 179476 + 1956; r[4] = m.ldr(a); }
        r[1] = (r[0] << 8);
        r[4] = r[4] + r[9];
        { int a = r[4] + 176; int n = r[4] + 176; r[0] = m.ldr(a); }
        r[5] = r[0];
        { r[14] = 179492; r[15] = 297144; }
        return 7;
    }
    private static int b2bd24(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[0];
        { int a = 179504 + 1932; int n = 179504 + 1932; r[0] = m.ldr(a); }
        r[1] = 0;
        r[0] = r[0] + r[9];
        { int a = r[0] + 588; int n = r[0] + 588; r[2] = m.ldr(a); }
        r[0] = 0;
        { int b = r[13]; int a = b + 4; m.write32(a + 0, r[2]); m.write32(a + 4, r[3]); }
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[5]); }
        { int a = r[4] + 168; int n = r[4] + 168; r[2] = m.ldr(a); }
        { int a = r[4] + 172; int n = r[4] + 172; r[3] = m.ldr(a); }
        { r[14] = 179536; r[15] = 235480; }
        return 11;
    }
    private static int b2bd50(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 179544 + 1900; int n = 179544 + 1900; r[0] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        r[15] = 179552; { int b = r[13]; int a = b + 0; r[1] = m.read32(a + 0); r[2] = m.read32(a + 4); r[3] = m.read32(a + 8); r[4] = m.read32(a + 12); r[5] = m.read32(a + 16); int t = m.read32(a + 20); r[13] = b + 24; c.state.branchExchange(t); }
        return 4;
    }
    private static int b2c118(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[0] | (r[1] << 16);
        r[15] = 180512; c.state.branchExchange(r[14]);
        return 2;
    }
    private static int b2c120(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[0] | (r[2] << 16);
        r[0] = r[0] | (r[1] << 24);
        r[15] = 180524; c.state.branchExchange(r[14]);
        return 3;
    }
    private static int b2c158(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 8; m.write32(a + 0, r[3]); m.write32(a + 4, r[14]); r[13] = b - 8; }
        r[3] = r[1];
        c.sub(r[0], r[3]);
        r[1] = r[2];
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[2] = r[0];
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[0] = r[3];
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[3] = r[2];
        c.sub(r[3], 0);
        r[15] = 180604; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 180656; }
        return 9;
    }
    private static int b2c17c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 320);
        r[15] = 180612; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 180656; }
        return 2;
    }
    private static int b2c184(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[3], 320);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[3] = 320;
        c.sub(r[0], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = 0;
        r[2] = r[0];
        { int a = 180640 + 816; int n = 180640 + 816; r[0] = m.ldr(a); }
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[3]); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        r[3] = r[1];
        { r[14] = 180656; r[15] = 228776; }
        return 11;
    }
    private static int b2c1b0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 180660; { int b = r[13]; int a = b + 0; r[3] = m.read32(a + 0); int t = m.read32(a + 4); r[13] = b + 8; c.state.branchExchange(t); }
        return 1;
    }
    private static int b2c208(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[3], 0);
        r[15] = 180752; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 180568; }
        return 2;
    }
    private static int b2c4d4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 32; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[7]); m.write32(a + 16, r[8]); m.write32(a + 20, r[10]); m.write32(a + 24, r[11]); m.write32(a + 28, r[14]); r[13] = b - 32; }
        r[13] = r[13] - 48;
        { int a = r[13] + 80; int n = r[13] + 80; r[4] = m.ldr(a); }
        { int a = r[13] + 84; int n = r[13] + 84; r[5] = m.ldr(a); }
        r[10] = r[3];
        r[8] = r[2];
        r[7] = r[1];
        r[6] = r[0];
        { r[14] = 181496; r[15] = 232856; }
        return 9;
    }
    private static int b2c4f8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 44; int n = r[13] + 44; m.write32(a, r[0]); }
        { r[14] = 181504; r[15] = 232988; }
        return 2;
    }
    private static int b2c500(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 44; int n = r[13] + 44; r[1] = m.ldr(a); }
        r[1] = r[0] + r[1];
        { int a = r[13] + 40; int n = r[13] + 40; m.write32(a, r[1]); }
        { r[14] = 181520; r[15] = 232784; }
        return 4;
    }
    private static int b2c510(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[11] = r[0];
        { r[14] = 181528; r[15] = 232928; }
        return 2;
    }
    private static int b2c518(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[0] + r[11];
        { int a = r[13] + 36; int n = r[13] + 36; m.write32(a, r[1]); }
        r[1] = r[5];
        r[0] = r[10];
        { r[14] = 181548; r[15] = 226044; }
        return 5;
    }
    private static int b2c52c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[0];
        r[0] = r[7];
        { r[14] = 181560; r[15] = 226044; }
        return 3;
    }
    private static int b2c538(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 32; int n = r[13] + 32; m.write32(a, r[0]); }
        r[0] = r[10];
        r[1] = r[5];
        { r[14] = 181576; r[15] = 226056; }
        return 4;
    }
    private static int b2c548(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[0];
        r[0] = r[7];
        { r[14] = 181588; r[15] = 226056; }
        return 3;
    }
    private static int b2c554(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 28; int n = r[13] + 28; m.write32(a, r[0]); }
        r[0] = r[8];
        r[1] = r[4];
        { r[14] = 181604; r[15] = 226044; }
        return 4;
    }
    private static int b2c564(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[0];
        r[0] = r[6];
        { r[14] = 181616; r[15] = 226044; }
        return 3;
    }
    private static int b2c570(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 24; int n = r[13] + 24; m.write32(a, r[0]); }
        r[0] = r[8];
        r[1] = r[4];
        { r[14] = 181632; r[15] = 226056; }
        return 4;
    }
    private static int b2c580(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[0];
        r[0] = r[6];
        { r[14] = 181644; r[15] = 226056; }
        return 3;
    }
    private static int b2c58c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 20; int n = r[13] + 20; m.write32(a, r[0]); }
        c.sub(r[0], r[11]);
        r[15] = 181656; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 181920; }
        return 3;
    }
    private static int b2c598(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 24; int n = r[13] + 24; r[0] = m.ldr(a); }
        { int a = r[13] + 36; int n = r[13] + 36; r[1] = m.ldr(a); }
        c.sub(r[0], r[1]);
        r[15] = 181672; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 181920; }
        return 4;
    }
    private static int b2c6a0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 48;
        r[15] = 181928; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); r[11] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 2;
    }
    private static int b2c6c4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 48; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); m.write32(a + 16, r[4]); m.write32(a + 20, r[5]); m.write32(a + 24, r[6]); m.write32(a + 28, r[7]); m.write32(a + 32, r[8]); m.write32(a + 36, r[10]); m.write32(a + 40, r[11]); m.write32(a + 44, r[14]); r[13] = b - 48; }
        r[13] = r[13] - 240;
        { int a = r[13] + 288; int n = r[13] + 288; r[5] = m.ldr(a); }
        { int a = r[13] + 300; int n = r[13] + 300; r[6] = m.ldr(a); }
        c.sub(r[1], 4096);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[5], 4096);
        r[11] = r[2];
        r[10] = r[0];
        { int a = r[13] + 320; int n = r[13] + 320; r[0] = m.ldr(a); }
        { int a = r[13] + 328; int n = r[13] + 328; r[2] = m.ldr(a); }
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[6], 4096);
        { int a = r[13] + 308; int n = r[13] + 308; r[14] = m.ldr(a); }
        r[8] = r[3];
        r[4] = r[1];
        r[15] = 182016; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 182652; }
        return 15;
    }
    private static int b2c700(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 182024 + 3988; int n = 182024 + 3988; r[3] = m.ldr(a); }
        r[3] = r[3] + r[9];
        { int a = r[3] + 636; int n = r[3] + 636; r[7] = m.ldr(a); }
        c.sub(r[4], r[7]);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) c.sub(r[5], r[7]);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) c.sub(r[6], r[7]);
        r[15] = 182044; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 182652; }
        return 7;
    }
    private static int b2c71c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 296; int n = r[13] + 296; r[12] = m.ldr(a); }
        r[1] = r[0] & 1;
        r[3] = r[12] - r[10];
        { int a = r[13] + 236; int n = r[13] + 236; m.write32(a, r[3]); }
        r[3] = r[8] - r[10];
        { int a = r[13] + 232; int n = r[13] + 232; m.write32(a, r[3]); }
        r[3] = 1;
        r[12] = r[3] & (r[2] >> 1);
        r[2] = r[2] & 1;
        { int a = r[13] + 220; int n = r[13] + 220; m.write32(a, r[2]); }
        { int a = r[13] + 316; int n = r[13] + 316; r[2] = m.ldr(a); }
        c.sub(r[12], 0);
        r[2] = (r[2] >>> 24);
        { int a = r[13] + 216; int n = r[13] + 216; m.write32(a, r[2]); }
        { int a = r[13] + 316; int n = r[13] + 316; r[2] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[3] = 0;
        r[2] = (r[2] << 16);
        r[2] = (r[2] >>> 16);
        { int a = r[13] + 212; int n = r[13] + 212; m.write32(a, r[2]); }
        { int a = 182128 + 3888; int n = 182128 + 3888; r[2] = m.ldr(a); }
        { int a = r[13] + 228; int n = r[13] + 228; m.write32(a, r[3]); }
        { int a = r[13] + 224; int n = r[13] + 224; m.write32(a, r[12]); }
        r[2] = r[2] + r[9];
        { int a = r[2] - 796; int n = r[2] - 796; r[3] = m.ldr(a); }
        { int a = r[13] + 312; int n = r[13] + 312; r[2] = m.ldr(a); }
        { int a = r[13] + 188; int n = r[13] + 188; m.write32(a, r[3]); }
        r[2] = r[3] * r[2];
        c.sub(r[1], 0);
        { int a = r[13] + 208; int n = r[13] + 208; m.write32(a, r[2]); }
        { int a = r[13] + 304; int n = r[13] + 304; r[2] = m.ldr(a); }
        r[2] = r[3] * r[2];
        { int a = r[13] + 204; int n = r[13] + 204; m.write32(a, r[2]); }
        { int a = 182180 + 3836; int n = 182180 + 3836; r[2] = m.ldr(a); }
        r[2] = r[2] + r[9];
        { int a = r[2] - 732; int n = r[2] - 732; r[2] = m.ldr(a); }
        { int a = r[13] + 188; int n = r[13] + 188; r[3] = m.ldr(a); }
        { int a = r[13] + 292; int n = r[13] + 292; r[12] = m.ldr(a); }
        { int a = r[13] + 200; int n = r[13] + 200; m.write32(a, r[2]); }
        r[2] = r[3] * r[12];
        { int a = r[13] + 196; int n = r[13] + 196; m.write32(a, r[2]); }
        r[15] = 182204; return 40;
    }
    private static int b2c7bc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = r[3] * r[11];
        { int a = r[13] + 192; int n = r[13] + 192; m.write32(a, r[2]); }
        r[2] = r[3] * r[10];
        { int a = r[13] + 184; int n = r[13] + 184; m.write32(a, r[2]); }
        { int a = r[13] + 236; int n = r[13] + 236; r[2] = m.ldr(a); }
        r[2] = (r[2] << 8);
        { int a = r[13] + 180; int n = r[13] + 180; m.write32(a, r[2]); }
        { int a = r[13] + 232; int n = r[13] + 232; r[2] = m.ldr(a); }
        r[2] = (r[2] << 8);
        { int a = r[13] + 176; int n = r[13] + 176; m.write32(a, r[2]); }
        r[15] = 182248; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 182660; }
        return 11;
    }
    private static int b2c7e8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 182256 + 3756; int n = 182256 + 3756; r[11] = m.ldr(a); }
        c.sub(r[4], r[7]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[4] = r[7];
        c.sub(r[6], r[7]);
        r[11] = r[11] + r[9];
        r[15] = 182272; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 182324; }
        return 6;
    }
    private static int b2c834(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[5], r[7]);
        r[15] = 182332; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 182652; }
        return 2;
    }
    private static int b2c83c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[4];
        { int a = r[13] + 184; int n = r[13] + 184; r[1] = m.ldr(a); }
        { r[14] = 182344; r[15] = 297144; }
        return 3;
    }
    private static int b2c848(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[7] = r[0] + 120;
        r[0] = r[4];
        { int a = r[13] + 192; int n = r[13] + 192; r[1] = m.ldr(a); }
        { r[14] = 182360; r[15] = 297144; }
        return 4;
    }
    private static int b2c858(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 200; int n = r[13] + 200; r[2] = m.ldr(a); }
        { int a = r[13] + 188; int n = r[13] + 188; r[3] = m.ldr(a); }
        r[10] = r[2] - r[0];
        r[0] = r[5];
        r[1] = r[3] * r[8];
        { r[14] = 182384; r[15] = 297144; }
        return 6;
    }
    private static int b2c870(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[8] = r[0] + 120;
        r[0] = r[5];
        { int a = r[13] + 196; int n = r[13] + 196; r[1] = m.ldr(a); }
        { r[14] = 182400; r[15] = 297144; }
        return 4;
    }
    private static int b2c880(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 200; int n = r[13] + 200; r[2] = m.ldr(a); }
        { int a = r[13] + 204; int n = r[13] + 204; r[1] = m.ldr(a); }
        r[5] = r[2] - r[0];
        r[0] = r[6];
        { r[14] = 182420; r[15] = 297144; }
        return 5;
    }
    private static int b2c894(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 200; int n = r[13] + 200; r[2] = m.ldr(a); }
        { int a = r[13] + 208; int n = r[13] + 208; r[1] = m.ldr(a); }
        r[6] = r[2] - r[0];
        r[0] = r[4];
        { r[14] = 182440; r[15] = 297144; }
        return 5;
    }
    private static int b2c8a8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 200; int n = r[13] + 200; r[2] = m.ldr(a); }
        c.sub(r[7], r[8]);
        r[4] = r[2] - r[0];
        { int a = r[13] + 220; int n = r[13] + 220; r[2] = m.ldr(a); }
        { int a = r[13] + 224; int n = r[13] + 224; r[11] = m.ldr(a); }
        r[15] = 182464; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 182512; }
        return 6;
    }
    private static int b2c97c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 256;
        r[15] = 182660; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); r[11] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 2;
    }
    private static int b2c984(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[5] - r[4];
        { int a = r[13] + 172; int n = r[13] + 172; m.write32(a, r[1]); }
        { int a = r[13] + 292; int n = r[13] + 292; r[1] = m.ldr(a); }
        { int a = 182680 + 3336; int n = 182680 + 3336; r[3] = m.ldr(a); }
        r[12] = r[11] - r[1];
        { int a = r[13] + 168; int n = r[13] + 168; m.write32(a, r[12]); }
        { int a = 182692 + 3320; int n = 182692 + 3320; r[1] = m.ldr(a); }
        r[12] = r[10] - r[8];
        { int a = r[13] + 164; int n = r[13] + 164; m.write32(a, r[12]); }
        r[1] = r[1] + r[9];
        { int a = r[1] + 636; int n = r[1] + 636; r[1] = m.ldr(a); }
        r[3] = r[3] + r[9];
        { int a = r[3] - 500; int n = r[3] - 500; r[12] = m.ldr(a); }
        r[2] = r[0] & 2;
        { int a = r[13] + 160; int n = r[13] + 160; m.write32(a, r[12]); }
        { int a = r[3] - 672; int n = r[3] - 672; r[12] = m.ldr(a); }
        c.sub(r[2], 0);
        { int a = r[13] + 156; int n = r[13] + 156; m.write32(a, r[12]); }
        { int a = r[3] - 796; int n = r[3] - 796; r[3] = m.ldr(a); }
        r[1] = r[5] - r[1];
        r[12] = r[3] * r[14];
        { int a = r[13] + 152; int n = r[13] + 152; m.write32(a, r[12]); }
        { int a = r[13] + 296; int n = r[13] + 296; r[12] = m.ldr(a); }
        r[12] = r[3] * r[12];
        { int a = r[13] + 148; int n = r[13] + 148; m.write32(a, r[12]); }
        { int a = r[13] + 168; int n = r[13] + 168; r[12] = m.ldr(a); }
        r[12] = (r[12] << 8);
        { int a = r[13] + 144; int n = r[13] + 144; m.write32(a, r[12]); }
        { int a = r[13] + 164; int n = r[13] + 164; r[12] = m.ldr(a); }
        r[12] = (r[12] << 8);
        { int a = r[13] + 140; int n = r[13] + 140; m.write32(a, r[12]); }
        r[12] = r[3] * r[8];
        { int a = r[13] + 136; int n = r[13] + 136; m.write32(a, r[12]); }
        r[15] = 182796; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 183428; }
        return 34;
    }
    private static int b2ca0c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 182804 + 3208; int n = 182804 + 3208; r[3] = m.ldr(a); }
        c.sub(r[5], r[7]);
        r[3] = r[3] + r[9];
        r[15] = 182812; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 182652; }
        return 4;
    }
    private static int b2ca1c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[4], r[7]);
        r[15] = 182820; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 182876; }
        return 2;
    }
    private static int b2ca5c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[5];
        { int a = r[13] + 136; int n = r[13] + 136; r[1] = m.ldr(a); }
        { r[14] = 182888; r[15] = 297144; }
        return 3;
    }
    private static int b2ca68(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[7] = r[0] + 120;
        r[0] = r[5];
        { int a = r[13] + 196; int n = r[13] + 196; r[1] = m.ldr(a); }
        { r[14] = 182904; r[15] = 297144; }
        return 4;
    }
    private static int b2ca78(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 200; int n = r[13] + 200; r[2] = m.ldr(a); }
        { int a = r[13] + 148; int n = r[13] + 148; r[1] = m.ldr(a); }
        r[5] = r[2] - r[0];
        r[0] = r[6];
        { r[14] = 182924; r[15] = 297144; }
        return 5;
    }
    private static int b2ca8c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[8] = r[0] + 120;
        r[0] = r[6];
        { int a = r[13] + 204; int n = r[13] + 204; r[1] = m.ldr(a); }
        { r[14] = 182940; r[15] = 297144; }
        return 4;
    }
    private static int b2ca9c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 200; int n = r[13] + 200; r[2] = m.ldr(a); }
        { int a = r[13] + 188; int n = r[13] + 188; r[3] = m.ldr(a); }
        r[0] = r[2] - r[0];
        { int a = r[13] + 44; int n = r[13] + 44; m.write32(a, r[0]); }
        r[0] = r[4];
        r[1] = r[3] * r[10];
        { r[14] = 182968; r[15] = 297144; }
        return 7;
    }
    private static int b2cab8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 188; int n = r[13] + 188; r[3] = m.ldr(a); }
        r[6] = r[0] + 120;
        r[0] = r[4];
        r[1] = r[3] * r[11];
        { r[14] = 182988; r[15] = 297144; }
        return 5;
    }
    private static int b2cacc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 200; int n = r[13] + 200; r[2] = m.ldr(a); }
        { int a = r[13] + 152; int n = r[13] + 152; r[1] = m.ldr(a); }
        r[10] = r[2] - r[0];
        r[0] = r[4];
        { r[14] = 183008; r[15] = 297144; }
        return 5;
    }
    private static int b2cae0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[11] = r[0] + 120;
        c.sub(r[8], r[7]);
        { int a = r[13] + 220; int n = r[13] + 220; r[2] = m.ldr(a); }
        r[15] = 183024; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 183068; }
        return 4;
    }
    private static int b2cb1c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[10], r[5]);
        r[15] = 183076; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 183088; }
        return 2;
    }
    private static int b2cb30(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 212; int n = r[13] + 212; r[2] = m.ldr(a); }
        c.sub(r[2], 6);
        if (((c.state.cpsr & 0x40000000) != 0)) c.sub(r[5], r[10]);
        r[15] = 183104; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 183184; }
        return 4;
    }
    private static int b2cb90(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 212; int n = r[13] + 212; r[2] = m.ldr(a); }
        c.sub(r[2], 6);
        r[15] = 183196; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 183312; }
        return 3;
    }
    private static int b2cb9c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 216; int n = r[13] + 216; r[2] = m.ldr(a); }
        c.sub(r[2], 12);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 216; int n = r[13] + 216; r[2] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[2], 14);
        r[15] = 183216; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 183312; }
        return 5;
    }
    private static int b2cbb0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 156; int n = r[13] + 156; r[12] = m.ldr(a); }
        c.sub(r[4], r[12]);
        r[15] = 183228; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 183312; }
        return 3;
    }
    private static int b2cc10(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[4];
        { r[14] = 183320; r[15] = 179368; }
        return 2;
    }
    private static int b2cc18(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 36; int n = r[13] + 36; m.write32(a, r[0]); }
        r[0] = r[4] + 256;
        { r[14] = 183332; r[15] = 179368; }
        return 3;
    }
    private static int b2cc24(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 183340 + 2672; int n = 183340 + 2672; r[3] = m.ldr(a); }
        r[2] = r[0];
        { int a = r[13] + 212; int n = r[13] + 212; r[0] = m.ldr(a); }
        r[3] = r[3] + r[9];
        { int a = r[3] + 784; int n = r[3] + 784; r[1] = m.ldr(a); }
        { int a = r[1] + (r[0] << 2); int n = r[1] + (r[0] << 2); r[12] = m.ldr(a); }
        { int a = r[13] + 36; int n = r[13] + 36; r[3] = m.ldr(a); }
        r[1] = 0;
        r[0] = r[13] + 20;
        { int b = r[0]; int a = b + 0; m.write32(a + 0, r[1]); m.write32(a + 4, r[2]); m.write32(a + 8, r[3]); }
        { int a = r[13] + 16; int n = r[13] + 16; m.write32(a, r[7]); }
        r[3] = r[6];
        r[2] = r[11];
        r[1] = r[8];
        r[0] = r[10];
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); }
        { int a = 183404 + 2616; int n = 183404 + 2616; r[0] = m.ldr(a); }
        { int a = r[13] + 216; int n = r[13] + 216; r[2] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[1] = m.ldr(a); }
        r[0] = r[12];
        r[3] = r[5];
        { r[14] = 183424; r[15] = 205448; }
        return 23;
    }
    private static int b2cc60(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); }
        { int a = 183404 + 2616; int n = 183404 + 2616; r[0] = m.ldr(a); }
        { int a = r[13] + 216; int n = r[13] + 216; r[2] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] + 0; int n = r[0] + 0; r[1] = m.ldr(a); }
        r[0] = r[12];
        r[3] = r[5];
        { r[14] = 183424; r[15] = 205448; }
        return 8;
    }
    private static int b2cc80(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 182652; }
        return 1;
    }
    private static int b2cc84(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 183436 + 2584; int n = 183436 + 2584; r[3] = m.ldr(a); }
        r[15] = 183432; c.step(); if (c.halted || r[15] != 183436 || c.stopReason.length() != 0) return 1;
        r[3] = r[3] + r[9];
        { int a = r[3] + 0; int n = r[3] + 0; r[3] = m.ldr(a); }
        { int a = r[13] + 132; int n = r[13] + 132; m.write32(a, r[3]); }
        r[15] = 183452; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 183876; }
        return 5;
    }
    private static int b2ce44(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 183876; c.step(); if (c.halted || r[15] != 183880 || c.stopReason.length() != 0) return 0;
        r[15] = 183884; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 184212; }
        return 1;
    }
    private static int b2cf94(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 316; int n = r[13] + 316; r[0] = m.ldr(a); }
        { r[14] = 184220; r[15] = 228336; }
        return 2;
    }
    private static int b2cf9c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 184228 + 1784; int n = 184228 + 1784; r[3] = m.ldr(a); }
        r[3] = r[3] + r[9];
        { int a = r[3] + 636; int n = r[3] + 636; r[7] = m.ldr(a); }
        { int a = r[13] + 304; int n = r[13] + 304; r[0] = m.ldr(a); }
        { int a = r[13] + 292; int n = r[13] + 292; r[1] = m.ldr(a); }
        { int a = r[13] + 296; int n = r[13] + 296; r[12] = m.ldr(a); }
        r[0] = r[1] - r[0];
        { int a = r[13] + 124; int n = r[13] + 124; m.write32(a, r[0]); }
        { int a = r[13] + 304; int n = r[13] + 304; r[0] = m.ldr(a); }
        c.sub(r[4], r[7]);
        r[1] = r[11] - r[0];
        r[0] = r[5] - r[6];
        { int a = r[13] + 120; int n = r[13] + 120; m.write32(a, r[0]); }
        r[0] = r[4] - r[6];
        { int a = r[13] + 116; int n = r[13] + 116; m.write32(a, r[0]); }
        r[0] = r[8] - r[12];
        { int a = r[13] + 112; int n = r[13] + 112; m.write32(a, r[0]); }
        r[1] = (r[1] << 8);
        { int a = r[13] + 108; int n = r[13] + 108; m.write32(a, r[1]); }
        r[0] = r[10] - r[12];
        r[1] = (r[0] << 8);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) c.sub(r[5], r[7]);
        r[15] = 184312; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 184448; }
        return 23;
    }
    private static int b2d080(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 292; int n = r[13] + 292; r[12] = m.ldr(a); }
        { int a = r[13] + 304; int n = r[13] + 304; r[0] = m.ldr(a); }
        r[12] = r[12] - r[11];
        r[12] = (r[12] << 8);
        c.sub(r[5], r[7]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) c.sub(r[6], r[7]);
        { int a = r[13] + 104; int n = r[13] + 104; m.write32(a, r[12]); }
        r[2] = r[6] - r[4];
        r[0] = r[0] - r[11];
        r[15] = 184488; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 184616; }
        return 10;
    }
    private static int b2d128(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 304; int n = r[13] + 304; r[3] = m.ldr(a); }
        { int a = r[13] + 292; int n = r[13] + 292; r[12] = m.ldr(a); }
        c.sub(r[4], r[7]);
        r[14] = r[3] - r[12];
        { int a = r[13] + 100; int n = r[13] + 100; m.write32(a, r[14]); }
        { int a = r[13] + 296; int n = r[13] + 296; r[14] = m.ldr(a); }
        r[12] = r[4] - r[5];
        r[14] = r[14] - r[8];
        { int a = r[13] + 96; int n = r[13] + 96; m.write32(a, r[14]); }
        { int a = r[13] + 100; int n = r[13] + 100; r[14] = m.ldr(a); }
        r[3] = r[6] - r[5];
        r[14] = (r[14] << 8);
        { int a = r[13] + 92; int n = r[13] + 92; m.write32(a, r[14]); }
        { int a = r[13] + 96; int n = r[13] + 96; r[14] = m.ldr(a); }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) c.sub(r[6], r[7]);
        r[14] = (r[14] << 8);
        { int a = r[13] + 88; int n = r[13] + 88; m.write32(a, r[14]); }
        r[15] = 184688; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 184808; }
        return 18;
    }
    private static int b2d1e8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 184816 + 1196; int n = 184816 + 1196; r[14] = m.ldr(a); }
        c.sub(r[4], r[7]);
        r[14] = r[14] + r[9];
        r[15] = 184824; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 185220; }
        return 4;
    }
    private static int b2d384(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[5], r[7]);
        r[15] = 185228; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 185636; }
        return 2;
    }
    private static int b2d524(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[14];
        c.sub(r[6], r[7]);
        r[15] = 185648; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 186104; }
        return 3;
    }
    private static int b2d6f8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 186112 + 2444; int n = 186112 + 2444; r[0] = m.ldr(a); }
        r[0] = r[0] + r[9];
        { int a = r[0] - 796; int n = r[0] - 796; r[7] = m.ldr(a); }
        r[0] = r[4];
        r[1] = r[7] * r[10];
        { r[14] = 186128; r[15] = 297144; }
        return 6;
    }
    private static int b2d710(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[0] + 120;
        { int a = r[13] + 60; int n = r[13] + 60; m.write32(a, r[0]); }
        r[0] = r[4];
        r[1] = r[7] * r[11];
        { r[14] = 186148; r[15] = 297144; }
        return 5;
    }
    private static int b2d724(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = 186156 + 2400; int n = 186156 + 2400; r[1] = m.ldr(a); }
        r[1] = r[1] + r[9];
        { int a = r[1] - 732; int n = r[1] - 732; r[4] = m.ldr(a); }
        r[1] = r[7] * r[8];
        r[10] = r[4] - r[0];
        r[0] = r[5];
        { r[14] = 186176; r[15] = 297144; }
        return 7;
    }
    private static int b2d740(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 292; int n = r[13] + 292; r[1] = m.ldr(a); }
        r[8] = r[0] + 120;
        r[0] = r[5];
        r[1] = r[7] * r[1];
        { r[14] = 186196; r[15] = 297144; }
        return 5;
    }
    private static int b2d754(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 296; int n = r[13] + 296; r[12] = m.ldr(a); }
        r[5] = r[4] - r[0];
        r[0] = r[6];
        r[1] = r[7] * r[12];
        { r[14] = 186216; r[15] = 297144; }
        return 5;
    }
    private static int b2d768(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[11] = r[0] + 120;
        { int a = r[13] + 304; int n = r[13] + 304; r[0] = m.ldr(a); }
        r[1] = r[7] * r[0];
        r[0] = r[6];
        { r[14] = 186236; r[15] = 297144; }
        return 5;
    }
    private static int b2d77c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[4] - r[0];
        { int a = r[13] + 4; int n = r[13] + 4; m.write32(a, r[3]); }
        r[3] = r[5];
        r[2] = r[8];
        r[1] = r[10];
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[11]); }
        { int a = r[13] + 60; int n = r[13] + 60; r[0] = m.ldr(a); }
        { r[14] = 186268; r[15] = 181460; }
        return 8;
    }
    private static int b2d794(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 60; int n = r[13] + 60; r[0] = m.ldr(a); }
        { r[14] = 186268; r[15] = 181460; }
        return 2;
    }
    private static int b2d798(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[14] = 186268; r[15] = 181460; }
        return 1;
    }
    private static int b2d79c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 182652; }
        return 1;
    }
    private static int b2da88(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[2], r[1]);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[2] - r[1];
        r[15] = 187024; c.step(); if (c.halted || r[15] != 187028 || c.stopReason.length() != 0) return 2;
        r[15] = 187032; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.state.branchExchange(r[14]);
        return 3;
    }
    private static int b2da98(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[1] = r[1] - r[2];
        r[15] = 187036; c.step(); if (c.halted || r[15] != 187040 || c.stopReason.length() != 0) return 1;
        r[15] = 187044; c.state.branchExchange(r[14]);
        return 2;
    }
    private static int b2daa4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 8; m.write32(a + 0, r[4]); m.write32(a + 4, r[14]); r[13] = b - 8; }
        r[4] = r[0];
        r[0] = 90;
        { r[14] = 187060; r[15] = 226068; }
        return 4;
    }
    private static int b2dab4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[4] - r[0];
        { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[14] = m.read32(a + 4); r[13] = b + 8; }
        { r[15] = 226080; }
        return 3;
    }
    private static int b31f54(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 48; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); m.write32(a + 16, r[4]); m.write32(a + 20, r[5]); m.write32(a + 24, r[6]); m.write32(a + 28, r[7]); m.write32(a + 32, r[8]); m.write32(a + 36, r[10]); m.write32(a + 40, r[11]); m.write32(a + 44, r[14]); r[13] = b - 48; }
        r[13] = r[13] - 32;
        { int a = r[13] + 96; int n = r[13] + 96; r[0] = m.ldr(a); }
        r[10] = r[1];
        r[1] = (r[0] >> 8);
        { int a = r[13] + 88; int n = r[13] + 88; r[0] = m.ldr(a); }
        { int a = r[13] + 92; int n = r[13] + 92; r[7] = m.ldr(a); }
        r[5] = r[0] * r[1];
        { int a = r[13] + 136; int n = r[13] + 136; r[0] = m.ldr(a); }
        { r[14] = 204668; r[15] = 227196; }
        return 10;
    }
}
