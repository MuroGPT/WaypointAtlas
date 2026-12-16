package tech.mby.atlas;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.function.Function;

/** Synchronized transactions; atomic snapshot replacement. No Bukkit objects or API calls. */
public final class Store {
    private final Path path;
    private final Properties props=new Properties();
    private long revision, savedRevision;
    private final Object ioLock=new Object();
    public Store(Path path){this.path=path;}
    public synchronized void load() throws IOException {
        if(Files.exists(path))try(InputStream in=Files.newInputStream(path)){props.load(in);}
    }
    public synchronized String get(String k,String fallback){return props.getProperty(k,fallback);}
    public synchronized long number(String k,long fallback){try{return Long.parseLong(get(k,""));}catch(NumberFormatException e){return fallback;}}
    public synchronized void set(String k,String v){if(!Objects.equals(props.setProperty(k,v),v))revision++;}
    public synchronized void remove(String k){if(props.remove(k)!=null)revision++;}
    public synchronized long increment(String k,long add){long v=Math.addExact(number(k,0),add);set(k,Long.toString(v));return v;}
    public synchronized List<String> keys(String prefix){return props.stringPropertyNames().stream().filter(k->k.startsWith(prefix)).sorted().toList();}
    public synchronized <T>T transaction(Function<Store,T> work){return work.apply(this);}
    public void save() throws IOException {
        // Serialize disk writers, but release the state monitor before I/O.
        synchronized(ioLock){
            final long version;
            final Properties snapshot=new Properties();
            synchronized(this){
                if(revision==savedRevision)return;
                version=revision;snapshot.putAll(props);
            }
            Files.createDirectories(path.toAbsolutePath().getParent());
            Path tmp=Files.createTempFile(path.toAbsolutePath().getParent(),"snapshot-",".tmp");
            try {
                try(OutputStream out=Files.newOutputStream(tmp)){snapshot.store(out,"MBY Tech");}
                try{Files.move(tmp,path,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}
                catch(AtomicMoveNotSupportedException ex){Files.move(tmp,path,StandardCopyOption.REPLACE_EXISTING);}
                synchronized(this){savedRevision=version;}
            } finally {Files.deleteIfExists(tmp);}
        }
    }
}
