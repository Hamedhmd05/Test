package fpmre;

/** MRE symbol bridge derived from fpmre 0.5.30 src/mrert.c api_table[].
 * Each guest function pointer targets a tiny ARM/Thumb SWI trampoline.
 * Only the explicitly implemented calls below have useful behavior; other
 * entries preserve fpmre's documented neutral/error fallback behavior.
 */
final class MreApi implements ArmInterpreter.SwiHandler {
    static final String[] NAMES = new String[] {
        "vm_get_sym_entry",
        "vm_graphic_release_canvas_ex",
        "vm_graphic_gradient_paint_rect",
        "vm_graphic_load_image_resized",
        "vm_graphic_load_image_resized_cf",
        "vm_audio_mixed_open",
        "vm_get_utc",
        "vm_set_sysconf",
        "vm_pmng_state",
        "vm_start_app",
        "vm_start_app_with_para",
        "vm_graphic_create_layer_cf",
        "vm_graphic_get_layer_clip",
        "vm_graphic_set_layer_clip",
        "vm_graphic_flatten_layer",
        "vm_graphic_get_character_info",
        "vm_graphic_show_truncated_text",
        "vm_input_close_screen",
        "vm_input_move_cursor_to_start",
        "vm_input_set_editor_title",
        "vm_res_init_with_language",
        "vm_res_get_image",
        "vm_res_get_image_and_size",
        "vm_res_get_string",
        "vm_res_get_audio",
        "vm_res_delete",
        "vm_get_resource_offset",
        "vm_get_resource_offset_from_file",
        "vm_resource_get_data",
        "vm_audio_mixed_close",
        "vm_audio_mixed_close_all",
        "vm_audio_mixed_get_time",
        "vm_audio_mixed_pause",
        "vm_audio_mixed_play",
        "vm_audio_mixed_resume",
        "vm_audio_mixed_set_speedup_mode",
        "vm_audio_mixed_set_start_time",
        "vm_audio_mixed_stop",
        "vm_bitstream_audio_close",
        "vm_bitstream_audio_finished",
        "vm_bitstream_audio_get_buffer_status",
        "vm_bitstream_audio_get_play_time",
        "vm_bitstream_audio_open",
        "vm_bitstream_audio_open_pcm",
        "vm_bitstream_audio_put_data",
        "vm_bitstream_audio_start",
        "vm_bitstream_audio_stop",
        "vm_graphic_drawtext",
        "vm_graph_drawtext",
        "vm_graphic_setpixel",
        "vm_graphic_drawline",
        "vm_graphic_drawrect",
        "vm_graphic_fillrect",
        "vm_graphic_draw_gif",
        "vm_graphic_bitblt",
        "vm_graph_create_custom_buf",
        "vm_graph_delete_custom_buf",
        "vm_graph_release_surface",
        "vm_graph_move",
        "vm_ucs2_string",
        "vm_get_malloc_stat",
        "vm_graphic_get_blt_layer_count",
        "vm_sms_get_sc_address_syn",
        "vm_get_sysconf",
        "vm_asyn_http_req",
        "vm_get_asyn_http_req_handle",
        "vm_dd_initialize_clip_rect",
        "vm_dd_reset_clip",
        "vm_dd_set_clip",
        "vm_dd_clean",
        "vm_dd_copy",
        "vm_dd_load_image",
        "vm_dd_get_img_property",
        "vm_dd_get_frame_number",
        "vm_dd_active_layer",
        "vm_dd_img_flood",
        "vm_dd_flood_4_regional",
        "vm_dd_blt_all_cutting_frames",
        "vm_malloc",
        "vm_calloc",
        "vm_realloc",
        "vm_free",
        "vm_get_tick_count",
        "vm_reg_sysevt_callback",
        "vm_reg_keyboard_callback",
        "vm_reg_pen_callback",
        "vm_create_timer",
        "vm_delete_timer",
        "vm_create_timer_ex",
        "vm_delete_timer_ex",
        "vm_exit_app",
        "vm_get_mre_total_mem_size",
        "vm_get_time",
        "vm_get_curr_utc",
        "srand",
        "rand",
        "vm_wstrlen",
        "vm_wstrcpy",
        "vm_wstrcat",
        "vm_wstrncpy",
        "vm_wstrcmp",
        "vm_graphic_get_screen_width",
        "vm_graphic_get_screen_height",
        "vm_graphic_get_bits_per_pixel",
        "vm_graphic_create_layer",
        "vm_graphic_create_layer_ex",
        "vm_graphic_delete_layer",
        "vm_graphic_active_layer",
        "vm_graphic_get_layer_buffer",
        "vm_graphic_clear_layer_bg",
        "vm_graphic_translate_layer",
        "vm_graphic_set_clip",
        "vm_graphic_reset_clip",
        "vm_graphic_setcolor",
        "vm_graphic_set_pixel",
        "vm_graphic_get_pixel",
        "vm_graphic_fill_rect",
        "vm_graphic_rect",
        "vm_graphic_line",
        "vm_graphic_set_pixel_ex",
        "vm_graphic_line_ex",
        "vm_graphic_rect_ex",
        "vm_graphic_fill_rect_ex",
        "vm_graphic_textout",
        "vm_graphic_textout_to_layer",
        "vm_graphic_blt",
        "vm_graphic_get_character_height",
        "vm_graphic_get_character_width",
        "vm_graphic_get_string_width",
        "vm_graphic_get_string_height",
        "vm_graphic_draw_image_from_file",
        "vm_graphic_draw_resized_image_from_memory",
        "vm_graphic_draw_resized_image_from_file",
        "vm_graphic_set_font",
        "vm_font_set_font_style",
        "vm_graphic_is_r2l_state",
        "vm_graphic_is_use_vector_font",
        "vm_graphic_get_char_baseline_alllang",
        "vm_graphic_get_char_num_in_width",
        "vm_malloc_topmost",
        "vm_realloc_topmost",
        "vm_global_get_max_alloc_size",
        "vm_graphic_load_image",
        "vm_graphic_load_image_cf",
        "vm_graphic_get_img_property",
        "vm_graphic_get_frame_number",
        "vm_graphic_get_img_property_ex",
        "vm_graphic_draw_image_from_memory",
        "vm_graphic_get_buffer",
        "vm_graphic_flush_buffer",
        "vm_initialize_screen_buffer",
        "vm_graphic_lock",
        "vm_graphic_unlock",
        "vm_global_malloc",
        "vm_global_free",
        "vm_malloc_nc",
        "vm_graphic_roundrect",
        "vm_graphic_fill_roundrect",
        "vm_graphic_ellipse",
        "vm_graphic_fill_ellipse",
        "vm_graphic_roundrect_ex",
        "vm_graphic_fill_roundrect_ex",
        "vm_graphic_ellipse_ex",
        "vm_graphic_fill_ellipse_ex",
        "vm_graphic_polygon",
        "vm_graphic_fill_polygon",
        "vm_graphic_blt_ex",
        "vm_graphic_rotate",
        "vm_graphic_mirror",
        "vm_graphic_flush_layer_non_block",
        "vm_graphic_flush_layer_non_block_ex",
        "vm_graphic_get_layer_count",
        "vm_graphic_get_layer_buffer_size",
        "vm_graphic_get_string_baseline",
        "vm_graphic_textout_by_baseline",
        "vm_graphic_textout_to_layer_by_baseline",
        "vm_graphic_measure_character",
        "vm_graphic_layer_set_trans_color",
        "vm_graphic_create_canvas",
        "vm_graphic_create_canvas_cf",
        "vm_graphic_release_canvas",
        "vm_graphic_get_canvas_buffer",
        "vm_graphic_get_canvas_buffer_size",
        "vm_graphic_get_img_buffer",
        "vm_graphic_canvas_set_trans_color",
        "vm_graphic_flush_layer",
        "vm_graphic_flush_layer_ex",
        "vm_graphic_flush_screen",
        "vm_kbd_set_mode",
        "vm_res_init",
        "vm_file_open","vm_file_close","vm_file_read","vm_file_write","vm_file_commit","vm_file_seek","vm_file_tell","vm_file_is_eof","vm_file_getfilesize","vm_file_delete","vm_file_rename","vm_file_mkdir","vm_file_rmdir","vm_file_get_attributes","vm_find_first","vm_find_next","vm_find_close","vm_get_removable_driver","vm_get_removeable_driver","vm_get_system_driver","vm_vsprintf","vm_sprintf","vm_ascii_to_ucs2","vm_ucs2_to_ascii",
        "vm_load_resource",
        "vm_resource_get_data","vm_get_res_header","vm_graphic_get_bits_per_pixel","vm_graphic_canvas_set_trans_color",
        "vm_graphic_mirror","vm_graphic_rotate","vm_get_language_ssc","vm_wstrlen","vm_get_imei","vm_get_exec_filename",
        "vm_get_disk_free_space","vm_has_sim_card","vm_switch_power_saving_mode","vm_audio_suspend_bg_play",
        "vm_audio_resume_bg_play","vm_set_volume","vm_get_volume","vm_get_sys_scene","vm_midi_play_by_bytes",
        "vm_midi_stop","vm_midi_stop_all","vm_file_set_attributes"
    };
    final GuestMemory mem;
    final int screenW, screenH, stubBase, heapStart, heapEnd;
    int heapTop, ticks, randomSeed=1;
    boolean exitRequested;
    static final int USED=0x55534544;
    final java.util.Vector missing=new java.util.Vector();
    int stackTop, returnAddress;
    int sysCallback, keyCallback, penCallback;
    final java.util.Vector timers=new java.util.Vector(); // long[]{id,période,échéance,fonction}
    private int nextTimer=1;
    private final long start=System.currentTimeMillis();
    MreGfx gfx;
    MreSave save;
    Audio audio; // null : muet
    interface Audio { int play(byte[] midi, int repeat); void stop(); void volume(int v); int volume(); }
    String readWide(int p){StringBuffer s=new StringBuffer();for(int i=0;i<260;i++){int c=mem.read16(p+2*i);if(c==0)break;s.append((char)c);}return s.toString();}
    ResReader reader; // null : tout est dans resources
    interface ResReader { void copy(int off, GuestMemory m, int dst, int len) throws Exception; }
    int clock=-1; // horloge simulée pour les essais sur PC
    
    byte[] resources; // section .vm_res
    int resourcesAt; // son décalage dans le .vxp
    final int[] armEntries=new int[NAMES.length], thumbEntries=new int[NAMES.length];
    MreApi(LoadImage image,int width,int height) throws Exception {
        mem=image.memory; screenW=width; screenH=height;
        int stubBytes=NAMES.length*12;
        stubBase=(mem.size()-stubBytes-16)&~3;
        if(stubBase<image.reservedSize) throw new Exception("Pas de place pour les trampolines MRE");
        for(int i=0;i<NAMES.length;i++) {
            int a=stubBase+i*12;
            armEntries[i]=a; thumbEntries[i]=a+8;
            mem.write32(a,0xef000000|(i+1)); mem.write32(a+4,0xe12fff1e);
            mem.write16(a+8,0xdf00|((i+1)&255)); mem.write16(a+10,0x4770);
        }
        gfx=new MreGfx(mem,width,height);
        heapStart=(image.reservedSize+7)&~7; // le tas ADS [heapBase,heapLimit] reste à l'application
        returnAddress=stubBase-8; mem.write32(returnAddress,0xef000000);
        stackTop=(stubBase-16)&~7;
        heapEnd=stackTop-Math.min(64*1024,Math.max(0,(stackTop-heapStart)/4)); heapTop=heapStart;
        if(heapStart<0||heapStart>heapEnd)throw new Exception("Zone heap MRE invalide");
    }
    int resolve(int nameAddress) throws Exception {
        String name=readAscii(nameAddress);
        for(int i=0;i<NAMES.length;i++) if(NAMES[i].equals(name)) return armEntries[i];
        note("introuvable : "+name);
        return 0;
    }
    private int loadImage(int src,int len) throws Exception {
        if(gfx.host==null||src<=0||len<=0||len>mem.size()-src)return -1;
        byte[] data=new byte[len];
        for(int i=0;i<len;i++)data[i]=(byte)mem.read8(src+i);
        int[] size=new int[2];
        int[] argb=gfx.host.decodeImage(data,size);
        int p=argb==null?0:alloc(MreImages.DATA+size[0]*size[1]*2,false);
        if(p==0){note("image illisible ou trop grande");return -1;}
        MreImages.store(mem,p,argb,size[0],size[1]);
        gfx.forget();
        return p;
    }
    /** Table .vm_res : nom\0, décalage (u32), taille (u32), jusqu'à un nom vide. */
    private int loadResource(int nameAt,int sizeAt) throws Exception {
        if(resources==null){note("ressources absentes");return 0;}
        String name=readAscii(nameAt).toLowerCase();
        int p=0;
        while(p<resources.length&&resources[p]!=0) {
            StringBuffer s=new StringBuffer();
            while(p<resources.length&&resources[p]!=0)s.append((char)(resources[p++]&255));
            if(++p+8>resources.length)break;
            int off=Elf32.u32(resources,p), size=Elf32.u32(resources,p+4); p+=8;
            if(!s.toString().toLowerCase().equals(name))continue;
                        if(off<0||size<0||(reader==null&&size>resources.length-off))break;
            int out=alloc(size,false); if(out==0)return 0;
            if(reader!=null)reader.copy(off,mem,out,size); else mem.copyIn(out,resources,off,size);
            if(sizeAt!=0)mem.write32(sizeAt,size);
            return out;
        }
        note("ressource absente : "+name);
        return 0;
    }
    private int arg(ArmInterpreter cpu,int i){return mem.read32(cpu.state.r[13]+(i-4)*4);}
    private void note(String s){if(missing.size()<64&&!missing.contains(s))missing.addElement(s);}
    public boolean handle(ArmInterpreter cpu,int number) throws Exception {
        if(number<=0||number>NAMES.length)return false;
        String n=NAMES[number-1]; int a=cpu.state.r[0], b=cpu.state.r[1], c=cpu.state.r[2], d=cpu.state.r[3];
        int result=0;
        if(n.equals("vm_get_sym_entry")) result=resolve(a);
        else if(save!=null&&n.startsWith("vm_file_")) result=save.call(n,a,b,c,d);
        else if(n.startsWith("vm_file_")) result=-1;
        else if(n.equals("vm_midi_play_by_bytes")&&audio!=null) {
            if(a<=0||b<=0||b>65536||b>mem.size()-a) result=-1;
            else { byte[] midi=new byte[b]; for(int i=0;i<b;i++)midi[i]=(byte)mem.read8(a+i); result=audio.play(midi,c); }
        }
        else if((n.equals("vm_midi_stop")||n.equals("vm_midi_stop_all"))&&audio!=null) audio.stop();
        else if(n.equals("vm_set_volume")&&audio!=null) audio.volume(a);
        else if(n.equals("vm_get_volume")&&audio!=null) result=audio.volume();
        else if(n.equals("vm_resource_get_data")) { if(resources!=null&&a>0&&b>=0&&c>0&&c<=mem.size()-a&&(reader!=null||c<=resources.length-b)){ if(reader!=null)reader.copy(b,mem,a,c); else mem.copyIn(a,resources,b,c); result=c; } else result=0; }
        else if(n.equals("vm_get_res_header")||n.startsWith("vm_midi_")||n.startsWith("vm_audio_")||n.endsWith("_volume")
                ||n.equals("vm_get_sys_scene")||n.equals("vm_has_sim_card")||n.equals("vm_switch_power_saving_mode")||n.equals("vm_file_set_attributes")) result=0;
        else if(n.equals("vm_graphic_get_bits_per_pixel")) result=16;
        else if(n.equals("vm_graphic_canvas_set_trans_color")) { mem.write8(a+12,1); mem.write16(a+26,b); gfx.forget(); }
        else if(n.equals("vm_graphic_mirror")) gfx.turn(a,b,c,d,arg(cpu,4));
        else if(n.equals("vm_graphic_rotate")) gfx.turn(a,b,c,d,arg(cpu,5));
        else if(n.equals("vm_get_language_ssc")) { String s="*#0033#"; for(int i=0;i<=s.length();i++)mem.write8(a+i,i<s.length()?s.charAt(i):0); result=a; }
        else if(n.equals("vm_wstrlen")) { int i=0; while(mem.read16(a+2*i)!=0)i++; result=i; }
        else if(n.equals("vm_get_imei")) { result=alloc(16,true); for(int i=0;i<15;i++)mem.write8(result+i,'0'); }
        else if(n.equals("vm_get_exec_filename")) { String s="E:\\Subway.vxp"; for(int i=0;i<=s.length();i++)mem.write16(a+2*i,i<s.length()?s.charAt(i):0); }
        else if(n.equals("vm_get_disk_free_space")) result=16<<20;
        else if(n.equals("vm_load_resource")) result=loadResource(a,b);
        else if(n.equals("vm_graphic_load_image")) result=loadImage(a,b);
        else if(n.equals("vm_graphic_create_canvas")) { result=a>0&&b>0&&a<=2048&&b<=2048?alloc(MreImages.DATA+a*b*2,true):0; if(result!=0){MreImages.header(mem,result,a,b,false);gfx.forget();} }
        else if(n.equals("vm_graphic_release_canvas")) { release(a); gfx.forget(); }
        else if(n.equals("vm_graphic_get_canvas_buffer")) result=a;
        else if(n.equals("vm_graphic_get_img_property")) result=a==0?0:a+12;
        else if(n.equals("vm_graphic_get_img_buffer")) result=a==0?0:a+MreImages.DATA;
        else if(n.equals("vm_graphic_get_frame_number")) result=a==0?-1:1;
        else if(n.equals("vm_graphic_blt")) gfx.blt(a,b,c,d,arg(cpu,4),arg(cpu,5),arg(cpu,6),arg(cpu,7));
        else if(n.equals("vm_graphic_set_clip")) gfx.clip(a,b,c,d);
        else if(n.equals("vm_graphic_reset_clip")) gfx.resetClip();
        else if(n.equals("vm_get_removable_driver")||n.equals("vm_get_removeable_driver")) result='e';
        else if(n.equals("vm_get_system_driver")) result='c';
        else if(n.equals("vm_vsprintf")) result=MreFormat.format(mem,a,b,new int[0],c);
        else if(n.equals("vm_sprintf")) result=MreFormat.format(mem,a,b,new int[]{c,d},cpu.state.r[13]);
        else if(n.equals("vm_ascii_to_ucs2")) { for(int i=0;i*2+1<b;i++){int ch=i*2+3<b?mem.read8(c+i):0;mem.write16(a+i*2,ch);if(ch==0)break;} }
        else if(n.equals("vm_ucs2_to_ascii")) { for(int i=0;i<b;i++){int ch=i+1<b?mem.read16(c+i*2):0;mem.write8(a+i,ch);if(ch==0)break;} }
        else if(n.equals("vm_malloc")||n.equals("vm_malloc_nc")||n.equals("vm_malloc_topmost")||n.equals("vm_global_malloc")) result=alloc(a,false);
        else if(n.equals("vm_calloc")) result=alloc(a,true);
        else if(n.equals("vm_realloc")||n.equals("vm_realloc_topmost")) result=realloc(a,b);
        else if(n.equals("vm_free")||n.equals("vm_global_free")) release(a);
        else if(n.equals("vm_get_tick_count")) result=clock>=0?clock:(int)(System.currentTimeMillis()-start);
        else if(n.equals("vm_reg_sysevt_callback")) sysCallback=a;
        else if(n.equals("vm_reg_keyboard_callback")) keyCallback=a;
        else if(n.equals("vm_reg_pen_callback")) penCallback=a;
        else if(n.equals("vm_kbd_set_mode")||n.equals("vm_res_init")) result=0;
        else if(n.equals("vm_create_timer")||n.equals("vm_create_timer_ex")) {
            long period=Math.max(10,a); result=nextTimer++;
            timers.addElement(new long[]{result,period,System.currentTimeMillis()+period,b});
        }
        else if(n.equals("vm_delete_timer")||n.equals("vm_delete_timer_ex")) {
            for(int i=timers.size()-1;i>=0;i--)if(((long[])timers.elementAt(i))[0]==a)timers.removeElementAt(i);
        }
        else if(n.equals("vm_graphic_create_layer")) {
            int buf=c>0&&d>0&&c<=2048&&d<=2048?alloc(c*d*2,true):0;
            result=buf==0?-1:gfx.create(a,b,c,d,arg(cpu,4),buf);
        }
        else if(n.equals("vm_graphic_get_layer_buffer")) result=gfx.buffer(a);
        else if(n.equals("vm_graphic_flush_layer")) { for(int i=0;i<b&&i<16;i++)gfx.flush(mem.read32(a+4*i)); gfx.present(); }
        else if(n.equals("vm_graphic_flush_screen")) gfx.present();
        else if(n.equals("vm_graphic_set_pixel")) gfx.pixel(a,b,c,d);
        else if(n.equals("vm_graphic_line")) gfx.line(a,b,c,d,arg(cpu,4),arg(cpu,5));
        else if(n.equals("vm_graphic_rect")) gfx.rect(a,b,c,d,arg(cpu,4),arg(cpu,5),0,false);
        else if(n.equals("vm_graphic_fill_rect")) gfx.rect(a,b,c,d,arg(cpu,4),arg(cpu,5),arg(cpu,6),true);
        else if(n.equals("vm_graphic_textout")) gfx.text(a,b,c,d,arg(cpu,4),arg(cpu,5));
        else if(n.equals("vm_graphic_setcolor")) gfx.color=a==0?0:mem.read16(a);
        else if(n.equals("vm_graphic_textout_to_layer")) gfx.text(gfx.buffer(a),b,c,d,arg(cpu,4),gfx.color);
        else if(n.equals("vm_graphic_get_character_height")) result=16;
        else if(n.equals("vm_graphic_get_character_width")) result=8;
        else if(n.equals("vm_graphic_get_string_width")) result=8*Math.max(0,wideLength(a));
        else if(n.equals("vm_graphic_get_string_height")) result=16;
        else if(n.equals("vm_graphic_get_screen_width")) result=screenW;
        else if(n.equals("vm_graphic_get_screen_height")) result=screenH;
        else if(n.equals("vm_graphic_get_bits_per_pixel")) result=16;
        else if(n.equals("vm_get_mre_total_mem_size")) result=mem.size();
        else if(n.equals("vm_global_get_max_alloc_size")) result=Math.max(0,(heapEnd-heapTop)*3/4);
        else if(n.equals("vm_wstrlen")) result=wideLength(a);
        else if(n.equals("vm_wstrcpy")) result=wideCopy(a,b,-1,false);
        else if(n.equals("vm_wstrcat")) result=wideCopy(a,b,-1,true);
        else if(n.equals("vm_wstrncpy")) result=wideCopy(a,b,c,false);
        else if(n.equals("vm_wstrcmp")) result=wideCompare(a,b);
        else if(n.equals("vm_exit_app")){exitRequested=true;cpu.halted=true;cpu.stopReason="Sortie demandée par vm_exit_app";}
        else if(n.equals("srand")){randomSeed=a==0?1:a;}
        else if(n.equals("rand")){randomSeed=randomSeed*1103515245+12345;result=(randomSeed>>>16)&0x7fff;}
        else if(n.equals("vm_get_utc")||n.equals("vm_get_curr_utc")) { if(a!=0)mem.write32(a,1704067200+ticks/1000); result=0; }
        else if(n.equals("vm_pmng_state")) result=1;
        else if(n.equals("vm_res_init_with_language")||n.equals("vm_res_delete")||n.equals("vm_set_sysconf")||n.equals("vm_get_sysconf")) result=0;
        else if(n.startsWith("vm_audio_")||n.startsWith("vm_bitstream_audio_")||n.startsWith("vm_file_")||n.startsWith("vm_find_")||n.equals("vm_asyn_http_req")||n.equals("vm_sms_get_sc_address_syn")) { result=-1; note(n); }
        else { result=0; note(n); } // same conservative fallback as fpmre's unresolved symbol resolver
        cpu.state.r[0]=result; ticks++;
        return true;
    }
    // Blocs libres triés par adresse : {en-tête, taille utile}. En-tête invité : [taille][USED].
    private int[] freeAt=new int[64], freeLen=new int[64];
    private int frees;
    private int alloc(int size,boolean zero) throws Exception {
        if(size<0||size>heapEnd-heapStart)return full(size);
        int need=size==0?8:(size+7)&~7, p=0, len=need;
        for(int i=0;i<frees;i++) if(freeLen[i]>=need) {
            p=freeAt[i]; len=freeLen[i];
            if(len-need>=16){freeAt[i]=p+8+need;freeLen[i]=len-need-8;len=need;}
            else removeFree(i);
            break;
        }
        if(p==0) { if(need>heapEnd-heapTop-8)return full(size); p=heapTop; heapTop=p+8+need; }
        mem.write32(p,len); mem.write32(p+4,USED);
        if(zero&&size>0)mem.clear(p+8,size);
        return p+8;
    }
    private int full(int size){note("mémoire de l'application épuisée ("+size+" o)");return 0;}
    private void removeFree(int i){frees--;System.arraycopy(freeAt,i+1,freeAt,i,frees-i);System.arraycopy(freeLen,i+1,freeLen,i,frees-i);}
    private boolean owned(int p){return p>=heapStart+8&&p<heapTop&&(p&7)==0&&mem.read32(p-4)==USED;}
    private void release(int user){
        if(!owned(user))return;
        int p=user-8, len=mem.read32(p), i=0;
        if(len<=0||len>heapTop-user)return; // en-tête écrasé
        mem.write32(user-4,0);
        while(i<frees&&freeAt[i]<p)i++;
        if(i<frees&&p+8+len==freeAt[i]){len+=8+freeLen[i];removeFree(i);}
        if(i>0&&freeAt[i-1]+8+freeLen[i-1]==p){i--;p=freeAt[i];len+=8+freeLen[i];removeFree(i);}
        if(p+8+len==heapTop){heapTop=p;return;}
        if(frees==freeAt.length){
            int[] a=new int[frees*2],l=new int[frees*2];
            System.arraycopy(freeAt,0,a,0,frees);System.arraycopy(freeLen,0,l,0,frees);freeAt=a;freeLen=l;
        }
        System.arraycopy(freeAt,i,freeAt,i+1,frees-i);System.arraycopy(freeLen,i,freeLen,i+1,frees-i);
        freeAt[i]=p;freeLen[i]=len;frees++;
    }
    private int realloc(int old,int size) throws Exception {
        if(old==0)return alloc(size,false);
        if(!owned(old))return 0;
        if(size==0){release(old);return 0;}
        int len=mem.read32(old-8); if(size<=len)return old;
        int p=alloc(size,false); if(p==0)return 0;
        for(int i=0;i<len;i++)mem.write8(p+i,mem.read8(old+i));
        release(old); return p;
    }
    private String readAscii(int p) throws Exception {
        if(p<0||p>=mem.size())return ""; StringBuffer s=new StringBuffer();
        for(int i=0;i<256&&p+i<mem.size();i++){int ch=mem.read8(p+i);if(ch==0)break;s.append((char)ch);}return s.toString();
    }
    private int wideLength(int p) throws Exception { if(p==0)return -1;int n=0;while(n<32768&&mem.read16(p+n*2)!=0)n++;return n; }
    private int wideCopy(int dst,int src,int max,boolean append) throws Exception {
        if(dst==0||src==0)return -1;int off=append?wideLength(dst):0;if(off<0)return -1;int i=0;
        while((max<0||i<max)&&i<32768){int ch=mem.read16(src+i*2);mem.write16(dst+(off+i)*2,ch);i++;if(ch==0)return i-1;}
        if(max<0)mem.write16(dst+(off+i)*2,0);return i;
    }
    private int wideCompare(int a,int b) throws Exception { if(a==0||b==0)return -1;for(int i=0;i<32768;i++){int x=mem.read16(a+i*2),y=mem.read16(b+i*2);if(x!=y)return x-y;if(x==0)return 0;}return 0; }
}
