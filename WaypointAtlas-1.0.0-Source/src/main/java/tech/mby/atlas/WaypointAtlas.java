package tech.mby.atlas;
import org.bukkit.*;
import org.bukkit.block.*;
import org.bukkit.command.*;
import org.bukkit.entity.*;
import org.bukkit.event.*;
import org.bukkit.event.block.*;
import org.bukkit.event.entity.*;
import org.bukkit.event.player.*;
import org.bukkit.inventory.*;
import org.bukkit.inventory.meta.*;
import org.bukkit.persistence.*;
import org.bukkit.potion.*;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.time.*;

public final class WaypointAtlas extends Base {

 private final ConcurrentHashMap<UUID,Long> cooldown=new ConcurrentHashMap<>();
 private final Set<UUID> pending=ConcurrentHashMap.newKeySet();
 private String prefix(Player p){return "waypoint."+id(p)+".";}
 private String valid(String s){if(!s.matches("[A-Za-z0-9_-]{1,20}"))throw new IllegalArgumentException("Use 1-20 letters, numbers, _ or -");return s.toLowerCase(Locale.ROOT);}
 @EventHandler public void quit(PlayerQuitEvent e){cooldown.remove(e.getPlayer().getUniqueId());}
 @Override protected boolean handle(CommandSender s,String[] a){
  Player p=player(s);if(p==null)return true;
  if(a.length==0||(a.length==1&&a[0].equalsIgnoreCase("list"))){var names=data.keys(prefix(p));say(p,names.isEmpty()?"No waypoints.":String.join(", ",names.stream().map(k->k.substring(prefix(p).length())).toList()));return true;}
  if(a.length!=2)return help(s);String k=prefix(p)+valid(a[1]);
  switch(a[0].toLowerCase(Locale.ROOT)){
   case "set"->{Location l=p.getLocation();
    boolean ok=data.transaction(d->{if(d.get(k,"").isEmpty()&&d.keys(prefix(p)).size()>=limit("max-waypoints",8,1,50))return false;
     d.set(k,l.getWorld().getUID()+","+l.getX()+","+l.getY()+","+l.getZ()+","+l.getYaw()+","+l.getPitch());return true;});say(p,ok?"Waypoint saved.":"Waypoint limit reached.");}
   case "delete"->{data.remove(k);say(p,"Waypoint removed if it existed.");}
   case "go"->{
    String v=data.get(k,"");if(v.isEmpty()){say(p,"Unknown waypoint.");return true;}
    String[] x=v.split(",");World w=Bukkit.getWorld(UUID.fromString(x[0]));if(w==null){say(p,"World not loaded.");return true;}
    UUID u=p.getUniqueId();long now=System.nanoTime();Long previous=cooldown.get(u);
    if(previous!=null&&now-previous<TimeUnit.SECONDS.toNanos(limit("cooldown-seconds",15,0,3600))){say(p,"Teleport cooldown active.");return true;}
    if(!pending.add(u)){say(p,"Teleport pending.");return true;}
    Location dest=new Location(w,Double.parseDouble(x[1]),Double.parseDouble(x[2]),Double.parseDouble(x[3]),Float.parseFloat(x[4]),Float.parseFloat(x[5]));
    // The destination must be inspected by its owning region; do not read blocks from the player region.
    getServer().getRegionScheduler().run(this,dest,t->{
     boolean safe=w.isChunkLoaded(dest.getBlockX()>>4,dest.getBlockZ()>>4)&&dest.getBlockY()>w.getMinHeight()&&dest.getBlockY()+1<w.getMaxHeight()&&dest.getBlock().isPassable()&&dest.clone().add(0,1,0).getBlock().isPassable()&&dest.clone().subtract(0,1,0).getBlock().getType().isSolid();
     p.getScheduler().run(this,pt->{
      if(!safe){pending.remove(u);say(p,"Destination obstructed or unsupported.");return;}
      p.teleportAsync(dest).whenComplete((ok,err)->{pending.remove(u);if(err==null&&Boolean.TRUE.equals(ok))cooldown.put(u,System.nanoTime());later(p,err==null&&Boolean.TRUE.equals(ok)?"Arrived.":"Teleport failed.");});
     },()->pending.remove(u));
    });
   }
   default->{return help(s);}
  }return true;
 }

}
