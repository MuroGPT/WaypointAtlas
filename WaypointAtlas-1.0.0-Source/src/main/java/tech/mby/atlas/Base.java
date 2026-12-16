package tech.mby.atlas;
import org.bukkit.*;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import org.bukkit.event.*;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

public abstract class Base extends JavaPlugin implements Listener {
    protected Store data;
    protected String cmd;
    @Override public final void onEnable() {
        saveDefaultConfig();
        data = new Store(getDataFolder().toPath().resolve("data.properties"));
        try { data.load(); } catch(java.io.IOException ex) {
            getLogger().log(Level.SEVERE,"Data could not be loaded; disabling rather than overwriting",ex);
            data=null; getServer().getPluginManager().disablePlugin(this); return;
        }
        cmd=getDescription().getCommands().keySet().iterator().next();
        start();
        getServer().getPluginManager().registerEvents(this,this);
        getServer().getAsyncScheduler().runAtFixedRate(this,task->flush(),15,15,TimeUnit.SECONDS);
    }
    protected void start() {}
    @Override public final void onDisable() {
        getServer().getAsyncScheduler().cancelTasks(this);
        getServer().getGlobalRegionScheduler().cancelTasks(this);
        if(data!=null) flush();
    }
    private void flush(){ try {data.save();}catch(java.io.IOException e){getLogger().log(Level.SEVERE,"Save failed; will retry",e);} }
    protected void say(CommandSender s,String msg){s.sendMessage("["+getName()+"] "+msg);}
    protected boolean admin(CommandSender s){if(s.hasPermission(cmd+".admin"))return true;say(s,"You do not have permission.");return false;}
    protected Player player(CommandSender s){if(s instanceof Player p)return p;say(s,"This command requires a player.");return null;}
    protected String id(Player p){return p.getUniqueId().toString();}
    protected int limit(String key,int fallback,int low,int high){return Math.clamp(getConfig().getInt(key,fallback),low,high);}
    protected void later(Player p,String message){p.getScheduler().run(this,t->say(p,message),null);}
    protected boolean help(CommandSender s){say(s,getDescription().getCommands().get(cmd).get("usage").toString());return true;}
    @Override public final boolean onCommand(CommandSender s, Command c,String label,String[] a){
        try{return handle(s,a);}catch(IllegalArgumentException ex){say(s,"Invalid input: "+ex.getMessage());return true;}
    }
    protected abstract boolean handle(CommandSender s,String[] a);
}
