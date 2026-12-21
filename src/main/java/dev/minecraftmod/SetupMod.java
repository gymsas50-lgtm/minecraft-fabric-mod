package dev.minecraftmod;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.*;
import java.util.*;
import java.security.MessageDigest;
public class SetupMod implements ModInitializer {
 private int ticks;
 private String previous;
 private String pending;
 private int stable;
 private boolean reloading;
 private String fingerprint() throws Exception {
  Path root=FabricLoader.getInstance().getGameDir().resolve("kubejs/server_scripts");
  MessageDigest digest=MessageDigest.getInstance("SHA-256");
  if(Files.isDirectory(root)) try(var paths=Files.walk(root)){
   for(Path p:paths.filter(Files::isRegularFile).filter(p->p.toString().endsWith(".js")).sorted().toList()){
    digest.update(root.relativize(p).toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
    digest.update(Files.readAllBytes(p));
   }
  }
  return HexFormat.of().formatHex(digest.digest());
 }
 public void onInitialize(){
  ServerTickEvents.END_SERVER_TICK.register(server -> {
   if(!server.isSingleplayer() || ++ticks % 100 != 0 || reloading) return;
   try {
    String current=fingerprint();
    if(previous==null){previous=current;return;}
    if(current.equals(previous)){pending=null;stable=0;return;}
    if(!current.equals(pending)){pending=current;stable=0;return;}
    if(++stable<1)return;
    previous=current; pending=null;stable=0;reloading=true;
    server.reloadResources(server.getDataPackManager().getEnabledIds()).whenComplete((v,e)->server.execute(()->{
     reloading=false;
     if(e!=null)e.printStackTrace();
    }));
   }catch(Exception e){reloading=false;e.printStackTrace();}
  });
 }
}
