package com.tsadexam;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
@Component
public class ClientDemo implements CommandLineRunner{
 private final SupplierRepository repo;
 public ClientDemo(SupplierRepository repo){this.repo=repo;}
 public void run(String... args){
   Supplier s=new Supplier("ABC Traders","Office items",LocalDate.now(),"Active");
   repo.save(s);
   System.out.println("Inserted ID: "+s.getId());
   s.setName("ABC Updated");
   s.setStatus("Inactive");
   repo.save(s);
   System.out.println("Updated ID: "+s.getId());
 }
}