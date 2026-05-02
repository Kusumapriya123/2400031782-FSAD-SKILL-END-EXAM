package com.tsadexam;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity
public class Supplier {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 private String name;
 private String description;
 private LocalDate date;
 private String status;
 public Supplier(){}
 public Supplier(String name,String description,LocalDate date,String status){
  this.name=name;this.description=description;this.date=date;this.status=status;
 }
 public Long getId(){return id;}
 public String getName(){return name;}
 public void setName(String n){name=n;}
 public String getDescription(){return description;}
 public void setDescription(String d){description=d;}
 public LocalDate getDate(){return date;}
 public void setDate(LocalDate d){date=d;}
 public String getStatus(){return status;}
 public void setStatus(String s){status=s;}
}