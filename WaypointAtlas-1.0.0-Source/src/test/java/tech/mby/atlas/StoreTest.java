package tech.mby.atlas;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.*;
import java.util.concurrent.*;
import static org.junit.jupiter.api.Assertions.*;
class StoreTest {
 @TempDir Path dir;
 @Test void persistence() throws Exception {
  Store s=new Store(dir.resolve("data"));
  s.set("x","hello\nworld"); s.increment("a",5); s.save();
  Store loaded=new Store(dir.resolve("data")); loaded.load();
  assertEquals("hello\nworld",loaded.get("x","")); assertEquals(5,loaded.number("a",0));
  loaded.remove("x"); loaded.save(); Store again=new Store(dir.resolve("data"));again.load();
  assertEquals("missing",again.get("x","missing"));
 }
 @Test void concurrentIncrements() throws Exception {
  Store s=new Store(dir.resolve("data"));
  try(var pool=Executors.newFixedThreadPool(8)){for(int i=0;i<1000;i++)pool.submit(()->s.increment("count",1));}
  assertEquals(1000,s.number("count",0));
 }
 @Test void transactionAndKeys(){
  Store s=new Store(dir.resolve("data")); s.set("p.b","2");s.set("p.a","3");
  assertEquals(java.util.List.of("p.a","p.b"),s.keys("p."));
  assertEquals(5L,s.transaction(d->d.number("p.a",0)+d.number("p.b",0)).longValue());
 }
}
