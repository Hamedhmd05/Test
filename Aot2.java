package fpmre;

final class Aot2 {
    static int run(ArmInterpreter c, int k) throws Exception {
        int[] r = c.state.r;
        GuestMemory m = c.memory;
        switch (k) {
        case 255900: return b3e79c(c, r, m);
        case 255928: return b3e7b8(c, r, m);
        case 259052: return b3f3ec(c, r, m);
        case 259060: return b3f3f4(c, r, m);
        case 259072: return b3f400(c, r, m);
        case 259096: return b3f418(c, r, m);
        case 259108: return b3f424(c, r, m);
        case 259124: return b3f434(c, r, m);
        case 259132: return b3f43c(c, r, m);
        case 259292: return b3f4dc(c, r, m);
        case 259300: return b3f4e4(c, r, m);
        case 259312: return b3f4f0(c, r, m);
        case 259336: return b3f508(c, r, m);
        case 259348: return b3f514(c, r, m);
        case 259364: return b3f524(c, r, m);
        case 259372: return b3f52c(c, r, m);
        case 259792: return b3f6d0(c, r, m);
        case 259808: return b3f6e0(c, r, m);
        case 259824: return b3f6f0(c, r, m);
        case 259840: return b3f700(c, r, m);
        case 260208: return b3f870(c, r, m);
        case 260244: return b3f894(c, r, m);
        case 260300: return b3f8cc(c, r, m);
        case 260312: return b3f8d8(c, r, m);
        case 260352: return b3f900(c, r, m);
        case 260376: return b3f918(c, r, m);
        case 260432: return b3f950(c, r, m);
        case 260440: return b3f958(c, r, m);
        case 260480: return b3f980(c, r, m);
        case 260488: return b3f988(c, r, m);
        case 260536: return b3f9b8(c, r, m);
        case 260540: return b3f9bc(c, r, m);
        case 260548: return b3f9c4(c, r, m);
        case 260552: return b3f9c8(c, r, m);
        case 260564: return b3f9d4(c, r, m);
        case 261092: return b3fbe4(c, r, m);
        case 264464: return b40910(c, r, m);
        case 265488: return b40d10(c, r, m);
        case 265496: return b40d18(c, r, m);
        case 265512: return b40d28(c, r, m);
        case 265820: { int n = 0; do { n += b40e5c(c, r, m); } while (r[15] == 265820 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 267068: return b4133c(c, r, m);
        case 267132: return b4137c(c, r, m);
        case 267168: return b413a0(c, r, m);
        case 267228: return b413dc(c, r, m);
        case 267236: return b413e4(c, r, m);
        case 267256: { int n = 0; do { n += b413f8(c, r, m); } while (r[15] == 267256 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 267340: return b4144c(c, r, m);
        case 267344: return b41450(c, r, m);
        case 267400: return b41488(c, r, m);
        case 267476: return b414d4(c, r, m);
        case 267512: return b414f8(c, r, m);
        case 267548: return b4151c(c, r, m);
        case 267556: return b41524(c, r, m);
        case 267576: return b41538(c, r, m);
        case 267660: return b4158c(c, r, m);
        case 267688: return b415a8(c, r, m);
        case 267728: return b415d0(c, r, m);
        case 267800: return b41618(c, r, m);
        case 268056: return b41718(c, r, m);
        case 268072: return b41728(c, r, m);
        case 268108: return b4174c(c, r, m);
        case 268244: return b417d4(c, r, m);
        case 268292: return b41804(c, r, m);
        case 268300: { int n = 0; do { n += b4180c(c, r, m); } while (r[15] == 268300 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 268388: return b41864(c, r, m);
        case 268416: return b41880(c, r, m);
        case 268576: return b41920(c, r, m);
        case 268580: return b41924(c, r, m);
        case 268608: return b41940(c, r, m);
        case 268676: return b41984(c, r, m);
        case 268704: return b419a0(c, r, m);
        case 268772: return b419e4(c, r, m);
        case 268800: return b41a00(c, r, m);
        case 268868: return b41a44(c, r, m);
        case 268896: return b41a60(c, r, m);
        case 268980: return b41ab4(c, r, m);
        case 269020: return b41adc(c, r, m);
        case 269064: return b41b08(c, r, m);
        case 269136: return b41b50(c, r, m);
        case 269172: return b41b74(c, r, m);
        case 269200: return b41b90(c, r, m);
        case 269204: { int n = 0; do { n += b41b94(c, r, m); } while (r[15] == 269204 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 269260: return b41bcc(c, r, m);
        case 269356: return b41c2c(c, r, m);
        case 269480: return b41ca8(c, r, m);
        case 269596: return b41d1c(c, r, m);
        case 269692: return b41d7c(c, r, m);
        case 269740: return b41dac(c, r, m);
        case 269752: return b41db8(c, r, m);
        case 269764: return b41dc4(c, r, m);
        case 269796: return b41de4(c, r, m);
        case 269860: return b41e24(c, r, m);
        case 269876: { int n = 0; do { n += b41e34(c, r, m); } while (r[15] == 269876 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 269892: return b41e44(c, r, m);
        case 269896: { int n = 0; do { n += b41e48(c, r, m); } while (r[15] == 269896 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 269936: return b41e70(c, r, m);
        case 272196: { int n = 0; do { n += b42744(c, r, m); } while (r[15] == 272196 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 293736: return b47b68(c, r, m);
        case 294416: return b47e10(c, r, m);
        case 294460: return b47e3c(c, r, m);
        case 294472: return b47e48(c, r, m);
        case 294480: return b47e50(c, r, m);
        case 294488: return b47e58(c, r, m);
        case 294504: return b47e68(c, r, m);
        case 294528: return b47e80(c, r, m);
        case 294532: { int n = 0; do { n += b47e84(c, r, m); } while (r[15] == 294532 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 294552: return b47e98(c, r, m);
        case 296712: { int n = 0; do { n += b48708(c, r, m); } while (r[15] == 296712 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 296780: return b4874c(c, r, m);
        case 296788: { int n = 0; do { n += b48754(c, r, m); } while (r[15] == 296788 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 296832: { int n = 0; do { n += b48780(c, r, m); } while (r[15] == 296832 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 296840: return b48788(c, r, m);
        case 296848: return b48790(c, r, m);
        case 296864: { int n = 0; do { n += b487a0(c, r, m); } while (r[15] == 296864 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 296896: { int n = 0; do { n += b487c0(c, r, m); } while (r[15] == 296896 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 296920: return b487d8(c, r, m);
        case 296928: { int n = 0; do { n += b487e0(c, r, m); } while (r[15] == 296928 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 296964: return b48804(c, r, m);
        case 296976: { int n = 0; do { n += b48810(c, r, m); } while (r[15] == 296976 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 297000: { int n = 0; do { n += b48828(c, r, m); } while (r[15] == 297000 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 297040: { int n = 0; do { n += b48850(c, r, m); } while (r[15] == 297040 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 297144: { int n = 0; do { n += b488b8(c, r, m); } while (r[15] == 297144 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 297168: return b488d0(c, r, m);
        case 297176: return b488d8(c, r, m);
        case 297236: { int n = 0; do { n += b48914(c, r, m); } while (r[15] == 297236 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 297240: return b48918(c, r, m);
        case 297288: return b48948(c, r, m);
        case 297300: return b48954(c, r, m);
        case 297340: { int n = 0; do { n += b4897c(c, r, m); } while (r[15] == 297340 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 308780: return b4b62c(c, r, m);
        case 308844: return b4b66c(c, r, m);
        case 310816: return b4be20(c, r, m);
        case 310880: return b4be60(c, r, m);
        case 312500: return b4c4b4(c, r, m);
        case 312576: return b4c500(c, r, m);
        case 314224: return b4cb70(c, r, m);
        case 314296: return b4cbb8(c, r, m);
        case 314812: return b4cdbc(c, r, m);
        case 314896: return b4ce10(c, r, m);
        case 315524: return b4d084(c, r, m);
        case 315584: return b4d0c0(c, r, m);
        case 315868: return b4d1dc(c, r, m);
        case 315944: return b4d228(c, r, m);
        case 316084: return b4d2b4(c, r, m);
        case 316156: return b4d2fc(c, r, m);
        case 322332: return b4eb1c(c, r, m);
        case 322348: { int n = 0; do { n += b4eb2c(c, r, m); } while (r[15] == 322348 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 322360: return b4eb38(c, r, m);
        case 322388: return b4eb54(c, r, m);
        case 322408: return b4eb68(c, r, m);
        case 322424: { int n = 0; do { n += b4eb78(c, r, m); } while (r[15] == 322424 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 322720: return b4eca0(c, r, m);
        case 322736: { int n = 0; do { n += b4ecb0(c, r, m); } while (r[15] == 322736 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 322748: return b4ecbc(c, r, m);
        case 322780: return b4ecdc(c, r, m);
        case 322836: { int n = 0; do { n += b4ed14(c, r, m); } while (r[15] == 322836 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 322852: { int n = 0; do { n += b4ed24(c, r, m); } while (r[15] == 322852 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 323208: return b4ee88(c, r, m);
        case 323228: return b4ee9c(c, r, m);
        case 323252: { int n = 0; do { n += b4eeb4(c, r, m); } while (r[15] == 323252 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 323412: return b4ef54(c, r, m);
        case 323704: { int n = 0; do { n += b4f078(c, r, m); } while (r[15] == 323704 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 323720: return b4f088(c, r, m);
        case 323728: { int n = 0; do { n += b4f090(c, r, m); } while (r[15] == 323728 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 323824: { int n = 0; do { n += b4f0f0(c, r, m); } while (r[15] == 323824 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        case 323856: { int n = 0; do { n += b4f110(c, r, m); } while (r[15] == 323856 && c.state.thumb() == false && !c.halted && n > 0 && n < 100000); return n; }
        }
        return 0;
    }
    private static int b3e79c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 28; int n = r[4] + 28; r[0] = m.ldr(a); }
        { int a = r[4] + 20; int n = r[4] + 20; r[1] = m.ldr(a); }
        r[3] = r[1] + r[0];
        { int a = r[4] + 16; int n = r[4] + 16; r[0] = m.ldr(a); r[4] = n; }
        { int a = r[4] + 8; int n = r[4] + 8; r[2] = m.ldr(a); }
        r[2] = r[0] + r[2];
        { r[14] = 255928; r[15] = 315868; }
        return 7;
    }
    private static int b3e7b8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 32;
        r[15] = 255936; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); int t = m.read32(a + 4); r[13] = b + 8; c.state.branchExchange(t); }
        return 2;
    }
    private static int b3f3ec(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[5];
        { r[14] = 259060; r[15] = 323704; }
        return 2;
    }
    private static int b3f3f4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[7] = r[0];
        r[0] = r[6];
        { r[14] = 259072; r[15] = 323704; }
        return 3;
    }
    private static int b3f400(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[0];
        r[0] = r[11];
        r[3] = r[7];
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[4]); }
        r[2] = r[4];
        { r[14] = 259096; r[15] = 254616; }
        return 6;
    }
    private static int b3f418(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[8];
        r[0] = r[6];
        { r[14] = 259108; r[15] = 322332; }
        return 3;
    }
    private static int b3f424(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[6] = r[0];
        r[0] = r[5];
        r[1] = r[10];
        { r[14] = 259124; r[15] = 322332; }
        return 4;
    }
    private static int b3f434(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[5] = r[0];
        r[4] = r[4] + 1;
        { int a = r[13] + 18; int n = r[13] + 18; r[0] = (short) m.read16(a); }
        c.sub(r[0], r[4]);
        r[15] = 259144; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 259052; }
        return 5;
    }
    private static int b3f43c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 18; int n = r[13] + 18; r[0] = (short) m.read16(a); }
        c.sub(r[0], r[4]);
        r[15] = 259144; if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 259052; }
        return 3;
    }
    private static int b3f4dc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[5];
        { r[14] = 259300; r[15] = 323704; }
        return 2;
    }
    private static int b3f4e4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[7] = r[0];
        r[0] = r[6];
        { r[14] = 259312; r[15] = 323704; }
        return 3;
    }
    private static int b3f4f0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[0];
        r[0] = r[11];
        r[3] = r[7];
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[4]); }
        r[2] = r[4];
        { r[14] = 259336; r[15] = 254616; }
        return 6;
    }
    private static int b3f508(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[8];
        r[0] = r[6];
        { r[14] = 259348; r[15] = 322720; }
        return 3;
    }
    private static int b3f514(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[6] = r[0];
        r[0] = r[5];
        r[1] = r[10];
        { r[14] = 259364; r[15] = 322720; }
        return 4;
    }
    private static int b3f524(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[5] = r[0];
        r[4] = r[4] - 1;
        { int a = r[13] + 14; int n = r[13] + 14; r[0] = (short) m.read16(a); }
        c.sub(r[0], r[4]);
        r[15] = 259384; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 259292; }
        return 5;
    }
    private static int b3f52c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 14; int n = r[13] + 14; r[0] = (short) m.read16(a); }
        c.sub(r[0], r[4]);
        r[15] = 259384; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 259292; }
        return 3;
    }
    private static int b3f6d0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + 16; int n = r[0] + 16; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = 0;
        r[15] = 259808; c.state.branchExchange(r[14]);
        return 4;
    }
    private static int b3f6e0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + 20; int n = r[0] + 20; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = 0;
        r[15] = 259824; c.state.branchExchange(r[14]);
        return 4;
    }
    private static int b3f6f0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + 24; int n = r[0] + 24; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = 0;
        r[15] = 259840; c.state.branchExchange(r[14]);
        return 4;
    }
    private static int b3f700(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + 28; int n = r[0] + 28; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = 0;
        r[15] = 259856; c.state.branchExchange(r[14]);
        return 4;
    }
    private static int b3f870(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] - 4; int n = r[13] - 4; m.write32(a, r[14]); r[13] = n; }
        { int b = r[13]; int a = b + 4; r[12] = m.read32(a + 0); r[14] = m.read32(a + 4); }
        c.sub(r[2], r[0]);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) c.sub(r[0], r[12]);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) c.sub(r[3], r[1]);
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) c.sub(r[1], r[14]);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[0] = 0;
        if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = 1;
        r[15] = 260240; c.step(); if (c.halted || r[15] != 260244 || c.stopReason.length() != 0) return 8;
        { int b = r[13]; int a = b - 48; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); m.write32(a + 16, r[4]); m.write32(a + 20, r[5]); m.write32(a + 24, r[6]); m.write32(a + 28, r[7]); m.write32(a + 32, r[8]); m.write32(a + 36, r[10]); m.write32(a + 40, r[11]); m.write32(a + 44, r[14]); r[13] = b - 48; }
        r[13] = r[13] - 12;
        r[6] = r[0];
        c.sub(r[6], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[1], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 24; int n = r[13] + 24; r[4] = m.ldr(a); }
        { int a = r[13] + 68; int n = r[13] + 68; r[3] = m.ldr(a); }
        { int a = r[13] + 72; int n = r[13] + 72; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[4], 0);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[3], 0);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[0], 0);
        { int a = r[13] + 64; int n = r[13] + 64; r[12] = m.ldr(a); }
        { int a = r[13] + 60; int n = r[13] + 60; r[14] = m.ldr(a); }
        r[15] = 260300; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 260564; }
        return 22;
    }
    private static int b3f894(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 48; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); m.write32(a + 16, r[4]); m.write32(a + 20, r[5]); m.write32(a + 24, r[6]); m.write32(a + 28, r[7]); m.write32(a + 32, r[8]); m.write32(a + 36, r[10]); m.write32(a + 40, r[11]); m.write32(a + 44, r[14]); r[13] = b - 48; }
        r[13] = r[13] - 12;
        r[6] = r[0];
        c.sub(r[6], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[1], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[13] + 24; int n = r[13] + 24; r[4] = m.ldr(a); }
        { int a = r[13] + 68; int n = r[13] + 68; r[3] = m.ldr(a); }
        { int a = r[13] + 72; int n = r[13] + 72; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[4], 0);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[3], 0);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[0], 0);
        { int a = r[13] + 64; int n = r[13] + 64; r[12] = m.ldr(a); }
        { int a = r[13] + 60; int n = r[13] + 60; r[14] = m.ldr(a); }
        r[15] = 260300; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 260564; }
        return 14;
    }
    private static int b3f8cc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 24; int n = r[13] + 24; r[4] = m.ldr(a); }
        c.sub(r[4], r[3]);
        r[15] = 260312; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 260564; }
        return 3;
    }
    private static int b3f8d8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[6] + 32; int n = r[6] + 32; r[4] = m.ldr(a); }
        r[10] = r[1] + (r[2] << 1);
        r[7] = r[4] + r[14];
        { int a = r[6] + 36; int n = r[6] + 36; r[14] = m.ldr(a); }
        r[11] = r[7] + r[3];
        r[5] = r[14] + r[12];
        r[0] = r[5] + r[0];
        { int a = r[13] + 8; int n = r[13] + 8; m.write32(a, r[0]); }
        { int a = r[13] + 64; int n = r[13] + 64; m.write32(a, r[5]); }
        { r[15] = 260552; }
        return 10;
    }
    private static int b3f900(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 64; int n = r[13] + 64; r[0] = m.ldr(a); }
        r[4] = r[7];
        r[1] = r[5] - r[0];
        { int a = r[13] + 24; int n = r[13] + 24; r[0] = m.ldr(a); }
        r[8] = r[0] * r[1];
        { r[15] = 260540; }
        return 6;
    }
    private static int b3f918(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[6] + 20; int n = r[6] + 20; r[0] = m.ldr(a); }
        { int a = r[6] + 28; int n = r[6] + 28; r[1] = m.ldr(a); }
        { int a = r[6] + 24; int n = r[6] + 24; r[2] = m.ldr(a); }
        r[1] = r[0] + r[1];
        r[3] = r[1] - 1;
        { int a = r[6] + 16; int n = r[6] + 16; r[1] = m.ldr(a); }
        r[2] = r[1] + r[2];
        r[2] = r[2] - 1;
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[2]); m.write32(a + 4, r[3]); }
        r[3] = r[0];
        r[2] = r[1];
        r[1] = r[5];
        r[0] = r[4];
        { r[14] = 260432; r[15] = 260208; }
        return 14;
    }
    private static int b3f950(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        r[15] = 260440; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 260536; }
        return 2;
    }
    private static int b3f958(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[6] + 44; int n = r[6] + 44; r[0] = m.ldr(a); }
        r[1] = r[5];
        r[3] = r[0] - 1;
        { int a = r[6] + 40; int n = r[6] + 40; r[0] = m.ldr(a); }
        r[2] = r[0] - 1;
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[2]); m.write32(a + 4, r[3]); }
        r[3] = 0;
        r[2] = 0;
        r[0] = r[4];
        { r[14] = 260480; r[15] = 260208; }
        return 10;
    }
    private static int b3f980(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        r[15] = 260488; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 260536; }
        return 2;
    }
    private static int b3f988(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[4] - r[7];
        r[0] = r[10] + (r[0] << 1);
        { int a = r[6] + 40; int n = r[6] + 40; r[2] = m.ldr(a); }
        r[0] = r[0] + (r[8] << 1);
        { int a = r[6] + 0; int n = r[6] + 0; r[1] = m.ldr(a); }
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.read16(a); }
        r[2] = r[5] * r[2];
        r[1] = r[1] + (r[4] << 1);
        r[12] = r[0] - 63488;
        r[12] = c.sub(r[12], 31);
        r[1] = r[1] + (r[2] << 1);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[1] + 0; int n = r[1] + 0; m.write16(a, r[0]); }
        r[4] = r[4] + 1;
        c.sub(r[11], r[4]);
        r[15] = 260548; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 260376; }
        return 15;
    }
    private static int b3f9b8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[4] = r[4] + 1;
        c.sub(r[11], r[4]);
        r[15] = 260548; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 260376; }
        return 3;
    }
    private static int b3f9bc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[11], r[4]);
        r[15] = 260548; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 260376; }
        return 2;
    }
    private static int b3f9c4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[5] = r[5] + 1;
        { int a = r[13] + 8; int n = r[13] + 8; r[0] = m.ldr(a); }
        c.sub(r[0], r[5]);
        r[15] = 260564; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 260352; }
        return 4;
    }
    private static int b3f9c8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 8; int n = r[13] + 8; r[0] = m.ldr(a); }
        c.sub(r[0], r[5]);
        r[15] = 260564; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 260352; }
        return 3;
    }
    private static int b3f9d4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[13] = r[13] + 28;
        r[15] = 260572; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); r[11] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 2;
    }
    private static int b3fbe4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 16; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[14]); r[13] = b - 16; }
        r[6] = r[0];
        r[5] = r[2];
        r[4] = r[1];
        c.sub(r[3], 7);
        r[15] = 261112; c.step(); if (c.halted || r[15] != 261116 || c.stopReason.length() != 0) return 5;
        r[15] = 261120; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); int t = m.read32(a + 12); r[13] = b + 16; c.state.branchExchange(t); }
        return 6;
    }
    private static int b40910(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[0] = 0;
        r[15] = 264480; c.state.branchExchange(r[14]);
        return 4;
    }
    private static int b40d10(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], 0);
        r[15] = 265496; if (((c.state.cpsr & 0x40000000) != 0)) c.state.branchExchange(r[14]);
        return 2;
    }
    private static int b40d18(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 8; m.write32(a + 0, r[3]); m.write32(a + 4, r[14]); r[13] = b - 8; }
        { int a = r[0] + 0; int n = r[0] + 0; r[0] = m.ldr(a); }
        r[1] = 1;
        { r[14] = 265512; r[15] = 314224; }
        return 4;
    }
    private static int b40d28(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[0] + 6; int n = r[0] + 6; r[0] = m.read16(a); }
        r[15] = 265520; { int b = r[13]; int a = b + 0; r[3] = m.read32(a + 0); int t = m.read32(a + 4); r[13] = b + 8; c.state.branchExchange(t); }
        return 2;
    }
    private static int b40e5c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[2], r[4]);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[1] = r[6] + (r[4] << 1);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[1] + 0; int n = r[1] + 0; r[1] = m.read16(a); }
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[3] = r[0] + (r[4] << 1);
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) r[4] = r[4] + 1;
        if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { int a = r[3] + 0; int n = r[3] + 0; m.write16(a, r[1]); }
        r[15] = 265848; if ((((c.state.cpsr & 0x40000000) == 0) && (c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) { r[15] = 265820; }
        return 7;
    }
    private static int b4133c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 40; int n = r[13] + 40; r[14] = m.ldr(a); }
        c.sub(r[3], 16777216);
        r[6] = r[7] & r[14];
        { int a = r[13] + 56; int n = r[13] + 56; r[14] = m.ldr(a); }
        { int a = r[13] + 12; int n = r[13] + 12; m.write32(a, r[6]); }
        r[14] = r[14] + (r[5] << 5);
        r[10] = r[14] + (r[6] << 1);
        { int a = r[13] + 88; int n = r[13] + 88; m.write32(a, r[10]); }
        { int a = r[10] + 0; int n = r[10] + 0; r[6] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[14] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[14] | (r[1] << 8);
        r[14] = (r[3] >>> 11);
        r[14] = r[6] * r[14];
        c.sub(r[1], r[14]);
        r[15] = 267132; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 267576; }
        return 16;
    }
    private static int b4137c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[14];
        r[14] = 2048 - r[6];
        r[14] = r[6] + (r[14] >>> 5);
        { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[14]); }
        { int a = r[13] + 108; int n = r[13] + 108; r[10] = m.ldr(a); }
        { int a = r[13] + 24; int n = r[13] + 24; r[14] = m.ldr(a); }
        { int a = r[13] + 16; int n = r[13] + 16; m.write32(a, r[10]); }
        r[15] = 267160; c.step(); if (c.halted || r[15] != 267164 || c.stopReason.length() != 0) return 7;
        r[15] = 267168; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 267228; }
        return 8;
    }
    private static int b413a0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[4], 0);
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[13] + 28; int n = r[13] + 28; r[14] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) == 0)) r[14] = r[4];
        r[14] = r[14] + r[2];
        { int a = r[14] - 1; int n = r[14] - 1; r[14] = m.read8(a); }
        { int a = r[13] + 104; int n = r[13] + 104; r[6] = m.ldr(a); }
        { int a = r[13] + 32; int n = r[13] + 32; r[10] = m.ldr(a); }
        r[15] = 267196; c.step(); if (c.halted || r[15] != 267200 || c.stopReason.length() != 0) return 7;
        { int a = r[13] + 36; int n = r[13] + 36; r[6] = m.ldr(a); }
        r[6] = r[7] & r[6];
        r[15] = 267208; c.step(); if (c.halted || r[15] != 267212 || c.stopReason.length() != 0) return 9;
        { int a = r[13] + 16; int n = r[13] + 16; r[10] = m.ldr(a); }
        r[14] = r[14] + (r[14] << 1);
        r[10] = r[10] + (r[14] << 9);
        { int a = r[13] + 16; int n = r[13] + 16; m.write32(a, r[10]); }
        c.sub(r[5], 7);
        r[15] = 267236; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 267344; }
        return 15;
    }
    private static int b413dc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[5], 7);
        r[15] = 267236; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 267344; }
        return 2;
    }
    private static int b413e4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[5], 4);
        if (((c.state.cpsr & 0x20000000) != 0)) r[14] = 3;
        if (((c.state.cpsr & 0x20000000) == 0)) r[14] = r[5];
        r[5] = r[5] - r[14];
        r[14] = 1;
        { int a = r[13] + 16; int n = r[13] + 16; r[10] = m.ldr(a); }
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[6] = m.read8(a); r[12] = n; }
        r[11] = r[10] + (r[14] << 1);
        { int a = r[11] + 0; int n = r[11] + 0; r[10] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[6] | (r[1] << 8);
        r[6] = (r[3] >>> 11);
        r[6] = r[10] * r[6];
        r[14] = (r[14] << 1);
        c.sub(r[1], r[6]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[3] = r[3] - r[6];
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = r[10] + (r[6] >>> 5);
        if (((c.state.cpsr & 0x20000000) != 0)) r[6] = r[10] - (r[10] >>> 5);
        r[15] = 267324; c.step(); if (c.halted || r[15] != 267328 || c.stopReason.length() != 0) return 22;
        c.sub(r[14], 256);
        { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[6]); }
        r[15] = 267340; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 267256; }
        return 25;
    }
    private static int b413f8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 16; int n = r[13] + 16; r[10] = m.ldr(a); }
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[6] = m.read8(a); r[12] = n; }
        r[11] = r[10] + (r[14] << 1);
        { int a = r[11] + 0; int n = r[11] + 0; r[10] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[6] | (r[1] << 8);
        r[6] = (r[3] >>> 11);
        r[6] = r[10] * r[6];
        r[14] = (r[14] << 1);
        c.sub(r[1], r[6]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[3] = r[3] - r[6];
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = r[10] + (r[6] >>> 5);
        if (((c.state.cpsr & 0x20000000) != 0)) r[6] = r[10] - (r[10] >>> 5);
        r[15] = 267324; c.step(); if (c.halted || r[15] != 267328 || c.stopReason.length() != 0) return 17;
        c.sub(r[14], 256);
        { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[6]); }
        r[15] = 267340; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 267256; }
        return 20;
    }
    private static int b4144c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 267556; }
        return 1;
    }
    private static int b41450(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[4], r[8]);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 28; int n = r[13] + 28; r[14] = m.ldr(a); }
        r[6] = r[4] - r[8];
        if (((c.state.cpsr & 0x20000000) != 0)) r[14] = 0;
        r[14] = r[6] + r[14];
        { int a = r[0] + 20; int n = r[0] + 20; r[6] = m.ldr(a); }
        c.sub(r[5], 10);
        { int a = r[6] + (r[14] << 0); int n = r[6] + (r[14] << 0); r[10] = m.read8(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[14] = 3;
        if (((c.state.cpsr & 0x20000000) != 0)) r[14] = 6;
        r[5] = r[5] - r[14];
        r[14] = 1;
        r[6] = 256;
        { int a = r[13] + 8; int n = r[13] + 8; m.write32(a, r[10]); }
        { int a = r[13] + 8; int n = r[13] + 8; r[10] = m.ldr(a); }
        c.sub(r[3], 16777216);
        r[10] = (r[10] << 1);
        { int a = r[13] + 8; int n = r[13] + 8; m.write32(a, r[10]); }
        r[11] = r[10] & r[6];
        { int a = r[13] + 16; int n = r[13] + 16; r[10] = m.ldr(a); }
        { int a = r[13] + 4; int n = r[13] + 4; m.write32(a, r[11]); }
        r[10] = r[10] + (r[6] << 1);
        r[10] = r[10] + (r[11] << 1);
        r[11] = r[10] + (r[14] << 1);
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[11]); }
        { int a = r[11] + 0; int n = r[11] + 0; r[11] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[10] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[10] | (r[1] << 8);
        r[10] = (r[3] >>> 11);
        r[10] = r[11] * r[10];
        c.sub(r[1], r[10]);
        r[15] = 267476; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 267512; }
        return 33;
    }
    private static int b41488(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 8; int n = r[13] + 8; r[10] = m.ldr(a); }
        c.sub(r[3], 16777216);
        r[10] = (r[10] << 1);
        { int a = r[13] + 8; int n = r[13] + 8; m.write32(a, r[10]); }
        r[11] = r[10] & r[6];
        { int a = r[13] + 16; int n = r[13] + 16; r[10] = m.ldr(a); }
        { int a = r[13] + 4; int n = r[13] + 4; m.write32(a, r[11]); }
        r[10] = r[10] + (r[6] << 1);
        r[10] = r[10] + (r[11] << 1);
        r[11] = r[10] + (r[14] << 1);
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[11]); }
        { int a = r[11] + 0; int n = r[11] + 0; r[11] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[10] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[10] | (r[1] << 8);
        r[10] = (r[3] >>> 11);
        r[10] = r[11] * r[10];
        c.sub(r[1], r[10]);
        r[15] = 267476; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 267512; }
        return 19;
    }
    private static int b414d4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[10];
        r[10] = 2048 - r[11];
        r[10] = r[11] + (r[10] >>> 5);
        { int a = r[13] + 0; int n = r[13] + 0; r[11] = m.ldr(a); }
        r[14] = (r[14] << 1);
        { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[10]); }
        { int a = r[13] + 4; int n = r[13] + 4; r[11] = m.ldr(a); }
        r[6] = r[6] & ~r[11];
        { r[15] = 267548; }
        return 9;
    }
    private static int b414f8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[3] - r[10];
        r[1] = r[1] - r[10];
        r[10] = r[11] - (r[11] >>> 5);
        { int a = r[13] + 0; int n = r[13] + 0; r[11] = m.ldr(a); }
        r[14] = (r[14] << 1);
        { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[10]); }
        { int a = r[13] + 4; int n = r[13] + 4; r[11] = m.ldr(a); }
        r[14] = r[14] + 1;
        r[6] = r[6] & r[11];
        c.sub(r[14], 256);
        r[15] = 267556; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 267400; }
        return 11;
    }
    private static int b4151c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[14], 256);
        r[15] = 267556; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 267400; }
        return 2;
    }
    private static int b41524(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[6] = r[4];
        { int a = r[2] + (r[6] << 0); int n = r[2] + (r[6] << 0); m.write8(a, r[14]); }
        r[4] = r[4] + 1;
        r[7] = r[7] + 1;
        { r[15] = 269936; }
        return 5;
    }
    private static int b41538(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[3] - r[14];
        r[1] = r[1] - r[14];
        r[14] = r[6] - (r[6] >>> 5);
        { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[14]); }
        { int a = r[13] + 56; int n = r[13] + 56; r[14] = m.ldr(a); }
        c.sub(r[3], 16777216);
        r[10] = r[14] + (r[5] << 1);
        r[11] = r[10] + 384;
        { int a = r[11] + 0; int n = r[11] + 0; r[6] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[14] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[14] | (r[1] << 8);
        r[14] = (r[3] >>> 11);
        r[14] = r[6] * r[14];
        c.sub(r[1], r[14]);
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = 2048 - r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[6] + (r[3] >>> 5);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[3]); }
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 100; int n = r[13] + 100; r[6] = m.ldr(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[5] = r[5] + 12;
        r[15] = 267660; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 268072; }
        return 21;
    }
    private static int b4158c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[3] - r[14];
        r[1] = r[1] - r[14];
        r[14] = r[6] - (r[6] >>> 5);
        { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[14]); }
        { int a = r[13] + 24; int n = r[13] + 24; r[14] = m.ldr(a); }
        r[15] = 267680; c.step(); if (c.halted || r[15] != 267684 || c.stopReason.length() != 0) return 5;
        r[15] = 267688; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 269784; }
        return 6;
    }
    private static int b415a8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[11] = r[10] + 408;
        { int a = r[11] + 0; int n = r[11] + 0; r[6] = m.read16(a); }
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[14] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[14] | (r[1] << 8);
        r[14] = (r[3] >>> 11);
        r[14] = r[6] * r[14];
        c.sub(r[1], r[14]);
        r[15] = 267728; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 267864; }
        return 10;
    }
    private static int b415d0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = 2048 - r[6];
        r[3] = r[6] + (r[3] >>> 5);
        { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[3]); }
        { int a = r[13] + 88; int n = r[13] + 88; r[10] = m.ldr(a); }
        c.sub(r[14], 16777216);
        r[10] = r[10] + 480;
        { int a = r[10] + 0; int n = r[10] + 0; r[6] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[3] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[14] = (r[14] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[3] | (r[1] << 8);
        r[3] = (r[14] >>> 11);
        r[3] = r[6] * r[3];
        c.sub(r[1], r[3]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[14] = r[14] - r[3];
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - r[3];
        if (((c.state.cpsr & 0x20000000) != 0)) r[3] = r[6] - (r[6] >>> 5);
        if (((c.state.cpsr & 0x20000000) != 0)) { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[3]); }
        r[15] = 267800; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 268056; }
        return 18;
    }
    private static int b41618(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[14] = 2048 - r[6];
        r[14] = r[6] + (r[14] >>> 5);
        { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[14]); }
        c.sub(r[4], r[8]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[14] = 0;
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 28; int n = r[13] + 28; r[14] = m.ldr(a); }
        r[6] = r[4] - r[8];
        r[14] = r[6] + r[14];
        { int a = r[2] + (r[14] << 0); int n = r[2] + (r[14] << 0); r[14] = m.read8(a); }
        c.sub(r[5], 7);
        if (((c.state.cpsr & 0x20000000) != 0)) r[5] = 11;
        { int a = r[2] + (r[4] << 0); int n = r[2] + (r[4] << 0); m.write8(a, r[14]); }
        r[4] = r[4] + 1;
        if (((c.state.cpsr & 0x20000000) == 0)) r[5] = 9;
        r[7] = r[7] + 1;
        { r[15] = 269936; }
        return 16;
    }
    private static int b41718(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[5], 7);
        { int a = r[13] + 96; int n = r[13] + 96; r[6] = m.ldr(a); }
        if (((c.state.cpsr & 0x20000000) != 0)) r[5] = 11;
        if (((c.state.cpsr & 0x20000000) == 0)) r[5] = 8;
        { int a = r[6] + 0; int n = r[6] + 0; r[10] = m.read16(a); }
        c.sub(r[14], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[3] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[14] = (r[14] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[3] | (r[1] << 8);
        r[3] = (r[14] >>> 11);
        r[3] = r[10] * r[3];
        c.sub(r[1], r[3]);
        r[15] = 268108; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 268144; }
        return 13;
    }
    private static int b41728(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[6] + 0; int n = r[6] + 0; r[10] = m.read16(a); }
        c.sub(r[14], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[3] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[14] = (r[14] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[3] | (r[1] << 8);
        r[3] = (r[14] >>> 11);
        r[3] = r[10] * r[3];
        c.sub(r[1], r[3]);
        r[15] = 268108; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 268144; }
        return 9;
    }
    private static int b4174c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[14] = 2048 - r[10];
        r[14] = r[10] + (r[14] >>> 5);
        { int a = r[6] + 0; int n = r[6] + 0; m.write16(a, r[14]); }
        { int a = r[13] + 12; int n = r[13] + 12; r[14] = m.ldr(a); }
        r[14] = r[6] + (r[14] << 4);
        r[6] = r[14] + 4;
        { int a = r[13] + 0; int n = r[13] + 0; m.write32(a, r[6]); }
        r[14] = 0;
        { r[15] = 268244; }
        return 9;
    }
    private static int b417d4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[6] = 8;
        { int a = r[13] + 4; int n = r[13] + 4; m.write32(a, r[14]); }
        { r[15] = 268292; }
        return 3;
    }
    private static int b41804(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[14] = 1;
        { int a = r[13] + 8; int n = r[13] + 8; m.write32(a, r[6]); }
        { int a = r[13] + 0; int n = r[13] + 0; r[6] = m.ldr(a); }
        c.sub(r[3], 16777216);
        r[11] = r[6] + (r[14] << 1);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[6] = m.read8(a); r[12] = n; }
        { int a = r[11] + 0; int n = r[11] + 0; r[10] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[6] | (r[1] << 8);
        r[6] = (r[3] >>> 11);
        r[6] = r[10] * r[6];
        r[14] = (r[14] << 1);
        c.sub(r[1], r[6]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[3] = r[3] - r[6];
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = r[10] + (r[6] >>> 5);
        if (((c.state.cpsr & 0x20000000) != 0)) r[6] = r[10] - (r[10] >>> 5);
        { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[6]); }
        { int a = r[13] + 8; int n = r[13] + 8; r[6] = m.ldr(a); }
        r[15] = 268376; c.step(); if (c.halted || r[15] != 268380 || c.stopReason.length() != 0) return 21;
        c.sub(r[14], r[6]);
        r[15] = 268388; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 268300; }
        return 23;
    }
    private static int b4180c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 0; int n = r[13] + 0; r[6] = m.ldr(a); }
        c.sub(r[3], 16777216);
        r[11] = r[6] + (r[14] << 1);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[6] = m.read8(a); r[12] = n; }
        { int a = r[11] + 0; int n = r[11] + 0; r[10] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[6] | (r[1] << 8);
        r[6] = (r[3] >>> 11);
        r[6] = r[10] * r[6];
        r[14] = (r[14] << 1);
        c.sub(r[1], r[6]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[3] = r[3] - r[6];
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = r[10] + (r[6] >>> 5);
        if (((c.state.cpsr & 0x20000000) != 0)) r[6] = r[10] - (r[10] >>> 5);
        { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[6]); }
        { int a = r[13] + 8; int n = r[13] + 8; r[6] = m.ldr(a); }
        r[15] = 268376; c.step(); if (c.halted || r[15] != 268380 || c.stopReason.length() != 0) return 19;
        c.sub(r[14], r[6]);
        r[15] = 268388; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 268300; }
        return 21;
    }
    private static int b41864(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 8; int n = r[13] + 8; r[6] = m.ldr(a); }
        c.sub(r[5], 12);
        r[14] = r[14] - r[6];
        { int a = r[13] + 4; int n = r[13] + 4; r[6] = m.ldr(a); }
        r[14] = r[14] + r[6];
        { int a = r[13] + 20; int n = r[13] + 20; m.write32(a, r[14]); }
        r[15] = 268416; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 269764; }
        return 7;
    }
    private static int b41880(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 20; int n = r[13] + 20; r[14] = m.ldr(a); }
        { int a = r[13] + 56; int n = r[13] + 56; r[10] = m.ldr(a); }
        c.sub(r[14], 4);
        if (((c.state.cpsr & 0x20000000) != 0)) r[14] = 3;
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 20; int n = r[13] + 20; r[14] = m.ldr(a); }
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[6] = m.read8(a); r[12] = n; }
        r[14] = r[10] + (r[14] << 7);
        r[14] = r[14] + 864;
        { int a = r[14] + 2; int n = r[14] + 2; r[10] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[6] | (r[1] << 8);
        r[6] = (r[3] >>> 11);
        r[6] = r[10] * r[6];
        c.sub(r[1], r[6]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[3] = r[3] - r[6];
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = r[10] + (r[6] >>> 5);
        if (((c.state.cpsr & 0x20000000) != 0)) r[6] = r[10] - (r[10] >>> 5);
        if (((c.state.cpsr & 0x20000000) != 0)) r[11] = 3;
        if (((c.state.cpsr & 0x20000000) == 0)) r[11] = 2;
        r[10] = r[14] + (r[11] << 1);
        { int a = r[14] + 2; int n = r[14] + 2; m.write16(a, r[6]); }
        { int a = r[13] + 84; int n = r[13] + 84; m.write32(a, r[10]); }
        { int a = r[10] + 0; int n = r[10] + 0; r[10] = m.read16(a); }
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[6] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[6] | (r[1] << 8);
        r[6] = (r[3] >>> 11);
        r[6] = r[10] * r[6];
        c.sub(r[1], r[6]);
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = r[10] + (r[6] >>> 5);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 84; int n = r[13] + 84; r[10] = m.ldr(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[11] = (r[11] << 1);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[6]); }
        r[15] = 268576; return 40;
    }
    private static int b41920(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 268580; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 268608; }
        return 1;
    }
    private static int b41924(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[3] - r[6];
        r[1] = r[1] - r[6];
        r[6] = r[10] - (r[10] >>> 5);
        { int a = r[13] + 84; int n = r[13] + 84; r[10] = m.ldr(a); }
        { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[6]); }
        r[6] = (r[11] << 1);
        r[11] = r[6] + 1;
        r[10] = r[14] + (r[11] << 1);
        { int a = r[13] + 80; int n = r[13] + 80; m.write32(a, r[10]); }
        { int a = r[10] + 0; int n = r[10] + 0; r[10] = m.read16(a); }
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[6] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[6] | (r[1] << 8);
        r[6] = (r[3] >>> 11);
        r[6] = r[10] * r[6];
        c.sub(r[1], r[6]);
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = r[10] + (r[6] >>> 5);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 80; int n = r[13] + 80; r[10] = m.ldr(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[11] = (r[11] << 1);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[6]); }
        r[15] = 268676; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 268704; }
        return 24;
    }
    private static int b41940(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[10] = r[14] + (r[11] << 1);
        { int a = r[13] + 80; int n = r[13] + 80; m.write32(a, r[10]); }
        { int a = r[10] + 0; int n = r[10] + 0; r[10] = m.read16(a); }
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[6] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[6] | (r[1] << 8);
        r[6] = (r[3] >>> 11);
        r[6] = r[10] * r[6];
        c.sub(r[1], r[6]);
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = r[10] + (r[6] >>> 5);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 80; int n = r[13] + 80; r[10] = m.ldr(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[11] = (r[11] << 1);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[6]); }
        r[15] = 268676; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 268704; }
        return 17;
    }
    private static int b41984(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[3] - r[6];
        r[1] = r[1] - r[6];
        r[6] = r[10] - (r[10] >>> 5);
        { int a = r[13] + 80; int n = r[13] + 80; r[10] = m.ldr(a); }
        { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[6]); }
        r[6] = (r[11] << 1);
        r[11] = r[6] + 1;
        r[10] = r[14] + (r[11] << 1);
        { int a = r[13] + 76; int n = r[13] + 76; m.write32(a, r[10]); }
        { int a = r[10] + 0; int n = r[10] + 0; r[10] = m.read16(a); }
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[6] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[6] | (r[1] << 8);
        r[6] = (r[3] >>> 11);
        r[6] = r[10] * r[6];
        c.sub(r[1], r[6]);
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = r[10] + (r[6] >>> 5);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 76; int n = r[13] + 76; r[10] = m.ldr(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[11] = (r[11] << 1);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[6]); }
        r[15] = 268772; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 268800; }
        return 24;
    }
    private static int b419a0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[10] = r[14] + (r[11] << 1);
        { int a = r[13] + 76; int n = r[13] + 76; m.write32(a, r[10]); }
        { int a = r[10] + 0; int n = r[10] + 0; r[10] = m.read16(a); }
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[6] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[6] | (r[1] << 8);
        r[6] = (r[3] >>> 11);
        r[6] = r[10] * r[6];
        c.sub(r[1], r[6]);
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = r[10] + (r[6] >>> 5);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 76; int n = r[13] + 76; r[10] = m.ldr(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[11] = (r[11] << 1);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[6]); }
        r[15] = 268772; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 268800; }
        return 17;
    }
    private static int b419e4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[3] - r[6];
        r[1] = r[1] - r[6];
        r[6] = r[10] - (r[10] >>> 5);
        { int a = r[13] + 76; int n = r[13] + 76; r[10] = m.ldr(a); }
        { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[6]); }
        r[6] = (r[11] << 1);
        r[11] = r[6] + 1;
        r[10] = r[14] + (r[11] << 1);
        { int a = r[13] + 72; int n = r[13] + 72; m.write32(a, r[10]); }
        { int a = r[10] + 0; int n = r[10] + 0; r[10] = m.read16(a); }
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[6] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[6] | (r[1] << 8);
        r[6] = (r[3] >>> 11);
        r[6] = r[10] * r[6];
        c.sub(r[1], r[6]);
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = r[10] + (r[6] >>> 5);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 72; int n = r[13] + 72; r[10] = m.ldr(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[6]); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = (r[11] << 1);
        r[15] = 268868; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 268896; }
        return 24;
    }
    private static int b41a00(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[10] = r[14] + (r[11] << 1);
        { int a = r[13] + 72; int n = r[13] + 72; m.write32(a, r[10]); }
        { int a = r[10] + 0; int n = r[10] + 0; r[10] = m.read16(a); }
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[6] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[6] | (r[1] << 8);
        r[6] = (r[3] >>> 11);
        r[6] = r[10] * r[6];
        c.sub(r[1], r[6]);
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = r[10] + (r[6] >>> 5);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 72; int n = r[13] + 72; r[10] = m.ldr(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[6]); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = (r[11] << 1);
        r[15] = 268868; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 268896; }
        return 17;
    }
    private static int b41a44(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[3] - r[6];
        r[1] = r[1] - r[6];
        r[6] = r[10] - (r[10] >>> 5);
        { int a = r[13] + 72; int n = r[13] + 72; r[10] = m.ldr(a); }
        { int a = r[10] + 0; int n = r[10] + 0; m.write16(a, r[6]); }
        r[6] = (r[11] << 1);
        r[6] = r[6] + 1;
        r[11] = r[14] + (r[6] << 1);
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[14] = m.read8(a); r[12] = n; }
        { int a = r[11] + 0; int n = r[11] + 0; r[10] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[14] | (r[1] << 8);
        r[14] = (r[3] >>> 11);
        r[14] = r[10] * r[14];
        c.sub(r[1], r[14]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[3] = r[3] - r[14];
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - r[14];
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[14];
        if (((c.state.cpsr & 0x20000000) == 0)) r[14] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[14] = r[10] + (r[14] >>> 5);
        if (((c.state.cpsr & 0x20000000) != 0)) r[14] = r[10] - (r[10] >>> 5);
        { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[14]); }
        r[14] = (r[6] << 1);
        r[15] = 268964; c.step(); if (c.halted || r[15] != 268968 || c.stopReason.length() != 0) return 24;
        r[14] = r[14] - 64;
        c.sub(r[14], 4);
        r[15] = 268980; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 269692; }
        return 27;
    }
    private static int b41a60(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[11] = r[14] + (r[6] << 1);
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[14] = m.read8(a); r[12] = n; }
        { int a = r[11] + 0; int n = r[11] + 0; r[10] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[14] | (r[1] << 8);
        r[14] = (r[3] >>> 11);
        r[14] = r[10] * r[14];
        c.sub(r[1], r[14]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[3] = r[3] - r[14];
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - r[14];
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[14];
        if (((c.state.cpsr & 0x20000000) == 0)) r[14] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[14] = r[10] + (r[14] >>> 5);
        if (((c.state.cpsr & 0x20000000) != 0)) r[14] = r[10] - (r[10] >>> 5);
        { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[14]); }
        r[14] = (r[6] << 1);
        r[15] = 268964; c.step(); if (c.halted || r[15] != 268968 || c.stopReason.length() != 0) return 17;
        r[14] = r[14] - 64;
        c.sub(r[14], 4);
        r[15] = 268980; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 269692; }
        return 20;
    }
    private static int b41ab4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[10] = ~0;
        r[10] = r[10] + (r[14] >>> 1);
        r[6] = r[14];
        r[14] = r[14] & 1;
        { int a = r[13] + 8; int n = r[13] + 8; m.write32(a, r[10]); }
        r[10] = r[14] | 2;
        c.sub(r[6], 14);
        if (((c.state.cpsr & 0x20000000) != 0)) { int a = r[13] + 8; int n = r[13] + 8; r[14] = m.ldr(a); }
        if (((c.state.cpsr & 0x20000000) != 0)) r[14] = r[14] - 4;
        r[15] = 269020; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 269204; }
        return 10;
    }
    private static int b41adc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 8; int n = r[13] + 8; r[14] = m.ldr(a); }
        r[15] = 269024; c.step(); if (c.halted || r[15] != 269028 || c.stopReason.length() != 0) return 1;
        { int a = r[13] + 56; int n = r[13] + 56; r[10] = m.ldr(a); }
        r[10] = r[10] + (r[14] << 1);
        r[10] = r[10] + 1376;
        r[6] = r[10] - (r[6] << 1);
        r[10] = r[6] - 2;
        { int a = r[13] + 16; int n = r[13] + 16; m.write32(a, r[10]); }
        r[10] = 1;
        { int a = r[13] + 4; int n = r[13] + 4; m.write32(a, r[10]); }
        r[6] = 1;
        { int a = r[13] + 16; int n = r[13] + 16; r[10] = m.ldr(a); }
        c.sub(r[3], 16777216);
        r[11] = r[10] + (r[6] << 1);
        { int a = r[13] + 68; int n = r[13] + 68; m.write32(a, r[11]); }
        { int a = r[11] + 0; int n = r[11] + 0; r[11] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[10] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[10] | (r[1] << 8);
        r[10] = (r[3] >>> 11);
        r[10] = r[11] * r[10];
        c.sub(r[1], r[10]);
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[10] = 2048 - r[11];
        if (((c.state.cpsr & 0x20000000) == 0)) r[10] = r[11] + (r[10] >>> 5);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 68; int n = r[13] + 68; r[11] = m.ldr(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = (r[6] << 1);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[10]); }
        r[15] = 269136; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 269172; }
        return 28;
    }
    private static int b41b08(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 16; int n = r[13] + 16; r[10] = m.ldr(a); }
        c.sub(r[3], 16777216);
        r[11] = r[10] + (r[6] << 1);
        { int a = r[13] + 68; int n = r[13] + 68; m.write32(a, r[11]); }
        { int a = r[11] + 0; int n = r[11] + 0; r[11] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[10] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[10] | (r[1] << 8);
        r[10] = (r[3] >>> 11);
        r[10] = r[11] * r[10];
        c.sub(r[1], r[10]);
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[10] = 2048 - r[11];
        if (((c.state.cpsr & 0x20000000) == 0)) r[10] = r[11] + (r[10] >>> 5);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 68; int n = r[13] + 68; r[11] = m.ldr(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = (r[6] << 1);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[10]); }
        r[15] = 269136; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 269172; }
        return 18;
    }
    private static int b41b50(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[3] - r[10];
        r[1] = r[1] - r[10];
        r[10] = r[11] - (r[11] >>> 5);
        { int a = r[13] + 68; int n = r[13] + 68; r[11] = m.ldr(a); }
        r[6] = (r[6] << 1);
        { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[10]); }
        { int a = r[13] + 4; int n = r[13] + 4; r[10] = m.ldr(a); }
        r[6] = r[6] + 1;
        r[14] = r[14] | r[10];
        { int a = r[13] + 4; int n = r[13] + 4; r[10] = m.ldr(a); }
        r[10] = (r[10] << 1);
        { int a = r[13] + 4; int n = r[13] + 4; m.write32(a, r[10]); }
        { int a = r[13] + 8; int n = r[13] + 8; r[10] = m.ldr(a); }
        r[10] = c.sub(r[10], 1);
        { int a = r[13] + 8; int n = r[13] + 8; m.write32(a, r[10]); }
        r[15] = 269200; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 269064; }
        return 16;
    }
    private static int b41b74(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 4; int n = r[13] + 4; r[10] = m.ldr(a); }
        r[10] = (r[10] << 1);
        { int a = r[13] + 4; int n = r[13] + 4; m.write32(a, r[10]); }
        { int a = r[13] + 8; int n = r[13] + 8; r[10] = m.ldr(a); }
        r[10] = c.sub(r[10], 1);
        { int a = r[13] + 8; int n = r[13] + 8; m.write32(a, r[10]); }
        r[15] = 269200; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 269064; }
        return 7;
    }
    private static int b41b90(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 269692; }
        return 1;
    }
    private static int b41b94(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[6] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        r[3] = (r[3] >>> 1);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[6] | (r[1] << 8);
        r[6] = r[1] - r[3];
        r[1] = (r[6] >>> 31);
        r[1] = 0 - r[1];
        r[10] = r[1] + (r[10] << 1);
        r[1] = r[3] & r[1];
        r[1] = r[1] + r[6];
        r[10] = r[10] + 1;
        r[14] = c.sub(r[14], 1);
        r[15] = 269260; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 269204; }
        return 14;
    }
    private static int b41bcc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 92; int n = r[13] + 92; r[6] = m.ldr(a); }
        r[14] = (r[10] << 4);
        c.sub(r[3], 16777216);
        { int a = r[6] + 2; int n = r[6] + 2; r[11] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[10] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[10] | (r[1] << 8);
        r[10] = (r[3] >>> 11);
        r[10] = r[11] * r[10];
        c.sub(r[1], r[10]);
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[10] = 2048 - r[11];
        if (((c.state.cpsr & 0x20000000) == 0)) r[10] = r[11] + (r[10] >>> 5);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[6] + 2; int n = r[6] + 2; m.write16(a, r[10]); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[10] = 2;
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 4; int n = r[13] + 4; m.write32(a, r[10]); }
        r[15] = 269328; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 269356; }
        return 17;
    }
    private static int b41c2c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 4; int n = r[13] + 4; r[10] = m.ldr(a); }
        c.sub(r[3], 16777216);
        r[11] = r[6] + (r[10] << 1);
        { int a = r[13] + 64; int n = r[13] + 64; m.write32(a, r[11]); }
        { int a = r[11] + 0; int n = r[11] + 0; r[11] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[10] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[10] | (r[1] << 8);
        r[10] = (r[3] >>> 11);
        r[10] = r[11] * r[10];
        c.sub(r[1], r[10]);
        r[15] = 269404; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 269440; }
        return 12;
    }
    private static int b41ca8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 4; int n = r[13] + 4; r[10] = m.ldr(a); }
        c.sub(r[3], 16777216);
        r[11] = r[6] + (r[10] << 1);
        { int a = r[13] + 60; int n = r[13] + 60; m.write32(a, r[11]); }
        { int a = r[11] + 0; int n = r[11] + 0; r[11] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[10] = m.read8(a); r[12] = n; }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[10] | (r[1] << 8);
        r[10] = (r[3] >>> 11);
        r[10] = r[11] * r[10];
        c.sub(r[1], r[10]);
        r[15] = 269528; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 269560; }
        return 12;
    }
    private static int b41d1c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[11] = r[6] + (r[10] << 1);
        c.sub(r[3], 16777216);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12]; int n = r[12] + 1; r[6] = m.read8(a); r[12] = n; }
        { int a = r[11] + 0; int n = r[11] + 0; r[10] = m.read16(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = (r[3] << 8);
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[6] | (r[1] << 8);
        r[6] = (r[3] >>> 11);
        r[6] = r[10] * r[6];
        c.sub(r[1], r[6]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[3] = r[3] - r[6];
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[3] = r[6];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = 2048 - r[10];
        if (((c.state.cpsr & 0x20000000) == 0)) r[6] = r[10] + (r[6] >>> 5);
        if (((c.state.cpsr & 0x20000000) != 0)) r[6] = r[10] - (r[10] >>> 5);
        if (((c.state.cpsr & 0x20000000) != 0)) r[14] = r[14] | 8;
        c.add(r[14], 1);
        { int a = r[11] + 0; int n = r[11] + 0; m.write16(a, r[6]); }
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[13] + 20; int n = r[13] + 20; r[14] = m.ldr(a); }
        if (((c.state.cpsr & 0x40000000) != 0)) r[5] = r[5] - 12;
        if (((c.state.cpsr & 0x40000000) != 0)) r[6] = r[14] + 256;
        if (((c.state.cpsr & 0x40000000) != 0)) r[6] = r[6] + 18;
        if (((c.state.cpsr & 0x40000000) != 0)) { int a = r[13] + 20; int n = r[13] + 20; m.write32(a, r[6]); }
        r[15] = 269692; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 269956; }
        return 24;
    }
    private static int b41d7c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 48; int n = r[13] + 48; r[6] = m.ldr(a); }
        { int a = r[13] + 44; int n = r[13] + 44; m.write32(a, r[6]); }
        { int a = r[13] + 52; int n = r[13] + 52; r[6] = m.ldr(a); }
        { int a = r[13] + 52; int n = r[13] + 52; m.write32(a, r[8]); }
        { int a = r[13] + 48; int n = r[13] + 48; m.write32(a, r[6]); }
        { int a = r[13] + 24; int n = r[13] + 24; r[6] = m.ldr(a); }
        r[8] = r[14] + 1;
        c.sub(r[6], 0);
        r[15] = 269728; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 269740; }
        return 9;
    }
    private static int b41dac(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 24; int n = r[13] + 24; r[6] = m.ldr(a); }
        c.sub(r[14], r[6]);
        r[15] = 269752; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 269784; }
        return 3;
    }
    private static int b41db8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[5], 19);
        if (((c.state.cpsr & 0x20000000) != 0)) r[5] = 10;
        if (((c.state.cpsr & 0x20000000) == 0)) r[5] = 7;
        { int a = r[13] + 20; int n = r[13] + 20; r[14] = m.ldr(a); }
        r[6] = r[14] + 2;
        { int a = r[13] + 116; int n = r[13] + 116; r[14] = m.ldr(a); }
        c.sub(r[14], r[4]);
        r[15] = 269784; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 269796; }
        return 8;
    }
    private static int b41dc4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 20; int n = r[13] + 20; r[14] = m.ldr(a); }
        r[6] = r[14] + 2;
        { int a = r[13] + 116; int n = r[13] + 116; r[14] = m.ldr(a); }
        c.sub(r[14], r[4]);
        r[15] = 269784; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 269796; }
        return 5;
    }
    private static int b41de4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 116; int n = r[13] + 116; r[14] = m.ldr(a); }
        r[11] = r[4] - r[8];
        r[14] = r[14] - r[4];
        c.sub(r[14], r[6]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[14] = r[6];
        c.sub(r[4], r[8]);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 28; int n = r[13] + 28; r[10] = m.ldr(a); }
        r[6] = r[6] - r[14];
        if (((c.state.cpsr & 0x20000000) != 0)) r[10] = 0;
        r[10] = r[11] + r[10];
        { int a = r[13] + 28; int n = r[13] + 28; r[11] = m.ldr(a); }
        { int a = r[13] + 20; int n = r[13] + 20; m.write32(a, r[6]); }
        r[6] = r[10] + r[14];
        c.sub(r[6], r[11]);
        r[7] = r[7] + r[14];
        r[15] = 269860; if (((c.state.cpsr & 0x60000000) == 0x20000000)) { r[15] = 269896; }
        return 16;
    }
    private static int b41e24(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[6] = r[2] + r[4];
        r[10] = r[10] - r[4];
        r[4] = r[4] + r[14];
        r[11] = r[6] + r[14];
        { int a = r[6] + (r[10] << 0); int n = r[6] + (r[10] << 0); r[14] = m.read8(a); }
        { int a = r[6]; int n = r[6] + 1; m.write8(a, r[14]); r[6] = n; }
        c.sub(r[6], r[11]);
        r[15] = 269892; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 269876; }
        return 8;
    }
    private static int b41e34(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[6] + (r[10] << 0); int n = r[6] + (r[10] << 0); r[14] = m.read8(a); }
        { int a = r[6]; int n = r[6] + 1; m.write8(a, r[14]); r[6] = n; }
        c.sub(r[6], r[11]);
        r[15] = 269892; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 269876; }
        return 4;
    }
    private static int b41e44(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { r[15] = 269936; }
        return 1;
    }
    private static int b41e48(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[2] + (r[10] << 0); int n = r[2] + (r[10] << 0); r[11] = m.read8(a); }
        r[6] = r[4];
        r[10] = r[10] + 1;
        { int a = r[2] + (r[6] << 0); int n = r[2] + (r[6] << 0); m.write8(a, r[11]); }
        { int a = r[13] + 28; int n = r[13] + 28; r[6] = m.ldr(a); }
        r[4] = r[4] + 1;
        c.sub(r[10], r[6]);
        if (((c.state.cpsr & 0x40000000) != 0)) r[10] = 0;
        r[14] = c.sub(r[14], 1);
        r[15] = 269936; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 269896; }
        return 10;
    }
    private static int b41e70(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[13] + 116; int n = r[13] + 116; r[14] = m.ldr(a); }
        c.sub(r[4], r[14]);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[13] + 120; int n = r[13] + 120; r[14] = m.ldr(a); }
        if (((c.state.cpsr & 0x20000000) == 0)) c.sub(r[12], r[14]);
        r[15] = 269956; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 267068; }
        return 5;
    }
    private static int b42744(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], r[3]);
        if (((c.state.cpsr & 0x20000000) == 0)) r[12] = r[2] + (r[0] << 1);
        if (((c.state.cpsr & 0x20000000) == 0)) { int a = r[12] + 0; int n = r[12] + 0; m.write16(a, r[1]); }
        if (((c.state.cpsr & 0x20000000) == 0)) r[0] = r[0] + 1;
        r[15] = 272216; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 272196; }
        return 5;
    }
    private static int b47b68(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[1] + 0; int n = r[1] + 0; r[2] = m.ldr(a); }
        { int a = r[0] + (r[2] << 0); int n = r[0] + (r[2] << 0); r[3] = m.read8(a); }
        r[0] = r[2] + r[0];
        { int a = r[0] + 1; int n = r[0] + 1; r[0] = m.read8(a); }
        r[2] = r[2] + 2;
        { int a = r[1] + 0; int n = r[1] + 0; m.write32(a, r[2]); }
        r[0] = r[3] + (r[0] << 8);
        r[0] = (r[0] << 16);
        r[0] = (r[0] >> 16);
        r[15] = 293776; c.state.branchExchange(r[14]);
        return 10;
    }
    private static int b47e10(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 24; m.write32(a + 0, r[3]); m.write32(a + 4, r[4]); m.write32(a + 8, r[5]); m.write32(a + 12, r[6]); m.write32(a + 16, r[7]); m.write32(a + 20, r[14]); r[13] = b - 24; }
        { int a = r[13] + 28; int n = r[13] + 28; r[12] = m.ldr(a); }
        { int a = r[13] + 24; int n = r[13] + 24; r[14] = m.ldr(a); }
        c.sub(r[0], 0);
        r[6] = r[12] * r[14];
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[2], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[6], 0);
        r[7] = 0;
        r[4] = r[12] * r[1] + r[0];
        r[5] = r[12] * r[3] + r[2];
        r[15] = 294460; if ((((c.state.cpsr & 0x40000000) != 0) || (c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 294568; }
        return 11;
    }
    private static int b47e3c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[1], 0);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) >= 0)) c.sub(r[3], 0);
        r[15] = 294472; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 294568; }
        return 3;
    }
    private static int b47e48(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], r[2]);
        r[15] = 294480; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 294512; }
        return 2;
    }
    private static int b47e50(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[6];
        { r[14] = 294488; r[15] = 308780; }
        return 2;
    }
    private static int b47e58(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[7] = r[0];
        r[2] = r[6];
        r[1] = r[4];
        { r[14] = 294504; r[15] = 296780; }
        return 4;
    }
    private static int b47e68(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[4] = r[7];
        { r[15] = 294528; }
        return 2;
    }
    private static int b47e80(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = 0;
        c.sub(r[0], r[6]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[4]; int n = r[4] + 1; r[1] = m.read8(a); r[4] = n; }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = r[0] + 1;
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[5]; int n = r[5] + 1; m.write8(a, r[1]); r[5] = n; }
        r[15] = 294552; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 294532; }
        return 6;
    }
    private static int b47e84(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[0], r[6]);
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[4]; int n = r[4] + 1; r[1] = m.read8(a); r[4] = n; }
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) r[0] = r[0] + 1;
        if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { int a = r[5]; int n = r[5] + 1; m.write8(a, r[1]); r[5] = n; }
        r[15] = 294552; if (((c.state.cpsr ^ (c.state.cpsr << 3)) < 0)) { r[15] = 294532; }
        return 5;
    }
    private static int b47e98(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[7], 0);
        if (((c.state.cpsr & 0x40000000) == 0)) r[0] = r[7];
        if (((c.state.cpsr & 0x40000000) == 0)) { int b = r[13]; int a = b + 0; r[3] = m.read32(a + 0); r[4] = m.read32(a + 4); r[5] = m.read32(a + 8); r[6] = m.read32(a + 12); r[7] = m.read32(a + 16); r[14] = m.read32(a + 20); r[13] = b + 24; }
        r[15] = 294568; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 310816; }
        return 4;
    }
    private static int b48708(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        if (((c.state.cpsr & 0x20000000) != 0)) { int b = r[0]; int a = b + 0; m.write32(a + 0, r[2]); m.write32(a + 4, r[3]); m.write32(a + 8, r[12]); m.write32(a + 12, r[14]); r[0] = b + 16; }
        if (((c.state.cpsr & 0x20000000) != 0)) { int b = r[0]; int a = b + 0; m.write32(a + 0, r[2]); m.write32(a + 4, r[3]); m.write32(a + 8, r[12]); m.write32(a + 12, r[14]); r[0] = b + 16; }
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = c.sub(r[1], 32);
        r[15] = 296728; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 296712; }
        return 4;
    }
    private static int b4874c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        c.sub(r[2], 3);
        r[15] = 296788; if (((c.state.cpsr & 0x60000000) != 0x20000000)) { r[15] = 297040; }
        return 2;
    }
    private static int b48754(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 296788; c.step(); if (c.halted || r[15] != 296792 || c.stopReason.length() != 0) return 0;
        r[15] = 296796; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 296832; }
        return 1;
    }
    private static int b48780(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 296832; c.step(); if (c.halted || r[15] != 296836 || c.stopReason.length() != 0) return 0;
        r[15] = 296840; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 296964; }
        return 1;
    }
    private static int b48788(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = c.sub(r[2], 4);
        r[15] = 296848; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 297040; }
        return 2;
    }
    private static int b48790(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[1] - (r[3] << 0); int n = r[1] - (r[3] << 0); r[12] = m.ldr(a); r[1] = n; }
        c.sub(r[3], 2);
        r[15] = 296860; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 296896; }
        return 3;
    }
    private static int b487a0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = (r[12] >>> 8);
        { int a = r[1] + 4; int n = r[1] + 4; r[12] = m.ldr(a); r[1] = n; }
        r[2] = c.sub(r[2], 4);
        r[3] = r[3] | (r[12] << 24);
        { int a = r[0]; int n = r[0] + 4; m.write32(a, r[3]); r[0] = n; }
        r[15] = 296888; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 296864; }
        return 6;
    }
    private static int b487c0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = (r[12] >>> 16);
        { int a = r[1] + 4; int n = r[1] + 4; r[12] = m.ldr(a); r[1] = n; }
        r[2] = c.sub(r[2], 4);
        r[3] = r[3] | (r[12] << 16);
        { int a = r[0]; int n = r[0] + 4; m.write32(a, r[3]); r[0] = n; }
        r[15] = 296920; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 296896; }
        return 6;
    }
    private static int b487d8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[1] + 2;
        { r[15] = 297040; }
        return 2;
    }
    private static int b487e0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = (r[12] >>> 24);
        { int a = r[1] + 4; int n = r[1] + 4; r[12] = m.ldr(a); r[1] = n; }
        r[2] = c.sub(r[2], 4);
        r[3] = r[3] | (r[12] << 8);
        { int a = r[0]; int n = r[0] + 4; m.write32(a, r[3]); r[0] = n; }
        r[15] = 296952; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 296928; }
        return 6;
    }
    private static int b48804(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 8; m.write32(a + 0, r[4]); m.write32(a + 4, r[14]); r[13] = b - 8; }
        r[2] = c.sub(r[2], 32);
        r[15] = 296976; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 297000; }
        return 3;
    }
    private static int b48810(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        if (((c.state.cpsr & 0x20000000) != 0)) { int b = r[1]; int a = b + 0; r[3] = m.read32(a + 0); r[4] = m.read32(a + 4); r[12] = m.read32(a + 8); r[14] = m.read32(a + 12); r[1] = b + 16; }
        if (((c.state.cpsr & 0x20000000) != 0)) { int b = r[0]; int a = b + 0; m.write32(a + 0, r[3]); m.write32(a + 4, r[4]); m.write32(a + 8, r[12]); m.write32(a + 12, r[14]); r[0] = b + 16; }
        if (((c.state.cpsr & 0x20000000) != 0)) { int b = r[1]; int a = b + 0; r[3] = m.read32(a + 0); r[4] = m.read32(a + 4); r[12] = m.read32(a + 8); r[14] = m.read32(a + 12); r[1] = b + 16; }
        if (((c.state.cpsr & 0x20000000) != 0)) { int b = r[0]; int a = b + 0; m.write32(a + 0, r[3]); m.write32(a + 4, r[4]); m.write32(a + 8, r[12]); m.write32(a + 12, r[14]); r[0] = b + 16; }
        if (((c.state.cpsr & 0x20000000) != 0)) r[2] = c.sub(r[2], 32);
        r[15] = 297000; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 296976; }
        return 6;
    }
    private static int b48828(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 297000; c.step(); if (c.halted || r[15] != 297004 || c.stopReason.length() != 0) return 0;
        if (((c.state.cpsr & 0x20000000) != 0)) { int b = r[1]; int a = b + 0; r[3] = m.read32(a + 0); r[4] = m.read32(a + 4); r[12] = m.read32(a + 8); r[14] = m.read32(a + 12); r[1] = b + 16; }
        if (((c.state.cpsr & 0x20000000) != 0)) { int b = r[0]; int a = b + 0; m.write32(a + 0, r[3]); m.write32(a + 4, r[4]); m.write32(a + 8, r[12]); m.write32(a + 12, r[14]); r[0] = b + 16; }
        if ((c.state.cpsr < 0)) { int b = r[1]; int a = b + 0; r[3] = m.read32(a + 0); r[4] = m.read32(a + 4); r[1] = b + 8; }
        if ((c.state.cpsr < 0)) { int b = r[0]; int a = b + 0; m.write32(a + 0, r[3]); m.write32(a + 4, r[4]); r[0] = b + 8; }
        { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[14] = m.read32(a + 4); r[13] = b + 8; }
        r[15] = 297024; c.step(); if (c.halted || r[15] != 297028 || c.stopReason.length() != 0) return 5;
        if (((c.state.cpsr & 0x20000000) != 0)) { int a = r[1]; int n = r[1] + 4; r[3] = m.ldr(a); r[1] = n; }
        if (((c.state.cpsr & 0x20000000) != 0)) { int a = r[0]; int n = r[0] + 4; m.write32(a, r[3]); r[0] = n; }
        r[15] = 297040; if (((c.state.cpsr & 0x40000000) != 0)) c.state.branchExchange(r[14]);
        return 8;
    }
    private static int b48850(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 297040; c.step(); if (c.halted || r[15] != 297044 || c.stopReason.length() != 0) return 0;
        if ((c.state.cpsr < 0)) { int a = r[1]; int n = r[1] + 1; r[2] = m.read8(a); r[1] = n; }
        if (((c.state.cpsr & 0x20000000) != 0)) { int a = r[1]; int n = r[1] + 1; r[3] = m.read8(a); r[1] = n; }
        if (((c.state.cpsr & 0x20000000) != 0)) { int a = r[1]; int n = r[1] + 1; r[12] = m.read8(a); r[1] = n; }
        if ((c.state.cpsr < 0)) { int a = r[0]; int n = r[0] + 1; m.write8(a, r[2]); r[0] = n; }
        if (((c.state.cpsr & 0x20000000) != 0)) { int a = r[0]; int n = r[0] + 1; m.write8(a, r[3]); r[0] = n; }
        if (((c.state.cpsr & 0x20000000) != 0)) { int a = r[0]; int n = r[0] + 1; m.write8(a, r[12]); r[0] = n; }
        r[15] = 297072; c.state.branchExchange(r[14]);
        return 7;
    }
    private static int b488b8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 297144; c.step(); if (c.halted || r[15] != 297148 || c.stopReason.length() != 0) return 0;
        if ((c.state.cpsr < 0)) r[0] = 0 - r[0];
        r[15] = 297152; c.step(); if (c.halted || r[15] != 297156 || c.stopReason.length() != 0) return 1;
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = 0 - r[1];
        r[12] = c.sub((r[1] >>> 3), r[0]);
        r[15] = 297168; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 297300; }
        return 4;
    }
    private static int b488d0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[12] = c.sub((r[1] >>> 8), r[0]);
        r[15] = 297176; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 297240; }
        return 2;
    }
    private static int b488d8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = (r[0] << 8);
        r[2] = r[2] | -16777216;
        r[12] = c.sub((r[1] >>> 4), r[0]);
        r[15] = 297192; if (((c.state.cpsr & 0x20000000) == 0)) { r[15] = 297288; }
        return 4;
    }
    private static int b48914(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        if (((c.state.cpsr & 0x20000000) != 0)) r[0] = (r[0] >>> 8);
        r[12] = c.sub((r[1] >>> 7), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 7);
        r[15] = 297248; c.step(); if (c.halted || r[15] != 297252 || c.stopReason.length() != 0) return 3;
        r[12] = c.sub((r[1] >>> 6), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 6);
        r[15] = 297260; c.step(); if (c.halted || r[15] != 297264 || c.stopReason.length() != 0) return 5;
        r[12] = c.sub((r[1] >>> 5), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 5);
        r[15] = 297272; c.step(); if (c.halted || r[15] != 297276 || c.stopReason.length() != 0) return 7;
        r[12] = c.sub((r[1] >>> 4), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 4);
        r[15] = 297284; c.step(); if (c.halted || r[15] != 297288 || c.stopReason.length() != 0) return 9;
        r[12] = c.sub((r[1] >>> 3), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 3);
        r[15] = 297296; c.step(); if (c.halted || r[15] != 297300 || c.stopReason.length() != 0) return 11;
        r[12] = c.sub((r[1] >>> 2), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 2);
        r[15] = 297308; c.step(); if (c.halted || r[15] != 297312 || c.stopReason.length() != 0) return 13;
        r[12] = c.sub((r[1] >>> 1), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 1);
        r[15] = 297320; c.step(); if (c.halted || r[15] != 297324 || c.stopReason.length() != 0) return 15;
        r[12] = c.sub(r[1], r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - r[0];
        r[15] = 297332; c.step(); if (c.halted || r[15] != 297336 || c.stopReason.length() != 0) return 17;
        r[15] = 297340; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 297236; }
        return 18;
    }
    private static int b48918(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[12] = c.sub((r[1] >>> 7), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 7);
        r[15] = 297248; c.step(); if (c.halted || r[15] != 297252 || c.stopReason.length() != 0) return 2;
        r[12] = c.sub((r[1] >>> 6), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 6);
        r[15] = 297260; c.step(); if (c.halted || r[15] != 297264 || c.stopReason.length() != 0) return 4;
        r[12] = c.sub((r[1] >>> 5), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 5);
        r[15] = 297272; c.step(); if (c.halted || r[15] != 297276 || c.stopReason.length() != 0) return 6;
        r[12] = c.sub((r[1] >>> 4), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 4);
        r[15] = 297284; c.step(); if (c.halted || r[15] != 297288 || c.stopReason.length() != 0) return 8;
        r[12] = c.sub((r[1] >>> 3), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 3);
        r[15] = 297296; c.step(); if (c.halted || r[15] != 297300 || c.stopReason.length() != 0) return 10;
        r[12] = c.sub((r[1] >>> 2), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 2);
        r[15] = 297308; c.step(); if (c.halted || r[15] != 297312 || c.stopReason.length() != 0) return 12;
        r[12] = c.sub((r[1] >>> 1), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 1);
        r[15] = 297320; c.step(); if (c.halted || r[15] != 297324 || c.stopReason.length() != 0) return 14;
        r[12] = c.sub(r[1], r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - r[0];
        r[15] = 297332; c.step(); if (c.halted || r[15] != 297336 || c.stopReason.length() != 0) return 16;
        r[15] = 297340; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 297236; }
        return 17;
    }
    private static int b48948(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[12] = c.sub((r[1] >>> 3), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 3);
        r[15] = 297296; c.step(); if (c.halted || r[15] != 297300 || c.stopReason.length() != 0) return 2;
        r[12] = c.sub((r[1] >>> 2), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 2);
        r[15] = 297308; c.step(); if (c.halted || r[15] != 297312 || c.stopReason.length() != 0) return 4;
        r[12] = c.sub((r[1] >>> 1), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 1);
        r[15] = 297320; c.step(); if (c.halted || r[15] != 297324 || c.stopReason.length() != 0) return 6;
        r[12] = c.sub(r[1], r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - r[0];
        r[15] = 297332; c.step(); if (c.halted || r[15] != 297336 || c.stopReason.length() != 0) return 8;
        r[15] = 297340; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 297236; }
        return 9;
    }
    private static int b48954(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[12] = c.sub((r[1] >>> 2), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 2);
        r[15] = 297308; c.step(); if (c.halted || r[15] != 297312 || c.stopReason.length() != 0) return 2;
        r[12] = c.sub((r[1] >>> 1), r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - (r[0] << 1);
        r[15] = 297320; c.step(); if (c.halted || r[15] != 297324 || c.stopReason.length() != 0) return 4;
        r[12] = c.sub(r[1], r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] - r[0];
        r[15] = 297332; c.step(); if (c.halted || r[15] != 297336 || c.stopReason.length() != 0) return 6;
        r[15] = 297340; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 297236; }
        return 7;
    }
    private static int b4897c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 297340; c.step(); if (c.halted || r[15] != 297344 || c.stopReason.length() != 0) return 0;
        r[0] = r[0] + (r[3] >>> 31);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = 0 - r[1];
        r[15] = 297356; c.state.branchExchange(r[14]);
        return 3;
    }
    private static int b4b62c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 16; m.write32(a + 0, r[3]); m.write32(a + 4, r[4]); m.write32(a + 8, r[5]); m.write32(a + 12, r[14]); r[13] = b - 16; }
        { int a = 308792 + 76; int n = 308792 + 76; r[4] = m.ldr(a); }
        r[5] = r[0];
        r[4] = r[4] + r[9];
        { int a = r[4] + 0; int n = r[4] + 0; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 308808; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 308844; }
        return 7;
    }
    private static int b4b66c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 0; int n = r[4] + 0; r[1] = m.ldr(a); }
        r[13] = r[13] + 4;
        r[0] = r[5];
        { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[14] = m.read32(a + 8); r[13] = b + 12; }
        r[15] = 308864; c.state.branchExchange(r[1]);
        return 5;
    }
    private static int b4be20(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 16; m.write32(a + 0, r[3]); m.write32(a + 4, r[4]); m.write32(a + 8, r[5]); m.write32(a + 12, r[14]); r[13] = b - 16; }
        { int a = 310828 + 76; int n = 310828 + 76; r[4] = m.ldr(a); }
        r[5] = r[0];
        r[4] = r[4] + r[9];
        { int a = r[4] + 0; int n = r[4] + 0; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 310844; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 310880; }
        return 7;
    }
    private static int b4be60(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 0; int n = r[4] + 0; r[1] = m.ldr(a); }
        r[13] = r[13] + 4;
        r[0] = r[5];
        { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[14] = m.read32(a + 8); r[13] = b + 12; }
        r[15] = 310900; c.state.branchExchange(r[1]);
        return 5;
    }
    private static int b4c4b4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 48; m.write32(a + 0, r[0]); m.write32(a + 4, r[1]); m.write32(a + 8, r[2]); m.write32(a + 12, r[3]); m.write32(a + 16, r[4]); m.write32(a + 20, r[5]); m.write32(a + 24, r[6]); m.write32(a + 28, r[7]); m.write32(a + 32, r[8]); m.write32(a + 36, r[10]); m.write32(a + 40, r[11]); m.write32(a + 44, r[14]); r[13] = b - 48; }
        r[13] = r[13] - 24;
        r[10] = r[13] + 72;
        { int a = 312520 + 88; int n = 312520 + 88; r[4] = m.ldr(a); }
        { int b = r[10]; int a = b + 0; r[5] = m.read32(a + 0); r[6] = m.read32(a + 4); r[7] = m.read32(a + 8); r[8] = m.read32(a + 12); r[10] = m.read32(a + 16); }
        r[4] = r[4] + r[9];
        { int a = r[4] + 0; int n = r[4] + 0; r[0] = m.ldr(a); }
        r[11] = r[3];
        c.sub(r[0], 0);
        r[15] = 312540; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 312576; }
        return 10;
    }
    private static int b4c500(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[5]); m.write32(a + 4, r[6]); m.write32(a + 8, r[7]); m.write32(a + 12, r[8]); m.write32(a + 16, r[10]); }
        r[2] = r[13] + 24;
        { int b = r[2]; int a = b + 0; r[0] = m.read32(a + 0); r[1] = m.read32(a + 4); r[2] = m.read32(a + 8); }
        { int a = r[4] + 0; int n = r[4] + 0; r[12] = m.ldr(a); }
        r[3] = r[11];
        r[15] = 312596; c.step(); if (c.halted || r[15] != 312600 || c.stopReason.length() != 0) return 5;
        r[13] = r[13] + 40;
        r[15] = 312608; { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[10] = m.read32(a + 20); r[11] = m.read32(a + 24); int t = m.read32(a + 28); r[13] = b + 32; c.state.branchExchange(t); }
        return 7;
    }
    private static int b4cb70(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 16; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[14]); r[13] = b - 16; }
        { int a = 314236 + 80; int n = 314236 + 80; r[4] = m.ldr(a); }
        r[5] = r[0];
        r[4] = r[4] + r[9];
        { int a = r[4] + 0; int n = r[4] + 0; r[0] = m.ldr(a); }
        r[6] = r[1];
        c.sub(r[0], 0);
        r[15] = 314256; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 314296; }
        return 8;
    }
    private static int b4cbb8(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[6];
        r[0] = r[5];
        { int a = r[4] + 0; int n = r[4] + 0; r[2] = m.ldr(a); }
        { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[14] = m.read32(a + 12); r[13] = b + 16; }
        r[15] = 314316; c.state.branchExchange(r[2]);
        return 5;
    }
    private static int b4cdbc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 40; m.write32(a + 0, r[2]); m.write32(a + 4, r[3]); m.write32(a + 8, r[4]); m.write32(a + 12, r[5]); m.write32(a + 16, r[6]); m.write32(a + 20, r[7]); m.write32(a + 24, r[8]); m.write32(a + 28, r[10]); m.write32(a + 32, r[11]); m.write32(a + 36, r[14]); r[13] = b - 40; }
        { int a = 314824 + 104; int n = 314824 + 104; r[4] = m.ldr(a); }
        { int a = r[13] + 40; int n = r[13] + 40; r[5] = m.ldr(a); }
        { int a = r[13] + 44; int n = r[13] + 44; r[6] = m.ldr(a); }
        r[7] = r[0];
        r[4] = r[4] + r[9];
        { int a = r[4] + 0; int n = r[4] + 0; r[0] = m.ldr(a); }
        r[11] = r[3];
        r[10] = r[2];
        r[8] = r[1];
        c.sub(r[0], 0);
        r[15] = 314860; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 314896; }
        return 12;
    }
    private static int b4ce10(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b + 0; m.write32(a + 0, r[5]); m.write32(a + 4, r[6]); }
        { int a = r[4] + 0; int n = r[4] + 0; r[12] = m.ldr(a); }
        r[3] = r[11];
        r[2] = r[10];
        r[1] = r[8];
        r[0] = r[7];
        r[15] = 314920; c.step(); if (c.halted || r[15] != 314924 || c.stopReason.length() != 0) return 6;
        r[15] = 314928; { int b = r[13]; int a = b + 0; r[2] = m.read32(a + 0); r[3] = m.read32(a + 4); r[4] = m.read32(a + 8); r[5] = m.read32(a + 12); r[6] = m.read32(a + 16); r[7] = m.read32(a + 20); r[8] = m.read32(a + 24); r[10] = m.read32(a + 28); r[11] = m.read32(a + 32); int t = m.read32(a + 36); r[13] = b + 40; c.state.branchExchange(t); }
        return 7;
    }
    private static int b4d084(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 8; m.write32(a + 0, r[4]); m.write32(a + 4, r[14]); r[13] = b - 8; }
        { int a = 315536 + 60; int n = 315536 + 60; r[4] = m.ldr(a); }
        r[4] = r[4] + r[9];
        { int a = r[4] + 0; int n = r[4] + 0; r[0] = m.ldr(a); }
        c.sub(r[0], 0);
        r[15] = 315548; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 315584; }
        return 6;
    }
    private static int b4d0c0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int a = r[4] + 0; int n = r[4] + 0; r[0] = m.ldr(a); }
        { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[14] = m.read32(a + 4); r[13] = b + 8; }
        r[15] = 315596; c.state.branchExchange(r[0]);
        return 3;
    }
    private static int b4d1dc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 24; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[7]); m.write32(a + 16, r[8]); m.write32(a + 20, r[14]); r[13] = b - 24; }
        { int a = 315880 + 92; int n = 315880 + 92; r[4] = m.ldr(a); }
        r[5] = r[0];
        r[4] = r[4] + r[9];
        { int a = r[4] + 0; int n = r[4] + 0; r[0] = m.ldr(a); }
        r[8] = r[3];
        r[7] = r[2];
        r[6] = r[1];
        c.sub(r[0], 0);
        r[15] = 315908; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 315944; }
        return 10;
    }
    private static int b4d228(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[3] = r[8];
        r[2] = r[7];
        r[1] = r[6];
        r[0] = r[5];
        { int a = r[4] + 0; int n = r[4] + 0; r[12] = m.ldr(a); }
        { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[7] = m.read32(a + 12); r[8] = m.read32(a + 16); r[14] = m.read32(a + 20); r[13] = b + 24; }
        r[15] = 315972; c.state.branchExchange(r[12]);
        return 7;
    }
    private static int b4d2b4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        { int b = r[13]; int a = b - 16; m.write32(a + 0, r[4]); m.write32(a + 4, r[5]); m.write32(a + 8, r[6]); m.write32(a + 12, r[14]); r[13] = b - 16; }
        { int a = 316096 + 76; int n = 316096 + 76; r[4] = m.ldr(a); }
        r[6] = r[0];
        r[4] = r[4] + r[9];
        { int a = r[4] + 0; int n = r[4] + 0; r[0] = m.ldr(a); }
        r[5] = ~0;
        c.sub(r[0], 0);
        r[15] = 316116; if (((c.state.cpsr & 0x40000000) == 0)) { r[15] = 316156; }
        return 8;
    }
    private static int b4d2fc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[6];
        { int a = r[4] + 0; int n = r[4] + 0; r[1] = m.ldr(a); }
        { int b = r[13]; int a = b + 0; r[4] = m.read32(a + 0); r[5] = m.read32(a + 4); r[6] = m.read32(a + 8); r[14] = m.read32(a + 12); r[13] = b + 16; }
        r[15] = 316172; c.state.branchExchange(r[1]);
        return 4;
    }
    private static int b4eb1c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[12] = -16777216;
        r[15] = 322336; c.step(); if (c.halted || r[15] != 322340 || c.stopReason.length() != 0) return 1;
        r[15] = 322340; c.step(); if (c.halted || r[15] != 322344 || c.stopReason.length() != 0) return 1;
        r[15] = 322348; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 322596; }
        return 2;
    }
    private static int b4eb2c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 322348; c.step(); if (c.halted || r[15] != 322352 || c.stopReason.length() != 0) return 0;
        if ((c.state.cpsr < 0)) r[1] = r[1] ^ -2147483648;
        r[15] = 322360; if ((c.state.cpsr < 0)) { r[15] = 322748; }
        return 2;
    }
    private static int b4eb38(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = c.sub(r[0], r[1]);
        if (((c.state.cpsr & 0x20000000) == 0)) r[0] = r[0] - r[2];
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[1] + r[2];
        r[2] = (r[0] >>> 23);
        r[3] = r[2] - (r[1] >>> 23);
        r[15] = 322380; c.step(); if (c.halted || r[15] != 322384 || c.stopReason.length() != 0) return 5;
        r[15] = 322388; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 322508; }
        return 6;
    }
    private static int b4eb54(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[12] = -2147483648;
        r[0] = r[12] | (r[0] << 8);
        r[1] = r[12] | (r[1] << 8);
        r[15] = 322400; c.step(); if (c.halted || r[15] != 322404 || c.stopReason.length() != 0) return 3;
        r[15] = 322408; if (((c.state.cpsr & 0x20000000) != 0)) { r[15] = 322472; }
        return 4;
    }
    private static int b4eb68(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = r[2] - 1;
        r[15] = 322412; c.step(); if (c.halted || r[15] != 322416 || c.stopReason.length() != 0) return 1;
        r[15] = 322416; c.step(); if (c.halted || r[15] != 322420 || c.stopReason.length() != 0) return 1;
        r[15] = 322424; if (((c.state.cpsr & 0x20000000) == 0)) c.state.branchExchange(r[14]);
        return 2;
    }
    private static int b4eb78(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 322424; c.step(); if (c.halted || r[15] != 322428 || c.stopReason.length() != 0) return 0;
        r[12] = (r[0] << 1);
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[12], -16777216);
        r[15] = 322440; if (((c.state.cpsr & 0x20000000) == 0)) c.state.branchExchange(r[14]);
        return 3;
    }
    private static int b4eca0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[12] = -16777216;
        r[15] = 322724; c.step(); if (c.halted || r[15] != 322728 || c.stopReason.length() != 0) return 1;
        r[15] = 322728; c.step(); if (c.halted || r[15] != 322732 || c.stopReason.length() != 0) return 1;
        r[15] = 322736; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 323008; }
        return 2;
    }
    private static int b4ecb0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 322736; c.step(); if (c.halted || r[15] != 322740 || c.stopReason.length() != 0) return 0;
        if ((c.state.cpsr < 0)) r[1] = r[1] ^ -2147483648;
        r[15] = 322748; if ((c.state.cpsr < 0)) { r[15] = 322360; }
        return 2;
    }
    private static int b4ecbc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = c.sub(r[0], r[1]);
        if (((c.state.cpsr & 0x20000000) == 0)) r[2] = r[2] ^ -2147483648;
        if (((c.state.cpsr & 0x20000000) == 0)) r[0] = r[0] - r[2];
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = r[1] + r[2];
        r[2] = (r[0] >>> 23);
        r[3] = r[2] - (r[1] >>> 23);
        r[15] = 322772; c.step(); if (c.halted || r[15] != 322776 || c.stopReason.length() != 0) return 6;
        r[15] = 322780; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 322976; }
        return 7;
    }
    private static int b4ecdc(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[12] = -2147483648;
        r[0] = r[12] | (r[0] << 8);
        r[1] = r[12] | (r[1] << 8);
        r[15] = 322792; c.step(); if (c.halted || r[15] != 322796 || c.stopReason.length() != 0) return 3;
        r[15] = 322800; if ((c.state.cpsr < 0)) { r[15] = 322836; }
        return 4;
    }
    private static int b4ed14(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 322836; c.step(); if (c.halted || r[15] != 322840 || c.stopReason.length() != 0) return 0;
        r[2] = r[2] - 1;
        r[15] = 322844; c.step(); if (c.halted || r[15] != 322848 || c.stopReason.length() != 0) return 1;
        r[15] = 322852; if (((c.state.cpsr & 0x20000000) == 0)) c.state.branchExchange(r[14]);
        return 2;
    }
    private static int b4ed24(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 322852; c.step(); if (c.halted || r[15] != 322856 || c.stopReason.length() != 0) return 0;
        r[15] = 322860; if (((c.state.cpsr & 0x40000000) == 0)) c.state.branchExchange(r[14]);
        return 1;
    }
    private static int b4ee88(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[0] = r[0] ^ r[1];
        r[1] = r[1] ^ r[0];
        r[0] = r[0] ^ r[1];
        { r[15] = 323228; }
        return 4;
    }
    private static int b4ee9c(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[12] = 16711680;
        r[15] = 323232; c.step(); if (c.halted || r[15] != 323236 || c.stopReason.length() != 0) return 1;
        r[15] = 323236; c.step(); if (c.halted || r[15] != 323240 || c.stopReason.length() != 0) return 1;
        r[15] = 323240; c.step(); if (c.halted || r[15] != 323244 || c.stopReason.length() != 0) return 1;
        r[15] = 323244; c.step(); if (c.halted || r[15] != 323248 || c.stopReason.length() != 0) return 1;
        r[15] = 323252; if (((c.state.cpsr & 0x40000000) != 0)) { r[15] = 323540; }
        return 2;
    }
    private static int b4eeb4(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 323252; c.step(); if (c.halted || r[15] != 323256 || c.stopReason.length() != 0) return 0;
        if ((c.state.cpsr < 0)) r[2] = r[2] | 256;
        r[12] = r[0] | 8388608;
        r[0] = r[1] | 8388608;
        r[1] = r[12] & ~-16777216;
        r[0] = r[0] & ~-16777216;
        { int b = r[13]; int a = b - 4; m.write32(a + 0, r[14]); r[13] = b - 4; }
        r[2] = r[2] - r[3];
        c.sub(r[1], r[0]);
        r[12] = 323296 - 29;
        r[15] = 323292; c.step(); if (c.halted || r[15] != 323296 || c.stopReason.length() != 0) return 9;
        r[0] = 0 - r[0];
        r[14] = (r[14] << 1);
        r[12] = r[0] * r[14];
        if (((c.state.cpsr & 0x20000000) == 0)) r[1] = (r[1] << 1);
        r[12] = (r[12] >> 4);
        r[3] = r[12] * r[14];
        r[14] = (r[14] << 7);
        r[14] = r[14] + (r[3] >> 21);
        r[12] = (r[1] >>> 8);
        r[12] = r[14] * r[12];
        r[1] = (r[1] << 11);
        r[3] = (r[12] >>> 20);
        r[1] = r[0] * r[3] + r[1];
        r[2] = r[2] + 8192000;
        r[12] = (r[1] >>> 8);
        r[12] = r[14] * r[12];
        r[1] = (r[1] << 12);
        r[12] = (r[12] >>> 19);
        r[1] = r[0] * r[12] + r[1];
        r[14] = r[2] & 256;
        r[15] = 323376; c.step(); if (c.halted || r[15] != 323380 || c.stopReason.length() != 0) return 29;
        c.add(r[1], r[0]);
        if (((c.state.cpsr & 0x20000000) != 0)) r[1] = r[1] + r[0];
        r[15] = 323388; c.step(); if (c.halted || r[15] != 323392 || c.stopReason.length() != 0) return 31;
        c.sub(r[1], 1);
        if (((c.state.cpsr & 0x20000000) != 0)) r[14] = r[14] | 1073741826;
        c.add(r[0], (r[1] << 1));
        if (((c.state.cpsr & 0x20000000) != 0)) r[14] = r[14] | 1073741825;
        if (((c.state.cpsr & 0x40000000) != 0)) r[14] = r[14] | 4;
        r[15] = 323412; return 36;
    }
    private static int b4ef54(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[1] = r[14] | 8;
        { int b = r[13]; int a = b + 0; r[14] = m.read32(a + 0); r[13] = b + 4; }
        r[15] = 323420; c.step(); if (c.halted || r[15] != 323424 || c.stopReason.length() != 0) return 2;
        if (((c.state.cpsr & 0x40000000) == 0)) c.sub(r[2], 16515072);
        r[15] = 323432; if (((c.state.cpsr & 0x20000000) == 0)) c.state.branchExchange(r[14]);
        return 4;
    }
    private static int b4f078(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 323704; c.step(); if (c.halted || r[15] != 323708 || c.stopReason.length() != 0) return 0;
        r[3] = (r[0] << 8);
        if (((c.state.cpsr & 0x40000000) == 0)) r[3] = r[3] | -2147483648;
        r[15] = 323720; if ((c.state.cpsr < 0)) { r[15] = 323736; }
        return 3;
    }
    private static int b4f088(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[2] = c.sub(158, r[2]);
        r[15] = 323728; if (((c.state.cpsr & 0x60000000) != 0x20000000)) { r[15] = 323768; }
        return 2;
    }
    private static int b4f090(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 323728; c.step(); if (c.halted || r[15] != 323732 || c.stopReason.length() != 0) return 0;
        r[15] = 323736; c.state.branchExchange(r[14]);
        return 1;
    }
    private static int b4f0f0(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 323824; c.step(); if (c.halted || r[15] != 323828 || c.stopReason.length() != 0) return 0;
        if (((c.state.cpsr & 0x40000000) == 0)) r[0] = 0 - r[0];
        r[2] = r[2] | 1073741824;
        r[15] = 323836; c.step(); if (c.halted || r[15] != 323840 || c.stopReason.length() != 0) return 2;
        r[15] = 323840; c.step(); if (c.halted || r[15] != 323844 || c.stopReason.length() != 0) return 2;
        r[2] = r[2] - (r[1] << 23);
        r[2] = r[2] + 260046848;
        r[15] = 323856; if (((c.state.cpsr & 0x40000000) != 0)) c.state.branchExchange(r[14]);
        return 5;
    }
    private static int b4f110(ArmInterpreter c, int[] r, GuestMemory m) throws Exception {
        r[15] = 323856; c.step(); if (c.halted || r[15] != 323860 || c.stopReason.length() != 0) return 0;
        r[15] = 323860; c.step(); if (c.halted || r[15] != 323864 || c.stopReason.length() != 0) return 0;
        r[15] = 323864; c.step(); if (c.halted || r[15] != 323868 || c.stopReason.length() != 0) return 0;
        if (((c.state.cpsr & 0x20000000) != 0)) r[0] = r[0] & ~1;
        r[15] = 323876; c.state.branchExchange(r[14]);
        return 2;
    }
}
